package com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.model.dataprocessor;

import android.net.Uri;
import android.taobao.windvane.extra.uc.u;
import android.taobao.windvane.jsbridge.api.b;
import androidx.core.app.q;
import com.aidc.immortal.a;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.aepageflash.model.PageFlashExtParam;
import com.aliexpress.android.aeaicart.ui.widget.choicebar.CartChoiceBarView;
import com.aliexpress.android.aehome.page.f;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.galaxy.datamodel.imp.GalaxyComponent;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.model.DefaultFloorTemplate;
import com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.model.FirstScreenFlashData;
import com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.model.FirstScreenFloorHelper;
import com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.model.FirstScreenFloors;
import com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.model.FirstScreenSavingFlashData;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import com.aliexpress.module.launcher.BaseInitApplication;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.y;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.Regex;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010 \u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J'\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\u0006\u0010\"\u001a\u00020\u00042\b\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010(¨\u0006*"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/legacy/detailbase/data/pageflash/model/dataprocessor/GalaxyFirstScreenFloorDataProcessor;", InitSecurityBridge.BLANK_STRING, "<init>", "()V", InitSecurityBridge.BLANK_STRING, "defaultUrl", InitSecurityBridge.BLANK_STRING, "skuImageSet", "Lcom/alibaba/fastjson/JSONArray;", "jsonArray", "Lkotlin/l;", "generateSkuImageJson", "(Ljava/lang/String;Ljava/util/Set;Lcom/alibaba/fastjson/JSONArray;)V", "id", "Lcom/aliexpress/android/moduleaidetail/legacy/detailbase/data/pageflash/model/DefaultFloorTemplate$TemplateObject;", "getDefaultFloor", "(Ljava/lang/String;)Lcom/aliexpress/android/moduleaidetail/legacy/detailbase/data/pageflash/model/DefaultFloorTemplate$TemplateObject;", "Lcom/aliexpress/android/moduleaidetail/legacy/detailbase/data/pageflash/model/FirstScreenFlashData;", AHEWrapperView.DATA, "Lcom/alibaba/fastjson/JSONObject;", "getBottomBarJson", "(Lcom/aliexpress/android/moduleaidetail/legacy/detailbase/data/pageflash/model/FirstScreenFlashData;)Lcom/alibaba/fastjson/JSONObject;", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/galaxy/common/model/IGalaxyComponent;", "generateComponentList", "(Lcom/aliexpress/android/moduleaidetail/legacy/detailbase/data/pageflash/model/FirstScreenFlashData;)Ljava/util/List;", "imageUrl", "getSkuImageItemJson", "(Ljava/lang/String;)Lcom/alibaba/fastjson/JSONObject;", "fieldsMap", InitSecurityBridge.BLANK_STRING, "isKr", "getPriceJsonObject", "(Lcom/alibaba/fastjson/JSONObject;Lcom/aliexpress/android/moduleaidetail/legacy/detailbase/data/pageflash/model/FirstScreenFlashData;Z)V", PhotoPickerActivity.BIZ_CODE, "Lcom/aliexpress/aepageflash/model/PageFlashExtParam;", "extParam", "generateDefaultEmptyData", "(Ljava/lang/String;Lcom/aliexpress/aepageflash/model/PageFlashExtParam;)Ljava/util/List;", "LOCAL_FLASH_PLACE_HOLDER_FLOOR", "Ljava/lang/String;", "LOCAL_FLASH_CUSTOM_RCMD_FLOOR", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class GalaxyFirstScreenFloorDataProcessor {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final GalaxyFirstScreenFloorDataProcessor INSTANCE = new GalaxyFirstScreenFloorDataProcessor();

    @NotNull
    private static final String LOCAL_FLASH_CUSTOM_RCMD_FLOOR = "_local_flash_custom_rcmd_floor";

    @NotNull
    private static final String LOCAL_FLASH_PLACE_HOLDER_FLOOR = "_ultron_local_flash_place_holder_floor";

    private GalaxyFirstScreenFloorDataProcessor() {
    }

    private final void generateSkuImageJson(String defaultUrl, Set<String> skuImageSet, JSONArray jsonArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1206344130")) {
            iSurgeon.surgeon$dispatch("1206344130", new Object[]{this, defaultUrl, skuImageSet, jsonArray});
            return;
        }
        if (skuImageSet != null) {
            for (String str : skuImageSet) {
                if (str != null && str.length() != 0) {
                    jsonArray.add(INSTANCE.getSkuImageItemJson(str));
                }
            }
        }
        if (jsonArray.isEmpty()) {
            jsonArray.add(getSkuImageItemJson(defaultUrl));
        }
    }

    private final JSONObject getBottomBarJson(FirstScreenFlashData data) {
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "723738864")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("723738864", new Object[]{this, data});
        }
        BaseInitApplication baseInitApplication = a.a;
        String string = baseInitApplication != null ? baseInitApplication.getString(2131890822) : null;
        BaseInitApplication baseInitApplication2 = a.a;
        String str = string;
        String string2 = baseInitApplication2 != null ? baseInitApplication2.getString(2131886987) : null;
        if (!i.a(e.q().g(), "KR") && !i.a(e.q().g(), "JP")) {
            z = false;
        }
        PageFlashExtParam extParams = data.getExtParams();
        if (i.a(extParams != null ? extParams.getFromType() : null, "nnGlobal")) {
            JSONObject fSLocalData = FirstScreenFloorHelper.INSTANCE.getFSLocalData();
            String string3 = fSLocalData != null ? fSLocalData.getString("nnBtnText") : null;
            if (string3 == null) {
                string3 = "Add to my picks";
            }
            String str2 = string3;
            if (z) {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObjectA = com.aliexpress.android.aeaicart.ui.a.a("islocalFakeData", "true");
                jSONObjectA.put("localFakeDataFromChannel", String.valueOf(i.a(data.getPageFlashBizCode(), "C-Detail-local")));
                jSONObjectA.put("bottomBarType", "nn_channel");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("preSaleOrder", "false");
                jSONObject2.put("prohibitQuickOrderAndAddToCart", "false");
                jSONObject2.put("quickOrder", "false");
                jSONObject2.put("wishItemCount", "1321");
                jSONObject2.put("wishState", "false");
                l lVar = l.a;
                JSONObject jSONObjectA2 = androidx.core.os.l.a(jSONObjectA, "extraInfo", jSONObject2, "highPriority", "true");
                jSONObjectA2.put("needMergeCart", "true");
                JSONObject jSONObjectA3 = androidx.core.os.l.a(jSONObjectA, "floatingStrip", jSONObjectA2, "buttonArrangement", "splited");
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObjectB = b.b("actionTarget", "https://campaign.aliexpress.com/wow/gcp/nn-upgrade/nn?wh_weex=true&wx_navbar_hidden=true&wx_navbar_transparent=true&ignoreNavigationBar=true&wx_statusbar_hidden=true", "bgEndColor", "#000000");
                jSONObjectB.put("bgStartColor", "#000000");
                JSONObject jSONObjectA4 = com.aliexpress.framework.pojo.b.a("type", "addToCart", "enable", "true", jSONObjectB);
                jSONObjectA4.put("pdpCartParams", b.b("prePriceInfo", "5%40dis%21KRW%21KRW%2043707%21KRW%2010000%21%21%21220.84%2150.53%21%402140f53817535022673676219e7017%2112000038984270896%21pdp%21KR%210%21%211%210", "sourceType", "570"));
                jSONObjectB.put("extraMap", jSONObjectA4);
                jSONObjectB.put("textColor", "#FFFFFE");
                jSONObjectB.put(AEDetailRichTextBannerItem.TYPE_TEXT, str2);
                jSONArray.add(jSONObjectB);
                jSONObjectA3.put("buttons", jSONArray);
                jSONObjectA3.put("maxPurchaseQuantity", "3");
                jSONObjectA3.put("showCoinPromotionMark", "false");
                jSONObjectA.put("right", jSONObjectA3);
                jSONObject.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, jSONObjectA);
                jSONObject.put("position", "footer");
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("scriptKey", "Galaxy_bottom_bar_202052");
                jSONObject.put("extension", jSONObject3);
                jSONObject.put(INoCaptchaComponent.status, CyPrCtPickerV2ResultParams.TYPE_NORMAL);
                jSONObject.put("compName", "galaxy_bottom_bar");
                return jSONObject;
            }
            JSONObject jSONObject4 = new JSONObject();
            JSONObject jSONObjectA5 = com.aliexpress.android.aeaicart.ui.a.a("islocalFakeData", "true");
            jSONObjectA5.put("localFakeDataFromChannel", String.valueOf(i.a(data.getPageFlashBizCode(), "C-Detail-local")));
            jSONObjectA5.put("bottomBarType", "nn_channel");
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("preSaleOrder", "false");
            jSONObject5.put("prohibitQuickOrderAndAddToCart", "false");
            jSONObject5.put("quickOrder", "false");
            jSONObject5.put("wishItemCount", "4081");
            jSONObject5.put("wishState", "false");
            l lVar2 = l.a;
            JSONObject jSONObjectA6 = androidx.core.os.l.a(jSONObjectA5, "extraInfo", jSONObject5, "highPriority", "true");
            jSONObjectA6.put("needMergeCart", "true");
            JSONObject jSONObjectA7 = androidx.core.os.l.a(jSONObjectA5, "floatingStrip", jSONObjectA6, "buttonArrangement", "merged");
            JSONArray jSONArray2 = new JSONArray();
            JSONObject jSONObjectB2 = b.b("actionTarget", "https://campaign.aliexpress.com/wow/gcp/nn-upgrade/nn?wh_weex=true&wx_navbar_hidden=true&wx_navbar_transparent=true&ignoreNavigationBar=true&wx_statusbar_hidden=true", "bgEndColor", "#000000");
            jSONObjectB2.put("bgStartColor", "#000000");
            JSONObject jSONObjectA8 = com.aliexpress.framework.pojo.b.a("type", "addToCart", "enable", "true", jSONObjectB2);
            jSONObjectA8.put("pdpCartParams", b.b("prePriceInfo", "5%40dis%21USD%21USD%205.42%21USD%202.39%21%21%2138.58%2117.01%21%402103244817535013864003753e6955%2112000037991716367%21pdp%21US%212877970108%21%211%210", "sourceType", "570"));
            jSONObjectB2.put("extraMap", jSONObjectA8);
            jSONObjectB2.put("textColor", "#FFFFFE");
            jSONObjectB2.put(AEDetailRichTextBannerItem.TYPE_TEXT, str2);
            jSONArray2.add(jSONObjectB2);
            jSONObjectA7.put("buttons", jSONArray2);
            jSONObjectA7.put("maxPurchaseQuantity", "20");
            jSONObjectA7.put("showCoinPromotionMark", "false");
            jSONObjectA5.put("right", jSONObjectA7);
            jSONObject4.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, jSONObjectA5);
            jSONObject4.put("position", "footer");
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("scriptKey", "Galaxy_bottom_bar_201961");
            jSONObject4.put("extension", jSONObject6);
            jSONObject4.put(INoCaptchaComponent.status, CyPrCtPickerV2ResultParams.TYPE_NORMAL);
            jSONObject4.put("compName", "galaxy_bottom_bar");
            return jSONObject4;
        }
        if (z) {
            JSONObject jSONObject7 = new JSONObject();
            JSONObject jSONObjectA9 = com.aliexpress.android.aeaicart.ui.a.a("islocalFakeData", "true");
            jSONObjectA9.put("localFakeDataFromChannel", String.valueOf(i.a(data.getPageFlashBizCode(), "C-Detail-local")));
            jSONObjectA9.put("bottomBarType", "choice3_daily");
            JSONObject jSONObject8 = new JSONObject();
            jSONObject8.put("quickOrder", "false");
            jSONObject8.put("wishState", "false");
            l lVar3 = l.a;
            JSONObject jSONObjectB3 = f.b(jSONObjectA9, jSONObject8, "extraInfo");
            JSONArray jSONArray3 = new JSONArray();
            JSONObject jSONObjectB4 = b.b("type", "store", "enable", "true");
            jSONObjectB4.put("extraMap", new JSONObject());
            jSONObjectB4.put(AEDetailRichTextBannerItem.TYPE_ICON, "https://ae-pic-a1.aliexpress-media.com/kf/S1a4260465a2f4f8eb24f56766a46f27d2/96x96.png");
            jSONArray3.add(jSONObjectB4);
            JSONObject jSONObject9 = new JSONObject();
            jSONObject9.put("type", "message");
            jSONObject9.put("enable", "true");
            jSONObject9.put("extraMap", new JSONObject());
            jSONObject9.put(AEDetailRichTextBannerItem.TYPE_ICON, "https://ae-pic-a1.aliexpress-media.com/kf/S401b1fb8046b4c14bc9c23807a1a26b5f/96x96.png");
            jSONArray3.add(jSONObject9);
            jSONObjectB3.put("buttons", jSONArray3);
            JSONObject jSONObjectA10 = androidx.core.os.l.a(jSONObjectA9, "left", jSONObjectB3, "buttonArrangement", "splited");
            JSONArray jSONArray4 = new JSONArray();
            JSONObject jSONObjectB5 = b.b("bgEndColor", "#FFFFFE", "bgStartColor", "#FFFFFE");
            JSONObject jSONObjectA11 = com.aliexpress.framework.pojo.b.a("type", "addToCart", "enable", "true", jSONObjectB5);
            JSONObject jSONObjectB6 = b.b("bgEndColor", "#191919", "bgStartColor", "#191919");
            jSONObjectB6.put("strokeColor", "#FFFFFE");
            jSONObjectB6.put("textColor", "#FFFFFE");
            jSONObjectA11.put("inverseColorMap", jSONObjectB6);
            jSONObjectB5.put("extraMap", jSONObjectA11);
            jSONObjectB5.put("strokeColor", "#000000");
            jSONObjectB5.put("textColor", "#000000");
            jSONObjectB5.put(AEDetailRichTextBannerItem.TYPE_TEXT, str);
            jSONArray4.add(jSONObjectB5);
            JSONObject jSONObject10 = new JSONObject();
            jSONObject10.put("bgEndColor", "#000000");
            jSONObject10.put("bgStartColor", "#000000");
            JSONObject jSONObjectA12 = com.aliexpress.framework.pojo.b.a("type", "buyNow", "enable", "true", jSONObject10);
            JSONObject jSONObjectB7 = b.b("bgEndColor", "#FFFFFE", "bgStartColor", "#FFFFFE");
            jSONObjectB7.put("strokeColor", "#FFFFFE");
            jSONObjectB7.put("textColor", "#000000");
            jSONObjectA12.put("inverseColorMap", jSONObjectB7);
            jSONObject10.put("extraMap", jSONObjectA12);
            jSONObject10.put("strokeColor", "#000000");
            jSONObject10.put("textColor", CommonSearchBar.FOREGROUND_LIGHT);
            jSONObject10.put(AEDetailRichTextBannerItem.TYPE_TEXT, string2);
            jSONArray4.add(jSONObject10);
            jSONObjectA10.put("buttons", jSONArray4);
            jSONObjectA10.put("showCoinPromotionMark", "false");
            jSONObjectA9.put("right", jSONObjectA10);
            jSONObject7.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, jSONObjectA9);
            jSONObject7.put("position", "footer");
            JSONObject jSONObject11 = new JSONObject();
            jSONObject11.put("scriptKey", "Galaxy_bottom_bar_202052");
            jSONObject7.put("extension", jSONObject11);
            jSONObject7.put(INoCaptchaComponent.status, CyPrCtPickerV2ResultParams.TYPE_NORMAL);
            jSONObject7.put("compName", "galaxy_bottom_bar");
            return jSONObject7;
        }
        if (z.a.d()) {
            JSONObject jSONObject12 = new JSONObject();
            JSONObject jSONObjectA13 = com.aliexpress.android.aeaicart.ui.a.a("islocalFakeData", "true");
            jSONObjectA13.put("localFakeDataFromChannel", String.valueOf(i.a(data.getPageFlashBizCode(), "C-Detail-local")));
            jSONObjectA13.put("bottomBarType", "choice3_daily");
            JSONObject jSONObject13 = new JSONObject();
            jSONObject13.put("quickOrder", "false");
            jSONObject13.put("wishState", "false");
            l lVar4 = l.a;
            JSONObject jSONObjectA14 = androidx.core.os.l.a(jSONObjectA13, "extraInfo", jSONObject13, "highPriority", "true");
            jSONObjectA14.put("needMergeCart", "true");
            JSONObject jSONObjectB8 = f.b(jSONObjectA13, jSONObjectA14, "floatingStrip");
            JSONArray jSONArray5 = new JSONArray();
            JSONObject jSONObjectB9 = b.b("type", "store", "enable", "true");
            jSONObjectB9.put("extraMap", new JSONObject());
            jSONObjectB9.put(AEDetailRichTextBannerItem.TYPE_ICON, "https://ae-pic-a1.aliexpress-media.com/kf/S1a4260465a2f4f8eb24f56766a46f27d2/96x96.png");
            jSONArray5.add(jSONObjectB9);
            JSONObject jSONObject14 = new JSONObject();
            jSONObject14.put("type", "message");
            jSONObject14.put("enable", "true");
            jSONObject14.put("extraMap", new JSONObject());
            jSONObject14.put(AEDetailRichTextBannerItem.TYPE_ICON, "https://ae-pic-a1.aliexpress-media.com/kf/S401b1fb8046b4c14bc9c23807a1a26b5f/96x96.png");
            jSONArray5.add(jSONObject14);
            jSONObjectB8.put("buttons", jSONArray5);
            JSONObject jSONObjectA15 = androidx.core.os.l.a(jSONObjectA13, "left", jSONObjectB8, "buttonArrangement", "merged");
            JSONArray jSONArray6 = new JSONArray();
            JSONObject jSONObjectB10 = b.b("bgEndColor", "#FEEBEF", "bgStartColor", "#FEEBEF");
            JSONObject jSONObjectA16 = com.aliexpress.framework.pojo.b.a("type", "addToCart", "enable", "true", jSONObjectB10);
            JSONObject jSONObjectB11 = b.b("bgEndColor", "#FEEBEF", "bgStartColor", "#FEEBEF");
            jSONObjectB11.put("strokeColor", "#FEEBEF");
            jSONObjectB11.put("textColor", "#F00633");
            jSONObjectA16.put("inverseColorMap", jSONObjectB11);
            jSONObjectB10.put("extraMap", jSONObjectA16);
            jSONObjectB10.put("strokeColor", "#F00633");
            jSONObjectB10.put("textColor", "#F00633");
            jSONObjectB10.put(AEDetailRichTextBannerItem.TYPE_TEXT, str);
            jSONArray6.add(jSONObjectB10);
            JSONObject jSONObject15 = new JSONObject();
            jSONObject15.put("bgEndColor", "#D3031C");
            jSONObject15.put("bgStartColor", "#D3031C");
            JSONObject jSONObjectA17 = com.aliexpress.framework.pojo.b.a("type", "buyNow", "enable", "true", jSONObject15);
            JSONObject jSONObjectB12 = b.b("bgEndColor", "#D3031C", "bgStartColor", "#D3031C");
            jSONObjectB12.put("strokeColor", "#D3031C");
            jSONObjectB12.put("textColor", "#FFFFFE");
            jSONObjectA17.put("inverseColorMap", jSONObjectB12);
            jSONObject15.put("extraMap", jSONObjectA17);
            jSONObject15.put("textColor", "#FFFFFE");
            jSONObject15.put(AEDetailRichTextBannerItem.TYPE_TEXT, string2);
            jSONArray6.add(jSONObject15);
            jSONObjectA15.put("buttons", jSONArray6);
            jSONObjectA15.put("showCoinPromotionMark", "false");
            jSONObjectA13.put("right", jSONObjectA15);
            jSONObject12.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, jSONObjectA13);
            jSONObject12.put("position", "footer");
            JSONObject jSONObject16 = new JSONObject();
            jSONObject16.put("scriptKey", "Galaxy_bottom_bar_201961");
            jSONObject12.put("extension", jSONObject16);
            jSONObject12.put(INoCaptchaComponent.status, CyPrCtPickerV2ResultParams.TYPE_NORMAL);
            jSONObject12.put("compName", "galaxy_bottom_bar");
            return jSONObject12;
        }
        JSONObject jSONObject17 = new JSONObject();
        JSONObject jSONObjectA18 = com.aliexpress.android.aeaicart.ui.a.a("islocalFakeData", "true");
        jSONObjectA18.put("localFakeDataFromChannel", String.valueOf(i.a(data.getPageFlashBizCode(), "C-Detail-local")));
        jSONObjectA18.put("bottomBarType", "choice3_daily");
        JSONObject jSONObject18 = new JSONObject();
        jSONObject18.put("quickOrder", "false");
        jSONObject18.put("wishState", "false");
        l lVar5 = l.a;
        JSONObject jSONObjectA19 = androidx.core.os.l.a(jSONObjectA18, "extraInfo", jSONObject18, "highPriority", "true");
        jSONObjectA19.put("needMergeCart", "true");
        JSONObject jSONObjectB13 = f.b(jSONObjectA18, jSONObjectA19, "floatingStrip");
        JSONArray jSONArray7 = new JSONArray();
        JSONObject jSONObjectB14 = b.b("type", "store", "enable", "true");
        jSONObjectB14.put("extraMap", new JSONObject());
        jSONObjectB14.put(AEDetailRichTextBannerItem.TYPE_ICON, "https://ae-pic-a1.aliexpress-media.com/kf/S1a4260465a2f4f8eb24f56766a46f27d2/96x96.png");
        jSONArray7.add(jSONObjectB14);
        JSONObject jSONObject19 = new JSONObject();
        jSONObject19.put("type", "message");
        jSONObject19.put("enable", "true");
        jSONObject19.put("extraMap", new JSONObject());
        jSONObject19.put(AEDetailRichTextBannerItem.TYPE_ICON, "https://ae-pic-a1.aliexpress-media.com/kf/S401b1fb8046b4c14bc9c23807a1a26b5f/96x96.png");
        jSONArray7.add(jSONObject19);
        jSONObjectB13.put("buttons", jSONArray7);
        JSONObject jSONObjectA20 = androidx.core.os.l.a(jSONObjectA18, "left", jSONObjectB13, "buttonArrangement", "splited");
        JSONArray jSONArray8 = new JSONArray();
        JSONObject jSONObjectB15 = b.b("bgEndColor", "#FFFFFE", "bgStartColor", "#FFFFFE");
        JSONObject jSONObjectA21 = com.aliexpress.framework.pojo.b.a("type", "addToCart", "enable", "true", jSONObjectB15);
        JSONObject jSONObjectB16 = b.b("bgEndColor", "#FFFFFE", "bgStartColor", "#FFFFFE");
        jSONObjectB16.put("strokeColor", "#FFFFFE");
        jSONObjectB16.put("textColor", "#000000");
        jSONObjectA21.put("inverseColorMap", jSONObjectB16);
        jSONObjectB15.put("extraMap", jSONObjectA21);
        jSONObjectB15.put("strokeColor", "#000000");
        jSONObjectB15.put("textColor", "#000000");
        jSONObjectB15.put(AEDetailRichTextBannerItem.TYPE_TEXT, str);
        jSONArray8.add(jSONObjectB15);
        JSONObject jSONObject20 = new JSONObject();
        jSONObject20.put("bgEndColor", "#D3031C");
        jSONObject20.put("bgStartColor", "#D3031C");
        JSONObject jSONObjectA22 = com.aliexpress.framework.pojo.b.a("type", "buyNow", "enable", "true", jSONObject20);
        JSONObject jSONObjectB17 = b.b("bgEndColor", "#D3031C", "bgStartColor", "#D3031C");
        jSONObjectB17.put("strokeColor", "#D3031C");
        jSONObjectB17.put("textColor", "#FFFFFE");
        jSONObjectA22.put("inverseColorMap", jSONObjectB17);
        jSONObject20.put("extraMap", jSONObjectA22);
        jSONObject20.put("textColor", "#FFFFFE");
        jSONObject20.put(AEDetailRichTextBannerItem.TYPE_TEXT, string2);
        jSONArray8.add(jSONObject20);
        jSONObjectA20.put("buttons", jSONArray8);
        jSONObjectA20.put("showCoinPromotionMark", "false");
        jSONObjectA18.put("right", jSONObjectA20);
        jSONObject17.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, jSONObjectA18);
        jSONObject17.put("position", "footer");
        JSONObject jSONObject21 = new JSONObject();
        jSONObject21.put("scriptKey", "Galaxy_bottom_bar_201961");
        jSONObject17.put("extension", jSONObject21);
        jSONObject17.put(INoCaptchaComponent.status, CyPrCtPickerV2ResultParams.TYPE_NORMAL);
        jSONObject17.put("compName", "galaxy_bottom_bar");
        return jSONObject17;
    }

    private final DefaultFloorTemplate.TemplateObject getDefaultFloor(String id) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "366061767")) {
            return (DefaultFloorTemplate.TemplateObject) iSurgeon.surgeon$dispatch("366061767", new Object[]{this, id});
        }
        if (!com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.b.a.h()) {
            return null;
        }
        try {
            return DefaultFloorTemplate.INSTANCE.getFloorTemplate(id);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:102:0x02d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:104:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:106:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:108:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:109:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:112:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:113:0x031d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0325  */
    /* JADX WARN: Code duplicated, block: B:116:0x0341  */
    /* JADX WARN: Code duplicated, block: B:117:0x0350  */
    /* JADX WARN: Code duplicated, block: B:119:0x0359  */
    /* JADX WARN: Code duplicated, block: B:121:0x0370  */
    /* JADX WARN: Code duplicated, block: B:122:0x037f  */
    /* JADX WARN: Code duplicated, block: B:134:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:137:0x03c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:138:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:139:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:140:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:143:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:145:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:146:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:147:0x0418  */
    /* JADX WARN: Code duplicated, block: B:150:0x0425 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:151:0x0427  */
    /* JADX WARN: Code duplicated, block: B:152:0x042c  */
    /* JADX WARN: Code duplicated, block: B:153:0x0467  */
    /* JADX WARN: Code duplicated, block: B:156:0x0472  */
    /* JADX WARN: Code duplicated, block: B:157:0x0476  */
    /* JADX WARN: Code duplicated, block: B:160:0x0481 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:161:0x0483  */
    /* JADX WARN: Code duplicated, block: B:162:0x048d  */
    /* JADX WARN: Code duplicated, block: B:163:0x0494  */
    /* JADX WARN: Code duplicated, block: B:166:0x04a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:167:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:168:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:169:0x04da  */
    /* JADX WARN: Code duplicated, block: B:172:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:174:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:175:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:176:0x0525 A[PHI: r10
      0x0525: PHI (r10v24 java.lang.String) = 
      (r10v18 java.lang.String)
      (r10v19 java.lang.String)
      (r10v19 java.lang.String)
      (r10v20 java.lang.String)
      (r10v20 java.lang.String)
      (r10v21 java.lang.String)
      (r10v21 java.lang.String)
      (r10v22 java.lang.String)
      (r10v23 java.lang.String)
      (r10v25 java.lang.String)
     binds: [B:194:0x064d, B:190:0x05fd, B:192:0x0601, B:186:0x05a6, B:188:0x05a9, B:182:0x0558, B:184:0x055b, B:178:0x0532, B:175:0x04f8, B:180:0x0535] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:177:0x0529  */
    /* JADX WARN: Code duplicated, block: B:180:0x0535 A[PHI: r10
      0x0535: PHI (r10v25 java.lang.String) = (r10v22 java.lang.String), (r10v26 java.lang.String) binds: [B:178:0x0532, B:156:0x0472] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:181:0x054f  */
    /* JADX WARN: Code duplicated, block: B:184:0x055b  */
    /* JADX WARN: Code duplicated, block: B:185:0x0595  */
    /* JADX WARN: Code duplicated, block: B:188:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:189:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:192:0x0601  */
    /* JADX WARN: Code duplicated, block: B:193:0x0644  */
    /* JADX WARN: Code duplicated, block: B:196:0x0651  */
    /* JADX WARN: Code duplicated, block: B:197:0x065a  */
    /* JADX WARN: Code duplicated, block: B:198:0x0665  */
    /* JADX WARN: Code duplicated, block: B:201:0x067b  */
    /* JADX WARN: Code duplicated, block: B:204:0x06c2  */
    /* JADX WARN: Code duplicated, block: B:206:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:207:0x06cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:208:0x06cd  */
    /* JADX WARN: Code duplicated, block: B:209:0x06d3  */
    /* JADX WARN: Code duplicated, block: B:212:0x06df  */
    /* JADX WARN: Code duplicated, block: B:214:0x06ea  */
    /* JADX WARN: Code duplicated, block: B:216:0x06f4  */
    /* JADX WARN: Code duplicated, block: B:217:0x06f9  */
    /* JADX WARN: Code duplicated, block: B:233:0x074e  */
    /* JADX WARN: Code duplicated, block: B:235:0x0752  */
    /* JADX WARN: Code duplicated, block: B:238:0x075d  */
    /* JADX WARN: Code duplicated, block: B:239:0x075f  */
    /* JADX WARN: Code duplicated, block: B:241:0x078a  */
    /* JADX WARN: Code duplicated, block: B:65:0x0205  */
    /* JADX WARN: Code duplicated, block: B:68:0x020b  */
    /* JADX WARN: Code duplicated, block: B:71:0x0215  */
    /* JADX WARN: Code duplicated, block: B:72:0x021c  */
    /* JADX WARN: Code duplicated, block: B:75:0x0226 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x0228  */
    /* JADX WARN: Code duplicated, block: B:77:0x0232  */
    /* JADX WARN: Code duplicated, block: B:79:0x0240 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0242  */
    /* JADX WARN: Code duplicated, block: B:81:0x024a  */
    /* JADX WARN: Code duplicated, block: B:84:0x0266  */
    /* JADX WARN: Code duplicated, block: B:85:0x026e  */
    /* JADX WARN: Code duplicated, block: B:86:0x027c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0286  */
    /* JADX WARN: Code duplicated, block: B:90:0x028f  */
    /* JADX WARN: Code duplicated, block: B:93:0x029c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x029e  */
    /* JADX WARN: Code duplicated, block: B:98:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:99:0x02c6  */
    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final List<IGalaxyComponent> generateComponentList(@Nullable FirstScreenFlashData data) {
        DefaultFloorTemplate.TemplateObject defaultFloor;
        Map<String, JSONObject> containerInfoMap;
        List<String> list;
        HashMap<String, Object> customParam;
        HashMap<String, Object> customParam2;
        HashMap<String, Object> customParam3;
        PageFlashExtParam extParams;
        String str;
        Object objA;
        Object objN;
        String str2;
        Object obj;
        Object obj2;
        ArrayList arrayList;
        Map<String, JSONObject> map;
        String str3;
        String str4;
        String str5;
        String str6;
        String mainImageHeight;
        String mainImageWidth;
        JSONObject fSLocalData;
        PageFlashExtParam extParams2;
        String fromType;
        boolean z;
        boolean z2;
        JSONObject fSLocalData2;
        com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.b.a aVar;
        String string;
        boolean z3;
        ArrayList arrayList2;
        String str7;
        String str8;
        String str9;
        String str10;
        Object obj3;
        IGalaxyComponent iGalaxyComponent;
        String type;
        IGalaxyComponent iGalaxyComponent2;
        JSONObject jSONObject;
        String str11;
        JSONObject jSONObject2;
        HashMap<String, Object> customParam4;
        FirstScreenFlashData firstScreenFlashData = data;
        String str12 = IGlobalHouyiService.Constant.TYPE_AHE;
        String str13 = AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS;
        String str14 = "8";
        String str15 = " ";
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "544578313")) {
            return (List) iSurgeon.surgeon$dispatch("544578313", new Object[]{this, firstScreenFlashData});
        }
        if ((firstScreenFlashData != null ? firstScreenFlashData.getFirstScreenSavingFlashData() : null) == null) {
            return null;
        }
        FirstScreenSavingFlashData firstScreenSavingFlashData = firstScreenFlashData.getFirstScreenSavingFlashData();
        String imageUrl = firstScreenSavingFlashData != null ? firstScreenSavingFlashData.getImageUrl() : null;
        if (imageUrl == null || imageUrl.length() == 0) {
            return null;
        }
        FirstScreenSavingFlashData firstScreenSavingFlashData2 = firstScreenFlashData.getFirstScreenSavingFlashData();
        i.c(firstScreenSavingFlashData2);
        String strK = com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.b.a.k(firstScreenSavingFlashData2);
        PageFlashExtParam extParams3 = firstScreenFlashData.getExtParams();
        boolean zA = (extParams3 == null || (customParam4 = extParams3.getCustomParam()) == null) ? false : i.a(customParam4.get(FirstScreenFlashData.LOCAL_FLASH_MINI_DETAIL), Boolean.TRUE);
        String strValueOf = String.valueOf(strK);
        FirstScreenFloors fSFloor = FirstScreenFloorHelper.INSTANCE.getFSFloor(strValueOf);
        List<String> floorList = fSFloor != null ? fSFloor.getFloorList() : null;
        List<String> list2 = floorList;
        if ((list2 == null || list2.isEmpty()) && (defaultFloor = INSTANCE.getDefaultFloor(strValueOf)) != null) {
            if (defaultFloor.getTemplateList().isEmpty()) {
                containerInfoMap = null;
            } else {
                floorList = defaultFloor.getTemplateList();
                containerInfoMap = defaultFloor.getContainerInfoMap();
            }
            l lVar = l.a;
        } else {
            containerInfoMap = null;
        }
        if (fSFloor == null || (list = floorList) == null || list.isEmpty()) {
            return null;
        }
        Map<String, JSONObject> floorContainerInfoMap = containerInfoMap == null ? fSFloor.getFloorContainerInfoMap() : containerInfoMap;
        ArrayList arrayList3 = new ArrayList();
        Iterator it = floorList.iterator();
        while (it.hasNext()) {
            String str16 = (String) it.next();
            JSONObject jSONObject3 = new JSONObject();
            FirstScreenSavingFlashData firstScreenSavingFlashData3 = firstScreenSavingFlashData2;
            JSONObject jSONObject4 = new JSONObject();
            Map<String, JSONObject> map2 = containerInfoMap;
            boolean z4 = zA;
            Iterator it2 = it;
            List listM = w.M(str16, new String[]{"_"}, 0, 6);
            boolean zO0 = z.a.o0();
            int size = listM.size();
            Object obj4 = InitSecurityBridge.BLANK_STRING;
            if (size >= 3) {
                str = str16;
                if (new Regex("\\d{4}").matches((CharSequence) androidx.appcompat.view.menu.a.a(2, listM)) && new Regex("\\d{6}").matches((CharSequence) androidx.appcompat.view.menu.a.a(1, listM))) {
                    List list3 = listM;
                    String strN = y.N(y.f0(list3, listM.size() - 2), "_", (String) null, (String) null, (kv1.l) null, 62);
                    objN = y.N(y.f0(list3, listM.size() - 1), "_", (String) null, (String) null, (kv1.l) null, 62);
                    objA = androidx.appcompat.view.menu.a.a(1, listM);
                    str2 = strN;
                }
                obj = objA;
                obj2 = objN;
                arrayList = arrayList3;
                map = floorContainerInfoMap;
                str3 = str12;
                str4 = str13;
                str5 = str14;
                str6 = str15;
                switch (str2.hashCode()) {
                    case -2031133137:
                        data = firstScreenFlashData;
                        str6 = str6;
                        if (str2.equals("galaxy_sku_clothes_kr")) {
                            Set<String> skuImageSet = firstScreenSavingFlashData3.getSkuImageSet();
                            JSONArray jSONArray = new JSONArray();
                            JSONObject jSONObject5 = new JSONObject();
                            JSONArray jSONArray2 = new JSONArray();
                            INSTANCE.generateSkuImageJson(firstScreenSavingFlashData3.getImageUrl(), skuImageSet, jSONArray2);
                            l lVar2 = l.a;
                            jSONObject5.put("propValues", jSONArray2);
                            jSONArray.add(jSONObject5);
                            JSONObject jSONObject6 = new JSONObject();
                            jSONObject6.put("propValues", new JSONArray());
                            jSONArray.add(jSONObject6);
                            jSONObject4.put("localFakeSkuData", jSONArray);
                            jSONObject4.put("imageUrl", firstScreenSavingFlashData3.getImageUrl());
                            jSONObject4.put("analyzingImages", "true");
                        }
                        z = false;
                        z2 = false;
                        z3 = false;
                        break;
                    case -1944965046:
                        data = firstScreenFlashData;
                        str6 = str6;
                        str2.equals("galaxy_main_sku_nonselectable");
                        z = false;
                        z2 = false;
                        z3 = false;
                        break;
                    case -1300108730:
                        str6 = str6;
                        if (str2.equals("galaxy_price_banner_kr_v2")) {
                            data = data;
                            INSTANCE.getPriceJsonObject(jSONObject4, data, true);
                        } else {
                            data = data;
                        }
                        z = false;
                        z2 = false;
                        z3 = false;
                        break;
                    case -1256781757:
                        str6 = str6;
                        if (str2.equals("galaxy_sku_kr_revision_new")) {
                            Set<String> skuImageSet2 = firstScreenSavingFlashData3.getSkuImageSet();
                            JSONArray jSONArray3 = new JSONArray();
                            JSONObject jSONObject7 = new JSONObject();
                            JSONArray jSONArray4 = new JSONArray();
                            INSTANCE.generateSkuImageJson(firstScreenSavingFlashData3.getImageUrl(), skuImageSet2, jSONArray4);
                            l lVar3 = l.a;
                            jSONObject7.put("propValues", jSONArray4);
                            jSONArray3.add(jSONObject7);
                            JSONObject jSONObject8 = new JSONObject();
                            jSONObject8.put("propValues", new JSONArray());
                            jSONArray3.add(jSONObject8);
                            jSONObject4.put("localFakeSkuData", jSONArray3);
                            jSONObject4.put("imageUrl", firstScreenSavingFlashData3.getImageUrl());
                            jSONObject4.put("analyzingImages", "true");
                        }
                        data = data;
                        z = false;
                        z2 = false;
                        z3 = false;
                        break;
                    case -1102291609:
                        str6 = str6;
                        if (str2.equals("galaxy_main_sku_tile")) {
                            Set<String> skuImageSet3 = firstScreenSavingFlashData3.getSkuImageSet();
                            JSONArray jSONArray5 = new JSONArray();
                            JSONObject jSONObject9 = new JSONObject();
                            JSONArray jSONArray6 = new JSONArray();
                            INSTANCE.generateSkuImageJson(firstScreenSavingFlashData3.getImageUrl(), skuImageSet3, jSONArray6);
                            l lVar4 = l.a;
                            jSONObject9.put("propValues", jSONArray6);
                            jSONArray5.add(jSONObject9);
                            JSONObject jSONObject10 = new JSONObject();
                            jSONObject10.put("propValues", new JSONArray());
                            jSONArray5.add(jSONObject10);
                            jSONObject4.put("localFakeSkuData", jSONArray5);
                            jSONObject4.put("imageUrl", firstScreenSavingFlashData3.getImageUrl());
                            jSONObject4.put("analyzingImages", "true");
                        }
                        data = data;
                        z = false;
                        z2 = false;
                        z3 = false;
                        break;
                    case -1005392975:
                        str6 = str6;
                        if (str2.equals("galaxy_main_sku_pic")) {
                            Set<String> skuImageSet4 = firstScreenSavingFlashData3.getSkuImageSet();
                            JSONArray jSONArray7 = new JSONArray();
                            JSONObject jSONObject11 = new JSONObject();
                            JSONArray jSONArray8 = new JSONArray();
                            INSTANCE.generateSkuImageJson(firstScreenSavingFlashData3.getImageUrl(), skuImageSet4, jSONArray8);
                            l lVar5 = l.a;
                            jSONObject11.put("propValues", jSONArray8);
                            jSONArray7.add(jSONObject11);
                            jSONObject4.put("localFakeSkuData", jSONArray7);
                            jSONObject4.put("imageUrl", firstScreenSavingFlashData3.getImageUrl());
                            jSONObject4.put("analyzingImages", "true");
                        }
                        data = data;
                        z = false;
                        z2 = false;
                        z3 = false;
                        break;
                    case -794807560:
                        str6 = str6;
                        if (str2.equals("ahe$galaxy_star_sold")) {
                            jSONObject4.put("rating", firstScreenSavingFlashData3.getStarRating());
                            jSONObject4.put("separator", "౹");
                            jSONObject4.put("otherText", str6);
                        }
                        data = data;
                        z = false;
                        z2 = false;
                        z3 = false;
                        break;
                    case -437522563:
                        if (str2.equals("ahe$galaxy_coupon_block")) {
                            if (zO0) {
                                JSONObject jSONObject12 = new JSONObject();
                                JSONObject jSONObjectA = u.a("endColor", "#FEF3F5", "arrowColor", "#F00633");
                                JSONArray jSONArray9 = new JSONArray();
                                str6 = str6;
                                JSONObject jSONObjectA2 = u.a(AEDetailRichTextBannerItem.TYPE_ICON, "https://ae-pic-a1.aliexpress-media.com/kf/S98a18bcd33c34d28a0e5276b0aa20f48e/64x64.png", AEDetailRichTextBannerItem.TYPE_TEXT, str6);
                                l lVar6 = l.a;
                                jSONArray9.add(jSONObjectA2);
                                jSONObjectA.put("couponBlockViews", jSONArray9);
                                jSONObjectA.put("startColor", "#FEF3F5");
                                jSONObject12.put("couponBlockView", jSONObjectA);
                                jSONObject4.putAll(jSONObject12);
                                data = data;
                                z = false;
                                z2 = false;
                                z3 = false;
                            } else {
                                jSONObject4.put("bgColor", "#FEF3F5");
                                z = true;
                                z2 = false;
                                z3 = false;
                            }
                        }
                        data = data;
                        str6 = str6;
                        z = false;
                        z2 = false;
                        z3 = false;
                        break;
                    case -398011954:
                        if (str2.equals("ahe$galaxy_kr_coupon_merge")) {
                            if (zO0) {
                                jSONObject4.put("bgColor", "#F5F5F5");
                                z = true;
                                z2 = false;
                                z3 = false;
                            } else {
                                JSONObject jSONObjectA3 = u.a("startColor", "#F5F5F5", "endColor", "#F5F5F5");
                                jSONObjectA3.put("arrowColor", "#191919");
                                JSONArray jSONArray10 = new JSONArray();
                                JSONObject jSONObject13 = new JSONObject();
                                jSONObject13.put(AEDetailRichTextBannerItem.TYPE_ICON, CartChoiceBarView.spaceAfterAmount);
                                jSONObject13.put(AEDetailRichTextBannerItem.TYPE_TEXT, "                                              ");
                                jSONArray10.add(jSONObject13);
                                jSONObjectA3.put("couponBlockViews", jSONArray10);
                                jSONObject4.putAll(jSONObjectA3);
                            }
                        }
                        data = data;
                        str6 = str6;
                        z = false;
                        z2 = false;
                        z3 = false;
                        break;
                    case -253633767:
                        if (str2.equals("ahe$galaxy_price_extend")) {
                            if (zO0) {
                                jSONObject4.put("bgColor", "#00000000");
                                jSONObject4.put("height", "5");
                                z = true;
                                z2 = false;
                                z3 = false;
                            } else {
                                jSONObject4.put(AEDetailRichTextBannerItem.TYPE_TEXT, "                          ");
                            }
                        }
                        data = data;
                        str6 = str6;
                        z = false;
                        z2 = false;
                        z3 = false;
                        break;
                    case -183863348:
                        if (str2.equals("ahe$galaxy_kr_rating")) {
                            str6 = str6;
                            jSONObject4.put("rating", firstScreenSavingFlashData3.getStarRating());
                            jSONObject4.put("separator", "౹");
                            jSONObject4.put("otherText", str6);
                            data = data;
                            z = false;
                            z2 = false;
                            z3 = false;
                        }
                        data = data;
                        str6 = str6;
                        z = false;
                        z2 = false;
                        z3 = false;
                        break;
                    case 189577544:
                        if (str2.equals("ahe$galaxy_non_coupon_interest")) {
                            if (zO0) {
                                jSONObject4.put("bgColor", "#F5F5F5");
                                z = true;
                                z2 = false;
                                z3 = false;
                            } else {
                                JSONObject jSONObject14 = new JSONObject();
                                JSONObject jSONObject15 = new JSONObject();
                                JSONObject jSONObjectA4 = u.a("bgImg", "https://ae-pic-a1.aliexpress-media.com/kf/S39ed2814e59248a2ba5e51f94b22e7e5t/750x56.png", "icon1", "https://ae-pic-a1.aliexpress-media.com/kf/S739c133a7e914b07a610d555a3de0183Y/151x24.png");
                                jSONObjectA4.put("actionTarget1", "https://m.aliexpress.com/app/w/halfscreenwebview.htm?isTransparent=true&url=https%3A%2F%2Fm.aliexpress.com%2Fp%2Fprime-h5%2Fbuildorder.html%3Fsource%3Dpdp ");
                                jSONObjectA4.put(AEDetailRichTextBannerItem.TYPE_TEXT, "<span style=\"color: #FD384F;\">                                                                                                                                                               </span>");
                                l lVar7 = l.a;
                                jSONObject15.put("primeMindInfo", jSONObjectA4);
                                jSONObject14.put("vip", jSONObject15);
                                jSONObject4.putAll(jSONObject14);
                            }
                        }
                        data = data;
                        str6 = str6;
                        z = false;
                        z2 = false;
                        z3 = false;
                        break;
                    case 215436818:
                        if (str2.equals("ahe$galaxy_kr_interest_merge")) {
                            if (zO0) {
                                jSONObject4.put("bgColor", "#F2F6F8");
                                z = true;
                                z2 = false;
                                z3 = false;
                            } else {
                                JSONObject jSONObject16 = new JSONObject();
                                JSONArray jSONArray11 = new JSONArray();
                                JSONObject jSONObjectA5 = u.a("backgroundColor", "#F2F6F8", AEDetailRichTextBannerItem.TYPE_TEXT, "<span style=\"color: #455878;\">      </span>");
                                l lVar8 = l.a;
                                jSONArray11.add(jSONObjectA5);
                                jSONObject16.put("interestList", jSONArray11);
                                jSONObject4.putAll(jSONObject16);
                            }
                        }
                        data = data;
                        str6 = str6;
                        z = false;
                        z2 = false;
                        z3 = false;
                        break;
                    case 684537969:
                        if (str2.equals("ahe$galaxy_rank_kr")) {
                            if (zO0) {
                                jSONObject4.put("bgColor", "#F5F5F5");
                                jSONObject4.put("height", "10");
                                jSONObject4.put("width", "40");
                                z = true;
                                z2 = false;
                                z3 = false;
                            } else {
                                JSONObject jSONObjectA6 = u.a("backgroundColor", "#FFE5C3", "type", "selection");
                                jSONObjectA6.put("backgroundImageUrl", "https://ae-pic-a1.aliexpress-media.com/kf/S01ecf62d241d4be79288df7fe222f608y.png");
                                jSONObjectA6.put(AEDetailRichTextBannerItem.TYPE_TEXT, "<font color=\"#631E01\">                                                                                                                                                                          </font>");
                                l lVar9 = l.a;
                                jSONObject4.putAll(jSONObjectA6);
                            }
                        }
                        data = data;
                        str6 = str6;
                        z = false;
                        z2 = false;
                        z3 = false;
                        break;
                    case 900743151:
                        if (str2.equals("galaxy_main_header_pic")) {
                            jSONObject4.put("showLongImage", "false");
                            if (com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.b.a.f()) {
                                jSONObject4.put("fakeMainPicWidth", firstScreenSavingFlashData3.getMainImageWidth());
                                jSONObject4.put("fakeMainPicHeight", firstScreenSavingFlashData3.getMainImageHeight());
                            } else {
                                mainImageHeight = firstScreenSavingFlashData3.getMainImageHeight();
                                if (mainImageHeight != null && mainImageHeight.length() != 0 && (mainImageWidth = firstScreenSavingFlashData3.getMainImageWidth()) != null && mainImageWidth.length() != 0) {
                                    jSONObject4.put("fakeMainPicWidth", 750);
                                    jSONObject4.put("fakeMainPicHeight", 750);
                                }
                            }
                            jSONObject4.put("previewLocalImageUrl", firstScreenSavingFlashData3.getImageUrl());
                        }
                        data = data;
                        str6 = str6;
                        z = false;
                        z2 = false;
                        z3 = false;
                        break;
                    case 1101720431:
                        if (str2.equals("ahe$galaxy_main_mind")) {
                            if (z4) {
                                z = false;
                                z2 = true;
                                z3 = false;
                                break;
                            } else {
                                fSLocalData = FirstScreenFloorHelper.INSTANCE.getFSLocalData();
                                if (fSLocalData != null) {
                                    extParams2 = data.getExtParams();
                                    if (extParams2 != null) {
                                        fromType = extParams2.getFromType();
                                    } else {
                                        fromType = null;
                                    }
                                    if (i.a(fromType, "brand")) {
                                        jSONObject4.put(AEDetailRichTextBannerItem.TYPE_ICON, com.alibaba.fastjson.serializer.a.a(fSLocalData, "brandBgImage", jSONObject4, "bgUrl", "brandIcon"));
                                        jSONObject4.put("textColor", com.alibaba.fastjson.serializer.a.a(fSLocalData, "brandContent", jSONObject4, "content", "brandTextColor"));
                                    } else if (firstScreenSavingFlashData3.isChoice()) {
                                        jSONObject4.put(AEDetailRichTextBannerItem.TYPE_ICON, com.alibaba.fastjson.serializer.a.a(fSLocalData, "choiceBgImage", jSONObject4, "bgUrl", "choiceIcon"));
                                        jSONObject4.put("textColor", com.alibaba.fastjson.serializer.a.a(fSLocalData, "choiceContent", jSONObject4, "content", "choiceTextColor"));
                                    } else {
                                        jSONObject4.put("content", com.alibaba.fastjson.serializer.a.a(fSLocalData, "popBgImage", jSONObject4, "bgUrl", "popContent"));
                                    }
                                }
                            }
                        }
                        data = data;
                        str6 = str6;
                        z = false;
                        z2 = false;
                        z3 = false;
                        break;
                    case 1101861705:
                        if (str2.equals("ahe$galaxy_main_rank")) {
                            if (zO0) {
                                jSONObject4.put("bgColor", "#00000000");
                                jSONObject4.put("height", "10");
                                jSONObject4.put("width", "40");
                                z = true;
                                z2 = false;
                                z3 = false;
                            } else {
                                JSONObject jSONObjectA7 = u.a("backgroundColor", "#FFE5C3", "type", "selection");
                                jSONObjectA7.put("backgroundImageUrl", "https://ae-pic-a1.aliexpress-media.com/kf/S01ecf62d241d4be79288df7fe222f608y.png");
                                jSONObjectA7.put(AEDetailRichTextBannerItem.TYPE_TEXT, "<font color=\"#631E01\">                                                                                                                                                                        </font>");
                                l lVar10 = l.a;
                                jSONObject4.putAll(jSONObjectA7);
                            }
                        }
                        data = data;
                        str6 = str6;
                        z = false;
                        z2 = false;
                        z3 = false;
                        break;
                    case 1269089505:
                        if (str2.equals("galaxy_main_title")) {
                            jSONObject4.put(AEDetailRichTextBannerItem.TYPE_TEXT, firstScreenSavingFlashData3.getTitle());
                        }
                        data = firstScreenFlashData;
                        str6 = str6;
                        z = false;
                        z2 = false;
                        z3 = false;
                        break;
                    case 1422400943:
                        if (str2.equals("galaxy_main_expression")) {
                            if (z4) {
                                data = firstScreenFlashData;
                                str6 = str6;
                                z = false;
                                z2 = false;
                                z3 = true;
                                break;
                            } else {
                                fSLocalData2 = FirstScreenFloorHelper.INSTANCE.getFSLocalData();
                                aVar = com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.b.a;
                                if (aVar.i()) {
                                    if (fSLocalData2 != null) {
                                        string = fSLocalData2.getString("shippingIcon");
                                    } else {
                                        string = null;
                                    }
                                    jSONObject4.put("fakeIcon", string);
                                    jSONObject4.put("needShipInfo", "true");
                                    if (i.a(aVar.l(), "KR")) {
                                        jSONObject4.put("fakeTitleColor", aVar.g());
                                    } else {
                                        jSONObject4.put("fakeTitleColor", aVar.e());
                                        jSONObject4.put("fakeTitleBold", "true");
                                    }
                                }
                            }
                        }
                        data = firstScreenFlashData;
                        str6 = str6;
                        z = false;
                        z2 = false;
                        z3 = false;
                        break;
                    case 2097715257:
                        if (str2.equals("galaxy_main_price_banner")) {
                            INSTANCE.getPriceJsonObject(jSONObject4, firstScreenFlashData, false);
                        }
                        data = firstScreenFlashData;
                        str6 = str6;
                        z = false;
                        z2 = false;
                        z3 = false;
                        break;
                    default:
                        data = firstScreenFlashData;
                        str6 = str6;
                        z = false;
                        z2 = false;
                        z3 = false;
                        break;
                }
                if (z3) {
                    arrayList2 = arrayList;
                    floorContainerInfoMap = map;
                    str7 = str3;
                    str8 = str4;
                    str14 = str5;
                } else {
                    if (z) {
                        str9 = LOCAL_FLASH_PLACE_HOLDER_FLOOR;
                        String str17 = str9;
                        str10 = str17;
                        obj3 = str17;
                    } else if (z2) {
                        str9 = LOCAL_FLASH_CUSTOM_RCMD_FLOOR;
                        obj3 = str9;
                        str10 = LOCAL_FLASH_CUSTOM_RCMD_FLOOR;
                    } else {
                        str9 = str;
                        obj4 = obj;
                        str10 = obj2;
                        obj3 = str2;
                    }
                    if (obj3.equals(LOCAL_FLASH_PLACE_HOLDER_FLOOR)) {
                        str14 = str5;
                        jSONObject4.put("marginTop", str14);
                    } else {
                        str14 = str5;
                        iGalaxyComponent = (IGalaxyComponent) y.Q(arrayList);
                        if (iGalaxyComponent != null) {
                            type = iGalaxyComponent.getType();
                        } else {
                            type = null;
                        }
                        if (!i.a(type, LOCAL_FLASH_PLACE_HOLDER_FLOOR) && (iGalaxyComponent2 = (IGalaxyComponent) y.Q(arrayList)) != null) {
                            JSONObject data2 = iGalaxyComponent2.getData();
                            str8 = str4;
                            if (data2 != null) {
                                JSONObject jSONObject17 = data2.getJSONObject(str8);
                                if (jSONObject17 != null) {
                                    jSONObject17.put("marginBottom", str14);
                                }
                                l lVar11 = l.a;
                            } else {
                                data2 = null;
                            }
                            iGalaxyComponent2.writeBackData(data2, false);
                            l lVar12 = l.a;
                        }
                        jSONObject4.put("localFake", "true");
                        jSONObject3.put(str8, jSONObject4);
                        jSONObject3.put("position", "body");
                        jSONObject3.put("compName", obj3);
                        jSONObject = new JSONObject();
                        str7 = str3;
                        if (t.t(str9, str7, false)) {
                            str11 = str7;
                        } else {
                            str11 = "native";
                        }
                        floorContainerInfoMap = map;
                        jSONObject2 = floorContainerInfoMap.get(str9);
                        if (jSONObject2 != null) {
                            jSONObject = jSONObject2;
                        } else {
                            jSONObject.put("engineType", str11);
                            jSONObject.put("compName", str9);
                        }
                        GalaxyComponent galaxyComponent = new GalaxyComponent(jSONObject3, str11, jSONObject, null);
                        StringBuilder sbB = q.b(str10, '_');
                        sbB.append((String) obj4);
                        galaxyComponent.setComponentKey(sbB.toString());
                        l lVar13 = l.a;
                        arrayList2 = arrayList;
                        arrayList2.add(galaxyComponent);
                    }
                    str8 = str4;
                    jSONObject4.put("localFake", "true");
                    jSONObject3.put(str8, jSONObject4);
                    jSONObject3.put("position", "body");
                    jSONObject3.put("compName", obj3);
                    jSONObject = new JSONObject();
                    str7 = str3;
                    if (t.t(str9, str7, false)) {
                        str11 = str7;
                    } else {
                        str11 = "native";
                    }
                    floorContainerInfoMap = map;
                    jSONObject2 = floorContainerInfoMap.get(str9);
                    if (jSONObject2 != null) {
                        jSONObject = jSONObject2;
                    } else {
                        jSONObject.put("engineType", str11);
                        jSONObject.put("compName", str9);
                    }
                    GalaxyComponent galaxyComponent2 = new GalaxyComponent(jSONObject3, str11, jSONObject, null);
                    StringBuilder sbB2 = q.b(str10, '_');
                    sbB2.append((String) obj4);
                    galaxyComponent2.setComponentKey(sbB2.toString());
                    l lVar14 = l.a;
                    arrayList2 = arrayList;
                    arrayList2.add(galaxyComponent2);
                }
                arrayList3 = arrayList2;
                firstScreenFlashData = data;
                str13 = str8;
                str12 = str7;
                str15 = str6;
                firstScreenSavingFlashData2 = firstScreenSavingFlashData3;
                zA = z4;
                containerInfoMap = map2;
                it = it2;
            } else {
                str = str16;
            }
            objA = InitSecurityBridge.BLANK_STRING;
            objN = objA;
            str2 = objN;
            obj = objA;
            obj2 = objN;
            arrayList = arrayList3;
            map = floorContainerInfoMap;
            str3 = str12;
            str4 = str13;
            str5 = str14;
            str6 = str15;
            switch (str2.hashCode()) {
                case -2031133137:
                    data = firstScreenFlashData;
                    str6 = str6;
                    if (str2.equals("galaxy_sku_clothes_kr")) {
                        Set<String> skuImageSet5 = firstScreenSavingFlashData3.getSkuImageSet();
                        JSONArray jSONArray12 = new JSONArray();
                        JSONObject jSONObject18 = new JSONObject();
                        JSONArray jSONArray13 = new JSONArray();
                        INSTANCE.generateSkuImageJson(firstScreenSavingFlashData3.getImageUrl(), skuImageSet5, jSONArray13);
                        l lVar15 = l.a;
                        jSONObject18.put("propValues", jSONArray13);
                        jSONArray12.add(jSONObject18);
                        JSONObject jSONObject19 = new JSONObject();
                        jSONObject19.put("propValues", new JSONArray());
                        jSONArray12.add(jSONObject19);
                        jSONObject4.put("localFakeSkuData", jSONArray12);
                        jSONObject4.put("imageUrl", firstScreenSavingFlashData3.getImageUrl());
                        jSONObject4.put("analyzingImages", "true");
                    }
                    z = false;
                    z2 = false;
                    z3 = false;
                    break;
                case -1944965046:
                    data = firstScreenFlashData;
                    str6 = str6;
                    str2.equals("galaxy_main_sku_nonselectable");
                    z = false;
                    z2 = false;
                    z3 = false;
                    break;
                case -1300108730:
                    str6 = str6;
                    if (str2.equals("galaxy_price_banner_kr_v2")) {
                        data = data;
                    } else {
                        data = data;
                        INSTANCE.getPriceJsonObject(jSONObject4, data, true);
                    }
                    z = false;
                    z2 = false;
                    z3 = false;
                    break;
                case -1256781757:
                    str6 = str6;
                    if (str2.equals("galaxy_sku_kr_revision_new")) {
                        Set<String> skuImageSet6 = firstScreenSavingFlashData3.getSkuImageSet();
                        JSONArray jSONArray14 = new JSONArray();
                        JSONObject jSONObject20 = new JSONObject();
                        JSONArray jSONArray15 = new JSONArray();
                        INSTANCE.generateSkuImageJson(firstScreenSavingFlashData3.getImageUrl(), skuImageSet6, jSONArray15);
                        l lVar16 = l.a;
                        jSONObject20.put("propValues", jSONArray15);
                        jSONArray14.add(jSONObject20);
                        JSONObject jSONObject21 = new JSONObject();
                        jSONObject21.put("propValues", new JSONArray());
                        jSONArray14.add(jSONObject21);
                        jSONObject4.put("localFakeSkuData", jSONArray14);
                        jSONObject4.put("imageUrl", firstScreenSavingFlashData3.getImageUrl());
                        jSONObject4.put("analyzingImages", "true");
                    }
                    data = data;
                    z = false;
                    z2 = false;
                    z3 = false;
                    break;
                case -1102291609:
                    str6 = str6;
                    if (str2.equals("galaxy_main_sku_tile")) {
                        Set<String> skuImageSet7 = firstScreenSavingFlashData3.getSkuImageSet();
                        JSONArray jSONArray16 = new JSONArray();
                        JSONObject jSONObject22 = new JSONObject();
                        JSONArray jSONArray17 = new JSONArray();
                        INSTANCE.generateSkuImageJson(firstScreenSavingFlashData3.getImageUrl(), skuImageSet7, jSONArray17);
                        l lVar17 = l.a;
                        jSONObject22.put("propValues", jSONArray17);
                        jSONArray16.add(jSONObject22);
                        JSONObject jSONObject110 = new JSONObject();
                        jSONObject110.put("propValues", new JSONArray());
                        jSONArray16.add(jSONObject110);
                        jSONObject4.put("localFakeSkuData", jSONArray16);
                        jSONObject4.put("imageUrl", firstScreenSavingFlashData3.getImageUrl());
                        jSONObject4.put("analyzingImages", "true");
                    }
                    data = data;
                    z = false;
                    z2 = false;
                    z3 = false;
                    break;
                case -1005392975:
                    str6 = str6;
                    if (str2.equals("galaxy_main_sku_pic")) {
                        Set<String> skuImageSet8 = firstScreenSavingFlashData3.getSkuImageSet();
                        JSONArray jSONArray18 = new JSONArray();
                        JSONObject jSONObject111 = new JSONObject();
                        JSONArray jSONArray19 = new JSONArray();
                        INSTANCE.generateSkuImageJson(firstScreenSavingFlashData3.getImageUrl(), skuImageSet8, jSONArray19);
                        l lVar18 = l.a;
                        jSONObject111.put("propValues", jSONArray19);
                        jSONArray18.add(jSONObject111);
                        jSONObject4.put("localFakeSkuData", jSONArray18);
                        jSONObject4.put("imageUrl", firstScreenSavingFlashData3.getImageUrl());
                        jSONObject4.put("analyzingImages", "true");
                    }
                    data = data;
                    z = false;
                    z2 = false;
                    z3 = false;
                    break;
                case -794807560:
                    str6 = str6;
                    if (str2.equals("ahe$galaxy_star_sold")) {
                        jSONObject4.put("rating", firstScreenSavingFlashData3.getStarRating());
                        jSONObject4.put("separator", "౹");
                        jSONObject4.put("otherText", str6);
                    }
                    data = data;
                    z = false;
                    z2 = false;
                    z3 = false;
                    break;
                case -437522563:
                    if (str2.equals("ahe$galaxy_coupon_block")) {
                        if (zO0) {
                            JSONObject jSONObject112 = new JSONObject();
                            JSONObject jSONObjectA8 = u.a("endColor", "#FEF3F5", "arrowColor", "#F00633");
                            JSONArray jSONArray20 = new JSONArray();
                            str6 = str6;
                            JSONObject jSONObjectA9 = u.a(AEDetailRichTextBannerItem.TYPE_ICON, "https://ae-pic-a1.aliexpress-media.com/kf/S98a18bcd33c34d28a0e5276b0aa20f48e/64x64.png", AEDetailRichTextBannerItem.TYPE_TEXT, str6);
                            l lVar19 = l.a;
                            jSONArray20.add(jSONObjectA9);
                            jSONObjectA8.put("couponBlockViews", jSONArray20);
                            jSONObjectA8.put("startColor", "#FEF3F5");
                            jSONObject112.put("couponBlockView", jSONObjectA8);
                            jSONObject4.putAll(jSONObject112);
                            data = data;
                            z = false;
                            z2 = false;
                            z3 = false;
                        } else {
                            jSONObject4.put("bgColor", "#FEF3F5");
                            z = true;
                            z2 = false;
                            z3 = false;
                        }
                    }
                    data = data;
                    str6 = str6;
                    z = false;
                    z2 = false;
                    z3 = false;
                    break;
                case -398011954:
                    if (str2.equals("ahe$galaxy_kr_coupon_merge")) {
                        if (zO0) {
                            jSONObject4.put("bgColor", "#F5F5F5");
                            z = true;
                            z2 = false;
                            z3 = false;
                        } else {
                            JSONObject jSONObjectA10 = u.a("startColor", "#F5F5F5", "endColor", "#F5F5F5");
                            jSONObjectA10.put("arrowColor", "#191919");
                            JSONArray jSONArray110 = new JSONArray();
                            JSONObject jSONObject113 = new JSONObject();
                            jSONObject113.put(AEDetailRichTextBannerItem.TYPE_ICON, CartChoiceBarView.spaceAfterAmount);
                            jSONObject113.put(AEDetailRichTextBannerItem.TYPE_TEXT, "                                              ");
                            jSONArray110.add(jSONObject113);
                            jSONObjectA10.put("couponBlockViews", jSONArray110);
                            jSONObject4.putAll(jSONObjectA10);
                        }
                    }
                    data = data;
                    str6 = str6;
                    z = false;
                    z2 = false;
                    z3 = false;
                    break;
                case -253633767:
                    if (str2.equals("ahe$galaxy_price_extend")) {
                        if (zO0) {
                            jSONObject4.put("bgColor", "#00000000");
                            jSONObject4.put("height", "5");
                            z = true;
                            z2 = false;
                            z3 = false;
                        } else {
                            jSONObject4.put(AEDetailRichTextBannerItem.TYPE_TEXT, "                          ");
                        }
                    }
                    data = data;
                    str6 = str6;
                    z = false;
                    z2 = false;
                    z3 = false;
                    break;
                case -183863348:
                    if (str2.equals("ahe$galaxy_kr_rating")) {
                        str6 = str6;
                        jSONObject4.put("rating", firstScreenSavingFlashData3.getStarRating());
                        jSONObject4.put("separator", "౹");
                        jSONObject4.put("otherText", str6);
                        data = data;
                        z = false;
                        z2 = false;
                        z3 = false;
                    }
                    data = data;
                    str6 = str6;
                    z = false;
                    z2 = false;
                    z3 = false;
                    break;
                case 189577544:
                    if (str2.equals("ahe$galaxy_non_coupon_interest")) {
                        if (zO0) {
                            jSONObject4.put("bgColor", "#F5F5F5");
                            z = true;
                            z2 = false;
                            z3 = false;
                        } else {
                            JSONObject jSONObject114 = new JSONObject();
                            JSONObject jSONObject115 = new JSONObject();
                            JSONObject jSONObjectA11 = u.a("bgImg", "https://ae-pic-a1.aliexpress-media.com/kf/S39ed2814e59248a2ba5e51f94b22e7e5t/750x56.png", "icon1", "https://ae-pic-a1.aliexpress-media.com/kf/S739c133a7e914b07a610d555a3de0183Y/151x24.png");
                            jSONObjectA11.put("actionTarget1", "https://m.aliexpress.com/app/w/halfscreenwebview.htm?isTransparent=true&url=https%3A%2F%2Fm.aliexpress.com%2Fp%2Fprime-h5%2Fbuildorder.html%3Fsource%3Dpdp ");
                            jSONObjectA11.put(AEDetailRichTextBannerItem.TYPE_TEXT, "<span style=\"color: #FD384F;\">                                                                                                                                                               </span>");
                            l lVar20 = l.a;
                            jSONObject115.put("primeMindInfo", jSONObjectA11);
                            jSONObject114.put("vip", jSONObject115);
                            jSONObject4.putAll(jSONObject114);
                        }
                    }
                    data = data;
                    str6 = str6;
                    z = false;
                    z2 = false;
                    z3 = false;
                    break;
                case 215436818:
                    if (str2.equals("ahe$galaxy_kr_interest_merge")) {
                        if (zO0) {
                            jSONObject4.put("bgColor", "#F2F6F8");
                            z = true;
                            z2 = false;
                            z3 = false;
                        } else {
                            JSONObject jSONObject116 = new JSONObject();
                            JSONArray jSONArray111 = new JSONArray();
                            JSONObject jSONObjectA12 = u.a("backgroundColor", "#F2F6F8", AEDetailRichTextBannerItem.TYPE_TEXT, "<span style=\"color: #455878;\">      </span>");
                            l lVar21 = l.a;
                            jSONArray111.add(jSONObjectA12);
                            jSONObject116.put("interestList", jSONArray111);
                            jSONObject4.putAll(jSONObject116);
                        }
                    }
                    data = data;
                    str6 = str6;
                    z = false;
                    z2 = false;
                    z3 = false;
                    break;
                case 684537969:
                    if (str2.equals("ahe$galaxy_rank_kr")) {
                        if (zO0) {
                            jSONObject4.put("bgColor", "#F5F5F5");
                            jSONObject4.put("height", "10");
                            jSONObject4.put("width", "40");
                            z = true;
                            z2 = false;
                            z3 = false;
                        } else {
                            JSONObject jSONObjectA13 = u.a("backgroundColor", "#FFE5C3", "type", "selection");
                            jSONObjectA13.put("backgroundImageUrl", "https://ae-pic-a1.aliexpress-media.com/kf/S01ecf62d241d4be79288df7fe222f608y.png");
                            jSONObjectA13.put(AEDetailRichTextBannerItem.TYPE_TEXT, "<font color=\"#631E01\">                                                                                                                                                                          </font>");
                            l lVar22 = l.a;
                            jSONObject4.putAll(jSONObjectA13);
                        }
                    }
                    data = data;
                    str6 = str6;
                    z = false;
                    z2 = false;
                    z3 = false;
                    break;
                case 900743151:
                    if (str2.equals("galaxy_main_header_pic")) {
                        jSONObject4.put("showLongImage", "false");
                        if (com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.b.a.f()) {
                            jSONObject4.put("fakeMainPicWidth", firstScreenSavingFlashData3.getMainImageWidth());
                            jSONObject4.put("fakeMainPicHeight", firstScreenSavingFlashData3.getMainImageHeight());
                        } else {
                            mainImageHeight = firstScreenSavingFlashData3.getMainImageHeight();
                            if (mainImageHeight != null) {
                                jSONObject4.put("fakeMainPicWidth", 750);
                                jSONObject4.put("fakeMainPicHeight", 750);
                            }
                        }
                        jSONObject4.put("previewLocalImageUrl", firstScreenSavingFlashData3.getImageUrl());
                    }
                    data = data;
                    str6 = str6;
                    z = false;
                    z2 = false;
                    z3 = false;
                    break;
                case 1101720431:
                    if (str2.equals("ahe$galaxy_main_mind")) {
                        if (z4) {
                            z = false;
                            z2 = true;
                            z3 = false;
                            break;
                        } else {
                            fSLocalData = FirstScreenFloorHelper.INSTANCE.getFSLocalData();
                            if (fSLocalData != null) {
                                extParams2 = data.getExtParams();
                                if (extParams2 != null) {
                                    fromType = extParams2.getFromType();
                                } else {
                                    fromType = null;
                                }
                                if (i.a(fromType, "brand")) {
                                    jSONObject4.put(AEDetailRichTextBannerItem.TYPE_ICON, com.alibaba.fastjson.serializer.a.a(fSLocalData, "brandBgImage", jSONObject4, "bgUrl", "brandIcon"));
                                    jSONObject4.put("textColor", com.alibaba.fastjson.serializer.a.a(fSLocalData, "brandContent", jSONObject4, "content", "brandTextColor"));
                                } else if (firstScreenSavingFlashData3.isChoice()) {
                                    jSONObject4.put(AEDetailRichTextBannerItem.TYPE_ICON, com.alibaba.fastjson.serializer.a.a(fSLocalData, "choiceBgImage", jSONObject4, "bgUrl", "choiceIcon"));
                                    jSONObject4.put("textColor", com.alibaba.fastjson.serializer.a.a(fSLocalData, "choiceContent", jSONObject4, "content", "choiceTextColor"));
                                } else {
                                    jSONObject4.put("content", com.alibaba.fastjson.serializer.a.a(fSLocalData, "popBgImage", jSONObject4, "bgUrl", "popContent"));
                                }
                            }
                        }
                    }
                    data = data;
                    str6 = str6;
                    z = false;
                    z2 = false;
                    z3 = false;
                    break;
                case 1101861705:
                    if (str2.equals("ahe$galaxy_main_rank")) {
                        if (zO0) {
                            jSONObject4.put("bgColor", "#00000000");
                            jSONObject4.put("height", "10");
                            jSONObject4.put("width", "40");
                            z = true;
                            z2 = false;
                            z3 = false;
                        } else {
                            JSONObject jSONObjectA14 = u.a("backgroundColor", "#FFE5C3", "type", "selection");
                            jSONObjectA14.put("backgroundImageUrl", "https://ae-pic-a1.aliexpress-media.com/kf/S01ecf62d241d4be79288df7fe222f608y.png");
                            jSONObjectA14.put(AEDetailRichTextBannerItem.TYPE_TEXT, "<font color=\"#631E01\">                                                                                                                                                                        </font>");
                            l lVar110 = l.a;
                            jSONObject4.putAll(jSONObjectA14);
                        }
                    }
                    data = data;
                    str6 = str6;
                    z = false;
                    z2 = false;
                    z3 = false;
                    break;
                case 1269089505:
                    if (str2.equals("galaxy_main_title")) {
                        jSONObject4.put(AEDetailRichTextBannerItem.TYPE_TEXT, firstScreenSavingFlashData3.getTitle());
                    }
                    data = firstScreenFlashData;
                    str6 = str6;
                    z = false;
                    z2 = false;
                    z3 = false;
                    break;
                case 1422400943:
                    if (str2.equals("galaxy_main_expression")) {
                        if (z4) {
                            data = firstScreenFlashData;
                            str6 = str6;
                            z = false;
                            z2 = false;
                            z3 = true;
                            break;
                        } else {
                            fSLocalData2 = FirstScreenFloorHelper.INSTANCE.getFSLocalData();
                            aVar = com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.b.a;
                            if (aVar.i()) {
                                if (fSLocalData2 != null) {
                                    string = fSLocalData2.getString("shippingIcon");
                                } else {
                                    string = null;
                                }
                                jSONObject4.put("fakeIcon", string);
                                jSONObject4.put("needShipInfo", "true");
                                if (i.a(aVar.l(), "KR")) {
                                    jSONObject4.put("fakeTitleColor", aVar.g());
                                } else {
                                    jSONObject4.put("fakeTitleColor", aVar.e());
                                    jSONObject4.put("fakeTitleBold", "true");
                                }
                            }
                        }
                    }
                    data = firstScreenFlashData;
                    str6 = str6;
                    z = false;
                    z2 = false;
                    z3 = false;
                    break;
                case 2097715257:
                    if (str2.equals("galaxy_main_price_banner")) {
                        INSTANCE.getPriceJsonObject(jSONObject4, firstScreenFlashData, false);
                    }
                    data = firstScreenFlashData;
                    str6 = str6;
                    z = false;
                    z2 = false;
                    z3 = false;
                    break;
                default:
                    data = firstScreenFlashData;
                    str6 = str6;
                    z = false;
                    z2 = false;
                    z3 = false;
                    break;
            }
            if (z3) {
                if (z) {
                    str9 = LOCAL_FLASH_PLACE_HOLDER_FLOOR;
                    String str18 = str9;
                    str10 = str18;
                    obj3 = str18;
                } else if (z2) {
                    str9 = LOCAL_FLASH_CUSTOM_RCMD_FLOOR;
                    obj3 = str9;
                    str10 = LOCAL_FLASH_CUSTOM_RCMD_FLOOR;
                } else {
                    str9 = str;
                    obj4 = obj;
                    str10 = obj2;
                    obj3 = str2;
                }
                if (obj3.equals(LOCAL_FLASH_PLACE_HOLDER_FLOOR)) {
                    str14 = str5;
                    jSONObject4.put("marginTop", str14);
                } else {
                    str14 = str5;
                    iGalaxyComponent = (IGalaxyComponent) y.Q(arrayList);
                    if (iGalaxyComponent != null) {
                        type = iGalaxyComponent.getType();
                    } else {
                        type = null;
                    }
                    if (!i.a(type, LOCAL_FLASH_PLACE_HOLDER_FLOOR)) {
                    }
                    jSONObject4.put("localFake", "true");
                    jSONObject3.put(str8, jSONObject4);
                    jSONObject3.put("position", "body");
                    jSONObject3.put("compName", obj3);
                    jSONObject = new JSONObject();
                    str7 = str3;
                    if (t.t(str9, str7, false)) {
                        str11 = str7;
                    } else {
                        str11 = "native";
                    }
                    floorContainerInfoMap = map;
                    jSONObject2 = floorContainerInfoMap.get(str9);
                    if (jSONObject2 != null) {
                        jSONObject = jSONObject2;
                    } else {
                        jSONObject.put("engineType", str11);
                        jSONObject.put("compName", str9);
                    }
                    GalaxyComponent galaxyComponent3 = new GalaxyComponent(jSONObject3, str11, jSONObject, null);
                    StringBuilder sbB3 = q.b(str10, '_');
                    sbB3.append((String) obj4);
                    galaxyComponent3.setComponentKey(sbB3.toString());
                    l lVar111 = l.a;
                    arrayList2 = arrayList;
                    arrayList2.add(galaxyComponent3);
                }
                str8 = str4;
                jSONObject4.put("localFake", "true");
                jSONObject3.put(str8, jSONObject4);
                jSONObject3.put("position", "body");
                jSONObject3.put("compName", obj3);
                jSONObject = new JSONObject();
                str7 = str3;
                if (t.t(str9, str7, false)) {
                    str11 = str7;
                } else {
                    str11 = "native";
                }
                floorContainerInfoMap = map;
                jSONObject2 = floorContainerInfoMap.get(str9);
                if (jSONObject2 != null) {
                    jSONObject = jSONObject2;
                } else {
                    jSONObject.put("engineType", str11);
                    jSONObject.put("compName", str9);
                }
                GalaxyComponent galaxyComponent4 = new GalaxyComponent(jSONObject3, str11, jSONObject, null);
                StringBuilder sbB4 = q.b(str10, '_');
                sbB4.append((String) obj4);
                galaxyComponent4.setComponentKey(sbB4.toString());
                l lVar112 = l.a;
                arrayList2 = arrayList;
                arrayList2.add(galaxyComponent4);
            } else {
                arrayList2 = arrayList;
                floorContainerInfoMap = map;
                str7 = str3;
                str8 = str4;
                str14 = str5;
            }
            arrayList3 = arrayList2;
            firstScreenFlashData = data;
            str13 = str8;
            str12 = str7;
            str15 = str6;
            firstScreenSavingFlashData2 = firstScreenSavingFlashData3;
            zA = z4;
            containerInfoMap = map2;
            it = it2;
        }
        FirstScreenFlashData firstScreenFlashData2 = firstScreenFlashData;
        FirstScreenSavingFlashData firstScreenSavingFlashData4 = firstScreenSavingFlashData2;
        Map<String, JSONObject> map3 = containerInfoMap;
        ArrayList arrayList4 = arrayList3;
        if (!arrayList4.isEmpty() && z.a.u()) {
            JSONObject bottomBarJson = getBottomBarJson(data);
            JSONObject jSONObjectA15 = com.aliexpress.android.aeaicart.ui.a.a("containerType", "native");
            JSONArray jSONArray21 = new JSONArray();
            jSONArray21.add("native$galaxy_bottom_bar");
            l lVar23 = l.a;
            jSONObjectA15.put("compName", jSONArray21);
            arrayList4.add(new GalaxyComponent(bottomBarJson, "native", jSONObjectA15, null));
        }
        if (map3 != null && firstScreenFlashData2.getExtParams() != null) {
            PageFlashExtParam extParams4 = firstScreenFlashData2.getExtParams();
            if ((extParams4 != null ? extParams4.getCustomParam() : null) == null && (extParams = firstScreenFlashData2.getExtParams()) != null) {
                extParams.setCustomParam(new HashMap<>());
            }
            PageFlashExtParam extParams5 = firstScreenFlashData2.getExtParams();
            if (extParams5 != null && (customParam3 = extParams5.getCustomParam()) != null) {
                customParam3.put("default_template", "true");
            }
            PageFlashExtParam extParams6 = firstScreenFlashData2.getExtParams();
            if (extParams6 != null && (customParam2 = extParams6.getCustomParam()) != null) {
                customParam2.put("flashCategoryIds", firstScreenSavingFlashData4.getCategoryId());
            }
            PageFlashExtParam extParams7 = firstScreenFlashData2.getExtParams();
            if (extParams7 != null && (customParam = extParams7.getCustomParam()) != null) {
                customParam.put("savingFrom", firstScreenSavingFlashData4.getSavingFrom());
            }
        }
        return arrayList4;
    }

    @Nullable
    public final List<IGalaxyComponent> generateDefaultEmptyData(@NotNull String bizCode, @Nullable PageFlashExtParam extParam) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "254377513")) {
            return (List) iSurgeon.surgeon$dispatch("254377513", new Object[]{this, bizCode, extParam});
        }
        i.f(bizCode, PhotoPickerActivity.BIZ_CODE);
        try {
            obj = Result.constructor-impl(INSTANCE.generateComponentList(FirstScreenFlashData.INSTANCE.generateFlashData(new FirstScreenSavingFlashData(null, "https://ae-pic-a1.aliexpress-media.com/kf/S11e99e48198b4764ba689bb1e520aeb7M.png", null, null, null, null, null, null, null, false, null, null, "default_flash", null, 10636, null), bizCode, extParam)));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        return (List) obj;
    }

    public final void getPriceJsonObject(@Nullable JSONObject fieldsMap, @Nullable FirstScreenFlashData data, boolean isKr) {
        Object obj;
        JSONObject jSONObject;
        String priceExpression;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1059204412")) {
            iSurgeon.surgeon$dispatch("1059204412", new Object[]{this, fieldsMap, data, Boolean.valueOf(isKr)});
            return;
        }
        if ((data != null ? data.getFirstScreenSavingFlashData() : null) == null) {
            return;
        }
        FirstScreenSavingFlashData firstScreenSavingFlashData = data.getFirstScreenSavingFlashData();
        i.c(firstScreenSavingFlashData);
        if (fieldsMap != null) {
            z zVar = z.a;
            if (zVar.L0()) {
                PageFlashExtParam extParams = data.getExtParams();
                String fromType = extParams != null ? extParams.getFromType() : null;
                boolean zN0 = zVar.n0();
                com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.b.a aVar = com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.b.a;
                String strN = aVar.n(fromType);
                JSONObject jSONObjectM = aVar.m();
                if (jSONObjectM != null && (jSONObject = jSONObjectM.getJSONObject(strN)) != null) {
                    fieldsMap.put("aheUrl", com.alibaba.fastjson.serializer.a.a(jSONObject, "aheName", fieldsMap, "aheName", "aheUrl"));
                    fieldsMap.put("needParse", com.alibaba.fastjson.serializer.a.a(jSONObject, "aheVersion", fieldsMap, "aheVersion", "needParse"));
                    fieldsMap.put("fromSku", jSONObject.getString("fromSku"));
                    JSONObject jSONObject2 = jSONObject.getJSONObject("bannerInfo");
                    if (!zN0 && fromType != null && fromType.length() != 0 && jSONObject2 != null && !jSONObject2.isEmpty()) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("borderLineColor", com.alibaba.fastjson.serializer.a.a(jSONObject2, "bgUrl", jSONObject3, "bgUrl", "borderLineColor"));
                        jSONObject3.put("priceFontColor", com.alibaba.fastjson.serializer.a.a(jSONObject2, "originalPriceFontColor", jSONObject3, "originalPriceFontColor", "priceFontColor"));
                        jSONObject3.put("slogan", com.alibaba.fastjson.serializer.a.a(jSONObject2, "pricePromotionTextBgUrl", jSONObject3, "pricePromotionTextBgUrl", "slogan"));
                        jSONObject3.put("atmosphereCode", jSONObject2.getString("atmosphereCode"));
                        fieldsMap.put("bannerInfo", jSONObject3);
                    }
                    if (isKr) {
                        String priceConfig = firstScreenSavingFlashData.getPriceConfig();
                        if (priceConfig != null && priceConfig.length() != 0 && (priceExpression = firstScreenSavingFlashData.getPriceExpression()) != null && priceExpression.length() != 0) {
                            JSONObject jSONObjectA = com.aliexpress.android.aeaicart.ui.a.a("originalPricePrefixText", "   ");
                            jSONObjectA.put("priceLocalConfig", firstScreenSavingFlashData.getPriceConfig());
                            jSONObjectA.put("sellPriceLocal", firstScreenSavingFlashData.getPriceExpression());
                            fieldsMap.put("price", jSONObjectA);
                        }
                    } else {
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("salePrice", firstScreenSavingFlashData.getPriceString());
                        fieldsMap.put("price", jSONObject4);
                    }
                    if (!zVar.p()) {
                        return;
                    }
                }
            }
            try {
                obj = Result.constructor-impl(Uri.encode(firstScreenSavingFlashData.getPriceString()));
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            String priceString = (String) (Result.isFailure-impl(obj) ? null : obj);
            if (priceString == null) {
                priceString = firstScreenSavingFlashData.getPriceString();
            }
            fieldsMap.put("fake_priceString", priceString);
        }
    }

    @Nullable
    public final JSONObject getSkuImageItemJson(@Nullable String imageUrl) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1912704239")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1912704239", new Object[]{this, imageUrl});
        }
        if (imageUrl == null) {
            return null;
        }
        return b.b("imgPath", imageUrl, "materialImgPath", imageUrl);
    }
}
