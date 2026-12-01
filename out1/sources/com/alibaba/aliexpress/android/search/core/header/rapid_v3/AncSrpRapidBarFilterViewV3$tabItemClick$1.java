package com.alibaba.aliexpress.android.search.core.header.rapid_v3;

import android.view.View;
import com.alibaba.aliexpress.android.search.core.header.rapid.FilterDTO;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/l;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class AncSrpRapidBarFilterViewV3$tabItemClick$1 extends Lambda implements kv1.a<l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ FilterDTO $itemDTO;
    final /* synthetic */ View $view;
    final /* synthetic */ AncSrpRapidBarFilterViewV3 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AncSrpRapidBarFilterViewV3$tabItemClick$1(AncSrpRapidBarFilterViewV3 ancSrpRapidBarFilterViewV3, View view, FilterDTO filterDTO) {
        super(0);
        this.$view = view;
        this.$itemDTO = filterDTO;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m119invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon, "-173460935")) {
            throw null;
        }
        iSurgeon.surgeon$dispatch("-173460935", new Object[]{this});
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m119invoke();
        return l.a;
    }
}
