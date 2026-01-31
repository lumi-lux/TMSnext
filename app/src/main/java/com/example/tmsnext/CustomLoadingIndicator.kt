package com.example.tmsnext

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.util.AttributeSet
import android.view.View
import android.animation.ValueAnimator

class CustomLoadingIndicator(context: Context, attrs: AttributeSet? = null) : View(context, attrs) {

    var strokeWidth = 5f
    var circleRadius = 50f
    var color = Color.BLUE
    private var progress = 0f
    private lateinit var animator: ValueAnimator

    init {
        isClickable = true
        isFocusable = true
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val paint = Paint().apply {
            style = Paint.Style.STROKE
            strokeWidth = strokeWidth
            color = this@CustomLoadingIndicator.color
            isAntiAlias = true
        }

        val centerX = width / 2f
        val centerY = height / 2f

        val rect = RectF(
            centerX - circleRadius,
            centerY - circleRadius,
            centerX + circleRadius,
            centerY + circleRadius
        )

        canvas.drawArc(
            rect,
            -90f,
            progress,
            false,
            paint
        )
    }

    fun startAnimation() {
        animator = ValueAnimator.ofFloat(0f, 360f)
        animator.duration = 1200
        animator.repeatCount = ValueAnimator.INFINITE

        animator.addUpdateListener { animation ->
            progress = animation.animatedValue as Float
            invalidate()
        }
        animator.start()
    }

    fun stopAnimation() {
        animator.cancel()
    }

    fun isAnimationRunning(): Boolean {
        return animator.isRunning
    }
}