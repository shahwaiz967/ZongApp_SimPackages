package com.example.zongapp.features.ui.views

import android.content.Context
import android.graphics.drawable.Drawable
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.LinearLayout
import com.example.zongapp.R
import com.example.zongapp.databinding.HeaderLayoutItemBinding
import androidx.core.content.withStyledAttributes
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.navigation.findNavController
import com.example.zongapp.data.utils.beVisibleIf

class TitleLayout @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : LinearLayout(context, attrs, defStyleAttr) {
    private val binding: HeaderLayoutItemBinding =
        HeaderLayoutItemBinding.inflate(LayoutInflater.from(context), this, true)

    var des: String? = null
        set(value) {
            field = value
            binding.tvDes.beVisibleIf(!value.isNullOrEmpty())
            binding.tvDes.text = value
        }
    var title: String? = null
        set(value) {
            field = value
            binding.tvTitle.text = value
        }
    var menuButton: Int? = null
        set(value) {
            field = value
            binding.btnMenu.beVisibleIf(value != null && value != 0)
            if (value != null)
                binding.btnMenu.setImageResource(value)
        }


    var onMenuClick: (() -> Unit)? = null

    init {
        orientation = VERTICAL
        ViewCompat.setOnApplyWindowInsetsListener(this) { v, inset ->
            val insetsPadding = inset.getInsets(WindowInsetsCompat.Type.systemBars())
            v.updatePadding(top = insetsPadding.top, bottom = insetsPadding.bottom)
            inset
        }
        binding.btnBack.setOnClickListener {
            findNavController().popBackStack()
        }
        binding.btnMenu.setOnClickListener {
            onMenuClick?.invoke()
        }
        context.withStyledAttributes(
            set = attrs,
            attrs = R.styleable.TitleLayout,
            defStyleAttr = defStyleAttr,
            defStyleRes = R.style.Theme_ZongApp
        ) {
            title = getString(R.styleable.TitleLayout_title)
            des = getString(R.styleable.TitleLayout_des)
            binding.btnBack.beVisibleIf(
                getBoolean(
                    R.styleable.TitleLayout_shouldShowBackButton,
                    true
                )
            )
            menuButton = getResourceId(
                R.styleable.TitleLayout_menuButton,
                0
            )

        }

    }
}