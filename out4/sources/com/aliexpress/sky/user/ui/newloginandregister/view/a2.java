package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.view.View;
import android.widget.EditText;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a2 implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyVerifyForBindFragment a;

    public a2(SkyVerifyForBindFragment skyVerifyForBindFragment) {
        this.a = skyVerifyForBindFragment;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1234787730")) {
            iSurgeon.surgeon$dispatch("-1234787730", new Object[]{this, view});
            return;
        }
        SkyVerifyForBindFragment skyVerifyForBindFragment = this.a;
        SkyVerifyForBindFragment.P2(skyVerifyForBindFragment);
        skyVerifyForBindFragment.j.start();
        skyVerifyForBindFragment.m.clearInputContent();
        skyVerifyForBindFragment.p.setEnabled(false);
        skyVerifyForBindFragment.o.setClickable(false);
        EditText editText = skyVerifyForBindFragment.m.getEditText();
        editText.setFocusable(true);
        editText.requestFocus();
    }
}
