package com.example.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import com.example.lemonade.ui.theme.LemonadeTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LemonadeTheme {
                LemonApp()
            }
        }
    }
}

@Composable
fun LemonApp() {
    var currentStep by remember { mutableStateOf(1) }
    var squeezeCount by remember { mutableStateOf(0) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        when (currentStep) {
            1 -> LemonTextAndImage(
                textLabel = stringResource(R.string.tap_lemon_tree),
                imageRes = R.drawable.lemon_tree,
                contentDescription = stringResource(R.string.lemon_tree_content_description),
                onImageClick = {
                    currentStep = 2
                    squeezeCount = Random.nextInt(2, 5) // 2–4 taps
                }
            )
            2 -> LemonTextAndImage(
                textLabel = stringResource(R.string.keep_tapping_lemon),
                imageRes = R.drawable.lemon_squeeze,
                contentDescription = stringResource(R.string.lemon_content_description),
                onImageClick = {
                    squeezeCount--
                    if (squeezeCount == 0) {
                        currentStep = 3
                    }
                }
            )
            3 -> LemonTextAndImage(
                textLabel = stringResource(R.string.tap_lemonade),
                imageRes = R.drawable.lemon_drink,
                contentDescription = stringResource(R.string.lemonade_content_description),
                onImageClick = { currentStep = 4 }
            )
            4 -> LemonTextAndImage(
                textLabel = stringResource(R.string.tap_empty_glass),
                imageRes = R.drawable.lemon_restart,
                contentDescription = stringResource(R.string.empty_glass_content_description),
                onImageClick = { currentStep = 1 }
            )
        }
    }
}

@Composable
fun LemonTextAndImage(
    textLabel: String,
    imageRes: Int,
    contentDescription: String,
    onImageClick: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = textLabel,
            fontSize = 18.sp,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = contentDescription,
            modifier = Modifier
                .wrapContentSize()
                .clickable(onClick = onImageClick)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun LemonAppPreview() {
    LemonadeTheme {
        LemonApp()
    }
}