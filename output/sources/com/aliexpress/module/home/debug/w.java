package com.aliexpress.module.home.debug;

import android.view.View;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class w {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final TextView f31283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final View f31284b;

    public w(@NotNull View view, @NotNull TextView textView) {
        this.f31283a = textView;
        this.f31284b = view;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-479066449")) {
            iSurgeon.surgeon$dispatch("-479066449", new Object[]{this});
        } else {
            this.f31284b.setVisibility(0);
            this.f31283a.setText("▾ 补充说明与上报详情");
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "445855669")) {
            iSurgeon.surgeon$dispatch("445855669", new Object[]{this});
            return;
        }
        View view = this.f31284b;
        if (view.getVisibility() != 0) {
            a();
        } else {
            view.setVisibility(8);
            this.f31283a.setText("▸ 补充说明与上报详情");
        }
    }
}
