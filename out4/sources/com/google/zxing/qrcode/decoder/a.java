package com.google.zxing.qrcode.decoder;

import com.google.zxing.FormatException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    public final hl1.b a;
    public f b;
    public e c;
    public boolean d;

    public a(hl1.b bVar) throws FormatException {
        int i = bVar.b;
        if (i < 21 || (i & 3) != 1) {
            throw FormatException.getFormatInstance();
        }
        this.a = bVar;
    }

    public final int a(int i, int i2, int i3) {
        boolean z = this.d;
        hl1.b bVar = this.a;
        return z ? bVar.b(i2, i) : bVar.b(i, i2) ? (i3 << 1) | 1 : i3 << 1;
    }

    public final e b() throws FormatException {
        e eVar = this.c;
        if (eVar != null) {
            return eVar;
        }
        int iA = 0;
        int iA2 = 0;
        for (int i = 0; i < 6; i++) {
            iA2 = a(i, 8, iA2);
        }
        int iA3 = a(8, 7, a(8, 8, a(7, 8, iA2)));
        for (int i2 = 5; i2 >= 0; i2--) {
            iA3 = a(8, i2, iA3);
        }
        int i3 = this.a.b;
        int i4 = i3 - 7;
        for (int i5 = i3 - 1; i5 >= i4; i5--) {
            iA = a(8, i5, iA);
        }
        for (int i6 = i3 - 8; i6 < i3; i6++) {
            iA = a(i6, 8, iA);
        }
        e eVarA = e.a(iA3, iA);
        if (eVarA == null) {
            eVarA = e.a(iA3 ^ 21522, iA ^ 21522);
        }
        this.c = eVarA;
        if (eVarA != null) {
            return eVarA;
        }
        throw FormatException.getFormatInstance();
    }

    public final f c() throws FormatException {
        f fVar = this.b;
        if (fVar != null) {
            return fVar;
        }
        int i = this.a.b;
        int i2 = (i - 17) / 4;
        if (i2 <= 6) {
            return f.c(i2);
        }
        int i3 = i - 11;
        int iA = 0;
        int iA2 = 0;
        for (int i4 = 5; i4 >= 0; i4--) {
            for (int i5 = i - 9; i5 >= i3; i5--) {
                iA2 = a(i5, i4, iA2);
            }
        }
        f fVarB = f.b(iA2);
        if (fVarB != null && (fVarB.a * 4) + 17 == i) {
            this.b = fVarB;
            return fVarB;
        }
        for (int i6 = 5; i6 >= 0; i6--) {
            for (int i7 = i - 9; i7 >= i3; i7--) {
                iA = a(i6, i7, iA);
            }
        }
        f fVarB2 = f.b(iA);
        if (fVarB2 == null || (fVarB2.a * 4) + 17 != i) {
            throw FormatException.getFormatInstance();
        }
        this.b = fVarB2;
        return fVarB2;
    }

    public final void d() {
        if (this.c == null) {
            return;
        }
        DataMask dataMask = DataMask.values()[this.c.b];
        hl1.b bVar = this.a;
        dataMask.unmaskBitMatrix(bVar, bVar.b);
    }
}
