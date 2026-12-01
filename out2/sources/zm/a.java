package zm;

import java.lang.reflect.Method;
import java.util.Collection;
import java.util.WeakHashMap;
import vm.b;
import vm.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    public final WeakHashMap<Class<?>, Collection<C0252a>> a = new WeakHashMap<>();

    /* JADX INFO: renamed from: zm.a$a, reason: collision with other inner class name */
    public static class C0252a {
        public Method a;
        public int b;
        public int c;
        public String d;
        public int e;
        public Class<?> f;

        public C0252a() {
            throw null;
        }
    }

    public static b a(d dVar, Class cls, Object obj, Method method, int i, int i2, String str, int i3) {
        ym.a aVar = new ym.a(obj, method, cls);
        String name = cls.getName();
        b bVar = new b();
        bVar.a = -1L;
        bVar.b = name;
        bVar.c = i;
        bVar.d = i2;
        bVar.e = i3;
        bVar.f = aVar;
        bVar.a = dVar.a.incrementAndGet();
        return bVar;
    }
}
