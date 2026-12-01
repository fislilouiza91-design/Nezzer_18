package com.aliexpress.module.smart.sku.ui.view;

import android.content.DialogInterface;
import android.widget.EditText;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class l implements DialogInterface.OnShowListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EditText f38499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ QuantityModifyView f38500b;

    public l(QuantityModifyView quantityModifyView, EditText editText) {
        this.f38500b = quantityModifyView;
        this.f38499a = editText;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "408737743")) {
            iSurgeon.surgeon$dispatch("408737743", new Object[]{this, dialogInterface});
            return;
        }
        QuantityModifyView quantityModifyView = this.f38500b;
        String strValueOf = String.valueOf(quantityModifyView.f38391b);
        EditText editText = this.f38499a;
        editText.setText(strValueOf);
        editText.setSelection(String.valueOf(quantityModifyView.f38391b).length());
        editText.selectAll();
    }
}
