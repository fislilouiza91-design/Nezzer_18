package com.aliexpress.sky.user.util;

import android.view.View;
import android.widget.CompoundButton;
import com.alibaba.felin.optional.dialog.DialogAction;
import com.alibaba.felin.optional.dialog.MaterialDialog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n implements CompoundButton.OnCheckedChangeListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ MaterialDialog a;

    public n(MaterialDialog materialDialog) {
        this.a = materialDialog;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "44383692")) {
            iSurgeon.surgeon$dispatch("44383692", new Object[]{this, compoundButton, Boolean.valueOf(z)});
            return;
        }
        View viewB = this.a.b(DialogAction.POSITIVE);
        if (z) {
            if (viewB != null) {
                viewB.setEnabled(true);
            }
        } else if (viewB != null) {
            viewB.setEnabled(false);
        }
    }
}
