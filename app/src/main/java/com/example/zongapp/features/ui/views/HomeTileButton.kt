package com.example.zongapp.features.ui.views

import android.content.Context
import android.content.res.ColorStateList
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.util.AttributeSet
import android.view.LayoutInflater
import androidx.core.content.withStyledAttributes
import com.example.zongapp.R
import com.example.zongapp.data.utils.toDp
import com.example.zongapp.databinding.ItemHomeMainBinding
import com.google.android.material.card.MaterialCardView
import androidx.core.graphics.toColorInt

class HomeTileButton @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null, defStyleAttr: Int = 0
) : MaterialCardView(context, attrs, defStyleAttr) {

    private val binding: ItemHomeMainBinding =
        ItemHomeMainBinding.inflate(LayoutInflater.from(context), this, true)

    init {
        cardElevation = 0f
        setCardBackgroundColor(Color.TRANSPARENT)
        strokeWidth = 1.toDp(context)
        radius = 24.toDp(context).toFloat()
        context.withStyledAttributes(
            attrs,
            R.styleable.HomeTileButton,
            defStyleAttr,
            R.style.Theme_ZongApp
        ) {
            binding.itemTitle.text = getString(R.styleable.HomeTileButton_tile_title)
            binding.itemDes.text = getString(R.styleable.HomeTileButton_tile_des)
            binding.imageView.setImageResource(
                getResourceId(
                    R.styleable.HomeTileButton_tile_icon,
                    R.drawable.call_icon
                )
            )
            val sColor = getColor(R.styleable.HomeTileButton_strokeColor, "#FCE4EC".toColorInt())
            setStrokeColor(ColorStateList.valueOf(sColor))

            val startColor =
                getColor(R.styleable.HomeTileButton_tile_StartColor, "#FFF5F8".toColorInt())
            val endColor = Color.WHITE

            val gradientDrawable =
                GradientDrawable(
                    GradientDrawable.Orientation.TOP_BOTTOM, intArrayOf(
                        startColor,
                        endColor
                    )
                )
            binding.root.background = gradientDrawable
        }
    }
}