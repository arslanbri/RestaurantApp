package de.hdmstuttgart.liste.DetailActivity

import android.content.Context
import android.graphics.*
import android.os.Parcel
import android.os.Parcelable
import android.util.AttributeSet
import android.view.View

class PieChartView(context: Context, attrs: AttributeSet? = null) : View(context, attrs) {
    private val paint = Paint().apply {
        style = Paint.Style.STROKE
        isAntiAlias = true
        strokeWidth = 60f
        strokeCap = Paint.Cap.BUTT

    }

    private val textPaint = Paint().apply {
        color = Color.BLACK
        textSize = 50f
        textAlign = Paint.Align.LEFT
        isAntiAlias = true
    }

    private var data = listOf(
        Segment("Kohlenhydrate", 22f, Color.parseColor("#FCA053")),
        Segment("Protein", 22f, Color.parseColor("#1C536B")),
        Segment("Fett", 56f, Color.parseColor("#A2E0F0"))
    )

    fun setSegments(segments: List<Segment>) {
        data = segments
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val width = width.toFloat()
        val height = height.toFloat()
        val diameter = Math.min(width, height) * 0.6f
        val left = 50f
        val top = (height - diameter) / 2
        val rect = RectF(left, top, left + diameter, top + diameter)

        var startAngle = -90f

        for (segment in data) {
            paint.color = segment.color
            val sweepAngle = 360f * (segment.value / 100f)
            canvas.drawArc(rect, startAngle, sweepAngle, false, paint)
            startAngle += sweepAngle
        }

        val legendX = left + diameter + 100
        var legendY = top + diameter / 4
        val legendSpacing = 80f
        val circleRadius = 25f

        for (segment in data) {
            paint.color = segment.color
            paint.style = Paint.Style.FILL
            canvas.drawCircle(legendX, legendY, circleRadius, paint)
            paint.style = Paint.Style.STROKE
            canvas.drawText(segment.label, legendX + 40, legendY + 10, textPaint)
            canvas.drawText(
                "${segment.value.toInt()}%",
                legendX + 400,
                legendY + 10,
                textPaint
            )
            legendY += legendSpacing
        }
    }

    data class Segment(val label: String, val value: Float, val color: Int) : Parcelable {
        constructor(parcel: Parcel) : this(
            parcel.readString()!!,
            parcel.readFloat(),
            parcel.readInt()
        )

        override fun writeToParcel(parcel: Parcel, flags: Int) {
            parcel.writeString(label)
            parcel.writeFloat(value)
            parcel.writeInt(color)
        }

        override fun describeContents(): Int {
            return 0
        }

        companion object CREATOR : Parcelable.Creator<Segment> {
            override fun createFromParcel(parcel: Parcel): Segment {
                return Segment(parcel)
            }

            override fun newArray(size: Int): Array<Segment?> {
                return arrayOfNulls(size)
            }
        }
    }
}