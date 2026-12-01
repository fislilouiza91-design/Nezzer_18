package com.ahe.jscore.adapter.useragent;

import android.content.Context;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/ahe/jscore/adapter/useragent/IUserAgentAdapter;", CodeInputView.EMPTY_TEXT, "getUserAgent", CodeInputView.EMPTY_TEXT, "context", "Landroid/content/Context;", "hybrid_engine_jscore_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface IUserAgentAdapter {
    @NotNull
    String getUserAgent(@Nullable Context context);
}
