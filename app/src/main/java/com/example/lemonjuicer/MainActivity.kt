package com.example.lemonjuicer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lemonjuicer.ui.theme.LemonJuicerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LemonJuicerTheme {
                JuicerScreenPreview()
            }
        }
    }
}

@Composable
fun JuicerScreen(
    modifier: Modifier = Modifier,

) {
    var step by remember { mutableStateOf(1) }
    val lemonImage = when (step) {
        1 -> R.drawable.lemon_tree
        2 -> R.drawable.lemon_squeeze
        3 -> R.drawable.lemon_drink
        else -> R.drawable.lemon_restart
    }
    var squeezeRan = 1
    val lemonDesc = when (step) {
        1 -> R.string.step1
        2 -> R.string.step2
        3 -> R.string.step3
        else -> R.string.step4
    }
    val lemonScreenReader = when (step) {
        1 -> R.string.desc1
        2 -> R.string.desc2
        3 -> R.string.desc3
        else -> R.string.desc4
    }

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier
                .background(Color.Yellow)
                .fillMaxWidth(),
            Arrangement.Center
        ) {
            Text(
                text = "Lemonade",
                modifier = Modifier
                    .padding(0.dp, 8.dp),
                fontWeight = FontWeight.Bold
            )
        }

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .background(Color.Green)
            ) {
                Image(
                    painter = painterResource(lemonImage),
                    contentDescription = stringResource(R.string.desc1),
                    modifier = Modifier
                        .padding(8.dp)
                        .clickable {
                            if (step == 2) {
                                squeezeRan = (1..4).random()
                                if (squeezeRan == 4) step++
                            } else if (step == 4) {
                                step = 1
                            } else {
                                step++
                            }
                        }
                )
            }
            Text(
                text = stringResource(lemonDesc)
            )
        }

    }
}

@Preview(showBackground = true)
@Composable
fun JuicerScreenPreview() {
    LemonJuicerTheme {
        JuicerScreen(modifier = Modifier
            .fillMaxSize()
            .wrapContentSize(Alignment.Center)
        )
    }
}