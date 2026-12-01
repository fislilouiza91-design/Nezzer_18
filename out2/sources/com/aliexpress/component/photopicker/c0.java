package com.aliexpress.component.photopicker;

import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.g0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c0 implements DialogInterface.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ FragmentActivity a;

    public c0(FragmentActivity fragmentActivity) {
        this.a = fragmentActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "731045354")) {
            iSurgeon.surgeon$dispatch("731045354", new Object[]{this, dialogInterface, Integer.valueOf(i)});
            return;
        }
        dialogInterface.dismiss();
        FragmentActivity fragmentActivity = this.a;
        if (g0.b(fragmentActivity)) {
            fragmentActivity.finish();
            fragmentActivity.overridePendingTransition(0, 0);
        }
    }
}
