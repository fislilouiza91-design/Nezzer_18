package com.aliexpress.module.shippingaddress.anc.v2.holder;

import android.text.Editable;
import android.widget.EditText;
import androidx.p004lifecycle.f0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class j<T> implements f0<Boolean> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EditText f35695a;

    public j(EditText editText) {
        this.f35695a = editText;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Boolean bool) {
        Boolean bool2 = bool;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "657699148")) {
            iSurgeon.surgeon$dispatch("657699148", new Object[]{this, bool2});
            return;
        }
        EditText editText = this.f35695a;
        editText.requestFocus();
        Editable text = editText.getText();
        editText.setSelection(text != null ? text.length() : 0);
    }
}
