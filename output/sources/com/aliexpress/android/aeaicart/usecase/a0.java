package com.aliexpress.android.aeaicart.usecase;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a0 f17195a = new a0();

    public final boolean a(@NotNull Context context, int i12, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1970408712")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1970408712", new Object[]{this, str, Integer.valueOf(i12), context})).booleanValue();
        }
        if (str.length() != 0 && i12 > 0) {
            long j12 = context.getSharedPreferences("cart_cod_bubble", 0).getLong("toast_last_showtime_".concat(str), 0L);
            if (j12 != 0 && System.currentTimeMillis() - j12 < ((long) i12) * 3600000) {
                return true;
            }
        }
        return false;
    }

    public final void b(@NotNull Context context, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "693875479")) {
            iSurgeon.surgeon$dispatch("693875479", new Object[]{this, str, context});
        } else {
            if (str.length() == 0) {
                return;
            }
            context.getSharedPreferences("cart_cod_bubble", 0).edit().putLong("toast_last_showtime_".concat(str), System.currentTimeMillis()).apply();
        }
    }
}
