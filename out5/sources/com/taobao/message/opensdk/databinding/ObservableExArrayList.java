package com.taobao.message.opensdk.databinding;

import android.os.Handler;
import android.os.Looper;
import androidx.databinding.i;
import androidx.databinding.k;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ObservableExArrayList<T> extends ArrayList<T> implements k<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    protected transient i mListeners = new i();
    protected Handler mHandler = new Handler(Looper.getMainLooper());

    private void notifyAdd(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1073591748")) {
            iSurgeon.surgeon$dispatch("1073591748", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        i iVar = this.mListeners;
        if (iVar != null) {
            iVar.k(this, 2, i.j(i, i2));
        }
    }

    private void notifyRemove(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "251993953")) {
            iSurgeon.surgeon$dispatch("251993953", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        i iVar = this.mListeners;
        if (iVar != null) {
            iVar.k(this, 4, i.j(i, i2));
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(T t) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-391270885")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-391270885", new Object[]{this, t})).booleanValue();
        }
        super.add(t);
        notifyAdd(size() - 1, 1);
        return true;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends T> collection) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-675787709")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-675787709", new Object[]{this, collection})).booleanValue();
        }
        int size = size();
        boolean zAddAll = super.addAll(collection);
        if (zAddAll) {
            notifyAdd(size, size() - size);
        }
        return zAddAll;
    }

    public void addOnListChangedCallback(k.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1876085765")) {
            iSurgeon.surgeon$dispatch("-1876085765", new Object[]{this, aVar});
            return;
        }
        if (this.mListeners == null) {
            this.mListeners = new i();
        }
        this.mListeners.a(aVar);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1713871857")) {
            iSurgeon.surgeon$dispatch("-1713871857", new Object[]{this});
            return;
        }
        int size = size();
        super.clear();
        if (size != 0) {
            notifyRemove(0, size);
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public T remove(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1616728921")) {
            return (T) iSurgeon.surgeon$dispatch("1616728921", new Object[]{this, Integer.valueOf(i)});
        }
        T t = (T) super.remove(i);
        notifyRemove(i, 1);
        return t;
    }

    public void removeOnListChangedCallback(k.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "552435274")) {
            iSurgeon.surgeon$dispatch("552435274", new Object[]{this, aVar});
            return;
        }
        i iVar = this.mListeners;
        if (iVar != null) {
            iVar.f(aVar);
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList
    public void removeRange(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1005010467")) {
            iSurgeon.surgeon$dispatch("1005010467", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            super.removeRange(i, i2);
            notifyRemove(i, i2 - i);
        }
    }

    public void reset(Collection<? extends T> collection) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1287894082")) {
            iSurgeon.surgeon$dispatch("-1287894082", new Object[]{this, collection});
            return;
        }
        clear();
        if (collection == 0 || collection.isEmpty() || !super.addAll(collection) || this.mListeners == null) {
            return;
        }
        notifyAdd(0, size());
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public T set(int i, T t) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1001745293")) {
            return (T) iSurgeon.surgeon$dispatch("1001745293", new Object[]{this, Integer.valueOf(i), t});
        }
        T t2 = (T) super.set(i, t);
        i iVar = this.mListeners;
        if (iVar != null) {
            iVar.k(this, 1, i.j(i, 1));
        }
        return t2;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public void add(int i, T t) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-503656124")) {
            iSurgeon.surgeon$dispatch("-503656124", new Object[]{this, Integer.valueOf(i), t});
        } else {
            super.add(i, t);
            notifyAdd(i, 1);
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1759549610")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1759549610", new Object[]{this, obj})).booleanValue();
        }
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection<? extends T> collection) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1190797226")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1190797226", new Object[]{this, Integer.valueOf(i), collection})).booleanValue();
        }
        boolean zAddAll = super.addAll(i, collection);
        if (zAddAll) {
            notifyAdd(i, collection.size());
        }
        return zAddAll;
    }
}
