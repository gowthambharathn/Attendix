package infinity.management.attendix

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import infinity.management.attendix.Database.DatabaseHelper
import infinity.management.attendix.Database.entity.UserEntry
import infinity.management.attendix.ui.theme.AttendixTheme
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AttendixTheme {
                Read()
            }
        }
    }
}

@Composable
fun Main() {
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        val user = UserEntry(
            name = "Gowtham",
            mailid = "gowtham@gmail.com",
            profile_url = "https://example.com/img.png",
            phno = "9876543210"
        )

        DatabaseHelper.getDatabase(context)
            .attendixDao()
            .insertUser(user)
    }

}

@Composable
fun Read() {
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        val users = DatabaseHelper.getDatabase(context)
            .attendixDao()
            .getAllUsers()

        users.forEach {
            Log.d("ROOM_TEST", it.toString())
        }
    }
}

