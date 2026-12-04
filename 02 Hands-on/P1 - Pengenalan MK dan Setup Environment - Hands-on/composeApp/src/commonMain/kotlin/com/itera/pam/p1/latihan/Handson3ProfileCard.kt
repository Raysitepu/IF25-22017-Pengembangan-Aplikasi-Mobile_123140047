package com.itera.pam.p1.latihan

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p1.getPlatformName

@Composable
fun Handson3Screen() {
    Card(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Ray Regan Sitepu")
            Text("NIM: 123140047")
            Row {
                Text("Platform: ")
                Text(getPlatformName())
            }
        }
    }
}
