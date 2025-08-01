package com.example.bcode

import android.os.Bundle
import android.util.Log
import android.view.KeyEvent
import android.view.inputmethod.EditorInfo
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private val charBuffer = StringBuilder()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        val editText = findViewById<EditText>(R.id.barcodeInput)
//
//        editText.setOnEditorActionListener { v, actionId, event ->
//            val isEnter = actionId == EditorInfo.IME_ACTION_DONE ||
//                    (event?.keyCode == KeyEvent.KEYCODE_ENTER && event.action == KeyEvent.ACTION_DOWN)
//
//            if (isEnter) {
//                val scannedValue = editText.text.toString().trim()
//                Log.d("BARCODE", "Scanned: $scannedValue")
//                Toast.makeText(this, "Scanned: $scannedValue", Toast.LENGTH_SHORT).show()
//
//                val tv = findViewById<TextView>(R.id.textView)
//                tv.text = scannedValue
//
//                // Optional: Clear for next scan
//                editText.text.clear()
//
//                // TODO: Use the scanned barcode as needed
//                true
//            } else {
//                false
//            }
//        }
    }


    override fun dispatchKeyEvent(event: KeyEvent): Boolean {
        if (event.action == KeyEvent.ACTION_DOWN) {
            val c = event.unicodeChar.toChar()
            if (!c.isISOControl()) {
                charBuffer.append(c)
            }

            if (event.keyCode == KeyEvent.KEYCODE_ENTER) {
                val scanned = charBuffer.toString().trim()
                charBuffer.clear()

                Log.d("BARCODE", "Scanned: $scanned")
                Toast.makeText(this, "Scanned: $scanned", Toast.LENGTH_SHORT).show()

                val tv = findViewById<TextView>(R.id.textView)
                tv.text = "Scanned: $scanned"
                // TODO: Handle scanned barcode here
            }
        }
        return super.dispatchKeyEvent(event)
    }


}