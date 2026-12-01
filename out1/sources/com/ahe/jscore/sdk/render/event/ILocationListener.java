package com.ahe.jscore.sdk.render.event;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/ahe/jscore/sdk/render/event/ILocationListener;", CodeInputView.EMPTY_TEXT, "Lkotlin/l;", "reload", "()V", CodeInputView.EMPTY_TEXT, "url", "replace", "(Ljava/lang/String;)V", "hybrid_engine_jscore_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface ILocationListener {
    void reload();

    void replace(@Nullable String url);
}
