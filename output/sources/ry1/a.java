package ry1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final char[] f67742e = {'+', '-', '*', '/', '%', '^', '!', '#', 167, '$', '&', ';', ':', '~', '<', '>', '|', '='};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f67743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f67744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f67745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f67746d;

    public a(int i12, int i13, boolean z12, String str) {
        this.f67743a = i12;
        this.f67744b = z12;
        this.f67745c = str;
        this.f67746d = i13;
    }

    public static boolean b(char c12) {
        char[] cArr = f67742e;
        for (int i12 = 0; i12 < 18; i12++) {
            if (c12 == cArr[i12]) {
                return true;
            }
        }
        return false;
    }

    public abstract double a(double... dArr);
}
