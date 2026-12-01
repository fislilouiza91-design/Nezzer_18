package com.aliexpress.module.base.tab.repository.model;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0006\"\u0004\b\n\u0010\u0004¨\u0006\u0013"}, d2 = {"Lcom/aliexpress/module/base/tab/repository/model/RcmdBodyModel;", "", "backgroundColor", "", "(Ljava/lang/String;)V", "getBackgroundColor", "()Ljava/lang/String;", "setBackgroundColor", "nodeMoreMsg", "getNodeMoreMsg", "setNodeMoreMsg", "component1", "copy", "equals", "", CyPrCtPickerV2ResultParams.TYPE_OTHER, "hashCode", "", "toString", "module-gop-channel_release"}, k = 1, mv = {1, 4, 2})
public final /* data */ class RcmdBodyModel {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private String backgroundColor;

    @NotNull
    private String nodeMoreMsg;

    public RcmdBodyModel(@NotNull String backgroundColor) {
        i.f(backgroundColor, "backgroundColor");
        this.backgroundColor = backgroundColor;
        this.nodeMoreMsg = "";
    }

    public static /* synthetic */ RcmdBodyModel copy$default(RcmdBodyModel rcmdBodyModel, String str, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = rcmdBodyModel.backgroundColor;
        }
        return rcmdBodyModel.copy(str);
    }

    @NotNull
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-575322839") ? (String) iSurgeon.surgeon$dispatch("-575322839", new Object[]{this}) : this.backgroundColor;
    }

    @NotNull
    public final RcmdBodyModel copy(@NotNull String backgroundColor) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1243372871")) {
            return (RcmdBodyModel) iSurgeon.surgeon$dispatch("-1243372871", new Object[]{this, backgroundColor});
        }
        i.f(backgroundColor, "backgroundColor");
        return new RcmdBodyModel(backgroundColor);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1477857132")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1477857132", new Object[]{this, other})).booleanValue();
        }
        return this == other || ((other instanceof RcmdBodyModel) && i.a(this.backgroundColor, ((RcmdBodyModel) other).backgroundColor));
    }

    @NotNull
    public final String getBackgroundColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2133684876") ? (String) iSurgeon.surgeon$dispatch("-2133684876", new Object[]{this}) : this.backgroundColor;
    }

    @NotNull
    public final String getNodeMoreMsg() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "245510057") ? (String) iSurgeon.surgeon$dispatch("245510057", new Object[]{this}) : this.nodeMoreMsg;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2128176349")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2128176349", new Object[]{this})).intValue();
        }
        String str = this.backgroundColor;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final void setBackgroundColor(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1437908350")) {
            iSurgeon.surgeon$dispatch("-1437908350", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.backgroundColor = str;
        }
    }

    public final void setNodeMoreMsg(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1015893229")) {
            iSurgeon.surgeon$dispatch("1015893229", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.nodeMoreMsg = str;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-319392959") ? (String) iSurgeon.surgeon$dispatch("-319392959", new Object[]{this}) : a0.b(new StringBuilder("RcmdBodyModel(backgroundColor="), this.backgroundColor, ")");
    }
}
