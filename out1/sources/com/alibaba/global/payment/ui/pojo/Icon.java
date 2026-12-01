package com.alibaba.global.payment.ui.pojo;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lcom/alibaba/global/payment/ui/pojo/Icon;", "Ljava/io/Serializable;", "()V", "actionType", CodeInputView.EMPTY_TEXT, "getActionType", "()Ljava/lang/String;", "setActionType", "(Ljava/lang/String;)V", "iconUrl", "getIconUrl", "setIconUrl", "global-payment-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Icon implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String actionType;

    @Nullable
    private String iconUrl;

    @Nullable
    public final String getActionType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1219399651") ? (String) iSurgeon.surgeon$dispatch("1219399651", new Object[]{this}) : this.actionType;
    }

    @Nullable
    public final String getIconUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "398584441") ? (String) iSurgeon.surgeon$dispatch("398584441", new Object[]{this}) : this.iconUrl;
    }

    public final void setActionType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1331767387")) {
            iSurgeon.surgeon$dispatch("1331767387", new Object[]{this, str});
        } else {
            this.actionType = str;
        }
    }

    public final void setIconUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2145037795")) {
            iSurgeon.surgeon$dispatch("-2145037795", new Object[]{this, str});
        } else {
            this.iconUrl = str;
        }
    }
}
