package com.aliexpress.anc.core.container.uitoken;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.base.DivideInfo;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0010\u001a\u00020\u000bH\u0016R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/aliexpress/anc/core/container/uitoken/UiTokenData;", "Ljava/io/Serializable;", "()V", "dividerInfo", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/anc/core/container/uitoken/UiTokenData$DividerInfo;", "getDividerInfo", "()Ljava/util/List;", "setDividerInfo", "(Ljava/util/List;)V", "floorName", InitSecurityBridge.BLANK_STRING, "getFloorName", "()Ljava/lang/String;", "setFloorName", "(Ljava/lang/String;)V", "toString", "DividerInfo", "anc-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class UiTokenData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private List<DividerInfo> dividerInfo;

    @Nullable
    private String floorName;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0010\u001a\u00020\u000bH\u0016R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/aliexpress/anc/core/container/uitoken/UiTokenData$DividerInfo;", "Ljava/io/Serializable;", "()V", "dividers", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/anc/adapter/base/DivideInfo;", "getDividers", "()Ljava/util/List;", "setDividers", "(Ljava/util/List;)V", "floorName", InitSecurityBridge.BLANK_STRING, "getFloorName", "()Ljava/lang/String;", "setFloorName", "(Ljava/lang/String;)V", "toString", "anc-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class DividerInfo implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private List<DivideInfo> dividers;

        @Nullable
        private String floorName;

        @Nullable
        public final List<DivideInfo> getDividers() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1804100675") ? (List) iSurgeon.surgeon$dispatch("-1804100675", new Object[]{this}) : this.dividers;
        }

        @Nullable
        public final String getFloorName() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "455266257") ? (String) iSurgeon.surgeon$dispatch("455266257", new Object[]{this}) : this.floorName;
        }

        public final void setDividers(@Nullable List<DivideInfo> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-582091345")) {
                iSurgeon.surgeon$dispatch("-582091345", new Object[]{this, list});
            } else {
                this.dividers = list;
            }
        }

        public final void setFloorName(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-736852795")) {
                iSurgeon.surgeon$dispatch("-736852795", new Object[]{this, str});
            } else {
                this.floorName = str;
            }
        }

        @NotNull
        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1555551428")) {
                return (String) iSurgeon.surgeon$dispatch("-1555551428", new Object[]{this});
            }
            return "floorName = " + ((Object) this.floorName) + ", dividers = " + this.dividers;
        }
    }

    @Nullable
    public final List<DividerInfo> getDividerInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1489503813") ? (List) iSurgeon.surgeon$dispatch("1489503813", new Object[]{this}) : this.dividerInfo;
    }

    @Nullable
    public final String getFloorName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1833646446") ? (String) iSurgeon.surgeon$dispatch("1833646446", new Object[]{this}) : this.floorName;
    }

    public final void setDividerInfo(@Nullable List<DividerInfo> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2129680193")) {
            iSurgeon.surgeon$dispatch("-2129680193", new Object[]{this, list});
        } else {
            this.dividerInfo = list;
        }
    }

    public final void setFloorName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-956739896")) {
            iSurgeon.surgeon$dispatch("-956739896", new Object[]{this, str});
        } else {
            this.floorName = str;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "834136921")) {
            return (String) iSurgeon.surgeon$dispatch("834136921", new Object[]{this});
        }
        return "floorType = " + ((Object) this.floorName) + ", dividerInfo = " + this.dividerInfo;
    }
}
