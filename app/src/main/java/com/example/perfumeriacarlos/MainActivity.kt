package com.example.perfumeriacarlos

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.perfumeriacarlos.catalog.CatalogActivity
import com.example.perfumeriacarlos.experience.FragmentHostActivity
import com.example.perfumeriacarlos.databinding.ActivityMainBinding
import com.example.perfumeriacarlos.legacy.ListViewActivity
import com.example.perfumeriacarlos.lifecycle.LifecycleActivity
import com.example.perfumeriacarlos.preferences.PreferencesActivity

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupNavigation()
    }

    private fun setupNavigation() = with(binding) {
        buttonLifecycle.setOnClickListener {
            startActivity(Intent(this@MainActivity, LifecycleActivity::class.java))
        }
        buttonForm.setOnClickListener {
            startActivity(Intent(this@MainActivity, PreferencesActivity::class.java))
        }
        buttonList.setOnClickListener {
            startActivity(Intent(this@MainActivity, ListViewActivity::class.java))
        }
        buttonFragment.setOnClickListener {
            startActivity(Intent(this@MainActivity, FragmentHostActivity::class.java))
        }
        buttonCatalog.setOnClickListener {
            startActivity(Intent(this@MainActivity, CatalogActivity::class.java))
        }
    }
}
