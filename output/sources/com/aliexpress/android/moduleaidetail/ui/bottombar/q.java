package com.aliexpress.android.moduleaidetail.ui.bottombar;

import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class q {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final q f21183a = new q();

    public final void a(@NotNull TextView view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-137404170")) {
            iSurgeon.surgeon$dispatch("-137404170", new Object[]{this, view});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        view.setText("");
        view.setSelected(false);
        view.setVisibility(8);
    }

    public final void b(@NotNull TextView view, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "448262446")) {
            iSurgeon.surgeon$dispatch("448262446", new Object[]{this, view, str});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        if (str == null || str.length() == 0) {
            a(view);
            return;
        }
        view.setText(z0.f21222a.a(str));
        view.setSelected(true);
        view.setVisibility(0);
    }

    public final void c(@NotNull TextView view, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-177975089")) {
            iSurgeon.surgeon$dispatch("-177975089", new Object[]{this, view, Boolean.valueOf(z12)});
        } else {
            kotlin.jvm.internal.i.f(view, "view");
            view.setVisibility(z12 ? 0 : 8);
        }
    }
}
