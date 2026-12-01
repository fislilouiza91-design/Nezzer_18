package il1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f56020h = new a(4201, 4096, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f56021i = new a(1033, 1024, 1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f56022j = new a(67, 64, 1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f56023k = new a(19, 16, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f56024l = new a(285, 256, 0);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f56025m = new a(301, 256, 1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f56026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f56027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f56028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f56029d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f56030e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f56031f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f56032g;

    public a(int i12, int i13, int i14) {
        this.f56031f = i12;
        this.f56030e = i13;
        this.f56032g = i14;
        this.f56026a = new int[i13];
        this.f56027b = new int[i13];
        int i15 = 1;
        for (int i16 = 0; i16 < i13; i16++) {
            this.f56026a[i16] = i15;
            i15 <<= 1;
            if (i15 >= i13) {
                i15 = (i15 ^ i12) & (i13 - 1);
            }
        }
        for (int i17 = 0; i17 < i13 - 1; i17++) {
            this.f56027b[this.f56026a[i17]] = i17;
        }
        this.f56028c = new b(this, new int[]{0});
        this.f56029d = new b(this, new int[]{1});
    }

    public final b a(int i12, int i13) {
        if (i12 < 0) {
            throw new IllegalArgumentException();
        }
        if (i13 == 0) {
            return this.f56028c;
        }
        int[] iArr = new int[i12 + 1];
        iArr[0] = i13;
        return new b(this, iArr);
    }

    public final int b(int i12) {
        if (i12 == 0) {
            throw new ArithmeticException();
        }
        return this.f56026a[(this.f56030e - this.f56027b[i12]) - 1];
    }

    public final int c(int i12, int i13) {
        if (i12 == 0 || i13 == 0) {
            return 0;
        }
        int[] iArr = this.f56027b;
        return this.f56026a[(iArr[i12] + iArr[i13]) % (this.f56030e - 1)];
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GF(0x");
        sb2.append(Integer.toHexString(this.f56031f));
        sb2.append(',');
        return android.taobao.windvane.webview.c.a(sb2, this.f56030e, ')');
    }
}
