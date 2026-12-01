package com.aliexpress.module.shippingaddress.form.component.utils;

import g01.i;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u0003B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\b¨\u0006\t"}, d2 = {"Lcom/aliexpress/module/shippingaddress/form/component/utils/LocalErrorException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lg01/i;", "<init>", "()V", "", "message", "(Ljava/lang/String;)V", "module-shipping-address_release"}, k = 1, mv = {1, 4, 2})
public final class LocalErrorException extends Exception implements i {
    public LocalErrorException() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalErrorException(@NotNull String message) {
        super(message);
        kotlin.jvm.internal.i.f(message, "message");
    }
}
