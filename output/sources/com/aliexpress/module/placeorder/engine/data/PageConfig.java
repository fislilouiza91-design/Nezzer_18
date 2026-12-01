package com.aliexpress.module.placeorder.engine.data;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.dispute.api.pojo.QueryCreateIssueResult;
import com.etao.feimagesearch.model.ModelConstant;
import com.taobao.analysis.v3.SpanField;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u00020\u0001:\n«\u0001¬\u0001\u00ad\u0001®\u0001¯\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR\u001a\u0010\u0018\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R \u0010!\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\f\"\u0004\b#\u0010\u000eR\u001c\u0010$\u001a\u0004\u0018\u00010%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001c\u0010*\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\f\"\u0004\b,\u0010\u000eR\u001c\u0010-\u001a\u0004\u0018\u00010.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R \u00103\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u001e\"\u0004\b5\u0010 R\u001e\u00106\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010;\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001e\u0010<\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010;\u001a\u0004\b=\u00108\"\u0004\b>\u0010:R\u001c\u0010?\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\f\"\u0004\bA\u0010\u000eR\u001e\u0010B\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\u0006\"\u0004\bC\u0010\bR\u001c\u0010D\u001a\u0004\u0018\u00010EX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR,\u0010J\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010L0K8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR \u0010Q\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010\f\"\u0004\bS\u0010\u000eR\u001c\u0010T\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010\f\"\u0004\bV\u0010\u000eR\u001a\u0010W\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010\u0006\"\u0004\bY\u0010\bR\u001c\u0010Z\u001a\u0004\u0018\u00010[X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R \u0010`\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u0010\u001e\"\u0004\bb\u0010 R \u0010c\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u0010\f\"\u0004\be\u0010\u000eR\u001c\u0010f\u001a\u0004\u0018\u00010gX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\u001c\u0010l\u001a\u0004\u0018\u00010\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bm\u0010\u001e\"\u0004\bn\u0010 R \u0010o\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bp\u0010\f\"\u0004\bq\u0010\u000eR\u001c\u0010r\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bs\u0010\f\"\u0004\bt\u0010\u000eR\u001c\u0010u\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bv\u0010\f\"\u0004\bw\u0010\u000eR\u001c\u0010x\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\by\u0010\f\"\u0004\bz\u0010\u000eR \u0010{\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b|\u0010\f\"\u0004\b}\u0010\u000eR\u001b\u0010~\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b\u007f\u0010\u0006\"\u0005\b\u0080\u0001\u0010\bR\u001d\u0010\u0081\u0001\u001a\u00020\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0082\u0001\u0010\u0006\"\u0005\b\u0083\u0001\u0010\bR%\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0085\u0001X\u0086\u000e¢\u0006\u0015\n\u0003\u0010\u008a\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001\"\u0006\b\u0088\u0001\u0010\u0089\u0001R%\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u0085\u0001X\u0086\u000e¢\u0006\u0015\n\u0003\u0010\u008a\u0001\u001a\u0006\b\u008c\u0001\u0010\u0087\u0001\"\u0006\b\u008d\u0001\u0010\u0089\u0001R\u001f\u0010\u008e\u0001\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008f\u0001\u0010\f\"\u0005\b\u0090\u0001\u0010\u000eR\u001f\u0010\u0091\u0001\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0092\u0001\u0010\f\"\u0005\b\u0093\u0001\u0010\u000eR\u001f\u0010\u0094\u0001\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0095\u0001\u0010\f\"\u0005\b\u0096\u0001\u0010\u000eR7\u0010\u0097\u0001\u001a\u001a\u0012\u0005\u0012\u00030\u0099\u0001\u0018\u00010\u0098\u0001j\f\u0012\u0005\u0012\u00030\u0099\u0001\u0018\u0001`\u009a\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001\"\u0006\b\u009d\u0001\u0010\u009e\u0001R\u001f\u0010\u009f\u0001\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b \u0001\u0010\f\"\u0005\b¡\u0001\u0010\u000eR\u001f\u0010¢\u0001\u001a\u0004\u0018\u00010\u001cX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b£\u0001\u0010\u001e\"\u0005\b¤\u0001\u0010 R#\u0010¥\u0001\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¦\u0001\u0010\f\"\u0005\b§\u0001\u0010\u000eR#\u0010¨\u0001\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b©\u0001\u0010\f\"\u0005\bª\u0001\u0010\u000e¨\u0006°\u0001"}, d2 = {"Lcom/aliexpress/module/placeorder/engine/data/PageConfig;", "Ljava/io/Serializable;", "()V", "PaDSelected", "", "getPaDSelected", "()Z", "setPaDSelected", "(Z)V", "additionalParams", "", "getAdditionalParams", "()Ljava/lang/String;", "setAdditionalParams", "(Ljava/lang/String;)V", "alert", "Lcom/aliexpress/module/placeorder/engine/data/PageConfig$AlertInfo;", "getAlert", "()Lcom/aliexpress/module/placeorder/engine/data/PageConfig$AlertInfo;", "setAlert", "(Lcom/aliexpress/module/placeorder/engine/data/PageConfig$AlertInfo;)V", "asyncCacheId", "getAsyncCacheId", "setAsyncCacheId", "asyncMtopStream", "getAsyncMtopStream", "setAsyncMtopStream", "checkoutGroupAnimation", "Lcom/alibaba/fastjson/JSONObject;", "getCheckoutGroupAnimation", "()Lcom/alibaba/fastjson/JSONObject;", "setCheckoutGroupAnimation", "(Lcom/alibaba/fastjson/JSONObject;)V", "checkoutMode", "getCheckoutMode", "setCheckoutMode", "codInfo", "Lcom/aliexpress/module/placeorder/engine/data/PageConfig$CODInfo;", "getCodInfo", "()Lcom/aliexpress/module/placeorder/engine/data/PageConfig$CODInfo;", "setCodInfo", "(Lcom/aliexpress/module/placeorder/engine/data/PageConfig$CODInfo;)V", "customType", "getCustomType", "setCustomType", "dialogData", "Lcom/aliexpress/module/placeorder/engine/data/PODialogData;", "getDialogData", "()Lcom/aliexpress/module/placeorder/engine/data/PODialogData;", "setDialogData", "(Lcom/aliexpress/module/placeorder/engine/data/PODialogData;)V", "global_price_local_config", "getGlobal_price_local_config", "setGlobal_price_local_config", "hasAddress", "getHasAddress", "()Ljava/lang/Boolean;", "setHasAddress", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "hasClearance", "getHasClearance", "setHasClearance", "houyiParam", "getHouyiParam", "setHouyiParam", "isFillCardMode", "setFillCardMode", "limitInfo", "Lcom/aliexpress/module/placeorder/engine/data/PageConfig$LimitInfo;", "getLimitInfo", "()Lcom/aliexpress/module/placeorder/engine/data/PageConfig$LimitInfo;", "setLimitInfo", "(Lcom/aliexpress/module/placeorder/engine/data/PageConfig$LimitInfo;)V", "localParams", "", "", "getLocalParams", "()Ljava/util/Map;", "setLocalParams", "(Ljava/util/Map;)V", "mTopHeadTitle", "getMTopHeadTitle", "setMTopHeadTitle", "needCheckUSTax", "getNeedCheckUSTax", "setNeedCheckUSTax", "needClearanceDialog", "getNeedClearanceDialog", "setNeedClearanceDialog", "orderPromotionReminder", "Lcom/aliexpress/module/placeorder/engine/data/PageConfig$BubblePopupReminder;", "getOrderPromotionReminder", "()Lcom/aliexpress/module/placeorder/engine/data/PageConfig$BubblePopupReminder;", "setOrderPromotionReminder", "(Lcom/aliexpress/module/placeorder/engine/data/PageConfig$BubblePopupReminder;)V", "original", "getOriginal", "setOriginal", "payCardInfo", "getPayCardInfo", "setPayCardInfo", AgooConstants.MESSAGE_POPUP, "Lcom/aliexpress/module/placeorder/engine/data/PageConfig$Popup;", "getPopup", "()Lcom/aliexpress/module/placeorder/engine/data/PageConfig$Popup;", "setPopup", "(Lcom/aliexpress/module/placeorder/engine/data/PageConfig$Popup;)V", "priceLogInfo", "getPriceLogInfo", "setPriceLogInfo", "productJsonString", "getProductJsonString", "setProductJsonString", "retainDialogStyle", "getRetainDialogStyle", "setRetainDialogStyle", "rightsData", "getRightsData", "setRightsData", "sectionColor", "getSectionColor", "setSectionColor", "security_title", "getSecurity_title", "setSecurity_title", "semiDisplay", "getSemiDisplay", "setSemiDisplay", "showConcealRemind", "getShowConcealRemind", "setShowConcealRemind", "streamEnd", "", "getStreamEnd", "()Ljava/lang/Integer;", "setStreamEnd", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "streamSequence", "getStreamSequence", "setStreamSequence", "styleVersion", "getStyleVersion", "setStyleVersion", "submitref", "getSubmitref", "setSubmitref", "toast", "getToast", "setToast", "topHeadCarousel", "Ljava/util/ArrayList;", "Lcom/aliexpress/module/placeorder/engine/data/FlipperItem;", "Lkotlin/collections/ArrayList;", "getTopHeadCarousel", "()Ljava/util/ArrayList;", "setTopHeadCarousel", "(Ljava/util/ArrayList;)V", SpanField.TRACE_ID, "getTraceID", "setTraceID", "trackInfo", "getTrackInfo", "setTrackInfo", "validateBeforeMethodCode", "getValidateBeforeMethodCode", "setValidateBeforeMethodCode", "validateBeforeParams", "getValidateBeforeParams", "setValidateBeforeParams", "AlertInfo", "BubblePopupReminder", "CODInfo", "LimitInfo", "Popup", "engine_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PageConfig implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private boolean PaDSelected;

    @Nullable
    private String additionalParams;

    @JSONField(name = "cc_alertInfo")
    @Nullable
    private AlertInfo alert;

    @Nullable
    private String asyncCacheId;
    private boolean asyncMtopStream;

    @Nullable
    private JSONObject checkoutGroupAnimation;

    @JSONField(deserialize = false, serialize = false)
    @Nullable
    private String checkoutMode;

    @Nullable
    private CODInfo codInfo;

    @Nullable
    private String customType;

    @Nullable
    private PODialogData dialogData;

    @JSONField(alternateNames = {"priceLocalConfig"}, name = "global_price_local_config")
    @Nullable
    private JSONObject global_price_local_config;

    @Nullable
    private Boolean hasClearance;

    @Nullable
    private String houyiParam;

    @JSONField(deserialize = false, serialize = false)
    private boolean isFillCardMode;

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

    @JSONField(deserialize = false, serialize = false)
    @Nullable
    private String payCardInfo;

    @Nullable
    private Popup popup;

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

    @JSONField(deserialize = false, serialize = false)
    @Nullable
    private String validateBeforeMethodCode;

    @JSONField(deserialize = false, serialize = false)
    @Nullable
    private String validateBeforeParams;

    @Nullable
    private Boolean hasAddress = Boolean.TRUE;

    @JSONField(deserialize = false, serialize = false)
    @NotNull
    private Map<String, Object> localParams = new LinkedHashMap();

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\u0013B\u0005¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/aliexpress/module/placeorder/engine/data/PageConfig$AlertInfo;", "Ljava/io/Serializable;", "()V", "actions", "", "Lcom/aliexpress/module/placeorder/engine/data/PageConfig$AlertInfo$Action;", "getActions", "()Ljava/util/List;", "setActions", "(Ljava/util/List;)V", ModelConstant.KEY_TIPS, "", "getTips", "()Ljava/lang/String;", "setTips", "(Ljava/lang/String;)V", "title", "getTitle", "setTitle", "Action", "engine_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class AlertInfo implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private List<Action> actions;

        @Nullable
        private String tips;

        @Nullable
        private String title;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/module/placeorder/engine/data/PageConfig$AlertInfo$Action;", "Ljava/io/Serializable;", "<init>", "()V", "", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "code", "getCode", "setCode", "Companion", "a", "engine_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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
                return InstrumentAPI.support(iSurgeon, "1880345670") ? (String) iSurgeon.surgeon$dispatch("1880345670", new Object[]{this}) : this.code;
            }

            @Nullable
            public final String getTitle() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "677901525") ? (String) iSurgeon.surgeon$dispatch("677901525", new Object[]{this}) : this.title;
            }

            public final void setCode(@Nullable String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-2131583144")) {
                    iSurgeon.surgeon$dispatch("-2131583144", new Object[]{this, str});
                } else {
                    this.code = str;
                }
            }

            public final void setTitle(@Nullable String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "2031478337")) {
                    iSurgeon.surgeon$dispatch("2031478337", new Object[]{this, str});
                } else {
                    this.title = str;
                }
            }
        }

        @Nullable
        public final List<Action> getActions() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1501424845") ? (List) iSurgeon.surgeon$dispatch("1501424845", new Object[]{this}) : this.actions;
        }

        @Nullable
        public final String getTips() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-395773339") ? (String) iSurgeon.surgeon$dispatch("-395773339", new Object[]{this}) : this.tips;
        }

        @Nullable
        public final String getTitle() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "99181313") ? (String) iSurgeon.surgeon$dispatch("99181313", new Object[]{this}) : this.title;
        }

        public final void setActions(@Nullable List<Action> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1598523081")) {
                iSurgeon.surgeon$dispatch("-1598523081", new Object[]{this, list});
            } else {
                this.actions = list;
            }
        }

        public final void setTips(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "323171609")) {
                iSurgeon.surgeon$dispatch("323171609", new Object[]{this, str});
            } else {
                this.tips = str;
            }
        }

        public final void setTitle(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1271020949")) {
                iSurgeon.surgeon$dispatch("1271020949", new Object[]{this, str});
            } else {
                this.title = str;
            }
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR&\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR\"\u0010 \u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016¨\u0006#"}, d2 = {"Lcom/aliexpress/module/placeorder/engine/data/PageConfig$BubblePopupReminder;", "Ljava/io/Serializable;", "()V", "imageHover", "", "getImageHover", "()Ljava/lang/Boolean;", "setImageHover", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "itemImages", "", "", "getItemImages", "()Ljava/util/List;", "setItemImages", "(Ljava/util/List;)V", "keepTime", "", "getKeepTime", "()Ljava/lang/Long;", "setKeepTime", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "remainingGoodsNumText", "getRemainingGoodsNumText", "()Ljava/lang/String;", "setRemainingGoodsNumText", "(Ljava/lang/String;)V", QueryCreateIssueResult.FLOW_TYPE_REMINDER, "getReminder", "setReminder", "userStayTime", "getUserStayTime", "setUserStayTime", "engine_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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
            return InstrumentAPI.support(iSurgeon, "1860546743") ? (Boolean) iSurgeon.surgeon$dispatch("1860546743", new Object[]{this}) : this.imageHover;
        }

        @Nullable
        public final List<String> getItemImages() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1708135017") ? (List) iSurgeon.surgeon$dispatch("-1708135017", new Object[]{this}) : this.itemImages;
        }

        @Nullable
        public final Long getKeepTime() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-106881108") ? (Long) iSurgeon.surgeon$dispatch("-106881108", new Object[]{this}) : this.keepTime;
        }

        @Nullable
        public final String getRemainingGoodsNumText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1140349572") ? (String) iSurgeon.surgeon$dispatch("1140349572", new Object[]{this}) : this.remainingGoodsNumText;
        }

        @Nullable
        public final String getReminder() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "752658935") ? (String) iSurgeon.surgeon$dispatch("752658935", new Object[]{this}) : this.reminder;
        }

        @Nullable
        public final Long getUserStayTime() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1179564373") ? (Long) iSurgeon.surgeon$dispatch("-1179564373", new Object[]{this}) : this.userStayTime;
        }

        public final void setImageHover(@Nullable Boolean bool) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-426765217")) {
                iSurgeon.surgeon$dispatch("-426765217", new Object[]{this, bool});
            } else {
                this.imageHover = bool;
            }
        }

        public final void setItemImages(@Nullable List<String> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-389359083")) {
                iSurgeon.surgeon$dispatch("-389359083", new Object[]{this, list});
            } else {
                this.itemImages = list;
            }
        }

        public final void setKeepTime(@Nullable Long l12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "878833660")) {
                iSurgeon.surgeon$dispatch("878833660", new Object[]{this, l12});
            } else {
                this.keepTime = l12;
            }
        }

        public final void setRemainingGoodsNumText(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "526163570")) {
                iSurgeon.surgeon$dispatch("526163570", new Object[]{this, str});
            } else {
                this.remainingGoodsNumText = str;
            }
        }

        public final void setReminder(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1975262663")) {
                iSurgeon.surgeon$dispatch("1975262663", new Object[]{this, str});
            } else {
                this.reminder = str;
            }
        }

        public final void setUserStayTime(@Nullable Long l12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1270599389")) {
                iSurgeon.surgeon$dispatch("1270599389", new Object[]{this, l12});
            } else {
                this.userStayTime = l12;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0006\"\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/aliexpress/module/placeorder/engine/data/PageConfig$CODInfo;", "Ljava/io/Serializable;", "()V", "editMobileUrl", "", "getEditMobileUrl", "()Ljava/lang/String;", "setEditMobileUrl", "(Ljava/lang/String;)V", "needValidatePhone", "", "getNeedValidatePhone", "()Ljava/lang/Boolean;", "setNeedValidatePhone", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "validatePhoneUrl", "getValidatePhoneUrl", "setValidatePhoneUrl", "engine_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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
            return InstrumentAPI.support(iSurgeon, "573352200") ? (String) iSurgeon.surgeon$dispatch("573352200", new Object[]{this}) : this.editMobileUrl;
        }

        @Nullable
        public final Boolean getNeedValidatePhone() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "262753782") ? (Boolean) iSurgeon.surgeon$dispatch("262753782", new Object[]{this}) : this.needValidatePhone;
        }

        @Nullable
        public final String getValidatePhoneUrl() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1295851048") ? (String) iSurgeon.surgeon$dispatch("1295851048", new Object[]{this}) : this.validatePhoneUrl;
        }

        public final void setEditMobileUrl(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1274614674")) {
                iSurgeon.surgeon$dispatch("-1274614674", new Object[]{this, str});
            } else {
                this.editMobileUrl = str;
            }
        }

        public final void setNeedValidatePhone(@Nullable Boolean bool) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-455762072")) {
                iSurgeon.surgeon$dispatch("-455762072", new Object[]{this, bool});
            } else {
                this.needValidatePhone = bool;
            }
        }

        public final void setValidatePhoneUrl(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "344882102")) {
                iSurgeon.surgeon$dispatch("344882102", new Object[]{this, str});
            } else {
                this.validatePhoneUrl = str;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001e\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/aliexpress/module/placeorder/engine/data/PageConfig$LimitInfo;", "Ljava/io/Serializable;", "()V", "groupTag", "", "getGroupTag", "()Ljava/lang/String;", "setGroupTag", "(Ljava/lang/String;)V", "limitToast", "getLimitToast", "setLimitToast", "placeLimit", "", "getPlaceLimit", "()Ljava/lang/Integer;", "setPlaceLimit", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "renderLimit", "getRenderLimit", "setRenderLimit", "engine_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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
            return InstrumentAPI.support(iSurgeon, "-2013429687") ? (String) iSurgeon.surgeon$dispatch("-2013429687", new Object[]{this}) : this.groupTag;
        }

        @Nullable
        public final String getLimitToast() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1777396634") ? (String) iSurgeon.surgeon$dispatch("1777396634", new Object[]{this}) : this.limitToast;
        }

        @Nullable
        public final Integer getPlaceLimit() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1297867611") ? (Integer) iSurgeon.surgeon$dispatch("-1297867611", new Object[]{this}) : this.placeLimit;
        }

        @Nullable
        public final Integer getRenderLimit() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "439914650") ? (Integer) iSurgeon.surgeon$dispatch("439914650", new Object[]{this}) : this.renderLimit;
        }

        public final void setGroupTag(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2125861301")) {
                iSurgeon.surgeon$dispatch("2125861301", new Object[]{this, str});
            } else {
                this.groupTag = str;
            }
        }

        public final void setLimitToast(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1449804676")) {
                iSurgeon.surgeon$dispatch("1449804676", new Object[]{this, str});
            } else {
                this.limitToast = str;
            }
        }

        public final void setPlaceLimit(@Nullable Integer num) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "712100293")) {
                iSurgeon.surgeon$dispatch("712100293", new Object[]{this, num});
            } else {
                this.placeLimit = num;
            }
        }

        public final void setRenderLimit(@Nullable Integer num) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1446607832")) {
                iSurgeon.surgeon$dispatch("1446607832", new Object[]{this, num});
            } else {
                this.renderLimit = num;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lcom/aliexpress/module/placeorder/engine/data/PageConfig$Popup;", "Ljava/io/Serializable;", "()V", "popupData", "", "getPopupData", "()Ljava/lang/String;", "setPopupData", "(Ljava/lang/String;)V", "scheme", "getScheme", "setScheme", "engine_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Popup implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private String popupData;

        @Nullable
        private String scheme;

        @Nullable
        public final String getPopupData() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1724545631") ? (String) iSurgeon.surgeon$dispatch("-1724545631", new Object[]{this}) : this.popupData;
        }

        @Nullable
        public final String getScheme() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1597066608") ? (String) iSurgeon.surgeon$dispatch("-1597066608", new Object[]{this}) : this.scheme;
        }

        public final void setPopupData(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "408455413")) {
                iSurgeon.surgeon$dispatch("408455413", new Object[]{this, str});
            } else {
                this.popupData = str;
            }
        }

        public final void setScheme(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "635450702")) {
                iSurgeon.surgeon$dispatch("635450702", new Object[]{this, str});
            } else {
                this.scheme = str;
            }
        }
    }

    @Nullable
    public final String getAdditionalParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-505000544") ? (String) iSurgeon.surgeon$dispatch("-505000544", new Object[]{this}) : this.additionalParams;
    }

    @Nullable
    public final AlertInfo getAlert() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1786677551") ? (AlertInfo) iSurgeon.surgeon$dispatch("1786677551", new Object[]{this}) : this.alert;
    }

    @Nullable
    public final String getAsyncCacheId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "409136436") ? (String) iSurgeon.surgeon$dispatch("409136436", new Object[]{this}) : this.asyncCacheId;
    }

    public final boolean getAsyncMtopStream() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "95553469") ? ((Boolean) iSurgeon.surgeon$dispatch("95553469", new Object[]{this})).booleanValue() : this.asyncMtopStream;
    }

    @Nullable
    public final JSONObject getCheckoutGroupAnimation() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1453384382") ? (JSONObject) iSurgeon.surgeon$dispatch("-1453384382", new Object[]{this}) : this.checkoutGroupAnimation;
    }

    @Nullable
    public final String getCheckoutMode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1240915740") ? (String) iSurgeon.surgeon$dispatch("1240915740", new Object[]{this}) : this.checkoutMode;
    }

    @Nullable
    public final CODInfo getCodInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "731524841") ? (CODInfo) iSurgeon.surgeon$dispatch("731524841", new Object[]{this}) : this.codInfo;
    }

    @Nullable
    public final String getCustomType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1359151710") ? (String) iSurgeon.surgeon$dispatch("1359151710", new Object[]{this}) : this.customType;
    }

    @Nullable
    public final PODialogData getDialogData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1373047185") ? (PODialogData) iSurgeon.surgeon$dispatch("-1373047185", new Object[]{this}) : this.dialogData;
    }

    @Nullable
    public final JSONObject getGlobal_price_local_config() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1311274357") ? (JSONObject) iSurgeon.surgeon$dispatch("1311274357", new Object[]{this}) : this.global_price_local_config;
    }

    @Nullable
    public final Boolean getHasAddress() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1112867536") ? (Boolean) iSurgeon.surgeon$dispatch("-1112867536", new Object[]{this}) : this.hasAddress;
    }

    @Nullable
    public final Boolean getHasClearance() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "489972872") ? (Boolean) iSurgeon.surgeon$dispatch("489972872", new Object[]{this}) : this.hasClearance;
    }

    @Nullable
    public final String getHouyiParam() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1613462174") ? (String) iSurgeon.surgeon$dispatch("-1613462174", new Object[]{this}) : this.houyiParam;
    }

    @Nullable
    public final LimitInfo getLimitInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-702387037") ? (LimitInfo) iSurgeon.surgeon$dispatch("-702387037", new Object[]{this}) : this.limitInfo;
    }

    @NotNull
    public final Map<String, Object> getLocalParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1468221439") ? (Map) iSurgeon.surgeon$dispatch("-1468221439", new Object[]{this}) : this.localParams;
    }

    @Nullable
    public final String getMTopHeadTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-611838317") ? (String) iSurgeon.surgeon$dispatch("-611838317", new Object[]{this}) : this.mTopHeadTitle;
    }

    @Nullable
    public final String getNeedCheckUSTax() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2065417874") ? (String) iSurgeon.surgeon$dispatch("-2065417874", new Object[]{this}) : this.needCheckUSTax;
    }

    public final boolean getNeedClearanceDialog() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "346536051") ? ((Boolean) iSurgeon.surgeon$dispatch("346536051", new Object[]{this})).booleanValue() : this.needClearanceDialog;
    }

    @Nullable
    public final BubblePopupReminder getOrderPromotionReminder() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1048106924") ? (BubblePopupReminder) iSurgeon.surgeon$dispatch("1048106924", new Object[]{this}) : this.orderPromotionReminder;
    }

    @Nullable
    public final JSONObject getOriginal() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1928061348") ? (JSONObject) iSurgeon.surgeon$dispatch("-1928061348", new Object[]{this}) : this.original;
    }

    public final boolean getPaDSelected() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "105727571") ? ((Boolean) iSurgeon.surgeon$dispatch("105727571", new Object[]{this})).booleanValue() : this.PaDSelected;
    }

    @Nullable
    public final String getPayCardInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1900650153") ? (String) iSurgeon.surgeon$dispatch("1900650153", new Object[]{this}) : this.payCardInfo;
    }

    @Nullable
    public final Popup getPopup() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1623122275") ? (Popup) iSurgeon.surgeon$dispatch("-1623122275", new Object[]{this}) : this.popup;
    }

    @Nullable
    public final JSONObject getPriceLogInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "833012900") ? (JSONObject) iSurgeon.surgeon$dispatch("833012900", new Object[]{this}) : this.priceLogInfo;
    }

    @Nullable
    public final String getProductJsonString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2048484245") ? (String) iSurgeon.surgeon$dispatch("-2048484245", new Object[]{this}) : this.productJsonString;
    }

    @Nullable
    public final String getRetainDialogStyle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1022742535") ? (String) iSurgeon.surgeon$dispatch("1022742535", new Object[]{this}) : this.retainDialogStyle;
    }

    @Nullable
    public final String getRightsData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-954372300") ? (String) iSurgeon.surgeon$dispatch("-954372300", new Object[]{this}) : this.rightsData;
    }

    @Nullable
    public final String getSectionColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "344388113") ? (String) iSurgeon.surgeon$dispatch("344388113", new Object[]{this}) : this.sectionColor;
    }

    @Nullable
    public final String getSecurity_title() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "238406060") ? (String) iSurgeon.surgeon$dispatch("238406060", new Object[]{this}) : this.security_title;
    }

    public final boolean getSemiDisplay() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2097900723") ? ((Boolean) iSurgeon.surgeon$dispatch("-2097900723", new Object[]{this})).booleanValue() : this.semiDisplay;
    }

    public final boolean getShowConcealRemind() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1562865002") ? ((Boolean) iSurgeon.surgeon$dispatch("1562865002", new Object[]{this})).booleanValue() : this.showConcealRemind;
    }

    @Nullable
    public final Integer getStreamEnd() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-629879095") ? (Integer) iSurgeon.surgeon$dispatch("-629879095", new Object[]{this}) : this.streamEnd;
    }

    @Nullable
    public final Integer getStreamSequence() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-778249773") ? (Integer) iSurgeon.surgeon$dispatch("-778249773", new Object[]{this}) : this.streamSequence;
    }

    @Nullable
    public final String getStyleVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-912565766") ? (String) iSurgeon.surgeon$dispatch("-912565766", new Object[]{this}) : this.styleVersion;
    }

    @Nullable
    public final String getSubmitref() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "201292030") ? (String) iSurgeon.surgeon$dispatch("201292030", new Object[]{this}) : this.submitref;
    }

    @Nullable
    public final String getToast() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1827013718") ? (String) iSurgeon.surgeon$dispatch("-1827013718", new Object[]{this}) : this.toast;
    }

    @Nullable
    public final ArrayList<FlipperItem> getTopHeadCarousel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1360813986") ? (ArrayList) iSurgeon.surgeon$dispatch("1360813986", new Object[]{this}) : this.topHeadCarousel;
    }

    @Nullable
    public final String getTraceID() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1923776989") ? (String) iSurgeon.surgeon$dispatch("-1923776989", new Object[]{this}) : this.traceID;
    }

    @Nullable
    public final JSONObject getTrackInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-637923548") ? (JSONObject) iSurgeon.surgeon$dispatch("-637923548", new Object[]{this}) : this.trackInfo;
    }

    @Nullable
    public final String getValidateBeforeMethodCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1192911210") ? (String) iSurgeon.surgeon$dispatch("-1192911210", new Object[]{this}) : this.validateBeforeMethodCode;
    }

    @Nullable
    public final String getValidateBeforeParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1397012526") ? (String) iSurgeon.surgeon$dispatch("1397012526", new Object[]{this}) : this.validateBeforeParams;
    }

    public final boolean isFillCardMode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1205640565") ? ((Boolean) iSurgeon.surgeon$dispatch("-1205640565", new Object[]{this})).booleanValue() : this.isFillCardMode;
    }

    public final void setAdditionalParams(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "353057598")) {
            iSurgeon.surgeon$dispatch("353057598", new Object[]{this, str});
        } else {
            this.additionalParams = str;
        }
    }

    public final void setAlert(@Nullable AlertInfo alertInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-965426159")) {
            iSurgeon.surgeon$dispatch("-965426159", new Object[]{this, alertInfo});
        } else {
            this.alert = alertInfo;
        }
    }

    public final void setAsyncCacheId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "196208682")) {
            iSurgeon.surgeon$dispatch("196208682", new Object[]{this, str});
        } else {
            this.asyncCacheId = str;
        }
    }

    public final void setAsyncMtopStream(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-19635793")) {
            iSurgeon.surgeon$dispatch("-19635793", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.asyncMtopStream = z12;
        }
    }

    public final void setCheckoutGroupAnimation(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1625320678")) {
            iSurgeon.surgeon$dispatch("-1625320678", new Object[]{this, jSONObject});
        } else {
            this.checkoutGroupAnimation = jSONObject;
        }
    }

    public final void setCheckoutMode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "211563330")) {
            iSurgeon.surgeon$dispatch("211563330", new Object[]{this, str});
        } else {
            this.checkoutMode = str;
        }
    }

    public final void setCodInfo(@Nullable CODInfo cODInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-581120481")) {
            iSurgeon.surgeon$dispatch("-581120481", new Object[]{this, cODInfo});
        } else {
            this.codInfo = cODInfo;
        }
    }

    public final void setCustomType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1369113920")) {
            iSurgeon.surgeon$dispatch("1369113920", new Object[]{this, str});
        } else {
            this.customType = str;
        }
    }

    public final void setDialogData(@Nullable PODialogData pODialogData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1167401653")) {
            iSurgeon.surgeon$dispatch("1167401653", new Object[]{this, pODialogData});
        } else {
            this.dialogData = pODialogData;
        }
    }

    public final void setFillCardMode(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1303606455")) {
            iSurgeon.surgeon$dispatch("-1303606455", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.isFillCardMode = z12;
        }
    }

    public final void setGlobal_price_local_config(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1031149137")) {
            iSurgeon.surgeon$dispatch("-1031149137", new Object[]{this, jSONObject});
        } else {
            this.global_price_local_config = jSONObject;
        }
    }

    public final void setHasAddress(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1886672646")) {
            iSurgeon.surgeon$dispatch("1886672646", new Object[]{this, bool});
        } else {
            this.hasAddress = bool;
        }
    }

    public final void setHasClearance(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "466405294")) {
            iSurgeon.surgeon$dispatch("466405294", new Object[]{this, bool});
        } else {
            this.hasClearance = bool;
        }
    }

    public final void setHouyiParam(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-587603268")) {
            iSurgeon.surgeon$dispatch("-587603268", new Object[]{this, str});
        } else {
            this.houyiParam = str;
        }
    }

    public final void setLimitInfo(@Nullable LimitInfo limitInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1362483903")) {
            iSurgeon.surgeon$dispatch("1362483903", new Object[]{this, limitInfo});
        } else {
            this.limitInfo = limitInfo;
        }
    }

    public final void setLocalParams(@NotNull Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1054937683")) {
            iSurgeon.surgeon$dispatch("-1054937683", new Object[]{this, map});
        } else {
            i.f(map, "<set-?>");
            this.localParams = map;
        }
    }

    public final void setMTopHeadTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "639184963")) {
            iSurgeon.surgeon$dispatch("639184963", new Object[]{this, str});
        } else {
            this.mTopHeadTitle = str;
        }
    }

    public final void setNeedCheckUSTax(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1279448624")) {
            iSurgeon.surgeon$dispatch("1279448624", new Object[]{this, str});
        } else {
            this.needCheckUSTax = str;
        }
    }

    public final void setNeedClearanceDialog(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1770000967")) {
            iSurgeon.surgeon$dispatch("-1770000967", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.needClearanceDialog = z12;
        }
    }

    public final void setOrderPromotionReminder(@Nullable BubblePopupReminder bubblePopupReminder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-294433092")) {
            iSurgeon.surgeon$dispatch("-294433092", new Object[]{this, bubblePopupReminder});
        } else {
            this.orderPromotionReminder = bubblePopupReminder;
        }
    }

    public final void setOriginal(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-163513792")) {
            iSurgeon.surgeon$dispatch("-163513792", new Object[]{this, jSONObject});
        } else {
            this.original = jSONObject;
        }
    }

    public final void setPaDSelected(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-97333287")) {
            iSurgeon.surgeon$dispatch("-97333287", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.PaDSelected = z12;
        }
    }

    public final void setPayCardInfo(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "785628653")) {
            iSurgeon.surgeon$dispatch("785628653", new Object[]{this, str});
        } else {
            this.payCardInfo = str;
        }
    }

    public final void setPopup(@Nullable Popup popup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-736959201")) {
            iSurgeon.surgeon$dispatch("-736959201", new Object[]{this, popup});
        } else {
            this.popup = popup;
        }
    }

    public final void setPriceLogInfo(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1932609800")) {
            iSurgeon.surgeon$dispatch("-1932609800", new Object[]{this, jSONObject});
        } else {
            this.priceLogInfo = jSONObject;
        }
    }

    public final void setProductJsonString(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1932492651")) {
            iSurgeon.surgeon$dispatch("1932492651", new Object[]{this, str});
        } else {
            this.productJsonString = str;
        }
    }

    public final void setRetainDialogStyle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1643724977")) {
            iSurgeon.surgeon$dispatch("-1643724977", new Object[]{this, str});
        } else {
            this.retainDialogStyle = str;
        }
    }

    public final void setRightsData(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1630653654")) {
            iSurgeon.surgeon$dispatch("-1630653654", new Object[]{this, str});
        } else {
            this.rightsData = str;
        }
    }

    public final void setSectionColor(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1810989331")) {
            iSurgeon.surgeon$dispatch("-1810989331", new Object[]{this, str});
        } else {
            this.sectionColor = str;
        }
    }

    public final void setSecurity_title(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-316453454")) {
            iSurgeon.surgeon$dispatch("-316453454", new Object[]{this, str});
        } else {
            this.security_title = str;
        }
    }

    public final void setSemiDisplay(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "309666335")) {
            iSurgeon.surgeon$dispatch("309666335", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.semiDisplay = z12;
        }
    }

    public final void setShowConcealRemind(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "400139426")) {
            iSurgeon.surgeon$dispatch("400139426", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.showConcealRemind = z12;
        }
    }

    public final void setStreamEnd(@Nullable Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "134975625")) {
            iSurgeon.surgeon$dispatch("134975625", new Object[]{this, num});
        } else {
            this.streamEnd = num;
        }
    }

    public final void setStreamSequence(@Nullable Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2072818601")) {
            iSurgeon.surgeon$dispatch("-2072818601", new Object[]{this, num});
        } else {
            this.streamSequence = num;
        }
    }

    public final void setStyleVersion(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2121853916")) {
            iSurgeon.surgeon$dispatch("-2121853916", new Object[]{this, str});
        } else {
            this.styleVersion = str;
        }
    }

    public final void setSubmitref(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-20119240")) {
            iSurgeon.surgeon$dispatch("-20119240", new Object[]{this, str});
        } else {
            this.submitref = str;
        }
    }

    public final void setToast(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1688517132")) {
            iSurgeon.surgeon$dispatch("1688517132", new Object[]{this, str});
        } else {
            this.toast = str;
        }
    }

    public final void setTopHeadCarousel(@Nullable ArrayList<FlipperItem> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1414075478")) {
            iSurgeon.surgeon$dispatch("1414075478", new Object[]{this, arrayList});
        } else {
            this.topHeadCarousel = arrayList;
        }
    }

    public final void setTraceID(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1123798093")) {
            iSurgeon.surgeon$dispatch("-1123798093", new Object[]{this, str});
        } else {
            this.traceID = str;
        }
    }

    public final void setTrackInfo(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2044653024")) {
            iSurgeon.surgeon$dispatch("2044653024", new Object[]{this, jSONObject});
        } else {
            this.trackInfo = jSONObject;
        }
    }

    public final void setValidateBeforeMethodCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1106356984")) {
            iSurgeon.surgeon$dispatch("-1106356984", new Object[]{this, str});
        } else {
            this.validateBeforeMethodCode = str;
        }
    }

    public final void setValidateBeforeParams(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-584595344")) {
            iSurgeon.surgeon$dispatch("-584595344", new Object[]{this, str});
        } else {
            this.validateBeforeParams = str;
        }
    }
}
