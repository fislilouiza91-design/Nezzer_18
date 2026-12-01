package com.google.android.gms.internal.fido;

import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import java.io.IOException;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class z extends a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f43833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @CheckForNull
    public final Character f43834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @CheckForNull
    public volatile a0 f43835d;

    public z(w wVar, @CheckForNull Character ch2) {
        this.f43833b = wVar;
        if (ch2 != null) {
            byte[] bArr = wVar.f43827g;
            if (bArr.length > 61 && bArr[61] != -1) {
                throw new IllegalArgumentException(k.a("Padding character %s was already in alphabet", ch2));
            }
        }
        this.f43834c = ch2;
    }

    @Override // com.google.android.gms.internal.fido.a0
    public void a(StringBuilder sb2, byte[] bArr, int i12) throws IOException {
        int i13 = 0;
        j.b(0, i12, bArr.length);
        while (i13 < i12) {
            w wVar = this.f43833b;
            d(i13, Math.min(wVar.f43826f, i12 - i13), sb2, bArr);
            i13 += wVar.f43826f;
        }
    }

    public a0 c(w wVar, @CheckForNull Character ch2) {
        return new z(wVar, ch2);
    }

    public final void d(int i12, int i13, StringBuilder sb2, byte[] bArr) throws IOException {
        j.b(i12, i12 + i13, bArr.length);
        w wVar = this.f43833b;
        if (i13 > wVar.f43826f) {
            throw new IllegalArgumentException();
        }
        int i14 = 0;
        long j12 = 0;
        for (int i15 = 0; i15 < i13; i15++) {
            j12 = (j12 | ((long) (bArr[i12 + i15] & Draft_75.END_OF_FRAME))) << 8;
        }
        int i16 = wVar.f43824d;
        int i17 = ((i13 + 1) * 8) - i16;
        while (i14 < i13 * 8) {
            sb2.append(wVar.f43822b[wVar.f43823c & ((int) (j12 >>> (i17 - i14)))]);
            i14 += i16;
        }
        if (this.f43834c != null) {
            while (i14 < wVar.f43826f * 8) {
                sb2.append('=');
                i14 += i16;
            }
        }
    }

    public final boolean equals(@CheckForNull Object obj) {
        if (obj instanceof z) {
            z zVar = (z) obj;
            if (this.f43833b.equals(zVar.f43833b)) {
                Character ch2 = this.f43834c;
                Character ch3 = zVar.f43834c;
                if (ch2 == ch3) {
                    return true;
                }
                if (ch2 != null && ch2.equals(ch3)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f43833b.hashCode();
        Character ch2 = this.f43834c;
        return iHashCode ^ (ch2 == null ? 0 : ch2.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BaseEncoding.");
        w wVar = this.f43833b;
        sb2.append(wVar);
        if (8 % wVar.f43824d != 0) {
            Character ch2 = this.f43834c;
            if (ch2 == null) {
                sb2.append(".omitPadding()");
            } else {
                sb2.append(".withPadChar('");
                sb2.append(ch2);
                sb2.append("')");
            }
        }
        return sb2.toString();
    }

    public z(String str, String str2) {
        this(new w(str, str2.toCharArray()), (Character) '=');
    }
}
