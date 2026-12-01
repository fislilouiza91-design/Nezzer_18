package com.aliexpress.adc.sdk;

import android.content.Context;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.sdk.pullrefresh.IPullRefreshLayout;
import ir.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kv1.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/aliexpress/adc/sdk/pullrefresh/IPullRefreshLayout$a;", "invoke", "()Lcom/aliexpress/adc/sdk/pullrefresh/IPullRefreshLayout$a;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class AdcAdapter$sDefaultPullRefreshLayoutFactory$2 extends Lambda implements a<IPullRefreshLayout.a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final AdcAdapter$sDefaultPullRefreshLayoutFactory$2 INSTANCE = new AdcAdapter$sDefaultPullRefreshLayoutFactory$2();

    public AdcAdapter$sDefaultPullRefreshLayoutFactory$2() {
        super(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IPullRefreshLayout invoke$lambda$0(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1076590139")) {
            return (IPullRefreshLayout) iSurgeon.surgeon$dispatch("-1076590139", new Object[]{context});
        }
        i.e(context, "context");
        com.aliexpress.adc.sdk.pullrefresh.a aVar = new com.aliexpress.adc.sdk.pullrefresh.a();
        SwipeRefreshLayout swipeRefreshLayout = new SwipeRefreshLayout(context);
        aVar.a = swipeRefreshLayout;
        swipeRefreshLayout.setEnabled(true);
        aVar.a = swipeRefreshLayout;
        return aVar;
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final IPullRefreshLayout.a m35invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "106724513") ? (IPullRefreshLayout.a) iSurgeon.surgeon$dispatch("106724513", new Object[]{this}) : new b();
    }
}
