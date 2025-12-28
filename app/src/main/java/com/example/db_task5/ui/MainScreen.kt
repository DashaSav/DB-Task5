package com.example.db_task5.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.db_task5.R

@Composable
fun MainScreen(viewModel: MainViewModel) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier =
            Modifier
                .fillMaxSize()
                .systemBarsPadding()
                .padding(5.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Translate from ${state.sourceLanguage}",
            fontSize = 20.sp,
        )
        TextField(
            textStyle = TextStyle.Default.copy(fontSize = 24.sp),
            placeholder = {
                Text(
                    text = "Input text",
                    color = Color.Gray,
                )
            },
            value = state.input,
            onValueChange = viewModel::onInputChanged
        )

        IconButton(onClick = viewModel::onDirectionChanged) {
            Icon(
                painter = painterResource(R.drawable.swap_vert_24px),
                contentDescription = null,
            )
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "Translated to ${state.targetLanguage}:",
                fontSize = 20.sp,
            )
            Spacer(Modifier.width(20.dp))
            Text(
                text = state.translation,
                fontSize = 30.sp
            )
        }

        Button(
            onClick = viewModel::onTranslateClick
        ) {
            Text(
                text = "Translate"
            )
        }
    }
}
