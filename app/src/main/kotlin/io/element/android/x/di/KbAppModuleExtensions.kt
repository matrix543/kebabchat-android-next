package io.element.android.x.di

import io.element.android.libraries.core.meta.ScBuildMeta
import io.element.android.x.BuildConfig

fun createKbBuildMeta() = ScBuildMeta(
    mainVersion = BuildConfig.KB_VERSION_MAIN,
    elementVersion = BuildConfig.KB_VERSION_ELEMENT,
    scVariant = BuildConfig.FLAVOR_kb_variant.takeIf { it != "default" },
)
