package com.alibaba.felin.optional.dialog;

import android.view.inputmethod.InputMethodManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MaterialDialog f10540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaterialDialog.b f10541b;

    public d(MaterialDialog materialDialog, MaterialDialog.b bVar) {
        this.f10540a = materialDialog;
        this.f10541b = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MaterialDialog materialDialog = this.f10540a;
        materialDialog.f10491l.requestFocus();
        InputMethodManager inputMethodManager = (InputMethodManager) this.f10541b.f10500a.getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(materialDialog.f10491l, 1);
        }
    }
}
