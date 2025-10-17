package com.example.perfumeriacarlos.lifecycle

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.perfumeriacarlos.databinding.ActivityLifecycleBinding

class LifecycleActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLifecycleBinding
    private val states = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityLifecycleBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val savedStates = savedInstanceState?.getStringArrayList(KEY_STATES)
        if (savedStates != null) {
            states.addAll(savedStates)
            renderStates()
        }

        binding.buttonClearLifecycle.setOnClickListener {
            states.clear()
            renderStates()
        }

        appendState("onCreate")
    }

    override fun onStart() {
        super.onStart()
        appendState("onStart")
    }

    override fun onResume() {
        super.onResume()
        appendState("onResume")
    }

    override fun onPause() {
        appendState("onPause")
        super.onPause()
    }

    override fun onStop() {
        appendState("onStop")
        super.onStop()
    }

    override fun onDestroy() {
        appendState("onDestroy")
        super.onDestroy()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putStringArrayList(KEY_STATES, ArrayList(states))
        super.onSaveInstanceState(outState)
    }

    private fun appendState(state: String) {
        states.add(state)
        renderStates()
    }

    private fun renderStates() {
        binding.textLifecycleState.text = if (states.isEmpty()) "" else states.joinToString("\n")
        binding.scrollLifecycle.post {
            binding.scrollLifecycle.fullScroll(View.FOCUS_DOWN)
        }
    }

    companion object {
        private const val KEY_STATES = "lifecycle_states"
    }
}
