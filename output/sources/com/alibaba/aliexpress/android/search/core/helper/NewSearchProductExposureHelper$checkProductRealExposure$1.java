package com.alibaba.aliexpress.android.search.core.helper;

import androidx.p004lifecycle.Lifecycle;
import androidx.p004lifecycle.OnLifecycleEvent;
import androidx.p004lifecycle.w;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.uc.webview.export.media.MessageID;
import kotlin.Metadata;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"com/alibaba/aliexpress/android/search/core/helper/NewSearchProductExposureHelper$checkProductRealExposure$1", "Landroidx/lifecycle/w;", "Lkotlin/l;", "onResume", "()V", MessageID.onPause, MessageID.onDestroy, "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class NewSearchProductExposureHelper$checkProductRealExposure$1 implements w {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon, "-1556694927")) {
            throw null;
        }
        iSurgeon.surgeon$dispatch("-1556694927", new Object[]{this});
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon, "555415157")) {
            throw null;
        }
        iSurgeon.surgeon$dispatch("555415157", new Object[]{this});
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon, "1685787186")) {
            throw null;
        }
        iSurgeon.surgeon$dispatch("1685787186", new Object[]{this});
    }
}
