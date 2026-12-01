package v;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements i, j {
    @Override // v.i, v.j
    public final boolean a(Class<?> cls) {
        return cls.isArray();
    }

    @Override // v.j
    public final Object b(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Object[]) obj) {
            arrayList.add(f.a(obj2));
        }
        return arrayList;
    }

    @Override // v.i
    public final Object c(Object obj, Type type) {
        if (!obj.getClass().equals(e4.a.class)) {
            return null;
        }
        e4.a aVar = (e4.a) obj;
        if (type instanceof GenericArrayType) {
            throw new IllegalArgumentException("Does not support generic array!");
        }
        Class<?> componentType = ((Class) type).getComponentType();
        int size = aVar.f13026a.size();
        Object objNewInstance = Array.newInstance(componentType, size);
        for (int i10 = 0; i10 < size; i10++) {
            Array.set(objNewInstance, i10, e.a(aVar.a(i10), componentType));
        }
        return objNewInstance;
    }
}
