package com.aliexpress.framework.widget;

import android.content.DialogInterface;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class h implements DialogInterface.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EditText f27679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PlusMinusEditText f27680b;

    public h(PlusMinusEditText plusMinusEditText, EditText editText) {
        this.f27680b = plusMinusEditText;
        this.f27679a = editText;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i12) {
        EditText editText = this.f27679a;
        PlusMinusEditText plusMinusEditText = this.f27680b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-442108854")) {
            iSurgeon.surgeon$dispatch("-442108854", new Object[]{this, dialogInterface, Integer.valueOf(i12)});
            return;
        }
        try {
            plusMinusEditText.f27656b = Integer.parseInt(editText.getText().toString());
            plusMinusEditText.setText(plusMinusEditText.f27656b);
            if (plusMinusEditText.f27661g != null) {
                plusMinusEditText.f27661g.a(plusMinusEditText.f27656b);
            }
        } catch (Exception unused) {
            plusMinusEditText.f27656b = 1;
            plusMinusEditText.setText(1);
            if (plusMinusEditText.f27661g != null) {
                plusMinusEditText.f27661g.a(1);
            }
        }
        plusMinusEditText.d();
        try {
            ((InputMethodManager) plusMinusEditText.f27659e.getSystemService("input_method")).hideSoftInputFromWindow(editText.getWindowToken(), 2);
        } catch (Exception e12) {
            l.d("", e12, new Object[0]);
        }
    }
}
