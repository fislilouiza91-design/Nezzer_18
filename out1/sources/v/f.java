package v;

import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList f16543a;

    static {
        ArrayList arrayList = new ArrayList();
        f16543a = arrayList;
        arrayList.add(new l());
        arrayList.add(new d());
        arrayList.add(new c());
        arrayList.add(new h());
        arrayList.add(new b());
        arrayList.add(new a());
        arrayList.add(new g());
    }

    public static Object a(Object obj) {
        Object objB;
        if (obj == null) {
            return null;
        }
        for (j jVar : f16543a) {
            if (jVar.a(obj.getClass()) && (objB = jVar.b(obj)) != null) {
                return objB;
            }
        }
        throw new IllegalArgumentException("Unsupported Class : " + obj.getClass());
    }
}
