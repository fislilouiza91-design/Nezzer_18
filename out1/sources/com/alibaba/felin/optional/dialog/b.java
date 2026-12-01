package com.alibaba.felin.optional.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaterialDialog.b f10536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public MaterialDialog f10537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public DialogInterface.OnClickListener f10538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public DialogInterface.OnClickListener f10539d;

    public b(@NonNull Context context) {
        this.f10536a = new MaterialDialog.b(context);
    }

    public final MaterialDialog a() {
        DialogInterface.OnClickListener onClickListener = this.f10539d;
        MaterialDialog.b bVar = this.f10536a;
        if (onClickListener != null || this.f10538c != null) {
            bVar.f10518s = new a(this);
        }
        bVar.getClass();
        return new MaterialDialog(bVar);
    }

    @Deprecated
    public final void b() {
        MaterialDialog materialDialog = this.f10537b;
        if (materialDialog != null) {
            materialDialog.dismiss();
        }
    }

    public final void c(@StringRes int i10) {
        this.f10536a.a(i10);
    }

    public final void d(@StringRes int i10, DialogInterface.OnClickListener onClickListener) {
        this.f10536a.d(i10);
        this.f10538c = onClickListener;
    }

    public final void e(@NonNull String str, DialogInterface.OnClickListener onClickListener) {
        this.f10536a.f10512m = str;
        this.f10538c = onClickListener;
    }

    public final void f(@StringRes int i10, DialogInterface.OnClickListener onClickListener) {
        this.f10536a.f(i10);
        this.f10539d = onClickListener;
    }

    public final void g(@NonNull String str, DialogInterface.OnClickListener onClickListener) {
        this.f10536a.f10511l = str;
        this.f10539d = onClickListener;
    }

    public final void h(@NonNull View view) {
        MaterialDialog.b bVar = this.f10536a;
        bVar.f10513n = view;
        bVar.J = false;
    }

    public final Dialog i() {
        MaterialDialog materialDialogA = a();
        this.f10537b = materialDialogA;
        materialDialogA.show();
        return this.f10537b;
    }
}
