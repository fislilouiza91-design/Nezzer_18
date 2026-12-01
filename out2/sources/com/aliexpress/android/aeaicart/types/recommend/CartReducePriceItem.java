package com.aliexpress.android.aeaicart.types.recommend;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u0000 22\u00020\u0001:\u000234B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010#\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\r\u001a\u0004\b$\u0010\u000f\"\u0004\b%\u0010\u0011R$\u0010&\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\r\u001a\u0004\b'\u0010\u000f\"\u0004\b(\u0010\u0011R$\u0010)\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010\r\u001a\u0004\b*\u0010\u000f\"\u0004\b+\u0010\u0011R$\u0010,\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010\r\u001a\u0004\b-\u0010\u000f\"\u0004\b.\u0010\u0011R$\u0010/\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010\u0017\u001a\u0004\b0\u0010\u0019\"\u0004\b1\u0010\u001b¨\u00065"}, d2 = {"Lcom/aliexpress/android/aeaicart/types/recommend/CartReducePriceItem;", "Ljava/io/Serializable;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "hasCollected", "Z", "getHasCollected", "()Z", "setHasCollected", "(Z)V", InitSecurityBridge.BLANK_STRING, "businessType", "Ljava/lang/String;", "getBusinessType", "()Ljava/lang/String;", "setBusinessType", "(Ljava/lang/String;)V", "subBizType", "getSubBizType", "setSubBizType", "Lcom/alibaba/fastjson/JSONObject;", "extendDTO", "Lcom/alibaba/fastjson/JSONObject;", "getExtendDTO", "()Lcom/alibaba/fastjson/JSONObject;", "setExtendDTO", "(Lcom/alibaba/fastjson/JSONObject;)V", "Lcom/aliexpress/android/aeaicart/types/recommend/CartReducePriceItem$ButtonDTO;", "button", "Lcom/aliexpress/android/aeaicart/types/recommend/CartReducePriceItem$ButtonDTO;", "getButton", "()Lcom/aliexpress/android/aeaicart/types/recommend/CartReducePriceItem$ButtonDTO;", "setButton", "(Lcom/aliexpress/android/aeaicart/types/recommend/CartReducePriceItem$ButtonDTO;)V", "recommendImg", "getRecommendImg", "setRecommendImg", "recommendContent", "getRecommendContent", "setRecommendContent", "bgImg", "getBgImg", "setBgImg", "bgColor", "getBgColor", "setBgColor", "popInfo", "getPopInfo", "setPopInfo", "Companion", "ButtonDTO", "a", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CartReducePriceItem implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String REDUCE_TYPE_RECOMMEND = "ITEM_RECOMMEND";

    @NotNull
    public static final String REDUCE_TYPE_SHOP_COUPON = "SHOP_RED_PACKET";

    @NotNull
    public static final String REDUCE_TYPE_SUBVENTION = "PRODUCT_SUBVENTION";

    @Nullable
    private String bgColor;

    @Nullable
    private String bgImg;

    @Nullable
    private String businessType;

    @Nullable
    private ButtonDTO button;

    @Nullable
    private JSONObject extendDTO;
    private boolean hasCollected;

    @Nullable
    private JSONObject popInfo;

    @Nullable
    private String recommendContent;

    @Nullable
    private String recommendImg;

    @Nullable
    private String subBizType;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/aliexpress/android/aeaicart/types/recommend/CartReducePriceItem$ButtonDTO;", "Ljava/io/Serializable;", "()V", "showButton", InitSecurityBridge.BLANK_STRING, "getShowButton", "()Z", "setShowButton", "(Z)V", AEDetailRichTextBannerItem.TYPE_TEXT, InitSecurityBridge.BLANK_STRING, "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "transitionText", "getTransitionText", "setTransitionText", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class ButtonDTO implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private boolean showButton;

        @Nullable
        private String text;

        @Nullable
        private String transitionText;

        public final boolean getShowButton() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1456433865") ? ((Boolean) iSurgeon.surgeon$dispatch("1456433865", new Object[]{this})).booleanValue() : this.showButton;
        }

        @Nullable
        public final String getText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1855989465") ? (String) iSurgeon.surgeon$dispatch("1855989465", new Object[]{this}) : this.text;
        }

        @Nullable
        public final String getTransitionText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1559100402") ? (String) iSurgeon.surgeon$dispatch("-1559100402", new Object[]{this}) : this.transitionText;
        }

        public final void setShowButton(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1259669691")) {
                iSurgeon.surgeon$dispatch("1259669691", new Object[]{this, Boolean.valueOf(z)});
            } else {
                this.showButton = z;
            }
        }

        public final void setText(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1408341797")) {
                iSurgeon.surgeon$dispatch("1408341797", new Object[]{this, str});
            } else {
                this.text = str;
            }
        }

        public final void setTransitionText(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-204578928")) {
                iSurgeon.surgeon$dispatch("-204578928", new Object[]{this, str});
            } else {
                this.transitionText = str;
            }
        }
    }

    @Nullable
    public final String getBgColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1956174111") ? (String) iSurgeon.surgeon$dispatch("1956174111", new Object[]{this}) : this.bgColor;
    }

    @Nullable
    public final String getBgImg() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1365277119") ? (String) iSurgeon.surgeon$dispatch("1365277119", new Object[]{this}) : this.bgImg;
    }

    @Nullable
    public final String getBusinessType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1771132561") ? (String) iSurgeon.surgeon$dispatch("-1771132561", new Object[]{this}) : this.businessType;
    }

    @Nullable
    public final ButtonDTO getButton() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "937973480") ? (ButtonDTO) iSurgeon.surgeon$dispatch("937973480", new Object[]{this}) : this.button;
    }

    @Nullable
    public final JSONObject getExtendDTO() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-623936870") ? (JSONObject) iSurgeon.surgeon$dispatch("-623936870", new Object[]{this}) : this.extendDTO;
    }

    public final boolean getHasCollected() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1495006336") ? ((Boolean) iSurgeon.surgeon$dispatch("1495006336", new Object[]{this})).booleanValue() : this.hasCollected;
    }

    @Nullable
    public final JSONObject getPopInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1312662368") ? (JSONObject) iSurgeon.surgeon$dispatch("-1312662368", new Object[]{this}) : this.popInfo;
    }

    @Nullable
    public final String getRecommendContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1497170418") ? (String) iSurgeon.surgeon$dispatch("1497170418", new Object[]{this}) : this.recommendContent;
    }

    @Nullable
    public final String getRecommendImg() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1061888828") ? (String) iSurgeon.surgeon$dispatch("1061888828", new Object[]{this}) : this.recommendImg;
    }

    @Nullable
    public final String getSubBizType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1785955870") ? (String) iSurgeon.surgeon$dispatch("-1785955870", new Object[]{this}) : this.subBizType;
    }

    public final void setBgColor(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1104398281")) {
            iSurgeon.surgeon$dispatch("-1104398281", new Object[]{this, str});
        } else {
            this.bgColor = str;
        }
    }

    public final void setBgImg(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1865285271")) {
            iSurgeon.surgeon$dispatch("1865285271", new Object[]{this, str});
        } else {
            this.bgImg = str;
        }
    }

    public final void setBusinessType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1327346511")) {
            iSurgeon.surgeon$dispatch("1327346511", new Object[]{this, str});
        } else {
            this.businessType = str;
        }
    }

    public final void setButton(@Nullable ButtonDTO buttonDTO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2064617458")) {
            iSurgeon.surgeon$dispatch("2064617458", new Object[]{this, buttonDTO});
        } else {
            this.button = buttonDTO;
        }
    }

    public final void setExtendDTO(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1816727254")) {
            iSurgeon.surgeon$dispatch("-1816727254", new Object[]{this, jSONObject});
        } else {
            this.extendDTO = jSONObject;
        }
    }

    public final void setHasCollected(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1851841252")) {
            iSurgeon.surgeon$dispatch("1851841252", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.hasCollected = z;
        }
    }

    public final void setPopInfo(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1757717276")) {
            iSurgeon.surgeon$dispatch("-1757717276", new Object[]{this, jSONObject});
        } else {
            this.popInfo = jSONObject;
        }
    }

    public final void setRecommendContent(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2004152020")) {
            iSurgeon.surgeon$dispatch("-2004152020", new Object[]{this, str});
        } else {
            this.recommendContent = str;
        }
    }

    public final void setRecommendImg(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1043303646")) {
            iSurgeon.surgeon$dispatch("-1043303646", new Object[]{this, str});
        } else {
            this.recommendImg = str;
        }
    }

    public final void setSubBizType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1639940548")) {
            iSurgeon.surgeon$dispatch("-1639940548", new Object[]{this, str});
        } else {
            this.subBizType = str;
        }
    }
}
