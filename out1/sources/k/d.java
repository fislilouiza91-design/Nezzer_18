package k;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f14263a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f14264b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f14265c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f14266d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f14267e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final HashMap f14268f = new HashMap();

    public static synchronized String a(String str) {
        String str2 = "apdidTokenCache" + str;
        HashMap map = f14268f;
        if (map.containsKey(str2)) {
            String str3 = (String) map.get(str2);
            if (d.d.A(str3)) {
                return str3;
            }
        }
        return CodeInputView.EMPTY_TEXT;
    }

    public static synchronized void b() {
        Iterator it = f14268f.keySet().iterator();
        while (it.hasNext()) {
        }
    }

    public static synchronized void c(String str, String str2) {
        String str3 = "apdidTokenCache" + str;
        HashMap map = f14268f;
        if (map.containsKey(str3)) {
            map.remove(str3);
        }
        map.put(str3, str2);
    }

    public static synchronized void d(l.a aVar) {
        f14263a = aVar.f14476a;
        f14264b = aVar.f14477b;
        f14266d = aVar.f14479d;
        f14267e = aVar.f14480e;
        f14265c = aVar.f14478c;
        b();
    }
}
