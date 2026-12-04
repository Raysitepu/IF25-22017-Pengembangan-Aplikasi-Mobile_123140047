
package com.itera.pam.p5

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p5.latihan.Handson1Screen
import com.itera.pam.p5.latihan.Handson2Screen
import com.itera.pam.p5.latihan.Handson3Screen

@Composable
fun App() {

    var screen by remember {
        mutableStateOf(0)
    }

    MaterialTheme {

        Surface(
            modifier = Modifier.fillMaxSize()
        ) {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {

                if (screen != 0) {

                    Button(
                        onClick = {
                            screen = 0
                        }
                    ) {
                        Text("Kembali ke Menu")
                    }
                }

                when (screen) {

                    0 -> {

                        Text(
                            "Hands-on Pertemuan 5",
                            style = MaterialTheme
                                .typography.headlineSmall
                        )

                        Button(
                            onClick = { screen = 1 }
                        ) {
                            Text("Hands-on 1 - NavHost")
                        }

                        Button(
                            onClick = { screen = 2 }
                        ) {
                            Text("Hands-on 2 - Passing Data")
                        }

                        Button(
                            onClick = { screen = 3 }
                        ) {
                            Text("Hands-on 3 - Bottom Navigation")
                        }
                    }

                    1 -> Handson1Screen()

                    2 -> Handson2Screen()

                    3 -> Handson3Screen()
                }
            }
        }
    }
}
