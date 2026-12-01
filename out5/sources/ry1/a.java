package ry1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class a {
    public static final char[] e = {'+', '-', '*', '/', '%', '^', '!', '#', 167, '$', '&', ';', ':', '~', '<', '>', '|', '='};
    public final int a;
    public final boolean b;
    public final String c;
    public final int d;

    public a(int i, int i2, boolean z, String str) {
        this.a = i;
        this.b = z;
        this.c = str;
        this.d = i2;
    }

    public static boolean b(char c) {
        char[] cArr = e;
        for (int i = 0; i < 18; i++) {
            if (c == cArr[i]) {
                return true;
            }
        }
        return false;
    }

    public abstract double a(double... dArr);
}
