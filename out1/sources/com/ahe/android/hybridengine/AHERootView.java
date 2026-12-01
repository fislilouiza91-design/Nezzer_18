package com.ahe.android.hybridengine;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.p002lifecycle.Lifecycle;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.ahe.android.hybridengine.model.AHEPools;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.util.DebugInfoHelper;
import com.ahe.android.hybridengine.view.AHENativeFrameLayout;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.recycler.nested.AHENestedScrollerView;
import com.ahe.jscore.sdk.context.AHEJSContext;
import com.ahe.jscore.sdk.module.AHEJSConstants;
import com.ahe.jscore.sdk.module.AHEJSExportManager;
import com.ahe.jscore.sdk.pool.AHEHandlerThread;
import com.ahe.jscore.sdk.pool.AHEWorkThreadManager;
import com.ahe.jscore.sdk.pool.ThreadIndexHolder;
import com.ahe.jscore.sdk.util.DebugUtil;
import com.ahe.jscore.sdk.util.LogUtil;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHERootView extends AHENativeFrameLayout implements AHEPools.AHEPoolItem, ThreadIndexHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int AHE_ROOT_VIEW_DRAW = 4;
    public static final int AHE_ROOT_VIEW_LAYOUT = 2;
    public static final int AHE_ROOT_VIEW_MEASURE = 1;
    AHENestedScrollerView AHENestedScrollerView;
    WeakReference<com.ahe.android.hybridengine.animation.a> aheAnimationManagerWeakReference;
    List<AHEWidgetNode> aheAnimationWidgets;
    List<AHEWidgetNode> animationWidgets;
    WeakReference<k4.a> bindingXManagerWeakReference;
    JSONObject data;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4850e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AHERuntimeContext f4851f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4852g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4853h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final DebugInfoHelper f4854i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public HashMap f4855j;
    n jsContextWrapper;
    Map<String, o4.g> lazyMap;
    Map<String, Object> lazyValue;
    AHETemplateItem mTemplateItem;
    int parentHeightSpec;
    int parentWidthSpec;
    a rootViewLifeCycle;
    protected int trackState;
    Handler workHandler;
    AHEHandlerThread workThread;

    public static abstract class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a(int i10, AHERootView aHERootView) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1029048545")) {
                iSurgeon.surgeon$dispatch("1029048545", new Object[]{this, aHERootView, Integer.valueOf(i10)});
                return;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-246641603")) {
                iSurgeon2.surgeon$dispatch("-246641603", new Object[]{this, Integer.valueOf(i10)});
            }
        }

        public void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1473567646")) {
                iSurgeon.surgeon$dispatch("1473567646", new Object[]{this});
            }
        }

        public void c(AHERootView aHERootView) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1602970502")) {
                iSurgeon.surgeon$dispatch("-1602970502", new Object[]{this, aHERootView});
            } else {
                b();
            }
        }

        public void d() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2144715585")) {
                iSurgeon.surgeon$dispatch("2144715585", new Object[]{this});
            }
        }

        public void e(AHERootView aHERootView) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-871479203")) {
                iSurgeon.surgeon$dispatch("-871479203", new Object[]{this, aHERootView});
            } else {
                d();
            }
        }

        public final void f(AHERootView aHERootView) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1384810856")) {
                iSurgeon.surgeon$dispatch("1384810856", new Object[]{this, aHERootView});
                return;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-252136948")) {
                iSurgeon2.surgeon$dispatch("-252136948", new Object[]{this});
            }
        }

        public final void g(AHERootView aHERootView) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "918935271")) {
                iSurgeon.surgeon$dispatch("918935271", new Object[]{this, aHERootView});
                return;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1156103755")) {
                iSurgeon2.surgeon$dispatch("1156103755", new Object[]{this});
            }
        }

        public void h(@NonNull View view, int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-961212852")) {
                iSurgeon.surgeon$dispatch("-961212852", new Object[]{this, view, Integer.valueOf(i10)});
            }
        }

        public void i(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "695017720")) {
                iSurgeon.surgeon$dispatch("695017720", new Object[]{this, Integer.valueOf(i10)});
            }
        }

        public void j(int i10, AHERootView aHERootView) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1740012580")) {
                iSurgeon.surgeon$dispatch("-1740012580", new Object[]{this, aHERootView, Integer.valueOf(i10)});
            } else {
                i(i10);
            }
        }
    }

    public AHERootView(@NonNull Context context) {
        super(context);
        this.workThread = null;
        this.workHandler = null;
        this.f4852g = -1;
        this.f4853h = false;
        if (this.f4854i == null && DebugUtil.isDebuggable()) {
            DebugInfoHelper debugInfoHelper = new DebugInfoHelper();
            this.f4854i = debugInfoHelper;
            debugInfoHelper.b(context, this);
        }
    }

    public void _addAnimationWidget(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1168490523")) {
            iSurgeon.surgeon$dispatch("-1168490523", new Object[]{this, aHEWidgetNode});
            return;
        }
        if (aHEWidgetNode == null) {
            return;
        }
        if (this.animationWidgets == null) {
            this.animationWidgets = new ArrayList();
        }
        if (this.animationWidgets.contains(aHEWidgetNode)) {
            return;
        }
        this.animationWidgets.add(aHEWidgetNode);
    }

    public void _clearAnimationWidgets() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-715339558")) {
            iSurgeon.surgeon$dispatch("-715339558", new Object[]{this});
        } else {
            this.animationWidgets = new ArrayList();
        }
    }

    public boolean _containAnimationWidget(AHEWidgetNode aHEWidgetNode) {
        List<AHEWidgetNode> list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "126967062")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("126967062", new Object[]{this, aHEWidgetNode})).booleanValue();
        }
        if (aHEWidgetNode == null || (list = this.animationWidgets) == null || list.size() == 0) {
            return false;
        }
        return this.animationWidgets.contains(aHEWidgetNode);
    }

    public List<AHEWidgetNode> _getAnimationWidgets() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-165923402") ? (List) iSurgeon.surgeon$dispatch("-165923402", new Object[]{this}) : this.animationWidgets;
    }

    public void _removeAnimationWidget(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-81505784")) {
            iSurgeon.surgeon$dispatch("-81505784", new Object[]{this, aHEWidgetNode});
            return;
        }
        List<AHEWidgetNode> list = this.animationWidgets;
        if (list == null) {
            return;
        }
        list.remove(aHEWidgetNode);
    }

    public final void a(int i10, Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-890860504")) {
            iSurgeon.surgeon$dispatch("-890860504", new Object[]{this, Integer.valueOf(i10), th2});
            return;
        }
        n4.a.b(th2);
        String str = getBindingXManager() != null ? getBindingXManager().f4913b : null;
        if (TextUtils.isEmpty(str)) {
            str = "AHE";
        }
        AHEAppMonitor.k(str, getAHETemplateItem(), AHEJSConstants.MODULE_NATIVE, "native_crash", i10, n4.a.a(th2));
    }

    public void addAHEAnimationWidget(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1857377386")) {
            iSurgeon.surgeon$dispatch("1857377386", new Object[]{this, aHEWidgetNode});
            return;
        }
        if (aHEWidgetNode == null) {
            return;
        }
        if (this.aheAnimationWidgets == null) {
            this.aheAnimationWidgets = new ArrayList();
        }
        if (this.aheAnimationWidgets.contains(aHEWidgetNode)) {
            return;
        }
        this.aheAnimationWidgets.add(aHEWidgetNode);
    }

    public void addLazyComponent(Integer num, j5.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1401774956")) {
            iSurgeon.surgeon$dispatch("-1401774956", new Object[]{this, num, aVar});
            return;
        }
        if (this.f4855j == null) {
            this.f4855j = new HashMap();
        }
        this.f4855j.put(num, aVar);
    }

    public void bindActivityLifeCycle(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-998164177")) {
            iSurgeon.surgeon$dispatch("-998164177", new Object[]{this, context});
            return;
        }
        if (!this.f4853h && context != null && m4.a.s() && (context instanceof FragmentActivity)) {
            ((FragmentActivity) context).getLifecycle().a(new androidx.p002lifecycle.v() { // from class: com.ahe.android.hybridengine.AHERootView.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // androidx.p002lifecycle.v
                public final void r(@NonNull androidx.p002lifecycle.x xVar, @NonNull Lifecycle.Event event) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1444491997")) {
                        iSurgeon2.surgeon$dispatch("-1444491997", new Object[]{this, xVar, event});
                        return;
                    }
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        AHERootView aHERootView = AHERootView.this;
                        if (aHERootView.workHandler != null) {
                            try {
                                AHEWorkThreadManager.getInstance().releaseThread(aHERootView.f4852g, aHERootView.workHandler);
                                aHERootView.workHandler = null;
                            } catch (Throwable th2) {
                                aHERootView.a(234001, th2);
                            }
                        }
                    }
                }
            });
            this.f4853h = true;
        }
    }

    public void clearAHEAnimationWidget() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1119389504")) {
            iSurgeon.surgeon$dispatch("-1119389504", new Object[]{this});
            return;
        }
        List<AHEWidgetNode> list = this.aheAnimationWidgets;
        if (list != null) {
            list.clear();
        }
    }

    public void clearLazy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-344632394")) {
            iSurgeon.surgeon$dispatch("-344632394", new Object[]{this});
            return;
        }
        Map<String, Object> map = this.lazyValue;
        if (map != null) {
            map.clear();
        }
        Map<String, o4.g> map2 = this.lazyMap;
        if (map2 != null) {
            map2.clear();
        }
    }

    public boolean containAnimationWidget(AHEWidgetNode aHEWidgetNode) {
        List<AHEWidgetNode> list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "509084027")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("509084027", new Object[]{this, aHEWidgetNode})).booleanValue();
        }
        if (aHEWidgetNode == null || (list = this.aheAnimationWidgets) == null || list.size() == 0) {
            return false;
        }
        return this.aheAnimationWidgets.contains(aHEWidgetNode);
    }

    public void declareLazy(String str, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1787190241")) {
            iSurgeon.surgeon$dispatch("-1787190241", new Object[]{this, str, obj});
            return;
        }
        if (this.lazyMap == null) {
            this.lazyMap = new ConcurrentHashMap();
        }
        if (!(obj instanceof o4.g) || this.lazyMap.containsKey(str)) {
            return;
        }
        this.lazyMap.put(str, (o4.g) obj);
    }

    @Override // com.ahe.android.hybridengine.view.AHENativeFrameLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        AHERuntimeContext aHERuntimeContext;
        g gVarV;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "144044976")) {
            iSurgeon.surgeon$dispatch("144044976", new Object[]{this, canvas});
            return;
        }
        try {
            long jNanoTime = System.nanoTime();
            super.dispatchDraw(canvas);
            if ((this.trackState & 4) == 4 || !needTrack()) {
                return;
            }
            this.trackState |= 4;
            long jNanoTime2 = System.nanoTime();
            updateConsumeTime(jNanoTime, "nativeDrawTime", true);
            double dNanoTime = (System.nanoTime() - jNanoTime2) / 1000000.0f;
            u5.f fVar = u5.f.f16403a;
            if (fVar.d()) {
                fVar.g("RenderPipeline", "update costTime: " + dNanoTime);
            }
            if (getLazyComponents() == null || (aHERuntimeContext = this.f4851f) == null || (gVarV = aHERuntimeContext.v()) == null || gVarV.e() == null) {
                return;
            }
            gVarV.e().d0(this);
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchWindowVisibilityChanged(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "887180292")) {
            iSurgeon.surgeon$dispatch("887180292", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        try {
            super.dispatchWindowVisibilityChanged(i10);
            a aVar = this.rootViewLifeCycle;
            if (aVar != null) {
                aVar.a(i10, this);
            }
        } catch (Throwable th2) {
            a(210007, th2);
        }
    }

    public Handler findWorkHandler() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2058118063")) {
            return (Handler) iSurgeon.surgeon$dispatch("2058118063", new Object[]{this});
        }
        if (this.workHandler == null || this.workThread == null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-671022104")) {
                iSurgeon2.surgeon$dispatch("-671022104", new Object[]{this});
            } else if (this.workThread == null && this.workHandler == null) {
                this.workThread = AHEWorkThreadManager.getInstance().acquireThread(this);
                this.workHandler = new Handler(this.workThread.getLooper());
            }
        }
        return this.workHandler;
    }

    public com.ahe.android.hybridengine.animation.a getAHEAnimationManager() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2058455239")) {
            return (com.ahe.android.hybridengine.animation.a) iSurgeon.surgeon$dispatch("-2058455239", new Object[]{this});
        }
        WeakReference<com.ahe.android.hybridengine.animation.a> weakReference = this.aheAnimationManagerWeakReference;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public AHENestedScrollerView getAHENestedScrollerView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-577433805")) {
            return (AHENestedScrollerView) iSurgeon.surgeon$dispatch("-577433805", new Object[]{this});
        }
        if (this.AHENestedScrollerView == null) {
            this.AHENestedScrollerView = new AHENestedScrollerView(getContext());
        }
        return this.AHENestedScrollerView;
    }

    public AHETemplateItem getAHETemplateItem() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1140633760") ? (AHETemplateItem) iSurgeon.surgeon$dispatch("-1140633760", new Object[]{this}) : this.mTemplateItem;
    }

    public List<AHEWidgetNode> getAheAnimationWidgets() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "433873991") ? (List) iSurgeon.surgeon$dispatch("433873991", new Object[]{this}) : this.aheAnimationWidgets;
    }

    public k4.a getBindingXManager() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1031091856")) {
            return (k4.a) iSurgeon.surgeon$dispatch("-1031091856", new Object[]{this});
        }
        WeakReference<k4.a> weakReference = this.bindingXManagerWeakReference;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public JSONObject getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1903171127") ? (JSONObject) iSurgeon.surgeon$dispatch("1903171127", new Object[]{this}) : this.data;
    }

    public o4.g getDeclareLazy(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-12509354")) {
            return (o4.g) iSurgeon.surgeon$dispatch("-12509354", new Object[]{this, str});
        }
        Map<String, o4.g> map = this.lazyMap;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    public AHEWidgetNode getExpandWidgetNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-559321625") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-559321625", new Object[]{this}) : (AHEWidgetNode) getTag(2131362120);
    }

    public AHEWidgetNode getFlattenWidgetNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1490163291") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1490163291", new Object[]{this}) : (AHEWidgetNode) getTag(AHEWidgetNode.TAG_WIDGET_NODE);
    }

    public n getJSContextWrapper() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-197780808") ? (n) iSurgeon.surgeon$dispatch("-197780808", new Object[]{this}) : this.jsContextWrapper;
    }

    @Override // com.ahe.android.hybridengine.model.AHEPools.AHEPoolItem
    public Object getKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1444694216") ? iSurgeon.surgeon$dispatch("1444694216", new Object[]{this}) : this.data;
    }

    public Map<Integer, j5.a> getLazyComponents() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-750705652") ? (Map) iSurgeon.surgeon$dispatch("-750705652", new Object[]{this}) : this.f4855j;
    }

    public Map<String, o4.g> getLazyMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "341694102") ? (Map) iSurgeon.surgeon$dispatch("341694102", new Object[]{this}) : this.lazyMap;
    }

    public Object getLazyValue(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "820093756")) {
            return iSurgeon.surgeon$dispatch("820093756", new Object[]{this, str});
        }
        Map<String, Object> map = this.lazyValue;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    public int getPosition() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "427316011") ? ((Integer) iSurgeon.surgeon$dispatch("427316011", new Object[]{this})).intValue() : this.f4850e;
    }

    @Override // com.ahe.jscore.sdk.pool.ThreadIndexHolder
    public int getThreadIndex() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1752962956") ? ((Integer) iSurgeon.surgeon$dispatch("-1752962956", new Object[]{this})).intValue() : this.f4852g;
    }

    public boolean hasAHERootViewLifeCycle() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-353025476")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-353025476", new Object[]{this})).booleanValue();
        }
        return this.rootViewLifeCycle != null;
    }

    public void initJSWrapperContext(AHETemplateItem aHETemplateItem, AHEEngineConfig aHEEngineConfig, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "636786673")) {
            iSurgeon.surgeon$dispatch("636786673", new Object[]{this, aHETemplateItem, aHEEngineConfig, aHERuntimeContext});
            return;
        }
        try {
            if (this.jsContextWrapper != null) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.jsContextWrapper == null && aHETemplateItem != null && aHETemplateItem.hasScript()) {
                        AHEJSExportManager.INSTANCE.collectAllAHEModuleClassInfo();
                        AHEJSContext.Builder template = new AHEJSContext.Builder().setForceUIThread(false).widthThreadIndexHolder(this).setTemplate(aHETemplateItem);
                        if (aHEEngineConfig != null) {
                            template.withJSContextConfig(aHEEngineConfig.c());
                        }
                        if (aHERuntimeContext != null) {
                            template.widthJSCoreTracker(new com.ahe.android.hybridengine.monitor.d(aHERuntimeContext.m()));
                        }
                        n nVar = new n(getContext(), template);
                        nVar.e(aHERuntimeContext);
                        String strC = nVar.c();
                        if (!TextUtils.isEmpty(strC)) {
                            nVar.evaluateJavaScript(strC, aHETemplateItem.getIdentifier());
                        }
                        this.jsContextWrapper = nVar;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            a(234000, th3);
        }
    }

    public boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1759319994") ? ((Boolean) iSurgeon.surgeon$dispatch("-1759319994", new Object[]{this})).booleanValue() : m4.a.u();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "490976165")) {
            iSurgeon.surgeon$dispatch("490976165", new Object[]{this});
            return;
        }
        try {
            super.onAttachedToWindow();
            a aVar = this.rootViewLifeCycle;
            if (aVar != null) {
                aVar.c(this);
            }
            bindActivityLifeCycle(getContext());
        } catch (Throwable th2) {
            a(210011, th2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1527859832")) {
            iSurgeon.surgeon$dispatch("-1527859832", new Object[]{this});
            return;
        }
        try {
            super.onDetachedFromWindow();
            a aVar = this.rootViewLifeCycle;
            if (aVar != null) {
                aVar.e(this);
            }
        } catch (Throwable th2) {
            a(210010, th2);
        }
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "50513509")) {
            iSurgeon.surgeon$dispatch("50513509", new Object[]{this});
            return;
        }
        try {
            super.onFinishTemporaryDetach();
            a aVar = this.rootViewLifeCycle;
            if (aVar != null) {
                aVar.f(this);
            }
        } catch (Throwable th2) {
            a(210013, th2);
        }
    }

    @Override // com.ahe.android.hybridengine.view.AHENativeFrameLayout, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-696398230")) {
            iSurgeon.surgeon$dispatch("-696398230", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        try {
            long jNanoTime = System.nanoTime();
            super.onLayout(z10, i10, i11, i12, i13);
            try {
                if ((this.trackState & 2) == 2 || !needTrack()) {
                    return;
                }
                this.trackState |= 2;
                updateConsumeTime(jNanoTime, "nativeLayoutTime", false);
            } catch (Throwable th2) {
                th = th2;
                Throwable th3 = th;
                if (DebugUtil.isDebuggable()) {
                    LogUtil.e(th3.getMessage());
                }
                HashMap map = new HashMap();
                map.put("errorCode", String.valueOf(210016));
                map.put(AHESnapshotModel.KEY_ERROR_MSG, n4.a.a(th3));
                map.put("location", "aheRootview.onLayout");
                ke.i.t("AHEMonitorImpl", "AHE_Error_Track", map);
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    @Override // com.ahe.android.hybridengine.view.AHENativeFrameLayout, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1549432264")) {
            iSurgeon.surgeon$dispatch("-1549432264", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        try {
            long jNanoTime = System.nanoTime();
            super.onMeasure(i10, i11);
            if ((this.trackState & 1) == 1 || !needTrack()) {
                return;
            }
            this.trackState |= 1;
            updateConsumeTime(jNanoTime, "nativeMeasureTime", false);
        } catch (Throwable th2) {
            if (DebugUtil.isDebuggable()) {
                LogUtil.e(th2.getMessage());
            }
            HashMap map = new HashMap();
            map.put("errorCode", String.valueOf(210001));
            map.put(AHESnapshotModel.KEY_ERROR_MSG, n4.a.a(th2));
            map.put("location", "aheRootview.onMeasure");
            ke.i.t("AHEMonitorImpl", "AHE_Error_Track", map);
        }
    }

    public void onRootViewAppear(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1366080309")) {
            iSurgeon.surgeon$dispatch("-1366080309", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        p4.o oVar = new p4.o(5288671110273408574L);
        oVar.f(i10);
        AHEWidgetNode expandWidgetNode = getExpandWidgetNode();
        if (expandWidgetNode == null) {
            return;
        }
        expandWidgetNode.sendBroadcastEvent(oVar);
    }

    public void onRootViewDisappear(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1358308407")) {
            iSurgeon.surgeon$dispatch("-1358308407", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        p4.p pVar = new p4.p(5388973340095122049L);
        pVar.f(i10);
        AHEWidgetNode expandWidgetNode = getExpandWidgetNode();
        if (expandWidgetNode == null) {
            return;
        }
        expandWidgetNode.sendBroadcastEvent(pVar);
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2020721966")) {
            iSurgeon.surgeon$dispatch("-2020721966", new Object[]{this});
            return;
        }
        try {
            super.onStartTemporaryDetach();
            a aVar = this.rootViewLifeCycle;
            if (aVar != null) {
                aVar.g(this);
            }
        } catch (Throwable th2) {
            a(210012, th2);
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-718974811")) {
            iSurgeon.surgeon$dispatch("-718974811", new Object[]{this, view, Integer.valueOf(i10)});
            return;
        }
        try {
            super.onVisibilityChanged(view, i10);
            a aVar = this.rootViewLifeCycle;
            if (aVar != null) {
                aVar.h(view, i10);
            }
        } catch (Throwable th2) {
            a(210009, th2);
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1818427903")) {
            iSurgeon.surgeon$dispatch("1818427903", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        try {
            super.onWindowVisibilityChanged(i10);
            a aVar = this.rootViewLifeCycle;
            if (aVar != null) {
                aVar.j(i10, this);
            }
        } catch (Throwable th2) {
            a(210008, th2);
        }
    }

    public void postMessage(Object obj) {
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "148547948")) {
            iSurgeon.surgeon$dispatch("148547948", new Object[]{this, obj});
            return;
        }
        try {
            if (obj instanceof JSONObject) {
                JSONObject jSONObject2 = (JSONObject) obj;
                String string = jSONObject2.getString("type");
                if ("BNAHE".equalsIgnoreCase(string) && getBindingXManager() != null) {
                    getBindingXManager().i(this, jSONObject2);
                    return;
                }
                AHEWidgetNode expandWidgetNode = getExpandWidgetNode();
                if (expandWidgetNode != null && (jSONObject = jSONObject2.getJSONObject("params")) != null) {
                    String string2 = jSONObject.getString("targetId");
                    p4.f fVar = new p4.f(-1747756056147111305L);
                    fVar.j(jSONObject);
                    fVar.k(string2);
                    fVar.l(string);
                    AHEWidgetNode aHEWidgetNodeQueryWidgetNodeByUserId = expandWidgetNode.queryWidgetNodeByUserId(string2);
                    if (aHEWidgetNodeQueryWidgetNodeByUserId == null || aHEWidgetNodeQueryWidgetNodeByUserId.getReferenceNode() == null) {
                        expandWidgetNode.sendBroadcastEvent(fVar);
                    } else {
                        aHEWidgetNodeQueryWidgetNodeByUserId.postEvent(fVar);
                    }
                }
            }
        } catch (Throwable th2) {
            n4.a.b(th2);
            String str = getBindingXManager() != null ? getBindingXManager().f4913b : null;
            if (TextUtils.isEmpty(str)) {
                str = "AHE";
            }
            AHEAppMonitor.k(str, null, "AHE_BindingX", "AHE_BindingX_Crash", 121002, n4.a.a(th2));
        }
    }

    public void registerAHERootViewLifeCycle(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "231092928")) {
            iSurgeon.surgeon$dispatch("231092928", new Object[]{this, aVar});
        } else {
            this.rootViewLifeCycle = aVar;
        }
    }

    public void removeAHEAnimationWidget(AHEWidgetNode aHEWidgetNode) {
        List<AHEWidgetNode> list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "910708625")) {
            iSurgeon.surgeon$dispatch("910708625", new Object[]{this, aHEWidgetNode});
        } else {
            if (aHEWidgetNode == null || (list = this.aheAnimationWidgets) == null) {
                return;
            }
            list.remove(aHEWidgetNode);
        }
    }

    public void resetTrackState() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-137405342")) {
            iSurgeon.surgeon$dispatch("-137405342", new Object[]{this});
        } else {
            this.trackState = 0;
        }
    }

    public void saveLazyValue(String str, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1657931773")) {
            iSurgeon.surgeon$dispatch("1657931773", new Object[]{this, str, obj});
            return;
        }
        if (this.lazyValue == null) {
            this.lazyValue = new ConcurrentHashMap();
        }
        if (obj != null) {
            this.lazyValue.put(str, obj);
        }
    }

    public void setAHEAnimationManagerWeakReference(com.ahe.android.hybridengine.animation.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-604716242")) {
            iSurgeon.surgeon$dispatch("-604716242", new Object[]{this, aVar});
        } else {
            this.aheAnimationManagerWeakReference = new WeakReference<>(aVar);
        }
    }

    public void setAHERuntimeContext(AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-713680148")) {
            iSurgeon.surgeon$dispatch("-713680148", new Object[]{this, aHERuntimeContext});
        } else {
            this.f4851f = aHERuntimeContext;
        }
    }

    public void setAHETemplateItem(AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1626453166")) {
            iSurgeon.surgeon$dispatch("-1626453166", new Object[]{this, aHETemplateItem});
        } else {
            this.mTemplateItem = aHETemplateItem;
        }
    }

    public void setBindingXManagerWeakReference(k4.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-100343003")) {
            iSurgeon.surgeon$dispatch("-100343003", new Object[]{this, aVar});
        } else {
            this.bindingXManagerWeakReference = new WeakReference<>(aVar);
        }
    }

    public void setExpandWidgetNode(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "218154337")) {
            iSurgeon.surgeon$dispatch("218154337", new Object[]{this, aHEWidgetNode});
        } else {
            setTag(2131362120, aHEWidgetNode);
        }
    }

    public void setFlattenWidgetNode(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1036557003")) {
            iSurgeon.surgeon$dispatch("1036557003", new Object[]{this, aHEWidgetNode});
        } else {
            setTag(AHEWidgetNode.TAG_WIDGET_NODE, aHEWidgetNode);
        }
    }

    public void setJSContextWrapper(n nVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1964075198")) {
            iSurgeon.surgeon$dispatch("1964075198", new Object[]{this, nVar});
        } else {
            this.jsContextWrapper = nVar;
        }
    }

    public void setMeasureDimension(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "240659181")) {
            iSurgeon.surgeon$dispatch("240659181", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
        } else {
            setMeasuredDimension(i10, i11);
        }
    }

    public void setPosition(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1272676823")) {
            iSurgeon.surgeon$dispatch("1272676823", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f4850e = i10;
        }
    }

    @Override // com.ahe.jscore.sdk.pool.ThreadIndexHolder
    public void setThreadIndex(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1882180586")) {
            iSurgeon.surgeon$dispatch("-1882180586", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f4852g = i10;
        }
    }

    public void updateConsumeTime(long j10, String str, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "23567325")) {
            iSurgeon.surgeon$dispatch("23567325", new Object[]{this, Long.valueOf(j10), str, Boolean.valueOf(z10)});
            return;
        }
        if (this.f4851f != null) {
            long jNanoTime = System.nanoTime() - j10;
            if (this.f4851f.i(str) == null) {
                this.f4851f.i0(str, String.valueOf(jNanoTime / 1000000.0f));
                this.f4851f.F0(jNanoTime, z10, false);
            }
        }
    }

    public AHERootView(@NonNull Context context, AHEWidgetNode aHEWidgetNode) {
        super(context);
        this.workThread = null;
        this.workHandler = null;
        this.f4852g = -1;
        this.f4853h = false;
        setExpandWidgetNode(aHEWidgetNode);
        postInvalidate();
    }
}
