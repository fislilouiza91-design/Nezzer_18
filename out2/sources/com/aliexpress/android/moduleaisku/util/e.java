package com.aliexpress.android.moduleaisku.util;

import android.content.SharedPreferences;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final e a = new e();

    @Nullable
    public final Boolean a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-190327091")) {
            return (Boolean) iSurgeon.surgeon$dispatch("-190327091", new Object[]{this, str});
        }
        try {
            SharedPreferences sharedPreferences = com.aidc.immortal.a.a.getSharedPreferences("detail_debug_config", 0);
            if (sharedPreferences.contains(str)) {
                return Boolean.valueOf(sharedPreferences.getBoolean(str, false));
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
