package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val SacredGreenGoldColorScheme = darkColorScheme(
  primary = DivineGold,
  onPrimary = TextDarkGreen,
  primaryContainer = BrightJade,
  onPrimaryContainer = TextMintWhite,
  secondary = SoftGold,
  onSecondary = TextDarkGreen,
  tertiary = GlowingGreen,
  onTertiary = TextDarkGreen,
  background = DeepEmerald,
  onBackground = TextMintWhite,
  surface = MysticalJade,
  onSurface = TextMintWhite,
  surfaceVariant = BrightJade,
  onSurfaceVariant = TextMintWhite,
  outline = SoftGold,
  error = RedAccent
)

@Composable
fun MyApplicationTheme(
  content: @Composable () -> Unit,
) {
  MaterialTheme(
    colorScheme = SacredGreenGoldColorScheme,
    typography = Typography,
    content = content
  )
}
