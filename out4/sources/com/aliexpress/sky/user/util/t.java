package com.aliexpress.sky.user.util;

import android.view.View;
import androidx.appcompat.app.AlertDialog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class t implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ z61.a.C0149a a;
    public final /* synthetic */ AlertDialog b;

    public t(z61.a.C0149a c0149a, AlertDialog alertDialog) {
        this.a = c0149a;
        this.b = alertDialog;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1137094305")) {
            iSurgeon.surgeon$dispatch("1137094305", new Object[]{this, view});
            return;
        }
        try {
            this.a.a();
        } catch (Exception e) {
            dm.j.a("showDeletePasskeyDialog.confirmClick", e);
        }
        this.b.dismiss();
    }
}
