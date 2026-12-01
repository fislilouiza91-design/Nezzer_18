package com.alibaba.aliexpress.android.search.core.header.rapid_v2;

import android.view.View;
import android.widget.LinearLayout;
import com.alibaba.aliexpress.android.search.core.header.rapid.FilterDTO;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kotlin.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/l;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class AncSrpRapidBarFilterViewV2$createFilterItem$1$2 extends Lambda implements kv1.a<l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ LinearLayout $container;
    final /* synthetic */ FilterDTO $filterDTO;
    final /* synthetic */ View $it;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AncSrpRapidBarFilterViewV2$createFilterItem$1$2(a aVar, View view, FilterDTO filterDTO, LinearLayout linearLayout) {
        super(0);
        this.$it = view;
        this.$filterDTO = filterDTO;
        this.$container = linearLayout;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m113invoke();
        return l.a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m113invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1960966084")) {
            iSurgeon.surgeon$dispatch("1960966084", new Object[]{this});
        } else {
            i.e(this.$it, "it");
            throw null;
        }
    }
}
