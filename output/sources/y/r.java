package y;

import android.os.Handler;
import android.text.TextUtils;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class r implements z0.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f73643b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f73644c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f73645d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f73646e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f73647f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f73648g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f73649h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f73650i = "";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static long f73651j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static HashSet<String> f73652k = new HashSet<>();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final HashSet<String> f73653l = new HashSet<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Handler f73654a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final r f73655a;

        static {
            r rVar = new r();
            rVar.f73654a = null;
            z0.d.c().a(rVar);
            f73655a = rVar;
        }
    }

    public static void a() {
        if (!f.f73589a.f73607q || TextUtils.isEmpty(f73650i)) {
            f73652k = new HashSet<>();
            return;
        }
        z0.c cVarE = z0.d.c().e(6011, null, null, f73650i);
        if (cVarE.f75008a) {
            android.taobao.windvane.webview.n nVar = cVarE.f75009b;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002e  */
    /* JADX WARN: Code duplicated, block: B:19:0x0036  */
    /* JADX WARN: Code duplicated, block: B:20:0x0039  */
    @Override // z0.b
    public final z0.c onEvent(int i12, z0.a aVar, Object... objArr) {
        boolean z12 = false;
        boolean z13 = true;
        if (i12 == 6008) {
            String str = (String) objArr[0];
            if (TextUtils.isEmpty(str) || !str.equals(f73650i)) {
                return null;
            }
            f73646e = true;
            f73648g = true;
            a();
            return null;
        }
        if (i12 != 6012) {
            return null;
        }
        g gVar = f.f73589a;
        boolean z14 = gVar.f73607q;
        String str2 = gVar.f73608r;
        boolean z15 = f73649h;
        if (!z15 || z14) {
            if (!z15 && z14) {
                f73645d = true;
                f73647f = true;
            }
            if (f73650i.equals(str2)) {
                z13 = z12;
            } else {
                f73645d = true;
                if (!TextUtils.isEmpty(str2)) {
                    f73647f = true;
                }
            }
            f73649h = z14;
            f73650i = str2;
            if (z13 && f73643b) {
                return null;
            }
            a();
            return null;
        }
        f73645d = true;
        f73647f = false;
        z12 = true;
        if (f73650i.equals(str2)) {
            f73645d = true;
            if (!TextUtils.isEmpty(str2)) {
                f73647f = true;
            }
        } else {
            z13 = z12;
        }
        f73649h = z14;
        f73650i = str2;
        if (z13) {
        }
        a();
        return null;
    }
}
