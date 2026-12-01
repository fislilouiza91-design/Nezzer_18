package com.alibaba.felin.optional.dialog;

import android.view.inputmethod.InputMethodManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MaterialDialog f10542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaterialDialog.b f10543b;

    public e(MaterialDialog materialDialog, MaterialDialog.b bVar) {
        this.f10542a = materialDialog;
        this.f10543b = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MaterialDialog materialDialog = this.f10542a;
        materialDialog.f10491l.requestFocus();
        InputMethodManager inputMethodManager = (InputMethodManager) this.f10543b.f10500a.getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(materialDialog.f10491l.getWindowToken(), 0);
        }
    }
}
