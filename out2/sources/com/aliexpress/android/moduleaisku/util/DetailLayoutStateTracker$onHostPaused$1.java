package com.aliexpress.android.moduleaisku.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/l;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class DetailLayoutStateTracker$onHostPaused$1 extends Lambda implements kv1.a<kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ DetailLayoutStateTracker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetailLayoutStateTracker$onHostPaused$1(DetailLayoutStateTracker detailLayoutStateTracker) {
        super(0);
        this.this$0 = detailLayoutStateTracker;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: invoke$lambda-0, reason: not valid java name */
    public static final void m816invoke$lambda0(DetailLayoutStateTracker detailLayoutStateTracker, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-564166445")) {
            iSurgeon.surgeon$dispatch("-564166445", new Object[]{detailLayoutStateTracker, Integer.valueOf(i)});
            return;
        }
        kotlin.jvm.internal.i.f(detailLayoutStateTracker, "this$0");
        if (detailLayoutStateTracker.A || i != detailLayoutStateTracker.q || detailLayoutStateTracker.t || !detailLayoutStateTracker.r) {
            return;
        }
        if (detailLayoutStateTracker.u) {
            DetailLayoutStateTracker.g(detailLayoutStateTracker);
        } else {
            DetailLayoutStateTracker.f(detailLayoutStateTracker);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m817invoke();
        return kotlin.l.a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m817invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1430560447")) {
            iSurgeon.surgeon$dispatch("-1430560447", new Object[]{this});
            return;
        }
        final DetailLayoutStateTracker detailLayoutStateTracker = this.this$0;
        if (detailLayoutStateTracker.A) {
            return;
        }
        detailLayoutStateTracker.t = false;
        detailLayoutStateTracker.p++;
        detailLayoutStateTracker.y = false;
        detailLayoutStateTracker.x = false;
        final int i = detailLayoutStateTracker.q + 1;
        detailLayoutStateTracker.q = i;
        detailLayoutStateTracker.e.postDelayed(new Runnable() { // from class: com.aliexpress.android.moduleaisku.util.i0
            @Override // java.lang.Runnable
            public final void run() {
                DetailLayoutStateTracker$onHostPaused$1.m816invoke$lambda0(detailLayoutStateTracker, i);
            }
        }, 300L);
    }
}
