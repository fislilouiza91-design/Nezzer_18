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
    public static final ExecutorService f8626e = Executors.newCachedThreadPool();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f8627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashSet f8628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f8629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public volatile n<T> f8630d;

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
            } catch (InterruptedException | ExecutionException e12) {
                pVar.e(new n<>(e12));
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public p() {
        throw null;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public p(Callable<n<T>> callable) {
        this.f8627a = new LinkedHashSet(1);
        this.f8628b = new LinkedHashSet(1);
        this.f8629c = new Handler(Looper.getMainLooper());
        this.f8630d = null;
        f8626e.execute(new a(callable));
    }

    public static void a(p pVar, Throwable th2) {
        synchronized (pVar) {
            ArrayList arrayList = new ArrayList(pVar.f8628b);
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((k) it.next()).onResult(th2);
                }
            } else {
                d7.e.f50956a.getClass();
                HashSet hashSet = d7.d.f50955a;
                if (!hashSet.contains("Lottie encountered an error but no failure listener was added:")) {
                    hashSet.add("Lottie encountered an error but no failure listener was added:");
                }
            }
        }
    }

    public final synchronized void b(k kVar) {
        try {
            if (this.f8630d != null && this.f8630d.f8623b != null) {
                kVar.onResult(this.f8630d.f8623b);
            }
            this.f8628b.add(kVar);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void c(k kVar) {
        try {
            if (this.f8630d != null && this.f8630d.f8622a != null) {
                kVar.onResult(this.f8630d.f8622a);
            }
            this.f8627a.add(kVar);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void d(k kVar) {
        this.f8627a.remove(kVar);
    }

    public final void e(@Nullable n<T> nVar) {
        if (this.f8630d != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.f8630d = nVar;
        this.f8629c.post(new o(this, 0));
    }
}
