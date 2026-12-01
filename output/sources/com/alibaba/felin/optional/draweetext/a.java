package com.alibaba.felin.optional.draweetext;

import android.os.Handler;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static a f12674d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RunnableC0130a f12677c = new RunnableC0130a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f12675a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f12676b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.alibaba.felin.optional.draweetext.a$a, reason: collision with other inner class name */
    public class RunnableC0130a implements Runnable {
        public RunnableC0130a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            a.a();
            a aVar = a.this;
            Iterator it = aVar.f12675a.iterator();
            while (it.hasNext()) {
                ((b) it.next()).release();
            }
            aVar.f12675a.clear();
        }
    }

    public interface b {
        void release();
    }

    public static void a() {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException();
        }
    }
}
