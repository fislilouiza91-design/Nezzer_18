package com.aliexpress.module.shippingaddress.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\u0007j\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/aliexpress/module/shippingaddress/bean/ResultType;", "", "", "curVal", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "I", "getCurVal", "Companion", "a", "FROM_SERVER", "FROM_LOCAL_RESULT", "module-shipping-address_release"}, k = 1, mv = {1, 4, 2})
public enum ResultType {
    FROM_SERVER(0),
    FROM_LOCAL_RESULT(1);


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    private final int curVal;

    /* JADX INFO: renamed from: com.aliexpress.module.shippingaddress.bean.ResultType$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
    }

    ResultType(int i12) {
        this.curVal = i12;
    }

    public final int getCurVal() {
        return this.curVal;
    }

    public final int getValue() {
        return this.curVal;
    }
}
