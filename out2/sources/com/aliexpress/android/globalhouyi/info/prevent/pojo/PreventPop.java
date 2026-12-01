package com.aliexpress.android.globalhouyi.info.prevent.pojo;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/aliexpress/android/globalhouyi/info/prevent/pojo/PreventPop;", InitSecurityBridge.BLANK_STRING, "uri", InitSecurityBridge.BLANK_STRING, "type", "source", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSource", "()Ljava/lang/String;", "getType", "getUri", "component1", "component2", "component3", "copy", "equals", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, "hashCode", InitSecurityBridge.BLANK_STRING, "toString", "global-houyi-core_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class PreventPop {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private final String source;

    @NotNull
    private final String type;

    @NotNull
    private final String uri;

    public PreventPop(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        i.g(str, "uri");
        i.g(str2, "type");
        i.g(str3, "source");
        this.uri = str;
        this.type = str2;
        this.source = str3;
    }

    public static /* synthetic */ PreventPop copy$default(PreventPop preventPop, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = preventPop.uri;
        }
        if ((i & 2) != 0) {
            str2 = preventPop.type;
        }
        if ((i & 4) != 0) {
            str3 = preventPop.source;
        }
        return preventPop.copy(str, str2, str3);
    }

    @NotNull
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-763146146") ? (String) iSurgeon.surgeon$dispatch("-763146146", new Object[]{this}) : this.uri;
    }

    @NotNull
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-551795233") ? (String) iSurgeon.surgeon$dispatch("-551795233", new Object[]{this}) : this.type;
    }

    @NotNull
    public final String component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-340444320") ? (String) iSurgeon.surgeon$dispatch("-340444320", new Object[]{this}) : this.source;
    }

    @NotNull
    public final PreventPop copy(@NotNull String uri, @NotNull String type, @NotNull String source) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1776373249")) {
            return (PreventPop) iSurgeon.surgeon$dispatch("1776373249", new Object[]{this, uri, type, source});
        }
        i.g(uri, "uri");
        i.g(type, "type");
        i.g(source, "source");
        return new PreventPop(uri, type, source);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-650241961")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-650241961", new Object[]{this, other})).booleanValue();
        }
        if (this != other) {
            if (other instanceof PreventPop) {
                PreventPop preventPop = (PreventPop) other;
                if (!i.a(this.uri, preventPop.uri) || !i.a(this.type, preventPop.type) || !i.a(this.source, preventPop.source)) {
                }
            }
            return false;
        }
        return true;
    }

    @NotNull
    public final String getSource() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-441595715") ? (String) iSurgeon.surgeon$dispatch("-441595715", new Object[]{this}) : this.source;
    }

    @NotNull
    public final String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "624219164") ? (String) iSurgeon.surgeon$dispatch("624219164", new Object[]{this}) : this.type;
    }

    @NotNull
    public final String getUri() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-135236032") ? (String) iSurgeon.surgeon$dispatch("-135236032", new Object[]{this}) : this.uri;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-736388594")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-736388594", new Object[]{this})).intValue();
        }
        String str = this.uri;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.type;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.source;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1865955402")) {
            return (String) iSurgeon.surgeon$dispatch("-1865955402", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("PreventPop(uri=");
        sb.append(this.uri);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", source=");
        return a0.b(sb, this.source, ")");
    }
}
