package com.aliexpress.common.util;

import android.app.Activity;
import android.content.DialogInterface;
import com.alibaba.aliexpresshd.home.ui.MainActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements DialogInterface.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ MainActivity a;
    public final /* synthetic */ String[] b;

    public a(boolean z, Activity activity, MainActivity mainActivity, String[] strArr) {
        this.a = mainActivity;
        this.b = strArr;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1431986163")) {
            iSurgeon.surgeon$dispatch("-1431986163", new Object[]{this, dialogInterface, Integer.valueOf(i)});
        } else {
            f61.b.b(this.a, this.b, 100);
        }
    }
}
