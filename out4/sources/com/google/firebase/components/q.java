package com.google.firebase.components;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q implements b {
    public final Set<Qualified<?>> a;
    public final Set<Qualified<?>> b;
    public final Set<Qualified<?>> c;
    public final b d;

    public static class a implements sk1.c {
        public final sk1.c a;

        public a(sk1.c cVar) {
            this.a = cVar;
        }
    }

    public q(com.google.firebase.components.a<?> aVar, b bVar) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (j jVar : aVar.c) {
            int i = jVar.c;
            boolean z = i == 0;
            int i2 = jVar.b;
            Qualified<?> qualified = jVar.a;
            if (z) {
                if (i2 == 2) {
                    hashSet4.add(qualified);
                } else {
                    hashSet.add(qualified);
                }
            } else if (i == 2) {
                hashSet3.add(qualified);
            } else if (i2 == 2) {
                hashSet5.add(qualified);
            } else {
                hashSet2.add(qualified);
            }
        }
        if (!aVar.g.isEmpty()) {
            hashSet.add(Qualified.a(sk1.c.class));
        }
        this.a = Collections.unmodifiableSet(hashSet);
        this.b = Collections.unmodifiableSet(hashSet2);
        Collections.unmodifiableSet(hashSet3);
        this.c = Collections.unmodifiableSet(hashSet4);
        Collections.unmodifiableSet(hashSet5);
        this.d = bVar;
    }

    @Override // com.google.firebase.components.b
    public final <T> T a(Class<T> cls) {
        if (this.a.contains(Qualified.a(cls))) {
            T t = (T) this.d.a(cls);
            return !cls.equals(sk1.c.class) ? t : (T) new a((sk1.c) t);
        }
        throw new DependencyException("Attempting to request an undeclared dependency " + cls + ".");
    }

    @Override // com.google.firebase.components.b
    public final <T> wk1.a<T> b(Qualified<T> qualified) {
        if (this.b.contains(qualified)) {
            return this.d.b(qualified);
        }
        throw new DependencyException("Attempting to request an undeclared dependency Provider<" + qualified + ">.");
    }

    @Override // com.google.firebase.components.b
    public final <T> Set<T> c(Qualified<T> qualified) {
        if (this.c.contains(qualified)) {
            return this.d.c(qualified);
        }
        throw new DependencyException("Attempting to request an undeclared dependency Set<" + qualified + ">.");
    }

    @Override // com.google.firebase.components.b
    public final <T> T d(Qualified<T> qualified) {
        if (this.a.contains(qualified)) {
            return (T) this.d.d(qualified);
        }
        throw new DependencyException("Attempting to request an undeclared dependency " + qualified + ".");
    }

    @Override // com.google.firebase.components.b
    public final <T> wk1.a<T> e(Class<T> cls) {
        return b(Qualified.a(cls));
    }

    public final Set f(Class cls) {
        return c(Qualified.a(cls));
    }
}
