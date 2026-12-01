package androidx.paging;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.ActivityChooserView;
import java.lang.ref.WeakReference;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class h<T> extends AbstractList<T> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f3161k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final f1.a f3162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Executor f3163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final b f3164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final j<T> f3165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3166e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public T f3167f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3168g = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3169h = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicBoolean f3170i = new AtomicBoolean(false);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList<WeakReference<a>> f3171j = new ArrayList<>();

    public static abstract class a {
        public abstract void a(int i10, int i11);

        public abstract void b(int i10, int i11);
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3172a;

        public b(int i10) {
            this.f3172a = i10;
        }
    }

    public h(@NonNull j jVar, @NonNull f1.a aVar, @NonNull Executor executor, @NonNull b bVar) {
        this.f3165d = jVar;
        this.f3162a = aVar;
        this.f3163b = executor;
        this.f3164c = bVar;
    }

    public void a(int i10, int i11) {
        o(i10, i11);
    }

    public final void b(@Nullable List list, @NonNull androidx.paging.a.C0025a c0025a) {
        if (list != null && list != this) {
            if (list.isEmpty()) {
                j<T> jVar = this.f3165d;
                if (!jVar.isEmpty()) {
                    c0025a.b(0, jVar.size());
                }
            } else {
                d((h) list, c0025a);
            }
        }
        ArrayList<WeakReference<a>> arrayList = this.f3171j;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size).get() == null) {
                arrayList.remove(size);
            }
        }
        arrayList.add(new WeakReference<>(c0025a));
    }

    public final void c() {
        this.f3170i.set(true);
    }

    public abstract void d(@NonNull h hVar, @NonNull androidx.paging.a.C0025a c0025a);

    @NonNull
    public abstract e<?, T> e();

    @Nullable
    public abstract Object g();

    @Override // java.util.AbstractList, java.util.List
    @Nullable
    public final T get(int i10) {
        T t7 = this.f3165d.get(i10);
        if (t7 != null) {
            this.f3167f = t7;
        }
        return t7;
    }

    public abstract boolean h();

    public boolean j() {
        return this.f3170i.get();
    }

    public boolean l() {
        return j();
    }

    public abstract void m(int i10);

    public final void o(int i10, int i11) {
        if (i11 != 0) {
            ArrayList<WeakReference<a>> arrayList = this.f3171j;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                a aVar = arrayList.get(size).get();
                if (aVar != null) {
                    aVar.a(i10, i11);
                }
            }
        }
    }

    public final void p(int i10, int i11) {
        if (i11 != 0) {
            ArrayList<WeakReference<a>> arrayList = this.f3171j;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                a aVar = arrayList.get(size).get();
                if (aVar != null) {
                    aVar.b(i10, i11);
                }
            }
        }
    }

    public final void q(@NonNull androidx.paging.a.C0025a c0025a) {
        ArrayList<WeakReference<a>> arrayList = this.f3171j;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            a aVar = arrayList.get(size).get();
            if (aVar == null || aVar == c0025a) {
                arrayList.remove(size);
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3165d.size();
    }
}
