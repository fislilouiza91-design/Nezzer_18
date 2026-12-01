package com.aliexpress.module.shippingaddress.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.etao.feimagesearch.model.ModelConstant;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/module/shippingaddress/pojo/UpdateUserAddressWithSuggestInfo;", "Ljava/io/Serializable;", "()V", "success", "", "getSuccess", "()Ljava/lang/Boolean;", "setSuccess", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", ModelConstant.KEY_TIPS, "", "getTips", "()Ljava/lang/String;", "setTips", "(Ljava/lang/String;)V", "module-shipping-address_release"}, k = 1, mv = {1, 4, 2})
public final class UpdateUserAddressWithSuggestInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private Boolean success;

    @Nullable
    private String tips;

    @Nullable
    public final Boolean getSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1983709095") ? (Boolean) iSurgeon.surgeon$dispatch("-1983709095", new Object[]{this}) : this.success;
    }

    @Nullable
    public final String getTips() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1822033101") ? (String) iSurgeon.surgeon$dispatch("1822033101", new Object[]{this}) : this.tips;
    }

    public final void setSuccess(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1216955803")) {
            iSurgeon.surgeon$dispatch("-1216955803", new Object[]{this, bool});
        } else {
            this.success = bool;
        }
    }

    public final void setTips(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "355694513")) {
            iSurgeon.surgeon$dispatch("355694513", new Object[]{this, str});
        } else {
            this.tips = str;
        }
    }
}
