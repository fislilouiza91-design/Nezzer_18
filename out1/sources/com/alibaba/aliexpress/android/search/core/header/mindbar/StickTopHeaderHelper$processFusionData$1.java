package com.alibaba.aliexpress.android.search.core.header.mindbar;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kv1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {CodeInputView.EMPTY_TEXT, "it", "Lkotlin/l;", "invoke", "(Z)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class StickTopHeaderHelper$processFusionData$1 extends Lambda implements l<Boolean, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ Ref.ObjectRef<JSONArray> $elements;
    final /* synthetic */ Ref.ObjectRef<JSONArray> $elementsV2;
    final /* synthetic */ Ref.IntRef $fusionTypeIndex;
    final /* synthetic */ kv1.a<kotlin.l> $result;
    final /* synthetic */ la.a $srpSearchResult;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickTopHeaderHelper$processFusionData$1(Ref.ObjectRef<JSONArray> objectRef, Ref.IntRef intRef, Ref.ObjectRef<JSONArray> objectRef2, a aVar, la.a aVar2, kv1.a<kotlin.l> aVar3) {
        super(1);
        this.$elements = objectRef;
        this.$fusionTypeIndex = intRef;
        this.$elementsV2 = objectRef2;
        this.$srpSearchResult = aVar2;
        this.$result = aVar3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Boolean) obj).booleanValue());
        return kotlin.l.a;
    }

    public final void invoke(boolean z10) {
        int i10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1784480521")) {
            iSurgeon.surgeon$dispatch("-1784480521", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        if (z10) {
            this.$fusionTypeIndex.element = -1;
        } else {
            Object obj = this.$elements.element;
            if (obj != null && (i10 = this.$fusionTypeIndex.element) != -1 && i10 < ((JSONArray) obj).size()) {
                ((JSONArray) this.$elements.element).remove(this.$fusionTypeIndex.element);
            }
            Object obj2 = this.$elementsV2.element;
            if (obj2 != null) {
                throw null;
            }
        }
        int i11 = this.$fusionTypeIndex.element;
        throw null;
    }
}
