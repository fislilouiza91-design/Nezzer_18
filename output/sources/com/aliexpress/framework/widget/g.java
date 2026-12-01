package com.aliexpress.framework.widget;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class g implements TextWatcher {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EditText f27677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PlusMinusEditText f27678b;

    public g(PlusMinusEditText plusMinusEditText, EditText editText) {
        this.f27678b = plusMinusEditText;
        this.f27677a = editText;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1504727567")) {
            iSurgeon.surgeon$dispatch("-1504727567", new Object[]{this, editable});
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i12, int i13, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1584784142")) {
            iSurgeon.surgeon$dispatch("-1584784142", new Object[]{this, charSequence, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i12, int i13, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1633426066")) {
            iSurgeon.surgeon$dispatch("1633426066", new Object[]{this, charSequence, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
            return;
        }
        String string = charSequence.toString();
        if (string.equals("")) {
            return;
        }
        PlusMinusEditText plusMinusEditText = this.f27678b;
        int iMin = 9999;
        if (plusMinusEditText.f27657c != -1 && plusMinusEditText.f27657c > 0) {
            iMin = Math.min(9999, plusMinusEditText.f27657c);
        }
        if (plusMinusEditText.f27658d > 0) {
            iMin = Math.min(iMin, plusMinusEditText.f27658d);
        }
        try {
            int i15 = Integer.parseInt(string);
            EditText editText = this.f27677a;
            if (i15 > iMin) {
                editText.setText(String.valueOf(iMin));
                editText.setSelection(editText.getText().length());
            } else if (i15 < 1) {
                editText.setText(String.valueOf(1));
                editText.setSelection(editText.getText().length());
            }
        } catch (Exception unused) {
        }
    }
}
