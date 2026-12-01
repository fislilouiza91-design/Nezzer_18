package com.aliexpress.android.cep;

import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"com/aliexpress/android/cep/CEPActionModel$CEPActionEnum", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/cep/CEPActionModel$CEPActionEnum;", InitSecurityBridge.BLANK_STRING, "actionName", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getActionName", "()Ljava/lang/String;", "PopLayer", "Toast", "UT", "user-portrait-sdk-android_release"}, k = 1, mv = {1, 4, 2})
public enum CEPActionModel$CEPActionEnum {
    PopLayer("poplayer"),
    Toast("toast"),
    UT("ut");


    @NotNull
    private final String actionName;

    CEPActionModel$CEPActionEnum(String str) {
        this.actionName = str;
    }

    @NotNull
    public final String getActionName() {
        return this.actionName;
    }
}
