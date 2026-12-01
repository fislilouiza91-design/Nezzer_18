package com.google.android.gms.internal.fido;

import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import java.io.IOException;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class y extends z {
    public y(w wVar, @CheckForNull Character ch) {
        super(wVar, ch);
        if (wVar.b.length != 64) {
            throw new IllegalArgumentException();
        }
    }

    @Override // com.google.android.gms.internal.fido.z, com.google.android.gms.internal.fido.a0
    public final void a(StringBuilder sb, byte[] bArr, int i) throws IOException {
        int i2 = 0;
        j.b(0, i, bArr.length);
        for (int i3 = i; i3 >= 3; i3 -= 3) {
            int i4 = ((bArr[i2 + 1] & Draft_75.END_OF_FRAME) << 8) | ((bArr[i2] & Draft_75.END_OF_FRAME) << 16) | (bArr[i2 + 2] & Draft_75.END_OF_FRAME);
            w wVar = this.b;
            sb.append(wVar.b[i4 >>> 18]);
            char[] cArr = wVar.b;
            sb.append(cArr[(i4 >>> 12) & 63]);
            sb.append(cArr[(i4 >>> 6) & 63]);
            sb.append(cArr[i4 & 63]);
            i2 += 3;
        }
        if (i2 < i) {
            d(i2, i - i2, sb, bArr);
        }
    }

    @Override // com.google.android.gms.internal.fido.z
    public final a0 c(w wVar, @CheckForNull Character ch) {
        return new y(wVar, ch);
    }

    public y(String str, String str2) {
        this(new w(str, str2.toCharArray()), (Character) '=');
    }
}
