package com.aliexpress.global.arch.navigation;

import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/global/arch/navigation/DuplicateNavHandlerException;", "Ljava/lang/Exception;", "message", "", "(Ljava/lang/String;)V", "module-navigation-enhance_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DuplicateNavHandlerException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuplicateNavHandlerException(@NotNull String message) {
        super(message);
        i.f(message, "message");
    }
}
