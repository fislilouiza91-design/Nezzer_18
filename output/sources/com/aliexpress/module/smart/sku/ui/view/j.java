package com.aliexpress.module.smart.sku.ui.view;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class j implements TextWatcher {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EditText f38495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ QuantityModifyView f38496b;

    public j(QuantityModifyView quantityModifyView, EditText editText) {
        this.f38496b = quantityModifyView;
        this.f38495a = editText;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-165226511")) {
            iSurgeon.surgeon$dispatch("-165226511", new Object[]{this, editable});
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i12, int i13, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1268593394")) {
            iSurgeon.surgeon$dispatch("1268593394", new Object[]{this, charSequence, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i12, int i13, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "208285842")) {
            iSurgeon.surgeon$dispatch("208285842", new Object[]{this, charSequence, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
            return;
        }
        String string = charSequence.toString();
        if (string.equals("")) {
            return;
        }
        QuantityModifyView quantityModifyView = this.f38496b;
        int iMin = 9999;
        if (quantityModifyView.f38392c != -1 && quantityModifyView.f38392c > 0) {
            iMin = Math.min(9999, quantityModifyView.f38392c);
        }
        if (quantityModifyView.f38393d > 0) {
            iMin = Math.min(iMin, quantityModifyView.f38393d);
        }
        try {
            int i15 = Integer.parseInt(string);
            EditText editText = this.f38495a;
            if (i15 > iMin) {
                editText.setText(String.valueOf(iMin));
                editText.setSelection(editText.getText().length());
            } else if (i15 < quantityModifyView.f38394e) {
                editText.setText(String.valueOf(quantityModifyView.f38394e));
                editText.setSelection(editText.getText().length());
            }
        } catch (Exception unused) {
        }
    }
}
