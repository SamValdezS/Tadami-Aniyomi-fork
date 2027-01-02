package eu.kanade.presentation.theme.colorscheme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/**
 * Colors for the Yellow & Black Sovereign theme.
 *
 * Victorian/tarot palette: charcoal-black surfaces with a slight blue cast,
 * aged-gold hierarchy, fog-gray secondary, warm-bone text, and a muted
 * crimson reserved for errors. The light fallback keeps the parchment
 * background, near-black ink, and the same aged-gold primary.
 */
internal object YellowBlackSovereignColorScheme : BaseColorScheme() {

    override val darkScheme = darkColorScheme(
        primary = Color(0xFFC4A25A),
        onPrimary = Color(0xFF221A08),
        primaryContainer = Color(0xFF3D3317),
        onPrimaryContainer = Color(0xFFEFDCA8),
        inversePrimary = Color(0xFFC4A25A),

        secondary = Color(0xFF9EA5B0),
        onSecondary = Color(0xFF171A20),
        secondaryContainer = Color(0xFF2C303A),
        onSecondaryContainer = Color(0xFFDCE0E8),

        tertiary = Color(0xFF7C86A0),
        onTertiary = Color(0xFF12141C),
        tertiaryContainer = Color(0xFF262B3A),
        onTertiaryContainer = Color(0xFFCBD2E2),

        background = Color(0xFF0D0E12),
        onBackground = Color(0xFFEFECE4),
        surface = Color(0xFF171920),
        onSurface = Color(0xFFEFECE4),
        surfaceVariant = Color(0xFF232631),
        onSurfaceVariant = Color(0xFFBFC4CE),
        surfaceTint = Color(0xFFC4A25A),
        inverseSurface = Color(0xFFE6E3DA),
        inverseOnSurface = Color(0xFF1A1C23),

        outline = Color(0xFF6F7581),
        outlineVariant = Color(0xFF343845),

        error = Color(0xFF8A2428),
        onError = Color(0xFFF7E6E3),
        errorContainer = Color(0xFF4C1619),
        onErrorContainer = Color(0xFFFFDAD5),

        scrim = Color(0xFF000000),

        surfaceDim = Color(0xFF0B0C10),
        surfaceBright = Color(0xFF242736),
        surfaceContainerLowest = Color(0xFF08090C),
        surfaceContainerLow = Color(0xFF13151B),
        surfaceContainer = Color(0xFF171920),
        surfaceContainerHigh = Color(0xFF1D202A),
        surfaceContainerHighest = Color(0xFF232633),
    )

    override val lightScheme = lightColorScheme(
        primary = Color(0xFFC4A25A),
        onPrimary = Color(0xFF241C08),
        primaryContainer = Color(0xFFF3E4B9),
        onPrimaryContainer = Color(0xFF3B2F0F),
        inversePrimary = Color(0xFFC4A25A),

        secondary = Color(0xFF5C6470),
        onSecondary = Color(0xFFF6F5F0),
        secondaryContainer = Color(0xFFDCE0E7),
        onSecondaryContainer = Color(0xFF2B2F38),

        tertiary = Color(0xFF59637A),
        onTertiary = Color(0xFFF3F5FA),
        tertiaryContainer = Color(0xFFD9DEEA),
        onTertiaryContainer = Color(0xFF222839),

        background = Color(0xFFEAE6DD),
        onBackground = Color(0xFF181A20),
        surface = Color(0xFFEAE6DD),
        onSurface = Color(0xFF181A20),
        surfaceVariant = Color(0xFFDFDBCF),
        onSurfaceVariant = Color(0xFF4B4F59),
        surfaceTint = Color(0xFFC4A25A),
        inverseSurface = Color(0xFF2E3039),
        inverseOnSurface = Color(0xFFF1EEE5),

        outline = Color(0xFF7B7F89),
        outlineVariant = Color(0xFFC6C2B5),

        error = Color(0xFF8A2428),
        onError = Color(0xFFFFFFFF),
        errorContainer = Color(0xFFF4D6D2),
        onErrorContainer = Color(0xFF3A0A0C),

        scrim = Color(0xFF000000),

        surfaceDim = Color(0xFFD9D5C9),
        surfaceBright = Color(0xFFFBF8F0),
        surfaceContainerLowest = Color(0xFFFFFEFA),
        surfaceContainerLow = Color(0xFFF4F1E8),
        surfaceContainer = Color(0xFFEEEAE0),
        surfaceContainerHigh = Color(0xFFE8E4D9),
        surfaceContainerHighest = Color(0xFFE1DDD0),
    )
}
