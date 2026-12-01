package com.google.firebase.components;

import com.taobao.ju.track.impl.TrackImpl;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set<Qualified<?>> f46401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set<Qualified<?>> f46402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set<Qualified<?>> f46403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f46404d;

    public static class a implements sk1.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final sk1.c f46405a;

        public a(sk1.c cVar) {
            this.f46405a = cVar;
        }
    }

    public q(com.google.firebase.components.a<?> aVar, b bVar) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (j jVar : aVar.f46358c) {
            int i12 = jVar.f46388c;
            boolean z12 = i12 == 0;
            int i13 = jVar.f46387b;
            Qualified<?> qualified = jVar.f46386a;
            if (z12) {
                if (i13 == 2) {
                    hashSet4.add(qualified);
                } else {
                    hashSet.add(qualified);
                }
            } else if (i12 == 2) {
                hashSet3.add(qualified);
            } else if (i13 == 2) {
                hashSet5.add(qualified);
            } else {
                hashSet2.add(qualified);
            }
        }
        if (!aVar.f46362g.isEmpty()) {
            hashSet.add(Qualified.a(sk1.c.class));
        }
        this.f46401a = Collections.unmodifiableSet(hashSet);
        this.f46402b = Collections.unmodifiableSet(hashSet2);
        Collections.unmodifiableSet(hashSet3);
        this.f46403c = Collections.unmodifiableSet(hashSet4);
        Collections.unmodifiableSet(hashSet5);
        this.f46404d = bVar;
    }

    @Override // com.google.firebase.components.b
    public final <T> T a(Class<T> cls) {
        if (this.f46401a.contains(Qualified.a(cls))) {
            T t7 = (T) this.f46404d.a(cls);
            return !cls.equals(sk1.c.class) ? t7 : (T) new a((sk1.c) t7);
        }
        throw new DependencyException("Attempting to request an undeclared dependency " + cls + TrackImpl.PARAM_INTERNAL_SPM_SPLIT);
    }

    @Override // com.google.firebase.components.b
    public final <T> wk1.a<T> b(Qualified<T> qualified) {
        if (this.f46402b.contains(qualified)) {
            return this.f46404d.b(qualified);
        }
        throw new DependencyException("Attempting to request an undeclared dependency Provider<" + qualified + ">.");
    }

    @Override // com.google.firebase.components.b
    public final <T> Set<T> c(Qualified<T> qualified) {
        if (this.f46403c.contains(qualified)) {
            return this.f46404d.c(qualified);
        }
        throw new DependencyException("Attempting to request an undeclared dependency Set<" + qualified + ">.");
    }

    @Override // com.google.firebase.components.b
    public final <T> T d(Qualified<T> qualified) {
        if (this.f46401a.contains(qualified)) {
            return (T) this.f46404d.d(qualified);
        }
        throw new DependencyException("Attempting to request an undeclared dependency " + qualified + TrackImpl.PARAM_INTERNAL_SPM_SPLIT);
    }

    @Override // com.google.firebase.components.b
    public final <T> wk1.a<T> e(Class<T> cls) {
        return b(Qualified.a(cls));
    }

    public final Set f(Class cls) {
        return c(Qualified.a(cls));
    }
}
