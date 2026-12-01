package com.alibaba.felin.optional.dialog;

import android.content.DialogInterface;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends MaterialDialog.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f10535a;

    public a(b bVar) {
        this.f10535a = bVar;
    }

    @Override // com.alibaba.felin.optional.dialog.MaterialDialog.c
    public final void a(MaterialDialog materialDialog) {
        DialogInterface.OnClickListener onClickListener = this.f10535a.f10538c;
        if (onClickListener != null) {
            onClickListener.onClick(materialDialog, -2);
        }
    }

    @Override // com.alibaba.felin.optional.dialog.MaterialDialog.c
    public final void b() {
        this.f10535a.getClass();
    }

    @Override // com.alibaba.felin.optional.dialog.MaterialDialog.c
    public final void c(MaterialDialog materialDialog) {
        DialogInterface.OnClickListener onClickListener = this.f10535a.f10539d;
        if (onClickListener != null) {
            onClickListener.onClick(materialDialog, -1);
        }
    }
}
