package com.alibaba.aliexpress.android.search.core.header.rapid_v2;

import android.util.Log;
import android.view.View;
import com.alibaba.aliexpress.android.search.core.header.rapid.FilterDTO;
import com.alibaba.aliexpress.android.search.core.header.rapid.FilterResource;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {CodeInputView.EMPTY_TEXT, "it", "Lkotlin/l;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nAncSrpRapidBarFilterViewV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AncSrpRapidBarFilterViewV2.kt\ncom/alibaba/aliexpress/android/search/core/header/rapid_v2/AncSrpRapidBarFilterViewV2$changeFilterWindowStatus$1\n+ 2 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n+ 3 AncSrpRapidBarFilterViewV2.kt\ncom/alibaba/aliexpress/android/search/core/header/rapid_v2/AncSrpRapidBarFilterViewV2\n*L\n1#1,1121:1\n23#2,5:1122\n1091#3,11:1127\n*S KotlinDebug\n*F\n+ 1 AncSrpRapidBarFilterViewV2.kt\ncom/alibaba/aliexpress/android/search/core/header/rapid_v2/AncSrpRapidBarFilterViewV2$changeFilterWindowStatus$1\n*L\n1057#1:1122,5\n1065#1:1127,11\n*E\n"})
public final class AncSrpRapidBarFilterViewV2$changeFilterWindowStatus$1 extends Lambda implements l<Object, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ kv1.a<kotlin.l> $callback;
    final /* synthetic */ int $index;
    final /* synthetic */ FilterDTO $itemDTO;
    final /* synthetic */ FilterResource $resource;
    final /* synthetic */ View $view;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AncSrpRapidBarFilterViewV2$changeFilterWindowStatus$1(a aVar, FilterResource filterResource, int i10, View view, FilterDTO filterDTO, kv1.a<kotlin.l> aVar2) {
        super(1);
        this.$resource = filterResource;
        this.$index = i10;
        this.$view = view;
        this.$itemDTO = filterDTO;
        this.$callback = aVar2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m112invoke(obj);
        return kotlin.l.a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m112invoke(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-540503829")) {
            iSurgeon.surgeon$dispatch("-540503829", new Object[]{this, obj});
            return;
        }
        i.f(obj, "it");
        if (obj instanceof Boolean) {
            FilterDTO filterDTO = this.$itemDTO;
            if (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                filterDTO.isExpand();
            }
            throw null;
        }
    }
}
