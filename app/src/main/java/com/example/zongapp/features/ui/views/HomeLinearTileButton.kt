package com.example.zongapp.features.ui.views

import android.content.Context
import android.content.res.ColorStateList
import android.graphics.Color
import android.util.AttributeSet
import android.view.LayoutInflater
import androidx.core.content.withStyledAttributes
import androidx.core.graphics.toColorInt
import com.example.zongapp.R
import com.example.zongapp.data.utils.toDp
import com.example.zongapp.databinding.ItemHomeSecondBinding
import com.google.android.material.card.MaterialCardView

class HomeLinearTileButton @JvmOverloads constructor(context: Context, attrs: AttributeSet? = null, defStyleAttr: Int = 0)
    : MaterialCardView(context, attrs, defStyleAttr) {

        private val binding : ItemHomeSecondBinding =
            ItemHomeSecondBinding.inflate(LayoutInflater.from(context), this, true)

    init {
        cardElevation = 0f
        setCardBackgroundColor(Color.TRANSPARENT)
        strokeWidth = 1.toDp(context)
        radius = 24.toDp(context).toFloat()

        context.withStyledAttributes(
            attrs,
            R.styleable.HomeLinearTileButton,
            defStyleAttr,
            R.style.Theme_ZongApp
        ){
            binding.tvTitle.text = getString(R.styleable.HomeLinearTileButton_linear_tile_title)
            binding.tvSubtitle.text = getString(R.styleable.HomeLinearTileButton_linear_tile_des)
            binding.ivMainIcon.setImageResource(getResourceId(R.styleable.HomeLinearTileButton_linear_tile_icon,
                R.drawable.speed_icon))

            val strokeColor = getColor(R.styleable.HomeLinearTileButton_linear_strokeColor, "#FCE4EC".toColorInt())
            setStrokeColor(ColorStateList.valueOf(strokeColor))

            val backColor = getColor(R.styleable.HomeLinearTileButton_tile_BackColor, "#FFF2F6".toColorInt())
            binding.root.backgroundTintList = ColorStateList.valueOf(backColor)
        }
    }
}