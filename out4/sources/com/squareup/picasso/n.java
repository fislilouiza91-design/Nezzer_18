package com.squareup.picasso;

import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n extends ThreadPoolExecutor {

    public static final class a extends FutureTask<c> implements Comparable<a> {
        public final c a;

        public a(c cVar) {
            super(cVar, null);
            this.a = cVar;
        }

        @Override // java.lang.Comparable
        public final int compareTo(a aVar) {
            c cVar = this.a;
            Picasso.Priority priority = cVar.q;
            c cVar2 = aVar.a;
            Picasso.Priority priority2 = cVar2.q;
            return priority == priority2 ? cVar.a - cVar2.a : priority2.ordinal() - priority.ordinal();
        }
    }

    public final void f(int i) {
        setCorePoolSize(i);
        setMaximumPoolSize(i);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final Future<?> submit(Runnable runnable) {
        a aVar = new a((c) runnable);
        execute(aVar);
        return aVar;
    }
}
