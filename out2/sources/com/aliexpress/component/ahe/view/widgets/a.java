package com.aliexpress.component.ahe.view.widgets;

import android.content.Context;
import android.graphics.Typeface;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends com.airbnb.lottie.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    public a(@NotNull Context context) {
        this.a = context;
    }

    @NotNull
    public final Typeface a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1438669837")) {
            return (Typeface) iSurgeon.surgeon$dispatch("1438669837", new Object[]{this, str});
        }
        Context context = this.a;
        if (str == null || !w.u(str, "Bold", false)) {
            v7.a.c.getClass();
            Typeface typefaceB = v7.a.a.b(0, context);
            if (typefaceB != null) {
                return typefaceB;
            }
            Typeface typeface = Typeface.DEFAULT;
            kotlin.jvm.internal.i.e(typeface, "DEFAULT");
            return typeface;
        }
        v7.a.c.getClass();
        Typeface typefaceB2 = v7.a.a.b(1, context);
        if (typefaceB2 != null) {
            return typefaceB2;
        }
        Typeface typeface2 = Typeface.DEFAULT_BOLD;
        kotlin.jvm.internal.i.e(typeface2, "DEFAULT_BOLD");
        return typeface2;
    }

    @NotNull
    public final String b(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "366302858") ? (String) iSurgeon.surgeon$dispatch("366302858", new Object[]{this, str}) : InitSecurityBridge.BLANK_STRING;
    }
}
