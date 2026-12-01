package android.taobao.windvane.embed;

import android.text.TextUtils;
import c1.n;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f280a = new ConcurrentHashMap();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f281a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ClassLoader f282b;
    }

    public static void a(Class cls, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ClassLoader classLoader = cls.getClassLoader();
        String name = cls.getName();
        a aVar = new a();
        aVar.f281a = name;
        aVar.f282b = classLoader;
        ConcurrentHashMap concurrentHashMap = f280a;
        if (concurrentHashMap.containsKey(str)) {
            String str2 = ((a) concurrentHashMap.get(str)).f281a;
            n.g();
        }
        concurrentHashMap.put(str, aVar);
    }
}
