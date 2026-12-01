package com.aliexpress.android.placeorder.ui.floors.summary;

import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.r0;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.viewmodel.i;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import g80.a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.o;
import kotlin.collections.y;
import kotlin.g;
import o6.d;
import org.jetbrains.annotations.Nullable;
import p4.c;
import u80.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/floors/summary/AHEPoClickSummaryEventHandler;", "Lcom/ahe/android/hybridengine/AHEAbsEventHandler;", "<init>", "()V", "Lp4/c;", "event", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "args", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "Lkotlin/l;", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Companion", "a", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AHEPoClickSummaryEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_CLICK_SUMMARY = -241142707455383871L;
    private static final int ARG_ACTION = 0;
    private static final int ARG_DATA = 3;
    private static final int ARG_INDEX = 1;
    private static final int ARG_JSON = 4;
    private static final int ARG_SCHEMA = 2;
    private static final int ARG_SUB_INDEX = 5;

    public void handleEvent(@Nullable c event, @Nullable Object[] args, @Nullable AHERuntimeContext runtimeContext) {
        JSONArray jSONArray;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-24800621")) {
            iSurgeon.surgeon$dispatch("-24800621", new Object[]{this, event, args, runtimeContext});
            return;
        }
        r0 r0VarA0 = runtimeContext != null ? runtimeContext.a0() : null;
        a aVar = r0VarA0 instanceof a ? (a) r0VarA0 : null;
        if (aVar == null) {
            return;
        }
        i iVarA = aVar.a();
        b bVar = iVarA instanceof b ? (b) iVarA : null;
        if (bVar == null) {
            return;
        }
        Object objP = args != null ? o.p(0, args) : null;
        String str = objP instanceof String ? (String) objP : null;
        if (kotlin.jvm.internal.i.a(str, "clickLine")) {
            Object objP2 = args != null ? o.p(1, args) : null;
            Integer num = objP2 instanceof Integer ? (Integer) objP2 : null;
            if (num != null) {
                int iIntValue = num.intValue();
                Object objP3 = o.p(2, args);
                String str2 = objP3 instanceof String ? (String) objP3 : null;
                Object objP4 = o.p(3, args);
                String str3 = objP4 instanceof String ? (String) objP4 : null;
                Object objP5 = o.p(4, args);
                JSONObject jSONObject = objP5 instanceof JSONObject ? (JSONObject) objP5 : null;
                Object objP6 = o.p(5, args);
                bVar.a1(iIntValue, str2, str3, jSONObject, objP6 instanceof Integer ? (Integer) objP6 : null);
                return;
            }
            return;
        }
        if (kotlin.jvm.internal.i.a(str, "expandLine")) {
            Object objP7 = args != null ? o.p(1, args) : null;
            Integer num2 = objP7 instanceof Integer ? (Integer) objP7 : null;
            if (num2 != null) {
                int iIntValue2 = num2.intValue();
                JSONObject fields = bVar.getData().getFields();
                Object objJ = (fields == null || (jSONArray = fields.getJSONArray("summaryLines")) == null) ? null : y.J(iIntValue2, jSONArray);
                Integer num3 = objJ instanceof JSONObject ? (JSONObject) objJ : null;
                if (num3 == null) {
                    return;
                }
                try {
                    num3.put("expand", String.valueOf(!kotlin.jvm.internal.i.a(num3.getString("expand"), "true")));
                    AHEngine aHEngineE = runtimeContext.v().e();
                    aHEngineE.c0();
                    AHERenderOptions aHERenderOptionsA = new AHERenderOptions.a().k(d.f()).c(d.e()).j(aVar).a();
                    AHERootView aHERootViewT = runtimeContext.T();
                    Result.constructor-impl(aHEngineE.X(aHERootViewT.getContext(), aHERootViewT, aHERootViewT.getAHETemplateItem(), bVar.getData().getData(), -1, aHERenderOptionsA));
                } catch (Throwable th) {
                    Result.constructor-impl(g.a(th));
                }
            }
        }
    }
}
