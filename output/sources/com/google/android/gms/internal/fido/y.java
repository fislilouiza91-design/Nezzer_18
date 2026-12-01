package com.google.android.gms.internal.fido;

import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import java.io.IOException;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class y extends z {
    public y(w wVar, @CheckForNull Character ch2) {
        super(wVar, ch2);
        if (wVar.f43822b.length != 64) {
            throw new IllegalArgumentException();
        }
    }

    @Override // com.google.android.gms.internal.fido.z, com.google.android.gms.internal.fido.a0
    public final void a(StringBuilder sb2, byte[] bArr, int i12) throws IOException {
        int i13 = 0;
        j.b(0, i12, bArr.length);
        for (int i14 = i12; i14 >= 3; i14 -= 3) {
            int i15 = ((bArr[i13 + 1] & Draft_75.END_OF_FRAME) << 8) | ((bArr[i13] & Draft_75.END_OF_FRAME) << 16) | (bArr[i13 + 2] & Draft_75.END_OF_FRAME);
            w wVar = this.f43833b;
            sb2.append(wVar.f43822b[i15 >>> 18]);
            char[] cArr = wVar.f43822b;
            sb2.append(cArr[(i15 >>> 12) & 63]);
            sb2.append(cArr[(i15 >>> 6) & 63]);
            sb2.append(cArr[i15 & 63]);
            i13 += 3;
        }
        if (i13 < i12) {
            d(i13, i12 - i13, sb2, bArr);
        }
    }

    @Override // com.google.android.gms.internal.fido.z
    public final a0 c(w wVar, @CheckForNull Character ch2) {
        return new y(wVar, ch2);
    }

    public y(String str, String str2) {
        this(new w(str, str2.toCharArray()), (Character) '=');
    }
}
