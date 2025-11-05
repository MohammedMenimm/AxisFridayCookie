import android.graphics.BitmapFactory
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request

object HttpClient {
    val client = OkHttpClient()
}

suspend fun loadImageBitmapFromUrl(url: String): ImageBitmap? {
    return withContext(Dispatchers.IO) {
        try {
            val request = Request.Builder().url(url).build()
            val response = HttpClient.client.newCall(request).execute()
            response.body?.use { body ->
                body.byteStream().use { inputStream ->
                    val bitmap = BitmapFactory.decodeStream(inputStream)
                    bitmap?.asImageBitmap()
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}