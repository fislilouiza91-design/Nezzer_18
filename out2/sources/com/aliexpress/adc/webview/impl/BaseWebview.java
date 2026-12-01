package com.aliexpress.adc.webview.impl;

import android.content.Context;
import android.taobao.windvane.extra.uc.WVUCWebView;
import android.taobao.windvane.extra.uc.preRender.PreRenderWebView;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.viewpager.widget.ViewPager;
import as.j;
import as.l;
import as.m;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.dev.devtools.pannel.e;
import com.aliexpress.adc.utils.d;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.uc.webview.export.WebSettings;
import cs.b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011JW\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b!\u0010\"J+\u0010(\u001a\u0004\u0018\u00010'2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010%\u001a\u00020\u00122\b\b\u0002\u0010&\u001a\u00020\u0012¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020 H\u0014¢\u0006\u0004\b*\u0010+J\r\u0010-\u001a\u00020,¢\u0006\u0004\b-\u0010.J\r\u00100\u001a\u00020/¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u000102¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020 H\u0016¢\u0006\u0004\b5\u0010+J\u000f\u00106\u001a\u00020 H\u0016¢\u0006\u0004\b6\u0010+J\u000f\u00107\u001a\u00020 H\u0016¢\u0006\u0004\b7\u0010+J\u000f\u00108\u001a\u00020 H\u0016¢\u0006\u0004\b8\u0010+J\u000f\u00109\u001a\u00020 H\u0016¢\u0006\u0004\b9\u0010+J\u0011\u0010:\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b:\u00101¨\u0006;"}, d2 = {"Lcom/aliexpress/adc/webview/impl/BaseWebview;", "Landroid/taobao/windvane/extra/uc/preRender/PreRenderWebView;", "Lcs/b;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/taobao/windvane/extra/uc/WVUCWebView$Builder;", "builder", "(Landroid/taobao/windvane/extra/uc/WVUCWebView$Builder;)V", "Lcom/aliexpress/adc/dev/devtools/pannel/e;", "getTouchTrigger", "()Lcom/aliexpress/adc/dev/devtools/pannel/e;", "Landroid/view/MotionEvent;", "event", InitSecurityBridge.BLANK_STRING, "coreDispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", InitSecurityBridge.BLANK_STRING, "deltaX", "deltaY", "scrollX", "scrollY", "scrollRangeX", "scrollRangeY", "maxOverScrollX", "maxOverScrollY", "isTouchEvent", "coreOverScrollBy", "(IIIIIIIIZ)Z", "Las/j;", "listener", "Lkotlin/l;", "setInteractionListener", "(Las/j;)V", "Landroid/view/View;", "startView", "targetId", "maxDepth", "Landroid/view/ViewGroup;", "findParentViewById", "(Landroid/view/View;II)Landroid/view/ViewGroup;", "onInitWebviewSettings", "()V", "Lcom/alibaba/fastjson/JSONObject;", "getPerformanceInfo", "()Lcom/alibaba/fastjson/JSONObject;", "Las/m;", "getMonitorInfo", "()Las/m;", "Las/l;", "setScrollListener", "(Las/l;)V", "onResume", "onPause", "pauseTimers", "resumeTimers", "destroy", "getWebviewMonitorInfo", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class BaseWebview extends PreRenderWebView implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean e;

    @Nullable
    public j f;

    @Nullable
    public e g;

    @NotNull
    public final m h;

    @Nullable
    public l i;
    public boolean j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BaseWebview(@NotNull Context context) {
        super(context);
        i.f(context, "context");
        m mVar = new m();
        this.h = mVar;
        setWvPerformance(mVar.f());
        setLongClickable(false);
        b();
    }

    public static /* synthetic */ ViewGroup findParentViewById$default(BaseWebview baseWebview, View view, int i, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findParentViewById");
        }
        if ((i3 & 4) != 0) {
            i2 = 10;
        }
        return baseWebview.findParentViewById(view, i, i2);
    }

    private final e getTouchTrigger() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1362900710")) {
            return (e) iSurgeon.surgeon$dispatch("1362900710", new Object[]{this});
        }
        if (!com.aliexpress.adc.utils.j.a.f()) {
            return null;
        }
        if (this.g == null) {
            Context context = ((WVUCWebView) this).context;
            i.e(context, "context");
            this.g = new e(context);
        }
        return this.g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ViewParent a(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-768085712")) {
            return (ViewParent) iSurgeon.surgeon$dispatch("-768085712", new Object[]{this, view});
        }
        ViewParent parent = view.getParent();
        return (!(parent instanceof ViewPager) && (parent instanceof View)) ? a((View) parent) : parent;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1653556314")) {
            iSurgeon.surgeon$dispatch("-1653556314", new Object[]{this});
            return;
        }
        WebSettings settings = getSettings();
        if (settings == null) {
            return;
        }
        settings.setSavePassword(false);
        removeJavascriptInterface("searchBoxJavaBridge_");
        removeJavascriptInterface("accessibility");
        removeJavascriptInterface("accessibilityTraversal");
        try {
            onInitWebviewSettings();
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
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
    public boolean coreDispatchTouchEvent(@NotNull MotionEvent event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-113890691")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-113890691", new Object[]{this, event})).booleanValue();
        }
        i.f(event, "event");
        if (!this.e) {
            j jVar = this.f;
            if (jVar != null) {
                jVar.a();
            }
            this.e = true;
        }
        try {
            if (event.getAction() == 0) {
                ViewPager viewPagerA = a(this);
                ViewPager viewPager = viewPagerA instanceof ViewPager ? viewPagerA : null;
                if (viewPager != null) {
                    viewPager.requestDisallowInterceptTouchEvent(true);
                }
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1594623661")) {
            iSurgeon2.surgeon$dispatch("-1594623661", new Object[]{this, event});
        } else if (event.getAction() == 0 && event.getAction() == 0) {
            try {
                View coreView = getCoreView();
                if (coreView.getScrollY() <= 0) {
                    coreView.scrollTo(0, 1);
                }
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(g.a(th2));
            }
        }
        e touchTrigger = getTouchTrigger();
        if (touchTrigger != null) {
            touchTrigger.b(event);
        }
        return super/*android.taobao.windvane.extra.uc.WVUCWebView*/.coreDispatchTouchEvent(event);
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
    public boolean coreOverScrollBy(int deltaX, int deltaY, int scrollX, int scrollY, int scrollRangeX, int scrollRangeY, int maxOverScrollX, int maxOverScrollY, boolean isTouchEvent) {
        boolean z = true;
        boolean z2 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2135234761")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2135234761", new Object[]{this, Integer.valueOf(deltaX), Integer.valueOf(deltaY), Integer.valueOf(scrollX), Integer.valueOf(scrollY), Integer.valueOf(scrollRangeX), Integer.valueOf(scrollRangeY), Integer.valueOf(maxOverScrollX), Integer.valueOf(maxOverScrollY), Boolean.valueOf(isTouchEvent)})).booleanValue();
        }
        try {
            ViewPager viewPagerA = a(this);
            ViewPager viewPager = viewPagerA instanceof ViewPager ? viewPagerA : null;
            if (viewPager != null) {
                viewPager.requestDisallowInterceptTouchEvent(false);
            }
            l lVar = this.i;
            if (lVar != null) {
                if (deltaY < 0) {
                    z = false;
                    z2 = true;
                }
                lVar.a(scrollX, scrollY, z, z2);
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
        return super/*com.uc.webview.export.WebView*/.coreOverScrollBy(deltaX, deltaY, scrollX, scrollY, scrollRangeX, scrollRangeY, maxOverScrollX, maxOverScrollY, isTouchEvent);
    }

    public void destroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "8733816")) {
            iSurgeon.surgeon$dispatch("8733816", new Object[]{this});
        } else {
            if (this.j) {
                return;
            }
            super/*android.taobao.windvane.extra.uc.WVUCWebView*/.destroy();
            this.j = true;
        }
    }

    @Nullable
    public final ViewGroup findParentViewById(@Nullable View startView, int targetId, int maxDepth) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "126982401")) {
            return (ViewGroup) iSurgeon.surgeon$dispatch("126982401", new Object[]{this, startView, Integer.valueOf(targetId), Integer.valueOf(maxDepth)});
        }
        for (int i = 0; startView != null && i < maxDepth; i++) {
            if (startView.getId() == targetId) {
                if (startView instanceof ViewGroup) {
                    return (ViewGroup) startView;
                }
                return null;
            }
            ViewParent parent = startView.getParent();
            startView = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        }
        return null;
    }

    @NotNull
    public final m getMonitorInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-800193407") ? (m) iSurgeon.surgeon$dispatch("-800193407", new Object[]{this}) : this.h;
    }

    @NotNull
    public final JSONObject getPerformanceInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "618337136")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("618337136", new Object[]{this});
        }
        JSONObject jSONObjectB = this.h.f().b();
        i.e(jSONObjectB, "mMonitorInfo.mPerformance.getPerformanceInfo()");
        return jSONObjectB;
    }

    @Override // cs.b
    @Nullable
    public m getWebviewMonitorInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1841235354") ? (m) iSurgeon.surgeon$dispatch("1841235354", new Object[]{this}) : this.h;
    }

    public void onInitWebviewSettings() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-869189339")) {
            iSurgeon.surgeon$dispatch("-869189339", new Object[]{this});
        }
    }

    public void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1702670341")) {
            iSurgeon.surgeon$dispatch("-1702670341", new Object[]{this});
        } else {
            super/*android.taobao.windvane.extra.uc.WVUCWebView*/.onPause();
            d.n("BaseWebview onPause");
        }
    }

    public void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "404613484")) {
            iSurgeon.surgeon$dispatch("404613484", new Object[]{this});
        } else {
            super/*android.taobao.windvane.extra.uc.WVUCWebView*/.onResume();
            d.n("BaseWebview onResume");
        }
    }

    public void pauseTimers() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1927359054")) {
            iSurgeon.surgeon$dispatch("1927359054", new Object[]{this});
        } else {
            super/*com.uc.webview.export.WebView*/.pauseTimers();
            d.n("BaseWebview pauseTimers");
        }
    }

    public void resumeTimers() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-20286435")) {
            iSurgeon.surgeon$dispatch("-20286435", new Object[]{this});
        } else {
            super/*com.uc.webview.export.WebView*/.resumeTimers();
            d.n("BaseWebview resumeTimers");
        }
    }

    public final void setInteractionListener(@Nullable j listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "583134608")) {
            iSurgeon.surgeon$dispatch("583134608", new Object[]{this, listener});
        } else {
            this.f = listener;
        }
    }

    public final void setScrollListener(@Nullable l listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-911789420")) {
            iSurgeon.surgeon$dispatch("-911789420", new Object[]{this, listener});
        } else {
            this.i = listener;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BaseWebview(@NotNull WVUCWebView.Builder builder) {
        super(builder);
        i.f(builder, "builder");
        m mVar = new m();
        this.h = mVar;
        setWvPerformance(mVar.f());
        setLongClickable(false);
        b();
    }
}
