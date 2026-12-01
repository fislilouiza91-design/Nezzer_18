package com.aliexpress.android.aesearch.srp.module.buildin;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.Result;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014¨\u0006\n"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/module/buildin/AESearchFilterPlugin;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "()V", "execute", InitSecurityBridge.BLANK_STRING, "action", InitSecurityBridge.BLANK_STRING, "args", "callbackContext", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AESearchFilterPlugin extends WVApiPlugin {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.aliexpress.android.aesearch.srp.module.buildin.AESearchFilterPlugin$execute$1] */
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
    public boolean execute(@NotNull String action, @Nullable String args, @Nullable final WVCallBackContext callbackContext) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-518106455")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-518106455", new Object[]{this, action, args, callbackContext})).booleanValue();
        }
        kotlin.jvm.internal.i.f(action, "action");
        JSONObject jSONObject = null;
        if (args != null) {
            try {
                obj = Result.constructor-impl(JSON.parseObject(args));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            jSONObject = (JSONObject) (Result.isFailure-impl(obj) ? null : obj);
        }
        b.g.a(action, jSONObject, new l<n00.b, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.buildin.AESearchFilterPlugin.execute.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke((n00.b) obj2);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull n00.b bVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "692007540")) {
                    iSurgeon2.surgeon$dispatch("692007540", new Object[]{this, bVar});
                    return;
                }
                kotlin.jvm.internal.i.f(bVar, "result");
                if (bVar.a() == null) {
                    WVCallBackContext wVCallBackContext = callbackContext;
                    if (wVCallBackContext != null) {
                        wVCallBackContext.error(InitSecurityBridge.BLANK_STRING);
                        return;
                    }
                    return;
                }
                WVResult wVResult = new WVResult();
                wVResult.setData(new org.json.JSONObject(bVar.a().toJSONString()));
                WVCallBackContext wVCallBackContext2 = callbackContext;
                if (wVCallBackContext2 != null) {
                    wVCallBackContext2.success(wVResult);
                }
            }
        });
        return true;
    }
}
