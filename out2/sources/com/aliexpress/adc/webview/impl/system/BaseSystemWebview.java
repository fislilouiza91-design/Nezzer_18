package com.aliexpress.adc.webview.impl.system;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.MutableContextWrapper;
import android.content.res.Configuration;
import android.os.Build;
import android.taobao.windvane.jsbridge.WVBridgeEngine;
import android.taobao.windvane.webview.WVWebView;
import android.view.View;
import android.webkit.ValueCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import as.d;
import as.g;
import as.h;
import as.j;
import as.m;
import as.n;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.error.ADCError;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.adc.webview.base.WebviewFetchType;
import com.aliexpress.adc.webview.base.WebviewStatusType;
import com.aliexpress.android.placeorder.repo.l;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import es.c;
import es.e;
import es.i;
import es.k;
import fs.b;
import java.util.Map;
import vp.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class BaseSystemWebview extends WVWebView implements g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final i o;
    public b p;
    public final StringBuilder q;
    public f r;
    public boolean s;
    public long t;

    /* JADX WARN: Multi-variable type inference failed */
    public BaseSystemWebview(Context context) {
        super(context);
        this.o = new i(this);
        this.p = null;
        this.q = new StringBuilder("javascript:");
        this.s = false;
        this.t = 0L;
        new c(getContext(), this).a();
        addJavascriptInterface(new WVBridgeEngine(new k(this)), "__windvane__");
        injectJsEarly("(function(f){try{if(f.__windvane__.nativeCall){var h=f.__windvane__||(f.__windvane__={});var c=\"wvapi:\"+(Math.floor(Math.random()*(1<<16))),a=0,b={},g=function(j){if(j&&typeof j==\"string\"){try{return JSON.parse(j)}catch(i){return{ret:\"HY_RESULT_PARSE_ERROR\"}}}else{return j||{}}};h.call=function(i,m,l,e,k){if(typeof l!=\"function\"){l=null}if(typeof e!=\"function\"){e=null}var j=c+(a++);b[j]={s:l,f:e,};if(k>0){b[j].t=setTimeout(function(){h.onFailure(j,{ret:\"HY_TIMEOUT\"})},k)}if(!m){m={}}if(typeof m!=\"string\"){m=JSON.stringify(m)}f.__windvane__.nativeCall(i,m,j,location.href)};h.find=function(i,j){var e=b[i]||{};if(e.t){clearTimeout(e.t);delete e.t}if(!j){delete b[i]}return e};h.onSuccess=function(j,e,k){var i=h.find(j,k).s;if(i){i(g(e))}};h.onFailure=function(j,e){var i=h.find(j,false).f;if(i){i(g(e))}}}}catch(d){}})(window);");
    }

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
    private b getScrollEnhancedHandler() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1392834777")) {
            return (b) iSurgeon.surgeon$dispatch("-1392834777", new Object[]{this});
        }
        if (this.p == null) {
            this.p = new b(getInnerContext(), this, this);
        }
        return this.p;
    }

    @Override // as.i
    public void addAdcError(@NonNull ADCError aDCError) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1521537707")) {
            iSurgeon.surgeon$dispatch("1521537707", new Object[]{this, aDCError});
        } else {
            this.o.addAdcError(aDCError);
        }
    }

    @Override // as.i
    public void addInteractionListener(@Nullable j jVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1270849339")) {
            iSurgeon.surgeon$dispatch("1270849339", new Object[]{this, jVar});
        } else {
            getScrollEnhancedHandler().a(jVar);
        }
    }

    @Override // as.g
    @SuppressLint({"JavascriptInterface"})
    public void addJsBridge(@NonNull Object obj, @NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-220676721")) {
            iSurgeon.surgeon$dispatch("-220676721", new Object[]{this, obj, str});
            return;
        }
        if (obj instanceof f) {
            this.r = (f) obj;
        }
        addJavascriptInterface(obj, str);
    }

    @Override // as.i
    public void addPerformance(@NonNull String str, @NonNull String str2, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1866134655")) {
            iSurgeon.surgeon$dispatch("-1866134655", new Object[]{this, str, str2, Boolean.valueOf(z)});
        } else {
            this.o.addPerformance(str, str2, z);
        }
    }

    @Override // as.i
    public void addRenderListener(@Nullable as.k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2070694547")) {
            iSurgeon.surgeon$dispatch("-2070694547", new Object[]{this, kVar});
        } else {
            this.o.addRenderListener(kVar);
        }
    }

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
    public void clearCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1773007239")) {
            iSurgeon.surgeon$dispatch("-1773007239", new Object[]{this});
        } else {
            clearCache(true);
        }
    }

    @Override // as.g
    public void destroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "835607426")) {
            iSurgeon.surgeon$dispatch("835607426", new Object[]{this});
        } else {
            super.destroy();
        }
    }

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
    @Override // as.g
    public void evaluateJavaScript(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-142832174")) {
            iSurgeon.surgeon$dispatch("-142832174", new Object[]{this, str});
        } else if (str != null) {
            TaskUtil.m(new l(this, str), getHandler(), "evaluateJavaScript");
        }
    }

    @Override // as.i
    @NonNull
    public vp.c getBridgeHolder() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "766548055") ? (vp.c) iSurgeon.surgeon$dispatch("766548055", new Object[]{this}) : this.o.getBridgeHolder();
    }

    @Override // as.i
    public int getCoreScrollY() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-92045686") ? ((Integer) iSurgeon.surgeon$dispatch("-92045686", new Object[]{this})).intValue() : this.o.getCoreScrollY();
    }

    @Override // as.g
    @NonNull
    public String getInjectJS() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "853287412") ? (String) iSurgeon.surgeon$dispatch("853287412", new Object[]{this}) : this.q.toString();
    }

    @NonNull
    public Context getInnerContext() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1901893787") ? (Context) iSurgeon.surgeon$dispatch("-1901893787", new Object[]{this}) : this.o.b();
    }

    @Override // as.g
    @Nullable
    public f getJSBridge() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1101435523") ? (f) iSurgeon.surgeon$dispatch("-1101435523", new Object[]{this}) : this.r;
    }

    public long getLoadUrlTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1671036770") ? ((Long) iSurgeon.surgeon$dispatch("1671036770", new Object[]{this})).longValue() : this.t;
    }

    @Override // as.i
    @Nullable
    public as.c getPageView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-105798000") ? (as.c) iSurgeon.surgeon$dispatch("-105798000", new Object[]{this}) : this.o.getPageView();
    }

    @Override // as.i
    @Nullable
    public as.k getRenderListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-972270282") ? (as.k) iSurgeon.surgeon$dispatch("-972270282", new Object[]{this}) : this.o.getRenderListener();
    }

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
    @Override // as.g
    @Nullable
    public String getUserAgentString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "988612487") ? (String) iSurgeon.surgeon$dispatch("988612487", new Object[]{this}) : getSettings().getUserAgentString();
    }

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
    @Override // as.g
    @NonNull
    public View getView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-877935933") ? (View) iSurgeon.surgeon$dispatch("-877935933", new Object[]{this}) : this;
    }

    @NonNull
    public View getWebview() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1901782867") ? (View) iSurgeon.surgeon$dispatch("-1901782867", new Object[]{this}) : this.o.getWebview();
    }

    @Override // as.i, cs.b
    @NonNull
    public m getWebviewMonitorInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "395160272") ? (m) iSurgeon.surgeon$dispatch("395160272", new Object[]{this}) : this.o.getWebviewMonitorInfo();
    }

    @Override // as.i
    @NonNull
    public n getWebviewState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1164030101") ? (n) iSurgeon.surgeon$dispatch("1164030101", new Object[]{this}) : this.o.getWebviewState();
    }

    @Override // as.i
    @NonNull
    public k0.g getWvPerformance() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1022047502") ? (k0.g) iSurgeon.surgeon$dispatch("1022047502", new Object[]{this}) : this.o.getWvPerformance();
    }

    public boolean hasAttached() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1988852514") ? ((Boolean) iSurgeon.surgeon$dispatch("1988852514", new Object[]{this})).booleanValue() : this.s;
    }

    @Override // as.g
    public void injectJsEarly(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "249787933")) {
            iSurgeon.surgeon$dispatch("249787933", new Object[]{this, str});
            return;
        }
        if (str == null || str.isEmpty()) {
            return;
        }
        if (str.startsWith("javascript:")) {
            str = str.replace("javascript:", InitSecurityBridge.BLANK_STRING);
        }
        StringBuilder sb = this.q;
        sb.append(str);
        sb.append(";\n");
    }

    @Override // as.i
    public boolean isDestroied() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "307603937") ? ((Boolean) iSurgeon.surgeon$dispatch("307603937", new Object[]{this})).booleanValue() : this.o.isDestroied();
    }

    @Override // as.i
    public boolean isUCWeb() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1747136188")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1747136188", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @Override // as.g
    public void loadUrl(String str, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "529321064")) {
            iSurgeon.surgeon$dispatch("529321064", new Object[]{this, str, map});
        } else {
            super.loadUrl(str, map);
            this.t = System.currentTimeMillis();
        }
    }

    @Override // as.g
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1145535552")) {
            iSurgeon.surgeon$dispatch("-1145535552", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), intent});
        }
    }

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
    @Override // as.g
    public void onConfigurationChange(@Nullable Configuration configuration) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1774194277")) {
            iSurgeon.surgeon$dispatch("-1774194277", new Object[]{this, configuration});
        } else {
            super/*android.webkit.WebView*/.onConfigurationChanged(configuration);
        }
    }

    @Override // as.i
    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1733182721")) {
            iSurgeon.surgeon$dispatch("1733182721", new Object[]{this});
        } else {
            this.o.onDestroy();
        }
    }

    @Override // as.g
    public void onStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-832691943")) {
            iSurgeon.surgeon$dispatch("-832691943", new Object[]{this});
        }
    }

    @Override // as.g
    public void onStop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1953726931")) {
            iSurgeon.surgeon$dispatch("-1953726931", new Object[]{this});
        }
    }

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
    @Override // as.g
    public void onVisibilityChange(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-698820953")) {
            iSurgeon.surgeon$dispatch("-698820953", new Object[]{this, Boolean.valueOf(z)});
        } else if (z) {
            super/*android.webkit.WebView*/.onVisibilityChanged(this, 0);
        } else {
            super/*android.webkit.WebView*/.onVisibilityChanged(this, 8);
        }
    }

    public void preloadInject(@Nullable String str, @Nullable com.aliexpress.adc.monitor.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1108403695")) {
            iSurgeon.surgeon$dispatch("1108403695", new Object[]{this, str, gVar});
        }
    }

    @Override // as.g
    public void setAttached(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1387505346")) {
            iSurgeon.surgeon$dispatch("-1387505346", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.s = z;
        }
    }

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
    @Override // as.g
    public void setContext(@NonNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2072112857")) {
            iSurgeon.surgeon$dispatch("-2072112857", new Object[]{this, context});
            return;
        }
        Context context2 = super/*android.webkit.WebView*/.getContext();
        if (context2 instanceof MutableContextWrapper) {
            ((MutableContextWrapper) context2).setBaseContext(context);
        }
    }

    @Override // as.g
    public void setOnScrollChangeListener(@Nullable as.l lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-196200849")) {
            iSurgeon.surgeon$dispatch("-196200849", new Object[]{this, lVar});
        } else {
            if (lVar == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 23) {
                setOnScrollChangeListener(new e(lVar));
            }
            getScrollEnhancedHandler().e(lVar);
        }
    }

    @Override // as.i
    public void setPageView(@NonNull as.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "733456648")) {
            iSurgeon.surgeon$dispatch("733456648", new Object[]{this, cVar});
        } else {
            this.o.setPageView(cVar);
        }
    }

    public void setPreLoad() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1380519687")) {
            iSurgeon.surgeon$dispatch("1380519687", new Object[]{this});
        }
    }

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
    public void setUserAgentString(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "864029391")) {
            iSurgeon.surgeon$dispatch("864029391", new Object[]{this, str});
        } else {
            getSettings().setUserAgentString(str);
        }
    }

    @Override // as.i
    public void setWebChromeClient(@Nullable d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1652226092")) {
            iSurgeon.surgeon$dispatch("1652226092", new Object[]{this, dVar});
        } else {
            this.o.setWebChromeClient(dVar);
        }
    }

    @Override // as.i
    public void setWebViewClient(@Nullable h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-595902826")) {
            iSurgeon.surgeon$dispatch("-595902826", new Object[]{this, hVar});
        } else {
            this.o.setWebViewClient(hVar);
        }
    }

    @Override // as.i
    public void setWebviewFetchType(@NonNull WebviewFetchType webviewFetchType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-196888951")) {
            iSurgeon.surgeon$dispatch("-196888951", new Object[]{this, webviewFetchType});
        } else {
            this.o.setWebviewFetchType(webviewFetchType);
        }
    }

    public void setWebviewStatus(@NonNull WebviewStatusType webviewStatusType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1305626785")) {
            iSurgeon.surgeon$dispatch("1305626785", new Object[]{this, webviewStatusType});
        } else {
            this.o.a(webviewStatusType);
        }
    }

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
    @Override // as.g
    public void evaluateJavaScript(@Nullable final String str, @Nullable final ValueCallback<String> valueCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "804846104")) {
            iSurgeon.surgeon$dispatch("804846104", new Object[]{this, str, valueCallback});
        } else if (str != null) {
            TaskUtil.m(new Runnable() { // from class: es.f
                @Override // java.lang.Runnable
                public final void run() {
                    super/*android.taobao.windvane.webview.WVWebView*/.evaluateJavascript(str, valueCallback);
                }
            }, getHandler(), "evaluateJavaScript");
        }
    }
}
