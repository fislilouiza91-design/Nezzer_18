package com.aliexpress.module.shippingaddress.anc.v2.holder;

import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class g implements TextView.OnEditorActionListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EditText f35692a;

    public g(EditText editText) {
        this.f35692a = editText;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i12, KeyEvent keyEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1045871084")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1045871084", new Object[]{this, textView, Integer.valueOf(i12), keyEvent})).booleanValue();
        }
        if (i12 != 5) {
            return false;
        }
        this.f35692a.requestFocus();
        return true;
    }
}
