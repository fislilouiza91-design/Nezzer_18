package com.google.android.gms.internal.auth;

import android.util.Base64;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n0 extends q0 {
    @Override // com.google.android.gms.internal.auth.q0
    public final Object a(Object obj) {
        try {
            return y3.i(Base64.decode((String) obj, 3));
        } catch (IOException | IllegalArgumentException unused) {
            return null;
        }
    }
}
