package a.a.b.a.a.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class f extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4b;

    public f(Integer num, String str) {
        super(a(num, str));
        this.f3a = num.intValue();
        this.f4b = str;
    }

    public static String a(Integer num, String str) {
        StringBuilder sb2 = new StringBuilder("Http Transport error");
        if (num != null) {
            sb2.append("[");
            sb2.append(num);
            sb2.append("]");
        }
        sb2.append(" : ");
        if (str != null) {
            sb2.append(str);
        }
        return sb2.toString();
    }
}
