package com.aliexpress.module.shippingaddress.form.page;

import android.widget.PopupWindow;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class o implements PopupWindow.OnDismissListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f36254a = new o();

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1417186036")) {
            iSurgeon.surgeon$dispatch("-1417186036", new Object[]{this});
        }
    }
}
