package com.aliexpress.sky.user.util;

import android.view.View;
import androidx.appcompat.app.AlertDialog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class s implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ q a;
    public final /* synthetic */ AlertDialog b;

    public s(q qVar, AlertDialog alertDialog) {
        this.a = qVar;
        this.b = alertDialog;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1147769150")) {
            iSurgeon.surgeon$dispatch("-1147769150", new Object[]{this, view});
            return;
        }
        try {
            this.a.b();
        } catch (Exception e) {
            dm.j.a("SkyDialog_tv_cancel_click_error", e);
        }
        this.b.dismiss();
    }
}
