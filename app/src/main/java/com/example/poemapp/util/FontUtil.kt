package com.example.poemapp.util

import android.app.Activity
import android.content.res.Configuration

/**
 * 字号（字体缩放）工具
 *
 * 原理：Android 里 sp 单位的字号 = dp × fontScale
 *       把 fontScale 从 1.0 改大 → 所有用 sp 的文字一起变大
 *
 * 用法：
 *   ① 每个 Activity 的 onCreate 第一行（必须在 super.onCreate 之前）调 FontUtil.apply(this)
 *   ② 用户改字号后：写数据库 + 更新 FontUtil.scale + recreate()
 */
object FontUtil {

    // 三档（1.0 = 系统默认）
    const val SMALL = 0.9f
    const val NORMAL = 1.0f
    const val LARGE = 1.15f

    /**
     * 当前字号。启动时从数据库读一次，放这里。
     * 页面创建前就能直接用，不用查库。
     */
    var scale: Float = NORMAL

    /**
     * 套用字号。必须在 super.onCreate() 之前调用！
     * 因为它改的是"页面创建时的配置"。
     *
     * 注意：这里读的是 applicationContext 的 resources，
     * 不能读 activity.resources —— 一旦读了 Activity 的 resources，
     * applyOverrideConfiguration 就会抛 IllegalStateException。
     */
    fun apply(activity: Activity) {
        val config = Configuration(activity.applicationContext.resources.configuration)
        config.fontScale = scale
        activity.applyOverrideConfiguration(config)
    }
}
