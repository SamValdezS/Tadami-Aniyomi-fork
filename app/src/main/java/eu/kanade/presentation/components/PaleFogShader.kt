package eu.kanade.presentation.components

import android.graphics.RuntimeShader
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.ui.graphics.ShaderBrush
import androidx.compose.ui.graphics.drawscope.DrawScope

/**
 * Isolates RuntimeShader (AGSL) usage for the "Pale Fog" background
 * (special_pale_fog, Rey del Amarillo y el Negro unlockable).
 * Prevents class validation crashes on devices below Android 13.
 *
 * Charcoal fog scene: slow, very-low-opacity gray fog drifting over a
 * near-black base, with faint crimson stars twinkling softly in the
 * fog cells. Tuning values are the locked "Pale Fog" preset.
 */
@RequiresApi(Build.VERSION_CODES.TIRAMISU)
internal class PaleFogShader private constructor() {

    private val shader = RuntimeShader(PALE_FOG_AGSL)
    private val brush = ShaderBrush(shader)

    /** Draw one GPU-driven pass of the pale fog background. */
    fun DrawScope.drawPaleFog(light: Boolean, time: Float) {
        synchronized(shader) {
            shader.setFloatUniform("u_resolution", size.width, size.height)
            shader.setFloatUniform("u_time", time)
            shader.setFloatUniform("u_light", if (light) 1f else 0f)
            shader.setFloatUniform("u_quality", 0f) // ECO preset (3-octave noise)
            drawRect(brush = brush)
        }
    }

    companion object {
        private var instance: PaleFogShader? = null

        fun getInstance(): PaleFogShader {
            return instance ?: synchronized(this) {
                instance ?: PaleFogShader().also { instance = it }
            }
        }
    }
}

// Keep in sync with the "Pale Fog" design language (see treasury_bg_pale_fog_desc).
private const val PALE_FOG_AGSL = """
uniform float2 u_resolution;
uniform float  u_time;
uniform float  u_light;
uniform float  u_quality;

// ---- locked "Pale Fog" preset ----
const float FOG_SPEED  = 0.016;
const float FOG_SCALE  = 2.6;
const float FOG_ALPHA  = 0.10;
const float STAR_SCALE = 7.0;
const float STAR_GATE  = 0.86;
const float VIGNETTE   = 0.30;
const float GRAIN      = 0.02;

float hash(float2 p){ p = fract(p * float2(123.34, 456.21)); p += dot(p, p + 45.32); return fract(p.x * p.y); }

float vnoise(float2 p){
    float2 i = floor(p);
    float2 f = fract(p);
    float a = hash(i);
    float b = hash(i + float2(1.0, 0.0));
    float c = hash(i + float2(0.0, 1.0));
    float d = hash(i + float2(1.0, 1.0));
    float2 u = f * f * (3.0 - 2.0 * f);
    return mix(a, b, u.x) + (c - a) * u.y * (1.0 - u.x) + (d - b) * u.x * u.y;
}

float fbm(float2 p){
    float v = 0.0;
    float a = 0.5;
    for (int i = 0; i < 5; i++) {
        if (u_quality < 0.5 && i >= 3) { break; }
        v += a * vnoise(p);
        p *= 2.02;
        a *= 0.5;
    }
    return v;
}

// Sparse cell-hash star field: tiny crimson points that twinkle softly.
float stars(float2 uv, float t){
    float2 p = uv * STAR_SCALE;
    float2 cell = floor(p);
    float2 f = fract(p) - 0.5;
    float h = hash(cell);
    float present = step(STAR_GATE, h);
    float phase = fract(h * 17.0) * 6.28318;
    float twinkle = 0.55 + 0.45 * sin(t * (0.6 + h * 1.8) + phase);
    float dotShape = smoothstep(0.16, 0.02, length(f));
    return present * twinkle * dotShape;
}

void main(){
    float2 uv = gl_FragCoord.xy / u_resolution.xy;
    uv.x *= u_resolution.x / u_resolution.y;
    float t = u_time;

    // Charcoal base with a faint warm-cool gradient.
    float3 darkBase = float3(0.051, 0.055, 0.071);
    float3 lightBase = float3(0.918, 0.902, 0.867);
    float3 base = mix(darkBase, lightBase, u_light);
    float3 col = base * (0.94 + 0.06 * uv.y);

    // Slow drifting fog: two rotated fbm layers multiplied, very low alpha.
    float2 fuv1 = uv * FOG_SCALE + float2(t * FOG_SPEED, t * FOG_SPEED * 0.35);
    float2 fuv2 = uv * (FOG_SCALE * 1.7) + float2(-t * FOG_SPEED * 0.6, t * FOG_SPEED * 0.22);
    float fog1 = fbm(fuv1);
    float fog2 = fbm(fuv2);
    float fog = fog1 * fog2 * 2.2;
    float fogStrength = mix(FOG_ALPHA, FOG_ALPHA * 0.6, u_light);
    float3 fogColor = mix(float3(0.62, 0.647, 0.69), float3(0.93, 0.925, 0.91), u_light);
    col = mix(col, fogColor, fog * fogStrength);

    // Faint crimson stars adrift in the fog.
    float star = stars(uv, t);
    float3 starA = float3(0.541, 0.141, 0.157); // #8A2428
    float3 starB = float3(0.698, 0.227, 0.259); // #B23A42
    float3 starColor = mix(starA, starB, fract(hash(floor(uv * STAR_SCALE)) * 31.0));
    col += starColor * star * mix(0.22, 0.08, u_light);

    // Vignette + subtle grain for a tarot-card feel.
    float2 centered = uv - 0.5;
    float vign = 1.0 - dot(centered, centered) * VIGNETTE * 2.0;
    col *= vign;
    col += (hash(uv * (t + 100.0)) - 0.5) * GRAIN;

    gl_FragColor = float4(col, 1.0);
}
"""
