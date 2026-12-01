package com.aliexpress.module.shippingaddress.pojo;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u0000 -2\u00020\u0001:\u0002,-B\u0005¢\u0006\u0002\u0010\u0002R&\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0014\"\u0004\b\u001f\u0010\u0016R\u001c\u0010 \u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001a\"\u0004\b\"\u0010\u001cR\u001c\u0010#\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0014\"\u0004\b%\u0010\u0016R\u001c\u0010&\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0014\"\u0004\b(\u0010\u0016R\u001c\u0010)\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001a\"\u0004\b+\u0010\u001c¨\u0006."}, d2 = {"Lcom/aliexpress/module/shippingaddress/pojo/DialogData;", "Ljava/io/Serializable;", "()V", "actionBtns", "", "Lcom/aliexpress/module/shippingaddress/pojo/DialogData$ActionBtn;", "getActionBtns", "()Ljava/util/List;", "setActionBtns", "(Ljava/util/List;)V", "btnAlignType", "", "getBtnAlignType", "()Ljava/lang/Integer;", "setBtnAlignType", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "content", "", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "ext", "Lcom/alibaba/fastjson/JSONObject;", "getExt", "()Lcom/alibaba/fastjson/JSONObject;", "setExt", "(Lcom/alibaba/fastjson/JSONObject;)V", "popupIf", "getPopupIf", "setPopupIf", "recmdInfo", "getRecmdInfo", "setRecmdInfo", "sceneCode", "getSceneCode", "setSceneCode", "title", "getTitle", "setTitle", "utParams", "getUtParams", "setUtParams", "ActionBtn", "Companion", "module-shipping-address_release"}, k = 1, mv = {1, 4, 2})
public final class DialogData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String ACTION_URL = "url";

    @NotNull
    public static final String POP_LEAVE = "leave";

    @NotNull
    public static final String POP_RENDER = "render";

    @NotNull
    public static final String POP_SUBMIT = "submit";

    @JSONField(name = "actionButtons")
    @Nullable
    private List<ActionBtn> actionBtns;

    @Nullable
    private Integer btnAlignType;

    @Nullable
    private String content;

    @Nullable
    private JSONObject ext;

    @Nullable
    private String popupIf;

    @Nullable
    private JSONObject recmdInfo;

    @Nullable
    private String sceneCode;

    @Nullable
    private String title;

    @Nullable
    private JSONObject utParams;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\bR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0006\"\u0004\b\u001b\u0010\bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\f\"\u0004\b\u001e\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/aliexpress/module/shippingaddress/pojo/DialogData$ActionBtn;", "Ljava/io/Serializable;", "()V", "actionType", "", "getActionType", "()Ljava/lang/String;", "setActionType", "(Ljava/lang/String;)V", "echoParams", "Lcom/alibaba/fastjson/JSONObject;", "getEchoParams", "()Lcom/alibaba/fastjson/JSONObject;", "setEchoParams", "(Lcom/alibaba/fastjson/JSONObject;)V", "style", "", "getStyle", "()Ljava/lang/Integer;", "setStyle", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "title", "getTitle", "setTitle", "url", "getUrl", "setUrl", "utParams", "getUtParams", "setUtParams", "module-shipping-address_release"}, k = 1, mv = {1, 4, 2})
    public static final class ActionBtn implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private String actionType;

        @Nullable
        private JSONObject echoParams;

        @Nullable
        private Integer style;

        @Nullable
        private String title;

        @Nullable
        private String url;

        @Nullable
        private JSONObject utParams;

        @Nullable
        public final String getActionType() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1073899133") ? (String) iSurgeon.surgeon$dispatch("1073899133", new Object[]{this}) : this.actionType;
        }

        @Nullable
        public final JSONObject getEchoParams() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1458229176") ? (JSONObject) iSurgeon.surgeon$dispatch("-1458229176", new Object[]{this}) : this.echoParams;
        }

        @Nullable
        public final Integer getStyle() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "455760237") ? (Integer) iSurgeon.surgeon$dispatch("455760237", new Object[]{this}) : this.style;
        }

        @Nullable
        public final String getTitle() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1967848255") ? (String) iSurgeon.surgeon$dispatch("-1967848255", new Object[]{this}) : this.title;
        }

        @Nullable
        public final String getUrl() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1442855464") ? (String) iSurgeon.surgeon$dispatch("-1442855464", new Object[]{this}) : this.url;
        }

        @Nullable
        public final JSONObject getUtParams() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "846474382") ? (JSONObject) iSurgeon.surgeon$dispatch("846474382", new Object[]{this}) : this.utParams;
        }

        public final void setActionType(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1116218625")) {
                iSurgeon.surgeon$dispatch("1116218625", new Object[]{this, str});
            } else {
                this.actionType = str;
            }
        }

        public final void setEchoParams(@Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-753167660")) {
                iSurgeon.surgeon$dispatch("-753167660", new Object[]{this, jSONObject});
            } else {
                this.echoParams = jSONObject;
            }
        }

        public final void setStyle(@Nullable Integer num) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "144847973")) {
                iSurgeon.surgeon$dispatch("144847973", new Object[]{this, num});
            } else {
                this.style = num;
            }
        }

        public final void setTitle(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1617613781")) {
                iSurgeon.surgeon$dispatch("1617613781", new Object[]{this, str});
            } else {
                this.title = str;
            }
        }

        public final void setUrl(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-360298338")) {
                iSurgeon.surgeon$dispatch("-360298338", new Object[]{this, str});
            } else {
                this.url = str;
            }
        }

        public final void setUtParams(@Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-52252082")) {
                iSurgeon.surgeon$dispatch("-52252082", new Object[]{this, jSONObject});
            } else {
                this.utParams = jSONObject;
            }
        }
    }

    @Nullable
    public final List<ActionBtn> getActionBtns() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "991399811") ? (List) iSurgeon.surgeon$dispatch("991399811", new Object[]{this}) : this.actionBtns;
    }

    @Nullable
    public final Integer getBtnAlignType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1118851893") ? (Integer) iSurgeon.surgeon$dispatch("1118851893", new Object[]{this}) : this.btnAlignType;
    }

    @Nullable
    public final String getContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-55349856") ? (String) iSurgeon.surgeon$dispatch("-55349856", new Object[]{this}) : this.content;
    }

    @Nullable
    public final JSONObject getExt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "345476472") ? (JSONObject) iSurgeon.surgeon$dispatch("345476472", new Object[]{this}) : this.ext;
    }

    @Nullable
    public final String getPopupIf() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-123494384") ? (String) iSurgeon.surgeon$dispatch("-123494384", new Object[]{this}) : this.popupIf;
    }

    @Nullable
    public final JSONObject getRecmdInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1018305700") ? (JSONObject) iSurgeon.surgeon$dispatch("1018305700", new Object[]{this}) : this.recmdInfo;
    }

    @Nullable
    public final String getSceneCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1319564992") ? (String) iSurgeon.surgeon$dispatch("1319564992", new Object[]{this}) : this.sceneCode;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1078231809") ? (String) iSurgeon.surgeon$dispatch("-1078231809", new Object[]{this}) : this.title;
    }

    @Nullable
    public final JSONObject getUtParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "521163084") ? (JSONObject) iSurgeon.surgeon$dispatch("521163084", new Object[]{this}) : this.utParams;
    }

    public final void setActionBtns(@Nullable List<ActionBtn> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1691841961")) {
            iSurgeon.surgeon$dispatch("1691841961", new Object[]{this, list});
        } else {
            this.actionBtns = list;
        }
    }

    public final void setBtnAlignType(@Nullable Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1247718859")) {
            iSurgeon.surgeon$dispatch("-1247718859", new Object[]{this, num});
        } else {
            this.btnAlignType = num;
        }
    }

    public final void setContent(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "962868182")) {
            iSurgeon.surgeon$dispatch("962868182", new Object[]{this, str});
        } else {
            this.content = str;
        }
    }

    public final void setExt(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "909123852")) {
            iSurgeon.surgeon$dispatch("909123852", new Object[]{this, jSONObject});
        } else {
            this.ext = jSONObject;
        }
    }

    public final void setPopupIf(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1149612186")) {
            iSurgeon.surgeon$dispatch("-1149612186", new Object[]{this, str});
        } else {
            this.popupIf = str;
        }
    }

    public final void setRecmdInfo(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1848152160")) {
            iSurgeon.surgeon$dispatch("1848152160", new Object[]{this, jSONObject});
        } else {
            this.recmdInfo = jSONObject;
        }
    }

    public final void setSceneCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "286604214")) {
            iSurgeon.surgeon$dispatch("286604214", new Object[]{this, str});
        } else {
            this.sceneCode = str;
        }
    }

    public final void setTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-869047465")) {
            iSurgeon.surgeon$dispatch("-869047465", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }

    public final void setUtParams(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1546967728")) {
            iSurgeon.surgeon$dispatch("-1546967728", new Object[]{this, jSONObject});
        } else {
            this.utParams = jSONObject;
        }
    }
}
