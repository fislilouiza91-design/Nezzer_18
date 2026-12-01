package v;

import java.lang.reflect.Type;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList f71138a;

    static {
        ArrayList arrayList = new ArrayList();
        f71138a = arrayList;
        arrayList.add(new l());
        arrayList.add(new d());
        arrayList.add(new c());
        arrayList.add(new h());
        arrayList.add(new k());
        arrayList.add(new b());
        arrayList.add(new a());
        arrayList.add(new g());
    }

    public static final <T> T a(Object obj, Type type) {
        T t7;
        for (i iVar : f71138a) {
            if (iVar.a(d.d.c(type)) && (t7 = (T) iVar.c(obj, type)) != null) {
                return t7;
            }
        }
        return null;
    }
}
