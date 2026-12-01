package com.aliexpress.android.moduleaisku.ui.component;

import android.content.DialogInterface;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements DialogInterface.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ EditText a;
    public final /* synthetic */ AISkuQuantityModifyView b;

    public e(AISkuQuantityModifyView aISkuQuantityModifyView, EditText editText) {
        this.b = aISkuQuantityModifyView;
        this.a = editText;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        EditText editText = this.a;
        AISkuQuantityModifyView aISkuQuantityModifyView = this.b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1756962897")) {
            iSurgeon.surgeon$dispatch("-1756962897", new Object[]{this, dialogInterface, Integer.valueOf(i)});
            return;
        }
        try {
            aISkuQuantityModifyView.b = Integer.parseInt(editText.getText().toString());
            aISkuQuantityModifyView.setText(aISkuQuantityModifyView.b);
            if (aISkuQuantityModifyView.j != null) {
                aISkuQuantityModifyView.j.a(aISkuQuantityModifyView.b);
            }
        } catch (Exception unused) {
            aISkuQuantityModifyView.b = aISkuQuantityModifyView.e;
            aISkuQuantityModifyView.setText(aISkuQuantityModifyView.e);
            if (aISkuQuantityModifyView.j != null) {
                aISkuQuantityModifyView.j.a(aISkuQuantityModifyView.e);
            }
        }
        aISkuQuantityModifyView.d();
        try {
            ((InputMethodManager) aISkuQuantityModifyView.f.getSystemService("input_method")).hideSoftInputFromWindow(editText.getWindowToken(), 2);
        } catch (Exception e) {
            l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
        }
    }
}
