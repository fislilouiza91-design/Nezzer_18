package androidx.databinding;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ObservableArrayList<T> extends ArrayList<T> implements k<T> {
    private transient i mListeners = new i();

    private void notifyAdd(int i12, int i13) {
        i iVar = this.mListeners;
        if (iVar != null) {
            iVar.k(this, 2, i.j(i12, i13));
        }
    }

    private void notifyRemove(int i12, int i13) {
        i iVar = this.mListeners;
        if (iVar != null) {
            iVar.k(this, 4, i.j(i12, i13));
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

    @Override // androidx.databinding.k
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
    public T remove(int i12) {
        T t7 = (T) super.remove(i12);
        notifyRemove(i12, 1);
        return t7;
    }

    @Override // androidx.databinding.k
    public void removeOnListChangedCallback(k.a aVar) {
        i iVar = this.mListeners;
        if (iVar != null) {
            iVar.f(aVar);
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList
    public void removeRange(int i12, int i13) {
        super.removeRange(i12, i13);
        notifyRemove(i12, i13 - i12);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public T set(int i12, T t7) {
        T t12 = (T) super.set(i12, t7);
        i iVar = this.mListeners;
        if (iVar != null) {
            iVar.k(this, 1, i.j(i12, 1));
        }
        return t12;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public void add(int i12, T t7) {
        super.add(i12, t7);
        notifyAdd(i12, 1);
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
    public boolean addAll(int i12, Collection<? extends T> collection) {
        boolean zAddAll = super.addAll(i12, collection);
        if (zAddAll) {
            notifyAdd(i12, collection.size());
        }
        return zAddAll;
    }
}
