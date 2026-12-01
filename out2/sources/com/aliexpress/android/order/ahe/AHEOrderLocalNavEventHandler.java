package com.aliexpress.android.order.ahe;

import android.content.Context;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.r0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.sky.auth.user.pojo.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.order.ui.l0;
import com.aliexpress.android.order.viewmodel.h;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.HashMap;
import ke.i;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.g;
import org.jetbrains.annotations.Nullable;
import p4.c;
import z70.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ5\u0010\u0011\u001a\u00020\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0010\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\r2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/aliexpress/android/order/ahe/AHEOrderLocalNavEventHandler;", "Lcom/ahe/android/hybridengine/AHEAbsEventHandler;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, AHEWrapperView.DATA, DialogData.ActionBtn.ACTION_URL, "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "injectMatchInfo", "(Ljava/lang/String;Ljava/lang/String;Lcom/ahe/android/hybridengine/AHERuntimeContext;)Ljava/lang/String;", "Lp4/c;", "event", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "args", "Lkotlin/l;", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Companion", "a", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AHEOrderLocalNavEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_ORDERLOCALNAV = -4530011896684982471L;

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final String injectMatchInfo(String data, String url, AHERuntimeContext runtimeContext) {
        Object obj;
        h hVarH;
        IGalaxyComponent data2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1613794970")) {
            return (String) iSurgeon.surgeon$dispatch("-1613794970", new Object[]{this, data, url, runtimeContext});
        }
        String key = null;
        if (data == null) {
            return null;
        }
        try {
            JSONObject object = JSON.parseObject(data);
            if (object == null) {
                return data;
            }
            r0 r0VarA0 = runtimeContext.a0();
            l0 l0Var = r0VarA0 instanceof l0 ? (l0) r0VarA0 : null;
            if (l0Var != null && (hVarH = l0Var.h()) != null && (data2 = hVarH.getData()) != null) {
                key = data2.getKey();
            }
            if (key != null && key.length() != 0) {
                object.put("__scriptKey", key);
            }
            object.put("__url", url);
            obj = Result.constructor-impl(object.toJSONString());
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            HashMap mapC = a.c("LocalNavEventHandler", i.a.a(th2, new StringBuilder("injectMatchInfo failed: ")), new Object[0]);
            mapC.put("print", th2.toString());
            mapC.put("tag", "LocalNavEventHandler_injectMatchInfo");
            i.u("OrderJSONParseError", mapC);
        }
        Object obj2 = data;
        if (!Result.isFailure-impl(obj)) {
            obj2 = obj;
        }
        return (String) obj2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void handleEvent(@Nullable c event, @Nullable Object[] args, @Nullable AHERuntimeContext runtimeContext) throws NoWhenBranchMatchedException {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1361094854")) {
            iSurgeon.surgeon$dispatch("-1361094854", new Object[]{this, event, args, runtimeContext});
            return;
        }
        if (args == null || args.length == 0 || runtimeContext == null) {
            return;
        }
        AHERootView aHERootViewT = runtimeContext.T();
        String strInjectMatchInfo = null;
        Context context = aHERootViewT != null ? aHERootViewT.getContext() : null;
        Object obj2 = args[0];
        String string = obj2 != null ? obj2.toString() : null;
        if (context == null || string == null) {
            return;
        }
        if (args.length > 1 && (obj = args[1]) != null) {
            strInjectMatchInfo = String.valueOf(obj);
        }
        if (string.equals("aecmd://trade/order/ahepop")) {
            strInjectMatchInfo = injectMatchInfo(strInjectMatchInfo, string, runtimeContext);
        }
        b.a.a(context, string, strInjectMatchInfo);
    }
}
