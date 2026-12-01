package com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.model;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.io.Serializable;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.y;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u009f\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010#\u001a\u00020\rHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J¯\u0001\u00100\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00101\u001a\u00020\r2\b\u00102\u001a\u0004\u0018\u000103HÖ\u0003J\u0010\u00104\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u000105J\t\u00106\u001a\u000207HÖ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0017R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014¨\u00069"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/legacy/detailbase/data/pageflash/model/FirstScreenSavingFlashData;", "Ljava/io/Serializable;", "productId", InitSecurityBridge.BLANK_STRING, "imageUrl", "mainImageWidth", "mainImageHeight", "title", "starRating", "priceString", "priceConfig", "priceExpression", "isChoice", InitSecurityBridge.BLANK_STRING, "categoryId", "skuImageListString", "savingFrom", "goToDetailUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCategoryId", "()Ljava/lang/String;", "getGoToDetailUrl", "getImageUrl", "()Z", "getMainImageHeight", "getMainImageWidth", "getPriceConfig", "getPriceExpression", "getPriceString", "getProductId", "getSavingFrom", "getSkuImageListString", "getStarRating", "getTitle", "component1", "component10", "component11", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "getSkuImageSet", InitSecurityBridge.BLANK_STRING, "hashCode", InitSecurityBridge.BLANK_STRING, "toString", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class FirstScreenSavingFlashData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private final String categoryId;

    @Nullable
    private final String goToDetailUrl;

    @Nullable
    private final String imageUrl;
    private final boolean isChoice;

    @Nullable
    private final String mainImageHeight;

    @Nullable
    private final String mainImageWidth;

    @Nullable
    private final String priceConfig;

    @Nullable
    private final String priceExpression;

    @Nullable
    private final String priceString;

    @Nullable
    private final String productId;

    @Nullable
    private final String savingFrom;

    @Nullable
    private final String skuImageListString;

    @Nullable
    private final String starRating;

    @Nullable
    private final String title;

    public FirstScreenSavingFlashData(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, boolean z, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13) {
        this.productId = str;
        this.imageUrl = str2;
        this.mainImageWidth = str3;
        this.mainImageHeight = str4;
        this.title = str5;
        this.starRating = str6;
        this.priceString = str7;
        this.priceConfig = str8;
        this.priceExpression = str9;
        this.isChoice = z;
        this.categoryId = str10;
        this.skuImageListString = str11;
        this.savingFrom = str12;
        this.goToDetailUrl = str13;
    }

    @Nullable
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1969438424") ? (String) iSurgeon.surgeon$dispatch("-1969438424", new Object[]{this}) : this.productId;
    }

    public final boolean component10() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1537182042") ? ((Boolean) iSurgeon.surgeon$dispatch("-1537182042", new Object[]{this})).booleanValue() : this.isChoice;
    }

    @Nullable
    public final String component11() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1610724417") ? (String) iSurgeon.surgeon$dispatch("-1610724417", new Object[]{this}) : this.categoryId;
    }

    @Nullable
    public final String component12() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1399373504") ? (String) iSurgeon.surgeon$dispatch("-1399373504", new Object[]{this}) : this.skuImageListString;
    }

    @Nullable
    public final String component13() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1188022591") ? (String) iSurgeon.surgeon$dispatch("-1188022591", new Object[]{this}) : this.savingFrom;
    }

    @Nullable
    public final String component14() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-976671678") ? (String) iSurgeon.surgeon$dispatch("-976671678", new Object[]{this}) : this.goToDetailUrl;
    }

    @Nullable
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1758087511") ? (String) iSurgeon.surgeon$dispatch("-1758087511", new Object[]{this}) : this.imageUrl;
    }

    @Nullable
    public final String component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1546736598") ? (String) iSurgeon.surgeon$dispatch("-1546736598", new Object[]{this}) : this.mainImageWidth;
    }

    @Nullable
    public final String component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1335385685") ? (String) iSurgeon.surgeon$dispatch("-1335385685", new Object[]{this}) : this.mainImageHeight;
    }

    @Nullable
    public final String component5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1124034772") ? (String) iSurgeon.surgeon$dispatch("-1124034772", new Object[]{this}) : this.title;
    }

    @Nullable
    public final String component6() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-912683859") ? (String) iSurgeon.surgeon$dispatch("-912683859", new Object[]{this}) : this.starRating;
    }

    @Nullable
    public final String component7() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-701332946") ? (String) iSurgeon.surgeon$dispatch("-701332946", new Object[]{this}) : this.priceString;
    }

    @Nullable
    public final String component8() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-489982033") ? (String) iSurgeon.surgeon$dispatch("-489982033", new Object[]{this}) : this.priceConfig;
    }

    @Nullable
    public final String component9() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-278631120") ? (String) iSurgeon.surgeon$dispatch("-278631120", new Object[]{this}) : this.priceExpression;
    }

    @NotNull
    public final FirstScreenSavingFlashData copy(@Nullable String productId, @Nullable String imageUrl, @Nullable String mainImageWidth, @Nullable String mainImageHeight, @Nullable String title, @Nullable String starRating, @Nullable String priceString, @Nullable String priceConfig, @Nullable String priceExpression, boolean isChoice, @Nullable String categoryId, @Nullable String skuImageListString, @Nullable String savingFrom, @Nullable String goToDetailUrl) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "306210465") ? (FirstScreenSavingFlashData) iSurgeon.surgeon$dispatch("306210465", new Object[]{this, productId, imageUrl, mainImageWidth, mainImageHeight, title, starRating, priceString, priceConfig, priceExpression, Boolean.valueOf(isChoice), categoryId, skuImageListString, savingFrom, goToDetailUrl}) : new FirstScreenSavingFlashData(productId, imageUrl, mainImageWidth, mainImageHeight, title, starRating, priceString, priceConfig, priceExpression, isChoice, categoryId, skuImageListString, savingFrom, goToDetailUrl);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1615500339")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1615500339", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof FirstScreenSavingFlashData)) {
            return false;
        }
        FirstScreenSavingFlashData firstScreenSavingFlashData = (FirstScreenSavingFlashData) other;
        return i.a(this.productId, firstScreenSavingFlashData.productId) && i.a(this.imageUrl, firstScreenSavingFlashData.imageUrl) && i.a(this.mainImageWidth, firstScreenSavingFlashData.mainImageWidth) && i.a(this.mainImageHeight, firstScreenSavingFlashData.mainImageHeight) && i.a(this.title, firstScreenSavingFlashData.title) && i.a(this.starRating, firstScreenSavingFlashData.starRating) && i.a(this.priceString, firstScreenSavingFlashData.priceString) && i.a(this.priceConfig, firstScreenSavingFlashData.priceConfig) && i.a(this.priceExpression, firstScreenSavingFlashData.priceExpression) && this.isChoice == firstScreenSavingFlashData.isChoice && i.a(this.categoryId, firstScreenSavingFlashData.categoryId) && i.a(this.skuImageListString, firstScreenSavingFlashData.skuImageListString) && i.a(this.savingFrom, firstScreenSavingFlashData.savingFrom) && i.a(this.goToDetailUrl, firstScreenSavingFlashData.goToDetailUrl);
    }

    @Nullable
    public final String getCategoryId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1299629009") ? (String) iSurgeon.surgeon$dispatch("1299629009", new Object[]{this}) : this.categoryId;
    }

    @Nullable
    public final String getGoToDetailUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2111083911") ? (String) iSurgeon.surgeon$dispatch("-2111083911", new Object[]{this}) : this.goToDetailUrl;
    }

    @Nullable
    public final String getImageUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "320109292") ? (String) iSurgeon.surgeon$dispatch("320109292", new Object[]{this}) : this.imageUrl;
    }

    @Nullable
    public final String getMainImageHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1644776583") ? (String) iSurgeon.surgeon$dispatch("1644776583", new Object[]{this}) : this.mainImageHeight;
    }

    @Nullable
    public final String getMainImageWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1348688164") ? (String) iSurgeon.surgeon$dispatch("-1348688164", new Object[]{this}) : this.mainImageWidth;
    }

    @Nullable
    public final String getPriceConfig() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "930980873") ? (String) iSurgeon.surgeon$dispatch("930980873", new Object[]{this}) : this.priceConfig;
    }

    @Nullable
    public final String getPriceExpression() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1334070879") ? (String) iSurgeon.surgeon$dispatch("1334070879", new Object[]{this}) : this.priceExpression;
    }

    @Nullable
    public final String getPriceString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1497105240") ? (String) iSurgeon.surgeon$dispatch("1497105240", new Object[]{this}) : this.priceString;
    }

    @Nullable
    public final String getProductId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-699181112") ? (String) iSurgeon.surgeon$dispatch("-699181112", new Object[]{this}) : this.productId;
    }

    @Nullable
    public final String getSavingFrom() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "472990556") ? (String) iSurgeon.surgeon$dispatch("472990556", new Object[]{this}) : this.savingFrom;
    }

    @Nullable
    public final String getSkuImageListString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-523484859") ? (String) iSurgeon.surgeon$dispatch("-523484859", new Object[]{this}) : this.skuImageListString;
    }

    @Nullable
    public final Set<String> getSkuImageSet() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "648954605")) {
            return (Set) iSurgeon.surgeon$dispatch("648954605", new Object[]{this});
        }
        String str = this.skuImageListString;
        if (str != null) {
            return y.m0(w.M(str, new String[]{"|"}, 0, 6));
        }
        return null;
    }

    @Nullable
    public final String getStarRating() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-44426073") ? (String) iSurgeon.surgeon$dispatch("-44426073", new Object[]{this}) : this.starRating;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "105062966") ? (String) iSurgeon.surgeon$dispatch("105062966", new Object[]{this}) : this.title;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v15 */
    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1210358148")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1210358148", new Object[]{this})).intValue();
        }
        String str = this.productId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.imageUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mainImageWidth;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.mainImageHeight;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.title;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.starRating;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.priceString;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.priceConfig;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.priceExpression;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        boolean z = this.isChoice;
        int i = (iHashCode9 + (z ? 1 : z)) * 31;
        String str10 = this.categoryId;
        int iHashCode10 = (i + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.skuImageListString;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.savingFrom;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.goToDetailUrl;
        return iHashCode12 + (str13 != null ? str13.hashCode() : 0);
    }

    public final boolean isChoice() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1252357189") ? ((Boolean) iSurgeon.surgeon$dispatch("1252357189", new Object[]{this})).booleanValue() : this.isChoice;
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1724194048")) {
            return (String) iSurgeon.surgeon$dispatch("-1724194048", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("FirstScreenSavingFlashData(productId=");
        sb.append(this.productId);
        sb.append(", imageUrl=");
        sb.append(this.imageUrl);
        sb.append(", mainImageWidth=");
        sb.append(this.mainImageWidth);
        sb.append(", mainImageHeight=");
        sb.append(this.mainImageHeight);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", starRating=");
        sb.append(this.starRating);
        sb.append(", priceString=");
        sb.append(this.priceString);
        sb.append(", priceConfig=");
        sb.append(this.priceConfig);
        sb.append(", priceExpression=");
        sb.append(this.priceExpression);
        sb.append(", isChoice=");
        sb.append(this.isChoice);
        sb.append(", categoryId=");
        sb.append(this.categoryId);
        sb.append(", skuImageListString=");
        sb.append(this.skuImageListString);
        sb.append(", savingFrom=");
        sb.append(this.savingFrom);
        sb.append(", goToDetailUrl=");
        return z0.b(sb, this.goToDetailUrl, ')');
    }

    public /* synthetic */ FirstScreenSavingFlashData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z, String str10, String str11, String str12, String str13, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, str5, str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? null : str8, (i & 256) != 0 ? null : str9, z, str10, (i & 2048) != 0 ? null : str11, (i & 4096) != 0 ? null : str12, (i & 8192) != 0 ? null : str13);
    }
}
