package com.aliexpress.module.shippingaddress.anc;

import android.view.View;
import android.widget.PopupWindow;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class p implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PopupWindow f35549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f35550b;

    public p(PopupWindow popupWindow, View view) {
        this.f35549a = popupWindow;
        this.f35550b = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-808317868")) {
            iSurgeon.surgeon$dispatch("-808317868", new Object[]{this, view});
            return;
        }
        try {
            this.f35549a.dismiss();
            Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }
}
