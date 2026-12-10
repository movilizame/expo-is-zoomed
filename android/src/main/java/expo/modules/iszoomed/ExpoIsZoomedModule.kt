package expo.modules.iszoomed

import expo.modules.kotlin.modules.Module
import expo.modules.kotlin.modules.ModuleDefinition
import android.os.Build
import android.util.DisplayMetrics

class ExpoIsZoomedModule : Module() {
  override fun definition() = ModuleDefinition {
    Name("ExpoIsZoomed")

    Function("isZoomedDisplay") {
      false
    }

    Function("displayZoomFactor") {
      readDisplayZoomFactor()
    }

    Function("getDeviceModel") {
      val manufacturer = Build.MANUFACTURER
        .trim()
        .replaceFirstChar { it.uppercase() }
      val model = Build.MODEL.trim()
      when {
        model.isEmpty() -> manufacturer.ifEmpty { "Unknown" }
        manufacturer.isEmpty() -> model
        model.lowercase().startsWith(manufacturer.lowercase()) -> model
        else -> "$manufacturer $model"
      }
    }
  }

  private fun readDisplayZoomFactor(): Double {
    val current = appContext.reactContext?.resources?.displayMetrics?.densityDpi ?: return 1.0
    val stable = DisplayMetrics.DENSITY_DEVICE_STABLE
    if (current <= 0 || stable <= 0) {
      return 1.0
    }
    val factor = current.toDouble() / stable.toDouble()
    return if (factor > 1.0) factor else 1.0
  }
}
