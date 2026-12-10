package com.example.task5.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.example.task5.R

// Archivo Black — для заголовков
val headingFontFamily = FontFamily(
    Font(
        resId = R.font.archivoblack,
        weight = FontWeight.Black
    )
)

// UnifrakturMaguntia — для декоративных заголовков
val displayFontFamily = FontFamily(
    Font(
        resId = R.font.unifrakturmaguntia,
        weight = FontWeight.Normal
    )
)

// Стандартные значения Material 3
val baseline = Typography()

// Пользовательская типографика
val AppTypography = Typography(

    // Декоративные заголовки
    displayLarge = baseline.displayLarge.copy(
        fontFamily = displayFontFamily
    ),
    displayMedium = baseline.displayMedium.copy(
        fontFamily = displayFontFamily
    ),
    displaySmall = baseline.displaySmall.copy(
        fontFamily = displayFontFamily
    ),

    // Обычные заголовки
    headlineLarge = baseline.headlineLarge.copy(
        fontFamily = headingFontFamily
    ),
    headlineMedium = baseline.headlineMedium.copy(
        fontFamily = headingFontFamily
    ),
    headlineSmall = baseline.headlineSmall.copy(
        fontFamily = headingFontFamily
    ),

    titleLarge = baseline.titleLarge.copy(
        fontFamily = headingFontFamily
    ),
    titleMedium = baseline.titleMedium.copy(
        fontFamily = headingFontFamily
    ),
    titleSmall = baseline.titleSmall.copy(
        fontFamily = headingFontFamily
    ),

    // Основной текст
    bodyLarge = baseline.bodyLarge,
    bodyMedium = baseline.bodyMedium,
    bodySmall = baseline.bodySmall,

    // Подписи и кнопки
    labelLarge = baseline.labelLarge,
    labelMedium = baseline.labelMedium,
    labelSmall = baseline.labelSmall
)