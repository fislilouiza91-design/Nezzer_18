package ml;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    public static final b c = new b(" unknown error");
    public int a;
    public String b;

    public b(String str) {
        this.a = -1;
        this.b = str;
    }

    public final String toString() {
        String str = this.b;
        int i = this.a;
        if (i == -1) {
            return str;
        }
        return "code:" + i + "  message:" + str;
    }

    public b(int i, String str) {
        this.b = str;
        this.a = i;
    }
}
