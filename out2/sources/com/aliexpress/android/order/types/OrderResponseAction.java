package com.aliexpress.android.order.types;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.sky.auth.user.pojo.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.io.Serializable;
import java.util.HashMap;
import ke.i;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001d\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u0019\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018¨\u0006\u001f"}, d2 = {"Lcom/aliexpress/android/order/types/OrderResponseAction;", "Ljava/io/Serializable;", "<init>", "()V", "Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$DialogData;", "dialogData", "Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$DialogData;", "getDialogData", "()Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$DialogData;", "setDialogData", "(Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$DialogData;)V", "Lcom/aliexpress/android/order/types/OrderResponseAction$OmOrderToast;", "omOrderToast", "Lcom/aliexpress/android/order/types/OrderResponseAction$OmOrderToast;", "getOmOrderToast", "()Lcom/aliexpress/android/order/types/OrderResponseAction$OmOrderToast;", "setOmOrderToast", "(Lcom/aliexpress/android/order/types/OrderResponseAction$OmOrderToast;)V", InitSecurityBridge.BLANK_STRING, "message", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "schema", "getSchema", "setSchema", "Companion", "a", "OmOrderToast", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@JSONType(asm = false)
public final class OrderResponseAction implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 1;

    @JSONField(name = "dialogData")
    @Nullable
    private OrderBottomActionButtonModel.DialogData dialogData;

    @JSONField(name = "message")
    @Nullable
    private String message;

    @JSONField(name = "omOrderToast")
    @Nullable
    private OmOrderToast omOrderToast;

    @JSONField(name = "schema")
    @Nullable
    private String schema;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0002\u001a\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/aliexpress/android/order/types/OrderResponseAction$OmOrderToast;", "Ljava/io/Serializable;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "duration", "Ljava/lang/String;", "getDuration", "()Ljava/lang/String;", "setDuration", "(Ljava/lang/String;)V", "Lcom/alibaba/fastjson/JSONObject;", AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, "Lcom/alibaba/fastjson/JSONObject;", "getFields", "()Lcom/alibaba/fastjson/JSONObject;", "setFields", "(Lcom/alibaba/fastjson/JSONObject;)V", "Lcom/aliexpress/android/order/types/OrderResponseAction$OmOrderToast$Template;", AHEWrapperView.TEMPLATE, "Lcom/aliexpress/android/order/types/OrderResponseAction$OmOrderToast$Template;", "getTemplate", "()Lcom/aliexpress/android/order/types/OrderResponseAction$OmOrderToast$Template;", "setTemplate", "(Lcom/aliexpress/android/order/types/OrderResponseAction$OmOrderToast$Template;)V", "Companion", "a", "Template", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    @JSONType(asm = false)
    public static final class OmOrderToast implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final long serialVersionUID = 1;

        @JSONField(name = "duration")
        @Nullable
        private String duration;

        @JSONField(name = AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS)
        @Nullable
        private JSONObject fields;

        @JSONField(name = AHEWrapperView.TEMPLATE)
        @Nullable
        private Template template;

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0002\u0019\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR$\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001b"}, d2 = {"Lcom/aliexpress/android/order/types/OrderResponseAction$OmOrderToast$Template;", "Ljava/io/Serializable;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "extend", "Ljava/lang/String;", "getExtend", "()Ljava/lang/String;", "setExtend", "(Ljava/lang/String;)V", "name", "getName", "setName", "version", "getVersion", "setVersion", DialogData.ActionBtn.ACTION_URL, "getUrl", "setUrl", "Lcom/aliexpress/android/order/types/OrderResponseAction$OmOrderToast$Template$Extend;", "getExtendObj", "()Lcom/aliexpress/android/order/types/OrderResponseAction$OmOrderToast$Template$Extend;", "extendObj", "Companion", "a", "Extend", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        @JSONType(asm = false)
        public static final class Template implements Serializable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
            private static final long serialVersionUID = 1;

            @JSONField(name = "extend")
            @Nullable
            private String extend;

            @JSONField(name = "name")
            @Nullable
            private String name;

            @JSONField(name = DialogData.ActionBtn.ACTION_URL)
            @Nullable
            private String url;

            @JSONField(name = "version")
            @Nullable
            private String version;

            @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/aliexpress/android/order/types/OrderResponseAction$OmOrderToast$Template$Extend;", "Ljava/io/Serializable;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "aheName", "Ljava/lang/String;", "getAheName", "()Ljava/lang/String;", "setAheName", "(Ljava/lang/String;)V", "aheVersion", "getAheVersion", "setAheVersion", "aheUrl", "getAheUrl", "setAheUrl", "Companion", "a", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            @JSONType(asm = false)
            public static final class Extend implements Serializable {
                private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
                private static final long serialVersionUID = 1;

                @JSONField(name = "aheName")
                @Nullable
                private String aheName;

                @JSONField(name = "aheUrl")
                @Nullable
                private String aheUrl;

                @JSONField(name = "aheVersion")
                @Nullable
                private String aheVersion;

                @Nullable
                public final String getAheName() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "-1565077272") ? (String) iSurgeon.surgeon$dispatch("-1565077272", new Object[]{this}) : this.aheName;
                }

                @Nullable
                public final String getAheUrl() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "73303912") ? (String) iSurgeon.surgeon$dispatch("73303912", new Object[]{this}) : this.aheUrl;
                }

                @Nullable
                public final String getAheVersion() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "963283281") ? (String) iSurgeon.surgeon$dispatch("963283281", new Object[]{this}) : this.aheVersion;
                }

                public final void setAheName(@Nullable String str) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "1405958542")) {
                        iSurgeon.surgeon$dispatch("1405958542", new Object[]{this, str});
                    } else {
                        this.aheName = str;
                    }
                }

                public final void setAheUrl(@Nullable String str) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "877329270")) {
                        iSurgeon.surgeon$dispatch("877329270", new Object[]{this, str});
                    } else {
                        this.aheUrl = str;
                    }
                }

                public final void setAheVersion(@Nullable String str) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "1982094509")) {
                        iSurgeon.surgeon$dispatch("1982094509", new Object[]{this, str});
                    } else {
                        this.aheVersion = str;
                    }
                }
            }

            @Nullable
            public final String getExtend() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "49879685") ? (String) iSurgeon.surgeon$dispatch("49879685", new Object[]{this}) : this.extend;
            }

            @Nullable
            public final Extend getExtendObj() {
                Object obj;
                Extend extend;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1495302931")) {
                    return (Extend) iSurgeon.surgeon$dispatch("-1495302931", new Object[]{this});
                }
                String str = this.extend;
                if (str == null) {
                    return null;
                }
                try {
                    JSONObject object = JSON.parseObject(str);
                    if (object != null) {
                        extend = new Extend();
                        extend.setAheName(object.getString("aheName"));
                        extend.setAheVersion(object.getString("aheVersion"));
                        extend.setAheUrl(object.getString("aheUrl"));
                    } else {
                        extend = null;
                    }
                    obj = Result.constructor-impl(extend);
                } catch (Throwable th) {
                    obj = Result.constructor-impl(g.a(th));
                }
                Throwable th2 = Result.exceptionOrNull-impl(obj);
                if (th2 != null) {
                    HashMap mapC = a.c("OrderResponseAction", i.a.a(th2, new StringBuilder("extendObj parse failed: ")), new Object[0]);
                    mapC.put("print", th2.toString());
                    mapC.put("tag", "OrderResponseAction_parseExtend");
                    i.u("OrderJSONParseError", mapC);
                }
                return (Extend) (Result.isFailure-impl(obj) ? null : obj);
            }

            @Nullable
            public final String getName() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1867570038") ? (String) iSurgeon.surgeon$dispatch("1867570038", new Object[]{this}) : this.name;
            }

            @Nullable
            public final String getUrl() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-231607526") ? (String) iSurgeon.surgeon$dispatch("-231607526", new Object[]{this}) : this.url;
            }

            @Nullable
            public final String getVersion() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-212022269") ? (String) iSurgeon.surgeon$dispatch("-212022269", new Object[]{this}) : this.version;
            }

            public final void setExtend(@Nullable String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "151178233")) {
                    iSurgeon.surgeon$dispatch("151178233", new Object[]{this, str});
                } else {
                    this.extend = str;
                }
            }

            public final void setName(@Nullable String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1767339560")) {
                    iSurgeon.surgeon$dispatch("1767339560", new Object[]{this, str});
                } else {
                    this.name = str;
                }
            }

            public final void setUrl(@Nullable String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1466317924")) {
                    iSurgeon.surgeon$dispatch("-1466317924", new Object[]{this, str});
                } else {
                    this.url = str;
                }
            }

            public final void setVersion(@Nullable String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "400990675")) {
                    iSurgeon.surgeon$dispatch("400990675", new Object[]{this, str});
                } else {
                    this.version = str;
                }
            }
        }

        @Nullable
        public final String getDuration() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1222313707") ? (String) iSurgeon.surgeon$dispatch("1222313707", new Object[]{this}) : this.duration;
        }

        @Nullable
        public final JSONObject getFields() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-18719952") ? (JSONObject) iSurgeon.surgeon$dispatch("-18719952", new Object[]{this}) : this.fields;
        }

        @Nullable
        public final Template getTemplate() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1603303956") ? (Template) iSurgeon.surgeon$dispatch("1603303956", new Object[]{this}) : this.template;
        }

        public final void setDuration(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-645308589")) {
                iSurgeon.surgeon$dispatch("-645308589", new Object[]{this, str});
            } else {
                this.duration = str;
            }
        }

        public final void setFields(@Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2081008364")) {
                iSurgeon.surgeon$dispatch("2081008364", new Object[]{this, jSONObject});
            } else {
                this.fields = jSONObject;
            }
        }

        public final void setTemplate(@Nullable Template template) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "983659056")) {
                iSurgeon.surgeon$dispatch("983659056", new Object[]{this, template});
            } else {
                this.template = template;
            }
        }
    }

    @Nullable
    public final OrderBottomActionButtonModel.DialogData getDialogData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "430259133") ? (OrderBottomActionButtonModel.DialogData) iSurgeon.surgeon$dispatch("430259133", new Object[]{this}) : this.dialogData;
    }

    @Nullable
    public final String getMessage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1214387791") ? (String) iSurgeon.surgeon$dispatch("1214387791", new Object[]{this}) : this.message;
    }

    @Nullable
    public final OmOrderToast getOmOrderToast() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-810310288") ? (OmOrderToast) iSurgeon.surgeon$dispatch("-810310288", new Object[]{this}) : this.omOrderToast;
    }

    @Nullable
    public final String getSchema() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1374901425") ? (String) iSurgeon.surgeon$dispatch("-1374901425", new Object[]{this}) : this.schema;
    }

    public final void setDialogData(@Nullable OrderBottomActionButtonModel.DialogData dialogData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1091047323")) {
            iSurgeon.surgeon$dispatch("1091047323", new Object[]{this, dialogData});
        } else {
            this.dialogData = dialogData;
        }
    }

    public final void setMessage(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1670029575")) {
            iSurgeon.surgeon$dispatch("1670029575", new Object[]{this, str});
        } else {
            this.message = str;
        }
    }

    public final void setOmOrderToast(@Nullable OmOrderToast omOrderToast) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1974554806")) {
            iSurgeon.surgeon$dispatch("1974554806", new Object[]{this, omOrderToast});
        } else {
            this.omOrderToast = omOrderToast;
        }
    }

    public final void setSchema(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1067363217")) {
            iSurgeon.surgeon$dispatch("-1067363217", new Object[]{this, str});
        } else {
            this.schema = str;
        }
    }
}
