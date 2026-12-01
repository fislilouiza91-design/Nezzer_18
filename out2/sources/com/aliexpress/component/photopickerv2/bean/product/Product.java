package com.aliexpress.component.photopickerv2.bean.product;

import androidx.annotation.Keep;
import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.aliexpress.component.photopickerv2.bean.ImageItem;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Keep
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\bD\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0002klBµ\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u001f\u001a\u00020\n\u0012\u001c\b\u0002\u0010 \u001a\u0016\u0012\u0004\u0012\u00020\"\u0018\u00010!j\n\u0012\u0004\u0012\u00020\"\u0018\u0001`#¢\u0006\u0002\u0010$J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010N\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\rHÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010Q\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0002\u0010?J\u000b\u0010R\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010S\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010+J\u000b\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010U\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0002\u0010EJ\u000b\u0010V\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010Y\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010Z\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010+J\t\u0010[\u001a\u00020\nHÆ\u0003J\u001d\u0010\\\u001a\u0016\u0012\u0004\u0012\u00020\"\u0018\u00010!j\n\u0012\u0004\u0012\u00020\"\u0018\u0001`#HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010_\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010`\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010.J\u0010\u0010a\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010.J\u0011\u0010b\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0010HÆ\u0003J¾\u0002\u0010d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u001f\u001a\u00020\n2\u001c\b\u0002\u0010 \u001a\u0016\u0012\u0004\u0012\u00020\"\u0018\u00010!j\n\u0012\u0004\u0012\u00020\"\u0018\u0001`#HÆ\u0001¢\u0006\u0002\u0010eJ\u0013\u0010f\u001a\u00020\n2\b\u0010g\u001a\u0004\u0018\u00010hHÖ\u0003J\t\u0010i\u001a\u00020\bHÖ\u0001J\t\u0010j\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010&R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010&R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010,\u001a\u0004\b*\u0010+R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010/\u001a\u0004\b-\u0010.R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010/\u001a\u0004\b0\u0010.R\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0019\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b3\u00102R\u001a\u0010\u001f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u00104\"\u0004\b5\u00106R.\u0010 \u001a\u0016\u0012\u0004\u0012\u00020\"\u0018\u00010!j\n\u0012\u0004\u0012\u00020\"\u0018\u0001`#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010&R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\n\n\u0002\u0010@\u001a\u0004\b>\u0010?R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bA\u0010&R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010,\u001a\u0004\bB\u0010+R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bC\u0010&R\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\n\n\u0002\u0010F\u001a\u0004\bD\u0010ER\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bG\u0010&R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bH\u0010&R\u0015\u0010\u001d\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010,\u001a\u0004\bI\u0010+R\u0015\u0010\u001e\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010,\u001a\u0004\bJ\u0010+R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\bK\u0010L¨\u0006m"}, d2 = {"Lcom/aliexpress/component/photopickerv2/bean/product/Product;", "Ljava/io/Serializable;", "comment", InitSecurityBridge.BLANK_STRING, "cpsLink", "displayPrice", "fansPromotionDisplayPrice", "feedBack", InitSecurityBridge.BLANK_STRING, "followedByMe", InitSecurityBridge.BLANK_STRING, "hasBuy", "imageDetails", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/component/photopickerv2/bean/product/Product$Pic;", "videoVo", "Lcom/aliexpress/component/photopickerv2/bean/product/Product$Video;", "imageURLs", "mainPic", "maxCurrency", "maxPrice", InitSecurityBridge.BLANK_STRING, "mobileDisplayPrice", "orderCount", "originDisplayPrice", "productId", InitSecurityBridge.BLANK_STRING, "productName", "productUrl", "sales", INoCaptchaComponent.status, "isExpand", "itemsList", "Ljava/util/ArrayList;", "Lcom/aliexpress/component/photopickerv2/bean/ImageItem;", "Lkotlin/collections/ArrayList;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Lcom/aliexpress/component/photopickerv2/bean/product/Product$Video;Ljava/util/List;Lcom/aliexpress/component/photopickerv2/bean/product/Product$Pic;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;ZLjava/util/ArrayList;)V", "getComment", "()Ljava/lang/String;", "getCpsLink", "getDisplayPrice", "getFansPromotionDisplayPrice", "getFeedBack", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFollowedByMe", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getHasBuy", "getImageDetails", "()Ljava/util/List;", "getImageURLs", "()Z", "setExpand", "(Z)V", "getItemsList", "()Ljava/util/ArrayList;", "setItemsList", "(Ljava/util/ArrayList;)V", "getMainPic", "()Lcom/aliexpress/component/photopickerv2/bean/product/Product$Pic;", "getMaxCurrency", "getMaxPrice", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getMobileDisplayPrice", "getOrderCount", "getOriginDisplayPrice", "getProductId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getProductName", "getProductUrl", "getSales", "getStatus", "getVideoVo", "()Lcom/aliexpress/component/photopickerv2/bean/product/Product$Video;", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Lcom/aliexpress/component/photopickerv2/bean/product/Product$Video;Ljava/util/List;Lcom/aliexpress/component/photopickerv2/bean/product/Product$Pic;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;ZLjava/util/ArrayList;)Lcom/aliexpress/component/photopickerv2/bean/product/Product;", "equals", CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "hashCode", "toString", "Pic", "Video", "photo_picker_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class Product implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private final String comment;

    @Nullable
    private final String cpsLink;

    @Nullable
    private final String displayPrice;

    @Nullable
    private final String fansPromotionDisplayPrice;

    @Nullable
    private final Integer feedBack;

    @Nullable
    private final Boolean followedByMe;

    @Nullable
    private final Boolean hasBuy;

    @Nullable
    private final List<Pic> imageDetails;

    @Nullable
    private final List<String> imageURLs;
    private boolean isExpand;

    @Nullable
    private ArrayList<ImageItem> itemsList;

    @Nullable
    private final Pic mainPic;

    @Nullable
    private final String maxCurrency;

    @Nullable
    private final Double maxPrice;

    @Nullable
    private final String mobileDisplayPrice;

    @Nullable
    private final Integer orderCount;

    @Nullable
    private final String originDisplayPrice;

    @Nullable
    private final Long productId;

    @Nullable
    private final String productName;

    @Nullable
    private final String productUrl;

    @Nullable
    private final Integer sales;

    @Nullable
    private final Integer status;

    @Nullable
    private final Video videoVo;

    @Keep
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J2\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\r\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/aliexpress/component/photopickerv2/bean/product/Product$Pic;", InitSecurityBridge.BLANK_STRING, "picWidth", InitSecurityBridge.BLANK_STRING, "picHeight", "picUrl", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "getPicHeight", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPicUrl", "()Ljava/lang/String;", "getPicWidth", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lcom/aliexpress/component/photopickerv2/bean/product/Product$Pic;", "equals", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, "hashCode", "toString", "photo_picker_release"}, k = 1, mv = {1, 1, 15})
    public static final /* data */ class Pic {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private final Integer picHeight;

        @Nullable
        private final String picUrl;

        @Nullable
        private final Integer picWidth;

        public Pic() {
            this(null, null, null, 7, null);
        }

        @NotNull
        public static /* synthetic */ Pic copy$default(Pic pic, Integer num, Integer num2, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                num = pic.picWidth;
            }
            if ((i & 2) != 0) {
                num2 = pic.picHeight;
            }
            if ((i & 4) != 0) {
                str = pic.picUrl;
            }
            return pic.copy(num, num2, str);
        }

        @Nullable
        public final Integer component1() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1477688493") ? (Integer) iSurgeon.surgeon$dispatch("1477688493", new Object[]{this}) : this.picWidth;
        }

        @Nullable
        public final Integer component2() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-560367796") ? (Integer) iSurgeon.surgeon$dispatch("-560367796", new Object[]{this}) : this.picHeight;
        }

        @Nullable
        public final String component3() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2122516132") ? (String) iSurgeon.surgeon$dispatch("-2122516132", new Object[]{this}) : this.picUrl;
        }

        @NotNull
        public final Pic copy(@Nullable Integer picWidth, @Nullable Integer picHeight, @Nullable String picUrl) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "42875446") ? (Pic) iSurgeon.surgeon$dispatch("42875446", new Object[]{this, picWidth, picHeight, picUrl}) : new Pic(picWidth, picHeight, picUrl);
        }

        public boolean equals(@Nullable Object other) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "882080731")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("882080731", new Object[]{this, other})).booleanValue();
            }
            if (this != other) {
                if (other instanceof Pic) {
                    Pic pic = (Pic) other;
                    if (!i.a(this.picWidth, pic.picWidth) || !i.a(this.picHeight, pic.picHeight) || !i.a(this.picUrl, pic.picUrl)) {
                    }
                }
                return false;
            }
            return true;
        }

        @Nullable
        public final Integer getPicHeight() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2065320966") ? (Integer) iSurgeon.surgeon$dispatch("2065320966", new Object[]{this}) : this.picHeight;
        }

        @Nullable
        public final String getPicUrl() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1126903381") ? (String) iSurgeon.surgeon$dispatch("-1126903381", new Object[]{this}) : this.picUrl;
        }

        @Nullable
        public final Integer getPicWidth() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "870619077") ? (Integer) iSurgeon.surgeon$dispatch("870619077", new Object[]{this}) : this.picWidth;
        }

        public int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "286295442")) {
                return ((Integer) iSurgeon.surgeon$dispatch("286295442", new Object[]{this})).intValue();
            }
            Integer num = this.picWidth;
            int iHashCode = (num != null ? num.hashCode() : 0) * 31;
            Integer num2 = this.picHeight;
            int iHashCode2 = (iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31;
            String str = this.picUrl;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1608592206")) {
                return (String) iSurgeon.surgeon$dispatch("-1608592206", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("Pic(picWidth=");
            sb.append(this.picWidth);
            sb.append(", picHeight=");
            sb.append(this.picHeight);
            sb.append(", picUrl=");
            return a0.b(sb, this.picUrl, ")");
        }

        public Pic(@Nullable Integer num, @Nullable Integer num2, @Nullable String str) {
            this.picWidth = num;
            this.picHeight = num2;
            this.picUrl = str;
        }

        public /* synthetic */ Pic(Integer num, Integer num2, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : str);
        }
    }

    @Keep
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0011JP\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\tHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0015\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0014\u0010\u0011¨\u0006!"}, d2 = {"Lcom/aliexpress/component/photopickerv2/bean/product/Product$Video;", InitSecurityBridge.BLANK_STRING, "normalPlayUrl", InitSecurityBridge.BLANK_STRING, "coverUrl", "duration", InitSecurityBridge.BLANK_STRING, "aspectRatioArray", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "uploadVideoId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;Ljava/lang/Long;)V", "getAspectRatioArray", "()Ljava/util/List;", "getCoverUrl", "()Ljava/lang/String;", "getDuration", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getNormalPlayUrl", "getUploadVideoId", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;Ljava/lang/Long;)Lcom/aliexpress/component/photopickerv2/bean/product/Product$Video;", "equals", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, "hashCode", "toString", "photo_picker_release"}, k = 1, mv = {1, 1, 15})
    public static final /* data */ class Video {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private final List<Integer> aspectRatioArray;

        @Nullable
        private final String coverUrl;

        @Nullable
        private final Long duration;

        @Nullable
        private final String normalPlayUrl;

        @Nullable
        private final Long uploadVideoId;

        public Video() {
            this(null, null, null, null, null, 31, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public static /* synthetic */ Video copy$default(Video video, String str, String str2, Long l, List list, Long l2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = video.normalPlayUrl;
            }
            if ((i & 2) != 0) {
                str2 = video.coverUrl;
            }
            if ((i & 4) != 0) {
                l = video.duration;
            }
            if ((i & 8) != 0) {
                list = video.aspectRatioArray;
            }
            if ((i & 16) != 0) {
                l2 = video.uploadVideoId;
            }
            Long l3 = l2;
            Long l4 = l;
            return video.copy(str, str2, l4, list, l3);
        }

        @Nullable
        public final String component1() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1953473205") ? (String) iSurgeon.surgeon$dispatch("-1953473205", new Object[]{this}) : this.normalPlayUrl;
        }

        @Nullable
        public final String component2() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1742122292") ? (String) iSurgeon.surgeon$dispatch("-1742122292", new Object[]{this}) : this.coverUrl;
        }

        @Nullable
        public final Long component3() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-222735358") ? (Long) iSurgeon.surgeon$dispatch("-222735358", new Object[]{this}) : this.duration;
        }

        @Nullable
        public final List<Integer> component4() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1495502581") ? (List) iSurgeon.surgeon$dispatch("1495502581", new Object[]{this}) : this.aspectRatioArray;
        }

        @Nullable
        public final Long component5() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1911679100") ? (Long) iSurgeon.surgeon$dispatch("-1911679100", new Object[]{this}) : this.uploadVideoId;
        }

        @NotNull
        public final Video copy(@Nullable String normalPlayUrl, @Nullable String coverUrl, @Nullable Long duration, @Nullable List<Integer> aspectRatioArray, @Nullable Long uploadVideoId) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1738713235") ? (Video) iSurgeon.surgeon$dispatch("-1738713235", new Object[]{this, normalPlayUrl, coverUrl, duration, aspectRatioArray, uploadVideoId}) : new Video(normalPlayUrl, coverUrl, duration, aspectRatioArray, uploadVideoId);
        }

        public boolean equals(@Nullable Object other) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1095039626")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1095039626", new Object[]{this, other})).booleanValue();
            }
            if (this != other) {
                if (other instanceof Video) {
                    Video video = (Video) other;
                    if (!i.a(this.normalPlayUrl, video.normalPlayUrl) || !i.a(this.coverUrl, video.coverUrl) || !i.a(this.duration, video.duration) || !i.a(this.aspectRatioArray, video.aspectRatioArray) || !i.a(this.uploadVideoId, video.uploadVideoId)) {
                    }
                }
                return false;
            }
            return true;
        }

        @Nullable
        public final List<Integer> getAspectRatioArray() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "883994114") ? (List) iSurgeon.surgeon$dispatch("883994114", new Object[]{this}) : this.aspectRatioArray;
        }

        @Nullable
        public final String getCoverUrl() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-388509363") ? (String) iSurgeon.surgeon$dispatch("-388509363", new Object[]{this}) : this.coverUrl;
        }

        @Nullable
        public final Long getDuration() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "272204126") ? (Long) iSurgeon.surgeon$dispatch("272204126", new Object[]{this}) : this.duration;
        }

        @Nullable
        public final String getNormalPlayUrl() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "512658293") ? (String) iSurgeon.surgeon$dispatch("512658293", new Object[]{this}) : this.normalPlayUrl;
        }

        @Nullable
        public final Long getUploadVideoId() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2045221397") ? (Long) iSurgeon.surgeon$dispatch("-2045221397", new Object[]{this}) : this.uploadVideoId;
        }

        public int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1902427583")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1902427583", new Object[]{this})).intValue();
            }
            String str = this.normalPlayUrl;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.coverUrl;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            Long l = this.duration;
            int iHashCode3 = (iHashCode2 + (l != null ? l.hashCode() : 0)) * 31;
            List<Integer> list = this.aspectRatioArray;
            int iHashCode4 = (iHashCode3 + (list != null ? list.hashCode() : 0)) * 31;
            Long l2 = this.uploadVideoId;
            return iHashCode4 + (l2 != null ? l2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "698166243")) {
                return (String) iSurgeon.surgeon$dispatch("698166243", new Object[]{this});
            }
            return "Video(normalPlayUrl=" + this.normalPlayUrl + ", coverUrl=" + this.coverUrl + ", duration=" + this.duration + ", aspectRatioArray=" + this.aspectRatioArray + ", uploadVideoId=" + this.uploadVideoId + ")";
        }

        public Video(@Nullable String str, @Nullable String str2, @Nullable Long l, @Nullable List<Integer> list, @Nullable Long l2) {
            this.normalPlayUrl = str;
            this.coverUrl = str2;
            this.duration = l;
            this.aspectRatioArray = list;
            this.uploadVideoId = l2;
        }

        public /* synthetic */ Video(String str, String str2, Long l, List list, Long l2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : l, (i & 8) != 0 ? null : list, (i & 16) != 0 ? null : l2);
        }
    }

    public Product() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 8388607, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static /* synthetic */ Product copy$default(Product product, String str, String str2, String str3, String str4, Integer num, Boolean bool, Boolean bool2, List list, Video video, List list2, Pic pic, String str5, Double d, String str6, Integer num2, String str7, Long l, String str8, String str9, Integer num3, Integer num4, boolean z, ArrayList arrayList, int i, Object obj) {
        ArrayList arrayList2;
        boolean z2;
        String str10 = (i & 1) != 0 ? product.comment : str;
        String str11 = (i & 2) != 0 ? product.cpsLink : str2;
        String str12 = (i & 4) != 0 ? product.displayPrice : str3;
        String str13 = (i & 8) != 0 ? product.fansPromotionDisplayPrice : str4;
        Integer num5 = (i & 16) != 0 ? product.feedBack : num;
        Boolean bool3 = (i & 32) != 0 ? product.followedByMe : bool;
        Boolean bool4 = (i & 64) != 0 ? product.hasBuy : bool2;
        List list3 = (i & 128) != 0 ? product.imageDetails : list;
        Video video2 = (i & 256) != 0 ? product.videoVo : video;
        List list4 = (i & 512) != 0 ? product.imageURLs : list2;
        Pic pic2 = (i & 1024) != 0 ? product.mainPic : pic;
        String str14 = (i & 2048) != 0 ? product.maxCurrency : str5;
        Double d2 = (i & 4096) != 0 ? product.maxPrice : d;
        String str15 = (i & 8192) != 0 ? product.mobileDisplayPrice : str6;
        String str16 = str10;
        Integer num6 = (i & 16384) != 0 ? product.orderCount : num2;
        String str17 = (i & 32768) != 0 ? product.originDisplayPrice : str7;
        Long l2 = (i & 65536) != 0 ? product.productId : l;
        String str18 = (i & 131072) != 0 ? product.productName : str8;
        String str19 = (i & 262144) != 0 ? product.productUrl : str9;
        Integer num7 = (i & 524288) != 0 ? product.sales : num3;
        Integer num8 = (i & 1048576) != 0 ? product.status : num4;
        boolean z3 = (i & 2097152) != 0 ? product.isExpand : z;
        if ((i & 4194304) != 0) {
            z2 = z3;
            arrayList2 = product.itemsList;
        } else {
            arrayList2 = arrayList;
            z2 = z3;
        }
        return product.copy(str16, str11, str12, str13, num5, bool3, bool4, list3, video2, list4, pic2, str14, d2, str15, num6, str17, l2, str18, str19, num7, num8, z2, arrayList2);
    }

    @Nullable
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "139473300") ? (String) iSurgeon.surgeon$dispatch("139473300", new Object[]{this}) : this.comment;
    }

    @Nullable
    public final List<String> component10() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1310730887") ? (List) iSurgeon.surgeon$dispatch("-1310730887", new Object[]{this}) : this.imageURLs;
    }

    @Nullable
    public final Pic component11() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2119908940") ? (Pic) iSurgeon.surgeon$dispatch("-2119908940", new Object[]{this}) : this.mainPic;
    }

    @Nullable
    public final String component12() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-447619500") ? (String) iSurgeon.surgeon$dispatch("-447619500", new Object[]{this}) : this.maxCurrency;
    }

    @Nullable
    public final Double component13() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-804507627") ? (Double) iSurgeon.surgeon$dispatch("-804507627", new Object[]{this}) : this.maxPrice;
    }

    @Nullable
    public final String component14() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-24917674") ? (String) iSurgeon.surgeon$dispatch("-24917674", new Object[]{this}) : this.mobileDisplayPrice;
    }

    @Nullable
    public final Integer component15() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "259529680") ? (Integer) iSurgeon.surgeon$dispatch("259529680", new Object[]{this}) : this.orderCount;
    }

    @Nullable
    public final String component16() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "397784152") ? (String) iSurgeon.surgeon$dispatch("397784152", new Object[]{this}) : this.originDisplayPrice;
    }

    @Nullable
    public final Long component17() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1194809202") ? (Long) iSurgeon.surgeon$dispatch("-1194809202", new Object[]{this}) : this.productId;
    }

    @Nullable
    public final String component18() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "820485978") ? (String) iSurgeon.surgeon$dispatch("820485978", new Object[]{this}) : this.productName;
    }

    @Nullable
    public final String component19() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1031836891") ? (String) iSurgeon.surgeon$dispatch("1031836891", new Object[]{this}) : this.productUrl;
    }

    @Nullable
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "350824213") ? (String) iSurgeon.surgeon$dispatch("350824213", new Object[]{this}) : this.cpsLink;
    }

    @Nullable
    public final Integer component20() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1190326282") ? (Integer) iSurgeon.surgeon$dispatch("-1190326282", new Object[]{this}) : this.sales;
    }

    @Nullable
    public final Integer component21() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1066584725") ? (Integer) iSurgeon.surgeon$dispatch("1066584725", new Object[]{this}) : this.status;
    }

    public final boolean component22() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1224130735") ? ((Boolean) iSurgeon.surgeon$dispatch("-1224130735", new Object[]{this})).booleanValue() : this.isExpand;
    }

    @Nullable
    public final ArrayList<ImageItem> component23() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "820119942") ? (ArrayList) iSurgeon.surgeon$dispatch("820119942", new Object[]{this}) : this.itemsList;
    }

    @Nullable
    public final String component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "562175126") ? (String) iSurgeon.surgeon$dispatch("562175126", new Object[]{this}) : this.displayPrice;
    }

    @Nullable
    public final String component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "773526039") ? (String) iSurgeon.surgeon$dispatch("773526039", new Object[]{this}) : this.fansPromotionDisplayPrice;
    }

    @Nullable
    public final Integer component5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-758518993") ? (Integer) iSurgeon.surgeon$dispatch("-758518993", new Object[]{this}) : this.feedBack;
    }

    @Nullable
    public final Boolean component6() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1360586716") ? (Boolean) iSurgeon.surgeon$dispatch("-1360586716", new Object[]{this}) : this.followedByMe;
    }

    @Nullable
    public final Boolean component7() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "896324291") ? (Boolean) iSurgeon.surgeon$dispatch("896324291", new Object[]{this}) : this.hasBuy;
    }

    @Nullable
    public final List<Pic> component8() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1708615810") ? (List) iSurgeon.surgeon$dispatch("1708615810", new Object[]{this}) : this.imageDetails;
    }

    @Nullable
    public final Video component9() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "295981690") ? (Video) iSurgeon.surgeon$dispatch("295981690", new Object[]{this}) : this.videoVo;
    }

    @NotNull
    public final Product copy(@Nullable String comment, @Nullable String cpsLink, @Nullable String displayPrice, @Nullable String fansPromotionDisplayPrice, @Nullable Integer feedBack, @Nullable Boolean followedByMe, @Nullable Boolean hasBuy, @Nullable List<Pic> imageDetails, @Nullable Video videoVo, @Nullable List<String> imageURLs, @Nullable Pic mainPic, @Nullable String maxCurrency, @Nullable Double maxPrice, @Nullable String mobileDisplayPrice, @Nullable Integer orderCount, @Nullable String originDisplayPrice, @Nullable Long productId, @Nullable String productName, @Nullable String productUrl, @Nullable Integer sales, @Nullable Integer status, boolean isExpand, @Nullable ArrayList<ImageItem> itemsList) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-723011804") ? (Product) iSurgeon.surgeon$dispatch("-723011804", new Object[]{this, comment, cpsLink, displayPrice, fansPromotionDisplayPrice, feedBack, followedByMe, hasBuy, imageDetails, videoVo, imageURLs, mainPic, maxCurrency, maxPrice, mobileDisplayPrice, orderCount, originDisplayPrice, productId, productName, productUrl, sales, status, Boolean.valueOf(isExpand), itemsList}) : new Product(comment, cpsLink, displayPrice, fansPromotionDisplayPrice, feedBack, followedByMe, hasBuy, imageDetails, videoVo, imageURLs, mainPic, maxCurrency, maxPrice, mobileDisplayPrice, orderCount, originDisplayPrice, productId, productName, productUrl, sales, status, isExpand, itemsList);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-590236959")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-590236959", new Object[]{this, other})).booleanValue();
        }
        if (this != other) {
            if (other instanceof Product) {
                Product product = (Product) other;
                if (!i.a(this.comment, product.comment) || !i.a(this.cpsLink, product.cpsLink) || !i.a(this.displayPrice, product.displayPrice) || !i.a(this.fansPromotionDisplayPrice, product.fansPromotionDisplayPrice) || !i.a(this.feedBack, product.feedBack) || !i.a(this.followedByMe, product.followedByMe) || !i.a(this.hasBuy, product.hasBuy) || !i.a(this.imageDetails, product.imageDetails) || !i.a(this.videoVo, product.videoVo) || !i.a(this.imageURLs, product.imageURLs) || !i.a(this.mainPic, product.mainPic) || !i.a(this.maxCurrency, product.maxCurrency) || !i.a(this.maxPrice, product.maxPrice) || !i.a(this.mobileDisplayPrice, product.mobileDisplayPrice) || !i.a(this.orderCount, product.orderCount) || !i.a(this.originDisplayPrice, product.originDisplayPrice) || !i.a(this.productId, product.productId) || !i.a(this.productName, product.productName) || !i.a(this.productUrl, product.productUrl) || !i.a(this.sales, product.sales) || !i.a(this.status, product.status) || this.isExpand != product.isExpand || !i.a(this.itemsList, product.itemsList)) {
                }
            }
            return false;
        }
        return true;
    }

    @Nullable
    public final String getComment() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-715203479") ? (String) iSurgeon.surgeon$dispatch("-715203479", new Object[]{this}) : this.comment;
    }

    @Nullable
    public final String getCpsLink() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "730617418") ? (String) iSurgeon.surgeon$dispatch("730617418", new Object[]{this}) : this.cpsLink;
    }

    @Nullable
    public final String getDisplayPrice() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1460926573") ? (String) iSurgeon.surgeon$dispatch("-1460926573", new Object[]{this}) : this.displayPrice;
    }

    @Nullable
    public final String getFansPromotionDisplayPrice() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1482960596") ? (String) iSurgeon.surgeon$dispatch("1482960596", new Object[]{this}) : this.fansPromotionDisplayPrice;
    }

    @Nullable
    public final Integer getFeedBack() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1604600106") ? (Integer) iSurgeon.surgeon$dispatch("-1604600106", new Object[]{this}) : this.feedBack;
    }

    @Nullable
    public final Boolean getFollowedByMe() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2009268974") ? (Boolean) iSurgeon.surgeon$dispatch("-2009268974", new Object[]{this}) : this.followedByMe;
    }

    @Nullable
    public final Boolean getHasBuy() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-212707995") ? (Boolean) iSurgeon.surgeon$dispatch("-212707995", new Object[]{this}) : this.hasBuy;
    }

    @Nullable
    public final List<Pic> getImageDetails() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2132392122") ? (List) iSurgeon.surgeon$dispatch("2132392122", new Object[]{this}) : this.imageDetails;
    }

    @Nullable
    public final List<String> getImageURLs() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1657631984") ? (List) iSurgeon.surgeon$dispatch("-1657631984", new Object[]{this}) : this.imageURLs;
    }

    @Nullable
    public final ArrayList<ImageItem> getItemsList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-304654798") ? (ArrayList) iSurgeon.surgeon$dispatch("-304654798", new Object[]{this}) : this.itemsList;
    }

    @Nullable
    public final Pic getMainPic() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-902315156") ? (Pic) iSurgeon.surgeon$dispatch("-902315156", new Object[]{this}) : this.mainPic;
    }

    @Nullable
    public final String getMaxCurrency() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2064870113") ? (String) iSurgeon.surgeon$dispatch("-2064870113", new Object[]{this}) : this.maxCurrency;
    }

    @Nullable
    public final Double getMaxPrice() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-444143119") ? (Double) iSurgeon.surgeon$dispatch("-444143119", new Object[]{this}) : this.maxPrice;
    }

    @Nullable
    public final String getMobileDisplayPrice() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1070786667") ? (String) iSurgeon.surgeon$dispatch("-1070786667", new Object[]{this}) : this.mobileDisplayPrice;
    }

    @Nullable
    public final Integer getOrderCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-264262182") ? (Integer) iSurgeon.surgeon$dispatch("-264262182", new Object[]{this}) : this.orderCount;
    }

    @Nullable
    public final String getOriginDisplayPrice() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-754375143") ? (String) iSurgeon.surgeon$dispatch("-754375143", new Object[]{this}) : this.originDisplayPrice;
    }

    @Nullable
    public final Long getProductId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-866027863") ? (Long) iSurgeon.surgeon$dispatch("-866027863", new Object[]{this}) : this.productId;
    }

    @Nullable
    public final String getProductName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "797144868") ? (String) iSurgeon.surgeon$dispatch("797144868", new Object[]{this}) : this.productName;
    }

    @Nullable
    public final String getProductUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2089167276") ? (String) iSurgeon.surgeon$dispatch("2089167276", new Object[]{this}) : this.productUrl;
    }

    @Nullable
    public final Integer getSales() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "819054641") ? (Integer) iSurgeon.surgeon$dispatch("819054641", new Object[]{this}) : this.sales;
    }

    @Nullable
    public final Integer getStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-48372631") ? (Integer) iSurgeon.surgeon$dispatch("-48372631", new Object[]{this}) : this.status;
    }

    @Nullable
    public final Video getVideoVo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "663150136") ? (Video) iSurgeon.surgeon$dispatch("663150136", new Object[]{this}) : this.videoVo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1236895896")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1236895896", new Object[]{this})).intValue();
        }
        String str = this.comment;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.cpsLink;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.displayPrice;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.fansPromotionDisplayPrice;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        Integer num = this.feedBack;
        int iHashCode5 = (iHashCode4 + (num != null ? num.hashCode() : 0)) * 31;
        Boolean bool = this.followedByMe;
        int iHashCode6 = (iHashCode5 + (bool != null ? bool.hashCode() : 0)) * 31;
        Boolean bool2 = this.hasBuy;
        int iHashCode7 = (iHashCode6 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        List<Pic> list = this.imageDetails;
        int iHashCode8 = (iHashCode7 + (list != null ? list.hashCode() : 0)) * 31;
        Video video = this.videoVo;
        int iHashCode9 = (iHashCode8 + (video != null ? video.hashCode() : 0)) * 31;
        List<String> list2 = this.imageURLs;
        int iHashCode10 = (iHashCode9 + (list2 != null ? list2.hashCode() : 0)) * 31;
        Pic pic = this.mainPic;
        int iHashCode11 = (iHashCode10 + (pic != null ? pic.hashCode() : 0)) * 31;
        String str5 = this.maxCurrency;
        int iHashCode12 = (iHashCode11 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Double d = this.maxPrice;
        int iHashCode13 = (iHashCode12 + (d != null ? d.hashCode() : 0)) * 31;
        String str6 = this.mobileDisplayPrice;
        int iHashCode14 = (iHashCode13 + (str6 != null ? str6.hashCode() : 0)) * 31;
        Integer num2 = this.orderCount;
        int iHashCode15 = (iHashCode14 + (num2 != null ? num2.hashCode() : 0)) * 31;
        String str7 = this.originDisplayPrice;
        int iHashCode16 = (iHashCode15 + (str7 != null ? str7.hashCode() : 0)) * 31;
        Long l = this.productId;
        int iHashCode17 = (iHashCode16 + (l != null ? l.hashCode() : 0)) * 31;
        String str8 = this.productName;
        int iHashCode18 = (iHashCode17 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.productUrl;
        int iHashCode19 = (iHashCode18 + (str9 != null ? str9.hashCode() : 0)) * 31;
        Integer num3 = this.sales;
        int iHashCode20 = (iHashCode19 + (num3 != null ? num3.hashCode() : 0)) * 31;
        Integer num4 = this.status;
        int iHashCode21 = (iHashCode20 + (num4 != null ? num4.hashCode() : 0)) * 31;
        boolean z = this.isExpand;
        int i = (iHashCode21 + (z ? 1 : z)) * 31;
        ArrayList<ImageItem> arrayList = this.itemsList;
        return i + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final boolean isExpand() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "447747008") ? ((Boolean) iSurgeon.surgeon$dispatch("447747008", new Object[]{this})).booleanValue() : this.isExpand;
    }

    public final void setExpand(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-591511034")) {
            iSurgeon.surgeon$dispatch("-591511034", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.isExpand = z;
        }
    }

    public final void setItemsList(@Nullable ArrayList<ImageItem> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1764038342")) {
            iSurgeon.surgeon$dispatch("1764038342", new Object[]{this, arrayList});
        } else {
            this.itemsList = arrayList;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-5800340")) {
            return (String) iSurgeon.surgeon$dispatch("-5800340", new Object[]{this});
        }
        return "Product(comment=" + this.comment + ", cpsLink=" + this.cpsLink + ", displayPrice=" + this.displayPrice + ", fansPromotionDisplayPrice=" + this.fansPromotionDisplayPrice + ", feedBack=" + this.feedBack + ", followedByMe=" + this.followedByMe + ", hasBuy=" + this.hasBuy + ", imageDetails=" + this.imageDetails + ", videoVo=" + this.videoVo + ", imageURLs=" + this.imageURLs + ", mainPic=" + this.mainPic + ", maxCurrency=" + this.maxCurrency + ", maxPrice=" + this.maxPrice + ", mobileDisplayPrice=" + this.mobileDisplayPrice + ", orderCount=" + this.orderCount + ", originDisplayPrice=" + this.originDisplayPrice + ", productId=" + this.productId + ", productName=" + this.productName + ", productUrl=" + this.productUrl + ", sales=" + this.sales + ", status=" + this.status + ", isExpand=" + this.isExpand + ", itemsList=" + this.itemsList + ")";
    }

    public Product(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Integer num, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable List<Pic> list, @Nullable Video video, @Nullable List<String> list2, @Nullable Pic pic, @Nullable String str5, @Nullable Double d, @Nullable String str6, @Nullable Integer num2, @Nullable String str7, @Nullable Long l, @Nullable String str8, @Nullable String str9, @Nullable Integer num3, @Nullable Integer num4, boolean z, @Nullable ArrayList<ImageItem> arrayList) {
        this.comment = str;
        this.cpsLink = str2;
        this.displayPrice = str3;
        this.fansPromotionDisplayPrice = str4;
        this.feedBack = num;
        this.followedByMe = bool;
        this.hasBuy = bool2;
        this.imageDetails = list;
        this.videoVo = video;
        this.imageURLs = list2;
        this.mainPic = pic;
        this.maxCurrency = str5;
        this.maxPrice = d;
        this.mobileDisplayPrice = str6;
        this.orderCount = num2;
        this.originDisplayPrice = str7;
        this.productId = l;
        this.productName = str8;
        this.productUrl = str9;
        this.sales = num3;
        this.status = num4;
        this.isExpand = z;
        this.itemsList = arrayList;
    }

    public /* synthetic */ Product(String str, String str2, String str3, String str4, Integer num, Boolean bool, Boolean bool2, List list, Video video, List list2, Pic pic, String str5, Double d, String str6, Integer num2, String str7, Long l, String str8, String str9, Integer num3, Integer num4, boolean z, ArrayList arrayList, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : num, (i & 32) != 0 ? null : bool, (i & 64) != 0 ? null : bool2, (i & 128) != 0 ? null : list, (i & 256) != 0 ? null : video, (i & 512) != 0 ? null : list2, (i & 1024) != 0 ? null : pic, (i & 2048) != 0 ? null : str5, (i & 4096) != 0 ? null : d, (i & 8192) != 0 ? null : str6, (i & 16384) != 0 ? null : num2, (i & 32768) != 0 ? null : str7, (i & 65536) != 0 ? null : l, (i & 131072) != 0 ? null : str8, (i & 262144) != 0 ? null : str9, (i & 524288) != 0 ? null : num3, (i & 1048576) != 0 ? null : num4, (i & 2097152) != 0 ? false : z, (i & 4194304) != 0 ? null : arrayList);
    }
}
