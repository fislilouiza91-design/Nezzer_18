package y;

import android.app.Application;
import android.taobao.windvane.config.EnvEnum;
import android.text.TextUtils;
import com.alibaba.analytics.core.model.Log;
import com.alibaba.global.verifysdk.widget.CodeInputView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static EnvEnum f16947l = EnvEnum.ONLINE;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static String f16948m = Log.DEFAULT_PRIORITY;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static Application f16949n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static a f16950o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f16951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f16952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f16953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f16954d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f16955e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f16956f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f16957g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String[] f16958h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f16959i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public c f16960j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f16961k;

    public a() {
        c cVar = new c();
        cVar.f16962a = CodeInputView.EMPTY_TEXT;
        cVar.f16963b = CodeInputView.EMPTY_TEXT;
        this.f16960j = cVar;
        this.f16961k = false;
    }

    public static synchronized a a() {
        try {
            if (f16950o == null) {
                synchronized (a.class) {
                    try {
                        if (f16950o == null) {
                            f16950o = new a();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
        return f16950o;
    }

    public final void b(e eVar) {
        if (eVar != null) {
            if (TextUtils.isEmpty(eVar.f16976b)) {
                throw new NullPointerException("initParams error, appKey is empty");
            }
            if (TextUtils.isEmpty(eVar.f16975a)) {
                this.f16951a = "hybrid@windvane_android_8.5.0";
            } else {
                this.f16951a = eVar.f16975a;
            }
            this.f16952b = eVar.f16976b;
            this.f16953c = eVar.f16977c;
            this.f16954d = eVar.f16978d;
            String[] strArr = eVar.f16979e;
            if (strArr != null) {
                this.f16958h = strArr;
            }
            if (!TextUtils.isEmpty(eVar.f16981g)) {
                this.f16955e = eVar.f16981g;
            }
            if (!TextUtils.isEmpty(eVar.f16982h)) {
                this.f16956f = eVar.f16982h;
            }
            this.f16959i = eVar.f16983i;
            c cVar = eVar.f16980f;
            if (cVar != null) {
                this.f16960j = cVar;
            }
            this.f16957g = eVar.f16984j;
        }
    }
}
