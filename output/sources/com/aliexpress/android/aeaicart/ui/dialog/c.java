package com.aliexpress.android.aeaicart.ui.dialog;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends ri.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1491854911")) {
            iSurgeon.surgeon$dispatch("1491854911", new Object[]{this});
            return;
        }
        try {
            super.dismiss();
            Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }

    @Override // android.app.Dialog
    public final void show() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1609070012")) {
            iSurgeon.surgeon$dispatch("-1609070012", new Object[]{this});
            return;
        }
        try {
            super.show();
            Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }
}
