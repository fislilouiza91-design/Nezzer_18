package s4;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f67908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f67909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f67910d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f67911e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f67912f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f67913g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f67914h;

    public final byte[] a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-533653720") ? (byte[]) iSurgeon.surgeon$dispatch("-533653720", new Object[]{this}) : this.f67911e;
    }

    public final d b(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-444591683")) {
            return (d) iSurgeon.surgeon$dispatch("-444591683", new Object[]{this, Integer.valueOf(i12)});
        }
        int i13 = this.f67908b[i12];
        int iD = u4.a.d(i13, this.f67911e);
        if (iD == 0) {
            return d.J(new String(this.f67911e, i13 + 8, u4.a.d(i13 + 4, this.f67911e) - 1, Charset.forName("UTF-8")));
        }
        throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(iD, "not support const type:"));
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-525565359") ? ((Integer) iSurgeon.surgeon$dispatch("-525565359", new Object[]{this})).intValue() : this.f67912f;
    }

    public final int d(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "885862087") ? ((Integer) iSurgeon.surgeon$dispatch("885862087", new Object[]{this, Integer.valueOf(i12)})).intValue() : this.f67910d[i12];
    }

    public final int e(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-926959116") ? ((Integer) iSurgeon.surgeon$dispatch("-926959116", new Object[]{this, Integer.valueOf(i12)})).intValue() : this.f67909c[i12];
    }

    public final void f(byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-995057086")) {
            iSurgeon.surgeon$dispatch("-995057086", new Object[]{this, bArr, 0});
            return;
        }
        this.f67911e = bArr;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "588093846")) {
            iSurgeon2.surgeon$dispatch("588093846", new Object[]{this});
        } else {
            if (u4.a.d(0, this.f67911e) != 1718843492) {
                throw new IllegalArgumentException("Invalid binary, invalid magic number");
            }
            int iB = u4.a.b(4, this.f67911e);
            if (iB > 1) {
                throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(iB, "Invalid binary, newer format not support: "));
            }
            int iD = u4.a.d(8, this.f67911e);
            this.f67914h = iD;
            if (iD > this.f67911e.length) {
                throw new IllegalArgumentException("Invalid binary, offset: 0+ fileLen: " + this.f67914h + " > bytes.length: " + this.f67911e.length);
            }
        }
        int iD2 = u4.a.d(12, bArr);
        for (int i12 = 0; i12 < iD2; i12++) {
            int i13 = i12 * 12;
            if (u4.a.d(i13 + 16, bArr) == 1) {
                this.f67907a = u4.a.d(i13 + 20, bArr);
                break;
            }
        }
        if (this.f67907a == 0) {
            throw new IllegalArgumentException("Invalid binary, no const section");
        }
        int i14 = iD2 * 12;
        int iD3 = u4.a.d(i14 + 16, bArr);
        this.f67913g = iD3;
        if (iD3 == 0) {
            throw new IllegalArgumentException("Empty binary, 0 expression");
        }
        this.f67909c = new int[iD3];
        this.f67910d = new int[iD3];
        for (int i15 = 0; i15 < this.f67913g; i15++) {
            int i16 = i15 * 8;
            this.f67909c[i15] = u4.a.d(i14 + 20 + i16, bArr);
            this.f67910d[i15] = u4.a.d(i14 + 24 + i16, bArr);
        }
        int iD4 = u4.a.d(this.f67907a, bArr);
        this.f67912f = iD4;
        this.f67908b = new int[iD4];
        for (int i17 = 0; i17 < this.f67912f; i17++) {
            this.f67908b[i17] = u4.a.d((i17 * 4) + this.f67907a + 4, bArr);
        }
    }
}
