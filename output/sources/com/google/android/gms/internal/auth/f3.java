package com.google.android.gms.internal.auth;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class f3 extends AbstractMap {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f43638g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f43639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f43640b = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map f43641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f43642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile e3 f43643e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map f43644f;

    public /* synthetic */ f3(int i12) {
        this.f43639a = i12;
        Map map = Collections.EMPTY_MAP;
        this.f43641c = map;
        this.f43644f = map;
    }

    public void a() {
        if (this.f43642d) {
            return;
        }
        this.f43641c = this.f43641c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f43641c);
        this.f43644f = this.f43644f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f43644f);
        this.f43642d = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        g();
        int iD = d(comparable);
        if (iD >= 0) {
            return ((c3) this.f43640b.get(iD)).setValue(obj);
        }
        g();
        boolean zIsEmpty = this.f43640b.isEmpty();
        int i12 = this.f43639a;
        if (zIsEmpty && !(this.f43640b instanceof ArrayList)) {
            this.f43640b = new ArrayList(i12);
        }
        int i13 = -(iD + 1);
        if (i13 >= i12) {
            return f().put(comparable, obj);
        }
        if (this.f43640b.size() == i12) {
            c3 c3Var = (c3) this.f43640b.remove(i12 - 1);
            f().put(c3Var.f43614a, c3Var.f43615b);
        }
        this.f43640b.add(i13, new c3(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        g();
        if (!this.f43640b.isEmpty()) {
            this.f43640b.clear();
        }
        if (this.f43641c.isEmpty()) {
            return;
        }
        this.f43641c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return d(comparable) >= 0 || this.f43641c.containsKey(comparable);
    }

    public final int d(Comparable comparable) {
        int size = this.f43640b.size();
        int i12 = size - 1;
        int i13 = 0;
        if (i12 >= 0) {
            int iCompareTo = comparable.compareTo(((c3) this.f43640b.get(i12)).f43614a);
            if (iCompareTo > 0) {
                return -(size + 1);
            }
            if (iCompareTo == 0) {
                return i12;
            }
        }
        while (i13 <= i12) {
            int i14 = (i13 + i12) / 2;
            int iCompareTo2 = comparable.compareTo(((c3) this.f43640b.get(i14)).f43614a);
            if (iCompareTo2 < 0) {
                i12 = i14 - 1;
            } else {
                if (iCompareTo2 <= 0) {
                    return i14;
                }
                i13 = i14 + 1;
            }
        }
        return -(i13 + 1);
    }

    public final Object e(int i12) {
        g();
        Object obj = ((c3) this.f43640b.remove(i12)).f43615b;
        if (!this.f43641c.isEmpty()) {
            Iterator it = f().entrySet().iterator();
            List list = this.f43640b;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new c3(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f43643e == null) {
            this.f43643e = new e3(this);
        }
        return this.f43643e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f3)) {
            return super.equals(obj);
        }
        f3 f3Var = (f3) obj;
        int size = size();
        if (size == f3Var.size()) {
            int size2 = this.f43640b.size();
            if (size2 != f3Var.f43640b.size()) {
                return entrySet().equals(f3Var.entrySet());
            }
            for (int i12 = 0; i12 < size2; i12++) {
                if (((Map.Entry) this.f43640b.get(i12)).equals((Map.Entry) f3Var.f43640b.get(i12))) {
                }
            }
            if (size2 != size) {
                return this.f43641c.equals(f3Var.f43641c);
            }
            return true;
        }
        return false;
    }

    public final SortedMap f() {
        g();
        if (this.f43641c.isEmpty() && !(this.f43641c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f43641c = treeMap;
            this.f43644f = treeMap.descendingMap();
        }
        return (SortedMap) this.f43641c;
    }

    public final void g() {
        if (this.f43642d) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iD = d(comparable);
        return iD >= 0 ? ((c3) this.f43640b.get(iD)).f43615b : this.f43641c.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.f43640b.size();
        int iHashCode = 0;
        for (int i12 = 0; i12 < size; i12++) {
            iHashCode += ((c3) this.f43640b.get(i12)).hashCode();
        }
        return this.f43641c.size() > 0 ? this.f43641c.hashCode() + iHashCode : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        g();
        Comparable comparable = (Comparable) obj;
        int iD = d(comparable);
        if (iD >= 0) {
            return e(iD);
        }
        if (this.f43641c.isEmpty()) {
            return null;
        }
        return this.f43641c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f43641c.size() + this.f43640b.size();
    }
}
