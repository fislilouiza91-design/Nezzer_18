package androidx.room;

import android.annotation.SuppressLint;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.p002lifecycle.LiveData;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m<T> extends LiveData<T> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final RoomDatabase f3341l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f3342m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Callable<T> f3343n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final g f3344o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final c f3345p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final AtomicBoolean f3346q = new AtomicBoolean(true);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final AtomicBoolean f3347r = new AtomicBoolean(false);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final AtomicBoolean f3348s = new AtomicBoolean(false);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final a f3349t = new a();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final b f3350u = new b();

    public class a implements Runnable {
        public a() {
        }

        /* JADX WARN: Bottom block not found for handler: all -> 0x00aa */
        @Override // java.lang.Runnable
        @androidx.annotation.WorkerThread
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() {
            /*
                Method dump skipped, instruction units count: 204
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.m.a.run():void");
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        @MainThread
        public final void run() {
            m mVar = m.this;
            boolean zE = mVar.e();
            if (mVar.f3346q.compareAndSet(false, true) && zE) {
                boolean z10 = mVar.f3342m;
                RoomDatabase roomDatabase = mVar.f3341l;
                (z10 ? roomDatabase.getTransactionExecutor() : roomDatabase.getQueryExecutor()).execute(mVar.f3349t);
            }
        }
    }

    public class c extends h.c {
        public c(String[] strArr) {
            super(strArr);
        }

        @Override // androidx.room.h.c
        public final void a(@NonNull Set<String> set) {
            f1.c cVarA = f1.c.a();
            b bVar = m.this.f3350u;
            if (cVarA.b()) {
                bVar.run();
            } else {
                cVarA.c(bVar);
            }
        }
    }

    @SuppressLint({"RestrictedApi"})
    public m(RoomDatabase roomDatabase, g gVar, boolean z10, Callable<T> callable, String[] strArr) {
        this.f3341l = roomDatabase;
        this.f3342m = z10;
        this.f3343n = callable;
        this.f3344o = gVar;
        this.f3345p = new c(strArr);
    }

    @Override // androidx.p002lifecycle.LiveData
    public final void h() {
        this.f3344o.f3299a.add(this);
        boolean z10 = this.f3342m;
        RoomDatabase roomDatabase = this.f3341l;
        (z10 ? roomDatabase.getTransactionExecutor() : roomDatabase.getQueryExecutor()).execute(this.f3349t);
    }

    @Override // androidx.p002lifecycle.LiveData
    public final void i() {
        this.f3344o.f3299a.remove(this);
    }
}
