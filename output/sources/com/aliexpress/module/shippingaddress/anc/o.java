package com.aliexpress.module.shippingaddress.anc;

import android.view.View;
import android.widget.PopupWindow;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class o implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PopupWindow f35547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f35548b;

    public o(PopupWindow popupWindow, View view) {
        this.f35547a = popupWindow;
        this.f35548b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-962865445")) {
            iSurgeon.surgeon$dispatch("-962865445", new Object[]{this});
            return;
        }
        try {
            this.f35547a.dismiss();
            Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }
}
