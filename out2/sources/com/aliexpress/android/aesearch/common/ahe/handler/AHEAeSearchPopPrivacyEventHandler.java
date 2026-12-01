package com.aliexpress.android.aesearch.common.ahe.handler;

import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.g;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetRefreshOption;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.l;
import kotlin.collections.o;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ'\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u000e\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006H\u0014¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/aliexpress/android/aesearch/common/ahe/handler/AHEAeSearchPopPrivacyEventHandler;", "Lcom/ahe/android/hybridengine/AHEAbsEventHandler;", "<init>", "()V", "Lp4/c;", "event", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "args", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "Lkotlin/l;", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "clickArgs", "onPrivacyAccepted", "(Lcom/ahe/android/hybridengine/AHERuntimeContext;[Ljava/lang/Object;)V", "Companion", "a", "harness-ae-search-common_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class AHEAeSearchPopPrivacyEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    private static final String COUNTRY_KEY = "country";

    @NotNull
    private static final String HIDE_DSA_MASK_KEY = "hideDsaMask";

    @NotNull
    private static final String HIDE_DSA_MASK_TRUE = "true";

    public void handleEvent(@NotNull p4.c event, @Nullable Object[] args, @NotNull AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1247469186")) {
            iSurgeon.surgeon$dispatch("1247469186", new Object[]{this, event, args, runtimeContext});
            return;
        }
        i.f(event, "event");
        i.f(runtimeContext, "runtimeContext");
        if (args == null || args.length == 0) {
            return;
        }
        Object obj = args[0];
        String str = obj instanceof String ? (String) obj : null;
        if (str == null || str.equals(HIDE_DSA_MASK_TRUE)) {
            return;
        }
        Object[] objArrE = args.length > 1 ? l.e(1, args.length, args) : new Object[0];
        String strG = tg0.e.q().g();
        if (strG == null) {
            strG = InitSecurityBridge.BLANK_STRING;
        }
        if (!(objArrE.length == 0)) {
            Object objU = o.u(objArrE);
            if (objU instanceof JSONObject) {
                ((Map) objU).put(COUNTRY_KEY, strG);
            }
        }
        onPrivacyAccepted(runtimeContext, objArrE);
    }

    public void onPrivacyAccepted(@NotNull AHERuntimeContext runtimeContext, @NotNull Object[] clickArgs) {
        AHEngine aHEngineE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1318861185")) {
            iSurgeon.surgeon$dispatch("1318861185", new Object[]{this, runtimeContext, clickArgs});
            return;
        }
        i.f(runtimeContext, "runtimeContext");
        i.f(clickArgs, "clickArgs");
        JSONObject jSONObjectT = runtimeContext.t();
        if (jSONObjectT != null) {
            jSONObjectT.put(HIDE_DSA_MASK_KEY, HIDE_DSA_MASK_TRUE);
        }
        AHEWidgetNode aHEWidgetNodeB0 = runtimeContext.b0();
        AHEWidgetNode aHEWidgetNodeQueryRootWidgetNode = aHEWidgetNodeB0 != null ? aHEWidgetNodeB0.queryRootWidgetNode() : null;
        if (aHEWidgetNodeQueryRootWidgetNode != null) {
            AHEWidgetRefreshOption aHEWidgetRefreshOptionA = new AHEWidgetRefreshOption.a().c().b().a();
            g gVarV = runtimeContext.v();
            if (gVarV == null || (aHEngineE = gVarV.e()) == null) {
                return;
            }
            aHEngineE.Q(aHEWidgetNodeQueryRootWidgetNode, aHEWidgetRefreshOptionA);
        }
    }
}
