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

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t f59064b = new t(new j());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f59065a;

    public j() {
        this.f59065a = new ArrayList();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.k
    public final void F(l lVar) {
        this.f59065a.add(lVar);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i12, Object obj) {
        this.f59065a.add(i12, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends String> collection) {
        return addAll(this.f59065a.size(), collection);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f59065a.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.k
    public final List<?> f() {
        return Collections.unmodifiableList(this.f59065a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i12) {
        ArrayList arrayList = this.f59065a;
        Object obj = arrayList.get(i12);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            String strR = cVar.r();
            if (cVar.h()) {
                arrayList.set(i12, strR);
            }
            return strR;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = g.f59060a;
        try {
            String str = new String(bArr, "UTF-8");
            if (d0.f(0, bArr.length, bArr) == 0) {
                arrayList.set(i12, str);
            }
            return str;
        } catch (UnsupportedEncodingException e12) {
            throw new RuntimeException("UTF-8 not supported?", e12);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.k
    public final t k() {
        return new t(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i12) {
        Object objRemove = this.f59065a.remove(i12);
        ((AbstractList) this).modCount++;
        if (objRemove instanceof String) {
            return (String) objRemove;
        }
        if (objRemove instanceof c) {
            return ((c) objRemove).r();
        }
        byte[] bArr = (byte[]) objRemove;
        byte[] bArr2 = g.f59060a;
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e12) {
            throw new RuntimeException("UTF-8 not supported?", e12);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i12, Object obj) {
        Object obj2 = this.f59065a.set(i12, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof c) {
            return ((c) obj2).r();
        }
        byte[] bArr = (byte[]) obj2;
        byte[] bArr2 = g.f59060a;
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e12) {
            throw new RuntimeException("UTF-8 not supported?", e12);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f59065a.size();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.k
    public final c z(int i12) {
        c lVar;
        ArrayList arrayList = this.f59065a;
        Object obj = arrayList.get(i12);
        if (obj instanceof c) {
            lVar = (c) obj;
        } else if (obj instanceof String) {
            String str = (String) obj;
            l lVar2 = c.f59034a;
            try {
                lVar = new l(str.getBytes("UTF-8"));
            } catch (UnsupportedEncodingException e12) {
                throw new RuntimeException("UTF-8 not supported?", e12);
            }
        } else {
            byte[] bArr = (byte[]) obj;
            l lVar3 = c.f59034a;
            int length = bArr.length;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 0, bArr2, 0, length);
            lVar = new l(bArr2);
        }
        if (lVar != obj) {
            arrayList.set(i12, lVar);
        }
        return lVar;
    }

    public j(k kVar) {
        this.f59065a = new ArrayList(kVar.size());
        addAll(kVar);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i12, Collection<? extends String> collection) {
        if (collection instanceof k) {
            collection = ((k) collection).f();
        }
        boolean zAddAll = this.f59065a.addAll(i12, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }
}
