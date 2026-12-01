package com.aliexpress.adc.config;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.provider.cache.ManifestCache;
import com.aliexpress.adc.utils.TaskUtil;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends BaseOrangeConfig {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final c f15481d = new c();

    public static void q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-663930408")) {
            iSurgeon.surgeon$dispatch("-663930408", new Object[0]);
        } else {
            ManifestCache.f15547e.c();
        }
    }

    @Override // com.aliexpress.adc.config.BaseOrangeConfig
    @NotNull
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1926899107") ? (String) iSurgeon.surgeon$dispatch("-1926899107", new Object[]{this}) : "adc_manifest";
    }

    @Override // com.aliexpress.adc.config.BaseOrangeConfig
    public final void n(@NotNull Map<String, String> data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1428607082")) {
            iSurgeon.surgeon$dispatch("1428607082", new Object[]{this, data});
        } else {
            i.f(data, "data");
            TaskUtil.h(new b(), "update ManifestCache ForceTimeoutConfig");
        }
    }

    public final boolean r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1161941485") ? ((Boolean) iSurgeon.surgeon$dispatch("-1161941485", new Object[]{this})).booleanValue() : c("enable_assets_manifest", true);
    }

    public final boolean s(@NotNull String solution) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-191917539")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-191917539", new Object[]{this, solution})).booleanValue();
        }
        i.f(solution, "solution");
        return solution.length() != 0 && r() && j("assets_manifest_white_list", EmptyList.INSTANCE).contains(solution);
    }

    public final boolean t() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1912076874") ? ((Boolean) iSurgeon.surgeon$dispatch("1912076874", new Object[]{this})).booleanValue() : c("enable_sandbox_cache", true);
    }

    public final boolean u(@NotNull String solution) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1526112620")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1526112620", new Object[]{this, solution})).booleanValue();
        }
        i.f(solution, "solution");
        if (t()) {
            return j("sandbox_solution_white_list", EmptyList.INSTANCE).contains(solution);
        }
        return false;
    }

    @NotNull
    public final List<String> v() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "108673952") ? (List) iSurgeon.surgeon$dispatch("108673952", new Object[]{this}) : i("assets_manifest_prefetch_url_list");
    }
}
