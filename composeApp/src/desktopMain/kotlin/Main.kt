import androidx.compose.ui.window.*
import androidx.compose.ui.unit.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import ui.MainWindow

fun main() = application {
    var visible by remember { mutableStateOf(true) }

    // TODO: listen for hotkey → set visible = true

    if (visible) {
        Window(
            onCloseRequest = { visible = true },
            title = "Pokémon Popup",
            undecorated = true,        // no OS borders
            resizable = false,
            transparent = true,
            state = WindowState(
                width = 320.dp,
                height = 200.dp,
                position = WindowPosition.Aligned(Alignment.BottomEnd)
            )
        ) {
            MainWindow(
                onClose = { visible = false }
            )
        }
    }
}