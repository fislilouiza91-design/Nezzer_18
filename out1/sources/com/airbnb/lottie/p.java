package com.airbnb.lottie;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class p<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ExecutorService f6522e = Executors.newCachedThreadPool();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f6523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashSet f6524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f6525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public volatile n<T> f6526d;

    public class a extends FutureTask<n<T>> {
        public a(Callable<n<T>> callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        public final void done() {
            p pVar = p.this;
            if (isCancelled()) {
                return;
            }
            try {
                pVar.e(get());
            } catch (InterruptedException | ExecutionException e10) {
                pVar.e(new n<>(e10));
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public p() {
        throw null;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public p(Callable<n<T>> callable) {
        this.f6523a = new LinkedHashSet(1);
        this.f6524b = new LinkedHashSet(1);
        this.f6525c = new Handler(Looper.getMainLooper());
        this.f6526d = null;
        f6522e.execute(new a(callable));
    }

    public static void a(p pVar, Throwable th2) {
        synchronized (pVar) {
            ArrayList arrayList = new ArrayList(pVar.f6524b);
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((k) it.next()).onResult(th2);
                }
            } else {
                d7.e.f12826a.getClass();
                HashSet hashSet = d7.d.f12825a;
                if (!hashSet.contains("Lottie encountered an error but no failure listener was added:")) {
                    hashSet.add("Lottie encountered an error but no failure listener was added:");
                }
            }
        }
    }

    public final synchronized void b(k kVar) {
        try {
            if (this.f6526d != null && this.f6526d.f6519b != null) {
                kVar.onResult(this.f6526d.f6519b);
            }
            this.f6524b.add(kVar);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void c(k kVar) {
        try {
            if (this.f6526d != null && this.f6526d.f6518a != null) {
                kVar.onResult(this.f6526d.f6518a);
            }
            this.f6523a.add(kVar);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void d(k kVar) {
        this.f6523a.remove(kVar);
    }

    public final void e(@Nullable n<T> nVar) {
        if (this.f6526d != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.f6526d = nVar;
        this.f6525c.post(new o(this, 0));
    }
}
