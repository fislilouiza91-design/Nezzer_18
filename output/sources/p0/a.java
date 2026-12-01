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
    public static a f65283c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f65284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HashMap f65285b;

    public static synchronized a b() {
        try {
            if (f65283c == null) {
                a aVar = new a();
                aVar.f65284a = new HashMap();
                aVar.f65285b = new HashMap();
                d.c().a(f65283c);
                f65283c = aVar;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f65283c;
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
                if (cVar.f65288b == null) {
                    try {
                        cVar.f65288b = Pattern.compile(str2);
                    } catch (PatternSyntaxException unused) {
                        n.g();
                    }
                }
                Pattern pattern = cVar.f65288b;
                if (pattern != null && pattern.matcher(str).matches()) {
                    if (!cVar.f65287a.startsWith("javascript:")) {
                        cVar.f65287a = "javascript:" + cVar.f65287a;
                    }
                    hVar.evaluateJavascript(cVar.f65287a);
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
            c(this.f65285b, hVar, str);
            c(this.f65284a, hVar, str);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // z0.b
    public final z0.c onEvent(int i12, z0.a aVar, Object... objArr) {
        if (i12 == 1002) {
            a(aVar.f75006a, aVar.f75007b);
        }
        return new z0.c(false);
    }
}
