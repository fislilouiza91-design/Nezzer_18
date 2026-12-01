package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p6 implements r9 {
    public final /* synthetic */ z6 a;

    public p6(z6 z6Var) {
        this.a = z6Var;
    }

    @Override // com.google.android.gms.measurement.internal.r9
    public final void a(Bundle bundle, String str) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        z6 z6Var = this.a;
        if (!zIsEmpty) {
            z6Var.getClass();
            throw new IllegalStateException("Unexpected call on client side");
        }
        z6Var.a.n.getClass();
        z6Var.m("auto", "_err", bundle, true, true, System.currentTimeMillis());
    }
}
