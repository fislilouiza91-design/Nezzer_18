package com.google.zxing.qrcode.decoder;

import com.google.zxing.FormatException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hl1.b f46661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f f46662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f46663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f46664d;

    public a(hl1.b bVar) throws FormatException {
        int i12 = bVar.f55075b;
        if (i12 < 21 || (i12 & 3) != 1) {
            throw FormatException.getFormatInstance();
        }
        this.f46661a = bVar;
    }

    public final int a(int i12, int i13, int i14) {
        boolean z12 = this.f46664d;
        hl1.b bVar = this.f46661a;
        return z12 ? bVar.b(i13, i12) : bVar.b(i12, i13) ? (i14 << 1) | 1 : i14 << 1;
    }

    public final e b() throws FormatException {
        e eVar = this.f46663c;
        if (eVar != null) {
            return eVar;
        }
        int iA = 0;
        int iA2 = 0;
        for (int i12 = 0; i12 < 6; i12++) {
            iA2 = a(i12, 8, iA2);
        }
        int iA3 = a(8, 7, a(8, 8, a(7, 8, iA2)));
        for (int i13 = 5; i13 >= 0; i13--) {
            iA3 = a(8, i13, iA3);
        }
        int i14 = this.f46661a.f55075b;
        int i15 = i14 - 7;
        for (int i16 = i14 - 1; i16 >= i15; i16--) {
            iA = a(8, i16, iA);
        }
        for (int i17 = i14 - 8; i17 < i14; i17++) {
            iA = a(i17, 8, iA);
        }
        e eVarA = e.a(iA3, iA);
        if (eVarA == null) {
            eVarA = e.a(iA3 ^ 21522, iA ^ 21522);
        }
        this.f46663c = eVarA;
        if (eVarA != null) {
            return eVarA;
        }
        throw FormatException.getFormatInstance();
    }

    public final f c() throws FormatException {
        f fVar = this.f46662b;
        if (fVar != null) {
            return fVar;
        }
        int i12 = this.f46661a.f55075b;
        int i13 = (i12 - 17) / 4;
        if (i13 <= 6) {
            return f.c(i13);
        }
        int i14 = i12 - 11;
        int iA = 0;
        int iA2 = 0;
        for (int i15 = 5; i15 >= 0; i15--) {
            for (int i16 = i12 - 9; i16 >= i14; i16--) {
                iA2 = a(i16, i15, iA2);
            }
        }
        f fVarB = f.b(iA2);
        if (fVarB != null && (fVarB.f46675a * 4) + 17 == i12) {
            this.f46662b = fVarB;
            return fVarB;
        }
        for (int i17 = 5; i17 >= 0; i17--) {
            for (int i18 = i12 - 9; i18 >= i14; i18--) {
                iA = a(i17, i18, iA);
            }
        }
        f fVarB2 = f.b(iA);
        if (fVarB2 == null || (fVarB2.f46675a * 4) + 17 != i12) {
            throw FormatException.getFormatInstance();
        }
        this.f46662b = fVarB2;
        return fVarB2;
    }

    public final void d() {
        if (this.f46663c == null) {
            return;
        }
        DataMask dataMask = DataMask.values()[this.f46663c.f46672b];
        hl1.b bVar = this.f46661a;
        dataMask.unmaskBitMatrix(bVar, bVar.f55075b);
    }
}
