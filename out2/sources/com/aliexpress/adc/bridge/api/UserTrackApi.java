package com.aliexpress.adc.bridge.api;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.adc.bridge.AdcApi;
import com.aliexpress.adc.bridge.error.ADCErrorType;
import com.aliexpress.adc.bridge.handlers.AbstractBridgeHandler;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.utils.d;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import ir.c;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.h0;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rr.a;
import rr.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 %2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0013\u001a\u00020\u00122\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0015\u001a\u00020\u00122\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0015\u0010\u0014J!\u0010\u0016\u001a\u00020\u00122\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0016\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0017\u0010\u0014J!\u0010\u0018\u001a\u00020\u00122\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0018\u0010\u0014J!\u0010\u0019\u001a\u00020\u00122\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0019\u0010\u0014J!\u0010\u001a\u001a\u00020\u00122\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u001a\u0010\u0014J!\u0010\u001b\u001a\u00020\u00122\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u001b\u0010\u0014J\u001f\u0010\u001c\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u001c\u0010\u0014J\u001f\u0010\u001d\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u001d\u0010\u0014J\u001f\u0010\u001e\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u001e\u0010\u0014J\u001f\u0010\u001f\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u001f\u0010\u0014J\u001f\u0010 \u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b \u0010\u0014J!\u0010!\u001a\u00020\u00122\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b!\u0010\u0014R\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/aliexpress/adc/bridge/api/UserTrackApi;", "Lcom/aliexpress/adc/bridge/handlers/AbstractBridgeHandler;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "useRefactored", "()Z", "Lcom/alibaba/fastjson/JSONObject;", "obj", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "getMap", "(Lcom/alibaba/fastjson/JSONObject;)Ljava/util/Map;", "pageUtParam", "getUtParamsJSON", "(Lcom/alibaba/fastjson/JSONObject;)Ljava/lang/String;", "Lcom/aliexpress/adc/bridge/handlers/b$a;", "callback", "Lkotlin/l;", UserTrackApi.CLICK, "(Lcom/alibaba/fastjson/JSONObject;Lcom/aliexpress/adc/bridge/handlers/b$a;)V", "enter", UserTrackApi.PAGE_LEAVE, UserTrackApi.EXPOSE, UserTrackApi.CUSTOM_ADVANCE, UserTrackApi.UPDATE_NEXT_PROP, UserTrackApi.PAGE_APPEAR, "pageDisAppear", UserTrackApi.UPDATE_NEXT_PAGE_UT_PARAM, "updateNextPageUtparamDeprecate", UserTrackApi.UPDATE_PAGE_UT_PARAM, "updatePageUtparamDeprecate", UserTrackApi.SKIP_PAGE, "customAdvance", "Lrr/a;", UserTrackApi.NAME, "Lrr/a;", "Companion", "a", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUserTrackApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserTrackApi.kt\ncom/aliexpress/adc/bridge/api/UserTrackApi\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,534:1\n1#2:535\n*E\n"})
public final class UserTrackApi extends AbstractBridgeHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    private static final String CLICK = "click";

    @NotNull
    private static final String CUSTOM_ADVANCE = "custom";

    @NotNull
    private static final String CUSTOM_OTHER = "other";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    private static final String ENTER = "pageEnter";

    @NotNull
    private static final String EXPOSE = "expose";

    @NotNull
    public static final String NAME = "userTrack";

    @NotNull
    private static final String PAGE_APPEAR = "pageAppear";

    @NotNull
    private static final String PAGE_DISAPPEAR = "pageDisappear";

    @NotNull
    private static final String PAGE_LEAVE = "pageLeave";

    @NotNull
    private static final String SKIP_PAGE = "skipPage";

    @NotNull
    private static final String UPDATE_NEXT_PAGE_UT_PARAM = "updateNextPageUtparam";

    @NotNull
    private static final String UPDATE_NEXT_PAGE_UT_PARAM_DEPRECATED = "updateNextPageUtParam";

    @NotNull
    private static final String UPDATE_NEXT_PROP = "updateNextProp";

    @NotNull
    private static final String UPDATE_PAGE_UT_PARAM = "updatePageUtparam";

    @NotNull
    private static final String UPDATE_PAGE_UT_PARAM_DEPRECATED = "updatePageUtParam";

    @Nullable
    private a userTrack = c.a().r();

    /* JADX INFO: renamed from: com.aliexpress.adc.bridge.api.UserTrackApi$a, reason: from kotlin metadata */
    @SourceDebugExtension({"SMAP\nUserTrackApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserTrackApi.kt\ncom/aliexpress/adc/bridge/api/UserTrackApi$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,534:1\n1#2:535\n*E\n"})
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final Map<String, String> a(JSONObject jSONObject, Map<String, String> map) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-440632486")) {
                return (Map) iSurgeon.surgeon$dispatch("-440632486", new Object[]{this, jSONObject, map});
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (map != null) {
                try {
                    linkedHashMap.putAll(map);
                } catch (Throwable th) {
                    obj = Result.constructor-impl(g.a(th));
                }
            }
            if (jSONObject != null) {
                for (String str : jSONObject.keySet()) {
                    if (!"pageId".equals(str)) {
                        i.e(str, "key");
                        String string = jSONObject.getString(str);
                        if (string == null) {
                            string = InitSecurityBridge.BLANK_STRING;
                        }
                        linkedHashMap.put(str, string);
                    }
                }
            }
            obj = Result.constructor-impl(l.a);
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                d.k(th2);
            }
            return linkedHashMap;
        }

        public final boolean b(a aVar, jq.c cVar, Context context, JSONObject jSONObject) {
            String string;
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1015563988")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1015563988", new Object[]{this, aVar, cVar, context, jSONObject})).booleanValue();
            }
            Map<String, String> mapA = null;
            String string2 = jSONObject != null ? jSONObject.getString("comName") : null;
            if (string2 == null || string2.length() == 0) {
                return false;
            }
            if (jSONObject != null) {
                try {
                    string = jSONObject.getString("pageName");
                } catch (Throwable th) {
                    obj = Result.constructor-impl(g.a(th));
                }
            } else {
                string = null;
            }
            JSONObject jSONObject2 = jSONObject != null ? jSONObject.getJSONObject("params") : null;
            if (cVar != null && context != null) {
                mapA = aVar.a(cVar, context);
            }
            aVar.m(string, string2, UserTrackApi.INSTANCE.a(jSONObject2, mapA));
            obj = Result.constructor-impl(l.a);
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                d.k(th2);
            }
            return true;
        }

        public final void c(a aVar, jq.c cVar, Context context, JSONObject jSONObject) {
            JSONObject jSONObject2;
            String str;
            int i;
            String str2;
            String str3;
            String str4;
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1272285176")) {
                iSurgeon.surgeon$dispatch("-1272285176", new Object[]{this, aVar, cVar, context, jSONObject});
                return;
            }
            if (jSONObject != null) {
                try {
                    String string = jSONObject.getString("pageName");
                    int intValue = jSONObject.getIntValue("eventId");
                    String string2 = jSONObject.getString("arg1");
                    String string3 = jSONObject.getString("arg2");
                    String string4 = jSONObject.getString("arg3");
                    jSONObject2 = jSONObject.getJSONObject("params");
                    str = string;
                    i = intValue;
                    str2 = string4;
                    str3 = string3;
                    str4 = string2;
                } catch (Throwable th) {
                    obj = Result.constructor-impl(g.a(th));
                }
            } else {
                jSONObject2 = null;
                str = null;
                str4 = null;
                str3 = null;
                str2 = null;
                i = -1;
            }
            aVar.d(str, i <= 0 ? SecExceptionCode.SEC_ERROR_LBSRISK_INVALID_PARAM : i, str4, str3, str2, UserTrackApi.INSTANCE.a(jSONObject2, aVar.a(cVar, context)));
            obj = Result.constructor-impl(l.a);
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                d.k(th2);
            }
        }

        public final void d(a aVar, jq.c cVar, Context context, JSONObject jSONObject) {
            Object obj;
            boolean zBooleanValue = false;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "253428295")) {
                iSurgeon.surgeon$dispatch("253428295", new Object[]{this, aVar, cVar, context, jSONObject});
                return;
            }
            if (jSONObject != null) {
                try {
                    String string = jSONObject.getString("pageName");
                    String string2 = jSONObject.getString("spmUrl");
                    JSONObject jSONObject2 = jSONObject.getJSONObject("params");
                    Boolean bool = jSONObject.getBoolean("formUT2Adapter");
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    }
                    b bVar = new b(string, string2, UserTrackApi.INSTANCE.a(jSONObject2, null));
                    bVar.d = zBooleanValue;
                    bVar.e = jSONObject;
                    cVar.j().g(bVar);
                } catch (Throwable th) {
                    obj = Result.constructor-impl(g.a(th));
                }
            }
            aVar.f(context, cVar, jSONObject);
            obj = Result.constructor-impl(l.a);
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                d.k(th2);
            }
        }

        public final void e(@Nullable as.g gVar, @Nullable JSONObject jSONObject) {
            as.c pageView;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "668773376")) {
                iSurgeon.surgeon$dispatch("668773376", new Object[]{this, gVar, jSONObject});
                return;
            }
            a aVarR = c.a().r();
            if (aVarR == null) {
                return;
            }
            jq.c cVarA = (gVar == null || (pageView = gVar.getPageView()) == null) ? null : pageView.a();
            b(aVarR, cVarA, cVarA != null ? cVarA.getContext() : null, jSONObject);
        }

        public final void f(@Nullable as.g gVar, @Nullable JSONObject jSONObject) {
            Context context;
            as.c pageView;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1662545098")) {
                iSurgeon.surgeon$dispatch("-1662545098", new Object[]{this, gVar, jSONObject});
                return;
            }
            a aVarR = c.a().r();
            if (aVarR == null) {
                return;
            }
            jq.c cVarA = (gVar == null || (pageView = gVar.getPageView()) == null) ? null : pageView.a();
            if (cVarA == null || (context = cVarA.getContext()) == null) {
                return;
            }
            c(aVarR, cVarA, context, jSONObject);
        }

        public final void g(@Nullable as.g gVar, @Nullable JSONObject jSONObject) {
            as.c pageView;
            jq.c cVarA;
            Context context;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "376243935")) {
                iSurgeon.surgeon$dispatch("376243935", new Object[]{this, gVar, jSONObject});
                return;
            }
            a aVarR = c.a().r();
            if (aVarR == null || gVar == null || (pageView = gVar.getPageView()) == null || (cVarA = pageView.a()) == null || (context = cVarA.getContext()) == null) {
                return;
            }
            d(aVarR, cVarA, context, jSONObject);
        }
    }

    private final Map<String, String> getMap(JSONObject obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1303687235")) {
            return (Map) iSurgeon.surgeon$dispatch("-1303687235", new Object[]{this, obj});
        }
        HashMap map = new HashMap();
        if (obj == null) {
            return null;
        }
        for (String str : obj.keySet()) {
            i.e(str, "key");
            String string = obj.getString(str);
            if (string == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            map.put(str, string);
        }
        return map;
    }

    private final String getUtParamsJSON(JSONObject pageUtParam) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1916995223")) {
            return (String) iSurgeon.surgeon$dispatch("-1916995223", new Object[]{this, pageUtParam});
        }
        try {
            String string = pageUtParam.getString("utParamJson");
            return TextUtils.isEmpty(string) ? pageUtParam.toJSONString() : string;
        } catch (Throwable th) {
            Throwable thA = s6.a.a(th);
            if (thA == null) {
                return InitSecurityBridge.BLANK_STRING;
            }
            d.k(thA);
            return InitSecurityBridge.BLANK_STRING;
        }
    }

    private final boolean useRefactored() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1132155192") ? ((Boolean) iSurgeon.surgeon$dispatch("1132155192", new Object[]{this})).booleanValue() : AdcConfigManager.a.e("enable_temp_refactored_user_track", true);
    }

    @AdcApi(mainThread = false, name = CLICK)
    public final void click(@Nullable JSONObject obj, @NotNull com.aliexpress.adc.bridge.handlers.b.a callback) {
        JSONObject jSONObject;
        String string;
        String string2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1390656845")) {
            iSurgeon.surgeon$dispatch("-1390656845", new Object[]{this, obj, callback});
            return;
        }
        i.f(callback, "callback");
        Context context = getAppController().getContext();
        if (this.userTrack == null || context == null) {
            callback.a(ADCErrorType.REFERENCE_ERROR, "userTracker is null");
            return;
        }
        if (useRefactored()) {
            Companion companion = INSTANCE;
            a aVar = this.userTrack;
            if (aVar == null) {
                return;
            }
            if (!companion.b(aVar, getAppController(), context, obj)) {
                callback.a(ADCErrorType.REFERENCE_ERROR, "comName is null");
                return;
            }
        } else {
            if (obj != null) {
                string = obj.getString("pageName");
                string2 = obj.getString("comName");
                jSONObject = obj.getJSONObject("params");
            } else {
                jSONObject = null;
                string = null;
                string2 = null;
            }
            if (TextUtils.isEmpty(string2)) {
                callback.a(ADCErrorType.REFERENCE_ERROR, "comName is null");
                return;
            }
            a aVar2 = this.userTrack;
            Map<String, String> mapA = INSTANCE.a(jSONObject, aVar2 != null ? aVar2.a(getAppController(), context) : null);
            a aVar3 = this.userTrack;
            if (aVar3 != null) {
                aVar3.m(string, string2, mapA);
            }
        }
        callback.onSuccess(null);
    }

    @AdcApi(mainThread = false, name = "other")
    public final void custom(@Nullable JSONObject obj, @NotNull com.aliexpress.adc.bridge.handlers.b.a callback) {
        JSONObject jSONObject;
        String string;
        String string2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "922504714")) {
            iSurgeon.surgeon$dispatch("922504714", new Object[]{this, obj, callback});
            return;
        }
        i.f(callback, "callback");
        Context context = getAppController().getContext();
        if (this.userTrack == null || context == null) {
            callback.a(ADCErrorType.REFERENCE_ERROR, "userTracker is null");
            return;
        }
        if (obj != null) {
            string = obj.getString("pageName");
            string2 = obj.getString("arg1");
            jSONObject = obj.getJSONObject("params");
        } else {
            jSONObject = null;
            string = null;
            string2 = null;
        }
        Map<String, String> mapA = INSTANCE.a(jSONObject, null);
        a aVar = this.userTrack;
        if (aVar != null) {
            aVar.l(string, string2, mapA);
        }
        callback.onSuccess(null);
    }

    @AdcApi(mainThread = false, name = CUSTOM_ADVANCE)
    public final void customAdvance(@Nullable JSONObject obj, @NotNull com.aliexpress.adc.bridge.handlers.b.a callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-596987140")) {
            iSurgeon.surgeon$dispatch("-596987140", new Object[]{this, obj, callback});
            return;
        }
        i.f(callback, "callback");
        if (obj != null) {
            String string = obj.getString("pageName");
            int intValue = obj.getIntValue("eventId");
            String string2 = obj.getString("arg1");
            String string3 = obj.getString("arg2");
            String string4 = obj.getString("arg3");
            Map<String, String> map = getMap(obj.getJSONObject("params"));
            a aVar = this.userTrack;
            if (intValue > 0 && aVar != null) {
                aVar.d(string, intValue, string2, string3, string4, map);
                callback.onSuccess(null);
                return;
            }
        }
        callback.a(ADCErrorType.REFERENCE_ERROR, "eventId is null");
    }

    @AdcApi(mainThread = false, name = ENTER)
    public final void enter(@Nullable JSONObject obj, @NotNull com.aliexpress.adc.bridge.handlers.b.a callback) {
        Object obj2;
        l lVar;
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1358990333")) {
            iSurgeon.surgeon$dispatch("-1358990333", new Object[]{this, obj, callback});
            return;
        }
        i.f(callback, "callback");
        Context context = getAppController().getContext();
        if (this.userTrack == null || context == null) {
            callback.a(ADCErrorType.REFERENCE_ERROR, "userTracker is null");
            return;
        }
        if (useRefactored()) {
            Companion companion = INSTANCE;
            a aVar = this.userTrack;
            if (aVar == null) {
                return;
            } else {
                companion.d(aVar, getAppController(), context, obj);
            }
        } else {
            if (obj != null) {
                try {
                    String string = obj.getString("pageName");
                    String string2 = obj.getString("spmUrl");
                    JSONObject jSONObject = obj.getJSONObject("params");
                    Boolean bool = obj.getBoolean("formUT2Adapter");
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    }
                    b bVar = new b(string, string2, INSTANCE.a(jSONObject, null));
                    bVar.d = zBooleanValue;
                    bVar.e = obj;
                    getAppController().j().g(bVar);
                } catch (Throwable th) {
                    obj2 = Result.constructor-impl(g.a(th));
                }
            }
            a aVar2 = this.userTrack;
            if (aVar2 != null) {
                aVar2.f(context, getAppController(), obj);
                lVar = l.a;
            } else {
                lVar = null;
            }
            obj2 = Result.constructor-impl(lVar);
            Throwable th2 = Result.exceptionOrNull-impl(obj2);
            if (th2 != null) {
                d.k(th2);
            }
        }
        callback.onSuccess(null);
    }

    @AdcApi(mainThread = false, name = EXPOSE)
    public final void expose(@NotNull JSONObject obj, @NotNull com.aliexpress.adc.bridge.handlers.b.a callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1679863645")) {
            iSurgeon.surgeon$dispatch("1679863645", new Object[]{this, obj, callback});
            return;
        }
        i.f(obj, "obj");
        i.f(callback, "callback");
        Context context = getAppController().getContext();
        if (context == null) {
            callback.a(ADCErrorType.REFERENCE_ERROR, "context is null");
            return;
        }
        if (useRefactored()) {
            Companion companion = INSTANCE;
            a aVar = this.userTrack;
            if (aVar == null) {
                return;
            } else {
                companion.c(aVar, getAppController(), context, obj);
            }
        } else {
            a aVar2 = this.userTrack;
            if (aVar2 == null) {
                return;
            }
            String string = obj.getString("pageName");
            int intValue = obj.getIntValue("eventId");
            aVar2.d(string, intValue <= 0 ? SecExceptionCode.SEC_ERROR_LBSRISK_INVALID_PARAM : intValue, obj.getString("arg1"), obj.getString("arg2"), obj.getString("arg3"), INSTANCE.a(obj.getJSONObject("params"), aVar2.a(getAppController(), context)));
        }
        callback.onSuccess(null);
    }

    @AdcApi(mainThread = false, name = PAGE_APPEAR)
    public final void pageAppear(@Nullable JSONObject obj, @NotNull com.aliexpress.adc.bridge.handlers.b.a callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2060604701")) {
            iSurgeon.surgeon$dispatch("2060604701", new Object[]{this, obj, callback});
            return;
        }
        i.f(callback, "callback");
        Context context = getAppController().getContext();
        a aVar = this.userTrack;
        if (aVar == null || context == null) {
            callback.a(ADCErrorType.REFERENCE_ERROR, "userTracker is null");
        } else {
            aVar.e(context);
            callback.onSuccess(null);
        }
    }

    @AdcApi(mainThread = false, name = PAGE_DISAPPEAR)
    public final void pageDisAppear(@Nullable JSONObject obj, @NotNull com.aliexpress.adc.bridge.handlers.b.a callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1792352799")) {
            iSurgeon.surgeon$dispatch("1792352799", new Object[]{this, obj, callback});
            return;
        }
        i.f(callback, "callback");
        Context context = getAppController().getContext();
        a aVar = this.userTrack;
        if (aVar == null || context == null) {
            callback.a(ADCErrorType.REFERENCE_ERROR, "userTracker is null");
            return;
        }
        if (aVar != null) {
            aVar.k(context);
        }
        callback.onSuccess(null);
    }

    @AdcApi(mainThread = false, name = PAGE_LEAVE)
    public final void pageLeave(@Nullable JSONObject obj, @NotNull com.aliexpress.adc.bridge.handlers.b.a callback) {
        Object obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-240876013")) {
            iSurgeon.surgeon$dispatch("-240876013", new Object[]{this, obj, callback});
            return;
        }
        i.f(callback, "callback");
        Context context = getAppController().getContext();
        if (this.userTrack == null || context == null) {
            callback.a(ADCErrorType.REFERENCE_ERROR, "userTracker is null");
            return;
        }
        if (obj != null) {
            try {
                String string = obj.getString("currentPageSpmCnt");
                if (TextUtils.isEmpty(string)) {
                    callback.a(ADCErrorType.REFERENCE_ERROR, "userTracker is null");
                    return;
                }
                Map<String, String> mapB = h0.b(new Pair("spm-url", string));
                a aVar = this.userTrack;
                if (aVar != null) {
                    aVar.g(mapB);
                }
                a aVar2 = this.userTrack;
                if (aVar2 != null) {
                    aVar2.k(context);
                }
                JSONObject jSONObject = obj.getJSONObject("nextPageParams");
                if (jSONObject != null) {
                    getAppController().j().g(new b(jSONObject.getString("pageName"), jSONObject.getString("spmUrl"), INSTANCE.a(jSONObject.getJSONObject("params"), null)));
                }
                a aVar3 = this.userTrack;
                if (aVar3 != null) {
                    aVar3.f(context, getAppController(), jSONObject);
                }
                callback.onSuccess(null);
            } catch (Throwable th) {
                obj2 = Result.constructor-impl(g.a(th));
            }
        }
        obj2 = Result.constructor-impl(l.a);
        Throwable th2 = Result.exceptionOrNull-impl(obj2);
        if (th2 != null) {
            d.k(th2);
        }
    }

    @AdcApi(mainThread = false, name = SKIP_PAGE)
    public final void skipPage(@NotNull JSONObject pageUtParam, @NotNull com.aliexpress.adc.bridge.handlers.b.a callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-263329657")) {
            iSurgeon.surgeon$dispatch("-263329657", new Object[]{this, pageUtParam, callback});
            return;
        }
        i.f(pageUtParam, "pageUtParam");
        i.f(callback, "callback");
        Context context = getAppController().getContext();
        a aVar = this.userTrack;
        if (aVar == null || context == null) {
            callback.a(ADCErrorType.REFERENCE_ERROR, "userTracker is null");
        } else {
            aVar.n(context);
            callback.onSuccess(null);
        }
    }

    @AdcApi(mainThread = false, name = UPDATE_NEXT_PAGE_UT_PARAM)
    public final void updateNextPageUtparam(@NotNull JSONObject pageUtParam, @NotNull com.aliexpress.adc.bridge.handlers.b.a callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1583751918")) {
            iSurgeon.surgeon$dispatch("1583751918", new Object[]{this, pageUtParam, callback});
            return;
        }
        i.f(pageUtParam, "pageUtParam");
        i.f(callback, "callback");
        Context context = getAppController().getContext();
        a aVar = this.userTrack;
        if (aVar == null || context == null) {
            callback.a(ADCErrorType.REFERENCE_ERROR, "userTracker is null");
            return;
        }
        if (aVar != null) {
            aVar.j(getUtParamsJSON(pageUtParam));
        }
        callback.onSuccess(null);
    }

    @AdcApi(mainThread = false, name = UPDATE_NEXT_PAGE_UT_PARAM_DEPRECATED)
    public final void updateNextPageUtparamDeprecate(@NotNull JSONObject pageUtParam, @NotNull com.aliexpress.adc.bridge.handlers.b.a callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-780227097")) {
            iSurgeon.surgeon$dispatch("-780227097", new Object[]{this, pageUtParam, callback});
            return;
        }
        i.f(pageUtParam, "pageUtParam");
        i.f(callback, "callback");
        Context context = getAppController().getContext();
        a aVar = this.userTrack;
        if (aVar == null || context == null) {
            callback.a(ADCErrorType.REFERENCE_ERROR, "userTracker is null");
            return;
        }
        if (aVar != null) {
            aVar.j(pageUtParam.toJSONString());
        }
        callback.onSuccess(null);
    }

    @AdcApi(mainThread = false, name = UPDATE_NEXT_PROP)
    public final void updateNextProp(@Nullable JSONObject obj, @NotNull com.aliexpress.adc.bridge.handlers.b.a callback) {
        Map<String, String> map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "279169656")) {
            iSurgeon.surgeon$dispatch("279169656", new Object[]{this, obj, callback});
            return;
        }
        i.f(callback, "callback");
        Context context = getAppController().getContext();
        if (this.userTrack == null || context == null) {
            callback.a(ADCErrorType.REFERENCE_ERROR, "userTracker is null");
            return;
        }
        if (obj == null || (map = getMap(obj.getJSONObject("params"))) == null) {
            callback.a(ADCErrorType.REFERENCE_ERROR, "params is null");
            return;
        }
        a aVar = this.userTrack;
        if (aVar != null) {
            aVar.g(map);
        }
        callback.onSuccess(null);
    }

    @AdcApi(mainThread = false, name = UPDATE_PAGE_UT_PARAM)
    public final void updatePageUtparam(@NotNull JSONObject pageUtParam, @NotNull com.aliexpress.adc.bridge.handlers.b.a callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "161623265")) {
            iSurgeon.surgeon$dispatch("161623265", new Object[]{this, pageUtParam, callback});
            return;
        }
        i.f(pageUtParam, "pageUtParam");
        i.f(callback, "callback");
        Context context = getAppController().getContext();
        a aVar = this.userTrack;
        if (aVar == null || context == null) {
            callback.a(ADCErrorType.REFERENCE_ERROR, "userTracker is null");
            return;
        }
        if (aVar != null) {
            aVar.i(context, getUtParamsJSON(pageUtParam));
        }
        callback.onSuccess(null);
    }

    @AdcApi(mainThread = false, name = UPDATE_PAGE_UT_PARAM_DEPRECATED)
    public final void updatePageUtparamDeprecate(@NotNull JSONObject pageUtParam, @NotNull com.aliexpress.adc.bridge.handlers.b.a callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2139937452")) {
            iSurgeon.surgeon$dispatch("-2139937452", new Object[]{this, pageUtParam, callback});
            return;
        }
        i.f(pageUtParam, "pageUtParam");
        i.f(callback, "callback");
        Context context = getAppController().getContext();
        a aVar = this.userTrack;
        if (aVar == null || context == null) {
            callback.a(ADCErrorType.REFERENCE_ERROR, "userTracker is null");
            return;
        }
        if (aVar != null) {
            aVar.i(context, pageUtParam.toJSONString());
        }
        callback.onSuccess(null);
    }
}
