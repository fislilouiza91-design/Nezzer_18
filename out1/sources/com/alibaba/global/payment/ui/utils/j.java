package com.alibaba.global.payment.ui.utils;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import com.alibaba.global.payment.ui.widgets.AddCardView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j implements ViewTreeObserver.OnGlobalLayoutListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11351b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f11353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.alibaba.global.payment.ui.widgets.j f11354e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f11350a = new Rect();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11352c = false;

    public j(Activity activity, View view, com.alibaba.global.payment.ui.widgets.j jVar) {
        this.f11353d = view;
        this.f11354e = jVar;
        this.f11351b = com.alibaba.global.payment.sdk.util.h.a(activity, 100.0f);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "549091121")) {
            iSurgeon.surgeon$dispatch("549091121", new Object[]{this});
            return;
        }
        View view = this.f11353d;
        Rect rect = this.f11350a;
        view.getWindowVisibleDisplayFrame(rect);
        boolean z10 = view.getRootView().getHeight() - rect.height() > this.f11351b;
        if (z10 == this.f11352c) {
            return;
        }
        this.f11352c = z10;
        AddCardView.l((AddCardView) this.f11354e.f12356a, z10);
    }
}
