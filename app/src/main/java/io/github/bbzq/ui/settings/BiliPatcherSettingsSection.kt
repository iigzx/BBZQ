package io.github.bbzq.ui.settings

import android.view.View
import io.github.bbzq.ModuleSettings
import io.github.bbzq.R

/**
 * 「Bili-Patcher」设置区块。
 *
 * 这些开关不参与 BBZQ 的 hook 逻辑，而是给「静态改包后的 BiliPatcherBridge」读的：
 * 宿主 APK 里被改的 smali 通过 BiliPatcherBridge 读同名 prefs 键（bbzq_settings）。
 * 键名与 BiliPatcherBridge 一致（bp_*）。
 */
internal fun SettingsContentFactory.biliPatcherRows(): List<View> = listOf(
    createSwitchRow(
        context.getString(R.string.bp_dev_panel_title),
        context.getString(R.string.bp_dev_panel_summary),
        ModuleSettings.KEY_BP_DEV_PANEL,
        false,
    ),
    createSwitchRow(
        context.getString(R.string.bp_verbose_log_title),
        context.getString(R.string.bp_verbose_log_summary),
        ModuleSettings.KEY_BP_VERBOSE_LOG,
        false,
    ),
    createSwitchRow(
        context.getString(R.string.bp_telemetry_off_title),
        context.getString(R.string.bp_telemetry_off_summary),
        ModuleSettings.KEY_BP_TELEMETRY_OFF,
        true,
    ),
    createSwitchRow(
        context.getString(R.string.bp_boot_opt_title),
        context.getString(R.string.bp_boot_opt_summary),
        ModuleSettings.KEY_BP_BOOT_OPT,
        true,
    ),
    createSwitchRow(
        context.getString(R.string.bp_ads_off_title),
        context.getString(R.string.bp_ads_off_summary),
        ModuleSettings.KEY_BP_ADS_OFF,
        true,
    ),
    createSwitchRow(
        context.getString(R.string.bp_pause_ad_off_title),
        context.getString(R.string.bp_pause_ad_off_summary),
        ModuleSettings.KEY_BP_PAUSE_AD_OFF,
        true,
    ),
    createSwitchRow(
        context.getString(R.string.bp_private_storage_title),
        context.getString(R.string.bp_private_storage_summary),
        ModuleSettings.KEY_BP_PRIVATE_STORAGE,
        false,
    ),
)
