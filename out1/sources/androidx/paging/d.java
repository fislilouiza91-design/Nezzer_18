package androidx.paging;

import androidx.annotation.AnyThread;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d<K, V> extends h<V> implements j.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final androidx.paging.c<K, V> f3122l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f3123m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f3124n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f3125o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3126p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final a f3127q;

    public class a extends PageResult.a<V> {
        public a() {
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // androidx.paging.PageResult.a
        @AnyThread
        public final void a(int i10, @NonNull PageResult<V> pageResult) {
            pageResult.getClass();
            boolean z10 = pageResult == PageResult.f3103d;
            d dVar = d.this;
            if (z10) {
                dVar.c();
                return;
            }
            if (dVar.f3170i.get()) {
                return;
            }
            j<T> jVar = dVar.f3165d;
            List<V> list = pageResult.f3104a;
            if (i10 == 0) {
                int i11 = pageResult.f3105b;
                jVar.e(0, i11, list);
                dVar.p(0, jVar.size());
                if (dVar.f3166e == -1) {
                    dVar.f3166e = (list.size() / 2) + i11;
                    return;
                }
                return;
            }
            if (i10 == 1) {
                jVar.getClass();
                int size = list.size();
                if (size == 0) {
                    return;
                }
                int i12 = jVar.f3181f;
                ArrayList<List<T>> arrayList = jVar.f3177b;
                if (i12 > 0) {
                    int size2 = ((List) ah1.c.a(1, arrayList)).size();
                    int i13 = jVar.f3181f;
                    if (size2 != i13 || size > i13) {
                        jVar.f3181f = -1;
                    }
                }
                arrayList.add(list);
                jVar.f3180e += size;
                int iMin = Math.min(jVar.f3178c, size);
                int i14 = size - iMin;
                if (iMin != 0) {
                    jVar.f3178c -= iMin;
                }
                jVar.f3183h += size;
                int i15 = (jVar.f3176a + jVar.f3180e) - size;
                int i16 = (dVar.f3126p - iMin) - i14;
                dVar.f3126p = i16;
                dVar.f3124n = false;
                if (i16 > 0) {
                    dVar.r();
                }
                dVar.o(i15, iMin);
                dVar.p(i15 + iMin, i14);
                return;
            }
            if (i10 != 2) {
                throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i10, "unexpected resultType "));
            }
            jVar.getClass();
            int size3 = list.size();
            if (size3 == 0) {
                return;
            }
            int i17 = jVar.f3181f;
            ArrayList<List<T>> arrayList2 = jVar.f3177b;
            if (i17 > 0 && size3 != i17) {
                if (arrayList2.size() != 1 || size3 <= jVar.f3181f) {
                    jVar.f3181f = -1;
                } else {
                    jVar.f3181f = size3;
                }
            }
            arrayList2.add(0, list);
            jVar.f3180e += size3;
            int iMin2 = Math.min(jVar.f3176a, size3);
            int i18 = size3 - iMin2;
            if (iMin2 != 0) {
                jVar.f3176a -= iMin2;
            }
            jVar.f3179d -= i18;
            jVar.f3182g += size3;
            int i19 = jVar.f3176a;
            int i20 = (dVar.f3125o - iMin2) - i18;
            dVar.f3125o = i20;
            dVar.f3123m = false;
            if (i20 > 0) {
                dVar.s();
            }
            dVar.o(i19, iMin2);
            dVar.p(0, i18);
            dVar.f3166e += i18;
            dVar.f3168g += i18;
            dVar.f3169h += i18;
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f3129a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f3130b;

        public b(int i10, Object obj) {
            this.f3129a = i10;
            this.f3130b = obj;
        }

        @Override // java.lang.Runnable
        public final void run() {
            d dVar = d.this;
            if (dVar.f3170i.get()) {
                return;
            }
            androidx.paging.c<K, V> cVar = dVar.f3122l;
            if (cVar.c()) {
                dVar.c();
                return;
            }
            dVar.f3164c.getClass();
            cVar.f(this.f3129a, dVar.f3162a, dVar.f3127q);
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f3132a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f3133b;

        public c(int i10, Object obj) {
            this.f3132a = i10;
            this.f3133b = obj;
        }

        @Override // java.lang.Runnable
        public final void run() {
            d dVar = d.this;
            if (dVar.f3170i.get()) {
                return;
            }
            androidx.paging.c<K, V> cVar = dVar.f3122l;
            if (cVar.c()) {
                dVar.c();
                return;
            }
            dVar.f3164c.getClass();
            cVar.e(this.f3132a, dVar.f3162a, dVar.f3127q);
        }
    }

    public d(@NonNull androidx.paging.c cVar, @NonNull Executor executor, @NonNull h.b bVar, @Nullable Object obj, int i10) {
        super(new j(), f1.c.f13251c, executor, bVar);
        this.f3123m = false;
        this.f3124n = false;
        this.f3125o = 0;
        this.f3126p = 0;
        a aVar = new a();
        this.f3127q = aVar;
        this.f3122l = cVar;
        this.f3166e = i10;
        if (cVar.c()) {
            c();
        } else {
            cVar.g(obj, this.f3164c.f3172a, this.f3162a, aVar);
        }
    }

    @Override // androidx.paging.h, androidx.paging.j.a
    @MainThread
    public final void a(int i10, int i11) {
        throw new IllegalStateException("Tiled callback on ContiguousPagedList");
    }

    @Override // androidx.paging.h
    @MainThread
    public final void d(@NonNull h hVar, @NonNull androidx.paging.a.C0025a c0025a) {
        j<T> jVar = hVar.f3165d;
        j<T> jVar2 = this.f3165d;
        int i10 = jVar2.f3183h - jVar.f3183h;
        int i11 = jVar2.f3182g - jVar.f3182g;
        int i12 = jVar.f3178c;
        int i13 = jVar.f3176a;
        if (jVar.isEmpty() || i10 < 0 || i11 < 0 || jVar2.f3178c != Math.max(i12 - i10, 0) || jVar2.f3176a != Math.max(i13 - i11, 0) || jVar2.f3180e != jVar.f3180e + i10 + i11) {
            throw new IllegalArgumentException("Invalid snapshot provided - doesn't appear to be a snapshot of this PagedList");
        }
        if (i10 != 0) {
            int iMin = Math.min(i12, i10);
            int i14 = i10 - iMin;
            int i15 = jVar.f3176a + jVar.f3180e;
            if (iMin != 0) {
                c0025a.a(i15, iMin);
            }
            if (i14 != 0) {
                c0025a.b(i15 + iMin, i14);
            }
        }
        if (i11 != 0) {
            int iMin2 = Math.min(i13, i11);
            int i16 = i11 - iMin2;
            if (iMin2 != 0) {
                c0025a.a(i13, iMin2);
            }
            if (i16 != 0) {
                c0025a.b(0, i16);
            }
        }
    }

    @Override // androidx.paging.h
    @NonNull
    public final e<?, V> e() {
        return this.f3122l;
    }

    @Override // androidx.paging.h
    @Nullable
    public final Object g() {
        return this.f3122l.h(this.f3166e);
    }

    @Override // androidx.paging.h
    public final boolean h() {
        return true;
    }

    @Override // androidx.paging.h
    @MainThread
    public final void m(int i10) {
        this.f3164c.getClass();
        j<T> jVar = this.f3165d;
        int i11 = jVar.f3176a;
        int i12 = 20 - (i10 - i11);
        int i13 = (i10 + 20) - (i11 + jVar.f3180e);
        int iMax = Math.max(i12, this.f3125o);
        this.f3125o = iMax;
        if (iMax > 0) {
            s();
        }
        int iMax2 = Math.max(i13, this.f3126p);
        this.f3126p = iMax2;
        if (iMax2 > 0) {
            r();
        }
    }

    @MainThread
    public final void r() {
        if (this.f3124n) {
            return;
        }
        this.f3124n = true;
        j<T> jVar = this.f3165d;
        this.f3163b.execute(new c(((jVar.f3176a + jVar.f3180e) - 1) + jVar.f3179d, androidx.appcompat.view.menu.a.a(1, (List) ah1.c.a(1, jVar.f3177b))));
    }

    @MainThread
    public final void s() {
        if (this.f3123m) {
            return;
        }
        this.f3123m = true;
        j<T> jVar = this.f3165d;
        this.f3163b.execute(new b(jVar.f3176a + jVar.f3179d, ((List) jVar.f3177b.get(0)).get(0)));
    }
}
