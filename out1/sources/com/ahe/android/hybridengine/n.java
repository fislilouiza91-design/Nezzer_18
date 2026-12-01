package com.ahe.android.hybridengine;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.p002lifecycle.Lifecycle;
import com.ahe.android.hybridengine.animation.JSMath;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.jscore.jni.JSCache;
import com.ahe.jscore.sdk.AHEEnvironment;
import com.ahe.jscore.sdk.api.AHEModuleClassInfo;
import com.ahe.jscore.sdk.api.ModuleType;
import com.ahe.jscore.sdk.context.AHEJSContext;
import com.ahe.jscore.sdk.module.AHEJSExportManager;
import com.ahe.jscore.sdk.util.UIThreadUtil;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class n extends AHEJSContext {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AHERuntimeContext f5288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5290c;

    static {
        if (AHEEnvironment.isInited()) {
            return;
        }
        AHEEnvironment.init(AHEngine.p());
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [com.ahe.android.hybridengine.AHEJSContextWrapper$1] */
    public n(Context context, AHEJSContext.Builder builder) {
        super(context, builder);
        this.f5289b = false;
        this.f5290c = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "105088920")) {
            iSurgeon.surgeon$dispatch("105088920", new Object[]{this, context});
        } else if (context instanceof FragmentActivity) {
            UIThreadUtil.runOnUiThread(new m(context, new androidx.p002lifecycle.v() { // from class: com.ahe.android.hybridengine.AHEJSContextWrapper$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // androidx.p002lifecycle.v
                public final void r(@NonNull androidx.p002lifecycle.x xVar, @NonNull Lifecycle.Event event) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "53260521")) {
                        iSurgeon2.surgeon$dispatch("53260521", new Object[]{this, xVar, event});
                    } else if (event == Lifecycle.Event.ON_DESTROY) {
                        super/*com.ahe.jscore.sdk.context.AHEJSContext*/.onDestroy();
                    }
                }
            }));
        }
    }

    public final AHERuntimeContext b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "380286962") ? (AHERuntimeContext) iSurgeon.surgeon$dispatch("380286962", new Object[]{this}) : this.f5288a;
    }

    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-454752636")) {
            return (String) iSurgeon.surgeon$dispatch("-454752636", new Object[]{this});
        }
        AHERuntimeContext aHERuntimeContext = this.f5288a;
        if (aHERuntimeContext != null && aHERuntimeContext.k() != null) {
            AHETemplateItem aHETemplateItemK = this.f5288a.k();
            byte[] bArrA = m5.b.b().a(aHETemplateItemK.getIdentifier());
            if (bArrA == null) {
                m5.b.a aVar = new m5.b.a(this.f5288a, true);
                aVar.run();
                b5.a.p("主线程加载 " + aHETemplateItemK.getIdentifier() + " 的js文件");
                byte[] bArrA2 = aVar.a();
                if (bArrA2 != null) {
                    m5.b.b().c(this.f5288a.k().getIdentifier(), aVar.a());
                }
                bArrA = bArrA2;
            }
            if (bArrA != null) {
                return new String(bArrA);
            }
        }
        return null;
    }

    @Override // com.ahe.jscore.sdk.context.AHEJSContext
    public final void callJSGlobalFunction(String str, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-276003076")) {
            iSurgeon.surgeon$dispatch("-276003076", new Object[]{this, str, objArr});
        } else {
            callJSGlobalFunction(str, null, objArr);
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1551398375")) {
            iSurgeon.surgeon$dispatch("-1551398375", new Object[]{this});
            return;
        }
        if (this.f5290c || !this.f5289b) {
            return;
        }
        registerConstant("PI", String.valueOf(3.141592653589793d));
        registerConstant("E", String.valueOf(2.718281828459045d));
        AHEModuleClassInfo aHEModuleClassInfoCollectAHEModuleClassInfo = AHEJSExportManager.INSTANCE.collectAHEModuleClassInfo(JSMath.class);
        if (aHEModuleClassInfoCollectAHEModuleClassInfo == null) {
            return;
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        if (aHEModuleClassInfoCollectAHEModuleClassInfo.getModuleType() == ModuleType.NORMAL) {
            try {
                map.put(aHEModuleClassInfoCollectAHEModuleClassInfo.getName(), aHEModuleClassInfoCollectAHEModuleClassInfo.getClazz().newInstance());
                map2.put(aHEModuleClassInfoCollectAHEModuleClassInfo.getName(), JSCache.getInstance().fetchJSClass(aHEModuleClassInfoCollectAHEModuleClassInfo.getClazz()));
                if (!map.isEmpty() && !map2.isEmpty()) {
                    this.mJsContext.registerClasses(map2);
                    this.mJsContext.setProperties(map);
                }
                this.f5290c = true;
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public final void e(AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "548313776")) {
            iSurgeon.surgeon$dispatch("548313776", new Object[]{this, aHERuntimeContext});
        } else {
            this.f5288a = aHERuntimeContext;
        }
    }

    @Override // com.ahe.jscore.sdk.context.AHEJSContext
    public final void evaluateJavaScript(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1312105403")) {
            iSurgeon.surgeon$dispatch("1312105403", new Object[]{this, str, str2});
        } else {
            this.f5289b = true;
            super.evaluateJavaScript(str, str2);
        }
    }

    @Override // com.ahe.jscore.sdk.context.AHEJSContext
    public final void callJSGlobalFunction(String str, AHEJSContext.GlobalFunctionCallback globalFunctionCallback, Object... objArr) {
        String strC;
        AHERuntimeContext aHERuntimeContext;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1405114612")) {
            iSurgeon.surgeon$dispatch("-1405114612", new Object[]{this, str, globalFunctionCallback, objArr});
            return;
        }
        if (!this.f5289b && (strC = c()) != null && (aHERuntimeContext = this.f5288a) != null && aHERuntimeContext.k() != null) {
            evaluateJavaScript(strC, this.f5288a.k().getIdentifier());
        }
        if (this.f5289b) {
            super.callJSGlobalFunction(str, globalFunctionCallback, objArr);
        }
    }
}
