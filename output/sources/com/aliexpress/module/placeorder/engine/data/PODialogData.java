package com.aliexpress.module.placeorder.engine.data;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 ;2\u00020\u00012\u00020\u0002:\u0003<=>B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR$\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000bR$\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0007\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u000bR$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u001c\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0007\u001a\u0004\b\u001d\u0010\t\"\u0004\b\u001e\u0010\u000bR$\u0010\u001f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0007\u001a\u0004\b \u0010\t\"\u0004\b!\u0010\u000bR*\u0010$\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010+\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u00102\u001a\u0004\u0018\u0001018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R$\u00108\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010\u0007\u001a\u0004\b9\u0010\t\"\u0004\b:\u0010\u000b¨\u0006?"}, d2 = {"Lcom/aliexpress/module/placeorder/engine/data/PODialogData;", "Ljava/io/Serializable;", "Lcom/aliexpress/module/placeorder/engine/data/WithUtParams;", "<init>", "()V", "", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "content", "getContent", "setContent", "bgImgUrl", "getBgImgUrl", "setBgImgUrl", "helpText", "getHelpText", "setHelpText", "", "btnAlignType", "Ljava/lang/Integer;", "getBtnAlignType", "()Ljava/lang/Integer;", "setBtnAlignType", "(Ljava/lang/Integer;)V", "sceneCode", "getSceneCode", "setSceneCode", "popupIf", "getPopupIf", "setPopupIf", "", "Lcom/aliexpress/module/placeorder/engine/data/PODialogData$ActionBtn;", "actionBtns", "Ljava/util/List;", "getActionBtns", "()Ljava/util/List;", "setActionBtns", "(Ljava/util/List;)V", "Lcom/alibaba/fastjson/JSONObject;", "ext", "Lcom/alibaba/fastjson/JSONObject;", "getExt", "()Lcom/alibaba/fastjson/JSONObject;", "setExt", "(Lcom/alibaba/fastjson/JSONObject;)V", "Lcom/aliexpress/module/placeorder/engine/data/PODialogData$AHETemplate;", AHEWrapperView.TEMPLATE, "Lcom/aliexpress/module/placeorder/engine/data/PODialogData$AHETemplate;", "getTemplate", "()Lcom/aliexpress/module/placeorder/engine/data/PODialogData$AHETemplate;", "setTemplate", "(Lcom/aliexpress/module/placeorder/engine/data/PODialogData$AHETemplate;)V", "type", "getType", "setType", "Companion", "AHETemplate", "ActionBtn", "a", "engine_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PODialogData extends WithUtParams implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String ACTION_URL = "url";

    @NotNull
    public static final String POP_LEAVE = "leave";

    @NotNull
    public static final String POP_RENDER = "render";

    @NotNull
    public static final String POP_SUBMIT = "submit";

    @Nullable
    private List<ActionBtn> actionBtns;

    @Nullable
    private String bgImgUrl;

    @Nullable
    private Integer btnAlignType;

    @Nullable
    private String content;

    @Nullable
    private JSONObject ext;

    @Nullable
    private String helpText;

    @Nullable
    private String popupIf;

    @Nullable
    private String sceneCode;

    @Nullable
    private AHETemplate template;

    @Nullable
    private String title;

    @Nullable
    private String type;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/aliexpress/module/placeorder/engine/data/PODialogData$AHETemplate;", "Ljava/io/Serializable;", "()V", "name", "", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "url", "getUrl", "setUrl", "version", "getVersion", "setVersion", "engine_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class AHETemplate implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private String name;

        @Nullable
        private String url;

        @Nullable
        private String version;

        @Nullable
        public final String getName() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-138948342") ? (String) iSurgeon.surgeon$dispatch("-138948342", new Object[]{this}) : this.name;
        }

        @Nullable
        public final String getUrl() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-989070586") ? (String) iSurgeon.surgeon$dispatch("-989070586", new Object[]{this}) : this.url;
        }

        @Nullable
        public final String getVersion() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "953744879") ? (String) iSurgeon.surgeon$dispatch("953744879", new Object[]{this}) : this.version;
        }

        public final void setName(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-305188076")) {
                iSurgeon.surgeon$dispatch("-305188076", new Object[]{this, str});
            } else {
                this.name = str;
            }
        }

        public final void setUrl(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "822130992")) {
                iSurgeon.surgeon$dispatch("822130992", new Object[]{this, str});
            } else {
                this.url = str;
            }
        }

        public final void setVersion(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2114933401")) {
                iSurgeon.surgeon$dispatch("-2114933401", new Object[]{this, str});
            } else {
                this.version = str;
            }
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0007\"\u0004\b\u0019\u0010\tR\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0007\"\u0004\b\u001c\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/aliexpress/module/placeorder/engine/data/PODialogData$ActionBtn;", "Ljava/io/Serializable;", "Lcom/aliexpress/module/placeorder/engine/data/WithUtParams;", "()V", "actionType", "", "getActionType", "()Ljava/lang/String;", "setActionType", "(Ljava/lang/String;)V", "echoParams", "Lcom/alibaba/fastjson/JSONObject;", "getEchoParams", "()Lcom/alibaba/fastjson/JSONObject;", "setEchoParams", "(Lcom/alibaba/fastjson/JSONObject;)V", "style", "", "getStyle", "()Ljava/lang/Integer;", "setStyle", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "title", "getTitle", "setTitle", "url", "getUrl", "setUrl", "engine_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class ActionBtn extends WithUtParams implements Serializable {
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
        public final String getActionType() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "40218625") ? (String) iSurgeon.surgeon$dispatch("40218625", new Object[]{this}) : this.actionType;
        }

        @Nullable
        public final JSONObject getEchoParams() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1540173380") ? (JSONObject) iSurgeon.surgeon$dispatch("1540173380", new Object[]{this}) : this.echoParams;
        }

        @Nullable
        public final Integer getStyle() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "43451633") ? (Integer) iSurgeon.surgeon$dispatch("43451633", new Object[]{this}) : this.style;
        }

        @Nullable
        public final String getTitle() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-318580547") ? (String) iSurgeon.surgeon$dispatch("-318580547", new Object[]{this}) : this.title;
        }

        @Nullable
        public final String getUrl() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-60135212") ? (String) iSurgeon.surgeon$dispatch("-60135212", new Object[]{this}) : this.url;
        }

        public final void setActionType(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-863106051")) {
                iSurgeon.surgeon$dispatch("-863106051", new Object[]{this, str});
            } else {
                this.actionType = str;
            }
        }

        public final void setEchoParams(@Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2002998360")) {
                iSurgeon.surgeon$dispatch("2002998360", new Object[]{this, jSONObject});
            } else {
                this.echoParams = jSONObject;
            }
        }

        public final void setStyle(@Nullable Integer num) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "248183137")) {
                iSurgeon.surgeon$dispatch("248183137", new Object[]{this, num});
            } else {
                this.style = num;
            }
        }

        public final void setTitle(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1205305177")) {
                iSurgeon.surgeon$dispatch("1205305177", new Object[]{this, str});
            } else {
                this.title = str;
            }
        }

        public final void setUrl(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-445643486")) {
                iSurgeon.surgeon$dispatch("-445643486", new Object[]{this, str});
            } else {
                this.url = str;
            }
        }
    }

    @Nullable
    public final List<ActionBtn> getActionBtns() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "622460679") ? (List) iSurgeon.surgeon$dispatch("622460679", new Object[]{this}) : this.actionBtns;
    }

    @Nullable
    public final String getBgImgUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1359689668") ? (String) iSurgeon.surgeon$dispatch("1359689668", new Object[]{this}) : this.bgImgUrl;
    }

    @Nullable
    public final Integer getBtnAlignType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1793395151") ? (Integer) iSurgeon.surgeon$dispatch("-1793395151", new Object[]{this}) : this.btnAlignType;
    }

    @Nullable
    public final String getContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1868366436") ? (String) iSurgeon.surgeon$dispatch("-1868366436", new Object[]{this}) : this.content;
    }

    @Nullable
    public final JSONObject getExt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-746100740") ? (JSONObject) iSurgeon.surgeon$dispatch("-746100740", new Object[]{this}) : this.ext;
    }

    @Nullable
    public final String getHelpText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-881030143") ? (String) iSurgeon.surgeon$dispatch("-881030143", new Object[]{this}) : this.helpText;
    }

    @Nullable
    public final String getPopupIf() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1936510964") ? (String) iSurgeon.surgeon$dispatch("-1936510964", new Object[]{this}) : this.popupIf;
    }

    @Nullable
    public final String getSceneCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1527613508") ? (String) iSurgeon.surgeon$dispatch("-1527613508", new Object[]{this}) : this.sceneCode;
    }

    @Nullable
    public final AHETemplate getTemplate() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "340262963") ? (AHETemplate) iSurgeon.surgeon$dispatch("340262963", new Object[]{this}) : this.template;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2030492667") ? (String) iSurgeon.surgeon$dispatch("2030492667", new Object[]{this}) : this.title;
    }

    @Nullable
    public final String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-833117907") ? (String) iSurgeon.surgeon$dispatch("-833117907", new Object[]{this}) : this.type;
    }

    public final void setActionBtns(@Nullable List<ActionBtn> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1155336539")) {
            iSurgeon.surgeon$dispatch("-1155336539", new Object[]{this, list});
        } else {
            this.actionBtns = list;
        }
    }

    public final void setBgImgUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-681621094")) {
            iSurgeon.surgeon$dispatch("-681621094", new Object[]{this, str});
        } else {
            this.bgImgUrl = str;
        }
    }

    public final void setBtnAlignType(@Nullable Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1333064007")) {
            iSurgeon.surgeon$dispatch("-1333064007", new Object[]{this, num});
        } else {
            this.btnAlignType = num;
        }
    }

    public final void setContent(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "593929050")) {
            iSurgeon.surgeon$dispatch("593929050", new Object[]{this, str});
        } else {
            this.content = str;
        }
    }

    public final void setExt(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1429968648")) {
            iSurgeon.surgeon$dispatch("1429968648", new Object[]{this, jSONObject});
        } else {
            this.ext = jSONObject;
        }
    }

    public final void setHelpText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1424458499")) {
            iSurgeon.surgeon$dispatch("-1424458499", new Object[]{this, str});
        } else {
            this.helpText = str;
        }
    }

    public final void setPopupIf(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1518551318")) {
            iSurgeon.surgeon$dispatch("-1518551318", new Object[]{this, str});
        } else {
            this.popupIf = str;
        }
    }

    public final void setSceneCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2076583366")) {
            iSurgeon.surgeon$dispatch("-2076583366", new Object[]{this, str});
        } else {
            this.sceneCode = str;
        }
    }

    public final void setTemplate(@Nullable AHETemplate aHETemplate) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1971220873")) {
            iSurgeon.surgeon$dispatch("1971220873", new Object[]{this, aHETemplate});
        } else {
            this.template = aHETemplate;
        }
    }

    public final void setTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1012130779")) {
            iSurgeon.surgeon$dispatch("1012130779", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }

    public final void setType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-349608111")) {
            iSurgeon.surgeon$dispatch("-349608111", new Object[]{this, str});
        } else {
            this.type = str;
        }
    }
}
