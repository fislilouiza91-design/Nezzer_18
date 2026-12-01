package s4;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f15745b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f15746c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f15747d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f15748e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f15749f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f15750g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f15751h;

    public final byte[] a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-533653720") ? (byte[]) iSurgeon.surgeon$dispatch("-533653720", new Object[]{this}) : this.f15748e;
    }

    public final d b(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-444591683")) {
            return (d) iSurgeon.surgeon$dispatch("-444591683", new Object[]{this, Integer.valueOf(i10)});
        }
        int i11 = this.f15745b[i10];
        int iD = u4.a.d(i11, this.f15748e);
        if (iD == 0) {
            return d.J(new String(this.f15748e, i11 + 8, u4.a.d(i11 + 4, this.f15748e) - 1, Charset.forName("UTF-8")));
        }
        throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(iD, "not support const type:"));
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-525565359") ? ((Integer) iSurgeon.surgeon$dispatch("-525565359", new Object[]{this})).intValue() : this.f15749f;
    }

    public final int d(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "885862087") ? ((Integer) iSurgeon.surgeon$dispatch("885862087", new Object[]{this, Integer.valueOf(i10)})).intValue() : this.f15747d[i10];
    }

    public final int e(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-926959116") ? ((Integer) iSurgeon.surgeon$dispatch("-926959116", new Object[]{this, Integer.valueOf(i10)})).intValue() : this.f15746c[i10];
    }

    public final void f(byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-995057086")) {
            iSurgeon.surgeon$dispatch("-995057086", new Object[]{this, bArr, 0});
            return;
        }
        this.f15748e = bArr;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "588093846")) {
            iSurgeon2.surgeon$dispatch("588093846", new Object[]{this});
        } else {
            if (u4.a.d(0, this.f15748e) != 1718843492) {
                throw new IllegalArgumentException("Invalid binary, invalid magic number");
            }
            int iB = u4.a.b(4, this.f15748e);
            if (iB > 1) {
                throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(iB, "Invalid binary, newer format not support: "));
            }
            int iD = u4.a.d(8, this.f15748e);
            this.f15751h = iD;
            if (iD > this.f15748e.length) {
                throw new IllegalArgumentException("Invalid binary, offset: 0+ fileLen: " + this.f15751h + " > bytes.length: " + this.f15748e.length);
            }
        }
        int iD2 = u4.a.d(12, bArr);
        for (int i10 = 0; i10 < iD2; i10++) {
            int i11 = i10 * 12;
            if (u4.a.d(i11 + 16, bArr) == 1) {
                this.f15744a = u4.a.d(i11 + 20, bArr);
                break;
            }
        }
        if (this.f15744a == 0) {
            throw new IllegalArgumentException("Invalid binary, no const section");
        }
        int i12 = iD2 * 12;
        int iD3 = u4.a.d(i12 + 16, bArr);
        this.f15750g = iD3;
        if (iD3 == 0) {
            throw new IllegalArgumentException("Empty binary, 0 expression");
        }
        this.f15746c = new int[iD3];
        this.f15747d = new int[iD3];
        for (int i13 = 0; i13 < this.f15750g; i13++) {
            int i14 = i13 * 8;
            this.f15746c[i13] = u4.a.d(i12 + 20 + i14, bArr);
            this.f15747d[i13] = u4.a.d(i12 + 24 + i14, bArr);
        }
        int iD4 = u4.a.d(this.f15744a, bArr);
        this.f15749f = iD4;
        this.f15745b = new int[iD4];
        for (int i15 = 0; i15 < this.f15749f; i15++) {
            this.f15745b[i15] = u4.a.d((i15 * 4) + this.f15744a + 4, bArr);
        }
    }
}
