package v;

import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.TreeMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g implements i, j {
    @Override // v.i, v.j
    public final boolean a(Class<?> cls) {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0047  */
    @Override // v.j
    public final Object b(Object obj) throws IllegalAccessException {
        Object objA;
        TreeMap treeMap = new TreeMap();
        Class<?> superclass = obj.getClass();
        Field[] declaredFields = superclass.getDeclaredFields();
        while (!superclass.equals(Object.class)) {
            if (declaredFields != null && declaredFields.length > 0) {
                for (Field field : declaredFields) {
                    if (field == null || "this$0".equals(field.getName())) {
                        objA = null;
                    } else {
                        boolean zIsAccessible = field.isAccessible();
                        field.setAccessible(true);
                        Object obj2 = field.get(obj);
                        if (obj2 == null) {
                            objA = null;
                        } else {
                            field.setAccessible(zIsAccessible);
                            objA = f.a(obj2);
                        }
                    }
                    if (objA != null) {
                        treeMap.put(field.getName(), objA);
                    }
                }
            }
            superclass = superclass.getSuperclass();
            declaredFields = superclass.getDeclaredFields();
        }
        return treeMap;
    }

    @Override // v.i
    public final Object c(Object obj, Type type) throws IllegalAccessException, InstantiationException {
        if (!obj.getClass().equals(e4.b.class)) {
            return null;
        }
        e4.b bVar = (e4.b) obj;
        Class superclass = (Class) type;
        Object objNewInstance = superclass.newInstance();
        while (!superclass.equals(Object.class)) {
            Field[] declaredFields = superclass.getDeclaredFields();
            if (declaredFields != null && declaredFields.length > 0) {
                for (Field field : declaredFields) {
                    String name = field.getName();
                    Type genericType = field.getGenericType();
                    if (bVar.f13028a.containsKey(name)) {
                        field.setAccessible(true);
                        field.set(objNewInstance, e.a(bVar.a(name), genericType));
                    }
                }
            }
            superclass = superclass.getSuperclass();
        }
        return objNewInstance;
    }
}
