package com.ahe.jscore.sdk.module;

import com.ahe.jscore.sdk.context.AHEJSContext;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/ahe/jscore/sdk/module/Destroyable;", CodeInputView.EMPTY_TEXT, "Lcom/ahe/jscore/sdk/context/AHEJSContext;", "context", "Lkotlin/l;", "onContextDestroy", "(Lcom/ahe/jscore/sdk/context/AHEJSContext;)V", "hybrid_engine_jscore_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface Destroyable {
    void onContextDestroy(@NotNull AHEJSContext context);
}
