package com.braintreepayments.api;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Retention(RetentionPolicy.SOURCE)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0005\b\u0087\u0002\u0018\u0000 \u00042\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/braintreepayments/api/BraintreeRequestCodes;", "", "<init>", "()V", "Companion", "a", "BraintreeCore_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@kotlin.annotation.Retention(AnnotationRetention.SOURCE)
public @interface BraintreeRequestCodes {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f41068a;
    public static final int GOOGLE_PAY = 13593;
    public static final int LOCAL_PAYMENT = 13596;
    public static final int PAYPAL = 13591;
    public static final int SAMSUNG_PAY = 13595;
    public static final int SEPA_DEBIT = 13597;
    public static final int THREE_D_SECURE = 13487;
    public static final int VENMO = 13488;
    public static final int VISA_CHECKOUT = 13592;

    /* JADX INFO: renamed from: com.braintreepayments.api.BraintreeRequestCodes$a, reason: from kotlin metadata */
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ Companion f41068a = new Companion();
    }
}
