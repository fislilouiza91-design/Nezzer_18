package com.aliexpress.android.order.config;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.global.experiment.AEGlobalExperimentSDK;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kv1.a;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", InitSecurityBridge.BLANK_STRING, "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
public final class OrderSearchExperiment$defaultReader$1 extends Lambda implements a<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final OrderSearchExperiment$defaultReader$1 INSTANCE = new OrderSearchExperiment$defaultReader$1();

    public OrderSearchExperiment$defaultReader$1() {
        super(0);
    }

    @Nullable
    public final String invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "238977942") ? (String) iSurgeon.surgeon$dispatch("238977942", new Object[]{this}) : AEGlobalExperimentSDK.a.A("order_list_search_recommend");
    }
}
