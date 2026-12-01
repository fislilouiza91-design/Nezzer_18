package com.aliexpress.android.moduleaisku.util;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h0 implements RecyclerView.OnChildAttachStateChangeListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ DetailLayoutStateTracker a;

    public h0(DetailLayoutStateTracker detailLayoutStateTracker) {
        this.a = detailLayoutStateTracker;
    }

    public static void a(DetailLayoutStateTracker detailLayoutStateTracker) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "517274819")) {
            iSurgeon.surgeon$dispatch("517274819", new Object[]{detailLayoutStateTracker});
            return;
        }
        kotlin.jvm.internal.i.f(detailLayoutStateTracker, "this$0");
        detailLayoutStateTracker.u();
        detailLayoutStateTracker.t();
    }

    public final void onChildViewAttachedToWindow(@NotNull View view) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-788004988")) {
            iSurgeon.surgeon$dispatch("-788004988", new Object[]{this, view});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        DetailLayoutStateTracker detailLayoutStateTracker = this.a;
        if (detailLayoutStateTracker.z || !detailLayoutStateTracker.j.isEmpty()) {
            detailLayoutStateTracker.e.post(new g0(detailLayoutStateTracker, i));
        }
    }

    public final void onChildViewDetachedFromWindow(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1235045631")) {
            iSurgeon.surgeon$dispatch("-1235045631", new Object[]{this, view});
        } else {
            kotlin.jvm.internal.i.f(view, "view");
        }
    }
}
