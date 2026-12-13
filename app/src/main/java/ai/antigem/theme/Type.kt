package ai.antigem.theme

import ai.antigem.R
import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/**
 * The app's modern UI font: Plus Jakarta Sans (SIL Open Font License, see third_party/plus-jakarta-sans/OFL.txt),
 * bundled as static weights so it works down to minSdk 24. Code and terminals keep their own monospace fonts; scripts
 * it does not cover (Devanagari, Arabic, CJK...) fall back to the system font glyph by glyph.
 */
val JakartaFontFamily = FontFamily(
  Font(R.font.jakarta_regular, FontWeight.Normal),
  Font(R.font.jakarta_italic, FontWeight.Normal, FontStyle.Italic),
  Font(R.font.jakarta_medium, FontWeight.Medium),
  Font(R.font.jakarta_semibold, FontWeight.SemiBold),
  Font(R.font.jakarta_bold, FontWeight.Bold),
)

// Material 3 sizes and line heights are kept (so no screen changes its layout); what changes is the font, the
// weights (clearer hierarchy: semibold headings, medium labels) and the letter spacing (Plus Jakarta Sans looks best tight on
// large text and neutral on body text).
val Typography =
  Typography(
    displayLarge = TextStyle(
      fontFamily = JakartaFontFamily, fontWeight = FontWeight.SemiBold,
      fontSize = 57.sp, lineHeight = 64.sp, letterSpacing = (-1.0).sp,
    ),
    displayMedium = TextStyle(
      fontFamily = JakartaFontFamily, fontWeight = FontWeight.SemiBold,
      fontSize = 45.sp, lineHeight = 52.sp, letterSpacing = (-0.8).sp,
    ),
    displaySmall = TextStyle(
      fontFamily = JakartaFontFamily, fontWeight = FontWeight.SemiBold,
      fontSize = 36.sp, lineHeight = 44.sp, letterSpacing = (-0.5).sp,
    ),
    headlineLarge = TextStyle(
      fontFamily = JakartaFontFamily, fontWeight = FontWeight.SemiBold,
      fontSize = 32.sp, lineHeight = 40.sp, letterSpacing = (-0.4).sp,
    ),
    headlineMedium = TextStyle(
      fontFamily = JakartaFontFamily, fontWeight = FontWeight.SemiBold,
      fontSize = 28.sp, lineHeight = 36.sp, letterSpacing = (-0.3).sp,
    ),
    headlineSmall = TextStyle(
      fontFamily = JakartaFontFamily, fontWeight = FontWeight.SemiBold,
      fontSize = 24.sp, lineHeight = 32.sp, letterSpacing = (-0.2).sp,
    ),
    titleLarge = TextStyle(
      fontFamily = JakartaFontFamily, fontWeight = FontWeight.SemiBold,
      fontSize = 22.sp, lineHeight = 28.sp, letterSpacing = (-0.2).sp,
    ),
    titleMedium = TextStyle(
      fontFamily = JakartaFontFamily, fontWeight = FontWeight.SemiBold,
      fontSize = 16.sp, lineHeight = 24.sp, letterSpacing = (-0.1).sp,
    ),
    titleSmall = TextStyle(
      fontFamily = JakartaFontFamily, fontWeight = FontWeight.Medium,
      fontSize = 14.sp, lineHeight = 20.sp, letterSpacing = 0.sp,
    ),
    bodyLarge = TextStyle(
      fontFamily = JakartaFontFamily, fontWeight = FontWeight.Normal,
      fontSize = 16.sp, lineHeight = 24.sp, letterSpacing = 0.sp,
    ),
    bodyMedium = TextStyle(
      fontFamily = JakartaFontFamily, fontWeight = FontWeight.Normal,
      fontSize = 14.sp, lineHeight = 20.sp, letterSpacing = 0.sp,
    ),
    bodySmall = TextStyle(
      fontFamily = JakartaFontFamily, fontWeight = FontWeight.Normal,
      fontSize = 12.sp, lineHeight = 16.sp, letterSpacing = 0.1.sp,
    ),
    labelLarge = TextStyle(
      fontFamily = JakartaFontFamily, fontWeight = FontWeight.Medium,
      fontSize = 14.sp, lineHeight = 20.sp, letterSpacing = 0.sp,
    ),
    labelMedium = TextStyle(
      fontFamily = JakartaFontFamily, fontWeight = FontWeight.Medium,
      fontSize = 12.sp, lineHeight = 16.sp, letterSpacing = 0.2.sp,
    ),
    labelSmall = TextStyle(
      fontFamily = JakartaFontFamily, fontWeight = FontWeight.Medium,
      fontSize = 11.sp, lineHeight = 16.sp, letterSpacing = 0.3.sp,
    ),
  )
