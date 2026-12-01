package com.aliexpress.android.aehome.modules.searchBar.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.h;
import com.ahe.android.hybridengine.r0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.sky.auth.user.pojo.PasskeyRegisterResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.searchBar.SearchBarModule$wireRendererChain$engine$1;
import com.aliexpress.android.aehome.modules.searchBar.SearchBarModule$wireRendererChain$engine$2;
import com.aliexpress.android.aehome.modules.searchBar.SearchBarModule$wireRendererChain$engine$3;
import com.aliexpress.android.aehome.modules.searchBar.SearchBarModule$wireRendererChain$engine$4;
import com.aliexpress.android.aehome.modules.searchBar.SearchBarModule$wireRendererChain$engine$5;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.module.launcher.biz.task.InitPainterExtra;
import com.aliexpress.service.config.IAppConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.q;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import o40.n;
import o61.g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final SearchBarModule$wireRendererChain$engine$1 a;

    @NotNull
    public final SearchBarModule$wireRendererChain$engine$2 b;

    @NotNull
    public final SearchBarModule$wireRendererChain$engine$3 c;

    @NotNull
    public final SearchBarModule$wireRendererChain$engine$4 d;

    @NotNull
    public final SearchBarModule$wireRendererChain$engine$5 e;

    @Nullable
    public volatile String f;
    public volatile boolean g;

    @Nullable
    public AHERootView h;

    @Nullable
    public String i;

    public static final class a extends AHERootView.a {
    }

    public c(@NotNull SearchBarModule$wireRendererChain$engine$1 searchBarModule$wireRendererChain$engine$1, @NotNull SearchBarModule$wireRendererChain$engine$2 searchBarModule$wireRendererChain$engine$2, @NotNull SearchBarModule$wireRendererChain$engine$3 searchBarModule$wireRendererChain$engine$3, @NotNull SearchBarModule$wireRendererChain$engine$4 searchBarModule$wireRendererChain$engine$4, @NotNull SearchBarModule$wireRendererChain$engine$5 searchBarModule$wireRendererChain$engine$5) {
        this.a = searchBarModule$wireRendererChain$engine$1;
        this.b = searchBarModule$wireRendererChain$engine$2;
        this.c = searchBarModule$wireRendererChain$engine$3;
        this.d = searchBarModule$wireRendererChain$engine$4;
        this.e = searchBarModule$wireRendererChain$engine$5;
    }

    public static void a(AHERootView aHERootView, c cVar) {
        AHEngine aHEngineH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1535163054")) {
            iSurgeon.surgeon$dispatch("-1535163054", new Object[]{aHERootView, cVar});
            return;
        }
        i.f(cVar, "this$0");
        if (aHERootView.isAttachedToWindow()) {
            x0 x0Var = (x0) cVar.a.invoke();
            if (x0Var != null && (aHEngineH = x0Var.h()) != null) {
                aHEngineH.F(aHERootView);
            }
            cVar.b();
        }
    }

    public final void b() {
        AHEngine aHEngineH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1266648595")) {
            iSurgeon.surgeon$dispatch("1266648595", new Object[]{this});
            return;
        }
        if (this.h != null) {
            x0 x0Var = (x0) invoke();
            if (x0Var != null && (aHEngineH = x0Var.h()) != null) {
                aHEngineH.F(this.h);
            }
            vw.e eVar = vw.e.a;
            if (eVar.f()) {
                System.out.println((Object) "HomeFlowLog_New: [SearchBar.Engine] dispatchAppear (stub)");
                if (eVar.g()) {
                    eVar.a().add("[SearchBar.Engine] dispatchAppear (stub)");
                }
            }
        }
    }

    public final void c() {
        AHEngine aHEngineH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1968260031")) {
            iSurgeon.surgeon$dispatch("1968260031", new Object[]{this});
            return;
        }
        if (this.h != null) {
            x0 x0Var = (x0) invoke();
            if (x0Var != null && (aHEngineH = x0Var.h()) != null) {
                aHEngineH.H(this.h);
            }
            vw.e eVar = vw.e.a;
            if (eVar.f()) {
                System.out.println((Object) "HomeFlowLog_New: [SearchBar.Engine] dispatchDisappear (stub)");
                if (eVar.g()) {
                    eVar.a().add("[SearchBar.Engine] dispatchDisappear (stub)");
                }
            }
        }
    }

    public final void d(@NotNull AHETemplateItem aHETemplateItem) {
        Object obj;
        Object obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "508258088")) {
            iSurgeon.surgeon$dispatch("508258088", new Object[]{this, aHETemplateItem});
            return;
        }
        x0 x0Var = (x0) invoke();
        if (x0Var == null) {
            if (vw.e.a.f()) {
                System.out.println((Object) "HomeFlowLog_New: [SearchBar.Engine] downloadTemplate: router null");
                return;
            }
            return;
        }
        AHEngine aHEngineH = x0Var.h();
        if (aHEngineH == null) {
            if (vw.e.a.f()) {
                System.out.println((Object) "HomeFlowLog_New: [SearchBar.Engine] downloadTemplate: engine null");
                return;
            }
            return;
        }
        this.f = aHETemplateItem.templateUrl;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1160443704")) {
            iSurgeon2.surgeon$dispatch("1160443704", new Object[]{this, x0Var});
        } else if (!this.g) {
            try {
                x0Var.h().d(new b(this));
                this.g = true;
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                f("registerNotificationListener THREW", th2);
            }
        }
        try {
            aHEngineH.k(q.b(aHETemplateItem));
            obj2 = Result.constructor-impl(l.a);
        } catch (Throwable th3) {
            obj2 = Result.constructor-impl(g.a(th3));
        }
        Throwable th4 = Result.exceptionOrNull-impl(obj2);
        if (th4 != null) {
            f("downLoadTemplates THREW", th4);
        }
    }

    @Nullable
    public final AHETemplateItem e(@NotNull AHETemplateItem aHETemplateItem) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1917245762")) {
            return (AHETemplateItem) iSurgeon.surgeon$dispatch("1917245762", new Object[]{this, aHETemplateItem});
        }
        x0 x0Var = (x0) invoke();
        if (x0Var == null) {
            return null;
        }
        try {
            obj = Result.constructor-impl(x0Var.f(aHETemplateItem));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            f("fetchTemplate THREW", th2);
        }
        return (AHETemplateItem) (Result.isFailure-impl(obj) ? null : obj);
    }

    public final void f(String str, Throwable th) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "711873901")) {
            iSurgeon.surgeon$dispatch("711873901", new Object[]{this, str, th});
            return;
        }
        if (vw.e.a.f()) {
            StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
            StringBuilder sbA = androidx.appcompat.view.a.a("[SearchBar.Engine] ", str, ": ");
            sbA.append(th.getClass().getSimpleName());
            sbA.append(": ");
            sbA.append(th.getMessage());
            sb.append(sbA.toString());
            System.out.println((Object) sb.toString());
        }
    }

    public final void g(@NotNull AHETemplateItem aHETemplateItem, @NotNull Map<String, ? extends Object> map) {
        char c;
        char c2;
        ArrayList<h.a> arrayList;
        IAppConfig iAppConfigA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "362959787")) {
            iSurgeon.surgeon$dispatch("362959787", new Object[]{this, aHETemplateItem, map});
            return;
        }
        i.f(map, AHEWrapperView.DATA);
        vw.e eVar = vw.e.a;
        if (eVar.f()) {
            StringBuilder sb = new StringBuilder("Engine.renderTemplate ENTER template=");
            sb.append(aHETemplateItem.name);
            sb.append('@');
            sb.append(aHETemplateItem.version);
            sb.append(" data_keys=");
            sb.append(map.keySet());
            sb.append(" fields_inner=");
            Object obj = map.get(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
            c = 0;
            Map map2 = obj instanceof Map ? (Map) obj : null;
            sb.append(map2 != null ? map2.keySet() : null);
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder("SearchMotion: ");
            StringBuilder sb3 = new StringBuilder("Engine.renderTemplate ENTER template=");
            sb3.append(aHETemplateItem.name);
            sb3.append('@');
            c2 = 2;
            sb3.append(aHETemplateItem.version);
            sb3.append(" data_keys=");
            sb3.append(map.keySet());
            sb3.append(" fields_inner=");
            Object obj2 = map.get(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
            Map map3 = obj2 instanceof Map ? (Map) obj2 : null;
            sb3.append(map3 != null ? map3.keySet() : null);
            sb2.append(sb3.toString());
            System.out.println((Object) sb2.toString());
            if (eVar.g()) {
                eVar.a().add(string);
            }
        } else {
            c = 0;
            c2 = 2;
        }
        x0 x0Var = (x0) invoke();
        if (x0Var == null) {
            throw new IllegalStateException("Engine.renderTemplate: router null");
        }
        AHEngine aHEngineH = x0Var.h();
        if (aHEngineH == null) {
            throw new IllegalStateException("Engine.renderTemplate: engine null");
        }
        ViewGroup viewGroup = (ViewGroup) invoke();
        if (viewGroup == null) {
            throw new IllegalStateException("Engine.renderTemplate: contentLayer null");
        }
        Context context = viewGroup.getContext();
        i.e(context, "container.context");
        String str = aHETemplateItem.name + '@' + aHETemplateItem.version;
        AHERootView aHERootView = this.h;
        if (aHERootView == null || !i.a(str, this.i) || aHERootView.getParent() != viewGroup) {
            aHERootView = null;
        }
        if (aHERootView == null) {
            viewGroup.removeAllViews();
            f0 f0VarD = x0Var.d(context, viewGroup, aHETemplateItem);
            aHERootView = f0VarD != null ? (AHERootView) f0VarD.a : null;
            if (aHERootView == null) {
                StringBuilder sb4 = new StringBuilder("createView returned null hasError=");
                sb4.append(f0VarD != null ? Boolean.valueOf(f0VarD.c()) : null);
                throw new IllegalStateException(sb4.toString().toString());
            }
            viewGroup.addView((View) aHERootView, new ViewGroup.LayoutParams(-1, -2));
            this.h = aHERootView;
            this.i = str;
        }
        final AHERootView aHERootView2 = aHERootView;
        AHERenderOptions aHERenderOptionsA = new AHERenderOptions.a().k(o6.d.f()).c(o6.d.e()).j((r0) invoke()).a();
        JSONObject jSONObjectA = hw.d.a.a(map);
        if (eVar.f()) {
            String str2 = "[SearchBar] ahe adapter render  data=" + JSON.toJSONString(jSONObjectA) + "\n  fields=" + JSON.toJSONString(jSONObjectA.get(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS));
            StringBuilder sb5 = new StringBuilder("HomeFlowLog_New: ");
            sb5.append("[SearchBar] ahe adapter render  data=" + JSON.toJSONString(jSONObjectA) + "\n  fields=" + JSON.toJSONString(jSONObjectA.get(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS)));
            System.out.println((Object) sb5.toString());
            if (eVar.g()) {
                eVar.a().add(str2);
            }
        }
        f0 f0VarX = aHEngineH.X(context, aHERootView2, aHETemplateItem, jSONObjectA, 0, aHERenderOptionsA);
        String str3 = InitSecurityBridge.BLANK_STRING;
        if (f0VarX == null || !f0VarX.c()) {
            HashMap<String, String> map4 = new HashMap<>();
            AHETemplateItem aHETemplateItem2 = aHERootView2.getAHETemplateItem();
            String str4 = aHETemplateItem2 != null ? aHETemplateItem2.name : null;
            if (str4 != null) {
                str3 = str4;
            }
            map4.put("templateName", str3);
            n.a.n(map4);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1255522966")) {
                Object[] objArr = new Object[2];
                objArr[c] = this;
                objArr[1] = aHERootView2;
                iSurgeon2.surgeon$dispatch("1255522966", objArr);
            } else {
                final int i = 0;
                aHERootView2.post(new Runnable() { // from class: com.aliexpress.android.aehome.modules.searchBar.ui.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i) {
                            case 0:
                                c.a((AHERootView) aHERootView2, (c) this);
                                break;
                            case 1:
                                InitPainterExtra.b.e((String) aHERootView2, (HashMap) this);
                                break;
                            default:
                                g0.h((m61.h) aHERootView2, (PasskeyRegisterResult) this);
                                break;
                        }
                    }
                });
                if (eVar.f()) {
                    System.out.println((Object) "HomeFlowMonitor::lifecycle--SearchBar: render success");
                    if (eVar.g()) {
                        eVar.a().add("render success");
                    }
                }
            }
        } else {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "592088321")) {
                Object[] objArr2 = new Object[3];
                objArr2[c] = this;
                objArr2[1] = f0VarX;
                objArr2[c2] = aHERootView2;
                iSurgeon3.surgeon$dispatch("592088321", objArr2);
            } else {
                HashMap mapA = android.taobao.windvane.jsbridge.c.a("bizName", "homepage", "subBiz", "homeSearch");
                h hVarA = f0VarX.a();
                mapA.put("errorInfo", hVarA != null ? hVarA.toString() : null);
                StringBuilder sb6 = new StringBuilder();
                h hVarA2 = f0VarX.a();
                if (hVarA2 != null && (arrayList = hVarA2.c) != null) {
                    for (h.a aVar : arrayList) {
                        StringBuilder sb7 = new StringBuilder();
                        sb7.append(aVar != null ? Integer.valueOf(aVar.d).toString() : null);
                        sb7.append(':');
                        sb7.append(aVar != null ? aVar.e : null);
                        sb7.append(';');
                        sb6.append(sb7.toString());
                    }
                }
                mapA.put("errorInfoList", sb6.toString());
                AHETemplateItem aHETemplateItem3 = aHERootView2.getAHETemplateItem();
                String str5 = aHETemplateItem3 != null ? aHETemplateItem3.name : null;
                if (str5 == null) {
                    str5 = InitSecurityBridge.BLANK_STRING;
                }
                mapA.put("templateName", str5);
                AHETemplateItem aHETemplateItem4 = aHERootView2.getAHETemplateItem();
                mapA.put("templateVersion", String.valueOf(aHETemplateItem4 != null ? Long.valueOf(aHETemplateItem4.version) : null));
                AHETemplateItem aHETemplateItem5 = aHERootView2.getAHETemplateItem();
                String str6 = aHETemplateItem5 != null ? aHETemplateItem5.templateUrl : null;
                if (str6 != null) {
                    str3 = str6;
                }
                mapA.put("templateUrl", str3);
                ke.i.u("DX_Render_Error", mapA);
            }
            y51.c cVarB = y51.c.b();
            if (cVarB != null && (iAppConfigA = cVarB.a()) != null && iAppConfigA.isDebug()) {
                String str7 = "Render error: " + f0VarX.a();
                vw.e eVar2 = vw.e.a;
                if (eVar2.f()) {
                    String strC = android.taobao.windvane.embed.a.c("refreshSearchAHEView error :", str7);
                    StringBuilder sb8 = new StringBuilder("HomeFlowMonitor::lifecycle--SearchBar: ");
                    sb8.append("refreshSearchAHEView error :" + str7);
                    System.out.println((Object) sb8.toString());
                    if (eVar2.g()) {
                        eVar2.a().add(strC);
                    }
                }
            }
        }
        aHEngineH.R(aHERootView2, new a());
        vw.e eVar3 = vw.e.a;
        if (eVar3.f()) {
            int iIdentityHashCode = System.identityHashCode(aHERootView2);
            kotlin.text.c.a(16);
            String string2 = Integer.toString(iIdentityHashCode, 16);
            i.e(string2, "toString(this, checkRadix(radix))");
            String strConcat = "Engine.renderTemplate ABOUT_TO_FIRE onRootViewReady rv=".concat(string2);
            StringBuilder sb9 = new StringBuilder("SearchMotion: ");
            int iIdentityHashCode2 = System.identityHashCode(aHERootView2);
            kotlin.text.c.a(16);
            String string3 = Integer.toString(iIdentityHashCode2, 16);
            i.e(string3, "toString(this, checkRadix(radix))");
            sb9.append("Engine.renderTemplate ABOUT_TO_FIRE onRootViewReady rv=".concat(string3));
            System.out.println((Object) sb9.toString());
            if (eVar3.g()) {
                eVar3.a().add(strConcat);
            }
        }
        invoke(aHERootView2);
    }
}
