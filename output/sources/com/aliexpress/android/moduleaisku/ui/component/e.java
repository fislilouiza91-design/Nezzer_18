package com.aliexpress.android.moduleaisku.ui.component;

import android.content.DialogInterface;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements DialogInterface.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EditText f22604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AISkuQuantityModifyView f22605b;

    public e(AISkuQuantityModifyView aISkuQuantityModifyView, EditText editText) {
        this.f22605b = aISkuQuantityModifyView;
        this.f22604a = editText;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i12) {
        EditText editText = this.f22604a;
        AISkuQuantityModifyView aISkuQuantityModifyView = this.f22605b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1756962897")) {
            iSurgeon.surgeon$dispatch("-1756962897", new Object[]{this, dialogInterface, Integer.valueOf(i12)});
            return;
        }
        try {
            aISkuQuantityModifyView.f22458b = Integer.parseInt(editText.getText().toString());
            aISkuQuantityModifyView.setText(aISkuQuantityModifyView.f22458b);
            if (aISkuQuantityModifyView.f22466j != null) {
                aISkuQuantityModifyView.f22466j.a(aISkuQuantityModifyView.f22458b);
            }
        } catch (Exception unused) {
            aISkuQuantityModifyView.f22458b = aISkuQuantityModifyView.f22461e;
            aISkuQuantityModifyView.setText(aISkuQuantityModifyView.f22461e);
            if (aISkuQuantityModifyView.f22466j != null) {
                aISkuQuantityModifyView.f22466j.a(aISkuQuantityModifyView.f22461e);
            }
        }
        aISkuQuantityModifyView.d();
        try {
            ((InputMethodManager) aISkuQuantityModifyView.f22462f.getSystemService("input_method")).hideSoftInputFromWindow(editText.getWindowToken(), 2);
        } catch (Exception e12) {
            l.d("", e12, new Object[0]);
        }
    }
}
