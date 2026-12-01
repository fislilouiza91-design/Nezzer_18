package y;

import android.os.Handler;
import android.text.TextUtils;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class r implements z0.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f17039b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f17040c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f17041d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f17042e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f17043f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f17044g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f17045h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f17046i = "";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static long f17047j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static HashSet<String> f17048k = new HashSet<>();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final HashSet<String> f17049l = new HashSet<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Handler f17050a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final r f17051a;

        static {
            r rVar = new r();
            rVar.f17050a = null;
            z0.d.c().a(rVar);
            f17051a = rVar;
        }
    }

    public static void a() {
        if (!f.f16985a.f17003q || TextUtils.isEmpty(f17046i)) {
            f17048k = new HashSet<>();
            return;
        }
        z0.c cVarE = z0.d.c().e(6011, null, null, f17046i);
        if (cVarE.f17366a) {
            android.taobao.windvane.webview.n nVar = cVarE.f17367b;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002e  */
    /* JADX WARN: Code duplicated, block: B:19:0x0036  */
    /* JADX WARN: Code duplicated, block: B:20:0x0039  */
    @Override // z0.b
    public final z0.c onEvent(int i10, z0.a aVar, Object... objArr) {
        boolean z10 = false;
        boolean z11 = true;
        if (i10 == 6008) {
            String str = (String) objArr[0];
            if (TextUtils.isEmpty(str) || !str.equals(f17046i)) {
                return null;
            }
            f17042e = true;
            f17044g = true;
            a();
            return null;
        }
        if (i10 != 6012) {
            return null;
        }
        g gVar = f.f16985a;
        boolean z12 = gVar.f17003q;
        String str2 = gVar.f17004r;
        boolean z13 = f17045h;
        if (!z13 || z12) {
            if (!z13 && z12) {
                f17041d = true;
                f17043f = true;
            }
            if (f17046i.equals(str2)) {
                z11 = z10;
            } else {
                f17041d = true;
                if (!TextUtils.isEmpty(str2)) {
                    f17043f = true;
                }
            }
            f17045h = z12;
            f17046i = str2;
            if (z11 && f17039b) {
                return null;
            }
            a();
            return null;
        }
        f17041d = true;
        f17043f = false;
        z10 = true;
        if (f17046i.equals(str2)) {
            f17041d = true;
            if (!TextUtils.isEmpty(str2)) {
                f17043f = true;
            }
        } else {
            z11 = z10;
        }
        f17045h = z12;
        f17046i = str2;
        if (z11) {
        }
        a();
        return null;
    }
}
