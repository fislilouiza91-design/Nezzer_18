package com.aliexpress.module.cart.biz.components.beans;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.aliexpress.module.cart.dynamic_island.data.ProgressRing;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0086\b\u0018\u0000 ?2\u00020\u0001:\u0001@Bg\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0011J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0011J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJp\u0010\u001c\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0011J\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0011\"\u0004\b)\u0010*R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010'\u001a\u0004\b+\u0010\u0011\"\u0004\b,\u0010*R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010'\u001a\u0004\b-\u0010\u0011\"\u0004\b.\u0010*R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010/\u001a\u0004\b0\u0010\u0015\"\u0004\b1\u00102R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010'\u001a\u0004\b3\u0010\u0011\"\u0004\b4\u0010*R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u00105\u001a\u0004\b6\u0010\u0018\"\u0004\b7\u00108R$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010'\u001a\u0004\b9\u0010\u0011\"\u0004\b:\u0010*R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010;\u001a\u0004\b<\u0010\u001b\"\u0004\b=\u0010>¨\u0006A"}, d2 = {"Lcom/aliexpress/module/cart/biz/components/beans/PromotionText;", "Ljava/io/Serializable;", "", "text", "backgroundColor", "icon", "Lcom/aliexpress/module/cart/biz/components/beans/RecommendAction;", "recommendAction", "addText", "Lcom/aliexpress/module/cart/biz/components/beans/CountDownBean;", "countDown", "subText", "Lcom/aliexpress/module/cart/dynamic_island/data/ProgressRing;", "progressRing", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/module/cart/biz/components/beans/RecommendAction;Ljava/lang/String;Lcom/aliexpress/module/cart/biz/components/beans/CountDownBean;Ljava/lang/String;Lcom/aliexpress/module/cart/dynamic_island/data/ProgressRing;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lcom/aliexpress/module/cart/biz/components/beans/RecommendAction;", "component5", "component6", "()Lcom/aliexpress/module/cart/biz/components/beans/CountDownBean;", "component7", "component8", "()Lcom/aliexpress/module/cart/dynamic_island/data/ProgressRing;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/module/cart/biz/components/beans/RecommendAction;Ljava/lang/String;Lcom/aliexpress/module/cart/biz/components/beans/CountDownBean;Ljava/lang/String;Lcom/aliexpress/module/cart/dynamic_island/data/ProgressRing;)Lcom/aliexpress/module/cart/biz/components/beans/PromotionText;", "toString", "", "hashCode", "()I", "", CyPrCtPickerV2ResultParams.TYPE_OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getText", "setText", "(Ljava/lang/String;)V", "getBackgroundColor", "setBackgroundColor", "getIcon", "setIcon", "Lcom/aliexpress/module/cart/biz/components/beans/RecommendAction;", "getRecommendAction", "setRecommendAction", "(Lcom/aliexpress/module/cart/biz/components/beans/RecommendAction;)V", "getAddText", "setAddText", "Lcom/aliexpress/module/cart/biz/components/beans/CountDownBean;", "getCountDown", "setCountDown", "(Lcom/aliexpress/module/cart/biz/components/beans/CountDownBean;)V", "getSubText", "setSubText", "Lcom/aliexpress/module/cart/dynamic_island/data/ProgressRing;", "getProgressRing", "setProgressRing", "(Lcom/aliexpress/module/cart/dynamic_island/data/ProgressRing;)V", "Companion", "a", "module-cart_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class PromotionText implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @Nullable
    private String addText;

    @Nullable
    private String backgroundColor;

    @Nullable
    private CountDownBean countDown;

    @Nullable
    private String icon;

    @Nullable
    private ProgressRing progressRing;

    @Nullable
    private RecommendAction recommendAction;

    @Nullable
    private String subText;

    @Nullable
    private String text;

    /* JADX INFO: renamed from: com.aliexpress.module.cart.biz.components.beans.PromotionText$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final PromotionText a(@Nullable JSONObject jSONObject) {
            Object objM197constructorimpl;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1833396621")) {
                return (PromotionText) iSurgeon.surgeon$dispatch("1833396621", new Object[]{this, jSONObject});
            }
            l lVar = null;
            if (jSONObject == null) {
                return null;
            }
            PromotionText promotionText = new PromotionText(null, null, null, null, null, null, null, null, CommonSearchBar.STROKE_ALPHA_OPAQUE, null);
            try {
                promotionText.setText(jSONObject.getString("text"));
                String string = jSONObject.getString("backgroundColor");
                if (string == null) {
                    string = jSONObject.getString("bgColor");
                }
                promotionText.setBackgroundColor(string);
                promotionText.setSubText(jSONObject.getString("subText"));
                promotionText.setIcon(jSONObject.getString("icon"));
                promotionText.setRecommendAction(RecommendAction.INSTANCE.a(jSONObject.getJSONObject("recommendAction")));
                promotionText.setAddText(jSONObject.getString("addText"));
                promotionText.setCountDown(CountDownBean.INSTANCE.a(jSONObject.getJSONObject("countDown")));
                String string2 = jSONObject.getString("progressRing");
                if (string2 != null) {
                    promotionText.setProgressRing((ProgressRing) JSON.parseObject(string2, ProgressRing.class));
                    lVar = l.f58020a;
                }
                objM197constructorimpl = Result.m197constructorimpl(lVar);
            } catch (Throwable th2) {
                objM197constructorimpl = Result.m197constructorimpl(g.a(th2));
            }
            Result.m196boximpl(objM197constructorimpl);
            return promotionText;
        }
    }

    public PromotionText() {
        this(null, null, null, null, null, null, null, null, CommonSearchBar.STROKE_ALPHA_OPAQUE, null);
    }

    public static /* synthetic */ PromotionText copy$default(PromotionText promotionText, String str, String str2, String str3, RecommendAction recommendAction, String str4, CountDownBean countDownBean, String str5, ProgressRing progressRing, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = promotionText.text;
        }
        if ((i12 & 2) != 0) {
            str2 = promotionText.backgroundColor;
        }
        if ((i12 & 4) != 0) {
            str3 = promotionText.icon;
        }
        if ((i12 & 8) != 0) {
            recommendAction = promotionText.recommendAction;
        }
        if ((i12 & 16) != 0) {
            str4 = promotionText.addText;
        }
        if ((i12 & 32) != 0) {
            countDownBean = promotionText.countDown;
        }
        if ((i12 & 64) != 0) {
            str5 = promotionText.subText;
        }
        if ((i12 & 128) != 0) {
            progressRing = promotionText.progressRing;
        }
        String str6 = str5;
        ProgressRing progressRing2 = progressRing;
        String str7 = str4;
        CountDownBean countDownBean2 = countDownBean;
        return promotionText.copy(str, str2, str3, recommendAction, str7, countDownBean2, str6, progressRing2);
    }

    @Nullable
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1865833875") ? (String) iSurgeon.surgeon$dispatch("1865833875", new Object[]{this}) : this.text;
    }

    @Nullable
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2077184788") ? (String) iSurgeon.surgeon$dispatch("2077184788", new Object[]{this}) : this.backgroundColor;
    }

    @Nullable
    public final String component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2006431595") ? (String) iSurgeon.surgeon$dispatch("-2006431595", new Object[]{this}) : this.icon;
    }

    @Nullable
    public final RecommendAction component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-967653353") ? (RecommendAction) iSurgeon.surgeon$dispatch("-967653353", new Object[]{this}) : this.recommendAction;
    }

    @Nullable
    public final String component5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1583729769") ? (String) iSurgeon.surgeon$dispatch("-1583729769", new Object[]{this}) : this.addText;
    }

    @Nullable
    public final CountDownBean component6() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1105552858") ? (CountDownBean) iSurgeon.surgeon$dispatch("-1105552858", new Object[]{this}) : this.countDown;
    }

    @Nullable
    public final String component7() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1161027943") ? (String) iSurgeon.surgeon$dispatch("-1161027943", new Object[]{this}) : this.subText;
    }

    @Nullable
    public final ProgressRing component8() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "357409012") ? (ProgressRing) iSurgeon.surgeon$dispatch("357409012", new Object[]{this}) : this.progressRing;
    }

    @NotNull
    public final PromotionText copy(@JSONField(name = "text") @Nullable String text, @JSONField(alternateNames = {"backgroundColor", "bgColor"}) @Nullable String backgroundColor, @JSONField(name = "icon") @Nullable String icon, @JSONField(name = "recommendAction") @Nullable RecommendAction recommendAction, @JSONField(name = "addText") @Nullable String addText, @JSONField(name = "countDown") @Nullable CountDownBean countDown, @JSONField(name = "subText") @Nullable String subText, @JSONField(name = "progressRing") @Nullable ProgressRing progressRing) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1452161006") ? (PromotionText) iSurgeon.surgeon$dispatch("-1452161006", new Object[]{this, text, backgroundColor, icon, recommendAction, addText, countDown, subText, progressRing}) : new PromotionText(text, backgroundColor, icon, recommendAction, addText, countDown, subText, progressRing);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1517297474")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1517297474", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof PromotionText)) {
            return false;
        }
        PromotionText promotionText = (PromotionText) other;
        return i.a(this.text, promotionText.text) && i.a(this.backgroundColor, promotionText.backgroundColor) && i.a(this.icon, promotionText.icon) && i.a(this.recommendAction, promotionText.recommendAction) && i.a(this.addText, promotionText.addText) && i.a(this.countDown, promotionText.countDown) && i.a(this.subText, promotionText.subText) && i.a(this.progressRing, promotionText.progressRing);
    }

    @Nullable
    public final String getAddText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1263798793") ? (String) iSurgeon.surgeon$dispatch("-1263798793", new Object[]{this}) : this.addText;
    }

    @Nullable
    public final String getBackgroundColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-804152354") ? (String) iSurgeon.surgeon$dispatch("-804152354", new Object[]{this}) : this.backgroundColor;
    }

    @Nullable
    public final CountDownBean getCountDown() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1484204380") ? (CountDownBean) iSurgeon.surgeon$dispatch("-1484204380", new Object[]{this}) : this.countDown;
    }

    @Nullable
    public final String getIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1559065286") ? (String) iSurgeon.surgeon$dispatch("1559065286", new Object[]{this}) : this.icon;
    }

    @Nullable
    public final ProgressRing getProgressRing() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "644254404") ? (ProgressRing) iSurgeon.surgeon$dispatch("644254404", new Object[]{this}) : this.progressRing;
    }

    @Nullable
    public final RecommendAction getRecommendAction() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2027881230") ? (RecommendAction) iSurgeon.surgeon$dispatch("-2027881230", new Object[]{this}) : this.recommendAction;
    }

    @Nullable
    public final String getSubText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-747827562") ? (String) iSurgeon.surgeon$dispatch("-747827562", new Object[]{this}) : this.subText;
    }

    @Nullable
    public final String getText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-877979270") ? (String) iSurgeon.surgeon$dispatch("-877979270", new Object[]{this}) : this.text;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1331091193")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1331091193", new Object[]{this})).intValue();
        }
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.backgroundColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.icon;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        RecommendAction recommendAction = this.recommendAction;
        int iHashCode4 = (iHashCode3 + (recommendAction == null ? 0 : recommendAction.hashCode())) * 31;
        String str4 = this.addText;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        CountDownBean countDownBean = this.countDown;
        int iHashCode6 = (iHashCode5 + (countDownBean == null ? 0 : countDownBean.hashCode())) * 31;
        String str5 = this.subText;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        ProgressRing progressRing = this.progressRing;
        return iHashCode7 + (progressRing != null ? progressRing.hashCode() : 0);
    }

    public final void setAddText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2139310497")) {
            iSurgeon.surgeon$dispatch("-2139310497", new Object[]{this, str});
        } else {
            this.addText = str;
        }
    }

    public final void setBackgroundColor(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1122894168")) {
            iSurgeon.surgeon$dispatch("1122894168", new Object[]{this, str});
        } else {
            this.backgroundColor = str;
        }
    }

    public final void setCountDown(@Nullable CountDownBean countDownBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-187525668")) {
            iSurgeon.surgeon$dispatch("-187525668", new Object[]{this, countDownBean});
        } else {
            this.countDown = countDownBean;
        }
    }

    public final void setIcon(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "793626840")) {
            iSurgeon.surgeon$dispatch("793626840", new Object[]{this, str});
        } else {
            this.icon = str;
        }
    }

    public final void setProgressRing(@Nullable ProgressRing progressRing) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-862357964")) {
            iSurgeon.surgeon$dispatch("-862357964", new Object[]{this, progressRing});
        } else {
            this.progressRing = progressRing;
        }
    }

    public final void setRecommendAction(@Nullable RecommendAction recommendAction) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "449285196")) {
            iSurgeon.surgeon$dispatch("449285196", new Object[]{this, recommendAction});
        } else {
            this.recommendAction = recommendAction;
        }
    }

    public final void setSubText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "970895776")) {
            iSurgeon.surgeon$dispatch("970895776", new Object[]{this, str});
        } else {
            this.subText = str;
        }
    }

    public final void setText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1740310364")) {
            iSurgeon.surgeon$dispatch("-1740310364", new Object[]{this, str});
        } else {
            this.text = str;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "903257643")) {
            return (String) iSurgeon.surgeon$dispatch("903257643", new Object[]{this});
        }
        return "PromotionText(text=" + this.text + ", backgroundColor=" + this.backgroundColor + ", icon=" + this.icon + ", recommendAction=" + this.recommendAction + ", addText=" + this.addText + ", countDown=" + this.countDown + ", subText=" + this.subText + ", progressRing=" + this.progressRing + ')';
    }

    public PromotionText(@JSONField(name = "text") @Nullable String str, @JSONField(alternateNames = {"backgroundColor", "bgColor"}) @Nullable String str2, @JSONField(name = "icon") @Nullable String str3, @JSONField(name = "recommendAction") @Nullable RecommendAction recommendAction, @JSONField(name = "addText") @Nullable String str4, @JSONField(name = "countDown") @Nullable CountDownBean countDownBean, @JSONField(name = "subText") @Nullable String str5, @JSONField(name = "progressRing") @Nullable ProgressRing progressRing) {
        this.text = str;
        this.backgroundColor = str2;
        this.icon = str3;
        this.recommendAction = recommendAction;
        this.addText = str4;
        this.countDown = countDownBean;
        this.subText = str5;
        this.progressRing = progressRing;
    }

    public /* synthetic */ PromotionText(String str, String str2, String str3, RecommendAction recommendAction, String str4, CountDownBean countDownBean, String str5, ProgressRing progressRing, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? null : str, (i12 & 2) != 0 ? null : str2, (i12 & 4) != 0 ? null : str3, (i12 & 8) != 0 ? null : recommendAction, (i12 & 16) != 0 ? null : str4, (i12 & 32) != 0 ? null : countDownBean, (i12 & 64) != 0 ? null : str5, (i12 & 128) != 0 ? null : progressRing);
    }
}
