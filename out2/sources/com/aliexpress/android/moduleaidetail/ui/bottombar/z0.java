package com.aliexpress.android.moduleaidetail.ui.bottombar;

import android.os.Build;
import android.text.Html;
import android.text.Spanned;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class z0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final z0 a = new z0();

    @NotNull
    public final CharSequence a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "152185997")) {
            return (CharSequence) iSurgeon.surgeon$dispatch("152185997", new Object[]{this, str});
        }
        if (str == null || str.length() == 0) {
            return InitSecurityBridge.BLANK_STRING;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            Spanned spannedFromHtml = Html.fromHtml(str, 0);
            kotlin.jvm.internal.i.d(spannedFromHtml, "null cannot be cast to non-null type android.text.Spanned");
            return spannedFromHtml;
        }
        Spanned spannedFromHtml2 = Html.fromHtml(str);
        kotlin.jvm.internal.i.d(spannedFromHtml2, "null cannot be cast to non-null type android.text.Spanned");
        return spannedFromHtml2;
    }
}
