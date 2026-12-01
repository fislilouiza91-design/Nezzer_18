package com.alibaba.global.payment.ui.utils;

import android.text.Editable;
import android.text.TextUtils;
import android.widget.EditText;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final void a(EditText editText) {
        Editable text;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-120517876")) {
            iSurgeon.surgeon$dispatch("-120517876", new Object[]{editText});
        } else {
            if (editText == null || (text = editText.getText()) == null || TextUtils.isEmpty(text.toString())) {
                return;
            }
            editText.setSelection(text.toString().length());
        }
    }
}
