package com.alibaba.global.payment.ui.pojo;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/alibaba/global/payment/ui/pojo/CardInfo;", CodeInputView.EMPTY_TEXT, "ocrType", CodeInputView.EMPTY_TEXT, "bankNumber", "expireTime", "holderName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "isConsumed", CodeInputView.EMPTY_TEXT, "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CardInfo {

    @JvmField
    @Nullable
    public final String bankNumber;

    @JvmField
    @Nullable
    public final String expireTime;

    @JvmField
    @Nullable
    public final String holderName;

    @JvmField
    public boolean isConsumed;

    @JvmField
    @NotNull
    public final String ocrType;

    public CardInfo(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        i.f(str, "ocrType");
        this.ocrType = str;
        this.bankNumber = str2;
        this.expireTime = str3;
        this.holderName = str4;
    }
}
