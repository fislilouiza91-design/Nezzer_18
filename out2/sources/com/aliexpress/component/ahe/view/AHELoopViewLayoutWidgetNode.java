package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import androidx.annotation.UiThread;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.k0;
import com.ahe.android.hybridengine.progressive.AHESuspenseWidgetNode;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.view.AHENativeFrameLayout;
import com.ahe.android.hybridengine.widget.AHEFrameLayoutWidgetNode;
import com.ahe.android.hybridengine.widget.AHELayout;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.WeakHashMap;
import p4.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHELoopViewLayoutWidgetNode extends AHEFrameLayoutWidgetNode implements t5.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHEAELOOPVIEWLAYOUTV2_AUTOLOOP = 1174195018790483035L;
    public static final long AHEAELOOPVIEWLAYOUTV2_LAYERORDER = 2392273351067921955L;
    public static final int AHEAELOOPVIEWLAYOUTV2_LAYERORDER_NORMAL = 0;
    public static final int AHEAELOOPVIEWLAYOUTV2_LAYERORDER_REVERSE = 1;
    public static final long AHEAELOOPVIEWLAYOUTV2_LOOPBEGINTIME = 3376036431954601531L;
    public static final long AHEAELOOPVIEWLAYOUTV2_LOOPINTERVAL = 7318592948653306891L;
    public static final long AHEAELOOPVIEWLAYOUTV2_STARTLOOP = -7438709588925531183L;
    public static final long AHEAELOOPVIEWLAYOUTV2_STOPLOOP = 6473672261527970920L;
    public static final int AHELOOPVIEWLAYOUT_LAYERORDER_NORMAL = 0;
    public static final int AHELOOPVIEWLAYOUT_LAYERORDER_REVERSE = 1;
    public static final long AHELOOPVIEWLAYOUT_ONPAGEAPPEAR = -8975334121118753601L;
    public static final long AHELOOPVIEWLAYOUT_ONPAGEDISAPPEAR = -5201408949358043646L;
    public static final long AHE_AELOOPVIEWLAYOUTV2_AELOOPVIEWLAYOUTV2 = 741305028109891027L;
    private static final String TAG = "LoopViewLayout";
    private c adapter;
    private boolean autoLoopRunning;
    private boolean hasRegisterLifecycleListener;
    private ArrayList<AHEWidgetNode> itemWidgetNodes;
    private d loopRollLifeManager;
    private int pageIndex;
    private k0 pipeline;
    private e timer;
    private boolean autoLoop = true;
    private int layerOrder = 0;
    private long loopBeginTime = 0;
    private long loopInterval = 0;
    private final AHENativeLoopViewLayout.b loopViewLayoutLifecycle = new a();

    @WidgetNode(id = 741305028109891027L)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2017573391") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("2017573391", new Object[]{this, obj}) : new AHELoopViewLayoutWidgetNode();
        }
    }

    public class a extends AHENativeLoopViewLayout.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // com.aliexpress.component.ahe.view.AHENativeLoopViewLayout.b
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "189531149")) {
                iSurgeon.surgeon$dispatch("189531149", new Object[]{this});
            } else {
                AHELoopViewLayoutWidgetNode.this.onScreenOff();
            }
        }

        @Override // com.aliexpress.component.ahe.view.AHENativeLoopViewLayout.b
        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-270801937")) {
                iSurgeon.surgeon$dispatch("-270801937", new Object[]{this});
            } else {
                AHELoopViewLayoutWidgetNode.this.onScreenOn();
            }
        }

        @Override // com.aliexpress.component.ahe.view.AHENativeLoopViewLayout.b
        public final void c(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "344635429")) {
                iSurgeon.surgeon$dispatch("344635429", new Object[]{this, Integer.valueOf(i)});
            } else {
                AHELoopViewLayoutWidgetNode.this.onWindowVisibilityChanged(i);
            }
        }
    }

    public class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public final long a(long j) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1120576979")) {
                return ((Long) iSurgeon.surgeon$dispatch("-1120576979", new Object[]{this, Long.valueOf(j)})).longValue();
            }
            AHELoopViewLayoutWidgetNode aHELoopViewLayoutWidgetNode = AHELoopViewLayoutWidgetNode.this;
            return aHELoopViewLayoutWidgetNode.loopRollLifeManager == null ? j : aHELoopViewLayoutWidgetNode.loopRollLifeManager.b(aHELoopViewLayoutWidgetNode.loopBeginTime, j);
        }
    }

    public static class c extends AHENativeLoopViewLayout.a<AHENativeLoopViewLayout.d, AHEWidgetNode> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public k0 a;
        public ArrayList<AHEWidgetNode> b;
        public AHELoopViewLayoutWidgetNode c;

        @Override // com.aliexpress.component.ahe.view.AHENativeLoopViewLayout.a
        public final int c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1952702977")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1952702977", new Object[]{this})).intValue();
            }
            ArrayList<AHEWidgetNode> arrayList = this.b;
            if (arrayList == null) {
                return 0;
            }
            return arrayList.size();
        }

        @Override // com.aliexpress.component.ahe.view.AHENativeLoopViewLayout.a
        public final int d(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1181483302")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1181483302", new Object[]{this, Integer.valueOf(i)})).intValue();
            }
            return 0;
        }

        @Override // com.aliexpress.component.ahe.view.AHENativeLoopViewLayout.a
        public final void e(AHENativeLoopViewLayout.d dVar, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "797323220")) {
                iSurgeon.surgeon$dispatch("797323220", new Object[]{this, dVar, Integer.valueOf(i)});
                return;
            }
            AHEWidgetNode aHEWidgetNodeG = g(i);
            if (aHEWidgetNodeG == null) {
                return;
            }
            AHENativeFrameLayout aHENativeFrameLayout = dVar.a;
            AHERuntimeContext aHERuntimeContext = aHEWidgetNodeG.getAHERuntimeContext();
            AHELoopViewLayoutWidgetNode aHELoopViewLayoutWidgetNode = this.c;
            this.a.g(aHEWidgetNodeG, (AHESuspenseWidgetNode) null, aHENativeFrameLayout, aHERuntimeContext, AHEWidgetNode.AHEMeasureSpec.c(aHELoopViewLayoutWidgetNode.getMeasuredWidth(), 1073741824), AHEWidgetNode.AHEMeasureSpec.c(aHELoopViewLayoutWidgetNode.getMeasuredHeight(), 1073741824), i);
            AHERuntimeContext aHERuntimeContext2 = aHEWidgetNodeG.getAHERuntimeContext();
            AHEngine aHEngineE = aHERuntimeContext2.v().e();
            if (aHEngineE == null || !aHERuntimeContext2.e0()) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(aHERuntimeContext2.f().c);
            AHEngine.i(aHEngineE.b(), aHERuntimeContext2.k(), arrayList);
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
        @Override // com.aliexpress.component.ahe.view.AHENativeLoopViewLayout.a
        public final AHENativeLoopViewLayout.d f(AHENativeLoopViewLayout aHENativeLoopViewLayout, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1802921890") ? (AHENativeLoopViewLayout.d) iSurgeon.surgeon$dispatch("1802921890", new Object[]{this, aHENativeLoopViewLayout, Integer.valueOf(i)}) : new AHENativeLoopViewLayout.d(new AHENativeFrameLayout(aHENativeLoopViewLayout.getContext()));
        }

        public final AHEWidgetNode g(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1407108570")) {
                return (AHEWidgetNode) iSurgeon.surgeon$dispatch("1407108570", new Object[]{this, Integer.valueOf(i)});
            }
            ArrayList<AHEWidgetNode> arrayList = this.b;
            if (arrayList == null || arrayList.isEmpty()) {
                return null;
            }
            ArrayList<AHEWidgetNode> arrayList2 = this.b;
            return arrayList2.get(i % arrayList2.size());
        }

        public final void h(ArrayList<AHEWidgetNode> arrayList) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-823269799")) {
                iSurgeon.surgeon$dispatch("-823269799", new Object[]{this, arrayList});
            } else {
                this.b = arrayList;
            }
        }
    }

    public static class d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final WeakHashMap<View, d> e = new WeakHashMap<>();
        public long a;
        public long b;
        public long c;
        public boolean d;

        @UiThread
        public static d a(AHERootView aHERootView) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1086737916")) {
                return (d) iSurgeon.surgeon$dispatch("1086737916", new Object[]{aHERootView});
            }
            WeakHashMap<View, d> weakHashMap = e;
            d dVar = weakHashMap.get(aHERootView);
            if (dVar != null) {
                return dVar;
            }
            d dVar2 = new d();
            weakHashMap.put(aHERootView, dVar2);
            return dVar2;
        }

        public final long b(long j, long j2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1459950517")) {
                return ((Long) iSurgeon.surgeon$dispatch("-1459950517", new Object[]{this, Long.valueOf(j), Long.valueOf(j2)})).longValue();
            }
            long jElapsedRealtime = (SystemClock.elapsedRealtime() - this.a) - this.c;
            if (jElapsedRealtime <= j) {
                return j - jElapsedRealtime;
            }
            long j3 = jElapsedRealtime - j;
            return ((((j3 + j2) - 1) / j2) * j2) - j3;
        }

        public final void c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "475419041")) {
                iSurgeon.surgeon$dispatch("475419041", new Object[]{this});
                return;
            }
            this.a = -1L;
            this.b = -1L;
            this.c = 0L;
        }

        public final void d() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-456626987")) {
                iSurgeon.surgeon$dispatch("-456626987", new Object[]{this});
                return;
            }
            if (this.a == -1) {
                this.a = SystemClock.elapsedRealtime();
            }
            if (this.d) {
                this.d = false;
                if (this.b != -1) {
                    this.c = (SystemClock.elapsedRealtime() - this.b) + this.c;
                    this.b = -1L;
                }
            }
        }

        public final void e() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1572724767")) {
                iSurgeon.surgeon$dispatch("1572724767", new Object[]{this});
            } else {
                if (this.d) {
                    return;
                }
                this.d = true;
                this.b = SystemClock.elapsedRealtime();
            }
        }
    }

    public static class e implements t5.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public Handler a;
        public AHEngine b;
        public long c;
        public b d;
        public AHELoopViewLayoutWidgetNode e;
        public boolean f;
        public boolean g;

        public class a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1248409639")) {
                    iSurgeon.surgeon$dispatch("1248409639", new Object[]{this});
                    return;
                }
                e eVar = e.this;
                eVar.g = false;
                if (eVar.f) {
                    eVar.b.i0(eVar);
                    long jA = eVar.d.a(eVar.c);
                    if (jA == 0) {
                        jA = eVar.c;
                    }
                    eVar.b.V(eVar, jA);
                    eVar.e.onTimerCallback();
                }
            }
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "772490603")) {
                iSurgeon.surgeon$dispatch("772490603", new Object[]{this});
            } else if (this.f) {
                this.f = false;
                this.b.i0(this);
                this.d = null;
                this.e = null;
            }
        }

        public final void b(long j, long j2, b bVar, AHELoopViewLayoutWidgetNode aHELoopViewLayoutWidgetNode) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-665768579")) {
                iSurgeon.surgeon$dispatch("-665768579", new Object[]{this, Long.valueOf(j), Long.valueOf(j2), bVar, aHELoopViewLayoutWidgetNode});
                return;
            }
            if (this.f) {
                return;
            }
            this.f = true;
            this.c = j2;
            this.d = bVar;
            this.e = aHELoopViewLayoutWidgetNode;
            AHEngine aHEngine = this.b;
            if (j > 0) {
                aHEngine.V(this, j);
            } else {
                aHELoopViewLayoutWidgetNode.onTimerCallback();
                aHEngine.V(this, j2);
            }
        }

        public final void onTimerCallback() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2104540198")) {
                iSurgeon.surgeon$dispatch("-2104540198", new Object[]{this});
            } else {
                if (this.g) {
                    return;
                }
                this.g = true;
                this.a.post(new a());
            }
        }
    }

    private AHENativeLoopViewLayout getNativeLayout() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "250066926")) {
            return (AHENativeLoopViewLayout) iSurgeon.surgeon$dispatch("250066926", new Object[]{this});
        }
        Object objK = getAHERuntimeContext().K();
        if (objK instanceof AHENativeLoopViewLayout) {
            return (AHENativeLoopViewLayout) objK;
        }
        return null;
    }

    private AHEWidgetNode getViewBindWidgetNode(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2067600402")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("2067600402", new Object[]{this, view});
        }
        Object tag = view.getTag(AHEWidgetNode.TAG_WIDGET_NODE);
        if (tag instanceof AHEWidgetNode) {
            return ((AHEWidgetNode) tag).getAHERuntimeContext().b0();
        }
        return null;
    }

    private void initLoopRollLifeManager() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1866668700")) {
            iSurgeon.surgeon$dispatch("-1866668700", new Object[]{this});
            return;
        }
        AHERootView aHERootViewT = getAHERuntimeContext().T();
        if (aHERootViewT == null) {
            this.loopRollLifeManager = null;
            return;
        }
        d dVarA = d.a(aHERootViewT);
        this.loopRollLifeManager = dVarA;
        dVarA.c();
    }

    private void onAppear(p4.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-113339957")) {
            iSurgeon.surgeon$dispatch("-113339957", new Object[]{this, cVar});
            return;
        }
        sendBroadcastEventToCurrentChild(cVar);
        if (this.autoLoop) {
            registerLoopViewLayoutLifecycle();
            startAutoLoop();
        }
    }

    private void onDisappear(p4.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "769629145")) {
            iSurgeon.surgeon$dispatch("769629145", new Object[]{this, cVar});
            return;
        }
        sendBroadcastEventToCurrentChild(cVar);
        if (this.autoLoop) {
            stopAutoLoop();
            unregisterLoopViewLayoutLifecycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onScreenOff() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1772345600")) {
            iSurgeon.surgeon$dispatch("1772345600", new Object[]{this});
            return;
        }
        toString();
        if (this.autoLoop) {
            stopAutoLoop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onScreenOn() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2020858724")) {
            iSurgeon.surgeon$dispatch("-2020858724", new Object[]{this});
            return;
        }
        toString();
        if (this.autoLoop) {
            startAutoLoop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onWindowVisibilityChanged(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1183186642")) {
            iSurgeon.surgeon$dispatch("1183186642", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        toString();
        if (i == 0) {
            startAutoLoop();
        } else {
            stopAutoLoop();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View, com.aliexpress.component.ahe.view.AHENativeLoopViewLayout, java.lang.Object] */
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
    private void registerLoopViewLayoutLifecycle() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1681002800")) {
            iSurgeon.surgeon$dispatch("1681002800", new Object[]{this});
            return;
        }
        if (this.hasRegisterLifecycleListener) {
            return;
        }
        this.hasRegisterLifecycleListener = true;
        ?? nativeLayout = getNativeLayout();
        if (nativeLayout == 0 || getViewBindWidgetNode(nativeLayout) != this) {
            return;
        }
        toString();
        nativeLayout.toString();
        nativeLayout.setLifecycleListener(this.loopViewLayoutLifecycle);
    }

    private void sendBroadcastEventToCurrentChild(p4.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-560509792")) {
            iSurgeon.surgeon$dispatch("-560509792", new Object[]{this, cVar});
            return;
        }
        c cVar2 = this.adapter;
        AHEWidgetNode aHEWidgetNodeG = cVar2 != null ? cVar2.g(this.pageIndex) : null;
        if (aHEWidgetNodeG == null) {
            return;
        }
        toString();
        cVar.b();
        aHEWidgetNodeG.toString();
        aHEWidgetNodeG.sendBroadcastEvent(cVar);
    }

    private void startAutoLoop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "316613231")) {
            iSurgeon.surgeon$dispatch("316613231", new Object[]{this});
            return;
        }
        d dVar = this.loopRollLifeManager;
        if (dVar == null || this.timer == null || this.loopInterval <= 0 || this.autoLoopRunning) {
            return;
        }
        this.autoLoopRunning = true;
        dVar.d();
        this.timer.b(this.loopRollLifeManager.b(this.loopBeginTime, this.loopInterval), this.loopInterval, new b(), this);
    }

    private void startPlay() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "540080910")) {
            iSurgeon.surgeon$dispatch("540080910", new Object[]{this});
        } else {
            if (this.autoLoop) {
                return;
            }
            onTimerCallback();
        }
    }

    private void stopAutoLoop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1171177425")) {
            iSurgeon.surgeon$dispatch("1171177425", new Object[]{this});
            return;
        }
        if (this.autoLoopRunning) {
            d dVar = this.loopRollLifeManager;
            if (dVar != null) {
                dVar.e();
            }
            e eVar = this.timer;
            if (eVar != null) {
                eVar.a();
            }
            this.autoLoopRunning = false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View, com.aliexpress.component.ahe.view.AHENativeLoopViewLayout, java.lang.Object] */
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
    private void unregisterLoopViewLayoutLifecycle() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1555317193")) {
            iSurgeon.surgeon$dispatch("1555317193", new Object[]{this});
            return;
        }
        if (this.hasRegisterLifecycleListener) {
            this.hasRegisterLifecycleListener = false;
            ?? nativeLayout = getNativeLayout();
            if (nativeLayout == 0 || getViewBindWidgetNode(nativeLayout) != this) {
                return;
            }
            toString();
            nativeLayout.toString();
            nativeLayout.setLifecycleListener(null);
        }
    }

    public void bindRuntimeContext(AHERuntimeContext aHERuntimeContext, boolean z) {
        ArrayList<AHEWidgetNode> arrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "316704022")) {
            iSurgeon.surgeon$dispatch("316704022", new Object[]{this, aHERuntimeContext, Boolean.valueOf(z)});
            return;
        }
        super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.bindRuntimeContext(aHERuntimeContext, z);
        if (aHERuntimeContext == null || (arrayList = this.itemWidgetNodes) == null) {
            return;
        }
        Iterator<AHEWidgetNode> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().bindRuntimeContext(aHERuntimeContext, z);
        }
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1416880776") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1416880776", new Object[]{this, obj}) : new AHELoopViewLayoutWidgetNode();
    }

    public int getDefaultValueForIntAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-778150544")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-778150544", new Object[]{this, Long.valueOf(j)})).intValue();
        }
        if (j == AHEAELOOPVIEWLAYOUTV2_AUTOLOOP) {
            return 1;
        }
        if (j == AHEAELOOPVIEWLAYOUTV2_LAYERORDER) {
            return 0;
        }
        return super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.getDefaultValueForIntAttr(j);
    }

    public long getDefaultValueForLongAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1406642526")) {
            return ((Long) iSurgeon.surgeon$dispatch("-1406642526", new Object[]{this, Long.valueOf(j)})).longValue();
        }
        if (j == AHEAELOOPVIEWLAYOUTV2_LOOPBEGINTIME || j == AHEAELOOPVIEWLAYOUTV2_LOOPINTERVAL) {
            return 0L;
        }
        return super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.getDefaultValueForLongAttr(j);
    }

    public void onBeforeBindChildData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "760785305")) {
            iSurgeon.surgeon$dispatch("760785305", new Object[]{this});
            return;
        }
        super/*com.ahe.android.hybridengine.widget.AHELayout*/.onBeforeBindChildData();
        unregisterLoopViewLayoutLifecycle();
        stopAutoLoop();
        if (this.itemWidgetNodes != null) {
            b5.b.a("AHELoopViewLayout#onBeforeBindChildData#unexpected_change_item#" + n4.a.a(new RuntimeException()));
        }
        this.pageIndex = 0;
        this.adapter = null;
        this.loopRollLifeManager = null;
        this.autoLoopRunning = false;
        List children = getChildren();
        this.itemWidgetNodes = children == null ? new ArrayList<>() : new ArrayList<>(children);
        setDisableFlatten(true);
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "840419828")) {
            iSurgeon.surgeon$dispatch("840419828", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.onBindEvent(context, view, j);
        }
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1817838332")) {
            iSurgeon.surgeon$dispatch("-1817838332", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        if (aHEWidgetNode instanceof AHELoopViewLayoutWidgetNode) {
            super/*com.ahe.android.hybridengine.widget.AHELayout*/.onClone(aHEWidgetNode, z);
            AHELoopViewLayoutWidgetNode aHELoopViewLayoutWidgetNode = (AHELoopViewLayoutWidgetNode) aHEWidgetNode;
            if (this.itemWidgetNodes != null) {
                b5.b.a("AHELoopViewLayout#onClone#unexpected_change_item#" + n4.a.a(new RuntimeException()));
            }
            this.autoLoop = aHELoopViewLayoutWidgetNode.autoLoop;
            this.layerOrder = aHELoopViewLayoutWidgetNode.layerOrder;
            this.loopBeginTime = aHELoopViewLayoutWidgetNode.loopBeginTime;
            this.loopInterval = aHELoopViewLayoutWidgetNode.loopInterval;
            this.itemWidgetNodes = aHELoopViewLayoutWidgetNode.itemWidgetNodes;
            this.pipeline = aHELoopViewLayoutWidgetNode.pipeline;
        }
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1497308092") ? (View) iSurgeon.surgeon$dispatch("-1497308092", new Object[]{this, context}) : new AHENativeLoopViewLayout(context);
    }

    public boolean onEvent(p4.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2060544390")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2060544390", new Object[]{this, cVar})).booleanValue();
        }
        if (!cVar.c()) {
            long jB = cVar.b();
            toString();
            if (jB == 5288671110273408574L) {
                onAppear(cVar);
            } else if (jB == 5388973340095122049L) {
                onDisappear(cVar);
            } else if (jB == -7438709588925531183L) {
                if (this.autoLoop) {
                    stopAutoLoop();
                    registerLoopViewLayoutLifecycle();
                    startAutoLoop();
                }
            } else if (jB == 6473672261527970920L && this.autoLoop) {
                unregisterLoopViewLayoutLifecycle();
                stopAutoLoop();
            }
        }
        return super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.onEvent(cVar);
    }

    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1142890043")) {
            iSurgeon.surgeon$dispatch("-1142890043", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        if (this.pipeline == null) {
            com.ahe.android.hybridengine.g gVarV = getAHERuntimeContext().v();
            UUID.randomUUID().toString();
            this.pipeline = new k0(gVarV, false);
        }
        if (getChildrenCount() <= 0 || (getChildAt(0) instanceof AHELayout)) {
            removeAllChild();
            super.onMeasure(i, i2);
        } else {
            super.onMeasure(i, i2);
            removeAllChild();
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
    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1484182986")) {
            iSurgeon.surgeon$dispatch("-1484182986", new Object[]{this, context, view});
            return;
        }
        super/*com.ahe.android.hybridengine.widget.AHELayout*/.onRenderView(context, view);
        toString();
        if (view instanceof AHENativeLoopViewLayout) {
            AHENativeLoopViewLayout aHENativeLoopViewLayout = (AHENativeLoopViewLayout) view;
            if (this.loopRollLifeManager == null) {
                initLoopRollLifeManager();
            }
            AHEngine aHEngineE = getAHERuntimeContext().v().e();
            ArrayList<AHEWidgetNode> arrayList = this.itemWidgetNodes;
            if ((arrayList == null || arrayList.isEmpty()) && aHEngineE != null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(new com.ahe.android.hybridengine.h.a("AHELoopViewLayout", "data_error", 150000));
                AHEngine.i(aHEngineE.b(), getAHERuntimeContext().k(), arrayList2);
            }
            if (this.adapter == null) {
                k0 k0Var = this.pipeline;
                c cVar = new c();
                cVar.a = k0Var;
                cVar.c = this;
                this.adapter = cVar;
                cVar.h(this.itemWidgetNodes);
            }
            if (this.timer == null) {
                e eVar = new e();
                eVar.a = new Handler(Looper.getMainLooper());
                eVar.b = aHEngineE;
                this.timer = eVar;
            }
            aHENativeLoopViewLayout.bindData(getMeasuredWidth(), getMeasuredHeight(), this.adapter, this.pageIndex, this.layerOrder);
        }
    }

    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1052892365")) {
            iSurgeon.surgeon$dispatch("-1052892365", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
            return;
        }
        if (j == AHEAELOOPVIEWLAYOUTV2_AUTOLOOP) {
            this.autoLoop = i != 0;
        } else if (j == AHEAELOOPVIEWLAYOUTV2_LAYERORDER) {
            this.layerOrder = i;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    public void onSetListAttribute(long j, JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "749026113")) {
            iSurgeon.surgeon$dispatch("749026113", new Object[]{this, Long.valueOf(j), jSONArray});
            return;
        }
        if (4399723831998020670L == j && jSONArray != null && jSONArray.size() == 2) {
            jSONArray.add(jSONArray.get(0));
            jSONArray.add(jSONArray.get(1));
        }
        super/*com.ahe.android.hybridengine.widget.AHELayout*/.onSetListAttribute(j, jSONArray);
    }

    public void onSetLongAttribute(long j, long j2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-221205207")) {
            iSurgeon.surgeon$dispatch("-221205207", new Object[]{this, Long.valueOf(j), Long.valueOf(j2)});
            return;
        }
        if (j == AHEAELOOPVIEWLAYOUTV2_LOOPBEGINTIME) {
            this.loopBeginTime = j2;
            if (j2 < 0) {
                this.loopBeginTime = getDefaultValueForLongAttr(j);
                return;
            }
            return;
        }
        if (j != AHEAELOOPVIEWLAYOUTV2_LOOPINTERVAL) {
            super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.onSetLongAttribute(j, j2);
            return;
        }
        this.loopInterval = j2;
        if (j2 < 0) {
            this.loopInterval = getDefaultValueForLongAttr(j);
        }
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [android.view.View, com.aliexpress.component.ahe.view.AHENativeLoopViewLayout] */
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
    public void onTimerCallback() {
        AHETemplateItem aHETemplateItemK;
        ?? nativeLayout;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "968425305")) {
            iSurgeon.surgeon$dispatch("968425305", new Object[]{this});
            return;
        }
        try {
            c cVar = this.adapter;
            if (cVar != null && cVar.c() >= 3 && (nativeLayout = getNativeLayout()) != 0) {
                if (getViewBindWidgetNode(nativeLayout) != this) {
                    if (this.autoLoop) {
                        unregisterLoopViewLayoutLifecycle();
                        stopAutoLoop();
                        return;
                    }
                    return;
                }
                nativeLayout.roll();
                int i = this.pageIndex;
                this.pageIndex = 1 + i;
                AHEWidgetNode aHEWidgetNodeG = this.adapter.g(i);
                AHEWidgetNode aHEWidgetNodeG2 = this.adapter.g(this.pageIndex);
                aHEWidgetNodeG.sendBroadcastEvent(new q(AHELOOPVIEWLAYOUT_ONPAGEDISAPPEAR));
                aHEWidgetNodeG2.sendBroadcastEvent(new q(AHELOOPVIEWLAYOUT_ONPAGEAPPEAR));
                aHEWidgetNodeG.sendBroadcastEvent(new q(5388973340095122049L));
                aHEWidgetNodeG2.sendBroadcastEvent(new q(5288671110273408574L));
            }
        } catch (Throwable th) {
            AHERuntimeContext aHERuntimeContext = getAHERuntimeContext();
            String strB = "unknown";
            if (aHERuntimeContext != null) {
                AHEngine aHEngineE = getAHERuntimeContext().v().e();
                strB = aHEngineE != null ? aHEngineE.b() : "unknown";
                aHETemplateItemK = aHERuntimeContext.k();
            } else {
                aHETemplateItemK = null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(new com.ahe.android.hybridengine.h.a("AHELoopViewLayout", "catch_error", 150000, n4.a.a(th)));
            AHEngine.i(strB, aHETemplateItemK, arrayList);
        }
    }
}
