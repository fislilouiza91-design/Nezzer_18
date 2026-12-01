package com.google.firebase.components;

import androidx.annotation.Nullable;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f46356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set<Qualified<? super T>> f46357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set<j> f46358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f46359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f46360e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d<T> f46361f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Set<Class<?>> f46362g;

    /* JADX INFO: renamed from: com.google.firebase.components.a$a, reason: collision with other inner class name */
    public static class C0383a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f46363a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final HashSet f46364b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final HashSet f46365c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f46366d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f46367e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public d<T> f46368f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final HashSet f46369g;

        public C0383a(Class cls, Class[] clsArr) {
            HashSet hashSet = new HashSet();
            this.f46364b = hashSet;
            this.f46365c = new HashSet();
            this.f46366d = 0;
            this.f46367e = 0;
            this.f46369g = new HashSet();
            hashSet.add(Qualified.a(cls));
            for (Class cls2 : clsArr) {
                p.a(cls2, "Null interface");
                this.f46364b.add(Qualified.a(cls2));
            }
        }

        @CanIgnoreReturnValue
        public final void a(j jVar) {
            if (this.f46364b.contains(jVar.f46386a)) {
                throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
            }
            this.f46365c.add(jVar);
        }

        public final a<T> b() {
            if (this.f46368f != null) {
                return new a<>(this.f46363a, new HashSet(this.f46364b), new HashSet(this.f46365c), this.f46366d, this.f46367e, this.f46368f, this.f46369g);
            }
            throw new IllegalStateException("Missing required property: factory.");
        }

        @CanIgnoreReturnValue
        public final void c(int i12) {
            if (!(this.f46366d == 0)) {
                throw new IllegalStateException("Instantiation type has already been set.");
            }
            this.f46366d = i12;
        }
    }

    public a(@Nullable String str, Set<Qualified<? super T>> set, Set<j> set2, int i12, int i13, d<T> dVar, Set<Class<?>> set3) {
        this.f46356a = str;
        this.f46357b = Collections.unmodifiableSet(set);
        this.f46358c = Collections.unmodifiableSet(set2);
        this.f46359d = i12;
        this.f46360e = i13;
        this.f46361f = dVar;
        this.f46362g = Collections.unmodifiableSet(set3);
    }

    public static <T> C0383a<T> a(Class<T> cls) {
        return new C0383a<>(cls, new Class[0]);
    }

    @SafeVarargs
    public static <T> a<T> b(T t7, Class<T> cls, Class<? super T>... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(Qualified.a(cls));
        for (Class<? super T> cls2 : clsArr) {
            p.a(cls2, "Null interface");
            hashSet.add(Qualified.a(cls2));
        }
        return new a<>(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new com.alibaba.aliexpress.android.search.activate.nav.activate.f(t7, 4), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.f46357b.toArray()) + ">{" + this.f46359d + ", type=" + this.f46360e + ", deps=" + Arrays.toString(this.f46358c.toArray()) + "}";
    }
}
