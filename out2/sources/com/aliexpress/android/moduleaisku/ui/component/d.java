package com.aliexpress.android.moduleaisku.ui.component;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements TextWatcher {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ EditText a;
    public final /* synthetic */ AISkuQuantityModifyView b;

    public d(AISkuQuantityModifyView aISkuQuantityModifyView, EditText editText) {
        this.b = aISkuQuantityModifyView;
        this.a = editText;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "764292758")) {
            iSurgeon.surgeon$dispatch("764292758", new Object[]{this, editable});
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1995127661")) {
            iSurgeon.surgeon$dispatch("1995127661", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1041387891")) {
            iSurgeon.surgeon$dispatch("-1041387891", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            return;
        }
        String string = charSequence.toString();
        if (string.equals(InitSecurityBridge.BLANK_STRING)) {
            return;
        }
        AISkuQuantityModifyView aISkuQuantityModifyView = this.b;
        int iMin = 9999;
        if (aISkuQuantityModifyView.c != -1 && aISkuQuantityModifyView.c > 0) {
            iMin = Math.min(9999, aISkuQuantityModifyView.c);
        }
        if (aISkuQuantityModifyView.d > 0) {
            iMin = Math.min(iMin, aISkuQuantityModifyView.d);
        }
        try {
            int i4 = Integer.parseInt(string);
            EditText editText = this.a;
            if (i4 > iMin) {
                editText.setText(String.valueOf(iMin));
                editText.setSelection(editText.getText().length());
            } else if (i4 < aISkuQuantityModifyView.e) {
                editText.setText(String.valueOf(aISkuQuantityModifyView.e));
                editText.setSelection(editText.getText().length());
            }
        } catch (Exception unused) {
        }
    }
}
