import androidx.compose.runtime.*
import androidx.compose.foundation.layout.Column
import androidx.compose.material.*

fun matches(items: List<String>, query: String) =
    items.filter { it.contains(query.trim(), ignoreCase = true) }

@Composable
fun Shelf(items: List<String>) {
    var query by remember { mutableStateOf("") }
    var selected by remember { mutableStateOf<String?>(null) }
    Column {
        TextField(value = query, onValueChange = { query = it }, label = { Text("Search") })
        Text("Selected: " + (selected ?: "None"))
        matches(items, query).forEach { label ->
            Button(onClick = { selected = label }) { Text(label) }
        }
    }
}
