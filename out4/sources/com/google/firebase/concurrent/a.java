package com.google.firebase.concurrent;

import android.os.Process;
import android.os.StrictMode;
import com.alibaba.sky.auth.user.pojo.PasskeyQueryResult;
import o61.g0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                b bVar = (b) this.b;
                Process.setThreadPriority(bVar.c);
                StrictMode.ThreadPolicy threadPolicy = bVar.d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                ((Runnable) this.c).run();
                break;
            default:
                g0.n((m61.g) this.b, (PasskeyQueryResult) this.c);
                break;
        }
    }
}
