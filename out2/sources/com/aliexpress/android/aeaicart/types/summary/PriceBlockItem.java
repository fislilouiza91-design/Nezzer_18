package com.aliexpress.android.aeaicart.types.summary;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.data.CouponCodeRepository;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import d20.c;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.s;
import kotlin.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\b\u0086\b\u0018\u0000 L2\u00020\u0001:\u0001MB¥\u0001\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0012\b\u0003\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n\u0012\u0012\b\u0003\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\n\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0010\b\u0003\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0011\u0012\u0010\b\u0003\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0017J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0017J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0017J\u001a\u0010\u001e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010 \u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b \u0010\u001fJ\u0012\u0010!\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0018\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b#\u0010\u001fJ\u0018\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b$\u0010\u001fJ®\u0001\u0010%\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00022\u0012\b\u0003\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n2\u0012\b\u0003\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\n2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0010\b\u0003\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00112\u0010\b\u0003\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0011HÆ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b'\u0010\u0017J\u0010\u0010(\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b(\u0010\u001aJ\u001a\u0010,\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b,\u0010-R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010.\u001a\u0004\b/\u0010\u0017\"\u0004\b0\u00101R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010.\u001a\u0004\b2\u0010\u0017\"\u0004\b3\u00101R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u00104\u001a\u0004\b5\u0010\u001a\"\u0004\b6\u00107R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010.\u001a\u0004\b8\u0010\u0017\"\u0004\b9\u00101R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010.\u001a\u0004\b:\u0010\u0017\"\u0004\b;\u00101R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010.\u001a\u0004\b<\u0010\u0017\"\u0004\b=\u00101R,\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010>\u001a\u0004\b?\u0010\u001f\"\u0004\b@\u0010AR,\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010>\u001a\u0004\bB\u0010\u001f\"\u0004\bC\u0010AR$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010D\u001a\u0004\bE\u0010\"\"\u0004\bF\u0010GR*\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010>\u001a\u0004\bH\u0010\u001f\"\u0004\bI\u0010AR*\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010>\u001a\u0004\bJ\u0010\u001f\"\u0004\bK\u0010A¨\u0006N"}, d2 = {"Lcom/aliexpress/android/aeaicart/types/summary/PriceBlockItem;", "Ljava/io/Serializable;", InitSecurityBridge.BLANK_STRING, "title", AEDetailRichTextBannerItem.TYPE_ICON, InitSecurityBridge.BLANK_STRING, "itemNum", "checkoutText", "checkoutColor", CouponCodeRepository.EXTRA_COUPON_INFO, InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/aeaicart/types/summary/SummaryLineItem;", "summaryLines", "Lcom/aliexpress/android/aeaicart/types/summary/ChosenCartLineItem;", "chosenCartLines", "Lcom/alibaba/fastjson/JSONObject;", "summaryCheckoutDialog", InitSecurityBridge.BLANK_STRING, "splitOrderItemsIds", "chosenSkuImgs", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/alibaba/fastjson/JSONObject;Ljava/util/List;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "component4", "component5", "component6", "component7", "()Ljava/util/List;", "component8", "component9", "()Lcom/alibaba/fastjson/JSONObject;", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/alibaba/fastjson/JSONObject;Ljava/util/List;Ljava/util/List;)Lcom/aliexpress/android/aeaicart/types/summary/PriceBlockItem;", "toString", "hashCode", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "setTitle", "(Ljava/lang/String;)V", "getIcon", "setIcon", "I", "getItemNum", "setItemNum", "(I)V", "getCheckoutText", "setCheckoutText", "getCheckoutColor", "setCheckoutColor", "getCouponInfo", "setCouponInfo", "Ljava/util/List;", "getSummaryLines", "setSummaryLines", "(Ljava/util/List;)V", "getChosenCartLines", "setChosenCartLines", "Lcom/alibaba/fastjson/JSONObject;", "getSummaryCheckoutDialog", "setSummaryCheckoutDialog", "(Lcom/alibaba/fastjson/JSONObject;)V", "getSplitOrderItemsIds", "setSplitOrderItemsIds", "getChosenSkuImgs", "setChosenSkuImgs", "Companion", "a", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class PriceBlockItem implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @Nullable
    private String checkoutColor;

    @Nullable
    private String checkoutText;

    @Nullable
    private List<ChosenCartLineItem> chosenCartLines;

    @Nullable
    private List<String> chosenSkuImgs;

    @Nullable
    private String couponInfo;

    @Nullable
    private String icon;
    private int itemNum;

    @Nullable
    private List<String> splitOrderItemsIds;

    @Nullable
    private JSONObject summaryCheckoutDialog;

    @Nullable
    private List<SummaryLineItem> summaryLines;

    @Nullable
    private String title;

    /* JADX INFO: renamed from: com.aliexpress.android.aeaicart.types.summary.PriceBlockItem$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final PriceBlockItem a(@Nullable JSONObject jSONObject) {
            String string;
            JSONArray jSONArray;
            String string2;
            List array;
            JSONArray jSONArray2;
            int iIntValue = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "773103607")) {
                return (PriceBlockItem) iSurgeon.surgeon$dispatch("773103607", new Object[]{this, jSONObject});
            }
            if (jSONObject == null) {
                return null;
            }
            try {
                PriceBlockItem priceBlockItem = new PriceBlockItem(null, null, 0, null, null, null, null, null, null, null, null, 2047, null);
                priceBlockItem.setTitle(jSONObject.getString("title"));
                priceBlockItem.setIcon(jSONObject.getString(AEDetailRichTextBannerItem.TYPE_ICON));
                Integer integer = jSONObject.getInteger("itemNum");
                if (integer == null) {
                    integer = jSONObject.getInteger("selectItemNum");
                }
                if (integer != null) {
                    iIntValue = integer.intValue();
                }
                priceBlockItem.setItemNum(iIntValue);
                priceBlockItem.setCheckoutText(jSONObject.getString("checkoutText"));
                priceBlockItem.setCheckoutColor(jSONObject.getString("checkoutColor"));
                priceBlockItem.setCouponInfo(jSONObject.getString(CouponCodeRepository.EXTRA_COUPON_INFO));
                if (jSONObject.containsKey("summaryLines") && (jSONArray2 = jSONObject.getJSONArray("summaryLines")) != null && (!jSONArray2.isEmpty())) {
                    priceBlockItem.setSummaryLines(new ArrayList());
                    for (Object obj : jSONArray2) {
                        SummaryLineItem summaryLineItemA = SummaryLineItem.INSTANCE.a(obj instanceof JSONObject ? (JSONObject) obj : null);
                        List<SummaryLineItem> summaryLines = priceBlockItem.getSummaryLines();
                        if (summaryLines != null) {
                            summaryLines.add(summaryLineItemA);
                        }
                    }
                }
                if (jSONObject.containsKey("chosenCartLines") && (array = JSON.parseArray(jSONObject.getJSONArray("chosenCartLines").toJSONString(), ChosenCartLineItem.class)) != null && (!array.isEmpty())) {
                    priceBlockItem.setChosenCartLines(new ArrayList());
                    List<ChosenCartLineItem> chosenCartLines = priceBlockItem.getChosenCartLines();
                    if (chosenCartLines != null) {
                        chosenCartLines.addAll(array);
                    }
                }
                priceBlockItem.setSummaryCheckoutDialog(jSONObject.getJSONObject("summaryCheckoutDialog"));
                if (jSONObject.containsKey("splitOrderItemsIds") && (jSONArray = jSONObject.getJSONArray("splitOrderItemsIds")) != null && !jSONArray.isEmpty()) {
                    ArrayList arrayList = new ArrayList(s.m(jSONArray));
                    for (Object obj2 : jSONArray) {
                        if (obj2 == null || (string2 = obj2.toString()) == null) {
                            string2 = InitSecurityBridge.BLANK_STRING;
                        }
                        arrayList.add(string2);
                    }
                    priceBlockItem.setSplitOrderItemsIds(arrayList);
                }
                if (jSONObject.containsKey("chosenSkuImgs") || jSONObject.containsKey("chosenSkuImgUrls")) {
                    JSONArray jSONArray3 = jSONObject.containsKey("chosenSkuImgs") ? jSONObject.getJSONArray("chosenSkuImgs") : jSONObject.getJSONArray("chosenSkuImgUrls");
                    if (jSONArray3 != null && !jSONArray3.isEmpty()) {
                        ArrayList arrayList2 = new ArrayList(s.m(jSONArray3));
                        for (Object obj3 : jSONArray3) {
                            if (obj3 == null || (string = obj3.toString()) == null) {
                                string = InitSecurityBridge.BLANK_STRING;
                            }
                            arrayList2.add(string);
                        }
                        priceBlockItem.setChosenSkuImgs(arrayList2);
                    }
                }
                return priceBlockItem;
            } catch (Throwable th) {
                Object obj4 = Result.constructor-impl(g.a(th));
                return (PriceBlockItem) (Result.isFailure-impl(obj4) ? null : obj4);
            }
        }
    }

    public PriceBlockItem() {
        this(null, null, 0, null, null, null, null, null, null, null, null, 2047, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PriceBlockItem copy$default(PriceBlockItem priceBlockItem, String str, String str2, int i, String str3, String str4, String str5, List list, List list2, JSONObject jSONObject, List list3, List list4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = priceBlockItem.title;
        }
        if ((i2 & 2) != 0) {
            str2 = priceBlockItem.icon;
        }
        if ((i2 & 4) != 0) {
            i = priceBlockItem.itemNum;
        }
        if ((i2 & 8) != 0) {
            str3 = priceBlockItem.checkoutText;
        }
        if ((i2 & 16) != 0) {
            str4 = priceBlockItem.checkoutColor;
        }
        if ((i2 & 32) != 0) {
            str5 = priceBlockItem.couponInfo;
        }
        if ((i2 & 64) != 0) {
            list = priceBlockItem.summaryLines;
        }
        if ((i2 & 128) != 0) {
            list2 = priceBlockItem.chosenCartLines;
        }
        if ((i2 & 256) != 0) {
            jSONObject = priceBlockItem.summaryCheckoutDialog;
        }
        if ((i2 & 512) != 0) {
            list3 = priceBlockItem.splitOrderItemsIds;
        }
        if ((i2 & 1024) != 0) {
            list4 = priceBlockItem.chosenSkuImgs;
        }
        List list5 = list3;
        List list6 = list4;
        List list7 = list2;
        JSONObject jSONObject2 = jSONObject;
        String str6 = str5;
        List list8 = list;
        String str7 = str4;
        int i3 = i;
        return priceBlockItem.copy(str, str2, i3, str3, str7, str6, list8, list7, jSONObject2, list5, list6);
    }

    @Nullable
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1119127544") ? (String) iSurgeon.surgeon$dispatch("1119127544", new Object[]{this}) : this.title;
    }

    @Nullable
    public final List<String> component10() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1076175509") ? (List) iSurgeon.surgeon$dispatch("1076175509", new Object[]{this}) : this.splitOrderItemsIds;
    }

    @Nullable
    public final List<String> component11() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "231703638") ? (List) iSurgeon.surgeon$dispatch("231703638", new Object[]{this}) : this.chosenSkuImgs;
    }

    @Nullable
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1330478457") ? (String) iSurgeon.surgeon$dispatch("1330478457", new Object[]{this}) : this.icon;
    }

    public final int component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2042439079") ? ((Integer) iSurgeon.surgeon$dispatch("-2042439079", new Object[]{this})).intValue() : this.itemNum;
    }

    @Nullable
    public final String component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1753180283") ? (String) iSurgeon.surgeon$dispatch("1753180283", new Object[]{this}) : this.checkoutText;
    }

    @Nullable
    public final String component5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1964531196") ? (String) iSurgeon.surgeon$dispatch("1964531196", new Object[]{this}) : this.checkoutColor;
    }

    @Nullable
    public final String component6() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2119085187") ? (String) iSurgeon.surgeon$dispatch("-2119085187", new Object[]{this}) : this.couponInfo;
    }

    @Nullable
    public final List<SummaryLineItem> component7() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2075895333") ? (List) iSurgeon.surgeon$dispatch("2075895333", new Object[]{this}) : this.summaryLines;
    }

    @Nullable
    public final List<ChosenCartLineItem> component8() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1231423462") ? (List) iSurgeon.surgeon$dispatch("1231423462", new Object[]{this}) : this.chosenCartLines;
    }

    @Nullable
    public final JSONObject component9() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1979072576") ? (JSONObject) iSurgeon.surgeon$dispatch("-1979072576", new Object[]{this}) : this.summaryCheckoutDialog;
    }

    @NotNull
    public final PriceBlockItem copy(@JSONField(name = "title") @Nullable String title, @JSONField(name = AEDetailRichTextBannerItem.TYPE_ICON) @Nullable String icon, @JSONField(alternateNames = {"itemNum", "selectItemNum"}) int itemNum, @JSONField(name = "checkoutText") @Nullable String checkoutText, @JSONField(name = "checkoutColor") @Nullable String checkoutColor, @JSONField(name = CouponCodeRepository.EXTRA_COUPON_INFO) @Nullable String couponInfo, @JSONField(name = "summaryLines") @Nullable List<SummaryLineItem> summaryLines, @JSONField(name = "chosenCartLines") @Nullable List<ChosenCartLineItem> chosenCartLines, @JSONField(name = "summaryCheckoutDialog") @Nullable JSONObject summaryCheckoutDialog, @JSONField(name = "splitOrderItemsIds") @Nullable List<String> splitOrderItemsIds, @JSONField(name = "chosenSkuImgs") @Nullable List<String> chosenSkuImgs) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-755309327") ? (PriceBlockItem) iSurgeon.surgeon$dispatch("-755309327", new Object[]{this, title, icon, Integer.valueOf(itemNum), checkoutText, checkoutColor, couponInfo, summaryLines, chosenCartLines, summaryCheckoutDialog, splitOrderItemsIds, chosenSkuImgs}) : new PriceBlockItem(title, icon, itemNum, checkoutText, checkoutColor, couponInfo, summaryLines, chosenCartLines, summaryCheckoutDialog, splitOrderItemsIds, chosenSkuImgs);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1056937725")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1056937725", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceBlockItem)) {
            return false;
        }
        PriceBlockItem priceBlockItem = (PriceBlockItem) other;
        return i.a(this.title, priceBlockItem.title) && i.a(this.icon, priceBlockItem.icon) && this.itemNum == priceBlockItem.itemNum && i.a(this.checkoutText, priceBlockItem.checkoutText) && i.a(this.checkoutColor, priceBlockItem.checkoutColor) && i.a(this.couponInfo, priceBlockItem.couponInfo) && i.a(this.summaryLines, priceBlockItem.summaryLines) && i.a(this.chosenCartLines, priceBlockItem.chosenCartLines) && i.a(this.summaryCheckoutDialog, priceBlockItem.summaryCheckoutDialog) && i.a(this.splitOrderItemsIds, priceBlockItem.splitOrderItemsIds) && i.a(this.chosenSkuImgs, priceBlockItem.chosenSkuImgs);
    }

    @Nullable
    public final String getCheckoutColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "195973355") ? (String) iSurgeon.surgeon$dispatch("195973355", new Object[]{this}) : this.checkoutColor;
    }

    @Nullable
    public final String getCheckoutText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-824835173") ? (String) iSurgeon.surgeon$dispatch("-824835173", new Object[]{this}) : this.checkoutText;
    }

    @Nullable
    public final List<ChosenCartLineItem> getChosenCartLines() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "925975362") ? (List) iSurgeon.surgeon$dispatch("925975362", new Object[]{this}) : this.chosenCartLines;
    }

    @Nullable
    public final List<String> getChosenSkuImgs() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1902972944") ? (List) iSurgeon.surgeon$dispatch("1902972944", new Object[]{this}) : this.chosenSkuImgs;
    }

    @Nullable
    public final String getCouponInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-738423108") ? (String) iSurgeon.surgeon$dispatch("-738423108", new Object[]{this}) : this.couponInfo;
    }

    @Nullable
    public final String getIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1098705537") ? (String) iSurgeon.surgeon$dispatch("1098705537", new Object[]{this}) : this.icon;
    }

    public final int getItemNum() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2107242642") ? ((Integer) iSurgeon.surgeon$dispatch("2107242642", new Object[]{this})).intValue() : this.itemNum;
    }

    @Nullable
    public final List<String> getSplitOrderItemsIds() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2002637381") ? (List) iSurgeon.surgeon$dispatch("-2002637381", new Object[]{this}) : this.splitOrderItemsIds;
    }

    @Nullable
    public final JSONObject getSummaryCheckoutDialog() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1633519266") ? (JSONObject) iSurgeon.surgeon$dispatch("-1633519266", new Object[]{this}) : this.summaryCheckoutDialog;
    }

    @Nullable
    public final List<SummaryLineItem> getSummaryLines() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2083442200") ? (List) iSurgeon.surgeon$dispatch("-2083442200", new Object[]{this}) : this.summaryLines;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1346264326") ? (String) iSurgeon.surgeon$dispatch("1346264326", new Object[]{this}) : this.title;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "403383476")) {
            return ((Integer) iSurgeon.surgeon$dispatch("403383476", new Object[]{this})).intValue();
        }
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.icon;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.itemNum) * 31;
        String str3 = this.checkoutText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.checkoutColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.couponInfo;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<SummaryLineItem> list = this.summaryLines;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        List<ChosenCartLineItem> list2 = this.chosenCartLines;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        JSONObject jSONObject = this.summaryCheckoutDialog;
        int iHashCode8 = (iHashCode7 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        List<String> list3 = this.splitOrderItemsIds;
        int iHashCode9 = (iHashCode8 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.chosenSkuImgs;
        return iHashCode9 + (list4 != null ? list4.hashCode() : 0);
    }

    public final void setCheckoutColor(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-88456981")) {
            iSurgeon.surgeon$dispatch("-88456981", new Object[]{this, str});
        } else {
            this.checkoutColor = str;
        }
    }

    public final void setCheckoutText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "597794467")) {
            iSurgeon.surgeon$dispatch("597794467", new Object[]{this, str});
        } else {
            this.checkoutText = str;
        }
    }

    public final void setChosenCartLines(@Nullable List<ChosenCartLineItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1972315490")) {
            iSurgeon.surgeon$dispatch("1972315490", new Object[]{this, list});
        } else {
            this.chosenCartLines = list;
        }
    }

    public final void setChosenSkuImgs(@Nullable List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1763181908")) {
            iSurgeon.surgeon$dispatch("1763181908", new Object[]{this, list});
        } else {
            this.chosenSkuImgs = list;
        }
    }

    public final void setCouponInfo(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "768804002")) {
            iSurgeon.surgeon$dispatch("768804002", new Object[]{this, str});
        } else {
            this.couponInfo = str;
        }
    }

    public final void setIcon(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-592623491")) {
            iSurgeon.surgeon$dispatch("-592623491", new Object[]{this, str});
        } else {
            this.icon = str;
        }
    }

    public final void setItemNum(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-871693896")) {
            iSurgeon.surgeon$dispatch("-871693896", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.itemNum = i;
        }
    }

    public final void setSplitOrderItemsIds(@Nullable List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2076502641")) {
            iSurgeon.surgeon$dispatch("2076502641", new Object[]{this, list});
        } else {
            this.splitOrderItemsIds = list;
        }
    }

    public final void setSummaryCheckoutDialog(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-588137242")) {
            iSurgeon.surgeon$dispatch("-588137242", new Object[]{this, jSONObject});
        } else {
            this.summaryCheckoutDialog = jSONObject;
        }
    }

    public final void setSummaryLines(@Nullable List<SummaryLineItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1366535452")) {
            iSurgeon.surgeon$dispatch("-1366535452", new Object[]{this, list});
        } else {
            this.summaryLines = list;
        }
    }

    public final void setTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1275888688")) {
            iSurgeon.surgeon$dispatch("1275888688", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-482992688")) {
            return (String) iSurgeon.surgeon$dispatch("-482992688", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("PriceBlockItem(title=");
        sb.append(this.title);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", itemNum=");
        sb.append(this.itemNum);
        sb.append(", checkoutText=");
        sb.append(this.checkoutText);
        sb.append(", checkoutColor=");
        sb.append(this.checkoutColor);
        sb.append(", couponInfo=");
        sb.append(this.couponInfo);
        sb.append(", summaryLines=");
        sb.append(this.summaryLines);
        sb.append(", chosenCartLines=");
        sb.append(this.chosenCartLines);
        sb.append(", summaryCheckoutDialog=");
        sb.append(this.summaryCheckoutDialog);
        sb.append(", splitOrderItemsIds=");
        sb.append(this.splitOrderItemsIds);
        sb.append(", chosenSkuImgs=");
        return c.a(sb, this.chosenSkuImgs, ')');
    }

    public PriceBlockItem(@JSONField(name = "title") @Nullable String str, @JSONField(name = AEDetailRichTextBannerItem.TYPE_ICON) @Nullable String str2, @JSONField(alternateNames = {"itemNum", "selectItemNum"}) int i, @JSONField(name = "checkoutText") @Nullable String str3, @JSONField(name = "checkoutColor") @Nullable String str4, @JSONField(name = CouponCodeRepository.EXTRA_COUPON_INFO) @Nullable String str5, @JSONField(name = "summaryLines") @Nullable List<SummaryLineItem> list, @JSONField(name = "chosenCartLines") @Nullable List<ChosenCartLineItem> list2, @JSONField(name = "summaryCheckoutDialog") @Nullable JSONObject jSONObject, @JSONField(name = "splitOrderItemsIds") @Nullable List<String> list3, @JSONField(name = "chosenSkuImgs") @Nullable List<String> list4) {
        this.title = str;
        this.icon = str2;
        this.itemNum = i;
        this.checkoutText = str3;
        this.checkoutColor = str4;
        this.couponInfo = str5;
        this.summaryLines = list;
        this.chosenCartLines = list2;
        this.summaryCheckoutDialog = jSONObject;
        this.splitOrderItemsIds = list3;
        this.chosenSkuImgs = list4;
    }

    public /* synthetic */ PriceBlockItem(String str, String str2, int i, String str3, String str4, String str5, List list, List list2, JSONObject jSONObject, List list3, List list4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? null : str4, (i2 & 32) != 0 ? null : str5, (i2 & 64) != 0 ? null : list, (i2 & 128) != 0 ? null : list2, (i2 & 256) != 0 ? null : jSONObject, (i2 & 512) != 0 ? null : list3, (i2 & 1024) != 0 ? null : list4);
    }
}
