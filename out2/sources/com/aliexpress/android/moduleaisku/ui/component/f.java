package com.aliexpress.android.moduleaisku.ui.component;

import android.content.DialogInterface;
import android.widget.EditText;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f implements DialogInterface.OnShowListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ EditText a;
    public final /* synthetic */ AISkuQuantityModifyView b;

    public f(AISkuQuantityModifyView aISkuQuantityModifyView, EditText editText) {
        this.b = aISkuQuantityModifyView;
        this.a = editText;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1338257012")) {
            iSurgeon.surgeon$dispatch("1338257012", new Object[]{this, dialogInterface});
            return;
        }
        AISkuQuantityModifyView aISkuQuantityModifyView = this.b;
        String strValueOf = String.valueOf(aISkuQuantityModifyView.b);
        EditText editText = this.a;
        editText.setText(strValueOf);
        editText.setSelection(String.valueOf(aISkuQuantityModifyView.b).length());
        editText.selectAll();
    }
}
