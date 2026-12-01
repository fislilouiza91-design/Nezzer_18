package androidx.paging;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class m<T> extends e<Integer, T> {

    public static class a<Value> extends c<Integer, Value> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NonNull
        public final m<Value> f3192c;

        public a(@NonNull m<Value> mVar) {
            this.f3192c = mVar;
        }

        @Override // androidx.paging.e
        public final void a(@NonNull f.a aVar) {
            this.f3192c.a(aVar);
        }

        @Override // androidx.paging.e
        public final boolean c() {
            return this.f3192c.f3135a.get();
        }

        @Override // androidx.paging.e
        public final void d(@NonNull f.a aVar) {
            this.f3192c.d(aVar);
        }

        @Override // androidx.paging.c
        public final void e(int i10, @NonNull f1.a aVar, @NonNull d.a aVar2) {
            this.f3192c.e(1, i10 + 1, 20, aVar, aVar2);
        }

        @Override // androidx.paging.c
        public final void f(int i10, @NonNull f1.a aVar, @NonNull d.a aVar2) {
            int i11 = i10 - 1;
            if (i11 < 0) {
                this.f3192c.e(2, i11, 0, aVar, aVar2);
                return;
            }
            int iMin = Math.min(20, i10);
            this.f3192c.e(2, (i11 - iMin) + 1, iMin, aVar, aVar2);
        }

        @Override // androidx.paging.c
        public final void g(@Nullable Object obj, int i10, @NonNull f1.a aVar, @NonNull d.a aVar2) {
            m<Value> mVar = this.f3192c;
            mVar.getClass();
            Object obj2 = new Object();
            mVar.f();
            synchronized (obj2) {
            }
        }

        @Override // androidx.paging.c
        public final Object h(int i10) {
            return Integer.valueOf(i10);
        }
    }

    @Override // androidx.paging.e
    public final boolean b() {
        return false;
    }

    public final void e(int i10, int i11, int i12, @NonNull f1.a aVar, @NonNull PageResult.a aVar2) {
        e.c cVar = new e.c(this, i10, aVar, aVar2);
        if (i12 != 0) {
            g();
            return;
        }
        List list = Collections.EMPTY_LIST;
        if (cVar.f3138b.c()) {
            cVar.a(PageResult.f3103d);
        } else {
            cVar.a(new PageResult<>(i11, list));
        }
    }

    @WorkerThread
    public abstract void f();

    @WorkerThread
    public abstract void g();
}
