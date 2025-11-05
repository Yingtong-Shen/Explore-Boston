import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.exploreboston.Routes

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen(navController: NavHostController, category: String) {
    val items = when (category) {
        "Museums" -> listOf("Harvard Museum of Natural History", "MIT Museum", "Museum of Science","Museum of Fine Arts","Isabella Stewart Gardner Museum","Boston Tea Party Ships & Museum")
        "Parks" -> listOf("Boston Common", "Public Garden", "Charles River Park","Franklin Park","Rose Kennedy Greenway")
        "Restaurants" -> listOf("Neptune Oyster", "Ostra", "Oleana","Toro","O Ya","Grill 23 & Bar","Mamma Maria")
        else -> listOf("Harvard University", "Massachusetts Institute of Technology", "Boston University","Northeastern University","Tufts University","Boston College","Brandeis University","Emerson College")
    }

    Scaffold { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            itemsIndexed(items) { index, item ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    onClick = {
                        navController.navigate(Routes.Detail.createRoute(category, index)) {
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                ) {
                    Text(
                        text = item,
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }
    }
}
