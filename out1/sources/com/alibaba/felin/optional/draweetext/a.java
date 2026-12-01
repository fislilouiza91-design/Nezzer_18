package com.alibaba.felin.optional.draweetext;

import android.os.Handler;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static a f10565d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RunnableC0090a f10568c = new RunnableC0090a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f10566a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f10567b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.alibaba.felin.optional.draweetext.a$a, reason: collision with other inner class name */
    public class RunnableC0090a implements Runnable {
        public RunnableC0090a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            a.a();
            a aVar = a.this;
            Iterator it = aVar.f10566a.iterator();
            while (it.hasNext()) {
                ((b) it.next()).release();
            }
            aVar.f10566a.clear();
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
