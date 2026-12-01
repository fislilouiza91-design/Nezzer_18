package kotlin.reflect.jvm.internal.impl.protobuf;

import com.google.android.gms.internal.fido.d0;
import java.io.UnsupportedEncodingException;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j extends AbstractList<String> implements RandomAccess, k {
    public static final t b = new t(new j());
    public final ArrayList a;

    public j() {
        this.a = new ArrayList();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.k
    public final void F(l lVar) {
        this.a.add(lVar);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        this.a.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends String> collection) {
        return addAll(this.a.size(), collection);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.a.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.k
    public final List<?> f() {
        return Collections.unmodifiableList(this.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        ArrayList arrayList = this.a;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            String strR = cVar.r();
            if (cVar.h()) {
                arrayList.set(i, strR);
            }
            return strR;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = g.a;
        try {
            String str = new String(bArr, "UTF-8");
            if (d0.f(0, bArr.length, bArr) == 0) {
                arrayList.set(i, str);
            }
            return str;
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("UTF-8 not supported?", e);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.k
    public final t k() {
        return new t(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        Object objRemove = this.a.remove(i);
        ((AbstractList) this).modCount++;
        if (objRemove instanceof String) {
            return (String) objRemove;
        }
        if (objRemove instanceof c) {
            return ((c) objRemove).r();
        }
        byte[] bArr = (byte[]) objRemove;
        byte[] bArr2 = g.a;
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("UTF-8 not supported?", e);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        Object obj2 = this.a.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof c) {
            return ((c) obj2).r();
        }
        byte[] bArr = (byte[]) obj2;
        byte[] bArr2 = g.a;
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("UTF-8 not supported?", e);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.k
    public final c z(int i) {
        c lVar;
        ArrayList arrayList = this.a;
        Object obj = arrayList.get(i);
        if (obj instanceof c) {
            lVar = (c) obj;
        } else if (obj instanceof String) {
            String str = (String) obj;
            l lVar2 = c.a;
            try {
                lVar = new l(str.getBytes("UTF-8"));
            } catch (UnsupportedEncodingException e) {
                throw new RuntimeException("UTF-8 not supported?", e);
            }
        } else {
            byte[] bArr = (byte[]) obj;
            l lVar3 = c.a;
            int length = bArr.length;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 0, bArr2, 0, length);
            lVar = new l(bArr2);
        }
        if (lVar != obj) {
            arrayList.set(i, lVar);
        }
        return lVar;
    }

    public j(k kVar) {
        this.a = new ArrayList(kVar.size());
        addAll(kVar);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection<? extends String> collection) {
        if (collection instanceof k) {
            collection = ((k) collection).f();
        }
        boolean zAddAll = this.a.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }
}
