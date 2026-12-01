package androidx.coroutines;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ObservableArrayList<T> extends ArrayList<T> implements k<T> {
    private transient i mListeners = new i();

    private void notifyAdd(int i10, int i11) {
        i iVar = this.mListeners;
        if (iVar != null) {
            iVar.k(this, 2, i.j(i10, i11));
        }
    }

    private void notifyRemove(int i10, int i11) {
        i iVar = this.mListeners;
        if (iVar != null) {
            iVar.k(this, 4, i.j(i10, i11));
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(T t7) {
        super.add(t7);
        notifyAdd(size() - 1, 1);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends T> collection) {
        int size = size();
        boolean zAddAll = super.addAll(collection);
        if (zAddAll) {
            notifyAdd(size, size() - size);
        }
        return zAddAll;
    }

    @Override // androidx.coroutines.k
    public void addOnListChangedCallback(k.a aVar) {
        if (this.mListeners == null) {
            this.mListeners = new i();
        }
        this.mListeners.a(aVar);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        int size = size();
        super.clear();
        if (size != 0) {
            notifyRemove(0, size);
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public T remove(int i10) {
        T t7 = (T) super.remove(i10);
        notifyRemove(i10, 1);
        return t7;
    }

    @Override // androidx.coroutines.k
    public void removeOnListChangedCallback(k.a aVar) {
        i iVar = this.mListeners;
        if (iVar != null) {
            iVar.f(aVar);
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList
    public void removeRange(int i10, int i11) {
        super.removeRange(i10, i11);
        notifyRemove(i10, i11 - i10);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public T set(int i10, T t7) {
        T t10 = (T) super.set(i10, t7);
        i iVar = this.mListeners;
        if (iVar != null) {
            iVar.k(this, 1, i.j(i10, 1));
        }
        return t10;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public void add(int i10, T t7) {
        super.add(i10, t7);
        notifyAdd(i10, 1);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection<? extends T> collection) {
        boolean zAddAll = super.addAll(i10, collection);
        if (zAddAll) {
            notifyAdd(i10, collection.size());
        }
        return zAddAll;
    }
}
