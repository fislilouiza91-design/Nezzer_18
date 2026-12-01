package com.aliexpress.framework.support;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import io.reactivex.subjects.PublishSubject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class PageLifecycleDispatcher {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public PublishSubject f27616a;

    public enum PageLifecycle {
        CREATE,
        READY,
        DESTORY,
        START,
        STOP,
        RESUME,
        PAUSE
    }

    public final void a(PageLifecycle pageLifecycle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-291715972")) {
            iSurgeon.surgeon$dispatch("-291715972", new Object[]{this, pageLifecycle});
        } else {
            this.f27616a.onNext(pageLifecycle);
        }
    }
}
