package com.uc.webview.base.task;

import com.uc.webview.base.Log;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class l {
    public static final /* synthetic */ int a = 0;

    public static f a(i iVar, long j) {
        Log.d("l", "postTask [" + iVar.c() + "] ");
        try {
            f fVar = new f(iVar);
            if (j <= 0) {
                ITaskExecutor iTaskExecutor = ITaskExecutor.Instance.get();
                if (iTaskExecutor == null) {
                    iTaskExecutor = p.a;
                }
                iTaskExecutor.execute(fVar);
                return fVar;
            }
            Log.d(iVar.c(), "execute delay " + j + "ms");
            ITaskExecutor iTaskExecutor2 = ITaskExecutor.Instance.get();
            if (iTaskExecutor2 == null) {
                iTaskExecutor2 = p.a;
            }
            iTaskExecutor2.schedule(fVar, j);
            return fVar;
        } catch (Throwable th) {
            Log.w("l", "postTask [" + iVar.c() + "] failed", th);
            try {
                iVar.call();
                return null;
            } catch (Throwable th2) {
                Log.w("l", "runTask [" + iVar.c() + "] failed", th2);
                return null;
            }
        }
    }

    public static void b(String str, Runnable runnable) {
        j jVar = new j(str, runnable);
        try {
            ITaskExecutor iTaskExecutor = ITaskExecutor.Instance.get();
            if (iTaskExecutor == null) {
                iTaskExecutor = p.a;
            }
            iTaskExecutor.execute(jVar);
        } catch (Throwable th) {
            Log.w("l", "postTask [" + str + "] failed", th);
            jVar.run();
        }
    }

    public static void a(String str, Runnable runnable) {
        a(new k(str, runnable), 0L);
    }
}
