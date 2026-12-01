package com.aliexpress.traffic.sdk.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.iap.ac.android.common.log.ACMonitor;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\u0018\u00002\u00020\u0001:\u0001\u0017B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\nR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\nR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\b\u001a\u0004\b\u0010\u0010\nR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\b\u001a\u0004\b\u0012\u0010\nR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\b\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\b\u001a\u0004\b\u0016\u0010\n¨\u0006\u0018"}, d2 = {"com/aliexpress/traffic/sdk/util/MonitorManager$MonitorBean", "Ljava/io/Serializable;", "Lcom/aliexpress/traffic/sdk/util/MonitorManager$MonitorBean$a;", "builder", "<init>", "(Lcom/aliexpress/traffic/sdk/util/MonitorManager$MonitorBean$a;)V", "", "mtopApi", "Ljava/lang/String;", "getMtopApi", "()Ljava/lang/String;", CommonConstant.KEY_STATUS, "getStatus", ACMonitor.EVENT_PARAM_KEY_BIZ_CODE, "getBizCode", "sceneCode", "getSceneCode", "subSceneCode", "getSubSceneCode", "sourceCode", "getSourceCode", "extras", "getExtras", "a", "traffic-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MonitorManager$MonitorBean implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private final String bizCode;

    @Nullable
    private final String extras;

    @Nullable
    private final String mtopApi;

    @Nullable
    private final String sceneCode;

    @Nullable
    private final String sourceCode;

    @Nullable
    private final String status;

    @Nullable
    private final String subSceneCode;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
    }

    public /* synthetic */ MonitorManager$MonitorBean(a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @Nullable
    public final String getBizCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1308574103") ? (String) iSurgeon.surgeon$dispatch("1308574103", new Object[]{this}) : this.bizCode;
    }

    @Nullable
    public final String getExtras() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1618123010") ? (String) iSurgeon.surgeon$dispatch("1618123010", new Object[]{this}) : this.extras;
    }

    @Nullable
    public final String getMtopApi() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1564252631") ? (String) iSurgeon.surgeon$dispatch("-1564252631", new Object[]{this}) : this.mtopApi;
    }

    @Nullable
    public final String getSceneCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-60528880") ? (String) iSurgeon.surgeon$dispatch("-60528880", new Object[]{this}) : this.sceneCode;
    }

    @Nullable
    public final String getSourceCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1134587705") ? (String) iSurgeon.surgeon$dispatch("-1134587705", new Object[]{this}) : this.sourceCode;
    }

    @Nullable
    public final String getStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-867427055") ? (String) iSurgeon.surgeon$dispatch("-867427055", new Object[]{this}) : this.status;
    }

    @Nullable
    public final String getSubSceneCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1579373272") ? (String) iSurgeon.surgeon$dispatch("1579373272", new Object[]{this}) : this.subSceneCode;
    }

    private MonitorManager$MonitorBean(a aVar) {
        throw null;
    }
}
