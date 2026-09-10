package com.example.zongapp.features.ui.views

import android.content.Context
import android.content.res.ColorStateList
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.util.AttributeSet
import android.view.LayoutInflater
import androidx.core.content.withStyledAttributes
import androidx.core.graphics.toColorInt
import com.example.zongapp.R
import com.example.zongapp.data.utils.toDp
import com.example.zongapp.databinding.FourgHomeTileItemBinding
import com.example.zongapp.databinding.Item4gSettingBinding
import com.google.android.material.card.MaterialCardView

class FourGHomeTileButton @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null, defStyleAttr: Int = 0
) : MaterialCardView(context, attrs, defStyleAttr) {
    private val binding : FourgHomeTileItemBinding =
        FourgHomeTileItemBinding.inflate(LayoutInflater.from(context), this, true)

    init {

        cardElevation = 0f
        setCardBackgroundColor(Color.TRANSPARENT)
        strokeWidth = 1.toDp(context)
        radius = 24.toDp(context).toFloat()
        context.withStyledAttributes(
            attrs,
            R.styleable.FourGHomeTileButton,
            defStyleAttr,
            R.style.Theme_ZongApp
        ) {
            binding.itemTitle.text = getString(R.styleable.FourGHomeTileButton_fourG_title)
            binding.itemDes.text = getString(R.styleable.FourGHomeTileButton_fourG_des)
            binding.imageView.setImageResource(
                getResourceId(
                    R.styleable.FourGHomeTileButton_fourG_icon,
                    R.drawable.icon_signal_strength
                )
            )
            val sColor = getColor(R.styleable.FourGHomeTileButton_fourG_strokeColor, "#FCE7F3".toColorInt())
            setStrokeColor(ColorStateList.valueOf(sColor))


            val backColor = getColor(R.styleable.FourGHomeTileButton_fourG_backColor, Color.WHITE)
            binding.root.backgroundTintList = ColorStateList.valueOf(backColor)
        }
    }
}