package es.ua.eps.preferencescreen

import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.preference.PreferenceManager
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var editText: EditText
    private lateinit var textView: TextView
    private lateinit var btnPreview: Button
    private lateinit var btnClose: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Vistas
        editText = findViewById(R.id.editText)
        textView = findViewById(R.id.textView)
        btnPreview = findViewById(R.id.btnPreview)
        btnClose = findViewById(R.id.btnClose)

        val drawerLayout = findViewById<DrawerLayout>(R.id.drawerLayout)
        val topAppBar = findViewById<MaterialToolbar>(R.id.topAppBar)
        val navigationView = findViewById<NavigationView>(R.id.navigationView)

        // Título "Main"
        topAppBar.title = "Main"

        // ICONO HAMBURGUESA → ABRIR DRAWER
        topAppBar.setNavigationOnClickListener {
            drawerLayout.openDrawer(GravityCompat.START)
        }

        // OPCIONES DEL DRAWER
        navigationView.setNavigationItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_main -> {
                    drawerLayout.closeDrawer(GravityCompat.START)
                    true
                }

                R.id.nav_settings -> {
                    startActivity(Intent(this, SettingsActivity::class.java))
                    drawerLayout.closeDrawer(GravityCompat.START)
                    true
                }

                else -> false
            }
        }

        // BOTÓN PREVISUALIZAR
        btnPreview.setOnClickListener {
            textView.text = editText.text.toString()
            applyPreferences()
        }

        // BOTÓN CERRAR
        btnClose.setOnClickListener {
            finishAffinity()
        }
    }

    private fun applyPreferences() {
        val prefs = PreferenceManager.getDefaultSharedPreferences(this)

        val size = prefs.getString("text_size", "16")!!.toFloat()
        val textColor = Color.parseColor(prefs.getString("text_color", "#000000"))
        val bgColor = Color.parseColor(prefs.getString("bg_color", "#FFFFFF"))
        val bold = prefs.getBoolean("bold", false)
        val italic = prefs.getBoolean("italic", false)
        val alpha = prefs.getInt("alpha", 100) / 100f
        val rotation = prefs.getInt("rotation", 0).toFloat()

        textView.apply {
            textSize = size
            setTextColor(textColor)
            setBackgroundColor(bgColor)
            this.alpha = alpha
            this.rotation = rotation
            setTypeface(
                null,
                when {
                    bold && italic -> Typeface.BOLD_ITALIC
                    bold -> Typeface.BOLD
                    italic -> Typeface.ITALIC
                    else -> Typeface.NORMAL
                }
            )
        }
    }
}
