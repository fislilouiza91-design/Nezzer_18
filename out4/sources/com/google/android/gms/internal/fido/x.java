package com.google.android.gms.internal.fido;

import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import java.io.IOException;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class x extends z {
    public final char[] e;

    public x(w wVar) {
        super(wVar, (Character) null);
        this.e = new char[512];
        char[] cArr = wVar.b;
        if (cArr.length != 16) {
            throw new IllegalArgumentException();
        }
        for (int i = 0; i < 256; i++) {
            char[] cArr2 = this.e;
            cArr2[i] = cArr[i >>> 4];
            cArr2[i | 256] = cArr[i & 15];
        }
    }

    @Override // com.google.android.gms.internal.fido.z, com.google.android.gms.internal.fido.a0
    public final void a(StringBuilder sb, byte[] bArr, int i) throws IOException {
        j.b(0, i, bArr.length);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = bArr[i2] & Draft_75.END_OF_FRAME;
            char[] cArr = this.e;
            sb.append(cArr[i3]);
            sb.append(cArr[i3 | 256]);
        }
    }

    @Override // com.google.android.gms.internal.fido.z
    public final a0 c(w wVar, @CheckForNull Character ch) {
        return new x(wVar);
    }
}
