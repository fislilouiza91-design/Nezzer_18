package com.aliexpress.component.photopicker;

import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b0 implements DialogInterface.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ FragmentActivity a;

    public b0(FragmentActivity fragmentActivity) {
        this.a = fragmentActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1239894103")) {
            iSurgeon.surgeon$dispatch("-1239894103", new Object[]{this, dialogInterface, Integer.valueOf(i)});
            return;
        }
        FragmentActivity fragmentActivity = this.a;
        com.aliexpress.service.utils.a.u(fragmentActivity);
        dialogInterface.dismiss();
        fragmentActivity.finish();
        fragmentActivity.overridePendingTransition(0, 0);
    }
}
