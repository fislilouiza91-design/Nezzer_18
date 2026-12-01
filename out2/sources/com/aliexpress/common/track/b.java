package com.aliexpress.common.track;

import android.app.Activity;
import com.alibaba.aliexpress.masonry.track.visibility.VisibilityLifecycle;
import com.alibaba.aliexpress.masonry.track.visibility.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import com.ut.mini.UTAnalytics;
import java.util.HashMap;
import java.util.Map;
import ke.f;
import ke.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ f a;
    public final /* synthetic */ Activity b;

    public b(Activity activity, f fVar) {
        this.a = fVar;
        this.b = activity;
    }

    public final void onInVisible(@Nullable le.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "867166279")) {
            iSurgeon.surgeon$dispatch("867166279", new Object[]{this, aVar});
            return;
        }
        f fVar = this.a;
        if (fVar.needTrack()) {
            Activity activity = this.b;
            HashMap map = i.a;
            if (fVar.getSpmTracker() != null) {
                i.P(activity, fVar);
            }
            i.A(fVar, false);
        }
    }

    public final void onVisible(@Nullable le.a aVar) {
        Map kvMap;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1168763650")) {
            iSurgeon.surgeon$dispatch("1168763650", new Object[]{this, aVar});
            return;
        }
        f fVar = this.a;
        if (!fVar.needTrack()) {
            HashMap map = i.a;
            UTAnalytics.getInstance().getDefaultTracker().skipPage(fVar);
            return;
        }
        i.Q(fVar);
        try {
            kvMap = fVar.getKvMap();
        } catch (Exception e) {
            l.c("PageSpmTrackerManager", a8.a.a("getKvMap has exception", e), new Object[0]);
            kvMap = null;
        }
        i.z(fVar, false, kvMap);
    }

    public final void onVisibleChanged(@Nullable le.a aVar, @NotNull VisibilityLifecycle.VisibleState visibleState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-632388185")) {
            iSurgeon.surgeon$dispatch("-632388185", new Object[]{this, aVar, visibleState});
        } else {
            kotlin.jvm.internal.i.f(visibleState, "p1");
        }
    }
}
