package com.aliexpress.android.moduleaisku.ui.component;

import android.content.DialogInterface;
import android.widget.EditText;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f implements DialogInterface.OnShowListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EditText f22606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AISkuQuantityModifyView f22607b;

    public f(AISkuQuantityModifyView aISkuQuantityModifyView, EditText editText) {
        this.f22607b = aISkuQuantityModifyView;
        this.f22606a = editText;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1338257012")) {
            iSurgeon.surgeon$dispatch("1338257012", new Object[]{this, dialogInterface});
            return;
        }
        AISkuQuantityModifyView aISkuQuantityModifyView = this.f22607b;
        String strValueOf = String.valueOf(aISkuQuantityModifyView.f22458b);
        EditText editText = this.f22606a;
        editText.setText(strValueOf);
        editText.setSelection(String.valueOf(aISkuQuantityModifyView.f22458b).length());
        editText.selectAll();
    }
}
