package com.bumptech.glide.load.engine.bitmap_recycle;

import android.util.Log;
import java.util.HashMap;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i implements com.bumptech.glide.load.engine.bitmap_recycle.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g<a, Object> f41538a = new g<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f41539b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f41540c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f41541d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f41542e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f41543f;

    public static final class a implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f41544a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f41545b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Class<?> f41546c;

        public a(b bVar) {
            this.f41544a = bVar;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.f41545b == aVar.f41545b && this.f41546c == aVar.f41546c) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            int i12 = this.f41545b * 31;
            Class<?> cls = this.f41546c;
            return i12 + (cls != null ? cls.hashCode() : 0);
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.l
        public final void offer() {
            this.f41544a.a(this);
        }

        public final String toString() {
            return "Key{size=" + this.f41545b + "array=" + this.f41546c + '}';
        }
    }

    public static final class b extends c<a> {
        public final l b() {
            return new a(this);
        }
    }

    public i(int i12) {
        this.f41542e = i12;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.b
    public final synchronized void a(int i12) {
        try {
            if (i12 >= 40) {
                clearMemory();
            } else if (i12 >= 20 || i12 == 15) {
                e(this.f41542e / 2);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.load.engine.bitmap_recycle.b
    public final synchronized <T> T b(int i12, Class<T> cls) {
        a aVar;
        int i13;
        try {
            Integer numCeilingKey = h(cls).ceilingKey(Integer.valueOf(i12));
            if (numCeilingKey == null || ((i13 = this.f41543f) != 0 && this.f41542e / i13 < 2 && numCeilingKey.intValue() > i12 * 8)) {
                b bVar = this.f41539b;
                l lVarB = (l) bVar.f41531a.poll();
                if (lVarB == null) {
                    lVarB = bVar.b();
                }
                aVar = (a) lVarB;
                aVar.f41545b = i12;
                aVar.f41546c = cls;
            } else {
                b bVar2 = this.f41539b;
                int iIntValue = numCeilingKey.intValue();
                l lVarB2 = (l) bVar2.f41531a.poll();
                if (lVarB2 == null) {
                    lVarB2 = bVar2.b();
                }
                aVar = (a) lVarB2;
                aVar.f41545b = iIntValue;
                aVar.f41546c = cls;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (T) g(aVar, cls);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.b
    public final synchronized Object c() {
        a aVar;
        b bVar = this.f41539b;
        l lVarB = (l) bVar.f41531a.poll();
        if (lVarB == null) {
            lVarB = bVar.b();
        }
        aVar = (a) lVarB;
        aVar.f41545b = 8;
        aVar.f41546c = byte[].class;
        return g(aVar, byte[].class);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.b
    public final synchronized void clearMemory() {
        e(0);
    }

    public final void d(int i12, Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMapH = h(cls);
        Integer num = navigableMapH.get(Integer.valueOf(i12));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapH.remove(Integer.valueOf(i12));
                return;
            } else {
                navigableMapH.put(Integer.valueOf(i12), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i12 + ", this: " + this);
    }

    public final void e(int i12) {
        while (this.f41543f > i12) {
            Object objC = this.f41538a.c();
            uf1.l.b(objC);
            com.bumptech.glide.load.engine.bitmap_recycle.a aVarF = f(objC.getClass());
            this.f41543f -= aVarF.a() * aVarF.b(objC);
            d(aVarF.b(objC), objC.getClass());
            if (Log.isLoggable(aVarF.getTag(), 2)) {
                aVarF.b(objC);
            }
        }
    }

    public final <T> com.bumptech.glide.load.engine.bitmap_recycle.a<T> f(Class<T> cls) {
        com.bumptech.glide.load.engine.bitmap_recycle.a<T> fVar;
        HashMap map = this.f41541d;
        com.bumptech.glide.load.engine.bitmap_recycle.a<T> aVar = (com.bumptech.glide.load.engine.bitmap_recycle.a) map.get(cls);
        if (aVar != null) {
            return aVar;
        }
        if (cls.equals(int[].class)) {
            fVar = new h();
        } else {
            if (!cls.equals(byte[].class)) {
                throw new IllegalArgumentException("No array pool found for: ".concat(cls.getSimpleName()));
            }
            fVar = new f();
        }
        map.put(cls, fVar);
        return fVar;
    }

    public final <T> T g(a aVar, Class<T> cls) {
        com.bumptech.glide.load.engine.bitmap_recycle.a<T> aVarF = f(cls);
        T t7 = (T) this.f41538a.a(aVar);
        if (t7 != null) {
            this.f41543f -= aVarF.a() * aVarF.b(t7);
            d(aVarF.b(t7), cls);
        }
        return t7 == null ? aVarF.newArray(aVar.f41545b) : t7;
    }

    public final NavigableMap<Integer, Integer> h(Class<?> cls) {
        HashMap map = this.f41540c;
        NavigableMap<Integer, Integer> navigableMap = (NavigableMap) map.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        map.put(cls, treeMap);
        return treeMap;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.b
    public final synchronized <T> void put(T t7) {
        Class<?> cls = t7.getClass();
        com.bumptech.glide.load.engine.bitmap_recycle.a<T> aVarF = f(cls);
        int iB = aVarF.b(t7);
        int iA = aVarF.a() * iB;
        if (iA <= this.f41542e / 2) {
            b bVar = this.f41539b;
            l lVarB = (l) bVar.f41531a.poll();
            if (lVarB == null) {
                lVarB = bVar.b();
            }
            a aVar = (a) lVarB;
            aVar.f41545b = iB;
            aVar.f41546c = cls;
            this.f41538a.b(aVar, t7);
            NavigableMap<Integer, Integer> navigableMapH = h(cls);
            Integer num = navigableMapH.get(Integer.valueOf(aVar.f41545b));
            Integer numValueOf = Integer.valueOf(aVar.f41545b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapH.put(numValueOf, Integer.valueOf(iIntValue));
            this.f41543f += iA;
            e(this.f41542e);
        }
    }
}
