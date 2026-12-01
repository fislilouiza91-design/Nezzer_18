package com.aliexpress.module.new_leave_feedback;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u0004\u0018\u00010\u0004R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/aliexpress/module/new_leave_feedback/FeedbackOrderItem;", "Ljava/io/Serializable;", "()V", "orderId", "", "getOrderId", "()Ljava/lang/String;", "setOrderId", "(Ljava/lang/String;)V", "parentOrderId", "sellerAliId", "getSellerAliId", "setSellerAliId", "getParentOrderId", "module-feedback_release"}, k = 1, mv = {1, 4, 1})
public final class FeedbackOrderItem implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String orderId;
    private String parentOrderId;

    @Nullable
    private String sellerAliId;

    @Nullable
    public final String getOrderId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-162934020") ? (String) iSurgeon.surgeon$dispatch("-162934020", new Object[]{this}) : this.orderId;
    }

    @Nullable
    public final String getParentOrderId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1263925746")) {
            return (String) iSurgeon.surgeon$dispatch("1263925746", new Object[]{this});
        }
        return !TextUtils.isEmpty(this.parentOrderId) ? this.parentOrderId : this.orderId;
    }

    @Nullable
    public final String getSellerAliId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1304478349") ? (String) iSurgeon.surgeon$dispatch("1304478349", new Object[]{this}) : this.sellerAliId;
    }

    public final void setOrderId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1922726394")) {
            iSurgeon.surgeon$dispatch("1922726394", new Object[]{this, str});
        } else {
            this.orderId = str;
        }
    }

    public final void setSellerAliId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-515828087")) {
            iSurgeon.surgeon$dispatch("-515828087", new Object[]{this, str});
        } else {
            this.sellerAliId = str;
        }
    }
}
