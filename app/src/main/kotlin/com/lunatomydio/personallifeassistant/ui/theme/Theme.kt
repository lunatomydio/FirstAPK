package com.lunatomydio.personallifeassistant.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColors =
    lightColorScheme(
        primary = KitchenSageStrong,
        onPrimary = CreamSurface,

        secondary = WardrobeLavenderStrong,
        onSecondary = CreamSurface,

        tertiary = ClothesPinkStrong,
        onTertiary = CreamSurface,

        background = CreamBackground,
        onBackground = WarmBrown,

        surface = CreamSurface,
        onSurface = WarmBrown,

        surfaceVariant = CatPeach,
        onSurfaceVariant = SoftBrown,

        error = AttentionCoral,
        onError = CreamSurface
    )

private val DarkColors =
    darkColorScheme(
        primary = KitchenSage,
        onPrimary = DarkBackground,

        secondary = WardrobeLavender,
        onSecondary = DarkBackground,

        tertiary = ClothesPink,
        onTertiary = DarkBackground,

        background = DarkBackground,
        onBackground = DarkText,

        surface = DarkSurface,
        onSurface = DarkText,

        surfaceVariant = DarkSurface,
        onSurfaceVariant = DarkText,

        error = AttentionCoral
    )

@Composable
fun PersonalLifeAssistantTheme(
    darkTheme: Boolean =
        isSystemInDarkTheme(),

    // Keep our own visual identity instead of
    // replacing it with the phone wallpaper colors.
    dynamicColor: Boolean = false,

    content: @Composable () -> Unit
) {
    val colorScheme =
        when {
            dynamicColor &&
                Build.VERSION.SDK_INT >=
                Build.VERSION_CODES.S -> {

                val context =
                    LocalContext.current

                if (darkTheme) {
                    dynamicDarkColorScheme(
                        context
                    )
                } else {
                    dynamicLightColorScheme(
                        context
                    )
                }
            }

            darkTheme ->
                DarkColors

            else ->
                LightColors
        }

    val view =
        LocalView.current

    if (!view.isInEditMode) {
        val window =
            (view.context as Activity)
                .window

        window.statusBarColor =
            colorScheme.background.toArgb()

        WindowCompat
            .getInsetsController(
                window,
                view
            )
            .isAppearanceLightStatusBars =
            !darkTheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}