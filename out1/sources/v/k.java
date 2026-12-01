package v;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k implements i {
    @Override // v.i, v.j
    public final boolean a(Class<?> cls) {
        return Set.class.isAssignableFrom(cls);
    }

    @Override // v.i
    public final Object c(Object obj, Type type) {
        if (!obj.getClass().equals(e4.a.class)) {
            return null;
        }
        e4.a aVar = (e4.a) obj;
        HashSet hashSet = new HashSet();
        Type type2 = type instanceof ParameterizedType ? ((ParameterizedType) type).getActualTypeArguments()[0] : Object.class;
        for (int i10 = 0; i10 < aVar.f13026a.size(); i10++) {
            hashSet.add(e.a(aVar.a(i10), type2));
        }
        return hashSet;
    }
}
