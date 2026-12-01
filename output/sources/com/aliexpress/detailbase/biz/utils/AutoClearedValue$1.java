package com.aliexpress.detailbase.biz.utils;

import androidx.p004lifecycle.Lifecycle;
import androidx.p004lifecycle.OnLifecycleEvent;
import androidx.p004lifecycle.w;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.uc.webview.export.media.MessageID;
import kotlin.Metadata;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/aliexpress/detailbase/biz/utils/AutoClearedValue$1", "Landroidx/lifecycle/w;", "Lkotlin/l;", MessageID.onDestroy, "()V", "module-detail_release"}, k = 1, mv = {1, 4, 1})
public final class AutoClearedValue$1 implements w {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon, "-326267231")) {
            throw null;
        }
        iSurgeon.surgeon$dispatch("-326267231", new Object[]{this});
    }
}
