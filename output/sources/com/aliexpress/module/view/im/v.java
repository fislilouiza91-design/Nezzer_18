package com.aliexpress.module.view.im;

import android.content.DialogInterface;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.Env;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class v implements DialogInterface.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f38944a;

    public v(String str) {
        this.f38944a = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1669334038")) {
            iSurgeon.surgeon$dispatch("1669334038", new Object[]{this, dialogInterface, Integer.valueOf(i12)});
        } else {
            com.lazada.msg.ui.util.m.a(Env.getApplication(), this.f38944a);
        }
    }
}
