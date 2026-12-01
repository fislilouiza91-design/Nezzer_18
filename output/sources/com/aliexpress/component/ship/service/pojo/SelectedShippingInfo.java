package com.aliexpress.component.ship.service.pojo;

import android.taobao.windvane.webview.c;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.taobao.zcache.global.ZCacheGlobal;
import com.uc.webview.export.extension.SettingKeys;
import com.uc.webview.export.extension.UCCore;
import java.io.Serializable;
import java.util.Map;
import kg0.a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\bT\b\u0086\b\u0018\u00002\u00020\u0001B\u008f\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\u0018\b\u0002\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001c¢\u0006\u0002\u0010\u001fJ\u000b\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0019\u0010X\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0013HÆ\u0003J\u0010\u0010Y\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010!J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010]\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010!J\u0010\u0010^\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010!J\u000b\u0010_\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u001cHÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u001cHÆ\u0003J\u0010\u0010c\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010!J\u000b\u0010d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010f\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010>J\t\u0010g\u001a\u00020\u0006HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010\u0003HÆ\u0003J¢\u0002\u0010j\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0018\b\u0002\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001cHÆ\u0001¢\u0006\u0002\u0010kJ\u0013\u0010l\u001a\u00020\u00062\b\u0010m\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010n\u001a\u00020\u000bHÖ\u0001J\t\u0010o\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010$\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010$\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#R*\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00100\"\u0004\b4\u00102R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00100\"\u0004\b6\u00102R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00100\"\u0004\b8\u00102R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010$\u001a\u0004\b9\u0010!R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u00100R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010,\"\u0004\b<\u0010.R\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010A\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u00100\"\u0004\bC\u00102R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bD\u00100R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u00100\"\u0004\bF\u00102R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u00100\"\u0004\bH\u00102R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bI\u00100R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010KR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u00100\"\u0004\bM\u00102R\u0011\u0010\f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\bN\u0010OR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u00100\"\u0004\bQ\u00102R\u001e\u0010\u0019\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010$\u001a\u0004\bR\u0010!\"\u0004\bS\u0010#¨\u0006p"}, d2 = {"Lcom/aliexpress/component/ship/service/pojo/SelectedShippingInfo;", "Ljava/io/Serializable;", "selectedShippingCode", "", "shippingFromCountryCode", "freeShipping", "", "freightCommitDay", "shippingItemsJsonArr", "Lcom/alibaba/fastjson/JSONArray;", "overSeaStock", "", "unreachable", "displayAmount", "displayCurrency", "formattedAmount", "utParams", "solutionBusinessType", "bizDataMap", "", "", "allowArouseLayer", a.PARA_FROM_PROMOTION_ID, "serviceDetails", "shippingFeeText", "xdays", "allowBuyNowArouseLayer", "logisticsDiscount", "Lcom/alibaba/fastjson/JSONObject;", "discountExt", "deliveryExtraInfo", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lcom/alibaba/fastjson/JSONArray;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/alibaba/fastjson/JSONObject;Ljava/lang/String;Lcom/alibaba/fastjson/JSONObject;)V", "getAllowArouseLayer", "()Ljava/lang/Boolean;", "setAllowArouseLayer", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getAllowBuyNowArouseLayer", "setAllowBuyNowArouseLayer", "getBizDataMap", "()Ljava/util/Map;", "setBizDataMap", "(Ljava/util/Map;)V", "getDeliveryExtraInfo", "()Lcom/alibaba/fastjson/JSONObject;", "setDeliveryExtraInfo", "(Lcom/alibaba/fastjson/JSONObject;)V", "getDiscountExt", "()Ljava/lang/String;", "setDiscountExt", "(Ljava/lang/String;)V", "getDisplayAmount", "setDisplayAmount", "getDisplayCurrency", "setDisplayCurrency", "getFormattedAmount", "setFormattedAmount", "getFreeShipping", "getFreightCommitDay", "getLogisticsDiscount", "setLogisticsDiscount", "getOverSeaStock", "()Ljava/lang/Integer;", "setOverSeaStock", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getPromotionId", "setPromotionId", "getSelectedShippingCode", "getServiceDetails", "setServiceDetails", "getShippingFeeText", "setShippingFeeText", "getShippingFromCountryCode", "getShippingItemsJsonArr", "()Lcom/alibaba/fastjson/JSONArray;", "getSolutionBusinessType", "setSolutionBusinessType", "getUnreachable", "()Z", "getUtParams", "setUtParams", "getXdays", "setXdays", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lcom/alibaba/fastjson/JSONArray;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/alibaba/fastjson/JSONObject;Ljava/lang/String;Lcom/alibaba/fastjson/JSONObject;)Lcom/aliexpress/component/ship/service/pojo/SelectedShippingInfo;", "equals", CyPrCtPickerV2ResultParams.TYPE_OTHER, "hashCode", "toString", "component-ship_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class SelectedShippingInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private Boolean allowArouseLayer;

    @Nullable
    private Boolean allowBuyNowArouseLayer;

    @Nullable
    private Map<String, ? extends Object> bizDataMap;

    @Nullable
    private JSONObject deliveryExtraInfo;

    @Nullable
    private String discountExt;

    @Nullable
    private String displayAmount;

    @Nullable
    private String displayCurrency;

    @Nullable
    private String formattedAmount;

    @Nullable
    private final Boolean freeShipping;

    @Nullable
    private final String freightCommitDay;

    @Nullable
    private JSONObject logisticsDiscount;

    @Nullable
    private Integer overSeaStock;

    @Nullable
    private String promotionId;

    @Nullable
    private final String selectedShippingCode;

    @Nullable
    private String serviceDetails;

    @Nullable
    private String shippingFeeText;

    @Nullable
    private final String shippingFromCountryCode;

    @Nullable
    private final JSONArray shippingItemsJsonArr;

    @Nullable
    private String solutionBusinessType;
    private final boolean unreachable;

    @Nullable
    private String utParams;

    @Nullable
    private Boolean xdays;

    public SelectedShippingInfo(@Nullable String str, @Nullable String str2, @Nullable Boolean bool, @Nullable String str3, @Nullable JSONArray jSONArray, @Nullable Integer num, boolean z12, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable Map<String, ? extends Object> map, @Nullable Boolean bool2, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable Boolean bool3, @Nullable Boolean bool4, @Nullable JSONObject jSONObject, @Nullable String str12, @Nullable JSONObject jSONObject2) {
        this.selectedShippingCode = str;
        this.shippingFromCountryCode = str2;
        this.freeShipping = bool;
        this.freightCommitDay = str3;
        this.shippingItemsJsonArr = jSONArray;
        this.overSeaStock = num;
        this.unreachable = z12;
        this.displayAmount = str4;
        this.displayCurrency = str5;
        this.formattedAmount = str6;
        this.utParams = str7;
        this.solutionBusinessType = str8;
        this.bizDataMap = map;
        this.allowArouseLayer = bool2;
        this.promotionId = str9;
        this.serviceDetails = str10;
        this.shippingFeeText = str11;
        this.xdays = bool3;
        this.allowBuyNowArouseLayer = bool4;
        this.logisticsDiscount = jSONObject;
        this.discountExt = str12;
        this.deliveryExtraInfo = jSONObject2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SelectedShippingInfo copy$default(SelectedShippingInfo selectedShippingInfo, String str, String str2, Boolean bool, String str3, JSONArray jSONArray, Integer num, boolean z12, String str4, String str5, String str6, String str7, String str8, Map map, Boolean bool2, String str9, String str10, String str11, Boolean bool3, Boolean bool4, JSONObject jSONObject, String str12, JSONObject jSONObject2, int i12, Object obj) {
        JSONObject jSONObject3;
        String str13;
        String str14 = (i12 & 1) != 0 ? selectedShippingInfo.selectedShippingCode : str;
        String str15 = (i12 & 2) != 0 ? selectedShippingInfo.shippingFromCountryCode : str2;
        Boolean bool5 = (i12 & 4) != 0 ? selectedShippingInfo.freeShipping : bool;
        String str16 = (i12 & 8) != 0 ? selectedShippingInfo.freightCommitDay : str3;
        JSONArray jSONArray2 = (i12 & 16) != 0 ? selectedShippingInfo.shippingItemsJsonArr : jSONArray;
        Integer num2 = (i12 & 32) != 0 ? selectedShippingInfo.overSeaStock : num;
        boolean z13 = (i12 & 64) != 0 ? selectedShippingInfo.unreachable : z12;
        String str17 = (i12 & 128) != 0 ? selectedShippingInfo.displayAmount : str4;
        String str18 = (i12 & 256) != 0 ? selectedShippingInfo.displayCurrency : str5;
        String str19 = (i12 & 512) != 0 ? selectedShippingInfo.formattedAmount : str6;
        String str20 = (i12 & 1024) != 0 ? selectedShippingInfo.utParams : str7;
        String str21 = (i12 & 2048) != 0 ? selectedShippingInfo.solutionBusinessType : str8;
        Map map2 = (i12 & 4096) != 0 ? selectedShippingInfo.bizDataMap : map;
        Boolean bool6 = (i12 & 8192) != 0 ? selectedShippingInfo.allowArouseLayer : bool2;
        String str22 = str14;
        String str23 = (i12 & 16384) != 0 ? selectedShippingInfo.promotionId : str9;
        String str24 = (i12 & 32768) != 0 ? selectedShippingInfo.serviceDetails : str10;
        String str25 = (i12 & ZCacheGlobal.ZCacheFeatureDisableIncrement) != 0 ? selectedShippingInfo.shippingFeeText : str11;
        Boolean bool7 = (i12 & ZCacheGlobal.ZCacheFeatureUseOldAWPServerAPI) != 0 ? selectedShippingInfo.xdays : bool3;
        Boolean bool8 = (i12 & 262144) != 0 ? selectedShippingInfo.allowBuyNowArouseLayer : bool4;
        JSONObject jSONObject4 = (i12 & SettingKeys.CREATE_FLAG_RENDER_STRATEGY_ONLY_VALID_ONCE) != 0 ? selectedShippingInfo.logisticsDiscount : jSONObject;
        String str26 = (i12 & 1048576) != 0 ? selectedShippingInfo.discountExt : str12;
        if ((i12 & UCCore.VERIFY_POLICY_WITH_SHA1) != 0) {
            str13 = str26;
            jSONObject3 = selectedShippingInfo.deliveryExtraInfo;
        } else {
            jSONObject3 = jSONObject2;
            str13 = str26;
        }
        return selectedShippingInfo.copy(str22, str15, bool5, str16, jSONArray2, num2, z13, str17, str18, str19, str20, str21, map2, bool6, str23, str24, str25, bool7, bool8, jSONObject4, str13, jSONObject3);
    }

    @Nullable
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2014244122") ? (String) iSurgeon.surgeon$dispatch("-2014244122", new Object[]{this}) : this.selectedShippingCode;
    }

    @Nullable
    public final String component10() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1083915328") ? (String) iSurgeon.surgeon$dispatch("1083915328", new Object[]{this}) : this.formattedAmount;
    }

    @Nullable
    public final String component11() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1295266241") ? (String) iSurgeon.surgeon$dispatch("1295266241", new Object[]{this}) : this.utParams;
    }

    @Nullable
    public final String component12() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1506617154") ? (String) iSurgeon.surgeon$dispatch("1506617154", new Object[]{this}) : this.solutionBusinessType;
    }

    @Nullable
    public final Map<String, Object> component13() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "481596658") ? (Map) iSurgeon.surgeon$dispatch("481596658", new Object[]{this}) : this.bizDataMap;
    }

    @Nullable
    public final Boolean component14() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-109598631") ? (Boolean) iSurgeon.surgeon$dispatch("-109598631", new Object[]{this}) : this.allowArouseLayer;
    }

    @Nullable
    public final String component15() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2140669893") ? (String) iSurgeon.surgeon$dispatch("2140669893", new Object[]{this}) : this.promotionId;
    }

    @Nullable
    public final String component16() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1942946490") ? (String) iSurgeon.surgeon$dispatch("-1942946490", new Object[]{this}) : this.serviceDetails;
    }

    @Nullable
    public final String component17() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1731595577") ? (String) iSurgeon.surgeon$dispatch("-1731595577", new Object[]{this}) : this.shippingFeeText;
    }

    @Nullable
    public final Boolean component18() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "328110805") ? (Boolean) iSurgeon.surgeon$dispatch("328110805", new Object[]{this}) : this.xdays;
    }

    @Nullable
    public final Boolean component19() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1709945484") ? (Boolean) iSurgeon.surgeon$dispatch("-1709945484", new Object[]{this}) : this.allowBuyNowArouseLayer;
    }

    @Nullable
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1802893209") ? (String) iSurgeon.surgeon$dispatch("-1802893209", new Object[]{this}) : this.shippingFromCountryCode;
    }

    @Nullable
    public final JSONObject component20() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1239874815") ? (JSONObject) iSurgeon.surgeon$dispatch("-1239874815", new Object[]{this}) : this.logisticsDiscount;
    }

    @Nullable
    public final String component21() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-742790048") ? (String) iSurgeon.surgeon$dispatch("-742790048", new Object[]{this}) : this.discountExt;
    }

    @Nullable
    public final JSONObject component22() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1634241601") ? (JSONObject) iSurgeon.surgeon$dispatch("-1634241601", new Object[]{this}) : this.deliveryExtraInfo;
    }

    @Nullable
    public final Boolean component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1882115787") ? (Boolean) iSurgeon.surgeon$dispatch("-1882115787", new Object[]{this}) : this.freeShipping;
    }

    @Nullable
    public final String component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1380191383") ? (String) iSurgeon.surgeon$dispatch("-1380191383", new Object[]{this}) : this.freightCommitDay;
    }

    @Nullable
    public final JSONArray component5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1993065736") ? (JSONArray) iSurgeon.surgeon$dispatch("1993065736", new Object[]{this}) : this.shippingItemsJsonArr;
    }

    @Nullable
    public final Integer component6() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-842338628") ? (Integer) iSurgeon.surgeon$dispatch("-842338628", new Object[]{this}) : this.overSeaStock;
    }

    public final boolean component7() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-479137992") ? ((Boolean) iSurgeon.surgeon$dispatch("-479137992", new Object[]{this})).booleanValue() : this.unreachable;
    }

    @Nullable
    public final String component8() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-534787731") ? (String) iSurgeon.surgeon$dispatch("-534787731", new Object[]{this}) : this.displayAmount;
    }

    @Nullable
    public final String component9() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-323436818") ? (String) iSurgeon.surgeon$dispatch("-323436818", new Object[]{this}) : this.displayCurrency;
    }

    @NotNull
    public final SelectedShippingInfo copy(@Nullable String selectedShippingCode, @Nullable String shippingFromCountryCode, @Nullable Boolean freeShipping, @Nullable String freightCommitDay, @Nullable JSONArray shippingItemsJsonArr, @Nullable Integer overSeaStock, boolean unreachable, @Nullable String displayAmount, @Nullable String displayCurrency, @Nullable String formattedAmount, @Nullable String utParams, @Nullable String solutionBusinessType, @Nullable Map<String, ? extends Object> bizDataMap, @Nullable Boolean allowArouseLayer, @Nullable String promotionId, @Nullable String serviceDetails, @Nullable String shippingFeeText, @Nullable Boolean xdays, @Nullable Boolean allowBuyNowArouseLayer, @Nullable JSONObject logisticsDiscount, @Nullable String discountExt, @Nullable JSONObject deliveryExtraInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-291203112") ? (SelectedShippingInfo) iSurgeon.surgeon$dispatch("-291203112", new Object[]{this, selectedShippingCode, shippingFromCountryCode, freeShipping, freightCommitDay, shippingItemsJsonArr, overSeaStock, Boolean.valueOf(unreachable), displayAmount, displayCurrency, formattedAmount, utParams, solutionBusinessType, bizDataMap, allowArouseLayer, promotionId, serviceDetails, shippingFeeText, xdays, allowBuyNowArouseLayer, logisticsDiscount, discountExt, deliveryExtraInfo}) : new SelectedShippingInfo(selectedShippingCode, shippingFromCountryCode, freeShipping, freightCommitDay, shippingItemsJsonArr, overSeaStock, unreachable, displayAmount, displayCurrency, formattedAmount, utParams, solutionBusinessType, bizDataMap, allowArouseLayer, promotionId, serviceDetails, shippingFeeText, xdays, allowBuyNowArouseLayer, logisticsDiscount, discountExt, deliveryExtraInfo);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1413653199")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1413653199", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectedShippingInfo)) {
            return false;
        }
        SelectedShippingInfo selectedShippingInfo = (SelectedShippingInfo) other;
        return i.a(this.selectedShippingCode, selectedShippingInfo.selectedShippingCode) && i.a(this.shippingFromCountryCode, selectedShippingInfo.shippingFromCountryCode) && i.a(this.freeShipping, selectedShippingInfo.freeShipping) && i.a(this.freightCommitDay, selectedShippingInfo.freightCommitDay) && i.a(this.shippingItemsJsonArr, selectedShippingInfo.shippingItemsJsonArr) && i.a(this.overSeaStock, selectedShippingInfo.overSeaStock) && this.unreachable == selectedShippingInfo.unreachable && i.a(this.displayAmount, selectedShippingInfo.displayAmount) && i.a(this.displayCurrency, selectedShippingInfo.displayCurrency) && i.a(this.formattedAmount, selectedShippingInfo.formattedAmount) && i.a(this.utParams, selectedShippingInfo.utParams) && i.a(this.solutionBusinessType, selectedShippingInfo.solutionBusinessType) && i.a(this.bizDataMap, selectedShippingInfo.bizDataMap) && i.a(this.allowArouseLayer, selectedShippingInfo.allowArouseLayer) && i.a(this.promotionId, selectedShippingInfo.promotionId) && i.a(this.serviceDetails, selectedShippingInfo.serviceDetails) && i.a(this.shippingFeeText, selectedShippingInfo.shippingFeeText) && i.a(this.xdays, selectedShippingInfo.xdays) && i.a(this.allowBuyNowArouseLayer, selectedShippingInfo.allowBuyNowArouseLayer) && i.a(this.logisticsDiscount, selectedShippingInfo.logisticsDiscount) && i.a(this.discountExt, selectedShippingInfo.discountExt) && i.a(this.deliveryExtraInfo, selectedShippingInfo.deliveryExtraInfo);
    }

    @Nullable
    public final Boolean getAllowArouseLayer() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1009862780") ? (Boolean) iSurgeon.surgeon$dispatch("-1009862780", new Object[]{this}) : this.allowArouseLayer;
    }

    @Nullable
    public final Boolean getAllowBuyNowArouseLayer() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1990624916") ? (Boolean) iSurgeon.surgeon$dispatch("1990624916", new Object[]{this}) : this.allowBuyNowArouseLayer;
    }

    @Nullable
    public final Map<String, Object> getBizDataMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-10755812") ? (Map) iSurgeon.surgeon$dispatch("-10755812", new Object[]{this}) : this.bizDataMap;
    }

    @Nullable
    public final JSONObject getDeliveryExtraInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "596165914") ? (JSONObject) iSurgeon.surgeon$dispatch("596165914", new Object[]{this}) : this.deliveryExtraInfo;
    }

    @Nullable
    public final String getDiscountExt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2038824316") ? (String) iSurgeon.surgeon$dispatch("2038824316", new Object[]{this}) : this.discountExt;
    }

    @Nullable
    public final String getDisplayAmount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1419738838") ? (String) iSurgeon.surgeon$dispatch("1419738838", new Object[]{this}) : this.displayAmount;
    }

    @Nullable
    public final String getDisplayCurrency() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-399923377") ? (String) iSurgeon.surgeon$dispatch("-399923377", new Object[]{this}) : this.displayCurrency;
    }

    @Nullable
    public final String getFormattedAmount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "209019408") ? (String) iSurgeon.surgeon$dispatch("209019408", new Object[]{this}) : this.formattedAmount;
    }

    @Nullable
    public final Boolean getFreeShipping() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "363300873") ? (Boolean) iSurgeon.surgeon$dispatch("363300873", new Object[]{this}) : this.freeShipping;
    }

    @Nullable
    public final String getFreightCommitDay() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1239431236") ? (String) iSurgeon.surgeon$dispatch("-1239431236", new Object[]{this}) : this.freightCommitDay;
    }

    @Nullable
    public final JSONObject getLogisticsDiscount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1547366480") ? (JSONObject) iSurgeon.surgeon$dispatch("-1547366480", new Object[]{this}) : this.logisticsDiscount;
    }

    @Nullable
    public final Integer getOverSeaStock() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1716601746") ? (Integer) iSurgeon.surgeon$dispatch("1716601746", new Object[]{this}) : this.overSeaStock;
    }

    @Nullable
    public final String getPromotionId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "544109178") ? (String) iSurgeon.surgeon$dispatch("544109178", new Object[]{this}) : this.promotionId;
    }

    @Nullable
    public final String getSelectedShippingCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "276580944") ? (String) iSurgeon.surgeon$dispatch("276580944", new Object[]{this}) : this.selectedShippingCode;
    }

    @Nullable
    public final String getServiceDetails() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1134485223") ? (String) iSurgeon.surgeon$dispatch("1134485223", new Object[]{this}) : this.serviceDetails;
    }

    @Nullable
    public final String getShippingFeeText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1427237793") ? (String) iSurgeon.surgeon$dispatch("1427237793", new Object[]{this}) : this.shippingFeeText;
    }

    @Nullable
    public final String getShippingFromCountryCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-115783577") ? (String) iSurgeon.surgeon$dispatch("-115783577", new Object[]{this}) : this.shippingFromCountryCode;
    }

    @Nullable
    public final JSONArray getShippingItemsJsonArr() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-624764417") ? (JSONArray) iSurgeon.surgeon$dispatch("-624764417", new Object[]{this}) : this.shippingItemsJsonArr;
    }

    @Nullable
    public final String getSolutionBusinessType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "245969421") ? (String) iSurgeon.surgeon$dispatch("245969421", new Object[]{this}) : this.solutionBusinessType;
    }

    public final boolean getUnreachable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-405691020") ? ((Boolean) iSurgeon.surgeon$dispatch("-405691020", new Object[]{this})).booleanValue() : this.unreachable;
    }

    @Nullable
    public final String getUtParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1622629727") ? (String) iSurgeon.surgeon$dispatch("1622629727", new Object[]{this}) : this.utParams;
    }

    @Nullable
    public final Boolean getXdays() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1929134866") ? (Boolean) iSurgeon.surgeon$dispatch("1929134866", new Object[]{this}) : this.xdays;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v59 */
    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1145826170")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1145826170", new Object[]{this})).intValue();
        }
        String str = this.selectedShippingCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.shippingFromCountryCode;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.freeShipping;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.freightCommitDay;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        JSONArray jSONArray = this.shippingItemsJsonArr;
        int iHashCode5 = (iHashCode4 + (jSONArray == null ? 0 : jSONArray.hashCode())) * 31;
        Integer num = this.overSeaStock;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        boolean z12 = this.unreachable;
        int i12 = (iHashCode6 + (z12 ? 1 : z12)) * 31;
        String str4 = this.displayAmount;
        int iHashCode7 = (i12 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.displayCurrency;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.formattedAmount;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.utParams;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.solutionBusinessType;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Map<String, ? extends Object> map = this.bizDataMap;
        int iHashCode12 = (iHashCode11 + (map == null ? 0 : map.hashCode())) * 31;
        Boolean bool2 = this.allowArouseLayer;
        int iHashCode13 = (iHashCode12 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str9 = this.promotionId;
        int iHashCode14 = (iHashCode13 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.serviceDetails;
        int iHashCode15 = (iHashCode14 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.shippingFeeText;
        int iHashCode16 = (iHashCode15 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Boolean bool3 = this.xdays;
        int iHashCode17 = (iHashCode16 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.allowBuyNowArouseLayer;
        int iHashCode18 = (iHashCode17 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        JSONObject jSONObject = this.logisticsDiscount;
        int iHashCode19 = (iHashCode18 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        String str12 = this.discountExt;
        int iHashCode20 = (iHashCode19 + (str12 == null ? 0 : str12.hashCode())) * 31;
        JSONObject jSONObject2 = this.deliveryExtraInfo;
        return iHashCode20 + (jSONObject2 != null ? jSONObject2.hashCode() : 0);
    }

    public final void setAllowArouseLayer(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-199168462")) {
            iSurgeon.surgeon$dispatch("-199168462", new Object[]{this, bool});
        } else {
            this.allowArouseLayer = bool;
        }
    }

    public final void setAllowBuyNowArouseLayer(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2038773726")) {
            iSurgeon.surgeon$dispatch("-2038773726", new Object[]{this, bool});
        } else {
            this.allowBuyNowArouseLayer = bool;
        }
    }

    public final void setBizDataMap(@Nullable Map<String, ? extends Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-557101942")) {
            iSurgeon.surgeon$dispatch("-557101942", new Object[]{this, map});
        } else {
            this.bizDataMap = map;
        }
    }

    public final void setDeliveryExtraInfo(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1154268502")) {
            iSurgeon.surgeon$dispatch("-1154268502", new Object[]{this, jSONObject});
        } else {
            this.deliveryExtraInfo = jSONObject;
        }
    }

    public final void setDiscountExt(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "774060410")) {
            iSurgeon.surgeon$dispatch("774060410", new Object[]{this, str});
        } else {
            this.discountExt = str;
        }
    }

    public final void setDisplayAmount(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-806432672")) {
            iSurgeon.surgeon$dispatch("-806432672", new Object[]{this, str});
        } else {
            this.displayAmount = str;
        }
    }

    public final void setDisplayCurrency(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "769090567")) {
            iSurgeon.surgeon$dispatch("769090567", new Object[]{this, str});
        } else {
            this.displayCurrency = str;
        }
    }

    public final void setFormattedAmount(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1828519578")) {
            iSurgeon.surgeon$dispatch("-1828519578", new Object[]{this, str});
        } else {
            this.formattedAmount = str;
        }
    }

    public final void setLogisticsDiscount(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1115704020")) {
            iSurgeon.surgeon$dispatch("1115704020", new Object[]{this, jSONObject});
        } else {
            this.logisticsDiscount = jSONObject;
        }
    }

    public final void setOverSeaStock(@Nullable Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "102657400")) {
            iSurgeon.surgeon$dispatch("102657400", new Object[]{this, num});
        } else {
            this.overSeaStock = num;
        }
    }

    public final void setPromotionId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1682531388")) {
            iSurgeon.surgeon$dispatch("1682531388", new Object[]{this, str});
        } else {
            this.promotionId = str;
        }
    }

    public final void setServiceDetails(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1692196823")) {
            iSurgeon.surgeon$dispatch("1692196823", new Object[]{this, str});
        } else {
            this.serviceDetails = str;
        }
    }

    public final void setShippingFeeText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1576511989")) {
            iSurgeon.surgeon$dispatch("1576511989", new Object[]{this, str});
        } else {
            this.shippingFeeText = str;
        }
    }

    public final void setSolutionBusinessType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1907193231")) {
            iSurgeon.surgeon$dispatch("-1907193231", new Object[]{this, str});
        } else {
            this.solutionBusinessType = str;
        }
    }

    public final void setUtParams(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1120413857")) {
            iSurgeon.surgeon$dispatch("-1120413857", new Object[]{this, str});
        } else {
            this.utParams = str;
        }
    }

    public final void setXdays(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1690641460")) {
            iSurgeon.surgeon$dispatch("-1690641460", new Object[]{this, bool});
        } else {
            this.xdays = bool;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1985252414")) {
            return (String) iSurgeon.surgeon$dispatch("1985252414", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("SelectedShippingInfo(selectedShippingCode=");
        sb2.append(this.selectedShippingCode);
        sb2.append(", shippingFromCountryCode=");
        sb2.append(this.shippingFromCountryCode);
        sb2.append(", freeShipping=");
        sb2.append(this.freeShipping);
        sb2.append(", freightCommitDay=");
        sb2.append(this.freightCommitDay);
        sb2.append(", shippingItemsJsonArr=");
        sb2.append(this.shippingItemsJsonArr);
        sb2.append(", overSeaStock=");
        sb2.append(this.overSeaStock);
        sb2.append(", unreachable=");
        sb2.append(this.unreachable);
        sb2.append(", displayAmount=");
        sb2.append(this.displayAmount);
        sb2.append(", displayCurrency=");
        sb2.append(this.displayCurrency);
        sb2.append(", formattedAmount=");
        sb2.append(this.formattedAmount);
        sb2.append(", utParams=");
        sb2.append(this.utParams);
        sb2.append(", solutionBusinessType=");
        sb2.append(this.solutionBusinessType);
        sb2.append(", bizDataMap=");
        sb2.append(this.bizDataMap);
        sb2.append(", allowArouseLayer=");
        sb2.append(this.allowArouseLayer);
        sb2.append(", promotionId=");
        sb2.append(this.promotionId);
        sb2.append(", serviceDetails=");
        sb2.append(this.serviceDetails);
        sb2.append(", shippingFeeText=");
        sb2.append(this.shippingFeeText);
        sb2.append(", xdays=");
        sb2.append(this.xdays);
        sb2.append(", allowBuyNowArouseLayer=");
        sb2.append(this.allowBuyNowArouseLayer);
        sb2.append(", logisticsDiscount=");
        sb2.append(this.logisticsDiscount);
        sb2.append(", discountExt=");
        sb2.append(this.discountExt);
        sb2.append(", deliveryExtraInfo=");
        return c.b(sb2, this.deliveryExtraInfo, ')');
    }

    public /* synthetic */ SelectedShippingInfo(String str, String str2, Boolean bool, String str3, JSONArray jSONArray, Integer num, boolean z12, String str4, String str5, String str6, String str7, String str8, Map map, Boolean bool2, String str9, String str10, String str11, Boolean bool3, Boolean bool4, JSONObject jSONObject, String str12, JSONObject jSONObject2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, bool, str3, jSONArray, (i12 & 32) != 0 ? null : num, (i12 & 64) != 0 ? false : z12, (i12 & 128) != 0 ? null : str4, (i12 & 256) != 0 ? null : str5, (i12 & 512) != 0 ? null : str6, (i12 & 1024) != 0 ? null : str7, (i12 & 2048) != 0 ? null : str8, (i12 & 4096) != 0 ? null : map, (i12 & 8192) != 0 ? Boolean.FALSE : bool2, (i12 & 16384) != 0 ? null : str9, (32768 & i12) != 0 ? null : str10, (65536 & i12) != 0 ? null : str11, (131072 & i12) != 0 ? Boolean.FALSE : bool3, (262144 & i12) != 0 ? Boolean.FALSE : bool4, (524288 & i12) != 0 ? null : jSONObject, (1048576 & i12) != 0 ? null : str12, (i12 & UCCore.VERIFY_POLICY_WITH_SHA1) != 0 ? null : jSONObject2);
    }
}
