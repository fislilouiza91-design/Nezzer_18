package v;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.TreeSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements i, j {
    @Override // v.i, v.j
    public final boolean a(Class<?> cls) {
        return Collection.class.isAssignableFrom(cls);
    }

    @Override // v.j
    public final Object b(Object obj) {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((Iterable) obj).iterator();
        while (it.hasNext()) {
            arrayList.add(f.a(it.next()));
        }
        return arrayList;
    }

    @Override // v.i
    public final Object c(Object obj, Type type) {
        Collection collectionNoneOf;
        if (!obj.getClass().equals(e4.a.class)) {
            return null;
        }
        Class<?> clsC = d.d.c(type);
        e4.a aVar = (e4.a) obj;
        if (clsC == AbstractCollection.class) {
            collectionNoneOf = new ArrayList();
        } else if (clsC.isAssignableFrom(HashSet.class)) {
            collectionNoneOf = new HashSet();
        } else if (clsC.isAssignableFrom(LinkedHashSet.class)) {
            collectionNoneOf = new LinkedHashSet();
        } else if (clsC.isAssignableFrom(TreeSet.class)) {
            collectionNoneOf = new TreeSet();
        } else if (clsC.isAssignableFrom(ArrayList.class)) {
            collectionNoneOf = new ArrayList();
        } else if (clsC.isAssignableFrom(EnumSet.class)) {
            collectionNoneOf = EnumSet.noneOf((Class) (type instanceof ParameterizedType ? ((ParameterizedType) type).getActualTypeArguments()[0] : Object.class));
        } else {
            try {
                collectionNoneOf = (Collection) clsC.newInstance();
            } catch (Exception unused) {
                throw new IllegalArgumentException("create instane error, class ".concat(clsC.getName()));
            }
        }
        if (!(type instanceof ParameterizedType)) {
            throw new IllegalArgumentException("Does not support the implement for generics.");
        }
        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
        for (int i10 = 0; i10 < aVar.f13026a.size(); i10++) {
            collectionNoneOf.add(e.a(aVar.a(i10), type2));
        }
        return collectionNoneOf;
    }
}
