package androidx.paging;

import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class e<Key, Value> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f3135a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList<b> f3136b = new CopyOnWriteArrayList<>();

    public static abstract class a<Key, Value> {
        public abstract e<Key, Value> a();
    }

    public interface b {
        @AnyThread
        void a();
    }

    public static class c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3137a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final e f3138b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final PageResult.a<T> f3139c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public f1.a f3141e;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Object f3140d = new Object();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f3142f = false;

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ PageResult f3143a;

            public a(PageResult pageResult) {
                this.f3143a = pageResult;
            }

            @Override // java.lang.Runnable
            public final void run() {
                c cVar = c.this;
                cVar.f3139c.a(cVar.f3137a, this.f3143a);
            }
        }

        public c(@NonNull e eVar, int i10, @Nullable f1.a aVar, @NonNull PageResult.a aVar2) {
            this.f3138b = eVar;
            this.f3137a = i10;
            this.f3141e = aVar;
            this.f3139c = aVar2;
        }

        public final void a(@NonNull PageResult<T> pageResult) {
            f1.a aVar;
            synchronized (this.f3140d) {
                if (this.f3142f) {
                    throw new IllegalStateException("callback.onResult already called, cannot call again.");
                }
                this.f3142f = true;
                aVar = this.f3141e;
            }
            if (aVar != null) {
                aVar.execute(new a(pageResult));
            } else {
                this.f3139c.a(this.f3137a, pageResult);
            }
        }
    }

    @AnyThread
    public void a(@NonNull f.a aVar) {
        this.f3136b.add(aVar);
    }

    public abstract boolean b();

    @WorkerThread
    public boolean c() {
        return this.f3135a.get();
    }

    @AnyThread
    public void d(@NonNull f.a aVar) {
        this.f3136b.remove(aVar);
    }
}
