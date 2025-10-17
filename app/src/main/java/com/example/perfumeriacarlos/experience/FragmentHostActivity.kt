package com.example.perfumeriacarlos.experience

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.commit
import com.example.perfumeriacarlos.databinding.ActivityFragmentHostBinding

class FragmentHostActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFragmentHostBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityFragmentHostBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.buttonAddFragment.setOnClickListener { addFragmentIfNeeded() }
        binding.buttonReplaceFragment.setOnClickListener { replaceFragment() }
        binding.buttonRemoveFragment.setOnClickListener { removeFragment() }
    }

    private fun addFragmentIfNeeded() {
        val existing = supportFragmentManager.findFragmentByTag(ExperienceFragment.TAG)
        if (existing == null) {
            supportFragmentManager.commit {
                add(binding.fragmentContainer.id, ExperienceFragment.newInstance(), ExperienceFragment.TAG)
            }
        }
    }

    private fun replaceFragment() {
        supportFragmentManager.commit {
            replace(binding.fragmentContainer.id, ExperienceFragment.newInstance(), ExperienceFragment.TAG)
        }
    }

    private fun removeFragment() {
        val fragment = supportFragmentManager.findFragmentByTag(ExperienceFragment.TAG) ?: return
        supportFragmentManager.commit {
            remove(fragment)
        }
    }
}
