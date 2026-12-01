package com.ahe.jscore.sdk.env;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003H&¨\u0006\u0005"}, d2 = {"Lcom/ahe/jscore/sdk/env/IEnvAdapter;", CodeInputView.EMPTY_TEXT, "getCustomEnv", CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT, "hybrid_engine_jscore_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface IEnvAdapter {
    @NotNull
    Map<String, Object> getCustomEnv();
}
