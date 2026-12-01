package com.aliexpress.android.placeorder.ui.floors.collectorder;

import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.ui.ahe.AHECollectOrderTrackHandler;
import com.aliexpress.android.placeorder.ui.floors.collectorder.CollectOrderItemAdapter.POAddonItemClickHandler;
import com.aliexpress.android.placeorder.viewmodel.g;
import ke.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/ahe/android/hybridengine/x0;", "invoke", "()Lcom/ahe/android/hybridengine/x0;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class CollectOrderItemAdapter$aheEngine$2 extends Lambda implements kv1.a<x0> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ CollectOrderItemAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectOrderItemAdapter$aheEngine$2(CollectOrderItemAdapter collectOrderItemAdapter) {
        super(0);
        this.this$0 = collectOrderItemAdapter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: invoke$lambda-1$lambda-0, reason: not valid java name */
    public static final void m877invoke$lambda1$lambda0(CollectOrderItemAdapter collectOrderItemAdapter, d5.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-623514942")) {
            iSurgeon.surgeon$dispatch("-623514942", new Object[]{collectOrderItemAdapter, cVar});
        } else {
            i.f(collectOrderItemAdapter, "this$0");
            collectOrderItemAdapter.notifyDataSetChanged();
        }
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final x0 m878invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "139333851")) {
            return (x0) iSurgeon.surgeon$dispatch("139333851", new Object[]{this});
        }
        x0 x0Var = new x0(com.lazada.msg.ui.component.translationpanel.i.a("placeorder", true));
        final CollectOrderItemAdapter collectOrderItemAdapter = this.this$0;
        x0Var.n(CollectOrderItemAdapter.AHE_EVENT_POADDONITEMCLICK, collectOrderItemAdapter);
        x0Var.n(CollectOrderItemAdapter.AHE_EVENT_POADDONITEMCLICK_FUSION, collectOrderItemAdapter.new POAddonItemClickHandler());
        g gVarT0 = collectOrderItemAdapter.viewModel.T0();
        f fVarE = gVarT0 != null ? gVarT0.e() : null;
        if (fVarE == null) {
            fVarE = null;
        }
        x0Var.n(-856366140262691835L, new AHECollectOrderTrackHandler(fVarE, false, 2, null));
        x0Var.o(new d5.g() { // from class: com.aliexpress.android.placeorder.ui.floors.collectorder.c
            public final void onNotificationListener(d5.c cVar) {
                CollectOrderItemAdapter$aheEngine$2.m877invoke$lambda1$lambda0(collectOrderItemAdapter, cVar);
            }
        });
        return x0Var;
    }
}
