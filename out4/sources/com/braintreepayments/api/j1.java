package com.braintreepayments.api;

import android.content.Context;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j1 implements com.google.android.datatransport.runtime.dagger.internal.b {
    public final Object a;

    public j1(com.google.android.datatransport.runtime.dagger.internal.c cVar) {
        this.a = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Object get() {
        String packageName = ((Context) ((com.google.android.datatransport.runtime.dagger.internal.c) this.a).a).getPackageName();
        if (packageName != null) {
            return packageName;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }

    public j1() {
        this.a = lib.android.paypal.com.magnessdk.b.b();
    }
}
