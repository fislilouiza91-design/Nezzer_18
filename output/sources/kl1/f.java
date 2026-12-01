package kl1;

import com.alibaba.wireless.security.SecExceptionCode;
import com.google.zxing.datamatrix.encoder.SymbolShapeHint;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final f[] f57834i = {new f(false, 3, 5, 8, 8, 1, 3, 5), new f(false, 5, 7, 10, 10, 1, 5, 7), new f(true, 5, 7, 16, 6, 1, 5, 7), new f(false, 8, 10, 12, 12, 1, 8, 10), new f(true, 10, 11, 14, 6, 2, 10, 11), new f(false, 12, 12, 14, 14, 1, 12, 12), new f(true, 16, 14, 24, 10, 1, 16, 14), new f(false, 18, 14, 16, 16, 1, 18, 14), new f(false, 22, 18, 18, 18, 1, 22, 18), new f(true, 22, 18, 16, 10, 2, 22, 18), new f(false, 30, 20, 20, 20, 1, 30, 20), new f(true, 32, 24, 16, 14, 2, 32, 24), new f(false, 36, 24, 22, 22, 1, 36, 24), new f(false, 44, 28, 24, 24, 1, 44, 28), new f(true, 49, 28, 22, 14, 2, 49, 28), new f(false, 62, 36, 14, 14, 4, 62, 36), new f(false, 86, 42, 16, 16, 4, 86, 42), new f(false, 114, 48, 18, 18, 4, 114, 48), new f(false, 144, 56, 20, 20, 4, 144, 56), new f(false, 174, 68, 22, 22, 4, 174, 68), new f(false, 204, 84, 24, 24, 4, 102, 42), new f(false, 280, 112, 14, 14, 16, 140, 56), new f(false, 368, 144, 16, 16, 16, 92, 36), new f(false, 456, 192, 18, 18, 16, 114, 48), new f(false, 576, 224, 20, 20, 16, 144, 56), new f(false, 696, 272, 22, 22, 16, 174, 68), new f(false, 816, 336, 24, 24, 16, SecExceptionCode.SEC_ERROR_INIT_LOAD_REQUIREMENT_ERROR, 56), new f(false, 1050, 408, 18, 18, 36, 175, 68), new f(false, 1304, 496, 20, 20, 36, 163, 62), new a(false, 1558, 620, 22, 22, 36, -1, 62)};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f57835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f57836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f57837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f57838d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f57839e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f57840f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f57841g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f57842h;

    public f(boolean z12, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        this.f57835a = z12;
        this.f57836b = i12;
        this.f57837c = i13;
        this.f57838d = i14;
        this.f57839e = i15;
        this.f57840f = i16;
        this.f57841g = i17;
        this.f57842h = i18;
    }

    public static f f(int i12, SymbolShapeHint symbolShapeHint, com.google.zxing.b bVar, com.google.zxing.b bVar2) {
        f[] fVarArr = f57834i;
        for (int i13 = 0; i13 < 30; i13++) {
            f fVar = fVarArr[i13];
            if (!(symbolShapeHint == SymbolShapeHint.FORCE_SQUARE && fVar.f57835a) && ((symbolShapeHint != SymbolShapeHint.FORCE_RECTANGLE || fVar.f57835a) && ((bVar == null || (fVar.d() >= 0 && (fVar.e() * fVar.f57839e) + (fVar.e() << 1) >= 0)) && ((bVar2 == null || (fVar.d() <= 0 && (fVar.e() * fVar.f57839e) + (fVar.e() << 1) <= 0)) && i12 <= fVar.f57836b)))) {
                return fVar;
            }
        }
        throw new IllegalArgumentException("Can't find a symbol arrangement that matches the message. Data codewords: ".concat(String.valueOf(i12)));
    }

    public int a(int i12) {
        return this.f57841g;
    }

    public final int b() {
        int i12 = 1;
        int i13 = this.f57840f;
        if (i13 != 1) {
            i12 = 2;
            if (i13 != 2 && i13 != 4) {
                if (i13 == 16) {
                    return 4;
                }
                if (i13 == 36) {
                    return 6;
                }
                throw new IllegalStateException("Cannot handle this number of data regions");
            }
        }
        return i12;
    }

    public int c() {
        return this.f57836b / this.f57841g;
    }

    public final int d() {
        return (b() * this.f57838d) + (b() << 1);
    }

    public final int e() {
        int i12 = this.f57840f;
        if (i12 == 1 || i12 == 2) {
            return 1;
        }
        if (i12 == 4) {
            return 2;
        }
        if (i12 == 16) {
            return 4;
        }
        if (i12 == 36) {
            return 6;
        }
        throw new IllegalStateException("Cannot handle this number of data regions");
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f57835a ? "Rectangular Symbol:" : "Square Symbol:");
        sb2.append(" data region ");
        int i12 = this.f57838d;
        sb2.append(i12);
        sb2.append('x');
        int i13 = this.f57839e;
        sb2.append(i13);
        sb2.append(", symbol size ");
        sb2.append(d());
        sb2.append('x');
        sb2.append((e() * i13) + (e() << 1));
        sb2.append(", symbol data size ");
        sb2.append(b() * i12);
        sb2.append('x');
        sb2.append(e() * i13);
        sb2.append(", codewords ");
        sb2.append(this.f57836b);
        sb2.append('+');
        sb2.append(this.f57837c);
        return sb2.toString();
    }
}
