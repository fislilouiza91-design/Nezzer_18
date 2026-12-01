package com.taobao.message.opensdk.component.msgflow;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.platform.dataprovider.ImOperationContext;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0006\u0010\u0014\u001a\u00020\u0015J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u0010\u0018\u001a\u00020\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\u0006\u0010\u001b\u001a\u00020\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/taobao/message/opensdk/component/msgflow/QueryMsgExtraResp;", "", "isFirstScreen", "", "isAuto", "operationContext", "Lcom/taobao/message/platform/dataprovider/ImOperationContext;", "dataInfo", "Lcom/taobao/message/common/inter/service/listener/DataInfo;", "(ZZLcom/taobao/message/platform/dataprovider/ImOperationContext;Lcom/taobao/message/common/inter/service/listener/DataInfo;)V", "getDataInfo", "()Lcom/taobao/message/common/inter/service/listener/DataInfo;", "()Z", "getOperationContext", "()Lcom/taobao/message/platform/dataprovider/ImOperationContext;", "component1", "component2", "component3", "component4", "copy", "cursorTime", "", "equals", "other", "hasMore", "hashCode", "", "isOnlyFromLocal", "toString", "", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class QueryMsgExtraResp {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private final DataInfo dataInfo;
    private final boolean isAuto;
    private final boolean isFirstScreen;

    @NotNull
    private final ImOperationContext operationContext;

    public QueryMsgExtraResp(boolean z, boolean z2, @NotNull ImOperationContext operationContext, @Nullable DataInfo dataInfo) {
        i.f(operationContext, "operationContext");
        this.isFirstScreen = z;
        this.isAuto = z2;
        this.operationContext = operationContext;
        this.dataInfo = dataInfo;
    }

    public static /* synthetic */ QueryMsgExtraResp copy$default(QueryMsgExtraResp queryMsgExtraResp, boolean z, boolean z2, ImOperationContext imOperationContext, DataInfo dataInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            z = queryMsgExtraResp.isFirstScreen;
        }
        if ((i & 2) != 0) {
            z2 = queryMsgExtraResp.isAuto;
        }
        if ((i & 4) != 0) {
            imOperationContext = queryMsgExtraResp.operationContext;
        }
        if ((i & 8) != 0) {
            dataInfo = queryMsgExtraResp.dataInfo;
        }
        return queryMsgExtraResp.copy(z, z2, imOperationContext, dataInfo);
    }

    public final boolean component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-953469835") ? ((Boolean) iSurgeon.surgeon$dispatch("-953469835", new Object[]{this})).booleanValue() : this.isFirstScreen;
    }

    public final boolean component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-953440044") ? ((Boolean) iSurgeon.surgeon$dispatch("-953440044", new Object[]{this})).booleanValue() : this.isAuto;
    }

    @NotNull
    public final ImOperationContext component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "385173889") ? (ImOperationContext) iSurgeon.surgeon$dispatch("385173889", new Object[]{this}) : this.operationContext;
    }

    @Nullable
    public final DataInfo component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "333013570") ? (DataInfo) iSurgeon.surgeon$dispatch("333013570", new Object[]{this}) : this.dataInfo;
    }

    @NotNull
    public final QueryMsgExtraResp copy(boolean isFirstScreen, boolean isAuto, @NotNull ImOperationContext operationContext, @Nullable DataInfo dataInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1873811016")) {
            return (QueryMsgExtraResp) iSurgeon.surgeon$dispatch("-1873811016", new Object[]{this, Boolean.valueOf(isFirstScreen), Boolean.valueOf(isAuto), operationContext, dataInfo});
        }
        i.f(operationContext, "operationContext");
        return new QueryMsgExtraResp(isFirstScreen, isAuto, operationContext, dataInfo);
    }

    public final long cursorTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-837784170")) {
            return ((Long) iSurgeon.surgeon$dispatch("-837784170", new Object[]{this})).longValue();
        }
        DataInfo dataInfo = this.dataInfo;
        if (dataInfo != null) {
            return dataInfo.getCursorTime();
        }
        return -1L;
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1389610502")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1389610502", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof QueryMsgExtraResp)) {
            return false;
        }
        QueryMsgExtraResp queryMsgExtraResp = (QueryMsgExtraResp) other;
        return this.isFirstScreen == queryMsgExtraResp.isFirstScreen && this.isAuto == queryMsgExtraResp.isAuto && i.a(this.operationContext, queryMsgExtraResp.operationContext) && i.a(this.dataInfo, queryMsgExtraResp.dataInfo);
    }

    @Nullable
    public final DataInfo getDataInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1697621227") ? (DataInfo) iSurgeon.surgeon$dispatch("1697621227", new Object[]{this}) : this.dataInfo;
    }

    @NotNull
    public final ImOperationContext getOperationContext() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1023857401") ? (ImOperationContext) iSurgeon.surgeon$dispatch("1023857401", new Object[]{this}) : this.operationContext;
    }

    public final boolean hasMore() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1492267590")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1492267590", new Object[]{this})).booleanValue();
        }
        DataInfo dataInfo = this.dataInfo;
        if (dataInfo != null) {
            return dataInfo.hasMore();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public int hashCode() {
        ?? r2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "315131325")) {
            return ((Integer) iSurgeon.surgeon$dispatch("315131325", new Object[]{this})).intValue();
        }
        boolean z = this.isFirstScreen;
        if (z) {
            r2 = z;
            r2 = 1;
        }
        r2 = z;
        int i = r2 * 31;
        boolean z2 = this.isAuto;
        int iHashCode = (this.operationContext.hashCode() + ((i + (z2 ? 1 : z2)) * 31)) * 31;
        DataInfo dataInfo = this.dataInfo;
        return iHashCode + (dataInfo != null ? dataInfo.hashCode() : 0);
    }

    public final boolean isAuto() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1795483856") ? ((Boolean) iSurgeon.surgeon$dispatch("-1795483856", new Object[]{this})).booleanValue() : this.isAuto;
    }

    public final boolean isFirstScreen() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-539381705") ? ((Boolean) iSurgeon.surgeon$dispatch("-539381705", new Object[]{this})).booleanValue() : this.isFirstScreen;
    }

    public final boolean isOnlyFromLocal() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1540716222")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1540716222", new Object[]{this})).booleanValue();
        }
        DataInfo dataInfo = this.dataInfo;
        if (dataInfo != null) {
            return dataInfo.isOnlyFromLocal();
        }
        return false;
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1239928807")) {
            return (String) iSurgeon.surgeon$dispatch("1239928807", new Object[]{this});
        }
        return "QueryMsgExtraResp(isFirstScreen=" + this.isFirstScreen + ", isAuto=" + this.isAuto + ", operationContext=" + this.operationContext + ", dataInfo=" + this.dataInfo + ')';
    }
}
