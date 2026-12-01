package v;

import java.lang.reflect.Type;
import java.util.Date;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements i, j {
    @Override // v.i, v.j
    public final boolean a(Class<?> cls) {
        return Date.class.isAssignableFrom(cls);
    }

    @Override // v.j
    public final Object b(Object obj) {
        return Long.valueOf(((Date) obj).getTime());
    }

    @Override // v.i
    public final Object c(Object obj, Type type) {
        return new Date(((Long) obj).longValue());
    }
}
