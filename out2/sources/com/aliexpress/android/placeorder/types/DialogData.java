package com.aliexpress.android.placeorder.types;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.LoginRefererHolder;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 12\u00020\u00012\u00020\u0002:\u0003234B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR$\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000bR$\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0007\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u000bR$\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0007\u001a\u0004\b\u0016\u0010\t\"\u0004\b\u0017\u0010\u000bR$\u0010\u0018\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0007\u001a\u0004\b\u0019\u0010\t\"\u0004\b\u001a\u0010\u000bR\"\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R*\u0010$\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010+\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u00065"}, d2 = {"Lcom/aliexpress/android/placeorder/types/DialogData;", "Lcom/aliexpress/android/placeorder/types/WithUtParams;", "Ljava/io/Serializable;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "content", "getContent", "setContent", "helpText", "getHelpText", "setHelpText", "bgImgUrl", "getBgImgUrl", "setBgImgUrl", "sceneCode", "getSceneCode", "setSceneCode", "popupIf", "getPopupIf", "setPopupIf", InitSecurityBridge.BLANK_STRING, "btnAlignType", "I", "getBtnAlignType", "()I", "setBtnAlignType", "(I)V", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/placeorder/types/DialogData$ActionBtn;", "actionBtns", "Ljava/util/List;", "getActionBtns", "()Ljava/util/List;", "setActionBtns", "(Ljava/util/List;)V", "Lcom/alibaba/fastjson/JSONObject;", LoginRefererHolder.EXT_PARAM, "Lcom/alibaba/fastjson/JSONObject;", "getExt", "()Lcom/alibaba/fastjson/JSONObject;", "setExt", "(Lcom/alibaba/fastjson/JSONObject;)V", "Companion", "ActionBtn", "a", "RightBean", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DialogData extends WithUtParams implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    public static final String SCENE_CODE_ADDRESS_NEED_REPLENISH = "ADDRESS_NEED_REPLENISH";

    @NotNull
    public static final String SCENE_CODE_BRAZIL_CPF_IS_NULL = "BRAZIL_CPF_IS_NULL";

    @JSONField(name = "actionBtns")
    @Nullable
    private List<ActionBtn> actionBtns;

    @JSONField(name = "bgImgUrl")
    @Nullable
    private String bgImgUrl;

    @JSONField(name = "btnAlignType")
    private int btnAlignType;

    @JSONField(name = "content")
    @Nullable
    private String content;

    @JSONField(name = LoginRefererHolder.EXT_PARAM)
    @Nullable
    private JSONObject ext;

    @JSONField(name = "helpText")
    @Nullable
    private String helpText;

    @JSONField(name = "popupIf")
    @Nullable
    private String popupIf;

    @JSONField(name = "sceneCode")
    @Nullable
    private String sceneCode;

    @JSONField(name = "title")
    @Nullable
    private String title;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000  2\u00020\u00012\u00020\u0002:\u0001!B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0014\u0010\t\"\u0004\b\u0015\u0010\u000bR$\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0007\u001a\u0004\b\u0017\u0010\t\"\u0004\b\u0018\u0010\u000bR$\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/aliexpress/android/placeorder/types/DialogData$ActionBtn;", "Lcom/aliexpress/android/placeorder/types/WithUtParams;", "Ljava/io/Serializable;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", InitSecurityBridge.BLANK_STRING, "style", "I", "getStyle", "()I", "setStyle", "(I)V", "actionType", "getActionType", "setActionType", ActionBtn.ACTION_URL, "getUrl", "setUrl", "Lcom/alibaba/fastjson/JSONObject;", "echoParams", "Lcom/alibaba/fastjson/JSONObject;", "getEchoParams", "()Lcom/alibaba/fastjson/JSONObject;", "setEchoParams", "(Lcom/alibaba/fastjson/JSONObject;)V", "Companion", "a", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class ActionBtn extends WithUtParams implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

        @NotNull
        public static final String ACTION_URL = "url";

        @NotNull
        public static final String ADDRESS_LIST = "addressList";

        @NotNull
        public static final String ADDR_EDIT = "addrEdit";

        @NotNull
        public static final String ADDR_INFO_FILLED = "addrInfoFilled";

        @NotNull
        public static final String ADDR_UPDATE = "addrUpdate";

        @NotNull
        public static final String CONTINUE_TO_CREATE_ORDER = "continueToCreateOrder";

        @NotNull
        public static final String CPF_CONTINUE = "cpfContinue";

        @NotNull
        public static final String ROLL_BACK_PROMOTION = "ROLL_BACK_PROMOTION";

        @NotNull
        public static final String SELECT_BETTER_PROMOTION = "selectBetterPromotion";

        @NotNull
        public static final String TO_HOUSE_DELIVERY = "toHouseDelivery";

        @NotNull
        public static final String WINE_LEGAL = "wineLegal";

        @JSONField(name = "actionType")
        @Nullable
        private String actionType;

        @JSONField(name = "echoParams")
        @Nullable
        private JSONObject echoParams;

        @JSONField(name = "style")
        private int style;

        @JSONField(name = "title")
        @Nullable
        private String title;

        @JSONField(name = ACTION_URL)
        @Nullable
        private String url;

        @Nullable
        public final String getActionType() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-457643362") ? (String) iSurgeon.surgeon$dispatch("-457643362", new Object[]{this}) : this.actionType;
        }

        @Nullable
        public final JSONObject getEchoParams() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1949055481") ? (JSONObject) iSurgeon.surgeon$dispatch("-1949055481", new Object[]{this}) : this.echoParams;
        }

        public final int getStyle() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "96678554") ? ((Integer) iSurgeon.surgeon$dispatch("96678554", new Object[]{this})).intValue() : this.style;
        }

        @Nullable
        public final String getTitle() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "408072192") ? (String) iSurgeon.surgeon$dispatch("408072192", new Object[]{this}) : this.title;
        }

        @Nullable
        public final String getUrl() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "289223895") ? (String) iSurgeon.surgeon$dispatch("289223895", new Object[]{this}) : this.url;
        }

        public final void setActionType(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "883041536")) {
                iSurgeon.surgeon$dispatch("883041536", new Object[]{this, str});
            } else {
                this.actionType = str;
            }
        }

        public final void setEchoParams(@Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1211086069")) {
                iSurgeon.surgeon$dispatch("1211086069", new Object[]{this, jSONObject});
            } else {
                this.echoParams = jSONObject;
            }
        }

        public final void setStyle(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "251090352")) {
                iSurgeon.surgeon$dispatch("251090352", new Object[]{this, Integer.valueOf(i)});
            } else {
                this.style = i;
            }
        }

        public final void setTitle(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2038263690")) {
                iSurgeon.surgeon$dispatch("-2038263690", new Object[]{this, str});
            } else {
                this.title = str;
            }
        }

        public final void setUrl(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1794554239")) {
                iSurgeon.surgeon$dispatch("1794554239", new Object[]{this, str});
            } else {
                this.url = str;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR \u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/aliexpress/android/placeorder/types/DialogData$RightBean;", "Ljava/io/Serializable;", "()V", "color", InitSecurityBridge.BLANK_STRING, "getColor", "()Ljava/lang/String;", "setColor", "(Ljava/lang/String;)V", AEDetailRichTextBannerItem.TYPE_ICON, "getIcon", "setIcon", AEDetailRichTextBannerItem.TYPE_TEXT, "getText", "setText", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class RightBean implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JSONField(name = "color")
        @Nullable
        private String color;

        @JSONField(name = AEDetailRichTextBannerItem.TYPE_ICON)
        @Nullable
        private String icon;

        @JSONField(name = AEDetailRichTextBannerItem.TYPE_TEXT)
        @Nullable
        private String text;

        @Nullable
        public final String getColor() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-438637903") ? (String) iSurgeon.surgeon$dispatch("-438637903", new Object[]{this}) : this.color;
        }

        @Nullable
        public final String getIcon() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1733397919") ? (String) iSurgeon.surgeon$dispatch("-1733397919", new Object[]{this}) : this.icon;
        }

        @Nullable
        public final String getText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "124524821") ? (String) iSurgeon.surgeon$dispatch("124524821", new Object[]{this}) : this.text;
        }

        public final void setColor(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1778494437")) {
                iSurgeon.surgeon$dispatch("1778494437", new Object[]{this, str});
            } else {
                this.color = str;
            }
        }

        public final void setIcon(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1806482589")) {
                iSurgeon.surgeon$dispatch("1806482589", new Object[]{this, str});
            } else {
                this.icon = str;
            }
        }

        public final void setText(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-727454615")) {
                iSurgeon.surgeon$dispatch("-727454615", new Object[]{this, str});
            } else {
                this.text = str;
            }
        }
    }

    /* JADX INFO: renamed from: com.aliexpress.android.placeorder.types.DialogData$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        @Nullable
        public final DialogData a(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-612237264")) {
                return (DialogData) iSurgeon.surgeon$dispatch("-612237264", new Object[]{this, str});
            }
            if (str == null) {
                return null;
            }
            DialogData dialogData = (DialogData) JSON.parseObject(str, DialogData.class);
            List<ActionBtn> actionBtns = dialogData.getActionBtns();
            if (actionBtns != null) {
                for (ActionBtn actionBtn : actionBtns) {
                    String actionType = actionBtn.getActionType();
                    if (actionType == null || actionType.length() == 0) {
                        String url = actionBtn.getUrl();
                        if (url != null && url.length() != 0) {
                            actionBtn.setActionType(ActionBtn.ACTION_URL);
                        }
                    }
                }
            }
            return dialogData;
        }
    }

    @JvmStatic
    @Nullable
    public static final DialogData fromJson(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-591769880") ? (DialogData) iSurgeon.surgeon$dispatch("-591769880", new Object[]{str}) : INSTANCE.a(str);
    }

    @Nullable
    public final List<ActionBtn> getActionBtns() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1318945500") ? (List) iSurgeon.surgeon$dispatch("-1318945500", new Object[]{this}) : this.actionBtns;
    }

    @Nullable
    public final String getBgImgUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-581716511") ? (String) iSurgeon.surgeon$dispatch("-581716511", new Object[]{this}) : this.bgImgUrl;
    }

    public final int getBtnAlignType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1683768256") ? ((Integer) iSurgeon.surgeon$dispatch("-1683768256", new Object[]{this})).intValue() : this.btnAlignType;
    }

    @Nullable
    public final String getContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1099708449") ? (String) iSurgeon.surgeon$dispatch("-1099708449", new Object[]{this}) : this.content;
    }

    @Nullable
    public final JSONObject getExt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "330474969") ? (JSONObject) iSurgeon.surgeon$dispatch("330474969", new Object[]{this}) : this.ext;
    }

    @Nullable
    public final String getHelpText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1472530974") ? (String) iSurgeon.surgeon$dispatch("1472530974", new Object[]{this}) : this.helpText;
    }

    @Nullable
    public final String getPopupIf() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1167852977") ? (String) iSurgeon.surgeon$dispatch("-1167852977", new Object[]{this}) : this.popupIf;
    }

    @Nullable
    public final String getSceneCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1581662913") ? (String) iSurgeon.surgeon$dispatch("-1581662913", new Object[]{this}) : this.sceneCode;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "301685502") ? (String) iSurgeon.surgeon$dispatch("301685502", new Object[]{this}) : this.title;
    }

    public final void setActionBtns(@Nullable List<ActionBtn> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1209385944")) {
            iSurgeon.surgeon$dispatch("-1209385944", new Object[]{this, list});
        } else {
            this.actionBtns = list;
        }
    }

    public final void setBgImgUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-735670499")) {
            iSurgeon.surgeon$dispatch("-735670499", new Object[]{this, str});
        } else {
            this.bgImgUrl = str;
        }
    }

    public final void setBtnAlignType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2094060898")) {
            iSurgeon.surgeon$dispatch("2094060898", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.btnAlignType = i;
        }
    }

    public final void setContent(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1347477129")) {
            iSurgeon.surgeon$dispatch("-1347477129", new Object[]{this, str});
        } else {
            this.content = str;
        }
    }

    public final void setExt(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "444077259")) {
            iSurgeon.surgeon$dispatch("444077259", new Object[]{this, jSONObject});
        } else {
            this.ext = jSONObject;
        }
    }

    public final void setHelpText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1478507904")) {
            iSurgeon.surgeon$dispatch("-1478507904", new Object[]{this, str});
        } else {
            this.helpText = str;
        }
    }

    public final void setPopupIf(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "835009799")) {
            iSurgeon.surgeon$dispatch("835009799", new Object[]{this, str});
        } else {
            this.popupIf = str;
        }
    }

    public final void setSceneCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "542852375")) {
            iSurgeon.surgeon$dispatch("542852375", new Object[]{this, str});
        } else {
            this.sceneCode = str;
        }
    }

    public final void setTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1041283784")) {
            iSurgeon.surgeon$dispatch("-1041283784", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }
}
