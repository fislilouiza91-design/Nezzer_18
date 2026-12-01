package androidx.paging;

import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o<T> extends h<T> implements j.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final m<T> f3196l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final a f3197m;

    public class a extends PageResult.a<T> {
        public a() {
        }

        @Override // androidx.paging.PageResult.a
        @AnyThread
        public final void a(int i10, @NonNull PageResult<T> pageResult) {
            pageResult.getClass();
            boolean z10 = pageResult == PageResult.f3103d;
            o oVar = o.this;
            if (z10) {
                oVar.c();
                return;
            }
            if (oVar.f3170i.get()) {
                return;
            }
            if (i10 != 0 && i10 != 3) {
                throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i10, "unexpected resultType"));
            }
            j<T> jVar = oVar.f3165d;
            int size = jVar.f3177b.size();
            int i11 = pageResult.f3105b;
            List<T> list = pageResult.f3104a;
            if (size != 0) {
                jVar.g(i11, list, oVar);
                return;
            }
            oVar.f3164c.getClass();
            jVar.getClass();
            int size2 = (list.size() + 19) / 20;
            int i12 = 0;
            while (i12 < size2) {
                int i13 = i12 * 20;
                int i14 = i12 + 1;
                List<T> listSubList = list.subList(i13, Math.min(list.size(), i14 * 20));
                if (i12 == 0) {
                    jVar.e(list.size() - listSubList.size(), i11, listSubList);
                } else {
                    jVar.g(i13, listSubList, null);
                }
                i12 = i14;
            }
            oVar.p(0, jVar.size());
        }
    }

    @WorkerThread
    public o(@NonNull m mVar, @NonNull Executor executor, @NonNull h.b bVar, int i10) {
        super(new j(), f1.c.f13251c, executor, bVar);
        this.f3197m = new a();
        this.f3196l = mVar;
        this.f3164c.getClass();
        this.f3166e = i10;
        if (mVar.f3135a.get()) {
            c();
            return;
        }
        Math.max(0, Math.round((i10 - ((Math.max(Math.round(this.f3164c.f3172a / 20), 2) * 20) / 2)) / 20) * 20);
        Object obj = new Object();
        mVar.f();
        synchronized (obj) {
        }
    }

    @Override // androidx.paging.h
    public final void d(@NonNull h hVar, @NonNull androidx.paging.a.C0025a c0025a) {
        j<T> jVar = hVar.f3165d;
        if (!jVar.isEmpty()) {
            j<T> jVar2 = this.f3165d;
            if (jVar2.size() == jVar.size()) {
                this.f3164c.getClass();
                int i10 = jVar2.f3176a / 20;
                ArrayList<List<T>> arrayList = jVar2.f3177b;
                int size = arrayList.size();
                int i11 = 0;
                while (i11 < size) {
                    int i12 = i11 + i10;
                    int i13 = 0;
                    while (i13 < arrayList.size()) {
                        int i14 = i12 + i13;
                        if (!jVar2.d(i14) || jVar.d(i14)) {
                            break;
                        } else {
                            i13++;
                        }
                    }
                    if (i13 > 0) {
                        c0025a.a(i12 * 20, 20 * i13);
                        i11 += i13 - 1;
                    }
                    i11++;
                }
                return;
            }
        }
        throw new IllegalArgumentException("Invalid snapshot provided - doesn't appear to be a snapshot of this PagedList");
    }

    @Override // androidx.paging.h
    @NonNull
    public final e<?, T> e() {
        return this.f3196l;
    }

    @Override // androidx.paging.h
    @Nullable
    public final Object g() {
        return Integer.valueOf(this.f3166e);
    }

    @Override // androidx.paging.h
    public final boolean h() {
        return false;
    }

    @Override // androidx.paging.h
    public final void m(int i10) {
        this.f3164c.getClass();
        j<T> jVar = this.f3165d;
        int i11 = jVar.f3181f;
        ArrayList<List<T>> arrayList = jVar.f3177b;
        if (20 != i11) {
            if (20 < i11) {
                throw new IllegalArgumentException("Page size cannot be reduced");
            }
            if (arrayList.size() != 1 || jVar.f3178c != 0) {
                throw new IllegalArgumentException("Page size can change only if last page is only one present");
            }
            jVar.f3181f = 20;
        }
        int size = jVar.size();
        int i12 = jVar.f3181f;
        int i13 = ((size + i12) - 1) / i12;
        int iMax = Math.max((i10 - 20) / i12, 0);
        int iMin = Math.min((i10 + 20) / jVar.f3181f, i13 - 1);
        jVar.a(iMax, iMin);
        int i14 = jVar.f3176a / jVar.f3181f;
        while (iMax <= iMin) {
            int i15 = iMax - i14;
            if (arrayList.get(i15) == null) {
                arrayList.set(i15, j.f3175i);
                this.f3163b.execute(new p(this, iMax));
            }
            iMax++;
        }
    }
}
