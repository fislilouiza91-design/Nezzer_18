package com.google.android.gms.internal.auth;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l0 extends q0 {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.auth.q0
    @Nullable
    public final /* synthetic */ Object a(Object obj) {
        if (t.b.matcher(obj).matches()) {
            return Boolean.TRUE;
        }
        if (t.c.matcher(obj).matches()) {
            return Boolean.FALSE;
        }
        return null;
    }
}
