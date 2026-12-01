package com.aliexpress.android.aeflash.monitor.ui;

import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/aliexpress/android/aeflash/monitor/ui/UIAnalyzerError;", InitSecurityBridge.BLANK_STRING, "errorMsg", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;ILjava/lang/String;)V", "getErrorMsg", "()Ljava/lang/String;", "WHITE_SCREEN_NOTHING", "NO_IMAGE_NO_TEXT", "JUST_30_PER_RENDER", "DEFAULT_ERROR_PAGE", "OTHER", "ae-sre-flash_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public enum UIAnalyzerError {
    WHITE_SCREEN_NOTHING("无任何渲染内容"),
    NO_IMAGE_NO_TEXT("无图无文字"),
    JUST_30_PER_RENDER("只渲染了 30% 的内容"),
    DEFAULT_ERROR_PAGE("兜底错误页"),
    OTHER("未知分类");


    @NotNull
    private final String errorMsg;

    UIAnalyzerError(String str) {
        this.errorMsg = str;
    }

    @NotNull
    public final String getErrorMsg() {
        return this.errorMsg;
    }
}
