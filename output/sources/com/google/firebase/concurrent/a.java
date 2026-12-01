package com.google.firebase.concurrent;

import android.os.Process;
import android.os.StrictMode;
import com.alibaba.sky.auth.user.pojo.PasskeyQueryResult;
import o61.g0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f46420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f46421c;

    public /* synthetic */ a(Object obj, Object obj2, int i12) {
        this.f46419a = i12;
        this.f46420b = obj;
        this.f46421c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f46419a) {
            case 0:
                b bVar = (b) this.f46420b;
                Process.setThreadPriority(bVar.f46425c);
                StrictMode.ThreadPolicy threadPolicy = bVar.f46426d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                ((Runnable) this.f46421c).run();
                break;
            default:
                g0.n((m61.g) this.f46420b, (PasskeyQueryResult) this.f46421c);
                break;
        }
    }
}
