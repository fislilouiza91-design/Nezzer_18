package nz1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class a<T> {
    public final org.greenrobot.greendao.a<T, ?> a;
    public final org.greenrobot.greendao.d<T> b;
    public final String c;
    public final String[] d;
    public final Thread e = Thread.currentThread();

    public a(org.greenrobot.greendao.a<T, ?> aVar, String str, String[] strArr) {
        this.a = aVar;
        this.b = new org.greenrobot.greendao.d<>(aVar);
        this.c = str;
        this.d = strArr;
    }
}
