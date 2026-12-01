package com.alibaba.aliexpress.android.search.core.refine.v2;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kv1.l;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ahe/android/hybridengine/template/download/AHETemplateItem;", "it", "Lkotlin/l;", "invoke", "(Lcom/ahe/android/hybridengine/template/download/AHETemplateItem;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class FilterViewManager$renderAHE$2 extends Lambda implements l<AHETemplateItem, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ JSONObject $data;
    final /* synthetic */ int $index;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterViewManager$renderAHE$2(a aVar, JSONObject jSONObject, int i10) {
        super(1);
        this.this$0 = aVar;
        this.$data = jSONObject;
        this.$index = i10;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((AHETemplateItem) obj);
        return kotlin.l.a;
    }

    public final void invoke(@Nullable AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-82658360")) {
            iSurgeon.surgeon$dispatch("-82658360", new Object[]{this, aHETemplateItem});
        } else if (aHETemplateItem != null) {
            a.a(this.this$0, aHETemplateItem, this.$data, this.$index);
        } else {
            this.this$0.d();
        }
    }
}
