package com.aliexpress.android.moduleaisku.ui.component.bottombar;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OrangeConfig;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final d a = new d();

    @Nullable
    public final String a(@Nullable String str, @Nullable String str2, boolean z, boolean z2) {
        Object obj;
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1095789775")) {
            return (String) iSurgeon.surgeon$dispatch("-1095789775", new Object[]{this, str, str2, Boolean.valueOf(z), Boolean.valueOf(z2)});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1438699766")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1438699766", new Object[]{this})).booleanValue();
        } else {
            try {
                obj = Result.constructor-impl(Boolean.valueOf(!"false".equalsIgnoreCase(OrangeConfig.getInstance().getConfig("ae_detail_switches", "bottomBarSceneFallbackEnable", "true"))));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Boolean bool = Boolean.TRUE;
            if (Result.isFailure-impl(obj)) {
                obj = bool;
            }
            zBooleanValue = ((Boolean) obj).booleanValue();
        }
        if (zBooleanValue && str == null) {
            str = str2;
        }
        return (z2 && !z && kotlin.jvm.internal.i.a(str, "from_group_buy")) ? "from_detail" : str;
    }
}
