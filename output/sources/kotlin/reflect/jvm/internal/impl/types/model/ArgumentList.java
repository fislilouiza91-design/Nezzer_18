package kotlin.reflect.jvm.internal.impl.types.model;

import java.util.ArrayList;
import rw1.g;
import rw1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class ArgumentList extends ArrayList<h> implements g {
    public ArgumentList(int i12) {
        super(i12);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof h) {
            return contains((h) obj);
        }
        return false;
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof h) {
            return indexOf((h) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof h) {
            return lastIndexOf((h) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof h) {
            return remove((h) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    public /* bridge */ boolean contains(h hVar) {
        return super.contains((Object) hVar);
    }

    public /* bridge */ int indexOf(h hVar) {
        return super.indexOf((Object) hVar);
    }

    public /* bridge */ int lastIndexOf(h hVar) {
        return super.lastIndexOf((Object) hVar);
    }

    public /* bridge */ boolean remove(h hVar) {
        return super.remove((Object) hVar);
    }
}
