package com.aliexpress.android.aesearch.common.ahe.handler;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.g;
import com.ahe.android.hybridengine.r0;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetRefreshOption;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.windvane.plugin.AEWVVideo;
import com.aliexpress.module.wish.service.IWishService;
import com.aliexpress.service.task.task.BusinessResult;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.d0;
import kotlin.collections.s;
import kotlin.jvm.internal.i;
import kotlin.ranges.IntRange;
import kotlin.ranges.h;
import kotlin.text.w;
import kv1.l;
import kv1.p;
import kv1.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0016\u0018\u0000 +2\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0012\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0013\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0014\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0015\u0010\u0011J\u001f\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0016\u0010\u0011J\u001f\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0017\u0010\u0011J\u001f\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0018\u0010\u0011J\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001b\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001c\u0010\u0011J\u001f\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001d\u0010\u0011J\u001f\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001e\u0010\u0011J\u001f\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001f\u0010\u0011J\u001f\u0010 \u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b \u0010\u0011J\u001f\u0010!\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b!\u0010\u0011J\u001f\u0010\"\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\"\u0010\u0011J\u001f\u0010#\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b#\u0010\u0011J\u001f\u0010$\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b$\u0010\u0011J\u0017\u0010%\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b%\u0010\u001aJ\u001f\u0010&\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b&\u0010\u0011J\u001f\u0010'\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b'\u0010\u0011J\u001f\u0010(\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b(\u0010\u0011J\u001f\u0010)\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b)\u0010\u0011J\u0017\u0010*\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0004¢\u0006\u0004\b*\u0010\u001a¨\u0006-"}, d2 = {"Lcom/aliexpress/android/aesearch/common/ahe/handler/AHEAeSearchDispatchEventHandler;", "Lcom/ahe/android/hybridengine/AHEAbsEventHandler;", "<init>", "()V", "Lp4/c;", "event", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "args", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "Lkotlin/l;", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Lcom/alibaba/fastjson/JSONObject;", "eventParams", "handleSearchClick", "(Lcom/alibaba/fastjson/JSONObject;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "handleProductDetailClick", "handleRecordClick", "handleCommitTap", "handleAppear", "handleDisappear", "handleShowDsa", "handleOnClick", "handleOnP4PRequest", "(Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "handleOnTroiRequest", "handleGotoSimilar", "handleFeedback", "handleFeedbackV2", "handleUpdateFeedback", "handleAddWishListPro", "handleAddPrivacyDialog", "handleRefreshData", "handleStorageData", "handleShowCardModal", "handleCloseCardModal", "handleRemoveItem2Query", "handleRemoveOverlay", "handleTriggerOverlay", "handleRefreshWhenNextPageAppear", "rebuildContainer", "Companion", "a", "harness-ae-search-common_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class AHEAeSearchDispatchEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    private static final String BIZ_FROM_SEARCH = "search";

    @NotNull
    private static final String COUNTRY_KEY = "country";

    @NotNull
    private static final String DEFAULT_SPM_D = "0";

    @NotNull
    private static final String DSA_POPUP_ACTIVITY_CLASS = "com.alibaba.aliexpress.android.search.core.dsa.DSAPopupActivityV2";

    @NotNull
    private static final String EVENT_ADD_PRIVACY_DIALOG = "addPrivacyDialog";

    @NotNull
    private static final String EVENT_ADD_WISH_LIST_PRO = "addWishListPro";

    @NotNull
    private static final String EVENT_APPEAR = "appear";

    @NotNull
    private static final String EVENT_CLOSE_CARD_MODAL = "closeCardModal";

    @NotNull
    private static final String EVENT_COMMIT_TAP = "commitTap";

    @NotNull
    private static final String EVENT_DISAPPEAR = "disappear";

    @NotNull
    private static final String EVENT_FEEDBACK = "feedback";

    @NotNull
    private static final String EVENT_FEEDBACK_V2 = "feedbackV2";

    @NotNull
    private static final String EVENT_GOTO_SIMILAR = "gotoSimilar";

    @NotNull
    private static final String EVENT_ON_CLICK = "onClick";

    @NotNull
    private static final String EVENT_ON_P4P_REQUEST = "onP4PRequest";

    @NotNull
    private static final String EVENT_ON_TROI_REQUEST = "onTroiRequest";

    @NotNull
    private static final String EVENT_PRODUCT_DETAIL_CLICK = "productDetailClick";

    @NotNull
    private static final String EVENT_RECORD_CLICK = "recordClick";

    @NotNull
    private static final String EVENT_REFRESH_DATA = "business_card_refresh_data";

    @NotNull
    private static final String EVENT_REFRESH_WHEN_NEXT_PAGE_APPEAR = "refreshWhenNextPageAppear";

    @NotNull
    private static final String EVENT_REMOVE_ITEM_2_QUERY = "removeItem2Query";

    @NotNull
    private static final String EVENT_REMOVE_OVERLAY = "removeOverlay";

    @NotNull
    private static final String EVENT_SEARCH_CLICK = "searchClick";

    @NotNull
    private static final String EVENT_SHOW_CARD_MODAL = "showCardModal";

    @NotNull
    private static final String EVENT_SHOW_DSA = "showDsa";

    @NotNull
    private static final String EVENT_STORAGE_DATA = "storageData";

    @NotNull
    private static final String EVENT_TRIGGER_OVERLAY = "triggerOverlay";

    @NotNull
    private static final String EVENT_TYPE_ON_TAP = "onTap";

    @NotNull
    private static final String EVENT_UPDATE_FEEDBACK = "updateFeedback";

    @NotNull
    private static final String EVENT_UPDATE_JN_ATTR_AND_SEARCH = "updateJnAttrAndSearch";

    @NotNull
    private static final String KEY_ALL_PLATFORM_INFO = "allPlatformInfo";

    @NotNull
    private static final String KEY_APP_ID = "appId";

    @NotNull
    private static final String KEY_APP_SCENE = "appScene";

    @NotNull
    private static final String KEY_APP_VERSION = "appVersion";

    @NotNull
    private static final String KEY_BIZ_FROM = "bizFrom";

    @NotNull
    private static final String KEY_CARD_STATUS = "cardStatus";

    @NotNull
    private static final String KEY_CLICK_URL = "clickUrl";

    @NotNull
    private static final String KEY_DSA_DATA = "dsaData";

    @NotNull
    private static final String KEY_EVENTS = "events";

    @NotNull
    private static final String KEY_EVENT_NAME = "eventName";

    @NotNull
    private static final String KEY_EVENT_PARAMS = "eventParams";

    @NotNull
    private static final String KEY_EXT_INFO = "extInfo";

    @NotNull
    private static final String KEY_IMAGE_DATA = "imageData";

    @NotNull
    private static final String KEY_MODEL = "model";

    @NotNull
    private static final String KEY_P4P = "p4p";

    @NotNull
    private static final String KEY_SPM_C = "spmC";

    @NotNull
    private static final String KEY_SPM_D = "spmD";

    @NotNull
    private static final String KEY_STATUS = "status";

    @NotNull
    private static final String KEY_STORAGE = "storage";

    @NotNull
    private static final String KEY_TEMPLATE_NAME = "templateName";

    @NotNull
    private static final String KEY_TEMPLATE_TYPE = "templateType";

    @NotNull
    private static final String KEY_URL = "url";

    @NotNull
    private static final String KEY_WIDGET_ID = "widgetId";
    private static final int WISH_REMOVE_TRACK_ID = 2205;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: handleAddWishListPro$lambda-4, reason: not valid java name */
    public static final void m372handleAddWishListPro$lambda4(String str, AHEAeSearchDispatchEventHandler aHEAeSearchDispatchEventHandler, AHERuntimeContext aHERuntimeContext, BusinessResult businessResult) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2089225488")) {
            iSurgeon.surgeon$dispatch("-2089225488", new Object[]{str, aHEAeSearchDispatchEventHandler, aHERuntimeContext, businessResult});
            return;
        }
        i.f(str, "$productId");
        i.f(aHEAeSearchDispatchEventHandler, "this$0");
        i.f(aHERuntimeContext, "$runtimeContext");
        if (businessResult == null || !businessResult.isSuccessful()) {
            return;
        }
        com.aliexpress.android.aesearch.common.floor.product.e.b.a().b(str, true);
        new Handler(Looper.getMainLooper()).post(new b(aHEAeSearchDispatchEventHandler, aHERuntimeContext, i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: handleAddWishListPro$lambda-4$lambda-3, reason: not valid java name */
    public static final void m373handleAddWishListPro$lambda4$lambda3(AHEAeSearchDispatchEventHandler aHEAeSearchDispatchEventHandler, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-130459054")) {
            iSurgeon.surgeon$dispatch("-130459054", new Object[]{aHEAeSearchDispatchEventHandler, aHERuntimeContext});
            return;
        }
        i.f(aHEAeSearchDispatchEventHandler, "this$0");
        i.f(aHERuntimeContext, "$runtimeContext");
        aHEAeSearchDispatchEventHandler.rebuildContainer(aHERuntimeContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: handleAddWishListPro$lambda-6, reason: not valid java name */
    public static final void m374handleAddWishListPro$lambda6(String str, final AHEAeSearchDispatchEventHandler aHEAeSearchDispatchEventHandler, final AHERuntimeContext aHERuntimeContext, BusinessResult businessResult) {
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "930818162")) {
            iSurgeon.surgeon$dispatch("930818162", new Object[]{str, aHEAeSearchDispatchEventHandler, aHERuntimeContext, businessResult});
            return;
        }
        i.f(str, "$productId");
        i.f(aHEAeSearchDispatchEventHandler, "this$0");
        i.f(aHERuntimeContext, "$runtimeContext");
        if (businessResult == null || !businessResult.isSuccessful()) {
            return;
        }
        com.aliexpress.android.aesearch.common.floor.product.e.b.a().b(str, false);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.aliexpress.android.aesearch.common.ahe.handler.a
            @Override // java.lang.Runnable
            public final void run() {
                switch (i) {
                    case 0:
                        AHEAeSearchDispatchEventHandler.m375handleAddWishListPro$lambda6$lambda5((AHEAeSearchDispatchEventHandler) aHEAeSearchDispatchEventHandler, (AHERuntimeContext) aHERuntimeContext);
                        break;
                    default:
                        AEWVVideo.b.a((AEWVVideo) aHEAeSearchDispatchEventHandler, (String) aHERuntimeContext);
                        break;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: handleAddWishListPro$lambda-6$lambda-5, reason: not valid java name */
    public static final void m375handleAddWishListPro$lambda6$lambda5(AHEAeSearchDispatchEventHandler aHEAeSearchDispatchEventHandler, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2110558190")) {
            iSurgeon.surgeon$dispatch("-2110558190", new Object[]{aHEAeSearchDispatchEventHandler, aHERuntimeContext});
            return;
        }
        i.f(aHEAeSearchDispatchEventHandler, "this$0");
        i.f(aHERuntimeContext, "$runtimeContext");
        aHEAeSearchDispatchEventHandler.rebuildContainer(aHERuntimeContext);
    }

    public void handleAddPrivacyDialog(@NotNull JSONObject eventParams, @NotNull final AHERuntimeContext runtimeContext) {
        JSONArray jSONArray;
        p<JSONObject, l<? super Boolean, kotlin.l>, kotlin.l> pVarU;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1883188640")) {
            iSurgeon.surgeon$dispatch("-1883188640", new Object[]{this, eventParams, runtimeContext});
            return;
        }
        i.f(eventParams, "eventParams");
        i.f(runtimeContext, "runtimeContext");
        try {
            r0 r0VarA0 = runtimeContext.a0();
            final e eVar = r0VarA0 instanceof e ? (e) r0VarA0 : null;
            String strG = tg0.e.q().g();
            if (strG == null) {
                strG = InitSecurityBridge.BLANK_STRING;
            }
            eventParams.put(COUNTRY_KEY, strG);
            final String string = eventParams.getString(KEY_WIDGET_ID);
            if (string != null && (jSONArray = eventParams.getJSONArray(KEY_EVENTS)) != null) {
                IntRange intRangeE = h.e(0, jSONArray.size());
                final ArrayList arrayList = new ArrayList(s.m(intRangeE));
                d0 it = intRangeE.iterator();
                while (it.hasNext()) {
                    arrayList.add(jSONArray.getString(it.c()));
                }
                if (eVar != null && (pVarU = eVar.u()) != null) {
                    pVarU.invoke(eventParams, new l<Boolean, kotlin.l>() { // from class: com.aliexpress.android.aesearch.common.ahe.handler.AHEAeSearchDispatchEventHandler.handleAddPrivacyDialog.1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke(((Boolean) obj).booleanValue());
                            return kotlin.l.a;
                        }

                        public final void invoke(boolean z) {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "-1059808289")) {
                                iSurgeon2.surgeon$dispatch("-1059808289", new Object[]{this, Boolean.valueOf(z)});
                                return;
                            }
                            if (z) {
                                kv1.a<kotlin.l> aVarF = eVar.f();
                                if (aVarF != null) {
                                    aVarF.invoke();
                                }
                                if (arrayList.contains(AHEAeSearchDispatchEventHandler.EVENT_TYPE_ON_TAP)) {
                                    AHEWidgetNode aHEWidgetNodeQ = runtimeContext.Q();
                                    AHEWidgetNode aHEWidgetNodeQueryWidgetNodeByUserId = aHEWidgetNodeQ != null ? aHEWidgetNodeQ.queryWidgetNodeByUserId(string) : null;
                                    if (aHEWidgetNodeQueryWidgetNodeByUserId == null) {
                                        return;
                                    }
                                    aHEWidgetNodeQueryWidgetNodeByUserId.postEvent(new p4.c(18903999933159L));
                                }
                            }
                        }
                    });
                }
            }
        } catch (Exception unused) {
        }
    }

    public void handleAddWishListPro(@NotNull JSONObject eventParams, @NotNull final AHERuntimeContext runtimeContext) {
        IWishService serviceInstance;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "109238328")) {
            iSurgeon.surgeon$dispatch("109238328", new Object[]{this, eventParams, runtimeContext});
            return;
        }
        i.f(eventParams, "eventParams");
        i.f(runtimeContext, "runtimeContext");
        try {
            Boolean bool = eventParams.getBoolean("isAddWish");
            if (bool == null) {
                return;
            }
            boolean zBooleanValue = bool.booleanValue();
            final String string2 = eventParams.getString("productId");
            if (string2 != null) {
                if (string2.length() <= 0) {
                    string2 = null;
                }
                if (string2 == null || (serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IWishService.class)) == null) {
                    return;
                }
                if (!zBooleanValue) {
                    serviceInstance.delProductFromWishList(2205, string2, "search", new b61.b() { // from class: com.aliexpress.android.aesearch.common.ahe.handler.d
                        public final void onBusinessResult(BusinessResult businessResult) {
                            AHEAeSearchDispatchEventHandler.m374handleAddWishListPro$lambda6(string2, this, runtimeContext, businessResult);
                        }
                    });
                    return;
                }
                HashMap map = new HashMap();
                Set<Map.Entry> setEntrySet = eventParams.entrySet();
                i.e(setEntrySet, "eventParams.entries");
                for (Map.Entry entry : setEntrySet) {
                    Object key = entry.getKey();
                    i.e(key, "it.key");
                    Object value = entry.getValue();
                    if (value == null || (string = value.toString()) == null) {
                        string = InitSecurityBridge.BLANK_STRING;
                    }
                    map.put(key, string);
                }
                map.put(KEY_BIZ_FROM, "search");
                serviceInstance.addWishListWithGroupList(map, new b61.b() { // from class: com.aliexpress.android.aesearch.common.ahe.handler.c
                    public final void onBusinessResult(BusinessResult businessResult) {
                        AHEAeSearchDispatchEventHandler.m372handleAddWishListPro$lambda4(string2, this, runtimeContext, businessResult);
                    }
                });
            }
        } catch (Exception unused) {
        }
    }

    public void handleAppear(@NotNull JSONObject eventParams, @NotNull AHERuntimeContext runtimeContext) {
        l<JSONObject, kotlin.l> lVarA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1530266022")) {
            iSurgeon.surgeon$dispatch("1530266022", new Object[]{this, eventParams, runtimeContext});
            return;
        }
        i.f(eventParams, "eventParams");
        i.f(runtimeContext, "runtimeContext");
        r0 r0VarA0 = runtimeContext.a0();
        e eVar = r0VarA0 instanceof e ? (e) r0VarA0 : null;
        if (eVar == null || (lVarA = eVar.a()) == null) {
            return;
        }
        lVarA.invoke(eventParams);
    }

    public void handleCloseCardModal(@NotNull AHERuntimeContext runtimeContext) {
        kv1.a<kotlin.l> aVarC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1222936402")) {
            iSurgeon.surgeon$dispatch("1222936402", new Object[]{this, runtimeContext});
            return;
        }
        i.f(runtimeContext, "runtimeContext");
        r0 r0VarA0 = runtimeContext.a0();
        e eVar = r0VarA0 instanceof e ? (e) r0VarA0 : null;
        if (eVar == null || (aVarC = eVar.c()) == null) {
            return;
        }
        aVarC.invoke();
    }

    public void handleCommitTap(@NotNull JSONObject eventParams, @NotNull AHERuntimeContext runtimeContext) {
        l<JSONObject, kotlin.l> lVarD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1786800233")) {
            iSurgeon.surgeon$dispatch("1786800233", new Object[]{this, eventParams, runtimeContext});
            return;
        }
        i.f(eventParams, "eventParams");
        i.f(runtimeContext, "runtimeContext");
        r0 r0VarA0 = runtimeContext.a0();
        e eVar = r0VarA0 instanceof e ? (e) r0VarA0 : null;
        if (eVar == null || (lVarD = eVar.d()) == null) {
            return;
        }
        lVarD.invoke(eventParams);
    }

    public void handleDisappear(@NotNull JSONObject eventParams, @NotNull AHERuntimeContext runtimeContext) {
        l<JSONObject, kotlin.l> lVarE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-141271136")) {
            iSurgeon.surgeon$dispatch("-141271136", new Object[]{this, eventParams, runtimeContext});
            return;
        }
        i.f(eventParams, "eventParams");
        i.f(runtimeContext, "runtimeContext");
        r0 r0VarA0 = runtimeContext.a0();
        e eVar = r0VarA0 instanceof e ? (e) r0VarA0 : null;
        if (eVar == null || (lVarE = eVar.e()) == null) {
            return;
        }
        lVarE.invoke(eventParams);
    }

    public void handleEvent(@NotNull p4.c event, @Nullable Object[] args, @NotNull AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1609468705")) {
            iSurgeon.surgeon$dispatch("-1609468705", new Object[]{this, event, args, runtimeContext});
        }
        i.f(event, "event");
        i.f(runtimeContext, "runtimeContext");
        if (args == null || args.length == 0) {
            return;
        }
        Object obj = args[0];
        if (obj instanceof JSONObject) {
            i.d(obj, "null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
            JSONObject jSONObject = (JSONObject) obj;
            String string = jSONObject.getString("eventName");
            if (string == null) {
                return;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("eventParams");
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            switch (string.hashCode()) {
                case -1491173652:
                    if (string.equals(EVENT_COMMIT_TAP)) {
                        handleCommitTap(jSONObject2, runtimeContext);
                        break;
                    }
                    break;
                case -1411068523:
                    if (string.equals(EVENT_APPEAR)) {
                        handleAppear(jSONObject2, runtimeContext);
                        break;
                    }
                    break;
                case -1365375160:
                    if (string.equals(EVENT_PRODUCT_DETAIL_CLICK)) {
                        handleProductDetailClick(jSONObject2, runtimeContext);
                        break;
                    }
                    break;
                case -1351902487:
                    if (string.equals(EVENT_ON_CLICK)) {
                        handleOnClick(jSONObject2, runtimeContext);
                        break;
                    }
                    break;
                case -910312665:
                    if (string.equals(EVENT_ADD_WISH_LIST_PRO)) {
                        handleAddWishListPro(jSONObject2, runtimeContext);
                        break;
                    }
                    break;
                case -903132416:
                    if (string.equals(EVENT_SHOW_CARD_MODAL)) {
                        handleShowCardModal(jSONObject2, runtimeContext);
                        break;
                    }
                    break;
                case -877123720:
                    if (string.equals(EVENT_TRIGGER_OVERLAY)) {
                        handleTriggerOverlay(jSONObject2, runtimeContext);
                        break;
                    }
                    break;
                case -565331776:
                    if (string.equals(EVENT_SEARCH_CLICK)) {
                        handleSearchClick(jSONObject2, runtimeContext);
                        break;
                    }
                    break;
                case -536151774:
                    if (string.equals(EVENT_ON_P4P_REQUEST)) {
                        handleOnP4PRequest(runtimeContext);
                        break;
                    }
                    break;
                case -526061371:
                    if (string.equals(EVENT_STORAGE_DATA)) {
                        handleStorageData(jSONObject2, runtimeContext);
                        break;
                    }
                    break;
                case -428672200:
                    if (string.equals(EVENT_ON_TROI_REQUEST)) {
                        handleOnTroiRequest(runtimeContext);
                        break;
                    }
                    break;
                case -310106360:
                    if (string.equals(EVENT_GOTO_SIMILAR)) {
                        handleGotoSimilar(jSONObject2, runtimeContext);
                        break;
                    }
                    break;
                case -191501435:
                    if (string.equals(EVENT_FEEDBACK)) {
                        handleFeedback(jSONObject2, runtimeContext);
                        break;
                    }
                    break;
                case -177721437:
                    if (string.equals(EVENT_DISAPPEAR)) {
                        handleDisappear(jSONObject2, runtimeContext);
                        break;
                    }
                    break;
                case -106991003:
                    if (string.equals(EVENT_CLOSE_CARD_MODAL)) {
                        handleCloseCardModal(runtimeContext);
                        break;
                    }
                    break;
                case 104204076:
                    if (string.equals(EVENT_REMOVE_OVERLAY)) {
                        handleRemoveOverlay(jSONObject2, runtimeContext);
                        break;
                    }
                    break;
                case 618856556:
                    if (string.equals(EVENT_REFRESH_WHEN_NEXT_PAGE_APPEAR)) {
                        handleRefreshWhenNextPageAppear(jSONObject2, runtimeContext);
                        break;
                    }
                    break;
                case 650717409:
                    if (string.equals(EVENT_FEEDBACK_V2)) {
                        handleFeedbackV2(jSONObject2, runtimeContext);
                        break;
                    }
                    break;
                case 678670190:
                    if (string.equals(EVENT_UPDATE_FEEDBACK)) {
                        handleUpdateFeedback(jSONObject2, runtimeContext);
                        break;
                    }
                    break;
                case 1126550479:
                    if (string.equals(EVENT_ADD_PRIVACY_DIALOG)) {
                        handleAddPrivacyDialog(jSONObject2, runtimeContext);
                        break;
                    }
                    break;
                case 1291350967:
                    if (string.equals(EVENT_RECORD_CLICK)) {
                        handleRecordClick(jSONObject2, runtimeContext);
                        break;
                    }
                    break;
                case 1314011265:
                    string.equals(EVENT_UPDATE_JN_ATTR_AND_SEARCH);
                    break;
                case 1403275422:
                    if (string.equals(EVENT_REFRESH_DATA)) {
                        handleRefreshData(jSONObject2, runtimeContext);
                        break;
                    }
                    break;
                case 2058426413:
                    if (string.equals(EVENT_REMOVE_ITEM_2_QUERY)) {
                        handleRemoveItem2Query(jSONObject2, runtimeContext);
                        break;
                    }
                    break;
                case 2067264885:
                    if (string.equals(EVENT_SHOW_DSA)) {
                        handleShowDsa(jSONObject2, runtimeContext);
                        break;
                    }
                    break;
            }
        }
    }

    public void handleFeedback(@NotNull JSONObject eventParams, @NotNull AHERuntimeContext runtimeContext) {
        q<String, JSONObject, Integer, kotlin.l> qVarG;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "15783190")) {
            iSurgeon.surgeon$dispatch("15783190", new Object[]{this, eventParams, runtimeContext});
            return;
        }
        i.f(eventParams, "eventParams");
        i.f(runtimeContext, "runtimeContext");
        String string = eventParams.getString(KEY_APP_ID);
        JSONObject jSONObject = eventParams.getJSONObject(KEY_EXT_INFO);
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        jSONObject.put(KEY_APP_SCENE, "Android");
        jSONObject.put(KEY_APP_VERSION, String.valueOf(wa0.b.b()));
        r0 r0VarA0 = runtimeContext.a0();
        e eVar = r0VarA0 instanceof e ? (e) r0VarA0 : null;
        if (eVar == null || (qVarG = eVar.g()) == null) {
            return;
        }
        qVarG.invoke(string, jSONObject, 0);
    }

    public void handleFeedbackV2(@NotNull JSONObject eventParams, @NotNull AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1937840626")) {
            iSurgeon.surgeon$dispatch("1937840626", new Object[]{this, eventParams, runtimeContext});
        } else {
            i.f(eventParams, "eventParams");
            i.f(runtimeContext, "runtimeContext");
        }
    }

    public void handleGotoSimilar(@NotNull JSONObject eventParams, @NotNull AHERuntimeContext runtimeContext) {
        String string;
        p<String, JSONObject, kotlin.l> pVarI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1125485829")) {
            iSurgeon.surgeon$dispatch("1125485829", new Object[]{this, eventParams, runtimeContext});
            return;
        }
        i.f(eventParams, "eventParams");
        i.f(runtimeContext, "runtimeContext");
        JSONObject jSONObject = eventParams.getJSONObject(KEY_IMAGE_DATA);
        if (jSONObject == null || (string = eventParams.getString("url")) == null) {
            return;
        }
        if (string.length() <= 0) {
            string = null;
        }
        if (string == null) {
            return;
        }
        r0 r0VarA0 = runtimeContext.a0();
        e eVar = r0VarA0 instanceof e ? (e) r0VarA0 : null;
        if (eVar == null || (pVarI = eVar.i()) == null) {
            return;
        }
        pVarI.invoke(string, jSONObject);
    }

    public void handleOnClick(@NotNull JSONObject eventParams, @NotNull AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1485576550")) {
            iSurgeon.surgeon$dispatch("1485576550", new Object[]{this, eventParams, runtimeContext});
            return;
        }
        i.f(eventParams, "eventParams");
        i.f(runtimeContext, "runtimeContext");
        r0 r0VarA0 = runtimeContext.a0();
        e eVar = r0VarA0 instanceof e ? (e) r0VarA0 : null;
        if (eVar == null) {
            return;
        }
        JSONObject jSONObjectT = runtimeContext.t();
        JSONObject jSONObject = jSONObjectT != null ? jSONObjectT.getJSONObject("status") : null;
        if (jSONObject != null) {
            eventParams.put(KEY_CARD_STATUS, jSONObject);
        }
        String string = eventParams.getString(KEY_SPM_C);
        String string2 = eventParams.getString(KEY_SPM_D);
        if (string2 == null) {
            string2 = DEFAULT_SPM_D;
        }
        q<JSONObject, String, String, kotlin.l> qVarB = eVar.b();
        if (qVarB != null) {
            qVarB.invoke(eventParams, string, string2);
        }
    }

    public void handleOnP4PRequest(@NotNull AHERuntimeContext runtimeContext) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1627805429")) {
            iSurgeon.surgeon$dispatch("1627805429", new Object[]{this, runtimeContext});
            return;
        }
        i.f(runtimeContext, "runtimeContext");
        r0 r0VarA0 = runtimeContext.a0();
        String string = null;
        e eVar = r0VarA0 instanceof e ? (e) r0VarA0 : null;
        if (eVar == null) {
            return;
        }
        JSONObject jSONObjectT = runtimeContext.t();
        if (jSONObjectT != null && (jSONObject = jSONObjectT.getJSONObject(KEY_MODEL)) != null && (jSONObject2 = jSONObject.getJSONObject(KEY_P4P)) != null) {
            string = jSONObject2.getString(KEY_CLICK_URL);
        }
        l<String, kotlin.l> lVarK = eVar.k();
        if (lVarK != null) {
            lVarK.invoke(string);
        }
    }

    public void handleOnTroiRequest(@NotNull AHERuntimeContext runtimeContext) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1686458317")) {
            iSurgeon.surgeon$dispatch("-1686458317", new Object[]{this, runtimeContext});
            return;
        }
        i.f(runtimeContext, "runtimeContext");
        r0 r0VarA0 = runtimeContext.a0();
        String string = null;
        e eVar = r0VarA0 instanceof e ? (e) r0VarA0 : null;
        if (eVar == null) {
            return;
        }
        JSONObject jSONObjectT = runtimeContext.t();
        if (jSONObjectT != null && (jSONObject = jSONObjectT.getJSONObject(KEY_MODEL)) != null && (jSONObject2 = jSONObject.getJSONObject(KEY_ALL_PLATFORM_INFO)) != null) {
            string = jSONObject2.getString(KEY_CLICK_URL);
        }
        l<String, kotlin.l> lVarT = eVar.t();
        if (lVarT != null) {
            lVarT.invoke(string);
        }
    }

    public void handleProductDetailClick(@NotNull JSONObject eventParams, @NotNull AHERuntimeContext runtimeContext) {
        l<JSONObject, kotlin.l> lVarL;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1212285735")) {
            iSurgeon.surgeon$dispatch("-1212285735", new Object[]{this, eventParams, runtimeContext});
            return;
        }
        i.f(eventParams, "eventParams");
        i.f(runtimeContext, "runtimeContext");
        r0 r0VarA0 = runtimeContext.a0();
        e eVar = r0VarA0 instanceof e ? (e) r0VarA0 : null;
        if (eVar == null || (lVarL = eVar.l()) == null) {
            return;
        }
        lVarL.invoke(eventParams);
    }

    public void handleRecordClick(@NotNull JSONObject eventParams, @NotNull AHERuntimeContext runtimeContext) {
        l<JSONObject, kotlin.l> lVarM;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1414876108")) {
            iSurgeon.surgeon$dispatch("-1414876108", new Object[]{this, eventParams, runtimeContext});
            return;
        }
        i.f(eventParams, "eventParams");
        i.f(runtimeContext, "runtimeContext");
        r0 r0VarA0 = runtimeContext.a0();
        e eVar = r0VarA0 instanceof e ? (e) r0VarA0 : null;
        if (eVar == null || (lVarM = eVar.m()) == null) {
            return;
        }
        lVarM.invoke(eventParams);
    }

    public void handleRefreshData(@NotNull JSONObject eventParams, @NotNull AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-583475550")) {
            iSurgeon.surgeon$dispatch("-583475550", new Object[]{this, eventParams, runtimeContext});
            return;
        }
        i.f(eventParams, "eventParams");
        i.f(runtimeContext, "runtimeContext");
        JSONObject jSONObjectT = runtimeContext.t();
        if (jSONObjectT == null) {
            return;
        }
        JSONObject jSONObject = eventParams.getJSONObject("storage");
        if (jSONObject != null) {
            JSONObject jSONObject2 = jSONObjectT.getJSONObject("storage");
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            Set<Map.Entry> setEntrySet = jSONObject.entrySet();
            i.e(setEntrySet, "storage.entries");
            for (Map.Entry entry : setEntrySet) {
                jSONObject2.put(entry.getKey(), entry.getValue());
            }
            jSONObjectT.put("storage", jSONObject2);
        }
        Set<Map.Entry> setEntrySet2 = eventParams.entrySet();
        i.e(setEntrySet2, "eventParams.entries");
        for (Map.Entry entry2 : setEntrySet2) {
            jSONObjectT.put(entry2.getKey(), entry2.getValue());
        }
        rebuildContainer(runtimeContext);
    }

    public void handleRefreshWhenNextPageAppear(@NotNull JSONObject eventParams, @NotNull AHERuntimeContext runtimeContext) {
        l<String, kotlin.l> lVarN;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "413908457")) {
            iSurgeon.surgeon$dispatch("413908457", new Object[]{this, eventParams, runtimeContext});
            return;
        }
        i.f(eventParams, "eventParams");
        i.f(runtimeContext, "runtimeContext");
        String string = eventParams.getString("url");
        if (string == null || w.E(string)) {
            string = null;
        }
        r0 r0VarA0 = runtimeContext.a0();
        e eVar = r0VarA0 instanceof e ? (e) r0VarA0 : null;
        if (eVar == null || (lVarN = eVar.n()) == null) {
            return;
        }
        lVarN.invoke(string);
    }

    public void handleRemoveItem2Query(@NotNull JSONObject eventParams, @NotNull AHERuntimeContext runtimeContext) {
        kv1.a<kotlin.l> aVarO;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1964921790")) {
            iSurgeon.surgeon$dispatch("1964921790", new Object[]{this, eventParams, runtimeContext});
            return;
        }
        i.f(eventParams, "eventParams");
        i.f(runtimeContext, "runtimeContext");
        r0 r0VarA0 = runtimeContext.a0();
        e eVar = r0VarA0 instanceof e ? (e) r0VarA0 : null;
        if (eVar == null || (aVarO = eVar.o()) == null) {
            return;
        }
        aVarO.invoke();
    }

    public void handleRemoveOverlay(@NotNull JSONObject eventParams, @NotNull AHERuntimeContext runtimeContext) {
        kv1.a<kotlin.l> aVarP;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2022197847")) {
            iSurgeon.surgeon$dispatch("-2022197847", new Object[]{this, eventParams, runtimeContext});
            return;
        }
        i.f(eventParams, "eventParams");
        i.f(runtimeContext, "runtimeContext");
        r0 r0VarA0 = runtimeContext.a0();
        e eVar = r0VarA0 instanceof e ? (e) r0VarA0 : null;
        if (eVar == null || (aVarP = eVar.p()) == null) {
            return;
        }
        aVarP.invoke();
    }

    public void handleSearchClick(@NotNull JSONObject eventParams, @NotNull AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1230197437")) {
            iSurgeon.surgeon$dispatch("1230197437", new Object[]{this, eventParams, runtimeContext});
            return;
        }
        i.f(eventParams, "eventParams");
        i.f(runtimeContext, "runtimeContext");
        r0 r0VarA0 = runtimeContext.a0();
        e eVar = r0VarA0 instanceof e ? (e) r0VarA0 : null;
        if (eVar == null) {
            return;
        }
        l<JSONObject, kotlin.l> lVarQ = eVar.q();
        if (lVarQ != null) {
            lVarQ.invoke(eventParams);
        }
        JSONObject jSONObject = eventParams.getJSONObject(KEY_P4P);
        String string = jSONObject != null ? jSONObject.getString(KEY_CLICK_URL) : null;
        l<String, kotlin.l> lVarJ = eVar.j();
        if (lVarJ != null) {
            lVarJ.invoke(string);
        }
    }

    public void handleShowCardModal(@NotNull JSONObject eventParams, @NotNull AHERuntimeContext runtimeContext) {
        p<String, String, kotlin.l> pVarR;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-949999747")) {
            iSurgeon.surgeon$dispatch("-949999747", new Object[]{this, eventParams, runtimeContext});
            return;
        }
        i.f(eventParams, "eventParams");
        i.f(runtimeContext, "runtimeContext");
        String string = eventParams.getString(KEY_TEMPLATE_NAME);
        if (string == null) {
            return;
        }
        String string2 = eventParams.getString(KEY_TEMPLATE_TYPE);
        if (string2 == null) {
            string2 = InitSecurityBridge.BLANK_STRING;
        }
        r0 r0VarA0 = runtimeContext.a0();
        e eVar = r0VarA0 instanceof e ? (e) r0VarA0 : null;
        if (eVar == null || (pVarR = eVar.r()) == null) {
            return;
        }
        pVarR.invoke(string, string2);
    }

    public void handleShowDsa(@NotNull JSONObject eventParams, @NotNull AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1708960270")) {
            iSurgeon.surgeon$dispatch("-1708960270", new Object[]{this, eventParams, runtimeContext});
            return;
        }
        i.f(eventParams, "eventParams");
        i.f(runtimeContext, "runtimeContext");
        try {
            Context contextQ = runtimeContext.q();
            if (contextQ == null) {
                return;
            }
            Intent intent = new Intent();
            intent.setClassName(contextQ, DSA_POPUP_ACTIVITY_CLASS);
            intent.putExtra(KEY_DSA_DATA, eventParams.toJSONString());
            contextQ.startActivity(intent);
        } catch (Exception unused) {
        }
    }

    public void handleStorageData(@NotNull JSONObject eventParams, @NotNull AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-776163774")) {
            iSurgeon.surgeon$dispatch("-776163774", new Object[]{this, eventParams, runtimeContext});
            return;
        }
        i.f(eventParams, "eventParams");
        i.f(runtimeContext, "runtimeContext");
        JSONObject jSONObjectT = runtimeContext.t();
        if (jSONObjectT == null) {
            return;
        }
        JSONObject jSONObject = jSONObjectT.getJSONObject("storage");
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        Set<Map.Entry> setEntrySet = eventParams.entrySet();
        i.e(setEntrySet, "eventParams.entries");
        for (Map.Entry entry : setEntrySet) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        jSONObjectT.put("storage", jSONObject);
    }

    public void handleTriggerOverlay(@NotNull JSONObject eventParams, @NotNull AHERuntimeContext runtimeContext) {
        l<JSONObject, kotlin.l> lVarS;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1736305161")) {
            iSurgeon.surgeon$dispatch("1736305161", new Object[]{this, eventParams, runtimeContext});
            return;
        }
        i.f(eventParams, "eventParams");
        i.f(runtimeContext, "runtimeContext");
        r0 r0VarA0 = runtimeContext.a0();
        e eVar = r0VarA0 instanceof e ? (e) r0VarA0 : null;
        if (eVar == null || (lVarS = eVar.s()) == null) {
            return;
        }
        lVarS.invoke(eventParams);
    }

    public void handleUpdateFeedback(@NotNull JSONObject eventParams, @NotNull AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "732506879")) {
            iSurgeon.surgeon$dispatch("732506879", new Object[]{this, eventParams, runtimeContext});
        } else {
            i.f(eventParams, "eventParams");
            i.f(runtimeContext, "runtimeContext");
        }
    }

    public final void rebuildContainer(@NotNull AHERuntimeContext runtimeContext) {
        AHEngine aHEngineE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1869260359")) {
            iSurgeon.surgeon$dispatch("-1869260359", new Object[]{this, runtimeContext});
            return;
        }
        i.f(runtimeContext, "runtimeContext");
        JSONObject jSONObjectT = runtimeContext.t();
        JSONObject jSONObject = jSONObjectT != null ? jSONObjectT.getJSONObject("status") : null;
        if (jSONObject != null) {
            jSONObject.put("wishList", com.aliexpress.android.aesearch.common.floor.product.e.b.a().a());
        }
        AHEWidgetNode aHEWidgetNodeB0 = runtimeContext.b0();
        AHEWidgetNode aHEWidgetNodeQueryRootWidgetNode = aHEWidgetNodeB0 != null ? aHEWidgetNodeB0.queryRootWidgetNode() : null;
        if (aHEWidgetNodeQueryRootWidgetNode == null) {
            return;
        }
        AHEWidgetRefreshOption aHEWidgetRefreshOptionA = new AHEWidgetRefreshOption.a().c().b().a();
        g gVarV = runtimeContext.v();
        if (gVarV == null || (aHEngineE = gVarV.e()) == null) {
            return;
        }
        aHEngineE.Q(aHEWidgetNodeQueryRootWidgetNode, aHEWidgetRefreshOptionA);
    }
}
