package com.aliexpress.module.smart.sku.util.findsimilar;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u0000 -2\u00020\u0001:\u0001.Ba\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\t\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000fJ\u001c\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\tHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u001c\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016Jx\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\t2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\tHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000fJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\u0011R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b'\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b(\u0010\u000fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b)\u0010\u000fR#\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010*\u001a\u0004\b+\u0010\u0016R#\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010*\u001a\u0004\b,\u0010\u0016¨\u0006/"}, d2 = {"Lcom/aliexpress/module/smart/sku/util/findsimilar/FindSimilarRouteParams;", "Ljava/io/Serializable;", "", kg0.a.PARA_FROM_SKUAID, "", "skuStock", "previewImgUrl", "defaultImageUrl", "sourceType", "", "recommendParam4SoldOut", "recommendParam4PurchaseLimitation", "<init>", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Long;", "component3", "component4", "component5", "component6", "()Ljava/util/Map;", "component7", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)Lcom/aliexpress/module/smart/sku/util/findsimilar/FindSimilarRouteParams;", "toString", "", "hashCode", "()I", "", CyPrCtPickerV2ResultParams.TYPE_OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSkuId", "Ljava/lang/Long;", "getSkuStock", "getPreviewImgUrl", "getDefaultImageUrl", "getSourceType", "Ljava/util/Map;", "getRecommendParam4SoldOut", "getRecommendParam4PurchaseLimitation", "Companion", "a", "module-smart-sku_release"}, k = 1, mv = {1, 4, 1})
public final /* data */ class FindSimilarRouteParams implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 1;

    @Nullable
    private final String defaultImageUrl;

    @Nullable
    private final String previewImgUrl;

    @NotNull
    private final Map<String, String> recommendParam4PurchaseLimitation;

    @NotNull
    private final Map<String, String> recommendParam4SoldOut;

    @Nullable
    private final String skuId;

    @Nullable
    private final Long skuStock;

    @Nullable
    private final String sourceType;

    public FindSimilarRouteParams(@Nullable String str, @Nullable Long l12, @Nullable String str2, @Nullable String str3, @Nullable String str4, @NotNull Map<String, String> recommendParam4SoldOut, @NotNull Map<String, String> recommendParam4PurchaseLimitation) {
        i.f(recommendParam4SoldOut, "recommendParam4SoldOut");
        i.f(recommendParam4PurchaseLimitation, "recommendParam4PurchaseLimitation");
        this.skuId = str;
        this.skuStock = l12;
        this.previewImgUrl = str2;
        this.defaultImageUrl = str3;
        this.sourceType = str4;
        this.recommendParam4SoldOut = recommendParam4SoldOut;
        this.recommendParam4PurchaseLimitation = recommendParam4PurchaseLimitation;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FindSimilarRouteParams copy$default(FindSimilarRouteParams findSimilarRouteParams, String str, Long l12, String str2, String str3, String str4, Map map, Map map2, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = findSimilarRouteParams.skuId;
        }
        if ((i12 & 2) != 0) {
            l12 = findSimilarRouteParams.skuStock;
        }
        if ((i12 & 4) != 0) {
            str2 = findSimilarRouteParams.previewImgUrl;
        }
        if ((i12 & 8) != 0) {
            str3 = findSimilarRouteParams.defaultImageUrl;
        }
        if ((i12 & 16) != 0) {
            str4 = findSimilarRouteParams.sourceType;
        }
        if ((i12 & 32) != 0) {
            map = findSimilarRouteParams.recommendParam4SoldOut;
        }
        if ((i12 & 64) != 0) {
            map2 = findSimilarRouteParams.recommendParam4PurchaseLimitation;
        }
        Map map3 = map;
        Map map4 = map2;
        String str5 = str4;
        String str6 = str2;
        return findSimilarRouteParams.copy(str, l12, str6, str3, str5, map3, map4);
    }

    @Nullable
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2065135180") ? (String) iSurgeon.surgeon$dispatch("2065135180", new Object[]{this}) : this.skuId;
    }

    @Nullable
    public final Long component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "433739650") ? (Long) iSurgeon.surgeon$dispatch("433739650", new Object[]{this}) : this.skuStock;
    }

    @Nullable
    public final String component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1807130290") ? (String) iSurgeon.surgeon$dispatch("-1807130290", new Object[]{this}) : this.previewImgUrl;
    }

    @Nullable
    public final String component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1595779377") ? (String) iSurgeon.surgeon$dispatch("-1595779377", new Object[]{this}) : this.defaultImageUrl;
    }

    @Nullable
    public final String component5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1384428464") ? (String) iSurgeon.surgeon$dispatch("-1384428464", new Object[]{this}) : this.sourceType;
    }

    @NotNull
    public final Map<String, String> component6() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1373190820") ? (Map) iSurgeon.surgeon$dispatch("1373190820", new Object[]{this}) : this.recommendParam4SoldOut;
    }

    @NotNull
    public final Map<String, String> component7() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "376118467") ? (Map) iSurgeon.surgeon$dispatch("376118467", new Object[]{this}) : this.recommendParam4PurchaseLimitation;
    }

    @NotNull
    public final FindSimilarRouteParams copy(@Nullable String skuId, @Nullable Long skuStock, @Nullable String previewImgUrl, @Nullable String defaultImageUrl, @Nullable String sourceType, @NotNull Map<String, String> recommendParam4SoldOut, @NotNull Map<String, String> recommendParam4PurchaseLimitation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1102200848")) {
            return (FindSimilarRouteParams) iSurgeon.surgeon$dispatch("-1102200848", new Object[]{this, skuId, skuStock, previewImgUrl, defaultImageUrl, sourceType, recommendParam4SoldOut, recommendParam4PurchaseLimitation});
        }
        i.f(recommendParam4SoldOut, "recommendParam4SoldOut");
        i.f(recommendParam4PurchaseLimitation, "recommendParam4PurchaseLimitation");
        return new FindSimilarRouteParams(skuId, skuStock, previewImgUrl, defaultImageUrl, sourceType, recommendParam4SoldOut, recommendParam4PurchaseLimitation);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1127782103")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1127782103", new Object[]{this, other})).booleanValue();
        }
        if (this != other) {
            if (other instanceof FindSimilarRouteParams) {
                FindSimilarRouteParams findSimilarRouteParams = (FindSimilarRouteParams) other;
                if (!i.a(this.skuId, findSimilarRouteParams.skuId) || !i.a(this.skuStock, findSimilarRouteParams.skuStock) || !i.a(this.previewImgUrl, findSimilarRouteParams.previewImgUrl) || !i.a(this.defaultImageUrl, findSimilarRouteParams.defaultImageUrl) || !i.a(this.sourceType, findSimilarRouteParams.sourceType) || !i.a(this.recommendParam4SoldOut, findSimilarRouteParams.recommendParam4SoldOut) || !i.a(this.recommendParam4PurchaseLimitation, findSimilarRouteParams.recommendParam4PurchaseLimitation)) {
                }
            }
            return false;
        }
        return true;
    }

    @Nullable
    public final String getDefaultImageUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1923469257") ? (String) iSurgeon.surgeon$dispatch("-1923469257", new Object[]{this}) : this.defaultImageUrl;
    }

    @Nullable
    public final String getPreviewImgUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-241703530") ? (String) iSurgeon.surgeon$dispatch("-241703530", new Object[]{this}) : this.previewImgUrl;
    }

    @NotNull
    public final Map<String, String> getRecommendParam4PurchaseLimitation() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "604994005") ? (Map) iSurgeon.surgeon$dispatch("604994005", new Object[]{this}) : this.recommendParam4PurchaseLimitation;
    }

    @NotNull
    public final Map<String, String> getRecommendParam4SoldOut() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "745781898") ? (Map) iSurgeon.surgeon$dispatch("745781898", new Object[]{this}) : this.recommendParam4SoldOut;
    }

    @Nullable
    public final String getSkuId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-661405414") ? (String) iSurgeon.surgeon$dispatch("-661405414", new Object[]{this}) : this.skuId;
    }

    @Nullable
    public final Long getSkuStock() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1828553886") ? (Long) iSurgeon.surgeon$dispatch("-1828553886", new Object[]{this}) : this.skuStock;
    }

    @Nullable
    public final String getSourceType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "497925481") ? (String) iSurgeon.surgeon$dispatch("497925481", new Object[]{this}) : this.sourceType;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1563741920")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1563741920", new Object[]{this})).intValue();
        }
        String str = this.skuId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Long l12 = this.skuStock;
        int iHashCode2 = (iHashCode + (l12 != null ? l12.hashCode() : 0)) * 31;
        String str2 = this.previewImgUrl;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.defaultImageUrl;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.sourceType;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        Map<String, String> map = this.recommendParam4SoldOut;
        int iHashCode6 = (iHashCode5 + (map != null ? map.hashCode() : 0)) * 31;
        Map<String, String> map2 = this.recommendParam4PurchaseLimitation;
        return iHashCode6 + (map2 != null ? map2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "510169380")) {
            return (String) iSurgeon.surgeon$dispatch("510169380", new Object[]{this});
        }
        return "FindSimilarRouteParams(skuId=" + this.skuId + ", skuStock=" + this.skuStock + ", previewImgUrl=" + this.previewImgUrl + ", defaultImageUrl=" + this.defaultImageUrl + ", sourceType=" + this.sourceType + ", recommendParam4SoldOut=" + this.recommendParam4SoldOut + ", recommendParam4PurchaseLimitation=" + this.recommendParam4PurchaseLimitation + ")";
    }
}
