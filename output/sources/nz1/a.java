package nz1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.greenrobot.greendao.a<T, ?> f63558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final org.greenrobot.greendao.d<T> f63559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f63560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String[] f63561d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Thread f63562e = Thread.currentThread();

    public a(org.greenrobot.greendao.a<T, ?> aVar, String str, String[] strArr) {
        this.f63558a = aVar;
        this.f63559b = new org.greenrobot.greendao.d<>(aVar);
        this.f63560c = str;
        this.f63561d = strArr;
    }
}
