package com.google.android.material.internal;

import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EditText f45522a;

    public q(EditText editText) {
        this.f45522a = editText;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditText editText = this.f45522a;
        ((InputMethodManager) editText.getContext().getSystemService("input_method")).showSoftInput(editText, 1);
    }
}
