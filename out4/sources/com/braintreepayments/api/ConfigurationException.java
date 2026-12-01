package com.braintreepayments.api;

import androidx.annotation.RestrictTo;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/braintreepayments/api/ConfigurationException;", "Lcom/braintreepayments/api/BraintreeException;", "message", "", "cause", "", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "BraintreeCore_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class ConfigurationException extends BraintreeException {
    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public ConfigurationException(@Nullable String str) {
        Throwable th = null;
        this(str, th, 2, th);
    }

    public /* synthetic */ ConfigurationException(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : th);
    }

    @JvmOverloads
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public ConfigurationException(@Nullable String str, @Nullable Throwable th) {
        super(str, th);
    }
}
