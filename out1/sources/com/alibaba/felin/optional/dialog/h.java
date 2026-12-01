package com.alibaba.felin.optional.dialog;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MaterialDialog f10548a;

    public h(MaterialDialog materialDialog) {
        this.f10548a = materialDialog;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        MaterialDialog materialDialog = this.f10548a;
        materialDialog.f10482c.getClass();
        materialDialog.f10482c.getClass();
        DialogAction dialogAction = DialogAction.POSITIVE;
        materialDialog.b(dialogAction).setEnabled(charSequence.toString().trim().length() > 0);
        if (materialDialog.f10482c.S > 0) {
            View viewB = materialDialog.b(dialogAction);
            int length = charSequence.length();
            MaterialDialog.b bVar = materialDialog.f10482c;
            if (length > bVar.S) {
                materialDialog.f10492m.setTextColor(bVar.f10500a.getResources().getColor(2131100152));
                viewB.setEnabled(false);
            } else {
                materialDialog.f10492m.setTextColor(bVar.f10500a.getResources().getColor(2131100157));
                if (materialDialog.f10491l.getText().toString().length() > 0) {
                    viewB.setEnabled(true);
                }
            }
            materialDialog.f10492m.setText(materialDialog.f10482c.f10500a.getString(2131888814, Integer.valueOf(charSequence.length()), Integer.valueOf(materialDialog.f10482c.S)));
        }
    }
}
