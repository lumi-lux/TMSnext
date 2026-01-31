package com.example.tmsnext

import android.animation.Animator
import android.animation.ValueAnimator
import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.util.AttributeSet
import android.view.View
import com.example.tmsnext.R
import kotlin.math.min

class CircleProgressView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : View(context, attrs) {
    private var progress = 0f
    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.BLACK
        textSize = 48f
        textAlign = Paint.Align.CENTER
    }
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
    }
    private var colorLow = Color.RED
    private var colorMedium = Color.YELLOW
    private var colorHigh = Color.GREEN
    private var textColor = Color.BLACK
    private var strokeWidth = 30f

    // =======================
    // DRAW AREA
    // =======================
    private val rect = RectF()

    // =======================
    // ANIMATION
    // =======================
    private var animator: ValueAnimator? = null

    init {
        context.theme.obtainStyledAttributes(
            attrs,
            R.styleable.CircleProgressView,
            0,
            0
        ).apply {
            try {
                colorLow = getColor(
                    R.styleable.CircleProgressView_colorLow,
                    Color.RED
                )
                colorMedium = getColor(
                    R.styleable.CircleProgressView_colorMedium,
                    Color.YELLOW
                )
                colorHigh = getColor(
                    R.styleable.CircleProgressView_colorHigh,
                    Color.GREEN
                )
                textColor = getColor(
                    R.styleable.CircleProgressView_textColor,
                    Color.BLACK
                )
                strokeWidth = getDimension(
                    R.styleable.CircleProgressView_strokeWidth,
                    30f
                )

                paint.strokeWidth = strokeWidth
                textPaint.color = textColor
            } finally {
                recycle()
            }
        }
    }

    // =======================
    // SIZE
    // =======================
    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)

        val size = min(w, h)
        val padding = paint.strokeWidth / 2

        rect.set(
            padding,
            padding,
            size - padding,
            size - padding
        )
    }

    // =======================
    // DRAW
    // =======================
    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val safeProgress = progress.coerceIn(0f, 100f)
        paint.color = getColorForProgress(safeProgress)

        canvas.drawArc(
            rect,
            -90f,
            safeProgress * 3.6f,
            false,
            paint
        )

        val text = "${safeProgress.toInt()}%"
        val x = width / 2f
        val y = height / 2f - (textPaint.descent() + textPaint.ascent()) / 2

        canvas.drawText(text, x, y, textPaint)
    }

    // =======================
    // ANIMATION API
    // =======================
    fun startLoopAnimation() {
        animator?.cancel()

        animator = ValueAnimator.ofFloat(0f, 100f).apply {
            duration = 1500

            addUpdateListener {
                progress = it.animatedValue as Float
                invalidate()
            }

            addListener(object : Animator.AnimatorListener {
                override fun onAnimationStart(animation: Animator) {}

                override fun onAnimationEnd(animation: Animator) {
                    // перезапуск
                    startLoopAnimation()
                }

                override fun onAnimationCancel(animation: Animator) {}

                override fun onAnimationRepeat(animation: Animator) {}
            })

            start()
        }
    }

    // =======================
    // COLOR LOGIC
    // =======================
    private fun getColorForProgress(progress: Float): Int =
        when {
            progress < 30f -> colorLow
            progress < 70f -> colorMedium
            else -> colorHigh
        }

    // =======================
    // MEASURE (SQUARE VIEW)
    // =======================
    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        val size = min(
            MeasureSpec.getSize(widthMeasureSpec),
            MeasureSpec.getSize(heightMeasureSpec)
        )
        setMeasuredDimension(size, size)
    }
    override fun onDetachedFromWindow() {
        super.onDetachedFromWindow()
        animator?.cancel()
    }
}

//Я реализовала кастомный View — круглый прогресс-бар,
//который рисуется через Canvas, анимируется с помощью ValueAnimator,
//меняет цвет в зависимости от прогресса,
//поддерживает кастомные XML-атрибуты и корректно обрабатывает изменение размера.