package com.aliexpress.component.ahe.jscore.uniapi.cache;

import com.ahe.android.hybridengine.AHEEngineConfig;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.g;
import com.ahe.android.hybridengine.n;
import com.ahe.jscore.jni.JSExport;
import com.ahe.jscore.sdk.api.AHECallBackContext;
import com.ahe.jscore.sdk.api.AHEModule;
import com.ahe.jscore.sdk.api.ModuleType;
import com.ahe.jscore.sdk.context.AHEJSContext;
import com.ahe.jscore.sdk.module.BaseProperty;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ws.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007J&\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007J&\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007J&\u0010\u0012\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007J&\u0010\u0013\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007J&\u0010\u0014\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007RB\u0010\u0003\u001a6\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070\u00060\u0004j\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070\u0006`\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/aliexpress/component/ahe/jscore/uniapi/cache/AHEUniAPICache;", "Lcom/ahe/jscore/sdk/module/BaseProperty;", "()V", "sessionCache", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "Lkotlin/collections/HashMap;", "getLocalStorage", "jsContext", "Lcom/ahe/jscore/sdk/context/AHEJSContext;", "params", "Lcom/alibaba/fastjson/JSONObject;", "callback", "Lcom/ahe/jscore/sdk/api/AHECallBackContext;", "getSessionStorage", "removeLocalStorage", "removeSessionStorage", "setLocalStorage", "setSessionStorage", "component_ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@AHEModule(moduleType = ModuleType.AHE_CALL, name = ManifestProperty.FetchType.CACHE, priority = 99)
public final class AHEUniAPICache extends BaseProperty {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private final HashMap<String, Map<String, Object>> sessionCache = new HashMap<>();

    @JSExport
    @Nullable
    public final Object getLocalStorage(@NotNull AHEJSContext jsContext, @Nullable JSONObject params, @Nullable AHECallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1456751049")) {
            return iSurgeon.surgeon$dispatch("-1456751049", new Object[]{this, jsContext, params, callback});
        }
        i.f(jsContext, "jsContext");
        if (!(jsContext instanceof n)) {
            return null;
        }
        String string = params == null ? null : params.getString("bizType");
        if (string == null) {
            AHERuntimeContext aHERuntimeContextB = ((n) jsContext).b();
            string = aHERuntimeContextB == null ? null : aHERuntimeContextB.m();
        }
        Object objA = a.a.a(string, params != null ? params.getString("key") : null);
        if (callback == null) {
            return objA;
        }
        AHECallBackContext.onResult$default(callback, objA, (Integer) null, (String) null, 6, (Object) null);
        return objA;
    }

    @JSExport
    @Nullable
    public final Object getSessionStorage(@NotNull AHEJSContext jsContext, @Nullable JSONObject params, @Nullable AHECallBackContext callback) {
        g gVarV;
        AHEEngineConfig aHEEngineConfigD;
        AHEEngineConfig.b bVarN;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1080495010")) {
            return iSurgeon.surgeon$dispatch("1080495010", new Object[]{this, jsContext, params, callback});
        }
        i.f(jsContext, "jsContext");
        if (!(jsContext instanceof n)) {
            return null;
        }
        String string = params == null ? null : params.getString("bizType");
        if (string == null) {
            AHERuntimeContext aHERuntimeContextB = ((n) jsContext).b();
            string = aHERuntimeContextB == null ? null : aHERuntimeContextB.m();
            if (string == null) {
                return null;
            }
        }
        String string2 = params == null ? null : params.getString("key");
        if (string2 == null) {
            return null;
        }
        AHERuntimeContext aHERuntimeContextB2 = ((n) jsContext).b();
        if (aHERuntimeContextB2 != null && (gVarV = aHERuntimeContextB2.v()) != null && (aHEEngineConfigD = gVarV.d()) != null && (bVarN = aHEEngineConfigD.n()) != null) {
            Object obj = bVarN.b().get(string2);
            if (callback == null) {
                return obj;
            }
            AHECallBackContext.onResult$default(callback, obj, (Integer) null, (String) null, 6, (Object) null);
            return obj;
        }
        Map<String, Object> map = this.sessionCache.get(string);
        Object obj2 = map != null ? map.get(string2) : null;
        if (callback == null) {
            return obj2;
        }
        AHECallBackContext.onResult$default(callback, obj2, (Integer) null, (String) null, 6, (Object) null);
        return obj2;
    }

    @JSExport
    @Nullable
    public final Object removeLocalStorage(@NotNull AHEJSContext jsContext, @Nullable JSONObject params, @Nullable AHECallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1248179935")) {
            return iSurgeon.surgeon$dispatch("1248179935", new Object[]{this, jsContext, params, callback});
        }
        i.f(jsContext, "jsContext");
        if (jsContext instanceof n) {
            String string = params == null ? null : params.getString("bizType");
            if (string == null) {
                AHERuntimeContext aHERuntimeContextB = ((n) jsContext).b();
                string = aHERuntimeContextB == null ? null : aHERuntimeContextB.m();
            }
            a.a.b(string, params == null ? null : params.getString("key"));
            l lVar = l.a;
        }
        return null;
    }

    @JSExport
    @Nullable
    public final Object removeSessionStorage(@NotNull AHEJSContext jsContext, @Nullable JSONObject params, @Nullable AHECallBackContext callback) {
        g gVarV;
        AHEEngineConfig aHEEngineConfigD;
        AHEEngineConfig.b bVarN;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2063956554")) {
            return iSurgeon.surgeon$dispatch("2063956554", new Object[]{this, jsContext, params, callback});
        }
        i.f(jsContext, "jsContext");
        if (jsContext instanceof n) {
            String string = params == null ? null : params.getString("bizType");
            if (string == null) {
                AHERuntimeContext aHERuntimeContextB = ((n) jsContext).b();
                string = aHERuntimeContextB == null ? null : aHERuntimeContextB.m();
                if (string == null) {
                    return null;
                }
            }
            String string2 = params == null ? null : params.getString("key");
            if (string2 == null) {
                return null;
            }
            AHERuntimeContext aHERuntimeContextB2 = ((n) jsContext).b();
            if (aHERuntimeContextB2 == null || (gVarV = aHERuntimeContextB2.v()) == null || (aHEEngineConfigD = gVarV.d()) == null || (bVarN = aHEEngineConfigD.n()) == null) {
                Map<String, Object> map = this.sessionCache.get(string);
                HashMap map2 = map instanceof HashMap ? (HashMap) map : null;
                if (map2 != null) {
                    map2.remove(string2);
                }
            } else {
                bVarN.b().remove(string2);
            }
        }
        return null;
    }

    @JSExport
    @Nullable
    public final Object setLocalStorage(@NotNull AHEJSContext jsContext, @Nullable JSONObject params, @Nullable AHECallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1319317675")) {
            return iSurgeon.surgeon$dispatch("1319317675", new Object[]{this, jsContext, params, callback});
        }
        i.f(jsContext, "jsContext");
        if (jsContext instanceof n) {
            String string = params == null ? null : params.getString("bizType");
            if (string == null) {
                AHERuntimeContext aHERuntimeContextB = ((n) jsContext).b();
                string = aHERuntimeContextB == null ? null : aHERuntimeContextB.m();
            }
            a.a.c(params == null ? null : params.get("value"), string, params == null ? null : params.getString("key"));
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0048 A[DONT_INVERT, PHI: r7
      0x0048: PHI (r7v6 java.lang.String) = (r7v5 java.lang.String), (r7v11 java.lang.String) binds: [B:11:0x0034, B:16:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:19:0x004a  */
    /* JADX WARN: Code duplicated, block: B:20:0x004c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0087  */
    @JSExport
    @Nullable
    public final Object setSessionStorage(@NotNull AHEJSContext jsContext, @Nullable JSONObject params, @Nullable AHECallBackContext callback) {
        String string;
        Object obj;
        AHERuntimeContext aHERuntimeContextB;
        Map<String, Object> map;
        g gVarV;
        AHEEngineConfig aHEEngineConfigD;
        AHEEngineConfig.b bVarN;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1707847958")) {
            return iSurgeon.surgeon$dispatch("1707847958", new Object[]{this, jsContext, params, callback});
        }
        i.f(jsContext, "jsContext");
        if (jsContext instanceof n) {
            String string2 = params == null ? null : params.getString("bizType");
            if (string2 != null) {
                if (params == null) {
                    string = null;
                } else {
                    string = params.getString("key");
                }
                if (string != null && (obj = params.get("value")) != null) {
                    aHERuntimeContextB = ((n) jsContext).b();
                    if (aHERuntimeContextB == null || (gVarV = aHERuntimeContextB.v()) == null || (aHEEngineConfigD = gVarV.d()) == null || (bVarN = aHEEngineConfigD.n()) == null) {
                        map = this.sessionCache.get(string2);
                        if (map == null) {
                            map = new HashMap<>();
                            this.sessionCache.put(string2, map);
                        }
                        ((HashMap) map).put(string, obj);
                        return null;
                    }
                    bVarN.a(obj, string);
                }
            } else {
                AHERuntimeContext aHERuntimeContextB2 = ((n) jsContext).b();
                string2 = aHERuntimeContextB2 == null ? null : aHERuntimeContextB2.m();
                if (string2 != null) {
                    if (params == null) {
                        string = null;
                    } else {
                        string = params.getString("key");
                    }
                    if (string != null) {
                        aHERuntimeContextB = ((n) jsContext).b();
                        if (aHERuntimeContextB == null) {
                            bVarN.a(obj, string);
                        }
                        map = this.sessionCache.get(string2);
                        if (map == null) {
                            map = new HashMap<>();
                            this.sessionCache.put(string2, map);
                        }
                        ((HashMap) map).put(string, obj);
                        return null;
                    }
                }
            }
        }
        return null;
    }
}
