package com.aliexpress.android.moduleaidetail.ui.bottombar;

import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class q {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final q a = new q();

    public final void a(@NotNull TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-137404170")) {
            iSurgeon.surgeon$dispatch("-137404170", new Object[]{this, textView});
            return;
        }
        kotlin.jvm.internal.i.f(textView, "view");
        textView.setText(InitSecurityBridge.BLANK_STRING);
        textView.setSelected(false);
        textView.setVisibility(8);
    }

    public final void b(@NotNull TextView textView, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "448262446")) {
            iSurgeon.surgeon$dispatch("448262446", new Object[]{this, textView, str});
            return;
        }
        kotlin.jvm.internal.i.f(textView, "view");
        if (str == null || str.length() == 0) {
            a(textView);
            return;
        }
        textView.setText(z0.a.a(str));
        textView.setSelected(true);
        textView.setVisibility(0);
    }

    public final void c(@NotNull TextView textView, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-177975089")) {
            iSurgeon.surgeon$dispatch("-177975089", new Object[]{this, textView, Boolean.valueOf(z)});
        } else {
            kotlin.jvm.internal.i.f(textView, "view");
            textView.setVisibility(z ? 0 : 8);
        }
    }
}
