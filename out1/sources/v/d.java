package v;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements i, j {
    @Override // v.i, v.j
    public final boolean a(Class<?> cls) {
        return Enum.class.isAssignableFrom(cls);
    }

    @Override // v.j
    public final Object b(Object obj) {
        return ((Enum) obj).name();
    }

    @Override // v.i
    public final Object c(Object obj, Type type) {
        return Enum.valueOf((Class) type, obj.toString());
    }
}
