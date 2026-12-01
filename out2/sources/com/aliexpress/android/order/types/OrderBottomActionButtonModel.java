package com.aliexpress.android.order.types;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import kotlin.text.s;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 D2\u00020\u0001:\u0004EFGHB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR$\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR$\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\nR$\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\u001e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0006\u001a\u0004\b\u001f\u0010\b\"\u0004\b \u0010\nR$\u0010\"\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010)\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R$\u00100\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u00107\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R$\u0010>\u001a\u0004\u0018\u00010=8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010C¨\u0006I"}, d2 = {"Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel;", "Ljava/io/Serializable;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, AEDetailRichTextBannerItem.TYPE_TEXT, "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "href", "getHref", "setHref", "type", "getType", "setType", "actionType", "getActionType", "setActionType", "displayType", "getDisplayType", "setDisplayType", InitSecurityBridge.BLANK_STRING, "disable", "Ljava/lang/Boolean;", "getDisable", "()Ljava/lang/Boolean;", "setDisable", "(Ljava/lang/Boolean;)V", "orderId", "getOrderId", "setOrderId", "Lcom/alibaba/fastjson/JSONObject;", "extMap", "Lcom/alibaba/fastjson/JSONObject;", "getExtMap", "()Lcom/alibaba/fastjson/JSONObject;", "setExtMap", "(Lcom/alibaba/fastjson/JSONObject;)V", "Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$UtParams;", "utParams", "Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$UtParams;", "getUtParams", "()Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$UtParams;", "setUtParams", "(Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$UtParams;)V", "Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$DialogData;", "dialogData", "Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$DialogData;", "getDialogData", "()Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$DialogData;", "setDialogData", "(Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$DialogData;)V", InitSecurityBridge.BLANK_STRING, "actionData", "Ljava/lang/Object;", "getActionData", "()Ljava/lang/Object;", "setActionData", "(Ljava/lang/Object;)V", "Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$ActionTip;", "tip", "Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$ActionTip;", "getTip", "()Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$ActionTip;", "setTip", "(Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$ActionTip;)V", "Companion", "ActionTip", "a", "DialogData", "UtParams", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@JSONType(asm = false)
public final class OrderBottomActionButtonModel implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 1;

    @JSONField(name = "actionData")
    @Nullable
    private Object actionData;

    @JSONField(name = "actionType")
    @Nullable
    private String actionType;

    @JSONField(name = "dialogData")
    @Nullable
    private DialogData dialogData;

    @JSONField(name = "disable")
    @Nullable
    private Boolean disable;

    @JSONField(name = "displayType")
    @Nullable
    private String displayType;

    @JSONField(name = "extMap")
    @Nullable
    private JSONObject extMap;

    @JSONField(name = "href")
    @Nullable
    private String href;

    @JSONField(name = "orderId")
    @Nullable
    private String orderId;

    @JSONField(name = AEDetailRichTextBannerItem.TYPE_TEXT)
    @Nullable
    private String text;

    @JSONField(name = "tip")
    @Nullable
    private ActionTip tip;

    @JSONField(name = "type")
    @Nullable
    private String type;

    @JSONField(name = "utParams")
    @Nullable
    private UtParams utParams;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$ActionTip;", "Ljava/io/Serializable;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, AEDetailRichTextBannerItem.TYPE_TEXT, "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", AEDetailRichTextBannerItem.TYPE_ICON, "getIcon", "setIcon", "Companion", "a", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    @JSONType(asm = false)
    public static final class ActionTip implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final long serialVersionUID = 1;

        @JSONField(name = AEDetailRichTextBannerItem.TYPE_ICON)
        @Nullable
        private String icon;

        @JSONField(name = AEDetailRichTextBannerItem.TYPE_TEXT)
        @Nullable
        private String text;

        @Nullable
        public final String getIcon() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-859188643") ? (String) iSurgeon.surgeon$dispatch("-859188643", new Object[]{this}) : this.icon;
        }

        @Nullable
        public final String getText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "998734097") ? (String) iSurgeon.surgeon$dispatch("998734097", new Object[]{this}) : this.text;
        }

        public final void setIcon(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1157800927")) {
                iSurgeon.surgeon$dispatch("-1157800927", new Object[]{this, str});
            } else {
                this.icon = str;
            }
        }

        public final void setText(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "603229165")) {
                iSurgeon.surgeon$dispatch("603229165", new Object[]{this, str});
            } else {
                this.text = str;
            }
        }
    }

    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u0000 O2\u00020\u0001:\u0003PQRB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR$\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR$\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010#\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R*\u0010+\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010)8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u00101\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b1\u0010\u0006\u001a\u0004\b2\u0010\b\"\u0004\b3\u0010\nR\"\u00105\u001a\u0002048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R$\u0010;\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b;\u0010\u0006\u001a\u0004\b<\u0010\b\"\u0004\b=\u0010\nR$\u0010>\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b>\u0010\u0006\u001a\u0004\b?\u0010\b\"\u0004\b@\u0010\nR$\u0010B\u001a\u0004\u0018\u00010A8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR$\u0010H\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bH\u0010\u0006\u001a\u0004\bI\u0010\b\"\u0004\bJ\u0010\nR\u0011\u0010N\u001a\u00020K8G¢\u0006\u0006\u001a\u0004\bL\u0010M¨\u0006S"}, d2 = {"Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$DialogData;", "Ljava/io/Serializable;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "content", "getContent", "setContent", "confirmText", "getConfirmText", "setConfirmText", "cancelText", "getCancelText", "setCancelText", InitSecurityBridge.BLANK_STRING, "btnAlignTypeCode", "Ljava/lang/Object;", "getBtnAlignTypeCode", "()Ljava/lang/Object;", "setBtnAlignTypeCode", "(Ljava/lang/Object;)V", InitSecurityBridge.BLANK_STRING, "closeBtn", "Z", "getCloseBtn", "()Z", "setCloseBtn", "(Z)V", "Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$DialogData$CustomBody;", "customBody", "Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$DialogData$CustomBody;", "getCustomBody", "()Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$DialogData$CustomBody;", "setCustomBody", "(Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$DialogData$CustomBody;)V", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$DialogData$ActionButton;", "buttons", "Ljava/util/List;", "getButtons", "()Ljava/util/List;", "setButtons", "(Ljava/util/List;)V", "expireKey", "getExpireKey", "setExpireKey", InitSecurityBridge.BLANK_STRING, "expireTime", "J", "getExpireTime", "()J", "setExpireTime", "(J)V", "sceneCode", "getSceneCode", "setSceneCode", "tip", "getTip", "setTip", "Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$UtParams;", "utParams", "Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$UtParams;", "getUtParams", "()Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$UtParams;", "setUtParams", "(Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$UtParams;)V", "fatigueTime", "getFatigueTime", "setFatigueTime", InitSecurityBridge.BLANK_STRING, "getBtnAlignType", "()I", "btnAlignType", "Companion", "ActionButton", "a", "CustomBody", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    @JSONType(asm = false)
    public static final class DialogData implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final long serialVersionUID = 1;

        @JSONField(name = "btnAlignType")
        @Nullable
        private Object btnAlignTypeCode;

        @JSONField(name = "buttons")
        @Nullable
        private List<ActionButton> buttons;

        @JSONField(name = "cancelText")
        @Nullable
        private String cancelText;

        @JSONField(name = "closeBtn")
        private boolean closeBtn = true;

        @JSONField(name = "confirmText")
        @Nullable
        private String confirmText;

        @JSONField(name = "content")
        @Nullable
        private String content;

        @JSONField(name = "customBody")
        @Nullable
        private CustomBody customBody;

        @JSONField(name = "expireKey")
        @Nullable
        private String expireKey;

        @JSONField(name = "expireTime")
        private long expireTime;

        @JSONField(name = "fatigueTime")
        @Nullable
        private String fatigueTime;

        @JSONField(name = "sceneCode")
        @Nullable
        private String sceneCode;

        @JSONField(name = "tip")
        @Nullable
        private String tip;

        @JSONField(name = "title")
        @Nullable
        private String title;

        @JSONField(name = "utParams")
        @Nullable
        private UtParams utParams;

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 82\u00020\u0001:\u00019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR$\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR$\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\nR$\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\nR$\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0006\u001a\u0004\b\u001b\u0010\b\"\u0004\b\u001c\u0010\nR$\u0010\u001d\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u001e\u0010\b\"\u0004\b\u001f\u0010\nR$\u0010 \u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u0006\u001a\u0004\b!\u0010\b\"\u0004\b\"\u0010\nR$\u0010$\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010+\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u00102\u001a\u0004\u0018\u0001018\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u0006:"}, d2 = {"Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$DialogData$ActionButton;", "Ljava/io/Serializable;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, AEDetailRichTextBannerItem.TYPE_TEXT, "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "displayType", "getDisplayType", "setDisplayType", "href", "getHref", "setHref", "actionType", "getActionType", "setActionType", "type", "getType", "setType", "actionData", "getActionData", "setActionData", "orderId", "getOrderId", "setOrderId", com.aliexpress.android.placeorder.types.DialogData.ActionBtn.ACTION_URL, "getUrl", "setUrl", "style", "getStyle", "setStyle", "Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$UtParams;", "utParams", "Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$UtParams;", "getUtParams", "()Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$UtParams;", "setUtParams", "(Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$UtParams;)V", "Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$DialogData;", "dialogData", "Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$DialogData;", "getDialogData", "()Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$DialogData;", "setDialogData", "(Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$DialogData;)V", "Lcom/alibaba/fastjson/JSONObject;", "extMap", "Lcom/alibaba/fastjson/JSONObject;", "getExtMap", "()Lcom/alibaba/fastjson/JSONObject;", "setExtMap", "(Lcom/alibaba/fastjson/JSONObject;)V", "Companion", "a", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        @JSONType(asm = false)
        public static final class ActionButton implements Serializable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
            private static final long serialVersionUID = 1;

            @JSONField(name = "actionData")
            @Nullable
            private String actionData;

            @JSONField(name = "actionType")
            @Nullable
            private String actionType;

            @JSONField(name = "dialogData")
            @Nullable
            private DialogData dialogData;

            @JSONField(name = "displayType")
            @Nullable
            private String displayType;

            @JSONField(name = "extMap")
            @Nullable
            private JSONObject extMap;

            @JSONField(name = "href")
            @Nullable
            private String href;

            @JSONField(name = "orderId")
            @Nullable
            private String orderId;

            @JSONField(name = "style")
            @Nullable
            private String style;

            @JSONField(name = AEDetailRichTextBannerItem.TYPE_TEXT)
            @Nullable
            private String text;

            @JSONField(name = "type")
            @Nullable
            private String type;

            @JSONField(name = com.aliexpress.android.placeorder.types.DialogData.ActionBtn.ACTION_URL)
            @Nullable
            private String url;

            @JSONField(name = "utParams")
            @Nullable
            private UtParams utParams;

            @Nullable
            public final String getActionData() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1198598193") ? (String) iSurgeon.surgeon$dispatch("-1198598193", new Object[]{this}) : this.actionData;
            }

            @Nullable
            public final String getActionType() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-2053435553") ? (String) iSurgeon.surgeon$dispatch("-2053435553", new Object[]{this}) : this.actionType;
            }

            @Nullable
            public final DialogData getDialogData() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1598880414") ? (DialogData) iSurgeon.surgeon$dispatch("1598880414", new Object[]{this}) : this.dialogData;
            }

            @Nullable
            public final String getDisplayType() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1857304477") ? (String) iSurgeon.surgeon$dispatch("-1857304477", new Object[]{this}) : this.displayType;
            }

            @Nullable
            public final JSONObject getExtMap() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1429025866") ? (JSONObject) iSurgeon.surgeon$dispatch("-1429025866", new Object[]{this}) : this.extMap;
            }

            @Nullable
            public final String getHref() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "2061750138") ? (String) iSurgeon.surgeon$dispatch("2061750138", new Object[]{this}) : this.href;
            }

            @Nullable
            public final String getOrderId() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-579684400") ? (String) iSurgeon.surgeon$dispatch("-579684400", new Object[]{this}) : this.orderId;
            }

            @Nullable
            public final String getStyle() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-524047496") ? (String) iSurgeon.surgeon$dispatch("-524047496", new Object[]{this}) : this.style;
            }

            @Nullable
            public final String getText() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "851181692") ? (String) iSurgeon.surgeon$dispatch("851181692", new Object[]{this}) : this.text;
            }

            @Nullable
            public final String getType() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "225952265") ? (String) iSurgeon.surgeon$dispatch("225952265", new Object[]{this}) : this.type;
            }

            @Nullable
            public final String getUrl() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1315145930") ? (String) iSurgeon.surgeon$dispatch("-1315145930", new Object[]{this}) : this.url;
            }

            @Nullable
            public final UtParams getUtParams() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1457404226") ? (UtParams) iSurgeon.surgeon$dispatch("-1457404226", new Object[]{this}) : this.utParams;
            }

            public final void setActionData(@Nullable String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-611721745")) {
                    iSurgeon.surgeon$dispatch("-611721745", new Object[]{this, str});
                } else {
                    this.actionData = str;
                }
            }

            public final void setActionType(@Nullable String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1341876129")) {
                    iSurgeon.surgeon$dispatch("-1341876129", new Object[]{this, str});
                } else {
                    this.actionType = str;
                }
            }

            public final void setDialogData(@Nullable DialogData dialogData) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1336398630")) {
                    iSurgeon.surgeon$dispatch("-1336398630", new Object[]{this, dialogData});
                } else {
                    this.dialogData = dialogData;
                }
            }

            public final void setDisplayType(@Nullable String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "253152115")) {
                    iSurgeon.surgeon$dispatch("253152115", new Object[]{this, str});
                } else {
                    this.displayType = str;
                }
            }

            public final void setExtMap(@Nullable JSONObject jSONObject) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1311197990")) {
                    iSurgeon.surgeon$dispatch("1311197990", new Object[]{this, jSONObject});
                } else {
                    this.extMap = jSONObject;
                }
            }

            public final void setHref(@Nullable String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-803011932")) {
                    iSurgeon.surgeon$dispatch("-803011932", new Object[]{this, str});
                } else {
                    this.href = str;
                }
            }

            public final void setOrderId(@Nullable String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1888366502")) {
                    iSurgeon.surgeon$dispatch("1888366502", new Object[]{this, str});
                } else {
                    this.orderId = str;
                }
            }

            public final void setStyle(@Nullable String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-869202946")) {
                    iSurgeon.surgeon$dispatch("-869202946", new Object[]{this, str});
                } else {
                    this.style = str;
                }
            }

            public final void setText(@Nullable String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "324071906")) {
                    iSurgeon.surgeon$dispatch("324071906", new Object[]{this, str});
                } else {
                    this.text = str;
                }
            }

            public final void setType(@Nullable String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1878171147")) {
                    iSurgeon.surgeon$dispatch("-1878171147", new Object[]{this, str});
                } else {
                    this.type = str;
                }
            }

            public final void setUrl(@Nullable String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-696270080")) {
                    iSurgeon.surgeon$dispatch("-696270080", new Object[]{this, str});
                } else {
                    this.url = str;
                }
            }

            public final void setUtParams(@Nullable UtParams utParams) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-960996364")) {
                    iSurgeon.surgeon$dispatch("-960996364", new Object[]{this, utParams});
                } else {
                    this.utParams = utParams;
                }
            }
        }

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000  2\u00020\u0001:\u0002!\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR0\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R*\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R*\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R*\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0014\u001a\u0004\b\u001e\u0010\u0016\"\u0004\b\u001f\u0010\u0018¨\u0006#"}, d2 = {"Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$DialogData$CustomBody;", "Ljava/io/Serializable;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "type", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", InitSecurityBridge.BLANK_STRING, "dataMap", "Ljava/util/Map;", "getDataMap", "()Ljava/util/Map;", "setDataMap", "(Ljava/util/Map;)V", InitSecurityBridge.BLANK_STRING, AHEWrapperView.DATA, "Ljava/util/List;", "getData", "()Ljava/util/List;", "setData", "(Ljava/util/List;)V", "Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$DialogData$CustomBody$Coupon;", "couponList", "getCouponList", "setCouponList", "dataList", "getDataList", "setDataList", "Companion", "a", "Coupon", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        @JSONType(asm = false)
        public static final class CustomBody implements Serializable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
            private static final long serialVersionUID = 1;

            @JSONField(name = "couponList")
            @Nullable
            private List<Coupon> couponList;

            @JSONField(name = AHEWrapperView.DATA)
            @Nullable
            private List<String> data;

            @JSONField(name = "dataList")
            @Nullable
            private List<Coupon> dataList;

            @JSONField(name = "dataMap")
            @Nullable
            private Map<String, String> dataMap;

            @JSONField(name = "type")
            @Nullable
            private String type;

            @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR$\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR$\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\nR$\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\n¨\u0006\u001c"}, d2 = {"Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$DialogData$CustomBody$Coupon;", "Ljava/io/Serializable;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "amount", "Ljava/lang/String;", "getAmount", "()Ljava/lang/String;", "setAmount", "(Ljava/lang/String;)V", "currency", "getCurrency", "setCurrency", "title", "getTitle", "setTitle", "subTitle", "getSubTitle", "setSubTitle", "subDetail", "getSubDetail", "setSubDetail", "bgColor", "getBgColor", "setBgColor", "Companion", "a", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            @JSONType(asm = false)
            public static final class Coupon implements Serializable {
                private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
                private static final long serialVersionUID = 1;

                @JSONField(name = "amount")
                @Nullable
                private String amount;

                @JSONField(name = "bgColor")
                @Nullable
                private String bgColor;

                @JSONField(name = "currency")
                @Nullable
                private String currency;

                @JSONField(name = "subDetail")
                @Nullable
                private String subDetail;

                @JSONField(name = "subTitle")
                @Nullable
                private String subTitle;

                @JSONField(name = "title")
                @Nullable
                private String title;

                @Nullable
                public final String getAmount() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "-827115766") ? (String) iSurgeon.surgeon$dispatch("-827115766", new Object[]{this}) : this.amount;
                }

                @Nullable
                public final String getBgColor() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "1785698530") ? (String) iSurgeon.surgeon$dispatch("1785698530", new Object[]{this}) : this.bgColor;
                }

                @Nullable
                public final String getCurrency() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "741352067") ? (String) iSurgeon.surgeon$dispatch("741352067", new Object[]{this}) : this.currency;
                }

                @Nullable
                public final String getSubDetail() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "-1371376715") ? (String) iSurgeon.surgeon$dispatch("-1371376715", new Object[]{this}) : this.subDetail;
                }

                @Nullable
                public final String getSubTitle() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "166892778") ? (String) iSurgeon.surgeon$dispatch("166892778", new Object[]{this}) : this.subTitle;
                }

                @Nullable
                public final String getTitle() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "-1201672612") ? (String) iSurgeon.surgeon$dispatch("-1201672612", new Object[]{this}) : this.title;
                }

                public final void setAmount(@Nullable String str) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1265876972")) {
                        iSurgeon.surgeon$dispatch("-1265876972", new Object[]{this, str});
                    } else {
                        this.amount = str;
                    }
                }

                public final void setBgColor(@Nullable String str) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-2094173996")) {
                        iSurgeon.surgeon$dispatch("-2094173996", new Object[]{this, str});
                    } else {
                        this.bgColor = str;
                    }
                }

                public final void setCurrency(@Nullable String str) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "1624749755")) {
                        iSurgeon.surgeon$dispatch("1624749755", new Object[]{this, str});
                    } else {
                        this.currency = str;
                    }
                }

                public final void setSubDetail(@Nullable String str) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1528210079")) {
                        iSurgeon.surgeon$dispatch("-1528210079", new Object[]{this, str});
                    } else {
                        this.subDetail = str;
                    }
                }

                public final void setSubTitle(@Nullable String str) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "996380980")) {
                        iSurgeon.surgeon$dispatch("996380980", new Object[]{this, str});
                    } else {
                        this.subTitle = str;
                    }
                }

                public final void setTitle(@Nullable String str) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-400745062")) {
                        iSurgeon.surgeon$dispatch("-400745062", new Object[]{this, str});
                    } else {
                        this.title = str;
                    }
                }
            }

            @Nullable
            public final List<Coupon> getCouponList() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "298806927") ? (List) iSurgeon.surgeon$dispatch("298806927", new Object[]{this}) : this.couponList;
            }

            @Nullable
            public final List<String> getData() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1407349355") ? (List) iSurgeon.surgeon$dispatch("-1407349355", new Object[]{this}) : this.data;
            }

            @Nullable
            public final List<Coupon> getDataList() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1084806483") ? (List) iSurgeon.surgeon$dispatch("1084806483", new Object[]{this}) : this.dataList;
            }

            @Nullable
            public final Map<String, String> getDataMap() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1285590575") ? (Map) iSurgeon.surgeon$dispatch("-1285590575", new Object[]{this}) : this.dataMap;
            }

            @Nullable
            public final String getType() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-86225922") ? (String) iSurgeon.surgeon$dispatch("-86225922", new Object[]{this}) : this.type;
            }

            public final void setCouponList(@Nullable List<Coupon> list) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1696299037")) {
                    iSurgeon.surgeon$dispatch("1696299037", new Object[]{this, list});
                } else {
                    this.couponList = list;
                }
            }

            public final void setData(@Nullable List<String> list) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-931258153")) {
                    iSurgeon.surgeon$dispatch("-931258153", new Object[]{this, list});
                } else {
                    this.data = list;
                }
            }

            public final void setDataList(@Nullable List<Coupon> list) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1220282663")) {
                    iSurgeon.surgeon$dispatch("-1220282663", new Object[]{this, list});
                } else {
                    this.dataList = list;
                }
            }

            public final void setDataMap(@Nullable Map<String, String> map) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-98777123")) {
                    iSurgeon.surgeon$dispatch("-98777123", new Object[]{this, map});
                } else {
                    this.dataMap = map;
                }
            }

            public final void setType(@Nullable String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1329206944")) {
                    iSurgeon.surgeon$dispatch("1329206944", new Object[]{this, str});
                } else {
                    this.type = str;
                }
            }
        }

        @JSONField(deserialize = false, serialize = false)
        public final int getBtnAlignType() {
            String string;
            String string2;
            Integer numH;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "203238347")) {
                return ((Integer) iSurgeon.surgeon$dispatch("203238347", new Object[]{this})).intValue();
            }
            Object obj = this.btnAlignTypeCode;
            if (obj == null || (string = obj.toString()) == null || (string2 = w.X(string).toString()) == null || (numH = s.h(string2)) == null) {
                return 0;
            }
            return numH.intValue();
        }

        @Nullable
        public final Object getBtnAlignTypeCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1101031783") ? iSurgeon.surgeon$dispatch("1101031783", new Object[]{this}) : this.btnAlignTypeCode;
        }

        @Nullable
        public final List<ActionButton> getButtons() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1484980249") ? (List) iSurgeon.surgeon$dispatch("1484980249", new Object[]{this}) : this.buttons;
        }

        @Nullable
        public final String getCancelText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1635449388") ? (String) iSurgeon.surgeon$dispatch("1635449388", new Object[]{this}) : this.cancelText;
        }

        public final boolean getCloseBtn() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1969448229") ? ((Boolean) iSurgeon.surgeon$dispatch("-1969448229", new Object[]{this})).booleanValue() : this.closeBtn;
        }

        @Nullable
        public final String getConfirmText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2110409346") ? (String) iSurgeon.surgeon$dispatch("-2110409346", new Object[]{this}) : this.confirmText;
        }

        @Nullable
        public final String getContent() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1838989590") ? (String) iSurgeon.surgeon$dispatch("-1838989590", new Object[]{this}) : this.content;
        }

        @Nullable
        public final CustomBody getCustomBody() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2090010102") ? (CustomBody) iSurgeon.surgeon$dispatch("-2090010102", new Object[]{this}) : this.customBody;
        }

        @Nullable
        public final String getExpireKey() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1708396593") ? (String) iSurgeon.surgeon$dispatch("1708396593", new Object[]{this}) : this.expireKey;
        }

        public final long getExpireTime() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1290048253") ? ((Long) iSurgeon.surgeon$dispatch("-1290048253", new Object[]{this})).longValue() : this.expireTime;
        }

        @Nullable
        public final String getFatigueTime() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1756788187") ? (String) iSurgeon.surgeon$dispatch("-1756788187", new Object[]{this}) : this.fatigueTime;
        }

        @Nullable
        public final String getSceneCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "933731722") ? (String) iSurgeon.surgeon$dispatch("933731722", new Object[]{this}) : this.sceneCode;
        }

        @Nullable
        public final String getTip() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-860755700") ? (String) iSurgeon.surgeon$dispatch("-860755700", new Object[]{this}) : this.tip;
        }

        @Nullable
        public final String getTitle() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "14883017") ? (String) iSurgeon.surgeon$dispatch("14883017", new Object[]{this}) : this.title;
        }

        @Nullable
        public final UtParams getUtParams() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2110283180") ? (UtParams) iSurgeon.surgeon$dispatch("-2110283180", new Object[]{this}) : this.utParams;
        }

        public final void setBtnAlignTypeCode(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-995348805")) {
                iSurgeon.surgeon$dispatch("-995348805", new Object[]{this, obj});
            } else {
                this.btnAlignTypeCode = obj;
            }
        }

        public final void setButtons(@Nullable List<ActionButton> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2108305557")) {
                iSurgeon.surgeon$dispatch("-2108305557", new Object[]{this, list});
            } else {
                this.buttons = list;
            }
        }

        public final void setCancelText(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1344407346")) {
                iSurgeon.surgeon$dispatch("1344407346", new Object[]{this, str});
            } else {
                this.cancelText = str;
            }
        }

        public final void setCloseBtn(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-12554775")) {
                iSurgeon.surgeon$dispatch("-12554775", new Object[]{this, Boolean.valueOf(z)});
            } else {
                this.closeBtn = z;
            }
        }

        public final void setConfirmText(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "996835768")) {
                iSurgeon.surgeon$dispatch("996835768", new Object[]{this, str});
            } else {
                this.confirmText = str;
            }
        }

        public final void setContent(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1504611276")) {
                iSurgeon.surgeon$dispatch("1504611276", new Object[]{this, str});
            } else {
                this.content = str;
            }
        }

        public final void setCustomBody(@Nullable CustomBody customBody) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-131557866")) {
                iSurgeon.surgeon$dispatch("-131557866", new Object[]{this, customBody});
            } else {
                this.customBody = customBody;
            }
        }

        public final void setExpireKey(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-544518043")) {
                iSurgeon.surgeon$dispatch("-544518043", new Object[]{this, str});
            } else {
                this.expireKey = str;
            }
        }

        public final void setExpireTime(long j) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2018055073")) {
                iSurgeon.surgeon$dispatch("2018055073", new Object[]{this, Long.valueOf(j)});
            } else {
                this.expireTime = j;
            }
        }

        public final void setFatigueTime(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-925810191")) {
                iSurgeon.surgeon$dispatch("-925810191", new Object[]{this, str});
            } else {
                this.fatigueTime = str;
            }
        }

        public final void setSceneCode(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1210674732")) {
                iSurgeon.surgeon$dispatch("1210674732", new Object[]{this, str});
            } else {
                this.sceneCode = str;
            }
        }

        public final void setTip(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "504925162")) {
                iSurgeon.surgeon$dispatch("504925162", new Object[]{this, str});
            } else {
                this.tip = str;
            }
        }

        public final void setTitle(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1342226227")) {
                iSurgeon.surgeon$dispatch("-1342226227", new Object[]{this, str});
            } else {
                this.title = str;
            }
        }

        public final void setUtParams(@Nullable UtParams utParams) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "274592542")) {
                iSurgeon.surgeon$dispatch("274592542", new Object[]{this, utParams});
            } else {
                this.utParams = utParams;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\f\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR.\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\u0013\u0010\b\"\u0004\b\u0014\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$UtParams;", "Ljava/io/Serializable;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "clickName", "Ljava/lang/String;", "getClickName", "()Ljava/lang/String;", "setClickName", "(Ljava/lang/String;)V", InitSecurityBridge.BLANK_STRING, "args", "Ljava/util/Map;", "getArgs", "()Ljava/util/Map;", "setArgs", "(Ljava/util/Map;)V", "spm", "getSpm", "setSpm", "Companion", "a", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    @JSONType(asm = false)
    public static final class UtParams implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final long serialVersionUID = 1;

        @JSONField(name = "spm")
        @Nullable
        private String spm;

        @JSONField(name = "clickName")
        @NotNull
        private String clickName = InitSecurityBridge.BLANK_STRING;

        @JSONField(name = "args")
        @NotNull
        private Map<String, String> args = i0.e();

        @NotNull
        public final Map<String, String> getArgs() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "864895430") ? (Map) iSurgeon.surgeon$dispatch("864895430", new Object[]{this}) : this.args;
        }

        @NotNull
        public final String getClickName() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "685597079") ? (String) iSurgeon.surgeon$dispatch("685597079", new Object[]{this}) : this.clickName;
        }

        @Nullable
        public final String getSpm() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-656190124") ? (String) iSurgeon.surgeon$dispatch("-656190124", new Object[]{this}) : this.spm;
        }

        public final void setArgs(@NotNull Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1746942496")) {
                iSurgeon.surgeon$dispatch("1746942496", new Object[]{this, map});
            } else {
                i.f(map, "<set-?>");
                this.args = map;
            }
        }

        public final void setClickName(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2108435391")) {
                iSurgeon.surgeon$dispatch("2108435391", new Object[]{this, str});
            } else {
                i.f(str, "<set-?>");
                this.clickName = str;
            }
        }

        public final void setSpm(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1743476574")) {
                iSurgeon.surgeon$dispatch("-1743476574", new Object[]{this, str});
            } else {
                this.spm = str;
            }
        }
    }

    @Nullable
    public final Object getActionData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1501946839") ? iSurgeon.surgeon$dispatch("1501946839", new Object[]{this}) : this.actionData;
    }

    @Nullable
    public final String getActionType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "424999125") ? (String) iSurgeon.surgeon$dispatch("424999125", new Object[]{this}) : this.actionType;
    }

    @Nullable
    public final DialogData getDialogData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1424884884") ? (DialogData) iSurgeon.surgeon$dispatch("1424884884", new Object[]{this}) : this.dialogData;
    }

    @Nullable
    public final Boolean getDisable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2143618756") ? (Boolean) iSurgeon.surgeon$dispatch("2143618756", new Object[]{this}) : this.disable;
    }

    @Nullable
    public final String getDisplayType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1959726509") ? (String) iSurgeon.surgeon$dispatch("1959726509", new Object[]{this}) : this.displayType;
    }

    @Nullable
    public final JSONObject getExtMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-186680192") ? (JSONObject) iSurgeon.surgeon$dispatch("-186680192", new Object[]{this}) : this.extMap;
    }

    @Nullable
    public final String getHref() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "886016368") ? (String) iSurgeon.surgeon$dispatch("886016368", new Object[]{this}) : this.href;
    }

    @Nullable
    public final String getOrderId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1406127590") ? (String) iSurgeon.surgeon$dispatch("-1406127590", new Object[]{this}) : this.orderId;
    }

    @Nullable
    public final String getText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-324552078") ? (String) iSurgeon.surgeon$dispatch("-324552078", new Object[]{this}) : this.text;
    }

    @Nullable
    public final ActionTip getTip() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1684893206") ? (ActionTip) iSurgeon.surgeon$dispatch("1684893206", new Object[]{this}) : this.tip;
    }

    @Nullable
    public final String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-949781505") ? (String) iSurgeon.surgeon$dispatch("-949781505", new Object[]{this}) : this.type;
    }

    @Nullable
    public final UtParams getUtParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1720859572") ? (UtParams) iSurgeon.surgeon$dispatch("1720859572", new Object[]{this}) : this.utParams;
    }

    public final void setActionData(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1904994635")) {
            iSurgeon.surgeon$dispatch("1904994635", new Object[]{this, obj});
        } else {
            this.actionData = obj;
        }
    }

    public final void setActionType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1819812439")) {
            iSurgeon.surgeon$dispatch("-1819812439", new Object[]{this, str});
        } else {
            this.actionType = str;
        }
    }

    public final void setDialogData(@Nullable DialogData dialogData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1859674532")) {
            iSurgeon.surgeon$dispatch("1859674532", new Object[]{this, dialogData});
        } else {
            this.dialogData = dialogData;
        }
    }

    public final void setDisable(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2118811302")) {
            iSurgeon.surgeon$dispatch("-2118811302", new Object[]{this, bool});
        } else {
            this.disable = bool;
        }
    }

    public final void setDisplayType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1677971607")) {
            iSurgeon.surgeon$dispatch("-1677971607", new Object[]{this, str});
        } else {
            this.displayType = str;
        }
    }

    public final void setExtMap(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1169208220")) {
            iSurgeon.surgeon$dispatch("1169208220", new Object[]{this, jSONObject});
        } else {
            this.extMap = jSONObject;
        }
    }

    public final void setHref(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1403946862")) {
            iSurgeon.surgeon$dispatch("1403946862", new Object[]{this, str});
        } else {
            this.href = str;
        }
    }

    public final void setOrderId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2038431388")) {
            iSurgeon.surgeon$dispatch("2038431388", new Object[]{this, str});
        } else {
            this.orderId = str;
        }
    }

    public final void setText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1763936596")) {
            iSurgeon.surgeon$dispatch("-1763936596", new Object[]{this, str});
        } else {
            this.text = str;
        }
    }

    public final void setTip(@Nullable ActionTip actionTip) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-575201358")) {
            iSurgeon.surgeon$dispatch("-575201358", new Object[]{this, actionTip});
        } else {
            this.tip = actionTip;
        }
    }

    public final void setType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "328787647")) {
            iSurgeon.surgeon$dispatch("328787647", new Object[]{this, str});
        } else {
            this.type = str;
        }
    }

    public final void setUtParams(@Nullable UtParams utParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1219066434")) {
            iSurgeon.surgeon$dispatch("-1219066434", new Object[]{this, utParams});
        } else {
            this.utParams = utParams;
        }
    }
}
