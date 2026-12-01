package y;

import android.app.Application;
import android.taobao.windvane.config.EnvEnum;
import android.text.TextUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static EnvEnum f73551l = EnvEnum.ONLINE;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static String f73552m = "3";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static Application f73553n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static a f73554o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f73555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f73556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f73557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f73558d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f73559e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f73560f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f73561g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String[] f73562h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f73563i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public c f73564j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f73565k;

    public a() {
        c cVar = new c();
        cVar.f73566a = "";
        cVar.f73567b = "";
        this.f73564j = cVar;
        this.f73565k = false;
    }

    public static synchronized a a() {
        try {
            if (f73554o == null) {
                synchronized (a.class) {
                    try {
                        if (f73554o == null) {
                            f73554o = new a();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
        return f73554o;
    }

    public final void b(e eVar) {
        if (eVar != null) {
            if (TextUtils.isEmpty(eVar.f73580b)) {
                throw new NullPointerException("initParams error, appKey is empty");
            }
            if (TextUtils.isEmpty(eVar.f73579a)) {
                this.f73555a = "hybrid@windvane_android_8.5.0";
            } else {
                this.f73555a = eVar.f73579a;
            }
            this.f73556b = eVar.f73580b;
            this.f73557c = eVar.f73581c;
            this.f73558d = eVar.f73582d;
            String[] strArr = eVar.f73583e;
            if (strArr != null) {
                this.f73562h = strArr;
            }
            if (!TextUtils.isEmpty(eVar.f73585g)) {
                this.f73559e = eVar.f73585g;
            }
            if (!TextUtils.isEmpty(eVar.f73586h)) {
                this.f73560f = eVar.f73586h;
            }
            this.f73563i = eVar.f73587i;
            c cVar = eVar.f73584f;
            if (cVar != null) {
                this.f73564j = cVar;
            }
            this.f73561g = eVar.f73588j;
        }
    }
}
