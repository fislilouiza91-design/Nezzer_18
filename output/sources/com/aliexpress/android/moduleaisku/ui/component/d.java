package com.aliexpress.android.moduleaisku.ui.component;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements TextWatcher {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EditText f22558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AISkuQuantityModifyView f22559b;

    public d(AISkuQuantityModifyView aISkuQuantityModifyView, EditText editText) {
        this.f22559b = aISkuQuantityModifyView;
        this.f22558a = editText;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "764292758")) {
            iSurgeon.surgeon$dispatch("764292758", new Object[]{this, editable});
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i12, int i13, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1995127661")) {
            iSurgeon.surgeon$dispatch("1995127661", new Object[]{this, charSequence, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i12, int i13, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1041387891")) {
            iSurgeon.surgeon$dispatch("-1041387891", new Object[]{this, charSequence, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
            return;
        }
        String string = charSequence.toString();
        if (string.equals("")) {
            return;
        }
        AISkuQuantityModifyView aISkuQuantityModifyView = this.f22559b;
        int iMin = 9999;
        if (aISkuQuantityModifyView.f22459c != -1 && aISkuQuantityModifyView.f22459c > 0) {
            iMin = Math.min(9999, aISkuQuantityModifyView.f22459c);
        }
        if (aISkuQuantityModifyView.f22460d > 0) {
            iMin = Math.min(iMin, aISkuQuantityModifyView.f22460d);
        }
        try {
            int i15 = Integer.parseInt(string);
            EditText editText = this.f22558a;
            if (i15 > iMin) {
                editText.setText(String.valueOf(iMin));
                editText.setSelection(editText.getText().length());
            } else if (i15 < aISkuQuantityModifyView.f22461e) {
                editText.setText(String.valueOf(aISkuQuantityModifyView.f22461e));
                editText.setSelection(editText.getText().length());
            }
        } catch (Exception unused) {
        }
    }
}
