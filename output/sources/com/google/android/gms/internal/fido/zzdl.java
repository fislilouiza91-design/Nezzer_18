package com.google.android.gms.internal.fido;

import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class zzdl extends IOException {
    public zzdl(String str) {
        super(str);
    }

    public zzdl(String str, Throwable th2) {
        super("Error in decoding CborValue from bytes", th2);
    }
}
