package com.aliexpress.adc.bridge.windvane;

import android.app.Activity;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.webview.h;
import android.webkit.ValueCallback;
import androidx.activity.ComponentActivity;
import androidx.activity.n;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.windvane.WebAppInterfaceV2;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000b\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ-\u0010\u000f\u001a\u00020\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/aliexpress/adc/bridge/windvane/WebAppInterfaceV2;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "params", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "callBackContext", "Lkotlin/l;", "enableHookNativeBack", "(Ljava/lang/String;Landroid/taobao/windvane/jsbridge/WVCallBackContext;)V", "pop", "action", "callback", InitSecurityBridge.BLANK_STRING, "execute", "(Ljava/lang/String;Ljava/lang/String;Landroid/taobao/windvane/jsbridge/WVCallBackContext;)Z", "Lcom/aliexpress/adc/bridge/windvane/WebAppInterfaceV2$a;", "backPressHookHelper", "Lcom/aliexpress/adc/bridge/windvane/WebAppInterfaceV2$a;", "a", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class WebAppInterfaceV2 extends WVApiPlugin {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private a backPressHookHelper;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public boolean a;

        @Nullable
        public ComponentActivity b;

        @Nullable
        public h c;
        public boolean d = true;

        @NotNull
        public final C0018a e = new C0018a();

        /* JADX INFO: renamed from: com.aliexpress.adc.bridge.windvane.WebAppInterfaceV2$a$a, reason: collision with other inner class name */
        public static final class C0018a extends n {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public C0018a() {
                super(true);
            }

            public final void a() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "421240910")) {
                    iSurgeon.surgeon$dispatch("421240910", new Object[]{this});
                    return;
                }
                a aVar = a.this;
                if (a.b(aVar)) {
                    return;
                }
                c(false);
                ComponentActivity componentActivity = aVar.b;
                if (componentActivity != null) {
                    componentActivity.onBackPressed();
                }
            }
        }

        public static void a(h hVar, a aVar, String str) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1462830252")) {
                iSurgeon.surgeon$dispatch("-1462830252", new Object[]{hVar, aVar, str});
                return;
            }
            i.f(hVar, "$currentWebview");
            i.f(aVar, "this$0");
            if ("true".equals(str != null ? t.p(t.p(str, "\"", InitSecurityBridge.BLANK_STRING), "'", InitSecurityBridge.BLANK_STRING) : null)) {
                hVar.fireEvent("wvBackClickEvent", "{}");
                return;
            }
            aVar.d = false;
            try {
                obj = Result.constructor-impl(Runtime.getRuntime().exec("input keyevent 4"));
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                th2.printStackTrace();
            }
        }

        public static final boolean b(final a aVar) {
            aVar.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "167468651")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("167468651", new Object[]{aVar})).booleanValue();
            }
            try {
                final h hVar = aVar.c;
                if (hVar != null && aVar.a && aVar.d) {
                    hVar.evaluateJavascript("(function() {if(typeof(_windvane_backControl)!=='undefined') return _windvane_backControl(); else return 'false';})()", new ValueCallback() { // from class: bq.b
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(Object obj) {
                            WebAppInterfaceV2.a.a(hVar, aVar, (String) obj);
                        }
                    });
                    return true;
                }
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
            return false;
        }

        public final void c(@NotNull ComponentActivity componentActivity, @NotNull WVCallBackContext wVCallBackContext) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1425003190")) {
                iSurgeon.surgeon$dispatch("-1425003190", new Object[]{this, componentActivity, wVCallBackContext});
                return;
            }
            i.f(componentActivity, "context");
            this.b = componentActivity;
            this.a = true;
            this.c = wVCallBackContext.getWebview();
            componentActivity.getOnBackPressedDispatcher().a(componentActivity, this.e);
        }

        public final void d() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "668630805")) {
                iSurgeon.surgeon$dispatch("668630805", new Object[]{this, Boolean.FALSE});
            } else {
                this.a = false;
            }
        }
    }

    private final void enableHookNativeBack(String params, WVCallBackContext callBackContext) {
        Object obj;
        a aVar;
        a aVar2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1062731195")) {
            iSurgeon.surgeon$dispatch("1062731195", new Object[]{this, params, callBackContext});
            return;
        }
        ComponentActivity context = getContext();
        if (context instanceof ComponentActivity) {
            if (this.backPressHookHelper == null) {
                this.backPressHookHelper = new a();
            }
            if (callBackContext != null && (aVar2 = this.backPressHookHelper) != null) {
                aVar2.c(context, callBackContext);
            }
            if (params != null && params.length() != 0) {
                try {
                    JSONObject object = JSON.parseObject(params);
                    if (object.containsKey("enableCloseTouch")) {
                        context.setFinishOnTouchOutside(object.getBooleanValue("enableCloseTouch"));
                    }
                    try {
                        if (AdcConfigManager.a.e("enable_disable_hook_back", true) && object.getBooleanValue("disable") && (aVar = this.backPressHookHelper) != null) {
                            aVar.d();
                        }
                        obj = Result.constructor-impl(l.a);
                    } catch (Throwable th) {
                        obj = Result.constructor-impl(g.a(th));
                    }
                    Result.constructor-impl(Result.box-impl(obj));
                } catch (Throwable th2) {
                    Result.constructor-impl(g.a(th2));
                }
            }
        }
        if (callBackContext != null) {
            callBackContext.success("ok");
        }
    }

    private final void pop(String params, WVCallBackContext callBackContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-412402392")) {
            iSurgeon.surgeon$dispatch("-412402392", new Object[]{this, params, callBackContext});
            return;
        }
        WVResult wVResult = new WVResult();
        ComponentActivity context = getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null && callBackContext != null && (activity instanceof ComponentActivity) && !callBackContext.getWebview().back()) {
            ((ComponentActivity) activity).finish();
        }
        if (callBackContext != null) {
            callBackContext.success(wVResult);
        }
    }

    public boolean execute(@Nullable String action, @Nullable String params, @Nullable WVCallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1876377362")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1876377362", new Object[]{this, action, params, callback})).booleanValue();
        }
        if (i.a(action, "enableHookNativeBack")) {
            enableHookNativeBack(params, callback);
        } else if (i.a(action, "pop")) {
            pop(params, callback);
        }
        return true;
    }
}
