package com.aliexpress.framework.widget;

import android.content.DialogInterface;
import android.widget.EditText;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class i implements DialogInterface.OnShowListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EditText f27681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PlusMinusEditText f27682b;

    public i(PlusMinusEditText plusMinusEditText, EditText editText) {
        this.f27682b = plusMinusEditText;
        this.f27681a = editText;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-930763313")) {
            iSurgeon.surgeon$dispatch("-930763313", new Object[]{this, dialogInterface});
            return;
        }
        PlusMinusEditText plusMinusEditText = this.f27682b;
        String strValueOf = String.valueOf(plusMinusEditText.f27656b);
        EditText editText = this.f27681a;
        editText.setText(strValueOf);
        editText.setSelection(String.valueOf(plusMinusEditText.f27656b).length());
        editText.selectAll();
    }
}
