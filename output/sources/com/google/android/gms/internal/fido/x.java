package com.google.android.gms.internal.fido;

import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import java.io.IOException;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class x extends z {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final char[] f43830e;

    public x(w wVar) {
        super(wVar, (Character) null);
        this.f43830e = new char[512];
        char[] cArr = wVar.f43822b;
        if (cArr.length != 16) {
            throw new IllegalArgumentException();
        }
        for (int i12 = 0; i12 < 256; i12++) {
            char[] cArr2 = this.f43830e;
            cArr2[i12] = cArr[i12 >>> 4];
            cArr2[i12 | 256] = cArr[i12 & 15];
        }
    }

    @Override // com.google.android.gms.internal.fido.z, com.google.android.gms.internal.fido.a0
    public final void a(StringBuilder sb2, byte[] bArr, int i12) throws IOException {
        j.b(0, i12, bArr.length);
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = bArr[i13] & Draft_75.END_OF_FRAME;
            char[] cArr = this.f43830e;
            sb2.append(cArr[i14]);
            sb2.append(cArr[i14 | 256]);
        }
    }

    @Override // com.google.android.gms.internal.fido.z
    public final a0 c(w wVar, @CheckForNull Character ch2) {
        return new x(wVar);
    }
}
