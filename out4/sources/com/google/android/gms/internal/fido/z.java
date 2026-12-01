package com.google.android.gms.internal.fido;

import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import java.io.IOException;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class z extends a0 {
    public final w b;

    @CheckForNull
    public final Character c;

    @CheckForNull
    public volatile a0 d;

    public z(w wVar, @CheckForNull Character ch) {
        this.b = wVar;
        if (ch != null) {
            byte[] bArr = wVar.g;
            if (bArr.length > 61 && bArr[61] != -1) {
                throw new IllegalArgumentException(k.a("Padding character %s was already in alphabet", ch));
            }
        }
        this.c = ch;
    }

    @Override // com.google.android.gms.internal.fido.a0
    public void a(StringBuilder sb, byte[] bArr, int i) throws IOException {
        int i2 = 0;
        j.b(0, i, bArr.length);
        while (i2 < i) {
            w wVar = this.b;
            d(i2, Math.min(wVar.f, i - i2), sb, bArr);
            i2 += wVar.f;
        }
    }

    public a0 c(w wVar, @CheckForNull Character ch) {
        return new z(wVar, ch);
    }

    public final void d(int i, int i2, StringBuilder sb, byte[] bArr) throws IOException {
        j.b(i, i + i2, bArr.length);
        w wVar = this.b;
        if (i2 > wVar.f) {
            throw new IllegalArgumentException();
        }
        int i3 = 0;
        long j = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            j = (j | ((long) (bArr[i + i4] & Draft_75.END_OF_FRAME))) << 8;
        }
        int i5 = wVar.d;
        int i6 = ((i2 + 1) * 8) - i5;
        while (i3 < i2 * 8) {
            sb.append(wVar.b[wVar.c & ((int) (j >>> (i6 - i3)))]);
            i3 += i5;
        }
        if (this.c != null) {
            while (i3 < wVar.f * 8) {
                sb.append('=');
                i3 += i5;
            }
        }
    }

    public final boolean equals(@CheckForNull Object obj) {
        if (obj instanceof z) {
            z zVar = (z) obj;
            if (this.b.equals(zVar.b)) {
                Character ch = this.c;
                Character ch2 = zVar.c;
                if (ch == ch2) {
                    return true;
                }
                if (ch != null && ch.equals(ch2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode();
        Character ch = this.c;
        return iHashCode ^ (ch == null ? 0 : ch.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        w wVar = this.b;
        sb.append(wVar);
        if (8 % wVar.d != 0) {
            Character ch = this.c;
            if (ch == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(ch);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    public z(String str, String str2) {
        this(new w(str, str2.toCharArray()), (Character) '=');
    }
}
