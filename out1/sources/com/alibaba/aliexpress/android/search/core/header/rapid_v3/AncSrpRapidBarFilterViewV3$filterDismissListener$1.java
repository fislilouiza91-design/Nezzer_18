package com.alibaba.aliexpress.android.search.core.header.rapid_v3;

import android.view.View;
import com.alibaba.aliexpress.android.search.core.header.rapid.FilterDTO;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import kv1.p;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/header/rapid/FilterDTO;", "itemDTO", "Landroid/view/View;", "view", "Lkotlin/l;", "invoke", "(Lcom/alibaba/aliexpress/android/search/core/header/rapid/FilterDTO;Landroid/view/View;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class AncSrpRapidBarFilterViewV3$filterDismissListener$1 extends Lambda implements p<FilterDTO, View, l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ AncSrpRapidBarFilterViewV3 this$0;

    public AncSrpRapidBarFilterViewV3$filterDismissListener$1(AncSrpRapidBarFilterViewV3 ancSrpRapidBarFilterViewV3) {
        super(2);
    }

    public final void invoke(@Nullable FilterDTO filterDTO, @Nullable View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon, "1979290791")) {
            throw null;
        }
        iSurgeon.surgeon$dispatch("1979290791", new Object[]{this, filterDTO, view});
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((FilterDTO) obj, (View) obj2);
        return l.a;
    }
}
