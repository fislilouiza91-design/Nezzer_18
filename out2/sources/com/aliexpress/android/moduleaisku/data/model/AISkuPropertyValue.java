package com.aliexpress.android.moduleaisku.data.model;

import aa0.z0;
import android.taobao.windvane.embed.a;
import android.text.TextUtils;
import androidx.annotation.DrawableRes;
import androidx.credentials.d1;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.aliexpress.module.product.service.pojo.ProductDetail;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bN\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B½\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\r\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010R\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0005HÆ\u0003J\u0010\u0010S\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010:J\t\u0010T\u001a\u00020\rHÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010[\u001a\u00020\u0003HÆ\u0003J\t\u0010\\\u001a\u00020\u0003HÆ\u0003J\t\u0010]\u001a\u00020\u0003HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010`\u001a\u00020\rHÆ\u0003JÚ\u0001\u0010a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00052\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\r2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010bJ\u0013\u0010c\u001a\u00020\r2\b\u0010d\u001a\u0004\u0018\u00010eHÖ\u0003J\u0006\u0010f\u001a\u00020\rJ\u0006\u0010g\u001a\u00020\rJ\t\u0010h\u001a\u00020\u0012HÖ\u0001J\u0006\u0010i\u001a\u00020\rJ\t\u0010j\u001a\u00020\u0003HÖ\u0001J\u0006\u0010k\u001a\u00020\rR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001dR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001a\u0010)\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010&\"\u0004\b+\u0010(R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u001b\"\u0004\b-\u0010\u001dR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u001b\"\u0004\b/\u0010\u001dR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001a\u00104\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010&\"\u0004\b5\u0010(R\u001a\u00106\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010&\"\u0004\b7\u0010(R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010&\"\u0004\b8\u0010(R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u0010\n\u0002\u0010=\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u001b\"\u0004\b?\u0010\u001dR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u001b\"\u0004\bA\u0010\u001dR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\u001b\"\u0004\bC\u0010\u001dR\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u00101\"\u0004\bE\u00103R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\u001b\"\u0004\bG\u0010\u001dR\u001a\u0010\u0013\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010&\"\u0004\bI\u0010(R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\u001b\"\u0004\bK\u0010\u001dR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010\u001b\"\u0004\bM\u0010\u001dR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010\u001b\"\u0004\bO\u0010\u001d¨\u0006l"}, d2 = {"Lcom/aliexpress/android/moduleaisku/data/model/AISkuPropertyValue;", "Ljava/io/Serializable;", "imgPath", InitSecurityBridge.BLANK_STRING, "imgPathList", InitSecurityBridge.BLANK_STRING, "materialImgPath", "parentId", "propertyValueId", "name", "colorValue", "tip", "isShowTypeColor", InitSecurityBridge.BLANK_STRING, "skuPropertySendGoodsCountryCode", "propertySizeChartInfo", "Lcom/aliexpress/module/product/service/pojo/ProductDetail$SKUPropertySizeInfo;", "localDrawableRes", InitSecurityBridge.BLANK_STRING, "showHot", "hotImgUrl", "country_size", "Lcom/alibaba/fastjson/JSONObject;", "actionTarget", "toast", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/lang/Integer;ZLjava/lang/String;Lcom/alibaba/fastjson/JSONObject;Ljava/lang/String;Ljava/lang/String;)V", "getActionTarget", "()Ljava/lang/String;", "setActionTarget", "(Ljava/lang/String;)V", "getColorValue", "setColorValue", "getCountry_size", "()Lcom/alibaba/fastjson/JSONObject;", "setCountry_size", "(Lcom/alibaba/fastjson/JSONObject;)V", "forceClick", "getForceClick", "()Z", "setForceClick", "(Z)V", "hide", "getHide", "setHide", "getHotImgUrl", "setHotImgUrl", "getImgPath", "setImgPath", "getImgPathList", "()Ljava/util/List;", "setImgPathList", "(Ljava/util/List;)V", "isEnable", "setEnable", "isSelected", "setSelected", "setShowTypeColor", "getLocalDrawableRes", "()Ljava/lang/Integer;", "setLocalDrawableRes", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getMaterialImgPath", "setMaterialImgPath", "getName", "setName", "getParentId", "setParentId", "getPropertySizeChartInfo", "setPropertySizeChartInfo", "getPropertyValueId", "setPropertyValueId", "getShowHot", "setShowHot", "getSkuPropertySendGoodsCountryCode", "setSkuPropertySendGoodsCountryCode", "getTip", "setTip", "getToast", "setToast", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/lang/Integer;ZLjava/lang/String;Lcom/alibaba/fastjson/JSONObject;Ljava/lang/String;Ljava/lang/String;)Lcom/aliexpress/android/moduleaisku/data/model/AISkuPropertyValue;", "equals", CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "hasColor", "hasImage", "hashCode", "isShipFrom", "toString", "useImageType", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AISkuPropertyValue implements Serializable {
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
    private List<? extends ProductDetail.SKUPropertySizeInfo> propertySizeChartInfo;

    @NotNull
    private String propertyValueId;
    private boolean showHot;

    @Nullable
    private String skuPropertySendGoodsCountryCode;

    @Nullable
    private String tip;

    @Nullable
    private String toast;

    public AISkuPropertyValue(@Nullable String str, @NotNull List<String> list, @Nullable String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @Nullable String str6, @Nullable String str7, boolean z, @Nullable String str8, @Nullable List<? extends ProductDetail.SKUPropertySizeInfo> list2, @DrawableRes @Nullable Integer num, boolean z2, @Nullable String str9, @Nullable JSONObject jSONObject, @Nullable String str10, @Nullable String str11) {
        i.f(list, "imgPathList");
        i.f(str3, "parentId");
        i.f(str4, "propertyValueId");
        i.f(str5, "name");
        this.imgPath = str;
        this.imgPathList = list;
        this.materialImgPath = str2;
        this.parentId = str3;
        this.propertyValueId = str4;
        this.name = str5;
        this.colorValue = str6;
        this.tip = str7;
        this.isShowTypeColor = z;
        this.skuPropertySendGoodsCountryCode = str8;
        this.propertySizeChartInfo = list2;
        this.localDrawableRes = num;
        this.showHot = z2;
        this.hotImgUrl = str9;
        this.country_size = jSONObject;
        this.actionTarget = str10;
        this.toast = str11;
        this.isEnable = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AISkuPropertyValue copy$default(AISkuPropertyValue aISkuPropertyValue, String str, List list, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, String str8, List list2, Integer num, boolean z2, String str9, JSONObject jSONObject, String str10, String str11, int i, Object obj) {
        String str12;
        String str13;
        String str14 = (i & 1) != 0 ? aISkuPropertyValue.imgPath : str;
        List list3 = (i & 2) != 0 ? aISkuPropertyValue.imgPathList : list;
        String str15 = (i & 4) != 0 ? aISkuPropertyValue.materialImgPath : str2;
        String str16 = (i & 8) != 0 ? aISkuPropertyValue.parentId : str3;
        String str17 = (i & 16) != 0 ? aISkuPropertyValue.propertyValueId : str4;
        String str18 = (i & 32) != 0 ? aISkuPropertyValue.name : str5;
        String str19 = (i & 64) != 0 ? aISkuPropertyValue.colorValue : str6;
        String str20 = (i & 128) != 0 ? aISkuPropertyValue.tip : str7;
        boolean z3 = (i & 256) != 0 ? aISkuPropertyValue.isShowTypeColor : z;
        String str21 = (i & 512) != 0 ? aISkuPropertyValue.skuPropertySendGoodsCountryCode : str8;
        List list4 = (i & 1024) != 0 ? aISkuPropertyValue.propertySizeChartInfo : list2;
        Integer num2 = (i & 2048) != 0 ? aISkuPropertyValue.localDrawableRes : num;
        boolean z4 = (i & 4096) != 0 ? aISkuPropertyValue.showHot : z2;
        String str22 = (i & 8192) != 0 ? aISkuPropertyValue.hotImgUrl : str9;
        String str23 = str14;
        JSONObject jSONObject2 = (i & 16384) != 0 ? aISkuPropertyValue.country_size : jSONObject;
        String str24 = (i & 32768) != 0 ? aISkuPropertyValue.actionTarget : str10;
        if ((i & 65536) != 0) {
            str13 = str24;
            str12 = aISkuPropertyValue.toast;
        } else {
            str12 = str11;
            str13 = str24;
        }
        return aISkuPropertyValue.copy(str23, list3, str15, str16, str17, str18, str19, str20, z3, str21, list4, num2, z4, str22, jSONObject2, str13, str12);
    }

    @Nullable
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1306392691") ? (String) iSurgeon.surgeon$dispatch("-1306392691", new Object[]{this}) : this.imgPath;
    }

    @Nullable
    public final String component10() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1552473209") ? (String) iSurgeon.surgeon$dispatch("1552473209", new Object[]{this}) : this.skuPropertySendGoodsCountryCode;
    }

    @Nullable
    public final List<ProductDetail.SKUPropertySizeInfo> component11() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-677822943") ? (List) iSurgeon.surgeon$dispatch("-677822943", new Object[]{this}) : this.propertySizeChartInfo;
    }

    @Nullable
    public final Integer component12() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-124049492") ? (Integer) iSurgeon.surgeon$dispatch("-124049492", new Object[]{this}) : this.localDrawableRes;
    }

    public final boolean component13() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-264076248") ? ((Boolean) iSurgeon.surgeon$dispatch("-264076248", new Object[]{this})).booleanValue() : this.showHot;
    }

    @Nullable
    public final String component14() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1897090435") ? (String) iSurgeon.surgeon$dispatch("-1897090435", new Object[]{this}) : this.hotImgUrl;
    }

    @Nullable
    public final JSONObject component15() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "944115714") ? (JSONObject) iSurgeon.surgeon$dispatch("944115714", new Object[]{this}) : this.country_size;
    }

    @Nullable
    public final String component16() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1474388609") ? (String) iSurgeon.surgeon$dispatch("-1474388609", new Object[]{this}) : this.actionTarget;
    }

    @Nullable
    public final String component17() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1263037696") ? (String) iSurgeon.surgeon$dispatch("-1263037696", new Object[]{this}) : this.toast;
    }

    @NotNull
    public final List<String> component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2112495157") ? (List) iSurgeon.surgeon$dispatch("2112495157", new Object[]{this}) : this.imgPathList;
    }

    @Nullable
    public final String component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-883690865") ? (String) iSurgeon.surgeon$dispatch("-883690865", new Object[]{this}) : this.materialImgPath;
    }

    @NotNull
    public final String component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-672339952") ? (String) iSurgeon.surgeon$dispatch("-672339952", new Object[]{this}) : this.parentId;
    }

    @NotNull
    public final String component5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-460989039") ? (String) iSurgeon.surgeon$dispatch("-460989039", new Object[]{this}) : this.propertyValueId;
    }

    @NotNull
    public final String component6() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-249638126") ? (String) iSurgeon.surgeon$dispatch("-249638126", new Object[]{this}) : this.name;
    }

    @Nullable
    public final String component7() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-38287213") ? (String) iSurgeon.surgeon$dispatch("-38287213", new Object[]{this}) : this.colorValue;
    }

    @Nullable
    public final String component8() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "173063700") ? (String) iSurgeon.surgeon$dispatch("173063700", new Object[]{this}) : this.tip;
    }

    public final boolean component9() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1654277231") ? ((Boolean) iSurgeon.surgeon$dispatch("1654277231", new Object[]{this})).booleanValue() : this.isShowTypeColor;
    }

    @NotNull
    public final AISkuPropertyValue copy(@Nullable String imgPath, @NotNull List<String> imgPathList, @Nullable String materialImgPath, @NotNull String parentId, @NotNull String propertyValueId, @NotNull String name, @Nullable String colorValue, @Nullable String tip, boolean isShowTypeColor, @Nullable String skuPropertySendGoodsCountryCode, @Nullable List<? extends ProductDetail.SKUPropertySizeInfo> propertySizeChartInfo, @DrawableRes @Nullable Integer localDrawableRes, boolean showHot, @Nullable String hotImgUrl, @Nullable JSONObject country_size, @Nullable String actionTarget, @Nullable String toast) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-369603375")) {
            return (AISkuPropertyValue) iSurgeon.surgeon$dispatch("-369603375", new Object[]{this, imgPath, imgPathList, materialImgPath, parentId, propertyValueId, name, colorValue, tip, Boolean.valueOf(isShowTypeColor), skuPropertySendGoodsCountryCode, propertySizeChartInfo, localDrawableRes, Boolean.valueOf(showHot), hotImgUrl, country_size, actionTarget, toast});
        }
        i.f(imgPathList, "imgPathList");
        i.f(parentId, "parentId");
        i.f(propertyValueId, "propertyValueId");
        i.f(name, "name");
        return new AISkuPropertyValue(imgPath, imgPathList, materialImgPath, parentId, propertyValueId, name, colorValue, tip, isShowTypeColor, skuPropertySendGoodsCountryCode, propertySizeChartInfo, localDrawableRes, showHot, hotImgUrl, country_size, actionTarget, toast);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "921913224")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("921913224", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof AISkuPropertyValue)) {
            return false;
        }
        AISkuPropertyValue aISkuPropertyValue = (AISkuPropertyValue) other;
        return i.a(this.imgPath, aISkuPropertyValue.imgPath) && i.a(this.imgPathList, aISkuPropertyValue.imgPathList) && i.a(this.materialImgPath, aISkuPropertyValue.materialImgPath) && i.a(this.parentId, aISkuPropertyValue.parentId) && i.a(this.propertyValueId, aISkuPropertyValue.propertyValueId) && i.a(this.name, aISkuPropertyValue.name) && i.a(this.colorValue, aISkuPropertyValue.colorValue) && i.a(this.tip, aISkuPropertyValue.tip) && this.isShowTypeColor == aISkuPropertyValue.isShowTypeColor && i.a(this.skuPropertySendGoodsCountryCode, aISkuPropertyValue.skuPropertySendGoodsCountryCode) && i.a(this.propertySizeChartInfo, aISkuPropertyValue.propertySizeChartInfo) && i.a(this.localDrawableRes, aISkuPropertyValue.localDrawableRes) && this.showHot == aISkuPropertyValue.showHot && i.a(this.hotImgUrl, aISkuPropertyValue.hotImgUrl) && i.a(this.country_size, aISkuPropertyValue.country_size) && i.a(this.actionTarget, aISkuPropertyValue.actionTarget) && i.a(this.toast, aISkuPropertyValue.toast);
    }

    @Nullable
    public final String getActionTarget() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-665735430") ? (String) iSurgeon.surgeon$dispatch("-665735430", new Object[]{this}) : this.actionTarget;
    }

    @Nullable
    public final String getColorValue() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "728196065") ? (String) iSurgeon.surgeon$dispatch("728196065", new Object[]{this}) : this.colorValue;
    }

    @Nullable
    public final JSONObject getCountry_size() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1544422147") ? (JSONObject) iSurgeon.surgeon$dispatch("1544422147", new Object[]{this}) : this.country_size;
    }

    public final boolean getForceClick() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-603367756") ? ((Boolean) iSurgeon.surgeon$dispatch("-603367756", new Object[]{this})).booleanValue() : this.forceClick;
    }

    public final boolean getHide() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1151384913") ? ((Boolean) iSurgeon.surgeon$dispatch("-1151384913", new Object[]{this})).booleanValue() : this.hide;
    }

    @Nullable
    public final String getHotImgUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1005796772") ? (String) iSurgeon.surgeon$dispatch("-1005796772", new Object[]{this}) : this.hotImgUrl;
    }

    @Nullable
    public final String getImgPath() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1790579701") ? (String) iSurgeon.surgeon$dispatch("-1790579701", new Object[]{this}) : this.imgPath;
    }

    @NotNull
    public final List<String> getImgPathList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1576584784") ? (List) iSurgeon.surgeon$dispatch("-1576584784", new Object[]{this}) : this.imgPathList;
    }

    @Nullable
    public final Integer getLocalDrawableRes() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1150879421") ? (Integer) iSurgeon.surgeon$dispatch("1150879421", new Object[]{this}) : this.localDrawableRes;
    }

    @Nullable
    public final String getMaterialImgPath() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2027566692") ? (String) iSurgeon.surgeon$dispatch("2027566692", new Object[]{this}) : this.materialImgPath;
    }

    @NotNull
    public final String getName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "313072670") ? (String) iSurgeon.surgeon$dispatch("313072670", new Object[]{this}) : this.name;
    }

    @NotNull
    public final String getParentId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1056089096") ? (String) iSurgeon.surgeon$dispatch("-1056089096", new Object[]{this}) : this.parentId;
    }

    @Nullable
    public final List<ProductDetail.SKUPropertySizeInfo> getPropertySizeChartInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "455520064") ? (List) iSurgeon.surgeon$dispatch("455520064", new Object[]{this}) : this.propertySizeChartInfo;
    }

    @NotNull
    public final String getPropertyValueId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1792208166") ? (String) iSurgeon.surgeon$dispatch("-1792208166", new Object[]{this}) : this.propertyValueId;
    }

    public final boolean getShowHot() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "114523825") ? ((Boolean) iSurgeon.surgeon$dispatch("114523825", new Object[]{this})).booleanValue() : this.showHot;
    }

    @Nullable
    public final String getSkuPropertySendGoodsCountryCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1901452726") ? (String) iSurgeon.surgeon$dispatch("-1901452726", new Object[]{this}) : this.skuPropertySendGoodsCountryCode;
    }

    @Nullable
    public final String getTip() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "897165982") ? (String) iSurgeon.surgeon$dispatch("897165982", new Object[]{this}) : this.tip;
    }

    @Nullable
    public final String getToast() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "666514474") ? (String) iSurgeon.surgeon$dispatch("666514474", new Object[]{this}) : this.toast;
    }

    public final boolean hasColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "609771458")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("609771458", new Object[]{this})).booleanValue();
        }
        return (this.isShowTypeColor && !TextUtils.isEmpty(this.colorValue)) || this.localDrawableRes != null;
    }

    public final boolean hasImage() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "378995402")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("378995402", new Object[]{this})).booleanValue();
        }
        return !TextUtils.isEmpty(this.imgPath) || ((str = this.materialImgPath) != null && (w.E(str) ^ true)) || !this.imgPathList.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r4v15, types: [int] */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v33 */
    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "349129535")) {
            return ((Integer) iSurgeon.surgeon$dispatch("349129535", new Object[]{this})).intValue();
        }
        String str = this.imgPath;
        int iB = a.b((str == null ? 0 : str.hashCode()) * 31, 31, this.imgPathList);
        String str2 = this.materialImgPath;
        int iA = d1.a(d1.a(d1.a((iB + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.parentId), 31, this.propertyValueId), 31, this.name);
        String str3 = this.colorValue;
        int iHashCode = (iA + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.tip;
        int iHashCode2 = (iHashCode + (str4 == null ? 0 : str4.hashCode())) * 31;
        boolean z = this.isShowTypeColor;
        ?? r4 = z;
        if (z) {
            r4 = 1;
        }
        int i = (iHashCode2 + r4) * 31;
        String str5 = this.skuPropertySendGoodsCountryCode;
        int iHashCode3 = (i + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<? extends ProductDetail.SKUPropertySizeInfo> list = this.propertySizeChartInfo;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.localDrawableRes;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        boolean z2 = this.showHot;
        int i2 = (iHashCode5 + (z2 ? 1 : z2)) * 31;
        String str6 = this.hotImgUrl;
        int iHashCode6 = (i2 + (str6 == null ? 0 : str6.hashCode())) * 31;
        JSONObject jSONObject = this.country_size;
        int iHashCode7 = (iHashCode6 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        String str7 = this.actionTarget;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.toast;
        return iHashCode8 + (str8 != null ? str8.hashCode() : 0);
    }

    public final boolean isEnable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1089094946") ? ((Boolean) iSurgeon.surgeon$dispatch("-1089094946", new Object[]{this})).booleanValue() : this.isEnable;
    }

    public final boolean isSelected() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1240865594") ? ((Boolean) iSurgeon.surgeon$dispatch("-1240865594", new Object[]{this})).booleanValue() : this.isSelected;
    }

    public final boolean isShipFrom() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1272476539") ? ((Boolean) iSurgeon.surgeon$dispatch("1272476539", new Object[]{this})).booleanValue() : i.a(this.parentId, "200007763");
    }

    public final boolean isShowTypeColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1677911707") ? ((Boolean) iSurgeon.surgeon$dispatch("-1677911707", new Object[]{this})).booleanValue() : this.isShowTypeColor;
    }

    public final void setActionTarget(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1234919204")) {
            iSurgeon.surgeon$dispatch("1234919204", new Object[]{this, str});
        } else {
            this.actionTarget = str;
        }
    }

    public final void setColorValue(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1010641891")) {
            iSurgeon.surgeon$dispatch("-1010641891", new Object[]{this, str});
        } else {
            this.colorValue = str;
        }
    }

    public final void setCountry_size(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1353759623")) {
            iSurgeon.surgeon$dispatch("-1353759623", new Object[]{this, jSONObject});
        } else {
            this.country_size = jSONObject;
        }
    }

    public final void setEnable(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1977966250")) {
            iSurgeon.surgeon$dispatch("-1977966250", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.isEnable = z;
        }
    }

    public final void setForceClick(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1830328880")) {
            iSurgeon.surgeon$dispatch("1830328880", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.forceClick = z;
        }
    }

    public final void setHide(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1421728107")) {
            iSurgeon.surgeon$dispatch("-1421728107", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.hide = z;
        }
    }

    public final void setHotImgUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1214833562")) {
            iSurgeon.surgeon$dispatch("1214833562", new Object[]{this, str});
        } else {
            this.hotImgUrl = str;
        }
    }

    public final void setImgPath(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1289649461")) {
            iSurgeon.surgeon$dispatch("-1289649461", new Object[]{this, str});
        } else {
            this.imgPath = str;
        }
    }

    public final void setImgPathList(@NotNull List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1605821108")) {
            iSurgeon.surgeon$dispatch("1605821108", new Object[]{this, list});
        } else {
            i.f(list, "<set-?>");
            this.imgPathList = list;
        }
    }

    public final void setLocalDrawableRes(@Nullable Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1670174291")) {
            iSurgeon.surgeon$dispatch("-1670174291", new Object[]{this, num});
        } else {
            this.localDrawableRes = num;
        }
    }

    public final void setMaterialImgPath(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1288128622")) {
            iSurgeon.surgeon$dispatch("-1288128622", new Object[]{this, str});
        } else {
            this.materialImgPath = str;
        }
    }

    public final void setName(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "822561408")) {
            iSurgeon.surgeon$dispatch("822561408", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.name = str;
        }
    }

    public final void setParentId(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1738648550")) {
            iSurgeon.surgeon$dispatch("1738648550", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.parentId = str;
        }
    }

    public final void setPropertySizeChartInfo(@Nullable List<? extends ProductDetail.SKUPropertySizeInfo> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-478511068")) {
            iSurgeon.surgeon$dispatch("-478511068", new Object[]{this, list});
        } else {
            this.propertySizeChartInfo = list;
        }
    }

    public final void setPropertyValueId(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "557935068")) {
            iSurgeon.surgeon$dispatch("557935068", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.propertyValueId = str;
        }
    }

    public final void setSelected(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1261396626")) {
            iSurgeon.surgeon$dispatch("-1261396626", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.isSelected = z;
        }
    }

    public final void setShowHot(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1778548027")) {
            iSurgeon.surgeon$dispatch("1778548027", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.showHot = z;
        }
    }

    public final void setShowTypeColor(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1099194377")) {
            iSurgeon.surgeon$dispatch("-1099194377", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.isShowTypeColor = z;
        }
    }

    public final void setSkuPropertySendGoodsCountryCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-615600020")) {
            iSurgeon.surgeon$dispatch("-615600020", new Object[]{this, str});
        } else {
            this.skuPropertySendGoodsCountryCode = str;
        }
    }

    public final void setTip(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-834077544")) {
            iSurgeon.surgeon$dispatch("-834077544", new Object[]{this, str});
        } else {
            this.tip = str;
        }
    }

    public final void setToast(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1678479756")) {
            iSurgeon.surgeon$dispatch("1678479756", new Object[]{this, str});
        } else {
            this.toast = str;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-373784923")) {
            return (String) iSurgeon.surgeon$dispatch("-373784923", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("AISkuPropertyValue(imgPath=");
        sb.append(this.imgPath);
        sb.append(", imgPathList=");
        sb.append(this.imgPathList);
        sb.append(", materialImgPath=");
        sb.append(this.materialImgPath);
        sb.append(", parentId=");
        sb.append(this.parentId);
        sb.append(", propertyValueId=");
        sb.append(this.propertyValueId);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", colorValue=");
        sb.append(this.colorValue);
        sb.append(", tip=");
        sb.append(this.tip);
        sb.append(", isShowTypeColor=");
        sb.append(this.isShowTypeColor);
        sb.append(", skuPropertySendGoodsCountryCode=");
        sb.append(this.skuPropertySendGoodsCountryCode);
        sb.append(", propertySizeChartInfo=");
        sb.append(this.propertySizeChartInfo);
        sb.append(", localDrawableRes=");
        sb.append(this.localDrawableRes);
        sb.append(", showHot=");
        sb.append(this.showHot);
        sb.append(", hotImgUrl=");
        sb.append(this.hotImgUrl);
        sb.append(", country_size=");
        sb.append(this.country_size);
        sb.append(", actionTarget=");
        sb.append(this.actionTarget);
        sb.append(", toast=");
        return z0.b(sb, this.toast, ')');
    }

    public final boolean useImageType() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "577843229")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("577843229", new Object[]{this})).booleanValue();
        }
        return hasImage() || hasColor();
    }

    public /* synthetic */ AISkuPropertyValue(String str, List list, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, String str8, List list2, Integer num, boolean z2, String str9, JSONObject jSONObject, String str10, String str11, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, list, str2, str3, str4, str5, str6, str7, z, str8, list2, (i & 2048) != 0 ? null : num, (i & 4096) != 0 ? false : z2, (i & 8192) != 0 ? null : str9, (i & 16384) != 0 ? null : jSONObject, (32768 & i) != 0 ? null : str10, (i & 65536) != 0 ? null : str11);
    }
}
