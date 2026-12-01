package com.taobao.tao.log.utils;

import android.content.Intent;
import com.alibaba.sky.auth.user.pojo.PasskeyCreateAccountResult;
import o61.g0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f49013b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f49014c;

    public /* synthetic */ c(Object obj, Object obj2, int i12) {
        this.f49012a = i12;
        this.f49013b = obj;
        this.f49014c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f49012a) {
            case 0:
                ((TLogMultiProcessReceiver) this.f49013b).lambda$onReceive$0((Intent) this.f49014c);
                break;
            default:
                g0.H((m61.c) this.f49013b, (PasskeyCreateAccountResult) this.f49014c);
                break;
        }
    }
}
