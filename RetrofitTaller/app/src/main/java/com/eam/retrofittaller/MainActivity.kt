package com.eam.retrofittaller

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import coil.load
import com.eam.retrofittaller.R
import com.eam.retrofittaller.data.network.RetrofitInstance
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var statusText: TextView
    private lateinit var catImage: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        statusText = findViewById(R.id.textViewStatus)
        catImage = findViewById(R.id.imageViewCat)

        fetchCat()
    }

    private fun fetchCat() {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val catList = RetrofitInstance.api.getRandomCat()
                val url = catList.firstOrNull()?.url

                withContext(Dispatchers.Main) {
                    if (url != null) {
                        statusText.text = "Gato cargado"
                        // Coil carga la imagen desde URL
                        catImage.load(url) {
                            placeholder(R.drawable.ic_launcher_foreground)
                            crossfade(true)
                        }
                    } else {
                        statusText.text = "No se encontró imagen"
                    }
                }

            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    statusText.text = "Error: ${e.localizedMessage}"
                }
            }
        }
    }
}