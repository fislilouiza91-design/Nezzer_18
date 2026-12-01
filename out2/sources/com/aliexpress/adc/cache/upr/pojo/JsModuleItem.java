package com.aliexpress.adc.cache.upr.pojo;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/aliexpress/adc/cache/upr/pojo/JsModuleItem;", "Ljava/io/Serializable;", "name", InitSecurityBridge.BLANK_STRING, "version", DialogData.ActionBtn.ACTION_URL, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getUrl", "getVersion", "component1", "component2", "component3", "copy", "equals", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "hashCode", InitSecurityBridge.BLANK_STRING, "toString", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class JsModuleItem implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private final String name;

    @NotNull
    private final String url;

    @NotNull
    private final String version;

    public JsModuleItem(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        i.f(str, "name");
        i.f(str2, "version");
        i.f(str3, DialogData.ActionBtn.ACTION_URL);
        this.name = str;
        this.version = str2;
        this.url = str3;
    }

    public static /* synthetic */ JsModuleItem copy$default(JsModuleItem jsModuleItem, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = jsModuleItem.name;
        }
        if ((i & 2) != 0) {
            str2 = jsModuleItem.version;
        }
        if ((i & 4) != 0) {
            str3 = jsModuleItem.url;
        }
        return jsModuleItem.copy(str, str2, str3);
    }

    @NotNull
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1263863134") ? (String) iSurgeon.surgeon$dispatch("-1263863134", new Object[]{this}) : this.name;
    }

    @NotNull
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1052512221") ? (String) iSurgeon.surgeon$dispatch("-1052512221", new Object[]{this}) : this.version;
    }

    @NotNull
    public final String component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-841161308") ? (String) iSurgeon.surgeon$dispatch("-841161308", new Object[]{this}) : this.url;
    }

    @NotNull
    public final JsModuleItem copy(@NotNull String name, @NotNull String version, @NotNull String url) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "18974074")) {
            return (JsModuleItem) iSurgeon.surgeon$dispatch("18974074", new Object[]{this, name, version, url});
        }
        i.f(name, "name");
        i.f(version, "version");
        i.f(url, DialogData.ActionBtn.ACTION_URL);
        return new JsModuleItem(name, version, url);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1428960403")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1428960403", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof JsModuleItem)) {
            return false;
        }
        JsModuleItem jsModuleItem = (JsModuleItem) other;
        return i.a(this.name, jsModuleItem.name) && i.a(this.version, jsModuleItem.version) && i.a(this.url, jsModuleItem.url);
    }

    @NotNull
    public final String getName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "820119849") ? (String) iSurgeon.surgeon$dispatch("820119849", new Object[]{this}) : this.name;
    }

    @NotNull
    public final String getUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "565887751") ? (String) iSurgeon.surgeon$dispatch("565887751", new Object[]{this}) : this.url;
    }

    @NotNull
    public final String getVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1863197328") ? (String) iSurgeon.surgeon$dispatch("-1863197328", new Object[]{this}) : this.version;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1860283978") ? ((Integer) iSurgeon.surgeon$dispatch("1860283978", new Object[]{this})).intValue() : this.url.hashCode() + d1.a(this.name.hashCode() * 31, 31, this.version);
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1835191558")) {
            return (String) iSurgeon.surgeon$dispatch("-1835191558", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("JsModuleItem(name=");
        sb.append(this.name);
        sb.append(", version=");
        sb.append(this.version);
        sb.append(", url=");
        return z0.b(sb, this.url, ')');
    }
}
