package com.aliexpress.android.placeorder.ui.ahe;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.r0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.viewmodel.g;
import com.aliexpress.android.placeorder.viewmodel.i;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import d80.h;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v4.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\f\u001a\u0004\u0018\u00010\u00042\u0010\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/ahe/AHEDataParserPoWritePageSharedData;", "Lv4/a;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "value", "convertValue", "(Ljava/lang/Object;)Ljava/lang/Object;", InitSecurityBridge.BLANK_STRING, "operationList", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "evalWithArgs", "([Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)Ljava/lang/Object;", "Companion", "a", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AHEDataParserPoWritePageSharedData implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_KEY = -4068302086199028659L;

    @NotNull
    private static final String TYPE_PERSISTENT = "persistent";

    @NotNull
    private static final String TYPE_TRANSIENT = "transient";

    private final Object convertValue(Object value) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "287883448")) {
            return iSurgeon.surgeon$dispatch("287883448", new Object[]{this, value});
        }
        if (!(value instanceof String)) {
            return value;
        }
        String str = (String) value;
        if ("true".equalsIgnoreCase(str)) {
            return Boolean.TRUE;
        }
        return "false".equalsIgnoreCase(str) ? Boolean.FALSE : value;
    }

    @Nullable
    public Object evalWithArgs(@Nullable Object[] operationList, @Nullable AHERuntimeContext runtimeContext) {
        i iVarA;
        g gVarT0;
        h hVarA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1249129262")) {
            return iSurgeon.surgeon$dispatch("-1249129262", new Object[]{this, operationList, runtimeContext});
        }
        Object objP = operationList != null ? o.p(0, operationList) : null;
        String str = objP instanceof String ? (String) objP : null;
        if (str == null) {
            return null;
        }
        Object objP2 = o.p(1, operationList);
        JSONObject jSONObject = objP2 instanceof JSONObject ? (JSONObject) objP2 : null;
        if (jSONObject == null) {
            return null;
        }
        r0 r0VarA0 = runtimeContext != null ? runtimeContext.a0() : null;
        g80.a aVar = r0VarA0 instanceof g80.a ? (g80.a) r0VarA0 : null;
        if (aVar != null && (iVarA = aVar.a()) != null && (gVarT0 = iVarA.T0()) != null && (hVarA = gVarT0.a()) != null) {
            if (str.equals(TYPE_PERSISTENT)) {
                Set<String> setKeySet = jSONObject.keySet();
                kotlin.jvm.internal.i.e(setKeySet, "json.keys");
                for (String str2 : setKeySet) {
                    Map<String, Object> mapT = hVarA.t();
                    kotlin.jvm.internal.i.e(str2, "key");
                    mapT.put(str2, convertValue(jSONObject.get(str2)));
                }
            } else if (str.equals(TYPE_TRANSIENT)) {
                for (Map.Entry entry : jSONObject.entrySet()) {
                    String str3 = (String) entry.getKey();
                    Object value = entry.getValue();
                    Map<String, Object> mapA = hVarA.A();
                    kotlin.jvm.internal.i.e(str3, "key");
                    mapA.put(str3, value);
                }
            }
        }
        return null;
    }
}
