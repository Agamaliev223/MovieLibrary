package com.skorovnavi.movie_library.ui.screen.profile

import android.Manifest
import android.app.TimePickerDialog
import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import android.os.Build
import android.provider.MediaStore
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.skorovnavi.movie_library.R
import com.skorovnavi.movie_library.di.AppViewModelProvider
import java.io.OutputStream
import java.util.Calendar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileEditScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ProfileViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    val context = LocalContext.current
    val state by viewModel.state.collectAsState()
    var showDialog by remember { mutableStateOf(false) }
    val showTime = remember { mutableStateOf(false) }

    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->
        bitmap?.let { bitmap ->
            val uri = saveBitmapToMediaStore(context, bitmap)
            uri?.let { viewModel.onPhotoUriChange(it.toString()) }
        }
    }

    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument(),
    ) { uri ->
        uri?.let {
            try {
                context.contentResolver.takePersistableUriPermission(
                    it,
                    Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION,
                )
            } catch (_: SecurityException) {
            }
            viewModel.onPhotoUriChange(it.toString())
        }
    }

    val permissionLauncherCamera = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            cameraLauncher.launch(null)
        } else {
            Toast.makeText(
                context,
                "Доступ к камере не предоставлен",
                Toast.LENGTH_SHORT,
            ).show()
        }
    }

    val permissionLauncherGallery = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            galleryLauncher.launch(arrayOf("image/*"))
        } else {
            Toast.makeText(
                context,
                "Доступ к галерее не предоставлен",
                Toast.LENGTH_SHORT,
            ).show()
        }
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(
                text = "Редактирование профиля",
                fontSize = 20.sp,
                color = Color.White,
                modifier = Modifier.padding(end = 8.dp),
            )

            IconButton(
                onClick = {
                    if (viewModel.saveProfile()) {
                        onBack()
                    }
                },
            ) {
                Icon(Icons.Default.Check, contentDescription = "Save")
            }
        }

        AsyncImage(
            model = state.photoUri.ifEmpty { R.drawable.default_avatar },
            contentDescription = "avatar",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .padding(top = 20.dp)
                .size(96.dp)
                .clip(CircleShape)
                .clickable { showDialog = true }
        )

        if (showDialog) {
            AlertDialog(
                onDismissRequest = { showDialog = false },
                title = { Text("Выберите источник") },
                text = {
                    Column {
                        Text(
                            text = "Камера",
                            fontSize = 16.sp,
                            color = Color.White,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    val cameraPermission = Manifest.permission.CAMERA
                                    permissionLauncherCamera.launch(cameraPermission)
                                    showDialog = false
                                }
                                .padding(8.dp)
                        )

                        Text(
                            text = "Галерея",
                            fontSize = 16.sp,
                            color = Color.White,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    val storagePermission =
                                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU)
                                            Manifest.permission.READ_MEDIA_IMAGES
                                        else
                                            Manifest.permission.READ_EXTERNAL_STORAGE

                                    permissionLauncherGallery.launch(storagePermission)
                                    showDialog = false
                                }
                                .padding(8.dp)
                        )
                    }
                },
                confirmButton = {}
            )
        }

        if (showTime.value) {
            val calendar = Calendar.getInstance()
            TimePickerDialog(
                context,
                { _, hour, minute ->
                    val formatted = "%02d:%02d".format(hour, minute)
                    viewModel.updateNotificationTime(formatted)
                },
                calendar.get(Calendar.HOUR_OF_DAY),
                calendar.get(Calendar.MINUTE),
                true
            ).show()

            showTime.value = false
        }

        OutlinedTextField(
            value = state.name,
            onValueChange = viewModel::onNameChange,
            label = { Text("Имя") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp, start = 16.dp, end = 16.dp),
        )

        OutlinedTextField(
            value = state.position,
            onValueChange = viewModel::onPositionChange,
            label = { Text("Должность") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp, start = 16.dp, end = 16.dp),
        )

        OutlinedTextField(
            value = state.resumeUrl,
            onValueChange = viewModel::onResumeUrlChange,
            label = { Text("Ссылка на резюме") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp, start = 16.dp, end = 16.dp),
        )

        OutlinedTextField(
            value = state.notificationTime,
            onValueChange = { viewModel.updateNotificationTime(it) },
            label = { Text("Время выхода нового фильма") },
            trailingIcon = {
                Icon(
                    painter = painterResource(id = R.drawable.ic_time),
                    contentDescription = null,
                    modifier = Modifier.clickable { showTime.value = true },
                )
            },
            isError = state.notificationTimeError != null,
            supportingText = {
                state.notificationTimeError?.let {
                    Text(
                        text = it,
                        color = Color.Red,
                    )
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp, start = 16.dp, end = 16.dp),
        )
    }
}

private fun saveBitmapToMediaStore(context: Context, bitmap: Bitmap): Uri? {
    val contentValues = ContentValues().apply {
        put(MediaStore.Images.Media.DISPLAY_NAME, "avatar_${System.currentTimeMillis()}.jpg")
        put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg")
        put(MediaStore.Images.Media.RELATIVE_PATH, "Pictures/Avatars")
    }
    val resolver = context.contentResolver
    val uri = resolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues)
    uri?.let {
        resolver.openOutputStream(it)?.use { out: OutputStream ->
            bitmap.compress(Bitmap.CompressFormat.JPEG, 90, out)
        }
    }
    return uri
}