package com.bumptech.glide.load.engine.bitmap_recycle;

import android.util.Log;
import java.util.HashMap;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i implements com.bumptech.glide.load.engine.bitmap_recycle.b {
    public final g<a, Object> a = new g<>();
    public final b b = new b();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public final int e;
    public int f;

    public static final class a implements l {
        public final b a;
        public int b;
        public Class<?> c;

        public a(b bVar) {
            this.a = bVar;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.b == aVar.b && this.c == aVar.c) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            int i = this.b * 31;
            Class<?> cls = this.c;
            return i + (cls != null ? cls.hashCode() : 0);
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.l
        public final void offer() {
            this.a.a(this);
        }

        public final String toString() {
            return "Key{size=" + this.b + "array=" + this.c + '}';
        }
    }

    public static final class b extends c<a> {
        public final l b() {
            return new a(this);
        }
    }

    public i(int i) {
        this.e = i;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.b
    public final synchronized void a(int i) {
        try {
            if (i >= 40) {
                clearMemory();
            } else if (i >= 20 || i == 15) {
                e(this.e / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.load.engine.bitmap_recycle.b
    public final synchronized <T> T b(int i, Class<T> cls) {
        a aVar;
        int i2;
        try {
            Integer numCeilingKey = h(cls).ceilingKey(Integer.valueOf(i));
            if (numCeilingKey == null || ((i2 = this.f) != 0 && this.e / i2 < 2 && numCeilingKey.intValue() > i * 8)) {
                b bVar = this.b;
                l lVarB = (l) bVar.a.poll();
                if (lVarB == null) {
                    lVarB = bVar.b();
                }
                aVar = (a) lVarB;
                aVar.b = i;
                aVar.c = cls;
            } else {
                b bVar2 = this.b;
                int iIntValue = numCeilingKey.intValue();
                l lVarB2 = (l) bVar2.a.poll();
                if (lVarB2 == null) {
                    lVarB2 = bVar2.b();
                }
                aVar = (a) lVarB2;
                aVar.b = iIntValue;
                aVar.c = cls;
            }
        } catch (Throwable th) {
            throw th;
        }
        return (T) g(aVar, cls);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.b
    public final synchronized Object c() {
        a aVar;
        b bVar = this.b;
        l lVarB = (l) bVar.a.poll();
        if (lVarB == null) {
            lVarB = bVar.b();
        }
        aVar = (a) lVarB;
        aVar.b = 8;
        aVar.c = byte[].class;
        return g(aVar, byte[].class);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.b
    public final synchronized void clearMemory() {
        e(0);
    }

    public final void d(int i, Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMapH = h(cls);
        Integer num = navigableMapH.get(Integer.valueOf(i));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapH.remove(Integer.valueOf(i));
                return;
            } else {
                navigableMapH.put(Integer.valueOf(i), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
    }

    public final void e(int i) {
        while (this.f > i) {
            Object objC = this.a.c();
            uf1.l.b(objC);
            com.bumptech.glide.load.engine.bitmap_recycle.a aVarF = f(objC.getClass());
            this.f -= aVarF.a() * aVarF.b(objC);
            d(aVarF.b(objC), objC.getClass());
            if (Log.isLoggable(aVarF.getTag(), 2)) {
                aVarF.b(objC);
            }
        }
    }

    public final <T> com.bumptech.glide.load.engine.bitmap_recycle.a<T> f(Class<T> cls) {
        com.bumptech.glide.load.engine.bitmap_recycle.a<T> fVar;
        HashMap map = this.d;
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
        T t = (T) this.a.a(aVar);
        if (t != null) {
            this.f -= aVarF.a() * aVarF.b(t);
            d(aVarF.b(t), cls);
        }
        return t == null ? aVarF.newArray(aVar.b) : t;
    }

    public final NavigableMap<Integer, Integer> h(Class<?> cls) {
        HashMap map = this.c;
        NavigableMap<Integer, Integer> navigableMap = (NavigableMap) map.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        map.put(cls, treeMap);
        return treeMap;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.b
    public final synchronized <T> void put(T t) {
        Class<?> cls = t.getClass();
        com.bumptech.glide.load.engine.bitmap_recycle.a<T> aVarF = f(cls);
        int iB = aVarF.b(t);
        int iA = aVarF.a() * iB;
        if (iA <= this.e / 2) {
            b bVar = this.b;
            l lVarB = (l) bVar.a.poll();
            if (lVarB == null) {
                lVarB = bVar.b();
            }
            a aVar = (a) lVarB;
            aVar.b = iB;
            aVar.c = cls;
            this.a.b(aVar, t);
            NavigableMap<Integer, Integer> navigableMapH = h(cls);
            Integer num = navigableMapH.get(Integer.valueOf(aVar.b));
            Integer numValueOf = Integer.valueOf(aVar.b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapH.put(numValueOf, Integer.valueOf(iIntValue));
            this.f += iA;
            e(this.e);
        }
    }
}
