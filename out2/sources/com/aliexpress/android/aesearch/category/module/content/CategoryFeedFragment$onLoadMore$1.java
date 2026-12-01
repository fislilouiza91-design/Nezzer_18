package com.aliexpress.android.aesearch.category.module.content;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class CategoryFeedFragment$onLoadMore$1 extends FunctionReferenceImpl implements kv1.l<JSONObject, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public CategoryFeedFragment$onLoadMore$1(Object obj) {
        super(1, obj, CategoryFeedFragment.class, "appendFeedToSource", "appendFeedToSource(Lcom/alibaba/fastjson/JSONObject;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((JSONObject) obj);
        return kotlin.l.a;
    }

    public final void invoke(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "499234408")) {
            iSurgeon.surgeon$dispatch("499234408", new Object[]{this, jSONObject});
        } else {
            CategoryFeedFragment.K2((CategoryFeedFragment) ((CallableReference) this).receiver, jSONObject);
        }
    }
}
