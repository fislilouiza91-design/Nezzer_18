package com.aliexpress.android.moduleaisku.ui.component;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.repo.AISkuLinkParamsStub;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0086\b\u0018\u0000 ,2\u00020\u0001:\u0001-BM\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000fJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000fJ\u0010\u0010\u0016\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017Jb\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000fJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u000fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b$\u0010\u000fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b&\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b'\u0010\u000fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b(\u0010\u000fR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b)\u0010\u000fR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010*\u001a\u0004\b+\u0010\u0017¨\u0006."}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/component/AISkuPropertyValueItem;", "Ljava/io/Serializable;", InitSecurityBridge.BLANK_STRING, "skuId", "valueName", "Lcom/aliexpress/android/moduleaisku/repo/AISkuLinkParamsStub;", "linkParams", "skuPath", "productId", "itemId", InitSecurityBridge.BLANK_STRING, "salable", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/android/moduleaisku/repo/AISkuLinkParamsStub;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/aliexpress/android/moduleaisku/repo/AISkuLinkParamsStub;", "component4", "component5", "component6", "component7", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/android/moduleaisku/repo/AISkuLinkParamsStub;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/aliexpress/android/moduleaisku/ui/component/AISkuPropertyValueItem;", "toString", InitSecurityBridge.BLANK_STRING, "hashCode", "()I", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSkuId", "getValueName", "Lcom/aliexpress/android/moduleaisku/repo/AISkuLinkParamsStub;", "getLinkParams", "getSkuPath", "getProductId", "getItemId", "Z", "getSalable", "Companion", "a", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AISkuPropertyValueItem implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 1;

    @Nullable
    private final String itemId;

    @Nullable
    private final AISkuLinkParamsStub linkParams;

    @Nullable
    private final String productId;
    private final boolean salable;

    @Nullable
    private final String skuId;

    @Nullable
    private final String skuPath;

    @Nullable
    private final String valueName;

    public AISkuPropertyValueItem(@Nullable String str, @Nullable String str2, @Nullable AISkuLinkParamsStub aISkuLinkParamsStub, @Nullable String str3, @Nullable String str4, @Nullable String str5, boolean z) {
        this.skuId = str;
        this.valueName = str2;
        this.linkParams = aISkuLinkParamsStub;
        this.skuPath = str3;
        this.productId = str4;
        this.itemId = str5;
        this.salable = z;
    }

    public static /* synthetic */ AISkuPropertyValueItem copy$default(AISkuPropertyValueItem aISkuPropertyValueItem, String str, String str2, AISkuLinkParamsStub aISkuLinkParamsStub, String str3, String str4, String str5, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = aISkuPropertyValueItem.skuId;
        }
        if ((i & 2) != 0) {
            str2 = aISkuPropertyValueItem.valueName;
        }
        if ((i & 4) != 0) {
            aISkuLinkParamsStub = aISkuPropertyValueItem.linkParams;
        }
        if ((i & 8) != 0) {
            str3 = aISkuPropertyValueItem.skuPath;
        }
        if ((i & 16) != 0) {
            str4 = aISkuPropertyValueItem.productId;
        }
        if ((i & 32) != 0) {
            str5 = aISkuPropertyValueItem.itemId;
        }
        if ((i & 64) != 0) {
            z = aISkuPropertyValueItem.salable;
        }
        String str6 = str5;
        boolean z2 = z;
        String str7 = str4;
        AISkuLinkParamsStub aISkuLinkParamsStub2 = aISkuLinkParamsStub;
        return aISkuPropertyValueItem.copy(str, str2, aISkuLinkParamsStub2, str3, str7, str6, z2);
    }

    @Nullable
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-527466238") ? (String) iSurgeon.surgeon$dispatch("-527466238", new Object[]{this}) : this.skuId;
    }

    @Nullable
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-316115325") ? (String) iSurgeon.surgeon$dispatch("-316115325", new Object[]{this}) : this.valueName;
    }

    @Nullable
    public final AISkuLinkParamsStub component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-805573006") ? (AISkuLinkParamsStub) iSurgeon.surgeon$dispatch("-805573006", new Object[]{this}) : this.linkParams;
    }

    @Nullable
    public final String component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "106586501") ? (String) iSurgeon.surgeon$dispatch("106586501", new Object[]{this}) : this.skuPath;
    }

    @Nullable
    public final String component5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "317937414") ? (String) iSurgeon.surgeon$dispatch("317937414", new Object[]{this}) : this.productId;
    }

    @Nullable
    public final String component6() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "529288327") ? (String) iSurgeon.surgeon$dispatch("529288327", new Object[]{this}) : this.itemId;
    }

    public final boolean component7() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1076860316") ? ((Boolean) iSurgeon.surgeon$dispatch("1076860316", new Object[]{this})).booleanValue() : this.salable;
    }

    @NotNull
    public final AISkuPropertyValueItem copy(@Nullable String skuId, @Nullable String valueName, @Nullable AISkuLinkParamsStub linkParams, @Nullable String skuPath, @Nullable String productId, @Nullable String itemId, boolean salable) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1129869650") ? (AISkuPropertyValueItem) iSurgeon.surgeon$dispatch("1129869650", new Object[]{this, skuId, valueName, linkParams, skuPath, productId, itemId, Boolean.valueOf(salable)}) : new AISkuPropertyValueItem(skuId, valueName, linkParams, skuPath, productId, itemId, salable);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-316913101")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-316913101", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof AISkuPropertyValueItem)) {
            return false;
        }
        AISkuPropertyValueItem aISkuPropertyValueItem = (AISkuPropertyValueItem) other;
        return kotlin.jvm.internal.i.a(this.skuId, aISkuPropertyValueItem.skuId) && kotlin.jvm.internal.i.a(this.valueName, aISkuPropertyValueItem.valueName) && kotlin.jvm.internal.i.a(this.linkParams, aISkuPropertyValueItem.linkParams) && kotlin.jvm.internal.i.a(this.skuPath, aISkuPropertyValueItem.skuPath) && kotlin.jvm.internal.i.a(this.productId, aISkuPropertyValueItem.productId) && kotlin.jvm.internal.i.a(this.itemId, aISkuPropertyValueItem.itemId) && this.salable == aISkuPropertyValueItem.salable;
    }

    @Nullable
    public final String getItemId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "335306636") ? (String) iSurgeon.surgeon$dispatch("335306636", new Object[]{this}) : this.itemId;
    }

    @Nullable
    public final AISkuLinkParamsStub getLinkParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1324079464") ? (AISkuLinkParamsStub) iSurgeon.surgeon$dispatch("-1324079464", new Object[]{this}) : this.linkParams;
    }

    @Nullable
    public final String getProductId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2056620322") ? (String) iSurgeon.surgeon$dispatch("2056620322", new Object[]{this}) : this.productId;
    }

    public final boolean getSalable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1061878132") ? ((Boolean) iSurgeon.surgeon$dispatch("1061878132", new Object[]{this})).booleanValue() : this.salable;
    }

    @Nullable
    public final String getSkuId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1294270128") ? (String) iSurgeon.surgeon$dispatch("-1294270128", new Object[]{this}) : this.skuId;
    }

    @Nullable
    public final String getSkuPath() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "936352986") ? (String) iSurgeon.surgeon$dispatch("936352986", new Object[]{this}) : this.skuPath;
    }

    @Nullable
    public final String getValueName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1856111956") ? (String) iSurgeon.surgeon$dispatch("1856111956", new Object[]{this}) : this.valueName;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v15, types: [int] */
    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "871433194")) {
            return ((Integer) iSurgeon.surgeon$dispatch("871433194", new Object[]{this})).intValue();
        }
        String str = this.skuId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.valueName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        AISkuLinkParamsStub aISkuLinkParamsStub = this.linkParams;
        int iHashCode3 = (iHashCode2 + (aISkuLinkParamsStub == null ? 0 : aISkuLinkParamsStub.hashCode())) * 31;
        String str3 = this.skuPath;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.productId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.itemId;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
        boolean z = this.salable;
        return iHashCode6 + (z ? 1 : z);
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-122695334")) {
            return (String) iSurgeon.surgeon$dispatch("-122695334", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("AISkuPropertyValueItem(skuId=");
        sb.append(this.skuId);
        sb.append(", valueName=");
        sb.append(this.valueName);
        sb.append(", linkParams=");
        sb.append(this.linkParams);
        sb.append(", skuPath=");
        sb.append(this.skuPath);
        sb.append(", productId=");
        sb.append(this.productId);
        sb.append(", itemId=");
        sb.append(this.itemId);
        sb.append(", salable=");
        return androidx.recyclerview.widget.c.c(sb, this.salable, ')');
    }

    public /* synthetic */ AISkuPropertyValueItem(String str, String str2, AISkuLinkParamsStub aISkuLinkParamsStub, String str3, String str4, String str5, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, aISkuLinkParamsStub, str3, str4, str5, (i & 64) != 0 ? true : z);
    }
}
