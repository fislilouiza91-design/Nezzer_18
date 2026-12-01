package com.aliexpress.adc.webview.impl.uc;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Message;
import android.taobao.windvane.extra.uc.WVUCWebView;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.ValueCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import as.g;
import as.h;
import as.j;
import as.k;
import as.l;
import as.m;
import as.n;
import com.alibaba.aliexpresshd.home.splash.y;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.error.ADCError;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.adc.webview.base.WebviewFetchType;
import com.aliexpress.adc.webview.base.WebviewStatusType;
import com.uc.webview.export.DownloadListener;
import es.e;
import fs.b;
import fs.d;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import vp.c;
import vp.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class BaseUCWebview extends WVUCWebView implements g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final d b;
    public b c;
    public f d;
    public boolean e;
    public boolean f;
    public long g;
    public List<String> h;
    public CopyOnWriteArrayList<qq.a> i;
    public final boolean j;

    public class a implements DownloadListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ android.webkit.DownloadListener a;

        public a(android.webkit.DownloadListener downloadListener) {
            this.a = downloadListener;
        }

        public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1916479474")) {
                iSurgeon.surgeon$dispatch("-1916479474", new Object[]{this, str, str2, str3, str4, Long.valueOf(j)});
            } else {
                this.a.onDownloadStart(str, str2, str3, str4, j);
            }
        }
    }

    public BaseUCWebview(Context context) {
        super(context);
        this.b = new d(this);
        this.c = null;
        this.d = null;
        this.e = false;
        this.f = false;
        this.g = 0L;
        this.i = null;
        this.j = AdcConfigManager.a.e("enable_fire_event_opt", false);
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
        if (InstrumentAPI.support(iSurgeon, "1552696359")) {
            return (b) iSurgeon.surgeon$dispatch("1552696359", new Object[]{this});
        }
        if (this.c == null) {
            this.c = new b(getInnerContext(), getCoreView(), this);
        }
        return this.c;
    }

    @Override // as.i
    public void addAdcError(@NonNull ADCError aDCError) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-410021973")) {
            iSurgeon.surgeon$dispatch("-410021973", new Object[]{this, aDCError});
        } else {
            this.b.addAdcError(aDCError);
        }
    }

    @Override // as.i
    public void addInteractionListener(@Nullable j jVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1199004731")) {
            iSurgeon.surgeon$dispatch("1199004731", new Object[]{this, jVar});
        } else {
            getScrollEnhancedHandler().a(jVar);
        }
    }

    @Override // as.g
    public void addJsBridge(@NonNull Object obj, @NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1221147279")) {
            iSurgeon.surgeon$dispatch("1221147279", new Object[]{this, obj, str});
            return;
        }
        if (obj instanceof f) {
            this.d = (f) obj;
        }
        addJavascriptInterface(obj, str);
    }

    @Override // as.i
    public void addPerformance(@NonNull String str, @NonNull String str2, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1345259649")) {
            iSurgeon.surgeon$dispatch("1345259649", new Object[]{this, str, str2, Boolean.valueOf(z)});
        } else {
            this.b.addPerformance(str, str2, z);
        }
    }

    @Override // as.i
    public void addRenderListener(@Nullable k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "845394541")) {
            iSurgeon.surgeon$dispatch("845394541", new Object[]{this, kVar});
        } else {
            this.b.addRenderListener(kVar);
        }
    }

    public boolean coreDispatchTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-672781901")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-672781901", new Object[]{this, motionEvent})).booleanValue();
        }
        getScrollEnhancedHandler().b(motionEvent);
        return super.coreDispatchTouchEvent(motionEvent);
    }

    public boolean coreOverScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1184910529")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1184910529", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8), Boolean.valueOf(z)})).booleanValue();
        }
        getScrollEnhancedHandler().c(i2, i3, i4);
        return super/*com.uc.webview.export.WebView*/.coreOverScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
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
    public void destroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-675293054")) {
            iSurgeon.surgeon$dispatch("-675293054", new Object[]{this});
            return;
        }
        try {
            super.destroy();
            if (getHandler() != null) {
                getHandler().removeCallbacksAndMessages(null);
            }
        } catch (Throwable th) {
            com.aliexpress.adc.utils.d.k(th);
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
        if (InstrumentAPI.support(iSurgeon, "1391997138")) {
            iSurgeon.surgeon$dispatch("1391997138", new Object[]{this, str});
        } else {
            TaskUtil.m(new y(this, str, 2), getHandler(), "evaluateJavaScript");
        }
    }

    public void fireEvent(String str, String str2) {
        boolean zContains = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1039001996")) {
            iSurgeon.surgeon$dispatch("1039001996", new Object[]{this, str, str2});
            return;
        }
        if (!this.e) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1157058602")) {
                zContains = ((Boolean) iSurgeon2.surgeon$dispatch("1157058602", new Object[]{this, str})).booleanValue();
            } else if (this.j && !TextUtils.isEmpty(str)) {
                if (this.h == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("AEDetailNPieceAddedToCart");
                    arrayList.add("AEDefaultCartDataDidUpdate");
                    this.h = AdcConfigManager.a.j("fire_event_opt_event_keys", arrayList);
                }
                zContains = this.h.contains(str);
            }
            if (zContains) {
                if (this.i == null) {
                    this.i = new CopyOnWriteArrayList<>();
                }
                this.i.addIfAbsent(new qq.a(str, str2));
                return;
            }
        }
        super.fireEvent(str, str2);
    }

    @Override // as.i
    @NonNull
    public c getBridgeHolder() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1017740119") ? (c) iSurgeon.surgeon$dispatch("1017740119", new Object[]{this}) : this.b.getBridgeHolder();
    }

    @Override // as.i
    public int getCoreScrollY() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-430218870") ? ((Integer) iSurgeon.surgeon$dispatch("-430218870", new Object[]{this})).intValue() : this.b.getCoreScrollY();
    }

    @NonNull
    public Context getInnerContext() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2023693211") ? (Context) iSurgeon.surgeon$dispatch("-2023693211", new Object[]{this}) : this.b.b();
    }

    @Override // as.g
    @Nullable
    public f getJSBridge() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1209389181") ? (f) iSurgeon.surgeon$dispatch("1209389181", new Object[]{this}) : this.d;
    }

    public long getLoadUrlTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1332863586") ? ((Long) iSurgeon.surgeon$dispatch("1332863586", new Object[]{this})).longValue() : this.g;
    }

    @Override // as.i
    @Nullable
    public as.c getPageView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2037357680") ? (as.c) iSurgeon.surgeon$dispatch("-2037357680", new Object[]{this}) : this.b.getPageView();
    }

    @Override // as.i
    @Nullable
    public k getRenderListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1338554422") ? (k) iSurgeon.surgeon$dispatch("1338554422", new Object[]{this}) : this.b.getRenderListener();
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
        if (InstrumentAPI.support(iSurgeon, "1763180483")) {
            return (View) iSurgeon.surgeon$dispatch("1763180483", new Object[]{this});
        }
        View view = super.getView();
        return view != null ? view : this;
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
    @NonNull
    public View getWebview() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "91470765") ? (View) iSurgeon.surgeon$dispatch("91470765", new Object[]{this}) : this;
    }

    @Override // as.i, cs.b
    @NonNull
    public m getWebviewMonitorInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "599608784") ? (m) iSurgeon.surgeon$dispatch("599608784", new Object[]{this}) : this.b.getWebviewMonitorInfo();
    }

    @Override // as.i
    @NonNull
    public n getWebviewState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1625576341") ? (n) iSurgeon.surgeon$dispatch("1625576341", new Object[]{this}) : this.b.getWebviewState();
    }

    @Override // as.i
    @NonNull
    public k0.g getWvPerformance() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1484042766")) {
            return (k0.g) iSurgeon.surgeon$dispatch("1484042766", new Object[]{this});
        }
        k0.g wvPerformance = super.getWvPerformance();
        return wvPerformance != null ? wvPerformance : new k0.g();
    }

    public boolean handleMessage(Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1827875124")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1827875124", new Object[]{this, message})).booleanValue();
        }
        if (message.what != 65536) {
            return super.handleMessage(message);
        }
        qq.a aVar = (qq.a) message.obj;
        if (!TextUtils.isEmpty(aVar.b()) && !TextUtils.isEmpty(aVar.a())) {
            super.fireEvent(aVar.b(), aVar.a());
        }
        return true;
    }

    public boolean hasAttached() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1653180382") ? ((Boolean) iSurgeon.surgeon$dispatch("-1653180382", new Object[]{this})).booleanValue() : this.f;
    }

    @Override // as.g
    public void injectJsEarly(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-949095651")) {
            iSurgeon.surgeon$dispatch("-949095651", new Object[]{this, str});
        } else {
            super.injectJsEarly(str);
        }
    }

    @Override // as.i
    public boolean isDestroied() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "960538337") ? ((Boolean) iSurgeon.surgeon$dispatch("960538337", new Object[]{this})).booleanValue() : super/*com.uc.webview.export.WebView*/.isDestroied();
    }

    @Override // as.i
    public boolean isUCWeb() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1036930628") ? ((Boolean) iSurgeon.surgeon$dispatch("1036930628", new Object[]{this})).booleanValue() : this.b.isUCWeb();
    }

    @Override // as.g
    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "825258182")) {
            iSurgeon.surgeon$dispatch("825258182", new Object[]{this, str, str2, str3, str4, str5});
        } else {
            super/*com.uc.webview.export.WebView*/.loadDataWithBaseURL(str, str2, str3, str4, str5);
        }
    }

    public void loadHtmlData(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-841307833")) {
            iSurgeon.surgeon$dispatch("-841307833", new Object[]{this, str, str2});
        } else {
            super/*com.uc.webview.export.WebView*/.loadHtmlData(str, str2);
        }
    }

    @Override // as.g
    public void loadUrl(String str, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1048506216")) {
            iSurgeon.surgeon$dispatch("1048506216", new Object[]{this, str, map});
        } else {
            super/*com.uc.webview.export.WebView*/.loadUrl(str, map);
            this.g = System.currentTimeMillis();
        }
    }

    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "140336896")) {
            iSurgeon.surgeon$dispatch("140336896", new Object[]{this});
        } else {
            super.onAttachedToWindow();
        }
    }

    @Override // as.g
    public void onConfigurationChange(@Nullable Configuration configuration) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-896789349")) {
            iSurgeon.surgeon$dispatch("-896789349", new Object[]{this, configuration});
        } else {
            onConfigurationChanged(configuration);
        }
    }

    @Override // as.i
    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1456767489")) {
            iSurgeon.surgeon$dispatch("1456767489", new Object[]{this});
        } else {
            this.b.onDestroy();
        }
    }

    public void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1908270085")) {
            iSurgeon.surgeon$dispatch("1908270085", new Object[]{this});
        } else {
            super.onPause();
        }
    }

    @Override // as.g
    public void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "674616994")) {
            iSurgeon.surgeon$dispatch("674616994", new Object[]{this});
        } else {
            super.onResume();
        }
    }

    @Override // as.g
    public void onStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1951374873")) {
            iSurgeon.surgeon$dispatch("1951374873", new Object[]{this});
        }
    }

    @Override // as.g
    public void onStop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-755539667")) {
            iSurgeon.surgeon$dispatch("-755539667", new Object[]{this});
        }
    }

    @Override // as.g
    public void onVisibilityChange(boolean z) {
        CopyOnWriteArrayList<qq.a> copyOnWriteArrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "351720359")) {
            iSurgeon.surgeon$dispatch("351720359", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        this.e = z;
        if (!z || ((WVUCWebView) this).mHandler == null || (copyOnWriteArrayList = this.i) == null || copyOnWriteArrayList.isEmpty()) {
            return;
        }
        long jG = AdcConfigManager.a.g(100L, "fire_event_opt_interval");
        for (int i = 0; i < this.i.size(); i++) {
            qq.a aVar = this.i.get(i);
            if (!TextUtils.isEmpty(aVar.b()) && !TextUtils.isEmpty(aVar.a())) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 65536;
                messageObtain.obj = aVar;
                ((WVUCWebView) this).mHandler.sendMessageDelayed(messageObtain, ((long) (i + 1)) * jG);
            }
        }
        this.i.clear();
    }

    public void preloadInject(@Nullable String str, @Nullable com.aliexpress.adc.monitor.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-960870161")) {
            iSurgeon.surgeon$dispatch("-960870161", new Object[]{this, str, gVar});
        }
    }

    @Override // as.g
    public void setAttached(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1673591870")) {
            iSurgeon.surgeon$dispatch("1673591870", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.f = z;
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
        if (InstrumentAPI.support(iSurgeon, "-914223577")) {
            iSurgeon.surgeon$dispatch("-914223577", new Object[]{this, context});
            return;
        }
        Context context2 = super/*android.widget.FrameLayout*/.getContext();
        if (context2 instanceof MutableContextWrapper) {
            ((MutableContextWrapper) context2).setBaseContext(context);
        }
    }

    @Override // as.g
    public void setDownloadListener(@Nullable android.webkit.DownloadListener downloadListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1977403386")) {
            iSurgeon.surgeon$dispatch("1977403386", new Object[]{this, downloadListener});
        } else if (downloadListener == null) {
            super/*com.uc.webview.export.WebView*/.setDownloadListener((DownloadListener) null);
        } else {
            super/*com.uc.webview.export.WebView*/.setDownloadListener(new a(downloadListener));
        }
    }

    @Override // as.g
    public void setOnScrollChangeListener(@Nullable l lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "80819055")) {
            iSurgeon.surgeon$dispatch("80819055", new Object[]{this, lVar});
        } else if (lVar != null && Build.VERSION.SDK_INT >= 23) {
            com.google.firebase.messaging.a.b(this, new e(lVar));
            getScrollEnhancedHandler().e(lVar);
        }
    }

    @Override // as.i
    public void setPageView(@NonNull as.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "984648712")) {
            iSurgeon.surgeon$dispatch("984648712", new Object[]{this, cVar});
        } else {
            this.b.setPageView(cVar);
        }
    }

    public void setPreLoad() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1401582087")) {
            iSurgeon.surgeon$dispatch("1401582087", new Object[]{this});
        }
    }

    @Override // as.i
    public void setWebChromeClient(@Nullable as.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1856674604")) {
            iSurgeon.surgeon$dispatch("1856674604", new Object[]{this, dVar});
        } else {
            this.b.setWebChromeClient(dVar);
        }
    }

    @Override // as.i
    public void setWebViewClient(@Nullable h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1609851286")) {
            iSurgeon.surgeon$dispatch("1609851286", new Object[]{this, hVar});
        } else {
            this.b.setWebViewClient(hVar);
        }
    }

    public void setWebviewFetchType(@NonNull WebviewFetchType webviewFetchType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1846047625")) {
            iSurgeon.surgeon$dispatch("1846047625", new Object[]{this, webviewFetchType});
        } else {
            this.b.setWebviewFetchType(webviewFetchType);
        }
    }

    public void setWebviewStatus(@NonNull WebviewStatusType webviewStatusType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-73251423")) {
            iSurgeon.surgeon$dispatch("-73251423", new Object[]{this, webviewStatusType});
        } else {
            this.b.a(webviewStatusType);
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
        if (InstrumentAPI.support(iSurgeon, "-1179296488")) {
            iSurgeon.surgeon$dispatch("-1179296488", new Object[]{this, str, valueCallback});
        } else {
            TaskUtil.m(new Runnable() { // from class: fs.a
                @Override // java.lang.Runnable
                public final void run() {
                    super/*android.taobao.windvane.extra.uc.WVUCWebView*/.evaluateJavascript(str, valueCallback);
                }
            }, getHandler(), "evaluateJavaScript");
        }
    }

    public BaseUCWebview(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new d(this);
        this.c = null;
        this.d = null;
        this.e = false;
        this.f = false;
        this.g = 0L;
        this.i = null;
        this.j = AdcConfigManager.a.e("enable_fire_event_opt", false);
    }

    public BaseUCWebview(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = new d(this);
        this.c = null;
        this.d = null;
        this.e = false;
        this.f = false;
        this.g = 0L;
        this.i = null;
        this.j = AdcConfigManager.a.e("enable_fire_event_opt", false);
    }

    public BaseUCWebview(WVUCWebView.Builder builder) {
        super(builder);
        this.b = new d(this);
        this.c = null;
        this.d = null;
        this.e = false;
        this.f = false;
        this.g = 0L;
        this.i = null;
        this.j = AdcConfigManager.a.e("enable_fire_event_opt", false);
    }
}
