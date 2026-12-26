package com.ichigoadam.jarvis.core

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import com.ichigoadam.jarvis.integration.JarvisAccessibilityService

/** Launches an installed app directly through PackageManager; no Accessibility required. */
class PackageAppLauncher(context: Context) : AppLauncher {
    private val appContext = context.applicationContext

    override fun open(intent: JarvisIntent.OpenApp): CommandResult {
        if (intent.packageName.isBlank()) {
            return CommandResult(true, "اسم حزمة التطبيق غير صالح")
        }

        // Android 10+ silently blocks activity starts from the background.
        // An enabled accessibility service is exempt, so use it when connected.
        if (JarvisAccessibilityService.openSupportedApp(intent.label)) {
            return CommandResult(true, "جاري فتح ${intent.label}")
        }

        return try {
            val launchIntent = appContext.packageManager
                .getLaunchIntentForPackage(intent.packageName)
                ?: return CommandResult(
                    true,
                    "تطبيق ${intent.label} غير مثبت أو لا يتيح التشغيل"
                )

            launchIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            appContext.startActivity(launchIntent)
            CommandResult(true, "لو ${intent.label} مفتحش، فعّل التحكم في التطبيقات")
        } catch (_: ActivityNotFoundException) {
            CommandResult(true, "تعذر العثور على شاشة تشغيل ${intent.label}")
        } catch (_: SecurityException) {
            CommandResult(true, "النظام منع تشغيل ${intent.label}")
        } catch (_: Exception) {
            CommandResult(true, "حدث خطأ أثناء محاولة فتح ${intent.label}")
        }
    }
}