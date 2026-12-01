package com.aliexpress.adc.ui.model.bean;

import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.model.ManifestModel;
import com.aliexpress.adc.modle.AdcContainerType;
import com.aliexpress.adc.utils.x;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import er.a;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 B2\u00020\u0001:\u0001BB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\u0007J\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bJ\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000bJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000bJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010#\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010\u0013R\"\u0010)\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u0010/\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010\u0017\u001a\u0004\b0\u0010\u0019\"\u0004\b1\u0010\u001bR\"\u00102\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010\u0017\u001a\u0004\b3\u0010\u0019\"\u0004\b4\u0010\u001bR\"\u00105\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b5\u0010\u000b\"\u0004\b7\u00108R$\u0010:\u001a\u0004\u0018\u0001098\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010@\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u00106\u001a\u0004\b@\u0010\u000b\"\u0004\bA\u00108¨\u0006C"}, d2 = {"Lcom/aliexpress/adc/ui/model/bean/AdcAppInfoBean;", "Ljava/io/Serializable;", InitSecurityBridge.BLANK_STRING, "entryUrl", "<init>", "(Ljava/lang/String;)V", "getManifestUrl", "()Ljava/lang/String;", "getContainerType", InitSecurityBridge.BLANK_STRING, "isInvalidManifestCode", "()Z", "isEmbed", "isFragment", "isTabScene", "Landroid/net/Uri;", "newUri", "Lkotlin/l;", "resetUri", "(Landroid/net/Uri;)V", "Ljava/lang/String;", InitSecurityBridge.BLANK_STRING, "manifestUrlHashCode", "I", "getManifestUrlHashCode", "()I", "setManifestUrlHashCode", "(I)V", InitSecurityBridge.BLANK_STRING, "appControllerId", "J", "getAppControllerId", "()J", "setAppControllerId", "(J)V", "originUri", "Landroid/net/Uri;", "getOriginUri", "()Landroid/net/Uri;", "setOriginUri", "Lcom/aliexpress/adc/modle/AdcContainerType;", "mContainerType", "Lcom/aliexpress/adc/modle/AdcContainerType;", "getMContainerType", "()Lcom/aliexpress/adc/modle/AdcContainerType;", "setMContainerType", "(Lcom/aliexpress/adc/modle/AdcContainerType;)V", "navigationBarHeight", "getNavigationBarHeight", "setNavigationBarHeight", "safeAreaInsetTop", "getSafeAreaInsetTop", "setSafeAreaInsetTop", "isNavigationBarHidden", "Z", "setNavigationBarHidden", "(Z)V", "Lcom/aliexpress/adc/manifest/model/ManifestModel;", "manifestModel", "Lcom/aliexpress/adc/manifest/model/ManifestModel;", "getManifestModel", "()Lcom/aliexpress/adc/manifest/model/ManifestModel;", "setManifestModel", "(Lcom/aliexpress/adc/manifest/model/ManifestModel;)V", "isPageRebuild", "setPageRebuild", "Companion", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AdcAppInfoBean implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long APP_CONTROLLER_ID_INVALID = -1;
    public static final int MANIFEST_URL_HASHCODE_INVALID = -1;
    private long appControllerId;

    @NotNull
    private String entryUrl;
    private boolean isNavigationBarHidden;
    private boolean isPageRebuild;

    @NotNull
    private AdcContainerType mContainerType;

    @Nullable
    private ManifestModel manifestModel;
    private int manifestUrlHashCode;
    private int navigationBarHeight;

    @NotNull
    private Uri originUri;
    private int safeAreaInsetTop;

    public AdcAppInfoBean(@NotNull String str) {
        i.f(str, "entryUrl");
        this.entryUrl = str;
        this.manifestUrlHashCode = -1;
        this.appControllerId = -1L;
        this.originUri = x.b(str);
        AdcContainerType adcContainerType = AdcContainerType.GENERIC;
        this.mContainerType = adcContainerType;
        this.safeAreaInsetTop = a.o(this.entryUrl);
        this.mContainerType = a.a.A(this.entryUrl) ? AdcContainerType.EMBEDDED : adcContainerType;
    }

    public final long getAppControllerId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-819403429") ? ((Long) iSurgeon.surgeon$dispatch("-819403429", new Object[]{this})).longValue() : this.appControllerId;
    }

    @NotNull
    public final String getContainerType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1185076004") ? (String) iSurgeon.surgeon$dispatch("-1185076004", new Object[]{this}) : this.mContainerType.toString();
    }

    @NotNull
    public final AdcContainerType getMContainerType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-747484319") ? (AdcContainerType) iSurgeon.surgeon$dispatch("-747484319", new Object[]{this}) : this.mContainerType;
    }

    @Nullable
    public final ManifestModel getManifestModel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1871281604") ? (ManifestModel) iSurgeon.surgeon$dispatch("1871281604", new Object[]{this}) : this.manifestModel;
    }

    @NotNull
    public final String getManifestUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "432108353") ? (String) iSurgeon.surgeon$dispatch("432108353", new Object[]{this}) : this.entryUrl;
    }

    public final int getManifestUrlHashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2023006441") ? ((Integer) iSurgeon.surgeon$dispatch("-2023006441", new Object[]{this})).intValue() : this.manifestUrlHashCode;
    }

    public final int getNavigationBarHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "909952204") ? ((Integer) iSurgeon.surgeon$dispatch("909952204", new Object[]{this})).intValue() : this.navigationBarHeight;
    }

    @NotNull
    public final Uri getOriginUri() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "401270672") ? (Uri) iSurgeon.surgeon$dispatch("401270672", new Object[]{this}) : this.originUri;
    }

    public final int getSafeAreaInsetTop() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "360497420") ? ((Integer) iSurgeon.surgeon$dispatch("360497420", new Object[]{this})).intValue() : this.safeAreaInsetTop;
    }

    public final boolean isEmbed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2127207370")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2127207370", new Object[]{this})).booleanValue();
        }
        return this.mContainerType == AdcContainerType.EMBEDDED;
    }

    public final boolean isFragment() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "34795827")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("34795827", new Object[]{this})).booleanValue();
        }
        a aVar = a.a;
        return aVar.A(this.entryUrl) || aVar.Q(this.entryUrl);
    }

    public final boolean isInvalidManifestCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1266596356")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1266596356", new Object[]{this})).booleanValue();
        }
        return this.manifestUrlHashCode == -1;
    }

    public final boolean isNavigationBarHidden() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1111184730") ? ((Boolean) iSurgeon.surgeon$dispatch("-1111184730", new Object[]{this})).booleanValue() : this.isNavigationBarHidden;
    }

    public final boolean isPageRebuild() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1608715043") ? ((Boolean) iSurgeon.surgeon$dispatch("1608715043", new Object[]{this})).booleanValue() : this.isPageRebuild;
    }

    public final boolean isTabScene() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1398538284") ? ((Boolean) iSurgeon.surgeon$dispatch("1398538284", new Object[]{this})).booleanValue() : a.a.Q(this.entryUrl);
    }

    public final void resetUri(@NotNull Uri newUri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1470372997")) {
            iSurgeon.surgeon$dispatch("-1470372997", new Object[]{this, newUri});
            return;
        }
        i.f(newUri, "newUri");
        this.originUri = newUri;
        String string = newUri.toString();
        i.e(string, "newUri.toString()");
        this.entryUrl = string;
    }

    public final void setAppControllerId(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1681456561")) {
            iSurgeon.surgeon$dispatch("1681456561", new Object[]{this, Long.valueOf(j)});
        } else {
            this.appControllerId = j;
        }
    }

    public final void setMContainerType(@NotNull AdcContainerType adcContainerType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1301861795")) {
            iSurgeon.surgeon$dispatch("1301861795", new Object[]{this, adcContainerType});
        } else {
            i.f(adcContainerType, "<set-?>");
            this.mContainerType = adcContainerType;
        }
    }

    public final void setManifestModel(@Nullable ManifestModel manifestModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-475565346")) {
            iSurgeon.surgeon$dispatch("-475565346", new Object[]{this, manifestModel});
        } else {
            this.manifestModel = manifestModel;
        }
    }

    public final void setManifestUrlHashCode(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2083577299")) {
            iSurgeon.surgeon$dispatch("2083577299", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.manifestUrlHashCode = i;
        }
    }

    public final void setNavigationBarHeight(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1483985218")) {
            iSurgeon.surgeon$dispatch("-1483985218", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.navigationBarHeight = i;
        }
    }

    public final void setNavigationBarHidden(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1293058450")) {
            iSurgeon.surgeon$dispatch("1293058450", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.isNavigationBarHidden = z;
        }
    }

    public final void setOriginUri(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2136784766")) {
            iSurgeon.surgeon$dispatch("-2136784766", new Object[]{this, uri});
        } else {
            i.f(uri, "<set-?>");
            this.originUri = uri;
        }
    }

    public final void setPageRebuild(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1011306677")) {
            iSurgeon.surgeon$dispatch("1011306677", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.isPageRebuild = z;
        }
    }

    public final void setSafeAreaInsetTop(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "342819862")) {
            iSurgeon.surgeon$dispatch("342819862", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.safeAreaInsetTop = i;
        }
    }
}
