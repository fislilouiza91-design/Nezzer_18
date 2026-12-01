package p0;

import android.taobao.windvane.webview.h;
import android.text.TextUtils;
import c1.n;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import z0.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements z0.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static a f15179c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f15180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HashMap f15181b;

    public static synchronized a b() {
        try {
            if (f15179c == null) {
                a aVar = new a();
                aVar.f15180a = new HashMap();
                aVar.f15181b = new HashMap();
                d.c().a(f15179c);
                f15179c = aVar;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f15179c;
    }

    public static void c(HashMap map, h hVar, String str) {
        if (map == null || map.isEmpty() || hVar == null || TextUtils.isEmpty(str)) {
            n.a();
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            c cVar = (c) entry.getValue();
            if (cVar == null) {
                n.h();
            } else {
                if (n.e()) {
                    n.a();
                }
                if (cVar.f15184b == null) {
                    try {
                        cVar.f15184b = Pattern.compile(str2);
                    } catch (PatternSyntaxException unused) {
                        n.g();
                    }
                }
                Pattern pattern = cVar.f15184b;
                if (pattern != null && pattern.matcher(str).matches()) {
                    if (!cVar.f15183a.startsWith("javascript:")) {
                        cVar.f15183a = "javascript:" + cVar.f15183a;
                    }
                    hVar.evaluateJavascript(cVar.f15183a);
                    if (n.e()) {
                        n.a();
                        return;
                    }
                    return;
                }
            }
        }
    }

    public final synchronized void a(h hVar, String str) {
        try {
            if (n.e()) {
                n.a();
            }
            c(this.f15181b, hVar, str);
            c(this.f15180a, hVar, str);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // z0.b
    public final z0.c onEvent(int i10, z0.a aVar, Object... objArr) {
        if (i10 == 1002) {
            a(aVar.f17364a, aVar.f17365b);
        }
        return new z0.c(false);
    }
}
