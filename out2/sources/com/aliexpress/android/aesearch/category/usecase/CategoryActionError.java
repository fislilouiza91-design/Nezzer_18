package com.aliexpress.android.aesearch.category.usecase;

import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/aliexpress/android/aesearch/category/usecase/CategoryActionError;", InitSecurityBridge.BLANK_STRING, "code", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;ILjava/lang/String;)V", "getCode", "()Ljava/lang/String;", "NETWORK", "EMPTY", "RENDER", "harness-ae-category_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum CategoryActionError {
    NETWORK("USER_ACTION_SEARCH_ERROR_CLIENT"),
    EMPTY("USER_ACTION_SEARCH_EMPTY"),
    RENDER("USER_ACTION_RENDER_ERROR");


    @NotNull
    private final String code;

    CategoryActionError(String str) {
        this.code = str;
    }

    @NotNull
    public final String getCode() {
        return this.code;
    }
}
