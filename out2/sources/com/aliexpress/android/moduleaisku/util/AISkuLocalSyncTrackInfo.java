package com.aliexpress.android.moduleaisku.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000 !2\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0014\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\b\u001a\u0004\b\u0015\u0010\n\"\u0004\b\u0016\u0010\fR\"\u0010\u0017\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\b\u001a\u0004\b\u0018\u0010\n\"\u0004\b\u0019\u0010\fR\"\u0010\u001b\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/aliexpress/android/moduleaisku/util/AISkuLocalSyncTrackInfo;", "Ljava/io/Serializable;", "<init>", "()V", "Lkotlin/l;", "recordLocalSyncTime", InitSecurityBridge.BLANK_STRING, "startTime", "J", "getStartTime", "()J", "setStartTime", "(J)V", InitSecurityBridge.BLANK_STRING, "actionName", "Ljava/lang/String;", "getActionName", "()Ljava/lang/String;", "setActionName", "(Ljava/lang/String;)V", "localSyncTime", "getLocalSyncTime", "setLocalSyncTime", "postDelayTime", "getPostDelayTime", "setPostDelayTime", InitSecurityBridge.BLANK_STRING, "available", "Z", "getAvailable", "()Z", "setAvailable", "(Z)V", "Companion", "a", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AISkuLocalSyncTrackInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String LOCAL_SYNC_START_RECORD = "LOCAL_SYNC_START_RECORD";
    private static final long serialVersionUID = 1;

    @Nullable
    private String actionName;
    private long startTime = -1;
    private long localSyncTime = -1;
    private long postDelayTime = z.a.C0();
    private boolean available = true;

    @Nullable
    public final String getActionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1528219650") ? (String) iSurgeon.surgeon$dispatch("1528219650", new Object[]{this}) : this.actionName;
    }

    public final boolean getAvailable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "575367270") ? ((Boolean) iSurgeon.surgeon$dispatch("575367270", new Object[]{this})).booleanValue() : this.available;
    }

    public final long getLocalSyncTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-54704308") ? ((Long) iSurgeon.surgeon$dispatch("-54704308", new Object[]{this})).longValue() : this.localSyncTime;
    }

    public final long getPostDelayTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1760360305") ? ((Long) iSurgeon.surgeon$dispatch("-1760360305", new Object[]{this})).longValue() : this.postDelayTime;
    }

    public final long getStartTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1421865744") ? ((Long) iSurgeon.surgeon$dispatch("1421865744", new Object[]{this})).longValue() : this.startTime;
    }

    public final void recordLocalSyncTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1236593005")) {
            iSurgeon.surgeon$dispatch("-1236593005", new Object[]{this});
        } else if (this.startTime > 0) {
            this.localSyncTime = System.currentTimeMillis() - this.startTime;
        }
    }

    public final void setActionName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1979714532")) {
            iSurgeon.surgeon$dispatch("-1979714532", new Object[]{this, str});
        } else {
            this.actionName = str;
        }
    }

    public final void setAvailable(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1174880986")) {
            iSurgeon.surgeon$dispatch("-1174880986", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.available = z;
        }
    }

    public final void setLocalSyncTime(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1988241120")) {
            iSurgeon.surgeon$dispatch("1988241120", new Object[]{this, Long.valueOf(j)});
        } else {
            this.localSyncTime = j;
        }
    }

    public final void setPostDelayTime(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "652512765")) {
            iSurgeon.surgeon$dispatch("652512765", new Object[]{this, Long.valueOf(j)});
        } else {
            this.postDelayTime = j;
        }
    }

    public final void setStartTime(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-703246948")) {
            iSurgeon.surgeon$dispatch("-703246948", new Object[]{this, Long.valueOf(j)});
        } else {
            this.startTime = j;
        }
    }
}
