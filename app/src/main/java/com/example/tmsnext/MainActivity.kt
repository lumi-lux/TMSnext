package com.example.tmsnext

import android.graphics.Color
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.example.tmsnext.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val const = "MyApp"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initUI()
    }
    private fun initUI() {
        binding.loadingIndicator.startAnimation()

        binding.startButton.setOnClickListener {
            if (binding.loadingIndicator.isAnimationRunning()) {
                binding.loadingIndicator.stopAnimation()
            } else {
                binding.loadingIndicator.startAnimation()
            }
        }
    }

    private fun changeIndicatorParams() {
        binding.loadingIndicator.strokeWidth = 10f
        binding.loadingIndicator.circleRadius = 70f
        binding.loadingIndicator.color = Color.GREEN
        binding.loadingIndicator.invalidate()
    }

    override fun onResume() {
        super.onResume()
        Log.i(const, "resume")
    }

    override fun onRestart() {
        super.onRestart()
        Log.i(const, "restart")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.i(const, "destroy")
        binding.loadingIndicator.stopAnimation()
    }

    override fun onStart() {
        super.onStart()
        Log.i(const, "start")
    }

    override fun onStop() {
        super.onStop()
        Log.i(const, "stop")
    }
}