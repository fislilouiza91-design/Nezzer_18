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

    private void notifyAdd(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1073591748")) {
            iSurgeon.surgeon$dispatch("1073591748", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        i iVar = this.mListeners;
        if (iVar != null) {
            iVar.k(this, 2, i.j(i12, i13));
        }
    }

    private void notifyRemove(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "251993953")) {
            iSurgeon.surgeon$dispatch("251993953", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        i iVar = this.mListeners;
        if (iVar != null) {
            iVar.k(this, 4, i.j(i12, i13));
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(T t7) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-391270885")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-391270885", new Object[]{this, t7})).booleanValue();
        }
        super.add(t7);
        notifyAdd(size() - 1, 1);
        return true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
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

    @Override // androidx.databinding.k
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
    public T remove(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1616728921")) {
            return (T) iSurgeon.surgeon$dispatch("1616728921", new Object[]{this, Integer.valueOf(i12)});
        }
        T t7 = (T) super.remove(i12);
        notifyRemove(i12, 1);
        return t7;
    }

    @Override // androidx.databinding.k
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
    public void removeRange(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1005010467")) {
            iSurgeon.surgeon$dispatch("1005010467", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            super.removeRange(i12, i13);
            notifyRemove(i12, i13 - i12);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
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
    public T set(int i12, T t7) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1001745293")) {
            return (T) iSurgeon.surgeon$dispatch("1001745293", new Object[]{this, Integer.valueOf(i12), t7});
        }
        T t12 = (T) super.set(i12, t7);
        i iVar = this.mListeners;
        if (iVar != null) {
            iVar.k(this, 1, i.j(i12, 1));
        }
        return t12;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public void add(int i12, T t7) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-503656124")) {
            iSurgeon.surgeon$dispatch("-503656124", new Object[]{this, Integer.valueOf(i12), t7});
        } else {
            super.add(i12, t7);
            notifyAdd(i12, 1);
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

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public boolean addAll(int i12, Collection<? extends T> collection) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1190797226")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1190797226", new Object[]{this, Integer.valueOf(i12), collection})).booleanValue();
        }
        boolean zAddAll = super.addAll(i12, collection);
        if (zAddAll) {
            notifyAdd(i12, collection.size());
        }
        return zAddAll;
    }
}
