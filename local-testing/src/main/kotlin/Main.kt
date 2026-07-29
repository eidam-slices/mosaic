import androidx.compose.runtime.*
import com.jakewharton.mosaic.layout.onKeyEvent
import com.jakewharton.mosaic.modifier.Modifier
import com.jakewharton.mosaic.runMosaicMain
import com.jakewharton.mosaic.ui.Box
import com.jakewharton.mosaic.ui.Column
import com.jakewharton.mosaic.ui.Text
import com.jakewharton.mosaic.ui.TextStyle
import kotlinx.coroutines.awaitCancellation


fun main() = runMosaicMain {

	Column {
		Text("Actual key event:", textStyle = TextStyle.Bold)
		var actualKeyEventText by remember { mutableStateOf("Nothing yet") }
		Text(actualKeyEventText)

		var text by remember { mutableStateOf("") }
		Box(
			modifier = Modifier
				.onKeyEvent { event ->
					actualKeyEventText = event.toString()

					false
				}
		) {
			Text(text)
		}
	}

	LaunchedEffect(Unit) {
		awaitCancellation()
	}
}
