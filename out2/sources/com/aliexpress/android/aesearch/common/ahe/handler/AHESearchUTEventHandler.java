package com.aliexpress.android.aesearch.common.ahe.handler;

import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.collections.o;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0016\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/aliexpress/android/aesearch/common/ahe/handler/AHESearchUTEventHandler;", "Lcom/ahe/android/hybridengine/AHEAbsEventHandler;", "<init>", "()V", "Lp4/c;", "event", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "args", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "Lkotlin/l;", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", InitSecurityBridge.BLANK_STRING, "utSort", "kvMap", "buildKvMap", "(Ljava/lang/String;Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)Ljava/lang/Object;", "Companion", "a", "harness-ae-search-common_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class AHESearchUTEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final int ARG_INDEX_KV_MAP = 3;
    private static final int ARG_INDEX_PAGE_NAME = 1;
    private static final int ARG_INDEX_UT_NAME = 2;

    @NotNull
    private static final String KEY_IS_EXPOSED = "isExposed";

    @NotNull
    private static final String KEY_IS_NEW_EXPOSED = "isNewExposed";

    @NotNull
    private static final String KEY_MODEL = "model";
    private static final int MIN_ARGS_SIZE = 3;

    @NotNull
    private static final String UT_SORT_CLICK = "2101";

    @Nullable
    public Object buildKvMap(@NotNull String utSort, @Nullable Object kvMap, @NotNull AHERuntimeContext runtimeContext) {
        JSONObject jSONObjectT;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1972950129")) {
            return iSurgeon.surgeon$dispatch("1972950129", new Object[]{this, utSort, kvMap, runtimeContext});
        }
        i.f(utSort, "utSort");
        i.f(runtimeContext, "runtimeContext");
        if (!utSort.equals(UT_SORT_CLICK) || (jSONObjectT = runtimeContext.t()) == null || (jSONObject = jSONObjectT.getJSONObject(KEY_MODEL)) == null) {
            return kvMap;
        }
        String string = jSONObject.getString(KEY_IS_EXPOSED);
        String string2 = jSONObject.getString(KEY_IS_NEW_EXPOSED);
        if (kvMap instanceof JSONObject) {
            Object objClone = ((JSONObject) kvMap).clone();
            i.d(objClone, "null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
            jSONObject2 = (JSONObject) objClone;
        } else {
            jSONObject2 = new JSONObject();
        }
        if (string != null) {
            jSONObject2.put(KEY_IS_EXPOSED, string);
        }
        if (string2 != null) {
            jSONObject2.put(KEY_IS_NEW_EXPOSED, string2);
        }
        return jSONObject2;
    }

    public void handleEvent(@NotNull p4.c event, @Nullable Object[] args, @NotNull AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "910998014")) {
            iSurgeon.surgeon$dispatch("910998014", new Object[]{this, event, args, runtimeContext});
            return;
        }
        i.f(event, "event");
        i.f(runtimeContext, "runtimeContext");
        if (args == null || args.length < 3) {
            return;
        }
        Object obj = args[0];
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            return;
        }
        Object objP = o.p(1, args);
        String str2 = objP instanceof String ? (String) objP : null;
        if (str2 == null) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        Object objP2 = o.p(2, args);
        String str3 = objP2 instanceof String ? (String) objP2 : null;
        if (str3 == null) {
            return;
        }
        Object objP3 = o.p(3, args);
        if (runtimeContext.a0() instanceof e) {
            Object objBuildKvMap = buildKvMap(str, objP3, runtimeContext);
            str3.equals("Product_Exposure_Event");
            wb0.a.a(runtimeContext, str, str2, str3, objBuildKvMap);
        }
    }
}
