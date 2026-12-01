package com.aliexpress.module.detail.data.sku;

import android.text.TextUtils;
import androidx.annotation.DrawableRes;
import aq0.a0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.aliexpress.module.detail.data.productdetail.GalaxyProductDetail;
import com.taobao.android.abilitykit.ability.LoadingAbility;
import com.taobao.message.orm_common.constant.tree.NodeModelKey;
import com.taobao.zcache.global.ZCacheGlobal;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bR\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001BÉ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\r\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010U\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0005HÆ\u0003J\u0010\u0010V\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010;J\t\u0010W\u001a\u00020\rHÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010_\u001a\u00020\u0003HÆ\u0003J\t\u0010`\u001a\u00020\u0003HÆ\u0003J\t\u0010a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010d\u001a\u00020\rHÆ\u0003Jæ\u0001\u0010e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00052\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\r2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010fJ\u0013\u0010g\u001a\u00020\r2\b\u0010h\u001a\u0004\u0018\u00010iHÖ\u0003J\u0006\u0010j\u001a\u00020\rJ\u0006\u0010k\u001a\u00020\rJ\t\u0010l\u001a\u00020\u0012HÖ\u0001J\t\u0010m\u001a\u00020\u0003HÖ\u0001J\u0006\u0010n\u001a\u00020\rR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u001eR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010%\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010*\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010'\"\u0004\b,\u0010)R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001c\"\u0004\b.\u0010\u001eR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u001c\"\u0004\b0\u0010\u001eR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001a\u00105\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010'\"\u0004\b6\u0010)R\u001a\u00107\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010'\"\u0004\b8\u0010)R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010'\"\u0004\b9\u0010)R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u0010\n\u0002\u0010>\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\u001c\"\u0004\b@\u0010\u001eR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u001c\"\u0004\bB\u0010\u001eR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\u001c\"\u0004\bD\u0010\u001eR\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u00102\"\u0004\bF\u00104R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\u001c\"\u0004\bH\u0010\u001eR\u001a\u0010\u0013\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010'\"\u0004\bJ\u0010)R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010\u001c\"\u0004\bL\u0010\u001eR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010\u001c\"\u0004\bN\u0010\u001eR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010\u001c\"\u0004\bP\u0010\u001eR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010\u001c\"\u0004\bR\u0010\u001e¨\u0006o"}, d2 = {"Lcom/aliexpress/module/detail/data/sku/GalaxySKUPropertyValue;", "Ljava/io/Serializable;", "imgPath", "", "imgPathList", "", "materialImgPath", NodeModelKey.PARENT_ID, "propertyValueId", "name", "colorValue", "tip", "isShowTypeColor", "", "skuPropertySendGoodsCountryCode", "propertySizeChartInfo", "Lcom/aliexpress/module/detail/data/productdetail/GalaxyProductDetail$GalaxySKUPropertySizeInfo;", "localDrawableRes", "", "showHot", "hotImgUrl", "country_size", "Lcom/alibaba/fastjson/JSONObject;", "actionTarget", "toast", "topSalesCornerIcon", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/lang/Integer;ZLjava/lang/String;Lcom/alibaba/fastjson/JSONObject;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getActionTarget", "()Ljava/lang/String;", "setActionTarget", "(Ljava/lang/String;)V", "getColorValue", "setColorValue", "getCountry_size", "()Lcom/alibaba/fastjson/JSONObject;", "setCountry_size", "(Lcom/alibaba/fastjson/JSONObject;)V", "forceClick", "getForceClick", "()Z", "setForceClick", "(Z)V", LoadingAbility.API_HIDE, "getHide", "setHide", "getHotImgUrl", "setHotImgUrl", "getImgPath", "setImgPath", "getImgPathList", "()Ljava/util/List;", "setImgPathList", "(Ljava/util/List;)V", "isEnable", "setEnable", "isSelected", "setSelected", "setShowTypeColor", "getLocalDrawableRes", "()Ljava/lang/Integer;", "setLocalDrawableRes", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getMaterialImgPath", "setMaterialImgPath", "getName", "setName", "getParentId", "setParentId", "getPropertySizeChartInfo", "setPropertySizeChartInfo", "getPropertyValueId", "setPropertyValueId", "getShowHot", "setShowHot", "getSkuPropertySendGoodsCountryCode", "setSkuPropertySendGoodsCountryCode", "getTip", "setTip", "getToast", "setToast", "getTopSalesCornerIcon", "setTopSalesCornerIcon", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/lang/Integer;ZLjava/lang/String;Lcom/alibaba/fastjson/JSONObject;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/aliexpress/module/detail/data/sku/GalaxySKUPropertyValue;", "equals", CyPrCtPickerV2ResultParams.TYPE_OTHER, "", "hasColor", "hasImage", "hashCode", "toString", "useImageType", "module-detail-data_release"}, k = 1, mv = {1, 4, 1})
public final /* data */ class GalaxySKUPropertyValue implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String actionTarget;

    @Nullable
    private String colorValue;

    @Nullable
    private JSONObject country_size;
    private boolean forceClick;
    private boolean hide;

    @Nullable
    private String hotImgUrl;

    @Nullable
    private String imgPath;

    @NotNull
    private List<String> imgPathList;
    private boolean isEnable;
    private boolean isSelected;
    private boolean isShowTypeColor;

    @Nullable
    private Integer localDrawableRes;

    @Nullable
    private String materialImgPath;

    @NotNull
    private String name;

    @NotNull
    private String parentId;

    @Nullable
    private List<? extends GalaxyProductDetail.GalaxySKUPropertySizeInfo> propertySizeChartInfo;

    @NotNull
    private String propertyValueId;
    private boolean showHot;

    @Nullable
    private String skuPropertySendGoodsCountryCode;

    @Nullable
    private String tip;

    @Nullable
    private String toast;

    @Nullable
    private String topSalesCornerIcon;

    public GalaxySKUPropertyValue(@Nullable String str, @NotNull List<String> imgPathList, @Nullable String str2, @NotNull String parentId, @NotNull String propertyValueId, @NotNull String name, @Nullable String str3, @Nullable String str4, boolean z12, @Nullable String str5, @Nullable List<? extends GalaxyProductDetail.GalaxySKUPropertySizeInfo> list, @DrawableRes @Nullable Integer num, boolean z13, @Nullable String str6, @Nullable JSONObject jSONObject, @Nullable String str7, @Nullable String str8, @Nullable String str9) {
        i.f(imgPathList, "imgPathList");
        i.f(parentId, "parentId");
        i.f(propertyValueId, "propertyValueId");
        i.f(name, "name");
        this.imgPath = str;
        this.imgPathList = imgPathList;
        this.materialImgPath = str2;
        this.parentId = parentId;
        this.propertyValueId = propertyValueId;
        this.name = name;
        this.colorValue = str3;
        this.tip = str4;
        this.isShowTypeColor = z12;
        this.skuPropertySendGoodsCountryCode = str5;
        this.propertySizeChartInfo = list;
        this.localDrawableRes = num;
        this.showHot = z13;
        this.hotImgUrl = str6;
        this.country_size = jSONObject;
        this.actionTarget = str7;
        this.toast = str8;
        this.topSalesCornerIcon = str9;
        this.isEnable = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GalaxySKUPropertyValue copy$default(GalaxySKUPropertyValue galaxySKUPropertyValue, String str, List list, String str2, String str3, String str4, String str5, String str6, String str7, boolean z12, String str8, List list2, Integer num, boolean z13, String str9, JSONObject jSONObject, String str10, String str11, String str12, int i12, Object obj) {
        String str13;
        String str14;
        String str15 = (i12 & 1) != 0 ? galaxySKUPropertyValue.imgPath : str;
        List list3 = (i12 & 2) != 0 ? galaxySKUPropertyValue.imgPathList : list;
        String str16 = (i12 & 4) != 0 ? galaxySKUPropertyValue.materialImgPath : str2;
        String str17 = (i12 & 8) != 0 ? galaxySKUPropertyValue.parentId : str3;
        String str18 = (i12 & 16) != 0 ? galaxySKUPropertyValue.propertyValueId : str4;
        String str19 = (i12 & 32) != 0 ? galaxySKUPropertyValue.name : str5;
        String str20 = (i12 & 64) != 0 ? galaxySKUPropertyValue.colorValue : str6;
        String str21 = (i12 & 128) != 0 ? galaxySKUPropertyValue.tip : str7;
        boolean z14 = (i12 & 256) != 0 ? galaxySKUPropertyValue.isShowTypeColor : z12;
        String str22 = (i12 & 512) != 0 ? galaxySKUPropertyValue.skuPropertySendGoodsCountryCode : str8;
        List list4 = (i12 & 1024) != 0 ? galaxySKUPropertyValue.propertySizeChartInfo : list2;
        Integer num2 = (i12 & 2048) != 0 ? galaxySKUPropertyValue.localDrawableRes : num;
        boolean z15 = (i12 & 4096) != 0 ? galaxySKUPropertyValue.showHot : z13;
        String str23 = (i12 & 8192) != 0 ? galaxySKUPropertyValue.hotImgUrl : str9;
        String str24 = str15;
        JSONObject jSONObject2 = (i12 & 16384) != 0 ? galaxySKUPropertyValue.country_size : jSONObject;
        String str25 = (i12 & 32768) != 0 ? galaxySKUPropertyValue.actionTarget : str10;
        String str26 = (i12 & ZCacheGlobal.ZCacheFeatureDisableIncrement) != 0 ? galaxySKUPropertyValue.toast : str11;
        if ((i12 & ZCacheGlobal.ZCacheFeatureUseOldAWPServerAPI) != 0) {
            str14 = str26;
            str13 = galaxySKUPropertyValue.topSalesCornerIcon;
        } else {
            str13 = str12;
            str14 = str26;
        }
        return galaxySKUPropertyValue.copy(str24, list3, str16, str17, str18, str19, str20, str21, z14, str22, list4, num2, z15, str23, jSONObject2, str25, str14, str13);
    }

    @Nullable
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "61771306") ? (String) iSurgeon.surgeon$dispatch("61771306", new Object[]{this}) : this.imgPath;
    }

    @Nullable
    public final String component10() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1015884156") ? (String) iSurgeon.surgeon$dispatch("1015884156", new Object[]{this}) : this.skuPropertySendGoodsCountryCode;
    }

    @Nullable
    public final List<GalaxyProductDetail.GalaxySKUPropertySizeInfo> component11() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-79499292") ? (List) iSurgeon.surgeon$dispatch("-79499292", new Object[]{this}) : this.propertySizeChartInfo;
    }

    @Nullable
    public final Integer component12() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "421559049") ? (Integer) iSurgeon.surgeon$dispatch("421559049", new Object[]{this}) : this.localDrawableRes;
    }

    public final boolean component13() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "878830789") ? ((Boolean) iSurgeon.surgeon$dispatch("878830789", new Object[]{this})).booleanValue() : this.showHot;
    }

    @Nullable
    public final String component14() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1861287808") ? (String) iSurgeon.surgeon$dispatch("1861287808", new Object[]{this}) : this.hotImgUrl;
    }

    @Nullable
    public final JSONObject component15() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1412676767") ? (JSONObject) iSurgeon.surgeon$dispatch("1412676767", new Object[]{this}) : this.country_size;
    }

    @Nullable
    public final String component16() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2010977662") ? (String) iSurgeon.surgeon$dispatch("-2010977662", new Object[]{this}) : this.actionTarget;
    }

    @Nullable
    public final String component17() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1799626749") ? (String) iSurgeon.surgeon$dispatch("-1799626749", new Object[]{this}) : this.toast;
    }

    @Nullable
    public final String component18() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1588275836") ? (String) iSurgeon.surgeon$dispatch("-1588275836", new Object[]{this}) : this.topSalesCornerIcon;
    }

    @NotNull
    public final List<String> component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "53585938") ? (List) iSurgeon.surgeon$dispatch("53585938", new Object[]{this}) : this.imgPathList;
    }

    @Nullable
    public final String component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "484473132") ? (String) iSurgeon.surgeon$dispatch("484473132", new Object[]{this}) : this.materialImgPath;
    }

    @NotNull
    public final String component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "695824045") ? (String) iSurgeon.surgeon$dispatch("695824045", new Object[]{this}) : this.parentId;
    }

    @NotNull
    public final String component5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "907174958") ? (String) iSurgeon.surgeon$dispatch("907174958", new Object[]{this}) : this.propertyValueId;
    }

    @NotNull
    public final String component6() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1118525871") ? (String) iSurgeon.surgeon$dispatch("1118525871", new Object[]{this}) : this.name;
    }

    @Nullable
    public final String component7() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1329876784") ? (String) iSurgeon.surgeon$dispatch("1329876784", new Object[]{this}) : this.colorValue;
    }

    @Nullable
    public final String component8() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1541227697") ? (String) iSurgeon.surgeon$dispatch("1541227697", new Object[]{this}) : this.tip;
    }

    public final boolean component9() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-387064782") ? ((Boolean) iSurgeon.surgeon$dispatch("-387064782", new Object[]{this})).booleanValue() : this.isShowTypeColor;
    }

    @NotNull
    public final GalaxySKUPropertyValue copy(@Nullable String imgPath, @NotNull List<String> imgPathList, @Nullable String materialImgPath, @NotNull String parentId, @NotNull String propertyValueId, @NotNull String name, @Nullable String colorValue, @Nullable String tip, boolean isShowTypeColor, @Nullable String skuPropertySendGoodsCountryCode, @Nullable List<? extends GalaxyProductDetail.GalaxySKUPropertySizeInfo> propertySizeChartInfo, @DrawableRes @Nullable Integer localDrawableRes, boolean showHot, @Nullable String hotImgUrl, @Nullable JSONObject country_size, @Nullable String actionTarget, @Nullable String toast, @Nullable String topSalesCornerIcon) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1413049787")) {
            return (GalaxySKUPropertyValue) iSurgeon.surgeon$dispatch("-1413049787", new Object[]{this, imgPath, imgPathList, materialImgPath, parentId, propertyValueId, name, colorValue, tip, Boolean.valueOf(isShowTypeColor), skuPropertySendGoodsCountryCode, propertySizeChartInfo, localDrawableRes, Boolean.valueOf(showHot), hotImgUrl, country_size, actionTarget, toast, topSalesCornerIcon});
        }
        i.f(imgPathList, "imgPathList");
        i.f(parentId, "parentId");
        i.f(propertyValueId, "propertyValueId");
        i.f(name, "name");
        return new GalaxySKUPropertyValue(imgPath, imgPathList, materialImgPath, parentId, propertyValueId, name, colorValue, tip, isShowTypeColor, skuPropertySendGoodsCountryCode, propertySizeChartInfo, localDrawableRes, showHot, hotImgUrl, country_size, actionTarget, toast, topSalesCornerIcon);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1915449845")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1915449845", new Object[]{this, other})).booleanValue();
        }
        if (this != other) {
            if (other instanceof GalaxySKUPropertyValue) {
                GalaxySKUPropertyValue galaxySKUPropertyValue = (GalaxySKUPropertyValue) other;
                if (!i.a(this.imgPath, galaxySKUPropertyValue.imgPath) || !i.a(this.imgPathList, galaxySKUPropertyValue.imgPathList) || !i.a(this.materialImgPath, galaxySKUPropertyValue.materialImgPath) || !i.a(this.parentId, galaxySKUPropertyValue.parentId) || !i.a(this.propertyValueId, galaxySKUPropertyValue.propertyValueId) || !i.a(this.name, galaxySKUPropertyValue.name) || !i.a(this.colorValue, galaxySKUPropertyValue.colorValue) || !i.a(this.tip, galaxySKUPropertyValue.tip) || this.isShowTypeColor != galaxySKUPropertyValue.isShowTypeColor || !i.a(this.skuPropertySendGoodsCountryCode, galaxySKUPropertyValue.skuPropertySendGoodsCountryCode) || !i.a(this.propertySizeChartInfo, galaxySKUPropertyValue.propertySizeChartInfo) || !i.a(this.localDrawableRes, galaxySKUPropertyValue.localDrawableRes) || this.showHot != galaxySKUPropertyValue.showHot || !i.a(this.hotImgUrl, galaxySKUPropertyValue.hotImgUrl) || !i.a(this.country_size, galaxySKUPropertyValue.country_size) || !i.a(this.actionTarget, galaxySKUPropertyValue.actionTarget) || !i.a(this.toast, galaxySKUPropertyValue.toast) || !i.a(this.topSalesCornerIcon, galaxySKUPropertyValue.topSalesCornerIcon)) {
                }
            }
            return false;
        }
        return true;
    }

    @Nullable
    public final String getActionTarget() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1402061437") ? (String) iSurgeon.surgeon$dispatch("1402061437", new Object[]{this}) : this.actionTarget;
    }

    @Nullable
    public final String getColorValue() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "462191652") ? (String) iSurgeon.surgeon$dispatch("462191652", new Object[]{this}) : this.colorValue;
    }

    @Nullable
    public final JSONObject getCountry_size() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "971643168") ? (JSONObject) iSurgeon.surgeon$dispatch("971643168", new Object[]{this}) : this.country_size;
    }

    public final boolean getForceClick() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1781332975") ? ((Boolean) iSurgeon.surgeon$dispatch("-1781332975", new Object[]{this})).booleanValue() : this.forceClick;
    }

    public final boolean getHide() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1009157684") ? ((Boolean) iSurgeon.surgeon$dispatch("-1009157684", new Object[]{this})).booleanValue() : this.hide;
    }

    @Nullable
    public final String getHotImgUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-460188231") ? (String) iSurgeon.surgeon$dispatch("-460188231", new Object[]{this}) : this.hotImgUrl;
    }

    @Nullable
    public final String getImgPath() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-422415704") ? (String) iSurgeon.surgeon$dispatch("-422415704", new Object[]{this}) : this.imgPath;
    }

    @NotNull
    public final List<String> getImgPathList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1030976243") ? (List) iSurgeon.surgeon$dispatch("-1030976243", new Object[]{this}) : this.imgPathList;
    }

    @Nullable
    public final Integer getLocalDrawableRes() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "485993754") ? (Integer) iSurgeon.surgeon$dispatch("485993754", new Object[]{this}) : this.localDrawableRes;
    }

    @Nullable
    public final String getMaterialImgPath() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1048104961") ? (String) iSurgeon.surgeon$dispatch("1048104961", new Object[]{this}) : this.materialImgPath;
    }

    @NotNull
    public final String getName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1770676897") ? (String) iSurgeon.surgeon$dispatch("1770676897", new Object[]{this}) : this.name;
    }

    @NotNull
    public final String getParentId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1592678149") ? (String) iSurgeon.surgeon$dispatch("-1592678149", new Object[]{this}) : this.parentId;
    }

    @Nullable
    public final List<GalaxyProductDetail.GalaxySKUPropertySizeInfo> getPropertySizeChartInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1450521181") ? (List) iSurgeon.surgeon$dispatch("1450521181", new Object[]{this}) : this.propertySizeChartInfo;
    }

    @NotNull
    public final String getPropertyValueId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1523297399") ? (String) iSurgeon.surgeon$dispatch("1523297399", new Object[]{this}) : this.propertyValueId;
    }

    public final boolean getShowHot() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1926818188") ? ((Boolean) iSurgeon.surgeon$dispatch("-1926818188", new Object[]{this})).booleanValue() : this.showHot;
    }

    @Nullable
    public final String getSkuPropertySendGoodsCountryCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1445192167") ? (String) iSurgeon.surgeon$dispatch("1445192167", new Object[]{this}) : this.skuPropertySendGoodsCountryCode;
    }

    @Nullable
    public final String getTip() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1411119173") ? (String) iSurgeon.surgeon$dispatch("-1411119173", new Object[]{this}) : this.tip;
    }

    @Nullable
    public final String getToast() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1392394745") ? (String) iSurgeon.surgeon$dispatch("-1392394745", new Object[]{this}) : this.toast;
    }

    @Nullable
    public final String getTopSalesCornerIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1451007909") ? (String) iSurgeon.surgeon$dispatch("-1451007909", new Object[]{this}) : this.topSalesCornerIcon;
    }

    public final boolean hasColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "723848261")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("723848261", new Object[]{this})).booleanValue();
        }
        return (this.isShowTypeColor && !TextUtils.isEmpty(this.colorValue)) || this.localDrawableRes != null;
    }

    public final boolean hasImage() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "493072205")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("493072205", new Object[]{this})).booleanValue();
        }
        return !TextUtils.isEmpty(this.imgPath) || ((str = this.materialImgPath) != null && (w.E(str) ^ true)) || !this.imgPathList.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r3v23, types: [int] */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v45 */
    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "463206338")) {
            return ((Integer) iSurgeon.surgeon$dispatch("463206338", new Object[]{this})).intValue();
        }
        String str = this.imgPath;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        List<String> list = this.imgPathList;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        String str2 = this.materialImgPath;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.parentId;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.propertyValueId;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.name;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.colorValue;
        int iHashCode7 = (iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.tip;
        int iHashCode8 = (iHashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31;
        boolean z12 = this.isShowTypeColor;
        ?? r6 = z12;
        if (z12) {
            r6 = 1;
        }
        int i12 = (iHashCode8 + r6) * 31;
        String str8 = this.skuPropertySendGoodsCountryCode;
        int iHashCode9 = (i12 + (str8 != null ? str8.hashCode() : 0)) * 31;
        List<? extends GalaxyProductDetail.GalaxySKUPropertySizeInfo> list2 = this.propertySizeChartInfo;
        int iHashCode10 = (iHashCode9 + (list2 != null ? list2.hashCode() : 0)) * 31;
        Integer num = this.localDrawableRes;
        int iHashCode11 = (iHashCode10 + (num != null ? num.hashCode() : 0)) * 31;
        boolean z13 = this.showHot;
        int i13 = (iHashCode11 + (z13 ? 1 : z13)) * 31;
        String str9 = this.hotImgUrl;
        int iHashCode12 = (i13 + (str9 != null ? str9.hashCode() : 0)) * 31;
        JSONObject jSONObject = this.country_size;
        int iHashCode13 = (iHashCode12 + (jSONObject != null ? jSONObject.hashCode() : 0)) * 31;
        String str10 = this.actionTarget;
        int iHashCode14 = (iHashCode13 + (str10 != null ? str10.hashCode() : 0)) * 31;
        String str11 = this.toast;
        int iHashCode15 = (iHashCode14 + (str11 != null ? str11.hashCode() : 0)) * 31;
        String str12 = this.topSalesCornerIcon;
        return iHashCode15 + (str12 != null ? str12.hashCode() : 0);
    }

    public final boolean isEnable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-975018143") ? ((Boolean) iSurgeon.surgeon$dispatch("-975018143", new Object[]{this})).booleanValue() : this.isEnable;
    }

    public final boolean isSelected() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1012759689") ? ((Boolean) iSurgeon.surgeon$dispatch("1012759689", new Object[]{this})).booleanValue() : this.isSelected;
    }

    public final boolean isShowTypeColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "168878978") ? ((Boolean) iSurgeon.surgeon$dispatch("168878978", new Object[]{this})).booleanValue() : this.isShowTypeColor;
    }

    public final void setActionTarget(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "912112641")) {
            iSurgeon.surgeon$dispatch("912112641", new Object[]{this, str});
        } else {
            this.actionTarget = str;
        }
    }

    public final void setColorValue(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-666844102")) {
            iSurgeon.surgeon$dispatch("-666844102", new Object[]{this, str});
        } else {
            this.colorValue = str;
        }
    }

    public final void setCountry_size(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1930038788")) {
            iSurgeon.surgeon$dispatch("-1930038788", new Object[]{this, jSONObject});
        } else {
            this.country_size = jSONObject;
        }
    }

    public final void setEnable(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "275659033")) {
            iSurgeon.surgeon$dispatch("275659033", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.isEnable = z12;
        }
    }

    public final void setForceClick(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-326854541")) {
            iSurgeon.surgeon$dispatch("-326854541", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.forceClick = z12;
        }
    }

    public final void setHide(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1307651304")) {
            iSurgeon.surgeon$dispatch("-1307651304", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.hide = z12;
        }
    }

    public final void setHotImgUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "948829149")) {
            iSurgeon.surgeon$dispatch("948829149", new Object[]{this, str});
        } else {
            this.hotImgUrl = str;
        }
    }

    public final void setImgPath(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1826238514")) {
            iSurgeon.surgeon$dispatch("-1826238514", new Object[]{this, str});
        } else {
            this.imgPath = str;
        }
    }

    public final void setImgPathList(@NotNull List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1339816695")) {
            iSurgeon.surgeon$dispatch("1339816695", new Object[]{this, list});
        } else {
            i.f(list, "<set-?>");
            this.imgPathList = list;
        }
    }

    public final void setLocalDrawableRes(@Nullable Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-806793488")) {
            iSurgeon.surgeon$dispatch("-806793488", new Object[]{this, num});
        } else {
            this.localDrawableRes = num;
        }
    }

    public final void setMaterialImgPath(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1586671211")) {
            iSurgeon.surgeon$dispatch("-1586671211", new Object[]{this, str});
        } else {
            this.materialImgPath = str;
        }
    }

    public final void setName(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1236347811")) {
            iSurgeon.surgeon$dispatch("-1236347811", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.name = str;
        }
    }

    public final void setParentId(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2010710205")) {
            iSurgeon.surgeon$dispatch("-2010710205", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.parentId = str;
        }
    }

    public final void setPropertySizeChartInfo(@Nullable List<? extends GalaxyProductDetail.GalaxySKUPropertySizeInfo> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "301752487")) {
            iSurgeon.surgeon$dispatch("301752487", new Object[]{this, list});
        } else {
            this.propertySizeChartInfo = list;
        }
    }

    public final void setPropertyValueId(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "259392479")) {
            iSurgeon.surgeon$dispatch("259392479", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.propertyValueId = str;
        }
    }

    public final void setSelected(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-191016847")) {
            iSurgeon.surgeon$dispatch("-191016847", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.isSelected = z12;
        }
    }

    public final void setShowHot(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1373512232")) {
            iSurgeon.surgeon$dispatch("-1373512232", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.showHot = z12;
        }
    }

    public final void setShowTypeColor(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-154839340")) {
            iSurgeon.surgeon$dispatch("-154839340", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.isShowTypeColor = z12;
        }
    }

    public final void setSkuPropertySendGoodsCountryCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "51176559")) {
            iSurgeon.surgeon$dispatch("51176559", new Object[]{this, str});
        } else {
            this.skuPropertySendGoodsCountryCode = str;
        }
    }

    public final void setTip(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "623526683")) {
            iSurgeon.surgeon$dispatch("623526683", new Object[]{this, str});
        } else {
            this.tip = str;
        }
    }

    public final void setToast(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2018163889")) {
            iSurgeon.surgeon$dispatch("-2018163889", new Object[]{this, str});
        } else {
            this.toast = str;
        }
    }

    public final void setTopSalesCornerIcon(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2073578781")) {
            iSurgeon.surgeon$dispatch("-2073578781", new Object[]{this, str});
        } else {
            this.topSalesCornerIcon = str;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1862273154")) {
            return (String) iSurgeon.surgeon$dispatch("1862273154", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("GalaxySKUPropertyValue(imgPath=");
        sb2.append(this.imgPath);
        sb2.append(", imgPathList=");
        sb2.append(this.imgPathList);
        sb2.append(", materialImgPath=");
        sb2.append(this.materialImgPath);
        sb2.append(", parentId=");
        sb2.append(this.parentId);
        sb2.append(", propertyValueId=");
        sb2.append(this.propertyValueId);
        sb2.append(", name=");
        sb2.append(this.name);
        sb2.append(", colorValue=");
        sb2.append(this.colorValue);
        sb2.append(", tip=");
        sb2.append(this.tip);
        sb2.append(", isShowTypeColor=");
        sb2.append(this.isShowTypeColor);
        sb2.append(", skuPropertySendGoodsCountryCode=");
        sb2.append(this.skuPropertySendGoodsCountryCode);
        sb2.append(", propertySizeChartInfo=");
        sb2.append(this.propertySizeChartInfo);
        sb2.append(", localDrawableRes=");
        sb2.append(this.localDrawableRes);
        sb2.append(", showHot=");
        sb2.append(this.showHot);
        sb2.append(", hotImgUrl=");
        sb2.append(this.hotImgUrl);
        sb2.append(", country_size=");
        sb2.append(this.country_size);
        sb2.append(", actionTarget=");
        sb2.append(this.actionTarget);
        sb2.append(", toast=");
        sb2.append(this.toast);
        sb2.append(", topSalesCornerIcon=");
        return a0.b(sb2, this.topSalesCornerIcon, ")");
    }

    public final boolean useImageType() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1648223008")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1648223008", new Object[]{this})).booleanValue();
        }
        return hasImage() || hasColor();
    }

    public /* synthetic */ GalaxySKUPropertyValue(String str, List list, String str2, String str3, String str4, String str5, String str6, String str7, boolean z12, String str8, List list2, Integer num, boolean z13, String str9, JSONObject jSONObject, String str10, String str11, String str12, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? null : str, list, str2, str3, str4, str5, str6, str7, z12, str8, list2, (i12 & 2048) != 0 ? null : num, (i12 & 4096) != 0 ? false : z13, (i12 & 8192) != 0 ? null : str9, (i12 & 16384) != 0 ? null : jSONObject, (32768 & i12) != 0 ? null : str10, (65536 & i12) != 0 ? null : str11, (i12 & ZCacheGlobal.ZCacheFeatureUseOldAWPServerAPI) != 0 ? null : str12);
    }
}
