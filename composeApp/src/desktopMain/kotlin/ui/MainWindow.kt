package ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MainWindow(onClose: () -> Unit) {
    Surface(
        color = Color(0xFFB0E0F8),
        border = BorderStroke(4.dp, Color.Black),
        shape = RectangleShape
    ) {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Text("What will YOU do?",
                fontSize = 18.sp,
                color = Color.Black
            )

            Spacer(Modifier.height(16.dp))

            Row {
                Button(onClick = { /* fight */ }) { Text("FIGHT") }
                Spacer(Modifier.width(8.dp))
                Button(onClick = { /* bag */ }) { Text("BAG") }
            }
            Row {
                Button(onClick = { /* pokemon */ }) { Text("POKÉMON") }
                Spacer(Modifier.width(8.dp))
                Button(onClick = onClose) { Text("RUN") }
            }
        }
    }
}