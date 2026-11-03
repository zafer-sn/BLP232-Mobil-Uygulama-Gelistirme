package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.colorspace.ColorModel
import androidx.compose.ui.graphics.colorspace.ColorSpace
import androidx.compose.ui.tooling.preview.Preview
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {

        }
        println("onCreate çalıştı")
    }

    override fun onStart() {
        super.onStart()
        println("onStart çalıştı")

    }
    override fun onDestroy() {
        super.onDestroy()
        println("onDestroy çalıştı")

    }
    override fun onStop() {
        super.onStop()
        println("onStop çalıştı")

    }

    override fun onPause() {
        super.onPause()
        println("onPause çalıştı")

    }

    override fun onRestart() {
        super.onRestart()
        println("onRestart çalıştı")

    }

    override fun onResume() {
        super.onResume()
        println("onResume çalıştı")

    }
}

