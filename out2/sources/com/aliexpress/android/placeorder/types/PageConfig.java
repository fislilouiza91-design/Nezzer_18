package com.aliexpress.android.placeorder.types;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.popup.GlobalPopupData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001:\n \u0001¡\u0001¢\u0001£\u0001¤\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010$\u001a\u0004\u0018\u00010%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001c\u0010*\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\f\"\u0004\b,\u0010\u000eR\u001c\u0010-\u001a\u0004\u0018\u00010.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R \u00103\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010!\"\u0004\b5\u0010#R\u001e\u00106\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010;\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001e\u0010<\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010;\u001a\u0004\b=\u00108\"\u0004\b>\u0010:R\u001c\u0010?\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\f\"\u0004\bA\u0010\u000eR\u001c\u0010B\u001a\u0004\u0018\u00010CX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR,\u0010H\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010J0I8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR \u0010O\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010\f\"\u0004\bQ\u0010\u000eR\u001c\u0010R\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010\f\"\u0004\bT\u0010\u000eR\u001a\u0010U\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010\u0006\"\u0004\bW\u0010\bR\u001c\u0010X\u001a\u0004\u0018\u00010YX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R \u0010^\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010!\"\u0004\b`\u0010#R\u001c\u0010a\u001a\u0004\u0018\u00010bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\u001c\u0010g\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010!\"\u0004\bi\u0010#R \u0010j\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010\f\"\u0004\bl\u0010\u000eR\u001c\u0010m\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010\f\"\u0004\bo\u0010\u000eR\u001c\u0010p\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bq\u0010\f\"\u0004\br\u0010\u000eR\u001c\u0010s\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u0010\f\"\u0004\bu\u0010\u000eR \u0010v\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bw\u0010\f\"\u0004\bx\u0010\u000eR\u001a\u0010y\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bz\u0010\u0006\"\u0004\b{\u0010\bR\u001a\u0010|\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b}\u0010\u0006\"\u0004\b~\u0010\bR$\u0010\u007f\u001a\u0005\u0018\u00010\u0080\u0001X\u0086\u000e¢\u0006\u0015\n\u0003\u0010\u0085\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R%\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0080\u0001X\u0086\u000e¢\u0006\u0015\n\u0003\u0010\u0085\u0001\u001a\u0006\b\u0087\u0001\u0010\u0082\u0001\"\u0006\b\u0088\u0001\u0010\u0084\u0001R\u001f\u0010\u0089\u0001\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008a\u0001\u0010\f\"\u0005\b\u008b\u0001\u0010\u000eR\u001f\u0010\u008c\u0001\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008d\u0001\u0010\f\"\u0005\b\u008e\u0001\u0010\u000eR\u001f\u0010\u008f\u0001\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0090\u0001\u0010\f\"\u0005\b\u0091\u0001\u0010\u000eR7\u0010\u0092\u0001\u001a\u001a\u0012\u0005\u0012\u00030\u0094\u0001\u0018\u00010\u0093\u0001j\f\u0012\u0005\u0012\u00030\u0094\u0001\u0018\u0001`\u0095\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001R\u001f\u0010\u009a\u0001\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009b\u0001\u0010\f\"\u0005\b\u009c\u0001\u0010\u000eR\u001f\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009e\u0001\u0010!\"\u0005\b\u009f\u0001\u0010#¨\u0006¥\u0001"}, d2 = {"Lcom/aliexpress/android/placeorder/types/PageConfig;", "Ljava/io/Serializable;", "()V", "PaDSelected", InitSecurityBridge.BLANK_STRING, "getPaDSelected", "()Z", "setPaDSelected", "(Z)V", "additionalParams", InitSecurityBridge.BLANK_STRING, "getAdditionalParams", "()Ljava/lang/String;", "setAdditionalParams", "(Ljava/lang/String;)V", "alert", "Lcom/aliexpress/android/placeorder/types/PageConfig$AlertInfo;", "getAlert", "()Lcom/aliexpress/android/placeorder/types/PageConfig$AlertInfo;", "setAlert", "(Lcom/aliexpress/android/placeorder/types/PageConfig$AlertInfo;)V", "asyncMtopStream", "getAsyncMtopStream", "setAsyncMtopStream", "bizData", "Lcom/aliexpress/android/placeorder/types/PageConfig$BizData;", "getBizData", "()Lcom/aliexpress/android/placeorder/types/PageConfig$BizData;", "setBizData", "(Lcom/aliexpress/android/placeorder/types/PageConfig$BizData;)V", "checkoutGroupAnimation", "Lcom/alibaba/fastjson/JSONObject;", "getCheckoutGroupAnimation", "()Lcom/alibaba/fastjson/JSONObject;", "setCheckoutGroupAnimation", "(Lcom/alibaba/fastjson/JSONObject;)V", "codInfo", "Lcom/aliexpress/android/placeorder/types/PageConfig$CODInfo;", "getCodInfo", "()Lcom/aliexpress/android/placeorder/types/PageConfig$CODInfo;", "setCodInfo", "(Lcom/aliexpress/android/placeorder/types/PageConfig$CODInfo;)V", "customType", "getCustomType", "setCustomType", "dialogData", "Lcom/aliexpress/android/placeorder/types/DialogData;", "getDialogData", "()Lcom/aliexpress/android/placeorder/types/DialogData;", "setDialogData", "(Lcom/aliexpress/android/placeorder/types/DialogData;)V", "global_price_local_config", "getGlobal_price_local_config", "setGlobal_price_local_config", "hasAddress", "getHasAddress", "()Ljava/lang/Boolean;", "setHasAddress", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "hasClearance", "getHasClearance", "setHasClearance", "houyiParam", "getHouyiParam", "setHouyiParam", "limitInfo", "Lcom/aliexpress/android/placeorder/types/PageConfig$LimitInfo;", "getLimitInfo", "()Lcom/aliexpress/android/placeorder/types/PageConfig$LimitInfo;", "setLimitInfo", "(Lcom/aliexpress/android/placeorder/types/PageConfig$LimitInfo;)V", "localParams", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "getLocalParams", "()Ljava/util/Map;", "setLocalParams", "(Ljava/util/Map;)V", "mTopHeadTitle", "getMTopHeadTitle", "setMTopHeadTitle", "needCheckUSTax", "getNeedCheckUSTax", "setNeedCheckUSTax", "needClearanceDialog", "getNeedClearanceDialog", "setNeedClearanceDialog", "orderPromotionReminder", "Lcom/aliexpress/android/placeorder/types/PageConfig$BubblePopupReminder;", "getOrderPromotionReminder", "()Lcom/aliexpress/android/placeorder/types/PageConfig$BubblePopupReminder;", "setOrderPromotionReminder", "(Lcom/aliexpress/android/placeorder/types/PageConfig$BubblePopupReminder;)V", "original", "getOriginal", "setOriginal", "popup", "Lcom/aliexpress/android/placeorder/types/popup/GlobalPopupData;", "getPopup", "()Lcom/aliexpress/android/placeorder/types/popup/GlobalPopupData;", "setPopup", "(Lcom/aliexpress/android/placeorder/types/popup/GlobalPopupData;)V", "priceLogInfo", "getPriceLogInfo", "setPriceLogInfo", "productJsonString", "getProductJsonString", "setProductJsonString", "retainDialogStyle", "getRetainDialogStyle", "setRetainDialogStyle", "rightsData", "getRightsData", "setRightsData", "sectionColor", "getSectionColor", "setSectionColor", "security_title", "getSecurity_title", "setSecurity_title", "semiDisplay", "getSemiDisplay", "setSemiDisplay", "showConcealRemind", "getShowConcealRemind", "setShowConcealRemind", "streamEnd", InitSecurityBridge.BLANK_STRING, "getStreamEnd", "()Ljava/lang/Integer;", "setStreamEnd", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "streamSequence", "getStreamSequence", "setStreamSequence", "styleVersion", "getStyleVersion", "setStyleVersion", "submitref", "getSubmitref", "setSubmitref", "toast", "getToast", "setToast", "topHeadCarousel", "Ljava/util/ArrayList;", "Lcom/aliexpress/android/placeorder/types/FlipperItem;", "Lkotlin/collections/ArrayList;", "getTopHeadCarousel", "()Ljava/util/ArrayList;", "setTopHeadCarousel", "(Ljava/util/ArrayList;)V", "traceID", "getTraceID", "setTraceID", "trackInfo", "getTrackInfo", "setTrackInfo", "AlertInfo", "BizData", "BubblePopupReminder", "CODInfo", "LimitInfo", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@JSONType(asm = false)
public final class PageConfig implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private boolean PaDSelected;

    @Nullable
    private String additionalParams;

    @JSONField(name = "cc_alertInfo")
    @Nullable
    private AlertInfo alert;
    private boolean asyncMtopStream;

    @Nullable
    private BizData bizData;

    @Nullable
    private JSONObject checkoutGroupAnimation;

    @Nullable
    private CODInfo codInfo;

    @Nullable
    private String customType;

    @Nullable
    private DialogData dialogData;

    @JSONField(alternateNames = {"priceLocalConfig"}, name = "global_price_local_config")
    @Nullable
    private JSONObject global_price_local_config;

    @Nullable
    private Boolean hasClearance;

    @Nullable
    private String houyiParam;

    @Nullable
    private LimitInfo limitInfo;

    @JSONField(name = "tophead")
    @Nullable
    private String mTopHeadTitle;

    @Nullable
    private String needCheckUSTax;
    private boolean needClearanceDialog;

    @Nullable
    private BubblePopupReminder orderPromotionReminder;

    @JSONField(deserialize = false, serialize = false)
    @Nullable
    private JSONObject original;

    @Nullable
    private GlobalPopupData popup;

    @Nullable
    private JSONObject priceLogInfo;

    @JSONField(alternateNames = {"itemJsonStr"}, name = "productJsonString")
    @Nullable
    private String productJsonString;

    @Nullable
    private String retainDialogStyle;

    @Nullable
    private String rightsData;

    @Nullable
    private String sectionColor;

    @JSONField(alternateNames = {"securityTitle"}, name = "security_title")
    @Nullable
    private String security_title;
    private boolean semiDisplay;
    private boolean showConcealRemind;

    @Nullable
    private Integer streamEnd;

    @Nullable
    private Integer streamSequence;

    @Nullable
    private String styleVersion;

    @Nullable
    private String submitref;

    @Nullable
    private String toast;

    @Nullable
    private ArrayList<FlipperItem> topHeadCarousel;

    @Nullable
    private String traceID;

    @Nullable
    private JSONObject trackInfo;

    @Nullable
    private Boolean hasAddress = Boolean.TRUE;

    @JSONField(deserialize = false, serialize = false)
    @NotNull
    private Map<String, Object> localParams = new LinkedHashMap();

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\u0013B\u0005¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/aliexpress/android/placeorder/types/PageConfig$AlertInfo;", "Ljava/io/Serializable;", "()V", "actions", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/placeorder/types/PageConfig$AlertInfo$Action;", "getActions", "()Ljava/util/List;", "setActions", "(Ljava/util/List;)V", "tips", InitSecurityBridge.BLANK_STRING, "getTips", "()Ljava/lang/String;", "setTips", "(Ljava/lang/String;)V", "title", "getTitle", "setTitle", "Action", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class AlertInfo implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private List<Action> actions;

        @Nullable
        private String tips;

        @Nullable
        private String title;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/android/placeorder/types/PageConfig$AlertInfo$Action;", "Ljava/io/Serializable;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "code", "getCode", "setCode", "Companion", "a", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Action implements Serializable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

            @NotNull
            public static final String CONFIRM = "Confirm";

            @NotNull
            public static final String NORMAL = "Choose_normal_shipping_method";

            @Nullable
            private String code;

            @Nullable
            private String title;

            @Nullable
            public final String getCode() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "629926728") ? (String) iSurgeon.surgeon$dispatch("629926728", new Object[]{this}) : this.code;
            }

            @Nullable
            public final String getTitle() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "569619987") ? (String) iSurgeon.surgeon$dispatch("569619987", new Object[]{this}) : this.title;
            }

            public final void setCode(@Nullable String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "2055102614")) {
                    iSurgeon.surgeon$dispatch("2055102614", new Object[]{this, str});
                } else {
                    this.code = str;
                }
            }

            public final void setTitle(@Nullable String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1325249341")) {
                    iSurgeon.surgeon$dispatch("-1325249341", new Object[]{this, str});
                } else {
                    this.title = str;
                }
            }
        }

        @Nullable
        public final List<Action> getActions() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "389150031") ? (List) iSurgeon.surgeon$dispatch("389150031", new Object[]{this}) : this.actions;
        }

        @Nullable
        public final String getTips() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1817126493") ? (String) iSurgeon.surgeon$dispatch("-1817126493", new Object[]{this}) : this.tips;
        }

        @Nullable
        public final String getTitle() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1013093501") ? (String) iSurgeon.surgeon$dispatch("-1013093501", new Object[]{this}) : this.title;
        }

        public final void setActions(@Nullable List<Action> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1719303947")) {
                iSurgeon.surgeon$dispatch("-1719303947", new Object[]{this, list});
            } else {
                this.actions = list;
            }
        }

        public final void setTips(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-789103205")) {
                iSurgeon.surgeon$dispatch("-789103205", new Object[]{this, str});
            } else {
                this.tips = str;
            }
        }

        public final void setTitle(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1150240083")) {
                iSurgeon.surgeon$dispatch("1150240083", new Object[]{this, str});
            } else {
                this.title = str;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/aliexpress/android/placeorder/types/PageConfig$BizData;", "Ljava/io/Serializable;", "()V", "totalFee", InitSecurityBridge.BLANK_STRING, "getTotalFee", "()Ljava/lang/String;", "setTotalFee", "(Ljava/lang/String;)V", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class BizData implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private String totalFee;

        @Nullable
        public final String getTotalFee() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "76921722") ? (String) iSurgeon.surgeon$dispatch("76921722", new Object[]{this}) : this.totalFee;
        }

        public final void setTotalFee(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1792721756")) {
                iSurgeon.surgeon$dispatch("-1792721756", new Object[]{this, str});
            } else {
                this.totalFee = str;
            }
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR&\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR\"\u0010 \u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016¨\u0006#"}, d2 = {"Lcom/aliexpress/android/placeorder/types/PageConfig$BubblePopupReminder;", "Ljava/io/Serializable;", "()V", "imageHover", InitSecurityBridge.BLANK_STRING, "getImageHover", "()Ljava/lang/Boolean;", "setImageHover", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "itemImages", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "getItemImages", "()Ljava/util/List;", "setItemImages", "(Ljava/util/List;)V", "keepTime", InitSecurityBridge.BLANK_STRING, "getKeepTime", "()Ljava/lang/Long;", "setKeepTime", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "remainingGoodsNumText", "getRemainingGoodsNumText", "()Ljava/lang/String;", "setRemainingGoodsNumText", "(Ljava/lang/String;)V", "reminder", "getReminder", "setReminder", "userStayTime", "getUserStayTime", "setUserStayTime", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class BubblePopupReminder implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private Boolean imageHover = Boolean.FALSE;

        @JSONField(alternateNames = {"itemImageUrls"}, name = "itemImages")
        @Nullable
        private List<String> itemImages;

        @JSONField(alternateNames = {"keepDuration"}, name = "keepTime")
        @Nullable
        private Long keepTime;

        @Nullable
        private String remainingGoodsNumText;

        @Nullable
        private String reminder;

        @JSONField(alternateNames = {"userStayDuration"}, name = "userStayTime")
        @Nullable
        private Long userStayTime;

        @Nullable
        public final Boolean getImageHover() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1983089351") ? (Boolean) iSurgeon.surgeon$dispatch("-1983089351", new Object[]{this}) : this.imageHover;
        }

        @Nullable
        public final List<String> getItemImages() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1642678357") ? (List) iSurgeon.surgeon$dispatch("1642678357", new Object[]{this}) : this.itemImages;
        }

        @Nullable
        public final Long getKeepTime() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-657583638") ? (Long) iSurgeon.surgeon$dispatch("-657583638", new Object[]{this}) : this.keepTime;
        }

        @Nullable
        public final String getRemainingGoodsNumText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "744285318") ? (String) iSurgeon.surgeon$dispatch("744285318", new Object[]{this}) : this.remainingGoodsNumText;
        }

        @Nullable
        public final String getReminder() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-191494987") ? (String) iSurgeon.surgeon$dispatch("-191494987", new Object[]{this}) : this.reminder;
        }

        @Nullable
        public final Long getUserStayTime() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2021583337") ? (Long) iSurgeon.surgeon$dispatch("2021583337", new Object[]{this}) : this.userStayTime;
        }

        public final void setImageHover(@Nullable Boolean bool) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "679600157")) {
                iSurgeon.surgeon$dispatch("679600157", new Object[]{this, bool});
            } else {
                this.imageHover = bool;
            }
        }

        public final void setItemImages(@Nullable List<String> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "406640407")) {
                iSurgeon.surgeon$dispatch("406640407", new Object[]{this, list});
            } else {
                this.itemImages = list;
            }
        }

        public final void setKeepTime(@Nullable Long l) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "986924414")) {
                iSurgeon.surgeon$dispatch("986924414", new Object[]{this, l});
            } else {
                this.keepTime = l;
            }
        }

        public final void setRemainingGoodsNumText(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1133073584")) {
                iSurgeon.surgeon$dispatch("1133073584", new Object[]{this, str});
            } else {
                this.remainingGoodsNumText = str;
            }
        }

        public final void setReminder(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1523705143")) {
                iSurgeon.surgeon$dispatch("-1523705143", new Object[]{this, str});
            } else {
                this.reminder = str;
            }
        }

        public final void setUserStayTime(@Nullable Long l) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1721930591")) {
                iSurgeon.surgeon$dispatch("1721930591", new Object[]{this, l});
            } else {
                this.userStayTime = l;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0006\"\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/aliexpress/android/placeorder/types/PageConfig$CODInfo;", "Ljava/io/Serializable;", "()V", "editMobileUrl", InitSecurityBridge.BLANK_STRING, "getEditMobileUrl", "()Ljava/lang/String;", "setEditMobileUrl", "(Ljava/lang/String;)V", "needValidatePhone", InitSecurityBridge.BLANK_STRING, "getNeedValidatePhone", "()Ljava/lang/Boolean;", "setNeedValidatePhone", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "validatePhoneUrl", "getValidatePhoneUrl", "setValidatePhoneUrl", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class CODInfo implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private String editMobileUrl;

        @Nullable
        private Boolean needValidatePhone;

        @Nullable
        private String validatePhoneUrl;

        @Nullable
        public final String getEditMobileUrl() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-677066742") ? (String) iSurgeon.surgeon$dispatch("-677066742", new Object[]{this}) : this.editMobileUrl;
        }

        @Nullable
        public final Boolean getNeedValidatePhone() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-287948748") ? (Boolean) iSurgeon.surgeon$dispatch("-287948748", new Object[]{this}) : this.needValidatePhone;
        }

        @Nullable
        public final String getValidatePhoneUrl() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "316508134") ? (String) iSurgeon.surgeon$dispatch("316508134", new Object[]{this}) : this.validatePhoneUrl;
        }

        public final void setEditMobileUrl(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1382896212")) {
                iSurgeon.surgeon$dispatch("-1382896212", new Object[]{this, str});
            } else {
                this.editMobileUrl = str;
            }
        }

        public final void setNeedValidatePhone(@Nullable Boolean bool) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-347671318")) {
                iSurgeon.surgeon$dispatch("-347671318", new Object[]{this, bool});
            } else {
                this.needValidatePhone = bool;
            }
        }

        public final void setValidatePhoneUrl(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "50022840")) {
                iSurgeon.surgeon$dispatch("50022840", new Object[]{this, str});
            } else {
                this.validatePhoneUrl = str;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001e\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/aliexpress/android/placeorder/types/PageConfig$LimitInfo;", "Ljava/io/Serializable;", "()V", "groupTag", InitSecurityBridge.BLANK_STRING, "getGroupTag", "()Ljava/lang/String;", "setGroupTag", "(Ljava/lang/String;)V", "limitToast", "getLimitToast", "setLimitToast", "placeLimit", InitSecurityBridge.BLANK_STRING, "getPlaceLimit", "()Ljava/lang/Integer;", "setPlaceLimit", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "renderLimit", "getRenderLimit", "setRenderLimit", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class LimitInfo implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private String groupTag;

        @Nullable
        private String limitToast;

        @Nullable
        private Integer placeLimit;

        @Nullable
        private Integer renderLimit;

        @Nullable
        public final String getGroupTag() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2119724921") ? (String) iSurgeon.surgeon$dispatch("-2119724921", new Object[]{this}) : this.groupTag;
        }

        @Nullable
        public final String getLimitToast() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1588075432") ? (String) iSurgeon.surgeon$dispatch("-1588075432", new Object[]{this}) : this.limitToast;
        }

        @Nullable
        public final Integer getPlaceLimit() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1746680743") ? (Integer) iSurgeon.surgeon$dispatch("1746680743", new Object[]{this}) : this.placeLimit;
        }

        @Nullable
        public final Integer getRenderLimit() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "331633112") ? (Integer) iSurgeon.surgeon$dispatch("331633112", new Object[]{this}) : this.renderLimit;
        }

        public final void setGroupTag(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1169290953")) {
                iSurgeon.surgeon$dispatch("-1169290953", new Object[]{this, str});
            } else {
                this.groupTag = str;
            }
        }

        public final void setLimitToast(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "199385734")) {
                iSurgeon.surgeon$dispatch("199385734", new Object[]{this, str});
            } else {
                this.limitToast = str;
            }
        }

        public final void setPlaceLimit(@Nullable Integer num) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "603818755")) {
                iSurgeon.surgeon$dispatch("603818755", new Object[]{this, num});
            } else {
                this.placeLimit = num;
            }
        }

        public final void setRenderLimit(@Nullable Integer num) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1910119846")) {
                iSurgeon.surgeon$dispatch("-1910119846", new Object[]{this, num});
            } else {
                this.renderLimit = num;
            }
        }
    }

    @Nullable
    public final String getAdditionalParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-625781410") ? (String) iSurgeon.surgeon$dispatch("-625781410", new Object[]{this}) : this.additionalParams;
    }

    @Nullable
    public final AlertInfo getAlert() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "719200224") ? (AlertInfo) iSurgeon.surgeon$dispatch("719200224", new Object[]{this}) : this.alert;
    }

    public final boolean getAsyncMtopStream() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-244571397") ? ((Boolean) iSurgeon.surgeon$dispatch("-244571397", new Object[]{this})).booleanValue() : this.asyncMtopStream;
    }

    @Nullable
    public final BizData getBizData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1627956878") ? (BizData) iSurgeon.surgeon$dispatch("1627956878", new Object[]{this}) : this.bizData;
    }

    @Nullable
    public final JSONObject getCheckoutGroupAnimation() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1576208316") ? (JSONObject) iSurgeon.surgeon$dispatch("-1576208316", new Object[]{this}) : this.checkoutGroupAnimation;
    }

    @Nullable
    public final CODInfo getCodInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "891610606") ? (CODInfo) iSurgeon.surgeon$dispatch("891610606", new Object[]{this}) : this.codInfo;
    }

    @Nullable
    public final String getCustomType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "187183260") ? (String) iSurgeon.surgeon$dispatch("187183260", new Object[]{this}) : this.customType;
    }

    @Nullable
    public final DialogData getDialogData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1595181831") ? (DialogData) iSurgeon.surgeon$dispatch("1595181831", new Object[]{this}) : this.dialogData;
    }

    @Nullable
    public final JSONObject getGlobal_price_local_config() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1575592755") ? (JSONObject) iSurgeon.surgeon$dispatch("1575592755", new Object[]{this}) : this.global_price_local_config;
    }

    @Nullable
    public final Boolean getHasAddress() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1210816178") ? (Boolean) iSurgeon.surgeon$dispatch("1210816178", new Object[]{this}) : this.hasAddress;
    }

    @Nullable
    public final Boolean getHasClearance() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "167028106") ? (Boolean) iSurgeon.surgeon$dispatch("167028106", new Object[]{this}) : this.hasClearance;
    }

    @Nullable
    public final String getHouyiParam() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1509536672") ? (String) iSurgeon.surgeon$dispatch("1509536672", new Object[]{this}) : this.houyiParam;
    }

    @Nullable
    public final LimitInfo getLimitInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2087268750") ? (LimitInfo) iSurgeon.surgeon$dispatch("2087268750", new Object[]{this}) : this.limitInfo;
    }

    @NotNull
    public final Map<String, Object> getLocalParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-504078913") ? (Map) iSurgeon.surgeon$dispatch("-504078913", new Object[]{this}) : this.localParams;
    }

    @Nullable
    public final String getMTopHeadTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-934783083") ? (String) iSurgeon.surgeon$dispatch("-934783083", new Object[]{this}) : this.mTopHeadTitle;
    }

    @Nullable
    public final String getNeedCheckUSTax() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "808196268") ? (String) iSurgeon.surgeon$dispatch("808196268", new Object[]{this}) : this.needCheckUSTax;
    }

    public final boolean getNeedClearanceDialog() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "323355825") ? ((Boolean) iSurgeon.surgeon$dispatch("323355825", new Object[]{this})).booleanValue() : this.needClearanceDialog;
    }

    @Nullable
    public final BubblePopupReminder getOrderPromotionReminder() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1891295889") ? (BubblePopupReminder) iSurgeon.surgeon$dispatch("-1891295889", new Object[]{this}) : this.orderPromotionReminder;
    }

    @Nullable
    public final JSONObject getOriginal() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-989821730") ? (JSONObject) iSurgeon.surgeon$dispatch("-989821730", new Object[]{this}) : this.original;
    }

    public final boolean getPaDSelected() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1419595631") ? ((Boolean) iSurgeon.surgeon$dispatch("-1419595631", new Object[]{this})).booleanValue() : this.PaDSelected;
    }

    @Nullable
    public final GlobalPopupData getPopup() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-785806561") ? (GlobalPopupData) iSurgeon.surgeon$dispatch("-785806561", new Object[]{this}) : this.popup;
    }

    @Nullable
    public final JSONObject getPriceLogInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "941103654") ? (JSONObject) iSurgeon.surgeon$dispatch("941103654", new Object[]{this}) : this.priceLogInfo;
    }

    @Nullable
    public final String getProductJsonString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1497723795") ? (String) iSurgeon.surgeon$dispatch("-1497723795", new Object[]{this}) : this.productJsonString;
    }

    @Nullable
    public final String getRetainDialogStyle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1573502985") ? (String) iSurgeon.surgeon$dispatch("1573502985", new Object[]{this}) : this.retainDialogStyle;
    }

    @Nullable
    public final String getRightsData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2126340750") ? (String) iSurgeon.surgeon$dispatch("-2126340750", new Object[]{this}) : this.rightsData;
    }

    @Nullable
    public final String getSectionColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-635860785") ? (String) iSurgeon.surgeon$dispatch("-635860785", new Object[]{this}) : this.sectionColor;
    }

    @Nullable
    public final String getSecurity_title() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1182947094") ? (String) iSurgeon.surgeon$dispatch("-1182947094", new Object[]{this}) : this.security_title;
    }

    public final boolean getSemiDisplay() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "671743371") ? ((Boolean) iSurgeon.surgeon$dispatch("671743371", new Object[]{this})).booleanValue() : this.semiDisplay;
    }

    public final boolean getShowConcealRemind() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1120383272") ? ((Boolean) iSurgeon.surgeon$dispatch("1120383272", new Object[]{this})).booleanValue() : this.showConcealRemind;
    }

    @Nullable
    public final Integer getStreamEnd() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1801847545") ? (Integer) iSurgeon.surgeon$dispatch("-1801847545", new Object[]{this}) : this.streamEnd;
    }

    @Nullable
    public final Integer getStreamSequence() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1890524587") ? (Integer) iSurgeon.surgeon$dispatch("-1890524587", new Object[]{this}) : this.streamSequence;
    }

    @Nullable
    public final String getStyleVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1892814664") ? (String) iSurgeon.surgeon$dispatch("-1892814664", new Object[]{this}) : this.styleVersion;
    }

    @Nullable
    public final String getSubmitref() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "24939264") ? (String) iSurgeon.surgeon$dispatch("24939264", new Object[]{this}) : this.submitref;
    }

    @Nullable
    public final String getToast() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-899391828") ? (String) iSurgeon.surgeon$dispatch("-899391828", new Object[]{this}) : this.toast;
    }

    @Nullable
    public final ArrayList<FlipperItem> getTopHeadCarousel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1254518752") ? (ArrayList) iSurgeon.surgeon$dispatch("1254518752", new Object[]{this}) : this.topHeadCarousel;
    }

    @Nullable
    public final String getTraceID() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "462629029") ? (String) iSurgeon.surgeon$dispatch("462629029", new Object[]{this}) : this.traceID;
    }

    @Nullable
    public final JSONObject getTrackInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1617266462") ? (JSONObject) iSurgeon.surgeon$dispatch("-1617266462", new Object[]{this}) : this.trackInfo;
    }

    public final void setAdditionalParams(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "903818048")) {
            iSurgeon.surgeon$dispatch("903818048", new Object[]{this, str});
        } else {
            this.additionalParams = str;
        }
    }

    public final void setAlert(@Nullable AlertInfo alertInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-55095436")) {
            iSurgeon.surgeon$dispatch("-55095436", new Object[]{this, alertInfo});
        } else {
            this.alert = alertInfo;
        }
    }

    public final void setAsyncMtopStream(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1973572047")) {
            iSurgeon.surgeon$dispatch("-1973572047", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.asyncMtopStream = z;
        }
    }

    public final void setBizData(@Nullable BizData bizData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1372090944")) {
            iSurgeon.surgeon$dispatch("1372090944", new Object[]{this, bizData});
        } else {
            this.bizData = bizData;
        }
    }

    public final void setCheckoutGroupAnimation(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1137895336")) {
            iSurgeon.surgeon$dispatch("-1137895336", new Object[]{this, jSONObject});
        } else {
            this.checkoutGroupAnimation = jSONObject;
        }
    }

    public final void setCodInfo(@Nullable CODInfo cODInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "854289070")) {
            iSurgeon.surgeon$dispatch("854289070", new Object[]{this, cODInfo});
        } else {
            this.codInfo = cODInfo;
        }
    }

    public final void setCustomType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-602169662")) {
            iSurgeon.surgeon$dispatch("-602169662", new Object[]{this, str});
        } else {
            this.customType = str;
        }
    }

    public final void setDialogData(@Nullable DialogData dialogData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1145216065")) {
            iSurgeon.surgeon$dispatch("-1145216065", new Object[]{this, dialogData});
        } else {
            this.dialogData = dialogData;
        }
    }

    public final void setGlobal_price_local_config(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1427213391")) {
            iSurgeon.surgeon$dispatch("-1427213391", new Object[]{this, jSONObject});
        } else {
            this.global_price_local_config = jSONObject;
        }
    }

    public final void setHasAddress(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "906423748")) {
            iSurgeon.surgeon$dispatch("906423748", new Object[]{this, bool});
        } else {
            this.hasAddress = bool;
        }
    }

    public final void setHasClearance(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-954947860")) {
            iSurgeon.surgeon$dispatch("-954947860", new Object[]{this, bool});
        } else {
            this.hasClearance = bool;
        }
    }

    public final void setHouyiParam(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1736080446")) {
            iSurgeon.surgeon$dispatch("1736080446", new Object[]{this, str});
        } else {
            this.houyiParam = str;
        }
    }

    public final void setLimitInfo(@Nullable LimitInfo limitInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "257225512")) {
            iSurgeon.surgeon$dispatch("257225512", new Object[]{this, limitInfo});
        } else {
            this.limitInfo = limitInfo;
        }
    }

    public final void setLocalParams(@NotNull Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1231290449")) {
            iSurgeon.surgeon$dispatch("-1231290449", new Object[]{this, map});
        } else {
            i.f(map, "<set-?>");
            this.localParams = map;
        }
    }

    public final void setMTopHeadTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-782168191")) {
            iSurgeon.surgeon$dispatch("-782168191", new Object[]{this, str});
        } else {
            this.mTopHeadTitle = str;
        }
    }

    public final void setNeedCheckUSTax(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "167173810")) {
            iSurgeon.surgeon$dispatch("167173810", new Object[]{this, str});
        } else {
            this.needCheckUSTax = str;
        }
    }

    public final void setNeedClearanceDialog(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1806379323")) {
            iSurgeon.surgeon$dispatch("1806379323", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.needClearanceDialog = z;
        }
    }

    public final void setOrderPromotionReminder(@Nullable BubblePopupReminder bubblePopupReminder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2083252765")) {
            iSurgeon.surgeon$dispatch("2083252765", new Object[]{this, bubblePopupReminder});
        } else {
            this.orderPromotionReminder = bubblePopupReminder;
        }
    }

    public final void setOriginal(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1142856706")) {
            iSurgeon.surgeon$dispatch("-1142856706", new Object[]{this, jSONObject});
        } else {
            this.original = jSONObject;
        }
    }

    public final void setPaDSelected(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-137712293")) {
            iSurgeon.surgeon$dispatch("-137712293", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.PaDSelected = z;
        }
    }

    public final void setPopup(@Nullable GlobalPopupData globalPopupData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-680056859")) {
            iSurgeon.surgeon$dispatch("-680056859", new Object[]{this, globalPopupData});
        } else {
            this.popup = globalPopupData;
        }
    }

    public final void setPriceLogInfo(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1418203574")) {
            iSurgeon.surgeon$dispatch("1418203574", new Object[]{this, jSONObject});
        } else {
            this.priceLogInfo = jSONObject;
        }
    }

    public final void setProductJsonString(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1826197417")) {
            iSurgeon.surgeon$dispatch("1826197417", new Object[]{this, str});
        } else {
            this.productJsonString = str;
        }
    }

    public final void setRetainDialogStyle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1750020211")) {
            iSurgeon.surgeon$dispatch("-1750020211", new Object[]{this, str});
        } else {
            this.retainDialogStyle = str;
        }
    }

    public final void setRightsData(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "693030060")) {
            iSurgeon.surgeon$dispatch("693030060", new Object[]{this, str});
        } else {
            this.rightsData = str;
        }
    }

    public final void setSectionColor(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2133934097")) {
            iSurgeon.surgeon$dispatch("-2133934097", new Object[]{this, str});
        } else {
            this.sectionColor = str;
        }
    }

    public final void setSecurity_title(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1428728268")) {
            iSurgeon.surgeon$dispatch("-1428728268", new Object[]{this, str});
        } else {
            this.security_title = str;
        }
    }

    public final void setSemiDisplay(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "269287329")) {
            iSurgeon.surgeon$dispatch("269287329", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.semiDisplay = z;
        }
    }

    public final void setShowConcealRemind(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-431892316")) {
            iSurgeon.surgeon$dispatch("-431892316", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.showConcealRemind = z;
        }
    }

    public final void setStreamEnd(@Nullable Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1836307957")) {
            iSurgeon.surgeon$dispatch("-1836307957", new Object[]{this, num});
        } else {
            this.streamEnd = num;
        }
    }

    public final void setStreamSequence(@Nullable Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2101367829")) {
            iSurgeon.surgeon$dispatch("2101367829", new Object[]{this, num});
        } else {
            this.streamSequence = num;
        }
    }

    public final void setStyleVersion(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1850168614")) {
            iSurgeon.surgeon$dispatch("1850168614", new Object[]{this, str});
        } else {
            this.styleVersion = str;
        }
    }

    public final void setSubmitref(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1192087690")) {
            iSurgeon.surgeon$dispatch("-1192087690", new Object[]{this, str});
        } else {
            this.submitref = str;
        }
    }

    public final void setToast(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "380024650")) {
            iSurgeon.surgeon$dispatch("380024650", new Object[]{this, str});
        } else {
            this.toast = str;
        }
    }

    public final void setTopHeadCarousel(@Nullable ArrayList<FlipperItem> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1881076776")) {
            iSurgeon.surgeon$dispatch("-1881076776", new Object[]{this, arrayList});
        } else {
            this.topHeadCarousel = arrayList;
        }
    }

    public final void setTraceID(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-159655567")) {
            iSurgeon.surgeon$dispatch("-159655567", new Object[]{this, str});
        } else {
            this.traceID = str;
        }
    }

    public final void setTrackInfo(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1749793762")) {
            iSurgeon.surgeon$dispatch("1749793762", new Object[]{this, jSONObject});
        } else {
            this.trackInfo = jSONObject;
        }
    }
}
