package com.alibaba.global.payment.ui.pojo;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\bR\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/alibaba/global/payment/ui/pojo/OcrConfigData;", "Ljava/io/Serializable;", "()V", "bubbleTip", CodeInputView.EMPTY_TEXT, "ocrType", "ocrUrl", "isAntom", CodeInputView.EMPTY_TEXT, "isLegacy", "Companion", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class OcrConfigData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TYPE_ANTOM = "ANTOM";

    @NotNull
    public static final String TYPE_LEGACY = "LEGACY";
    private static final long serialVersionUID = 8759331038820238918L;

    @JvmField
    @Nullable
    public String bubbleTip;

    @JvmField
    @Nullable
    public String ocrType;

    @JvmField
    @Nullable
    public String ocrUrl;

    public final boolean isAntom() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-658139115") ? ((Boolean) iSurgeon.surgeon$dispatch("-658139115", new Object[]{this})).booleanValue() : i.a(this.ocrType, TYPE_ANTOM);
    }

    public final boolean isLegacy() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "804691567") ? ((Boolean) iSurgeon.surgeon$dispatch("804691567", new Object[]{this})).booleanValue() : i.a(this.ocrType, TYPE_LEGACY);
    }
}
