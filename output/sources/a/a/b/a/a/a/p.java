package a.a.b.a.a.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class p extends RuntimeException {
    public p(Integer num, String str) {
        super(a(num, str));
        num.getClass();
    }

    public static String a(Integer num, String str) {
        StringBuilder sb2 = new StringBuilder("RPCException: ");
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

    public p(Integer num, String str, Throwable th2) {
        super(a(num, str), th2);
        num.getClass();
    }
}
