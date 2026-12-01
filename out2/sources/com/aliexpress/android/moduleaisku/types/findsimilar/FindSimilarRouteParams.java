package com.aliexpress.android.moduleaisku.types.findsimilar;

import android.taobao.windvane.extra.uc.m;
import com.alibaba.aliexpresshd.home.ui.j;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u0000 ,2\u00020\u0001:\u0001-Ba\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\t\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000fJ\u001c\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\tHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u001c\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016Jx\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\t2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\tHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000fJ\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010\u0011R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b&\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b'\u0010\u000fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b(\u0010\u000fR#\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010)\u001a\u0004\b*\u0010\u0016R#\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010)\u001a\u0004\b+\u0010\u0016¨\u0006."}, d2 = {"Lcom/aliexpress/android/moduleaisku/types/findsimilar/FindSimilarRouteParams;", "Ljava/io/Serializable;", InitSecurityBridge.BLANK_STRING, "skuId", InitSecurityBridge.BLANK_STRING, "skuStock", "previewImgUrl", "defaultImageUrl", "sourceType", InitSecurityBridge.BLANK_STRING, "recommendParam4SoldOut", "recommendParam4PurchaseLimitation", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Integer;", "component3", "component4", "component5", "component6", "()Ljava/util/Map;", "component7", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)Lcom/aliexpress/android/moduleaisku/types/findsimilar/FindSimilarRouteParams;", "toString", "hashCode", "()I", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSkuId", "Ljava/lang/Integer;", "getSkuStock", "getPreviewImgUrl", "getDefaultImageUrl", "getSourceType", "Ljava/util/Map;", "getRecommendParam4SoldOut", "getRecommendParam4PurchaseLimitation", "Companion", "a", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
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
    private final Integer skuStock;

    @Nullable
    private final String sourceType;

    public FindSimilarRouteParams(@Nullable String str, @Nullable Integer num, @Nullable String str2, @Nullable String str3, @Nullable String str4, @NotNull Map<String, String> map, @NotNull Map<String, String> map2) {
        i.f(map, "recommendParam4SoldOut");
        i.f(map2, "recommendParam4PurchaseLimitation");
        this.skuId = str;
        this.skuStock = num;
        this.previewImgUrl = str2;
        this.defaultImageUrl = str3;
        this.sourceType = str4;
        this.recommendParam4SoldOut = map;
        this.recommendParam4PurchaseLimitation = map2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FindSimilarRouteParams copy$default(FindSimilarRouteParams findSimilarRouteParams, String str, Integer num, String str2, String str3, String str4, Map map, Map map2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = findSimilarRouteParams.skuId;
        }
        if ((i & 2) != 0) {
            num = findSimilarRouteParams.skuStock;
        }
        if ((i & 4) != 0) {
            str2 = findSimilarRouteParams.previewImgUrl;
        }
        if ((i & 8) != 0) {
            str3 = findSimilarRouteParams.defaultImageUrl;
        }
        if ((i & 16) != 0) {
            str4 = findSimilarRouteParams.sourceType;
        }
        if ((i & 32) != 0) {
            map = findSimilarRouteParams.recommendParam4SoldOut;
        }
        if ((i & 64) != 0) {
            map2 = findSimilarRouteParams.recommendParam4PurchaseLimitation;
        }
        Map map3 = map;
        Map map4 = map2;
        String str5 = str4;
        String str6 = str2;
        return findSimilarRouteParams.copy(str, num, str6, str3, str5, map3, map4);
    }

    @Nullable
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-45505583") ? (String) iSurgeon.surgeon$dispatch("-45505583", new Object[]{this}) : this.skuId;
    }

    @Nullable
    public final Integer component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-378695499") ? (Integer) iSurgeon.surgeon$dispatch("-378695499", new Object[]{this}) : this.skuStock;
    }

    @Nullable
    public final String component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "377196243") ? (String) iSurgeon.surgeon$dispatch("377196243", new Object[]{this}) : this.previewImgUrl;
    }

    @Nullable
    public final String component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "588547156") ? (String) iSurgeon.surgeon$dispatch("588547156", new Object[]{this}) : this.defaultImageUrl;
    }

    @Nullable
    public final String component5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "799898069") ? (String) iSurgeon.surgeon$dispatch("799898069", new Object[]{this}) : this.sourceType;
    }

    @NotNull
    public final Map<String, String> component6() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-431455425") ? (Map) iSurgeon.surgeon$dispatch("-431455425", new Object[]{this}) : this.recommendParam4SoldOut;
    }

    @NotNull
    public final Map<String, String> component7() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1428527778") ? (Map) iSurgeon.surgeon$dispatch("-1428527778", new Object[]{this}) : this.recommendParam4PurchaseLimitation;
    }

    @NotNull
    public final FindSimilarRouteParams copy(@Nullable String skuId, @Nullable Integer skuStock, @Nullable String previewImgUrl, @Nullable String defaultImageUrl, @Nullable String sourceType, @NotNull Map<String, String> recommendParam4SoldOut, @NotNull Map<String, String> recommendParam4PurchaseLimitation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1558621609")) {
            return (FindSimilarRouteParams) iSurgeon.surgeon$dispatch("1558621609", new Object[]{this, skuId, skuStock, previewImgUrl, defaultImageUrl, sourceType, recommendParam4SoldOut, recommendParam4PurchaseLimitation});
        }
        i.f(recommendParam4SoldOut, "recommendParam4SoldOut");
        i.f(recommendParam4PurchaseLimitation, "recommendParam4PurchaseLimitation");
        return new FindSimilarRouteParams(skuId, skuStock, previewImgUrl, defaultImageUrl, sourceType, recommendParam4SoldOut, recommendParam4PurchaseLimitation);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1362538948")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1362538948", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof FindSimilarRouteParams)) {
            return false;
        }
        FindSimilarRouteParams findSimilarRouteParams = (FindSimilarRouteParams) other;
        return i.a(this.skuId, findSimilarRouteParams.skuId) && i.a(this.skuStock, findSimilarRouteParams.skuStock) && i.a(this.previewImgUrl, findSimilarRouteParams.previewImgUrl) && i.a(this.defaultImageUrl, findSimilarRouteParams.defaultImageUrl) && i.a(this.sourceType, findSimilarRouteParams.sourceType) && i.a(this.recommendParam4SoldOut, findSimilarRouteParams.recommendParam4SoldOut) && i.a(this.recommendParam4PurchaseLimitation, findSimilarRouteParams.recommendParam4PurchaseLimitation);
    }

    @Nullable
    public final String getDefaultImageUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-862123844") ? (String) iSurgeon.surgeon$dispatch("-862123844", new Object[]{this}) : this.defaultImageUrl;
    }

    @Nullable
    public final String getPreviewImgUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2052135771") ? (String) iSurgeon.surgeon$dispatch("2052135771", new Object[]{this}) : this.previewImgUrl;
    }

    @NotNull
    public final Map<String, String> getRecommendParam4PurchaseLimitation() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2089412272") ? (Map) iSurgeon.surgeon$dispatch("2089412272", new Object[]{this}) : this.recommendParam4PurchaseLimitation;
    }

    @NotNull
    public final Map<String, String> getRecommendParam4SoldOut() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-438515569") ? (Map) iSurgeon.surgeon$dispatch("-438515569", new Object[]{this}) : this.recommendParam4SoldOut;
    }

    @Nullable
    public final String getSkuId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-770864161") ? (String) iSurgeon.surgeon$dispatch("-770864161", new Object[]{this}) : this.skuId;
    }

    @Nullable
    public final Integer getSkuStock() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "165527039") ? (Integer) iSurgeon.surgeon$dispatch("165527039", new Object[]{this}) : this.skuStock;
    }

    @Nullable
    public final String getSourceType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "720168388") ? (String) iSurgeon.surgeon$dispatch("720168388", new Object[]{this}) : this.sourceType;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "239512955")) {
            return ((Integer) iSurgeon.surgeon$dispatch("239512955", new Object[]{this})).intValue();
        }
        String str = this.skuId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.skuStock;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.previewImgUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.defaultImageUrl;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.sourceType;
        return this.recommendParam4PurchaseLimitation.hashCode() + j.b((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31, 31, this.recommendParam4SoldOut);
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "400710633")) {
            return (String) iSurgeon.surgeon$dispatch("400710633", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("FindSimilarRouteParams(skuId=");
        sb.append(this.skuId);
        sb.append(", skuStock=");
        sb.append(this.skuStock);
        sb.append(", previewImgUrl=");
        sb.append(this.previewImgUrl);
        sb.append(", defaultImageUrl=");
        sb.append(this.defaultImageUrl);
        sb.append(", sourceType=");
        sb.append(this.sourceType);
        sb.append(", recommendParam4SoldOut=");
        sb.append(this.recommendParam4SoldOut);
        sb.append(", recommendParam4PurchaseLimitation=");
        return m.b(sb, this.recommendParam4PurchaseLimitation, ')');
    }
}
