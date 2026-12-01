package com.aliexpress.adc.cache.upr.pojo;

import aa0.z0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/aliexpress/adc/cache/upr/pojo/UprRemoteConfig;", "Ljava/io/Serializable;", "downloadUrl", InitSecurityBridge.BLANK_STRING, "downloaded", InitSecurityBridge.BLANK_STRING, AHEWrapperView.DATA, "(Ljava/lang/String;ZLjava/lang/String;)V", "getData", "()Ljava/lang/String;", "setData", "(Ljava/lang/String;)V", "getDownloadUrl", "setDownloadUrl", "getDownloaded", "()Z", "setDownloaded", "(Z)V", "component1", "component2", "component3", "copy", "equals", CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "hashCode", InitSecurityBridge.BLANK_STRING, "toString", "Companion", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class UprRemoteConfig implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private String data;

    @NotNull
    private String downloadUrl;
    private boolean downloaded;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/aliexpress/adc/cache/upr/pojo/UprRemoteConfig$Companion;", InitSecurityBridge.BLANK_STRING, "()V", "parserJSon", "Lcom/aliexpress/adc/cache/upr/pojo/UprRemoteConfig;", "content", InitSecurityBridge.BLANK_STRING, "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final UprRemoteConfig parserJSon(@NotNull String content) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2129991740")) {
                return (UprRemoteConfig) iSurgeon.surgeon$dispatch("-2129991740", new Object[]{this, content});
            }
            i.f(content, "content");
            JSONObject object = JSON.parseObject(content);
            String string = object.getString("downloadUrl");
            if (string == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            Boolean bool = object.getBoolean("downloaded");
            return new UprRemoteConfig(string, bool != null ? bool.booleanValue() : false, object.getString(AHEWrapperView.DATA));
        }

        private Companion() {
        }
    }

    public UprRemoteConfig(@NotNull String str, boolean z, @Nullable String str2) {
        i.f(str, "downloadUrl");
        this.downloadUrl = str;
        this.downloaded = z;
        this.data = str2;
    }

    public static /* synthetic */ UprRemoteConfig copy$default(UprRemoteConfig uprRemoteConfig, String str, boolean z, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = uprRemoteConfig.downloadUrl;
        }
        if ((i & 2) != 0) {
            z = uprRemoteConfig.downloaded;
        }
        if ((i & 4) != 0) {
            str2 = uprRemoteConfig.data;
        }
        return uprRemoteConfig.copy(str, z, str2);
    }

    @NotNull
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1374896645") ? (String) iSurgeon.surgeon$dispatch("1374896645", new Object[]{this}) : this.downloadUrl;
    }

    public final boolean component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1933132706") ? ((Boolean) iSurgeon.surgeon$dispatch("-1933132706", new Object[]{this})).booleanValue() : this.downloaded;
    }

    @Nullable
    public final String component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1797598471") ? (String) iSurgeon.surgeon$dispatch("1797598471", new Object[]{this}) : this.data;
    }

    @NotNull
    public final UprRemoteConfig copy(@NotNull String downloadUrl, boolean downloaded, @Nullable String data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-82604492")) {
            return (UprRemoteConfig) iSurgeon.surgeon$dispatch("-82604492", new Object[]{this, downloadUrl, Boolean.valueOf(downloaded), data});
        }
        i.f(downloadUrl, "downloadUrl");
        return new UprRemoteConfig(downloadUrl, downloaded, data);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1717100560")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1717100560", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof UprRemoteConfig)) {
            return false;
        }
        UprRemoteConfig uprRemoteConfig = (UprRemoteConfig) other;
        return i.a(this.downloadUrl, uprRemoteConfig.downloadUrl) && this.downloaded == uprRemoteConfig.downloaded && i.a(this.data, uprRemoteConfig.data);
    }

    @Nullable
    public final String getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-448568251") ? (String) iSurgeon.surgeon$dispatch("-448568251", new Object[]{this}) : this.data;
    }

    @NotNull
    public final String getDownloadUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-160695742") ? (String) iSurgeon.surgeon$dispatch("-160695742", new Object[]{this}) : this.downloadUrl;
    }

    public final boolean getDownloaded() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1074137378") ? ((Boolean) iSurgeon.surgeon$dispatch("1074137378", new Object[]{this})).booleanValue() : this.downloaded;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1102646329")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1102646329", new Object[]{this})).intValue();
        }
        int iHashCode = this.downloadUrl.hashCode() * 31;
        boolean z = this.downloaded;
        int i = (iHashCode + (z ? 1 : z)) * 31;
        String str = this.data;
        return i + (str != null ? str.hashCode() : 0);
    }

    public final void setData(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1313470663")) {
            iSurgeon.surgeon$dispatch("-1313470663", new Object[]{this, str});
        } else {
            this.data = str;
        }
    }

    public final void setDownloadUrl(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1308415348")) {
            iSurgeon.surgeon$dispatch("1308415348", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.downloadUrl = str;
        }
    }

    public final void setDownloaded(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2001586814")) {
            iSurgeon.surgeon$dispatch("-2001586814", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.downloaded = z;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1492781283")) {
            return (String) iSurgeon.surgeon$dispatch("-1492781283", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("UprRemoteConfig(downloadUrl=");
        sb.append(this.downloadUrl);
        sb.append(", downloaded=");
        sb.append(this.downloaded);
        sb.append(", data=");
        return z0.b(sb, this.data, ')');
    }
}
