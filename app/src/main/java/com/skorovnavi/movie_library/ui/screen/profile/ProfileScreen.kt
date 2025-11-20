package com.skorovnavi.movie_library.ui.screen.profile

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.skorovnavi.movie_library.R
import com.skorovnavi.movie_library.di.AppViewModelProvider

@Composable
fun ProfileScreen(
    onEditClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ProfileViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    val state by viewModel.state.collectAsState()
    val context = LocalContext.current

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(
                text = "Профиль",
                fontSize = 20.sp,
                color = Color.White,
                modifier = Modifier.padding(end = 8.dp),
            )

            IconButton(onClick = onEditClick) {
                Icon(Icons.Default.Edit, contentDescription = "Edit")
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
        )

        Text(
            text = state.name.ifEmpty { "Имя не указано" },
            fontSize = 20.sp,
            color = Color.White,
            modifier = Modifier.padding(top = 8.dp)
        )

        Text(
            text = state.position.ifEmpty { "Должность не указана" },
            fontSize = 16.sp,
            color = Color.Gray,
            modifier = Modifier.padding(top = 8.dp)
        )

        Button(
            modifier = Modifier.padding(top = 16.dp),
            onClick = {
                val resumeUrl = state.resumeUrl.trim()
                if (resumeUrl.isEmpty()) {
                    Toast.makeText(
                        context,
                        "Ссылка на резюме не указана",
                        Toast.LENGTH_SHORT,
                    ).show()
                    return@Button
                }

                try {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(resumeUrl))
                    context.startActivity(intent)
                } catch (_: ActivityNotFoundException) {
                    Toast.makeText(
                        context,
                        "Не найдено приложение для открытия ссылки",
                        Toast.LENGTH_SHORT,
                    ).show()
                } catch (_: Exception) {
                    Toast.makeText(
                        context,
                        "Не удалось открыть ссылку",
                        Toast.LENGTH_SHORT,
                    ).show()
                }
            },
        ) {
            Text("Резюме")
        }
    }
}