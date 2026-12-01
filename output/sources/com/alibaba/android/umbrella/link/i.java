package com.alibaba.android.umbrella.link;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i extends HandlerThread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f11380a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar) {
        super("UM_SDK_LINK_LOG", 10);
        this.f11380a = jVar;
    }

    @Override // android.os.HandlerThread
    public final void onLooperPrepared() {
        super.onLooperPrepared();
        Looper looper = getLooper();
        if (looper == null) {
            return;
        }
        this.f11380a.f11381a = new Handler(looper);
    }
}
