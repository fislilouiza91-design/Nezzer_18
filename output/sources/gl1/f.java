package gl1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f53761e = new f(g.f53766b, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f53762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f53763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f53764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f53765d;

    public f(g gVar, int i12, int i13, int i14) {
        this.f53763b = gVar;
        this.f53762a = i12;
        this.f53764c = i13;
        this.f53765d = i14;
    }

    public final f a(int i12) {
        int i13;
        g eVar = this.f53763b;
        int i14 = this.f53762a;
        int i15 = this.f53765d;
        if (i14 == 4 || i14 == 2) {
            int[] iArr = d.f53755c[i14];
            i14 = 0;
            int i16 = iArr[0];
            int i17 = 65535 & i16;
            int i18 = i16 >> 16;
            eVar.getClass();
            i15 += i18;
            eVar = new e(eVar, i17, i18);
        }
        int i19 = this.f53764c;
        if (i19 == 0 || i19 == 31) {
            i13 = 18;
        } else {
            i13 = i19 == 62 ? 9 : 8;
        }
        int i22 = i19 + 1;
        f fVar = new f(eVar, i14, i22, i15 + i13);
        return i22 == 2078 ? fVar.b(i12 + 1) : fVar;
    }

    public final f b(int i12) {
        int i13 = this.f53764c;
        if (i13 == 0) {
            return this;
        }
        g gVar = this.f53763b;
        gVar.getClass();
        return new f(new a(gVar, i12 - i13, i13), this.f53762a, 0, this.f53765d);
    }

    public final boolean c(f fVar) {
        int i12;
        int i13 = this.f53765d + (d.f53755c[this.f53762a][fVar.f53762a] >> 16);
        int i14 = fVar.f53764c;
        if (i14 > 0 && ((i12 = this.f53764c) == 0 || i12 > i14)) {
            i13 += 10;
        }
        return i13 <= fVar.f53765d;
    }

    public final f d(int i12, int i13) {
        int i14 = this.f53765d;
        g eVar = this.f53763b;
        int i15 = this.f53762a;
        if (i12 != i15) {
            int i16 = d.f53755c[i15][i12];
            int i17 = 65535 & i16;
            int i18 = i16 >> 16;
            eVar.getClass();
            i14 += i18;
            eVar = new e(eVar, i17, i18);
        }
        int i19 = i12 == 2 ? 4 : 5;
        eVar.getClass();
        return new f(new e(eVar, i13, i19), i12, 0, i14 + i19);
    }

    public final f e(int i12, int i13) {
        int i14 = this.f53762a;
        int i15 = i14 == 2 ? 4 : 5;
        int i16 = d.f53757e[i14][i12];
        g gVar = this.f53763b;
        gVar.getClass();
        return new f(new e(new e(gVar, i16, i15), i13, 5), i14, 0, this.f53765d + i15 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", d.f53754b[this.f53762a], Integer.valueOf(this.f53765d), Integer.valueOf(this.f53764c));
    }
}
