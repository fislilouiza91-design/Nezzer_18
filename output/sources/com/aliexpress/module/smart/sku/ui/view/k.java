package com.aliexpress.module.smart.sku.ui.view;

import android.content.DialogInterface;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class k implements DialogInterface.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EditText f38497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ QuantityModifyView f38498b;

    public k(QuantityModifyView quantityModifyView, EditText editText) {
        this.f38498b = quantityModifyView;
        this.f38497a = editText;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i12) {
        EditText editText = this.f38497a;
        QuantityModifyView quantityModifyView = this.f38498b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1671782838")) {
            iSurgeon.surgeon$dispatch("-1671782838", new Object[]{this, dialogInterface, Integer.valueOf(i12)});
            return;
        }
        try {
            quantityModifyView.f38391b = Integer.parseInt(editText.getText().toString());
            quantityModifyView.setText(quantityModifyView.f38391b);
            if (quantityModifyView.f38399j != null) {
                quantityModifyView.f38399j.a(quantityModifyView.f38391b);
            }
        } catch (Exception unused) {
            quantityModifyView.f38391b = quantityModifyView.f38394e;
            quantityModifyView.setText(quantityModifyView.f38394e);
            if (quantityModifyView.f38399j != null) {
                quantityModifyView.f38399j.a(quantityModifyView.f38394e);
            }
        }
        quantityModifyView.d();
        try {
            ((InputMethodManager) quantityModifyView.f38395f.getSystemService("input_method")).hideSoftInputFromWindow(editText.getWindowToken(), 2);
        } catch (Exception e12) {
            com.aliexpress.service.utils.l.d("", e12, new Object[0]);
        }
    }
}
