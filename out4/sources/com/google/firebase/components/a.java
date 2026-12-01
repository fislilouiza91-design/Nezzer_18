package com.google.firebase.components;

import androidx.annotation.Nullable;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a<T> {
    public final String a;
    public final Set<Qualified<? super T>> b;
    public final Set<j> c;
    public final int d;
    public final int e;
    public final d<T> f;
    public final Set<Class<?>> g;

    /* JADX INFO: renamed from: com.google.firebase.components.a$a, reason: collision with other inner class name */
    public static class C0038a<T> {
        public String a = null;
        public final HashSet b;
        public final HashSet c;
        public int d;
        public int e;
        public d<T> f;
        public final HashSet g;

        public C0038a(Class cls, Class[] clsArr) {
            HashSet hashSet = new HashSet();
            this.b = hashSet;
            this.c = new HashSet();
            this.d = 0;
            this.e = 0;
            this.g = new HashSet();
            hashSet.add(Qualified.a(cls));
            for (Class cls2 : clsArr) {
                p.a(cls2, "Null interface");
                this.b.add(Qualified.a(cls2));
            }
        }

        @CanIgnoreReturnValue
        public final void a(j jVar) {
            if (this.b.contains(jVar.a)) {
                throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
            }
            this.c.add(jVar);
        }

        public final a<T> b() {
            if (this.f != null) {
                return new a<>(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e, this.f, this.g);
            }
            throw new IllegalStateException("Missing required property: factory.");
        }

        @CanIgnoreReturnValue
        public final void c(int i) {
            if (!(this.d == 0)) {
                throw new IllegalStateException("Instantiation type has already been set.");
            }
            this.d = i;
        }
    }

    public a(@Nullable String str, Set<Qualified<? super T>> set, Set<j> set2, int i, int i2, d<T> dVar, Set<Class<?>> set3) {
        this.a = str;
        this.b = Collections.unmodifiableSet(set);
        this.c = Collections.unmodifiableSet(set2);
        this.d = i;
        this.e = i2;
        this.f = dVar;
        this.g = Collections.unmodifiableSet(set3);
    }

    public static <T> C0038a<T> a(Class<T> cls) {
        return new C0038a<>(cls, new Class[0]);
    }

    @SafeVarargs
    public static <T> a<T> b(T t, Class<T> cls, Class<? super T>... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(Qualified.a(cls));
        for (Class<? super T> cls2 : clsArr) {
            p.a(cls2, "Null interface");
            hashSet.add(Qualified.a(cls2));
        }
        return new a<>(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new com.alibaba.aliexpress.android.search.activate.nav.activate.f(t, 4), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.b.toArray()) + ">{" + this.d + ", type=" + this.e + ", deps=" + Arrays.toString(this.c.toArray()) + "}";
    }
}
