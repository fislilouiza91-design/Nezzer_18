package com.ahe.android.hybridengine;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.customevent.AHECustomEventCenter;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.ahe.android.hybridengine.model.AHELongSparseArray;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.monitor.AHETraceUtil;
import com.ahe.android.hybridengine.optimize.node.AHEWrapperBuilder;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.videoc.AHEVideoControlConfig;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetRefreshOption;
import com.ahe.jscore.sdk.module.AHEJSExportManager;
import com.ahe.jscore.sdk.pool.AHEHandlerThread;
import com.ahe.jscore.sdk.util.DebugUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.module.home.v4.delegate.ANCHomeUltronAHEAdapterDelegate;
import com.taobao.analysis.v3.FalcoSpan;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class AHEngine extends com.ahe.android.hybridengine.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static boolean B = false;
    public static boolean C = false;
    public static Context D;
    public AHEHandlerThread A;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t5.c f4879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i4.b f4880e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AHELongSparseArray<v4.a> f4881f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AHELongSparseArray<String> f4882g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AHELongSparseArray<a1> f4883h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AHELongSparseArray<String> f4884i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AHELongSparseArray<com.ahe.android.hybridengine.widget.u> f4885j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AHELongSparseArray<String> f4886k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AHELongSparseArray<com.ahe.android.hybridengine.widget.u> f4887l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final d0 f4888m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final l0 f4889n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final j6.b f4890o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final d5.b f4891p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final AHECustomEventCenter f4892q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final u f4893r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public k4.a f4894s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public com.ahe.android.hybridengine.animation.a f4895t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final r f4896u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public j5.b f4897v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final HashMap<String, s4.g> f4898w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ConcurrentHashMap f4899x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final com.ahe.android.hybridengine.eventchain.g f4900y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final v5.b f4901z;

    @Retention(RetentionPolicy.SOURCE)
    public @interface AHERefreshType {
    }

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AHERootView f4902a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AHETemplateItem f4903b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AHERuntimeContext f4904c;

        public a(AHERootView aHERootView, AHETemplateItem aHETemplateItem, AHERuntimeContext aHERuntimeContext) {
            this.f4902a = aHERootView;
            this.f4903b = aHETemplateItem;
            this.f4904c = aHERuntimeContext;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "238979681")) {
                iSurgeon.surgeon$dispatch("238979681", new Object[]{this});
            } else {
                this.f4902a.initJSWrapperContext(this.f4903b, AHEngine.this.c(), this.f4904c);
            }
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f4906a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ j4.a f4907b;

        public b(String str, j4.a aVar) {
            this.f4906a = str;
            this.f4907b = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "919038051")) {
                iSurgeon.surgeon$dispatch("919038051", new Object[]{this});
                return;
            }
            com.ahe.android.hybridengine.widget.t tVarI = j.i();
            String str = this.f4906a;
            String[] strArrC = tVarI.c(str);
            if (strArrC != null) {
                m5.g.h().a(str, strArrC, this.f4907b);
            }
        }
    }

    public class c implements d5.g {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // d5.g
        public final void onNotificationListener(d5.c cVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2000780040")) {
                iSurgeon.surgeon$dispatch("-2000780040", new Object[]{this, cVar});
            }
        }
    }

    public class d implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AHERootView f4908a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AHETemplateItem f4909b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AHERuntimeContext f4910c;

        public d(AHERootView aHERootView, AHETemplateItem aHETemplateItem, AHERuntimeContext aHERuntimeContext) {
            this.f4908a = aHERootView;
            this.f4909b = aHETemplateItem;
            this.f4910c = aHERuntimeContext;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1161921779")) {
                iSurgeon.surgeon$dispatch("-1161921779", new Object[]{this});
            } else {
                this.f4908a.initJSWrapperContext(this.f4909b, AHEngine.this.c(), this.f4910c);
            }
        }
    }

    public AHEngine(@NonNull AHEEngineConfig aHEEngineConfig) {
        String str;
        super(new g(aHEEngineConfig));
        this.A = null;
        if (aHEEngineConfig == null && y()) {
            throw new RuntimeException("AHEEngineConfig cannot be null");
        }
        if (B && p() != null) {
            str = null;
        } else {
            if (y()) {
                throw new RuntimeException("AEHybridX not initialize");
            }
            h hVar = new h(this.f4913b);
            h.a aVar = new h.a("Engine", "Engine_Init", 30011);
            str = !B ? "没有初始化" : "context == null";
            aVar.f5163e = str;
            hVar.f5156c.add(aVar);
            AHEAppMonitor.h(hVar);
        }
        try {
            this.f4914c.i(this);
            this.f4881f = new AHELongSparseArray<>(j.f5178a);
            this.f4882g = new AHELongSparseArray<>(j.f5179b);
            this.f4883h = new AHELongSparseArray<>(j.f5180c);
            this.f4884i = new AHELongSparseArray<>(j.f5181d);
            this.f4885j = new AHELongSparseArray<>(j.f5182e);
            this.f4886k = new AHELongSparseArray<>(j.f5183f);
            this.f4890o = new j6.b();
            this.f4891p = new d5.b(this.f4912a);
            this.f4892q = new AHECustomEventCenter();
            l0 l0VarW = w();
            this.f4889n = l0VarW;
            l0VarW.l(this.f4912a.f4773d);
            u uVar = new u(this.f4914c);
            uVar.f5340d = new androidx.collection.f<>(uVar.f4912a.l());
            this.f4893r = uVar;
            this.f4888m = new d0(this.f4914c, l0VarW);
            if (m4.a.y(this.f4913b, aHEEngineConfig.f4784o)) {
                this.f4896u = new r(this.f4914c, l0VarW);
                this.f4887l = new AHELongSparseArray<>(j.f5184g);
            }
        } catch (Throwable th2) {
            h hVar2 = new h(this.f4913b);
            h.a aVar2 = new h.a("Engine", "Engine_Init", 30002);
            StringBuilder sbA = androidx.appcompat.view.a.a("30011reason=", str, "-");
            sbA.append(n4.a.a(th2));
            aVar2.f5163e = sbA.toString();
            hVar2.f5156c.add(aVar2);
            f0(hVar2);
            AHEAppMonitor.h(hVar2);
            n4.a.b(th2);
        }
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "82364450")) {
            iSurgeon.surgeon$dispatch("82364450", new Object[]{Boolean.FALSE});
        } else {
            try {
                b5.a.b("AEHybridX", "AEHybridX processWindowChanged forceChangefalse");
                o6.d.d();
            } catch (Exception e10) {
                n4.a.b(e10);
            }
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1894172924")) {
            iSurgeon2.surgeon$dispatch("-1894172924", new Object[]{this});
        } else {
            try {
                this.f4894s = new k4.a(this.f4914c);
                if (y()) {
                    rh.g.f15682a = false;
                }
            } catch (Throwable th3) {
                n4.a.b(th3);
                AHEAppMonitor.k(this.f4913b, null, "AHE_BindingX", "AHE_BindingX_Crash", 121001, n4.a.a(th3));
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1809858012")) {
            iSurgeon3.surgeon$dispatch("1809858012", new Object[]{this});
        } else {
            try {
                this.f4880e = new i4.b(this.f4914c);
            } catch (Throwable th4) {
                AHEAppMonitor.k(this.f4913b, null, "AsyncRender", "Async_Render_3.0_init_Crash", 120004, n4.a.a(th4));
            }
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-1398282194")) {
            iSurgeon4.surgeon$dispatch("-1398282194", new Object[]{this});
        } else {
            try {
                g gVar = this.f4914c;
                com.ahe.android.hybridengine.animation.a aVar3 = new com.ahe.android.hybridengine.animation.a(gVar);
                gVar.e();
                aVar3.f4921d = new com.ahe.android.hybridengine.animation.c();
                this.f4895t = aVar3;
            } catch (Throwable th5) {
                n4.a.b(th5);
                AHEAppMonitor.k(this.f4913b, null, "AHE_ANIMATION", "AHE_ANIMATION_Crash", 121001, n4.a.a(th5));
            }
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-2116071506")) {
            iSurgeon5.surgeon$dispatch("-2116071506", new Object[]{this, aHEEngineConfig});
        } else {
            try {
                long jO = aHEEngineConfig.o();
                t5.c cVar = new t5.c();
                cVar.f16092a = true;
                cVar.f16095d = jO;
                t5.c.a aVar4 = new t5.c.a(Looper.getMainLooper());
                aVar4.f16096a = new WeakReference<>(cVar);
                cVar.f16093b = aVar4;
                this.f4879d = cVar;
            } catch (Throwable th6) {
                n4.a.b(th6);
                AHEAppMonitor.k(this.f4913b, null, "Engine", "Engine_Init", 30013, n4.a.a(th6));
            }
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "1242049453")) {
            iSurgeon6.surgeon$dispatch("1242049453", new Object[]{this});
        } else {
            try {
                this.f4900y = new com.ahe.android.hybridengine.eventchain.g(this.f4914c);
            } catch (Throwable th7) {
                n4.a.b(th7);
                AHEAppMonitor.k(this.f4913b, null, "AHE_EventChain", "AHE_EventChain_Crash", 123001, n4.a.a(th7));
            }
        }
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "1026851719")) {
            iSurgeon7.surgeon$dispatch("1026851719", new Object[]{this, aHEEngineConfig});
        } else {
            try {
                this.f4914c.g(new s4.b());
                HashMap<String, s4.g> map = new HashMap<>();
                this.f4898w = map;
                i iVar = new i();
                iVar.f5171a = map;
                this.f4914c.h(iVar);
            } catch (Throwable th8) {
                n4.a.b(th8);
                AHEAppMonitor.k(this.f4913b, null, "AHE_SCRIPT", "AHE_SCRIPT_ERROR", 124006, n4.a.a(th8));
            }
        }
        m4.a.l();
        ISurgeon iSurgeon8 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon8, "341667209")) {
            iSurgeon8.surgeon$dispatch("341667209", new Object[]{this, aHEEngineConfig});
            return;
        }
        try {
            AHEVideoControlConfig<w5.c> aHEVideoControlConfigP = aHEEngineConfig.p() != null ? aHEEngineConfig.p() : AHEVideoControlConfig.h();
            v5.b bVar = new v5.b();
            bVar.f16584b = aHEVideoControlConfigP;
            this.f4901z = bVar;
            if (aHEEngineConfig.w()) {
                this.f4901z.b();
            }
        } catch (Throwable th9) {
            AHEAppMonitor.k(this.f4913b, null, "AHE_Video_Control", "AHE_Video_Control_Init_Crash", 2320001, n4.a.a(th9));
        }
    }

    public static synchronized void e(String str, j4.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "32088559")) {
            iSurgeon.surgeon$dispatch("32088559", new Object[]{str, aVar});
            return;
        }
        try {
            f(str, aVar);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static void f(String str, j4.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "968602863")) {
            iSurgeon.surgeon$dispatch("968602863", new Object[]{str, aVar});
            return;
        }
        if (TextUtils.isEmpty(str) || j.i() == null) {
            return;
        }
        if (j.i().a(str) || u5.f.f16403a.b()) {
            u5.f fVar = u5.f.f16403a;
            if (fVar.d()) {
                fVar.g("AHEBatchHotLoad", "batchFetchTemplate bizType".concat(str));
            }
            Map<String, Boolean> mapH = j.h();
            if (mapH == null || mapH.get(str) != null) {
                return;
            }
            new Handler(s5.c.c().getLooper()).post(new b(str, aVar));
            mapH.put(str, Boolean.TRUE);
        }
    }

    public static void f0(h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "664366251")) {
            iSurgeon.surgeon$dispatch("664366251", new Object[]{hVar});
            return;
        }
        try {
            ArrayList arrayList = hVar.f5156c;
            if (arrayList != null && arrayList.size() > 0) {
                for (h.a aVar : hVar.f5156c) {
                    HashMap map = new HashMap();
                    map.put("errorCode", String.valueOf(aVar.f5162d));
                    map.put(AHESnapshotModel.KEY_ERROR_MSG, aVar.f5163e);
                    map.put("serviceId", aVar.f5160b);
                    map.put("sceneName", hVar.f5154a);
                    AHETemplateItem aHETemplateItem = hVar.f5155b;
                    if (aHETemplateItem != null) {
                        map.put("templateUrl", aHETemplateItem.templateUrl);
                        map.put("templateVersion", String.valueOf(hVar.f5155b.version));
                        map.put("templateName", String.valueOf(hVar.f5155b.name));
                    }
                    ke.i.t("AHEMonitorImpl", "AHE_Error_Track", map);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void i(String str, AHETemplateItem aHETemplateItem, ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1665716949")) {
            iSurgeon.surgeon$dispatch("1665716949", new Object[]{str, aHETemplateItem, arrayList});
            return;
        }
        h hVar = new h(str);
        hVar.f5155b = aHETemplateItem;
        hVar.f5156c.addAll(arrayList);
        AHEAppMonitor.h(hVar);
    }

    public static Context p() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "343502406") ? (Context) iSurgeon.surgeon$dispatch("343502406", new Object[0]) : D;
    }

    public static boolean v() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-215674467") ? ((Boolean) iSurgeon.surgeon$dispatch("-215674467", new Object[0])).booleanValue() : B;
    }

    public static void x(@NonNull AEApp aEApp, @Nullable l lVar) {
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-771639361")) {
            iSurgeon.surgeon$dispatch("-771639361", new Object[]{aEApp, lVar});
            return;
        }
        try {
            System.nanoTime();
            if (B) {
                return;
            }
            Context applicationContext = aEApp.getApplicationContext();
            if (applicationContext != null) {
                D = applicationContext;
            } else {
                D = aEApp;
            }
            if (D == null) {
                h hVar = new h("initialize");
                h.a aVar = new h.a("Engine", "SDK_InitEnv", 30018);
                String str = CodeInputView.EMPTY_TEXT;
                if (applicationContext == null) {
                    str = "applicationContext == null";
                }
                aVar.f5163e = str;
                hVar.f5156c.add(aVar);
                AHEAppMonitor.h(hVar);
            }
            B = true;
            if (lVar == null) {
                return;
            }
            C = lVar.f5209o;
            ub0.d.d dVar = lVar.f5203i;
            if (dVar != null) {
                b5.b.f(dVar);
            }
            ub0.d.c cVar = lVar.f5202h;
            if (cVar != null) {
                AHEAppMonitor.e(cVar);
            }
            AHELongSparseArray<v4.a> aHELongSparseArray = lVar.f5197c;
            if (aHELongSparseArray != null) {
                j.f5178a.putAll(aHELongSparseArray);
            }
            AHELongSparseArray<String> aHELongSparseArray2 = lVar.f5198d;
            if (aHELongSparseArray2 != null) {
                j.f5179b.putAll(aHELongSparseArray2);
            }
            if (C) {
                DebugUtil.setDebuggable(y());
            }
            int i11 = 0;
            while (true) {
                AHELongSparseArray<v4.a> aHELongSparseArray3 = j.f5178a;
                if (i11 >= aHELongSparseArray3.size()) {
                    break;
                }
                v4.a aVarValueAt = aHELongSparseArray3.valueAt(i11);
                if ((aVarValueAt instanceof AHEAbsDataParser) && !TextUtils.isEmpty(((AHEAbsDataParser) aVarValueAt).getAHEFunctionName())) {
                    s4.b.e(((AHEAbsDataParser) aVarValueAt).getAHEFunctionName(), (AHEAbsDataParser) aVarValueAt);
                }
                i11++;
            }
            AHELongSparseArray<a1> aHELongSparseArray4 = lVar.f5195a;
            if (aHELongSparseArray4 != null) {
                j.f5180c.putAll(aHELongSparseArray4);
            }
            AHELongSparseArray<String> aHELongSparseArray5 = lVar.f5196b;
            if (aHELongSparseArray5 != null) {
                j.f5181d.putAll(aHELongSparseArray5);
            }
            while (true) {
                AHELongSparseArray<a1> aHELongSparseArray6 = j.f5180c;
                if (i10 >= aHELongSparseArray6.size()) {
                    break;
                }
                a1 a1VarValueAt = aHELongSparseArray6.valueAt(i10);
                if ((a1VarValueAt instanceof AHEAbsEventHandler) && !TextUtils.isEmpty(((AHEAbsEventHandler) a1VarValueAt).getAHEFunctionName())) {
                    s4.b.e(((AHEAbsEventHandler) a1VarValueAt).getAHEFunctionName(), (AHEAbsEventHandler) a1VarValueAt);
                }
                i10++;
            }
            AHELongSparseArray<com.ahe.android.hybridengine.widget.u> aHELongSparseArray7 = lVar.f5199e;
            if (aHELongSparseArray7 != null) {
                j.f5182e.putAll(aHELongSparseArray7);
            }
            AHELongSparseArray<String> aHELongSparseArray8 = lVar.f5200f;
            if (aHELongSparseArray8 != null) {
                j.f5183f.putAll(aHELongSparseArray8);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            AHELongSparseArray<com.ahe.android.hybridengine.widget.u> aHELongSparseArray9 = lVar.f5201g;
            if (aHELongSparseArray9 != null) {
                j.f5184g.putAll(aHELongSparseArray9);
            }
            j.f5184g.putAll(g5.a.a().b());
            u5.f fVar = u5.f.f16403a;
            if (fVar.d()) {
                fVar.g("AHEOptimizePipeline", "init WidgetNode costTime: " + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
            ub0.d.b bVar = lVar.f5204j;
            if (bVar != null) {
                j.f5185h = bVar;
            }
            ub0.d.a aVar2 = lVar.f5205k;
            if (aVar2 != null) {
                j.f5186i = aVar2;
            }
            ub0.i iVar = lVar.f5207m;
            if (iVar != null) {
                j.f5189l = iVar;
            }
            ub0.g gVar = lVar.f5206l;
            if (gVar != null) {
                j.f5187j = gVar;
            }
            ub0.d.f fVar2 = lVar.f5212r;
            if (fVar2 != null) {
                j.f5188k = fVar2;
            }
            m4.a.A();
            int i12 = lVar.f5211q;
            if (i12 != 0) {
                o6.d.a(i12);
            }
            ub0.l lVar2 = lVar.f5216v;
            if (lVar2 != null) {
                com.ahe.android.hybridengine.monitor.f.i(lVar2);
            }
            ub0.e eVar = lVar.f5208n;
            if (eVar != null) {
                AHEDarkModeCenter.f4769b = eVar;
            }
            ub0.b bVar2 = lVar.f5214t;
            if (bVar2 != null) {
                j.f5190m = bVar2;
            }
            ub0.d.e eVar2 = lVar.f5213s;
            if (eVar2 != null) {
                j.f5191n = eVar2;
            }
            ub0.j jVar = lVar.f5215u;
            if (jVar != null) {
                j.f5192o = jVar;
            }
            AHEDarkModeCenter.f4768a = lVar.f5210p;
            System.nanoTime();
        } catch (Throwable th2) {
            try {
                if (y()) {
                    th2.printStackTrace();
                }
                h hVar2 = new h("initialize");
                h.a aVar3 = new h.a("Engine", "Engine_InitEnv", 30001);
                aVar3.f5163e = n4.a.a(th2);
                hVar2.f5156c.add(aVar3);
                f0(hVar2);
                AHEAppMonitor.h(hVar2);
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean y() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "489186878") ? ((Boolean) iSurgeon.surgeon$dispatch("489186878", new Object[0])).booleanValue() : C;
    }

    public final AHERuntimeContext A(Context context, AHERootView aHERootView, AHETemplateItem aHETemplateItem, JSONObject jSONObject, r rVar, AHERenderOptions aHERenderOptions) {
        AHERuntimeContext aHERuntimeContext;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1440925052")) {
            return (AHERuntimeContext) iSurgeon.surgeon$dispatch("-1440925052", new Object[]{this, context, aHERootView, aHETemplateItem, jSONObject, rVar, aHERenderOptions});
        }
        if (aHERootView == null || aHERootView.getExpandWidgetNode() == null) {
            g gVar = this.f4914c;
            aHERuntimeContext = new AHERuntimeContext();
            aHERuntimeContext.f4874r = new g0(gVar);
            aHERuntimeContext.f4861e = new AHERuntimeContext.a();
        } else {
            aHERuntimeContext = aHERootView.getExpandWidgetNode().getAHERuntimeContext();
            aHERuntimeContext.f4874r.f5145o = this.f4914c;
        }
        aHERuntimeContext.f4874r.f5141k = new WeakReference<>(context);
        g0 g0Var = aHERuntimeContext.f4874r;
        g0Var.f5137g = this.f4881f;
        g0Var.f5138h = this.f4882g;
        g0Var.b();
        aHERuntimeContext.f4874r.f5139i = new WeakReference<>(this.f4883h);
        g0 g0Var2 = aHERuntimeContext.f4874r;
        g0Var2.f5140j = this.f4884i;
        g0Var2.f5135e = this.f4887l;
        g0Var2.f5136f = this.f4886k;
        g0Var2.f5142l = new WeakReference<>(this.f4890o);
        g0 g0Var3 = aHERuntimeContext.f4874r;
        new WeakReference(this.f4891p);
        g0Var3.getClass();
        aHERuntimeContext.f4874r.f5144n = new WeakReference<>(rVar);
        aHERuntimeContext.f4874r.f5152v = new WeakReference<>(aHERootView);
        if (aHERenderOptions != null) {
            aHERuntimeContext.f4874r.f5146p = aHERenderOptions.c();
            aHERuntimeContext.f4874r.f5147q = aHERenderOptions.i();
            aHERuntimeContext.f4874r.f5133c = aHERenderOptions.f();
            aHERuntimeContext.f4874r.f5131a = aHERenderOptions.j();
            aHERuntimeContext.f4874r.f5132b = aHERenderOptions.b();
            if (aHERenderOptions.g() != null) {
                aHERuntimeContext.f4874r.f5153w = new a5.a(aHERenderOptions.g(), aHERuntimeContext);
            }
        }
        AHERuntimeContext.a aVar = aHERuntimeContext.f4861e;
        aVar.f4876a = aHETemplateItem;
        aVar.f4878c = new h(this.f4913b);
        AHERuntimeContext.a aVar2 = aHERuntimeContext.f4861e;
        aVar2.f4878c.f5158e = true;
        aVar2.f4877b = jSONObject;
        if (aHERootView != null && aHETemplateItem != null && aHETemplateItem.hasScript() && aHERootView.findWorkHandler() != null) {
            aHERootView.findWorkHandler().post(new a(aHERootView, aHETemplateItem, aHERuntimeContext));
        }
        return aHERuntimeContext;
    }

    public final void B() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2110166104")) {
            iSurgeon.surgeon$dispatch("-2110166104", new Object[]{this});
            return;
        }
        i4.b bVar = this.f4880e;
        if (bVar != null) {
            bVar.p();
        }
        k4.a aVar = this.f4894s;
        if (aVar != null && aVar.e() != null) {
            sh.e eVarE = this.f4894s.e();
            rh.a aVar2 = eVarE.f15824a;
            if (aVar2 != null) {
                HashMap map = aVar2.f15669a;
                if (map != null) {
                    try {
                        for (Map map2 : map.values()) {
                            if (map2 != null && !map2.isEmpty()) {
                                for (rh.e eVar : map2.values()) {
                                    if (eVar != null) {
                                        eVar.onDestroy();
                                    }
                                }
                            }
                        }
                        aVar2.f15669a.clear();
                        aVar2.f15669a = null;
                    } catch (Exception unused) {
                    }
                }
                eVarE.f15824a = null;
                sh.f.f15831e.removeCallbacksAndMessages(null);
            }
            this.f4894s = null;
        }
        com.ahe.android.hybridengine.animation.a aVar3 = this.f4895t;
        if (aVar3 != null) {
            aVar3.g();
            this.f4895t = null;
        }
        t5.c cVar = this.f4879d;
        if (cVar != null) {
            cVar.b();
        }
        v5.b bVar2 = this.f4901z;
        if (bVar2 != null) {
            bVar2.a();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1140974970")) {
            iSurgeon2.surgeon$dispatch("-1140974970", new Object[]{this});
        } else {
            com.ahe.android.hybridengine.eventchain.g gVar = this.f4900y;
            if (gVar != null) {
                gVar.d();
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "227491861")) {
            iSurgeon3.surgeon$dispatch("227491861", new Object[]{this});
            return;
        }
        try {
            AHEHandlerThread aHEHandlerThread = this.A;
            if (aHEHandlerThread != null) {
                aHEHandlerThread.quitSafely();
                this.A = null;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public final void C() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "483330924")) {
            iSurgeon.surgeon$dispatch("483330924", new Object[]{this});
        }
    }

    public final void D() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-548824037")) {
            iSurgeon.surgeon$dispatch("-548824037", new Object[]{this});
            return;
        }
        i4.b bVar = this.f4880e;
        if (bVar != null) {
            bVar.q();
        }
    }

    public final void E(int i10, AHERootView aHERootView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-843589413")) {
            iSurgeon.surgeon$dispatch("-843589413", new Object[]{this, aHERootView, Integer.valueOf(i10)});
        } else {
            if (aHERootView == null) {
                return;
            }
            aHERootView.onRootViewAppear(i10);
        }
    }

    public final void F(AHERootView aHERootView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-581402840")) {
            iSurgeon.surgeon$dispatch("-581402840", new Object[]{this, aHERootView});
        } else {
            if (aHERootView == null) {
                return;
            }
            aHERootView.onRootViewAppear(-1);
        }
    }

    public final void G(int i10, AHERootView aHERootView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "196987137")) {
            iSurgeon.surgeon$dispatch("196987137", new Object[]{this, aHERootView, Integer.valueOf(i10)});
        } else {
            if (aHERootView == null) {
                return;
            }
            aHERootView.onRootViewDisappear(i10);
        }
    }

    public final void H(AHERootView aHERootView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "6353474")) {
            iSurgeon.surgeon$dispatch("6353474", new Object[]{this, aHERootView});
        } else {
            if (aHERootView == null) {
                return;
            }
            aHERootView.onRootViewDisappear(-1);
        }
    }

    public final void I() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "526435712")) {
            iSurgeon.surgeon$dispatch("526435712", new Object[]{this});
        }
    }

    public final void J() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-385863450")) {
            iSurgeon.surgeon$dispatch("-385863450", new Object[]{this});
            return;
        }
        i4.b bVar = this.f4880e;
        if (bVar != null) {
            bVar.r();
        }
    }

    public final void K(@NonNull AHETemplateItem aHETemplateItem) {
        int i10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1695855817")) {
            iSurgeon.surgeon$dispatch("1695855817", new Object[]{this, aHETemplateItem});
            return;
        }
        aHETemplateItem.skipVersions = new ArrayList();
        if (TextUtils.isEmpty(aHETemplateItem.templateUrl)) {
            return;
        }
        char[] charArray = aHETemplateItem.templateUrl.toCharArray();
        int length = charArray.length - 1;
        while (true) {
            if (length < 0) {
                i10 = 0;
                break;
            } else {
                if (charArray[length] == '?') {
                    i10 = length + 1;
                    break;
                }
                length--;
            }
        }
        if (i10 > 0) {
            StringBuilder sb2 = new StringBuilder();
            while (i10 < charArray.length) {
                char c10 = charArray[i10];
                if (c10 != '=') {
                    sb2.append(c10);
                } else if (sb2.toString().equalsIgnoreCase("skipV")) {
                    StringBuilder sb3 = new StringBuilder();
                    for (int i11 = i10 + 1; i11 < charArray.length; i11++) {
                        char c11 = charArray[i11];
                        if (c11 == '&') {
                            sb2.setLength(0);
                            i10 = i11;
                            break;
                        }
                        sb3.append(c11);
                    }
                    aHETemplateItem.skipVersions.add(sb3.toString());
                } else {
                    sb2.setLength(0);
                }
                i10++;
            }
        }
    }

    public final void L(AHERootView aHERootView, JSONObject jSONObject) {
        AHEWidgetNode expandWidgetNode;
        JSONObject jSONObject2;
        AHEWidgetNode expandWidgetNode2;
        AHEWidgetNode expandWidgetNode3;
        JSONObject jSONObject3;
        k4.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-990764108")) {
            iSurgeon.surgeon$dispatch("-990764108", new Object[]{this, aHERootView, jSONObject});
            return;
        }
        try {
            if (androidx.fragment.app.g0.b(jSONObject)) {
                String string = jSONObject.getString("type");
                if ("BNAHE".equalsIgnoreCase(string) && (aVar = this.f4894s) != null) {
                    aVar.i(aHERootView, jSONObject);
                    com.ahe.android.hybridengine.animation.a aVar2 = this.f4895t;
                    if (aVar2 != null) {
                        aVar2.f(jSONObject);
                        return;
                    }
                    return;
                }
                if ("General".equalsIgnoreCase(string)) {
                    if (aHERootView != null && (expandWidgetNode3 = aHERootView.getExpandWidgetNode()) != null && (jSONObject3 = jSONObject.getJSONObject("params")) != null) {
                        String string2 = jSONObject3.getString("targetId");
                        if (TextUtils.isEmpty(string2) && jSONObject3.containsKey("target")) {
                            string2 = jSONObject3.getString("target");
                        }
                        String string3 = jSONObject3.getString(WVPluginManager.KEY_METHOD);
                        p4.f fVar = new p4.f(-1747756056147111305L);
                        fVar.j(jSONObject3);
                        fVar.k(string2);
                        fVar.l(string);
                        fVar.i(string3);
                        AHEWidgetNode aHEWidgetNodeQueryWidgetNodeByUserId = expandWidgetNode3.queryWidgetNodeByUserId(string2);
                        if (aHEWidgetNodeQueryWidgetNodeByUserId == null || aHEWidgetNodeQueryWidgetNodeByUserId.getReferenceNode() == null) {
                            expandWidgetNode3.sendBroadcastEvent(fVar);
                            return;
                        } else {
                            aHEWidgetNodeQueryWidgetNodeByUserId.postEvent(fVar);
                            return;
                        }
                    }
                    return;
                }
                if ("custom_event".equalsIgnoreCase(string)) {
                    JSONObject jSONObject4 = jSONObject.getJSONObject("params");
                    p4.f fVar2 = new p4.f(5176470697800537318L);
                    fVar2.j(jSONObject4);
                    if (aHERootView != null && (expandWidgetNode2 = aHERootView.getExpandWidgetNode()) != null) {
                        expandWidgetNode2.sendBroadcastEvent(fVar2);
                        return;
                    }
                    return;
                }
                if (aHERootView != null && (expandWidgetNode = aHERootView.getExpandWidgetNode()) != null && (jSONObject2 = jSONObject.getJSONObject("params")) != null) {
                    String string4 = jSONObject2.getString("targetId");
                    p4.f fVar3 = new p4.f(-1747756056147111305L);
                    fVar3.j(jSONObject2);
                    fVar3.k(string4);
                    fVar3.l(string);
                    AHEWidgetNode aHEWidgetNodeQueryWidgetNodeByUserId2 = expandWidgetNode.queryWidgetNodeByUserId(string4);
                    if (aHEWidgetNodeQueryWidgetNodeByUserId2 == null) {
                        expandWidgetNode.sendBroadcastEvent(fVar3);
                    } else {
                        aHEWidgetNodeQueryWidgetNodeByUserId2.postEvent(fVar3);
                    }
                }
            }
        } catch (Throwable th2) {
            n4.a.b(th2);
            String strB = b();
            if (TextUtils.isEmpty(strB)) {
                strB = "AHE";
            }
            AHEAppMonitor.k(strB, aHERootView.mTemplateItem, "Engine", "Engine_Post_Message", 30014, n4.a.a(th2));
        }
    }

    public final f0<AHERootView> M(Context context, AHETemplateItem aHETemplateItem) {
        AHERootView aHERootViewF;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1585211499")) {
            return (f0) iSurgeon.surgeon$dispatch("1585211499", new Object[]{this, context, aHETemplateItem});
        }
        if (aHETemplateItem == null) {
            return j(context, null);
        }
        AHEOptimizeConfig aHEOptimizeConfig = this.f4912a.f4784o;
        String str = this.f4913b;
        if (m4.a.q(str, aHEOptimizeConfig, aHETemplateItem)) {
            aHERootViewF = i4.d.d().e(context, aHETemplateItem, str);
            u5.f fVar = u5.f.f16403a;
            if (fVar.d()) {
                StringBuilder sb2 = new StringBuilder("preCreateView request success: ");
                sb2.append(aHERootViewF != null);
                fVar.g("AHEOptimizePipeline", sb2.toString());
            }
        } else {
            aHERootViewF = i4.d.d().f(context, aHETemplateItem, str);
        }
        if (aHERootViewF == null) {
            return j(context, aHETemplateItem);
        }
        if (y()) {
            b5.a.p("命中3.0预加载view:  " + aHETemplateItem.toString());
        }
        return new f0<>(aHERootViewF);
    }

    public final void N(Context context, AHETemplateItem aHETemplateItem, JSONObject jSONObject, AHERenderOptions aHERenderOptions) {
        i4.b bVar = this.f4880e;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-327101166")) {
            iSurgeon.surgeon$dispatch("-327101166", new Object[]{this, context, aHETemplateItem, jSONObject, -1, aHERenderOptions});
        } else {
            if (bVar == null || aHETemplateItem == null) {
                return;
            }
            bVar.A(new t0(this, m4.a.q(this.f4913b, this.f4912a.f4784o, aHETemplateItem), aHERenderOptions, context, aHETemplateItem, jSONObject));
        }
    }

    public final void O(AHERuntimeContext aHERuntimeContext, AHERenderOptions aHERenderOptions, @Nullable com.ahe.android.hybridengine.widget.recycler.f.b bVar) {
        i4.b bVar2 = this.f4880e;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "642146471")) {
            iSurgeon.surgeon$dispatch("642146471", new Object[]{this, aHERuntimeContext, aHERenderOptions, null, bVar});
        } else {
            if (bVar2 == null) {
                return;
            }
            bVar2.C(new v0(this, aHERenderOptions, o6.a.a(aHERuntimeContext.f4857a, aHERuntimeContext), bVar));
        }
    }

    public final void P(AHETemplateItem aHETemplateItem, AEApp aEApp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1941550764")) {
            iSurgeon.surgeon$dispatch("1941550764", new Object[]{this, aHETemplateItem, aEApp});
            return;
        }
        AHEWidgetNode aHEWidgetNodeA = new l0(this.f4914c, aEApp).f5240d.a(aHETemplateItem, z(aEApp, null, aHETemplateItem, new JSONObject(), this.f4888m, null), aEApp);
        if (aHEWidgetNodeA != null) {
            m5.h.e().f(b(), aHETemplateItem, aHEWidgetNodeA);
        }
    }

    public final void Q(AHEWidgetNode aHEWidgetNode, AHEWidgetRefreshOption aHEWidgetRefreshOption) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1958420421")) {
            iSurgeon.surgeon$dispatch("-1958420421", new Object[]{this, aHEWidgetNode, 0, aHEWidgetRefreshOption});
        } else {
            if (aHEWidgetNode == null) {
                return;
            }
            if (aHEWidgetRefreshOption == null) {
                aHEWidgetRefreshOption = new AHEWidgetRefreshOption();
            }
            aHEWidgetNode.setNeedParse(aHEWidgetRefreshOption);
            b5.a.a("完成局部刷新");
        }
    }

    public final void R(AHERootView aHERootView, AHERootView.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1456543600")) {
            iSurgeon.surgeon$dispatch("-1456543600", new Object[]{this, aHERootView, aVar});
        } else {
            if (aHERootView == null) {
                return;
            }
            aHERootView.registerAHERootViewLifeCycle(aVar);
        }
    }

    public final boolean S(long j10, v4.a aVar) {
        AHELongSparseArray<v4.a> aHELongSparseArray;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1081320787")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1081320787", new Object[]{this, Long.valueOf(j10), aVar})).booleanValue();
        }
        if (j10 == 0 || aVar == null || (aHELongSparseArray = this.f4881f) == null) {
            return false;
        }
        aHELongSparseArray.put(j10, aVar);
        if (aVar instanceof AHEAbsDataParser) {
            AHEAbsDataParser aHEAbsDataParser = (AHEAbsDataParser) aVar;
            if (!TextUtils.isEmpty(aHEAbsDataParser.getAHEFunctionName())) {
                String aHEFunctionName = aHEAbsDataParser.getAHEFunctionName();
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "877422638")) {
                    iSurgeon2.surgeon$dispatch("877422638", new Object[]{this, aHEFunctionName, aHEAbsDataParser});
                } else if (!TextUtils.isEmpty(aHEFunctionName)) {
                    this.f4898w.put(aHEFunctionName, aHEAbsDataParser);
                }
            }
        }
        return true;
    }

    public final boolean T(long j10, a1 a1Var) {
        AHELongSparseArray<a1> aHELongSparseArray;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "515447454")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("515447454", new Object[]{this, Long.valueOf(j10), a1Var})).booleanValue();
        }
        if (j10 == 0 || (aHELongSparseArray = this.f4883h) == null || a1Var == null) {
            return false;
        }
        aHELongSparseArray.put(j10, a1Var);
        return true;
    }

    public final void U(d5.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "834821294")) {
            iSurgeon.surgeon$dispatch("834821294", new Object[]{this, gVar});
            return;
        }
        if (gVar != null) {
            try {
                d5.b bVar = this.f4891p;
                if (bVar != null) {
                    bVar.g(gVar);
                }
            } catch (Throwable th2) {
                h hVar = new h(this.f4912a.f4770a);
                h.a aVar = new h.a("Engine", "Engine_Register_Notification", 30012);
                aVar.f5163e = n4.a.a(th2);
                hVar.f5156c.add(aVar);
                AHEAppMonitor.h(hVar);
            }
        }
    }

    public final void V(t5.a aVar, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2120097369")) {
            iSurgeon.surgeon$dispatch("-2120097369", new Object[]{this, aVar, Long.valueOf(j10)});
        } else {
            this.f4879d.d(aVar, j10);
        }
    }

    public final boolean W(long j10, com.ahe.android.hybridengine.widget.u uVar) {
        AHELongSparseArray<com.ahe.android.hybridengine.widget.u> aHELongSparseArray;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1470245166")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1470245166", new Object[]{this, Long.valueOf(j10), uVar})).booleanValue();
        }
        boolean zY = m4.a.y(this.f4913b, this.f4912a.f4784o);
        if (j10 == 0 || uVar == null) {
            return false;
        }
        if (zY && (aHELongSparseArray = this.f4887l) != null && (uVar instanceof AHEWrapperBuilder)) {
            aHELongSparseArray.put(j10, uVar);
        } else {
            AHELongSparseArray<com.ahe.android.hybridengine.widget.u> aHELongSparseArray2 = this.f4885j;
            if (aHELongSparseArray2 != null) {
                aHELongSparseArray2.put(j10, uVar);
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:153:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:156:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:178:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0258  */
    /* JADX WARN: Instruction removed from duplicated block: B:156:0x03d9, please report this as an issue */
    public final f0<AHERootView> X(Context context, AHERootView aHERootView, AHETemplateItem aHETemplateItem, JSONObject jSONObject, int i10, AHERenderOptions aHERenderOptions) {
        String str;
        String str2;
        String str3;
        h.a aVar;
        u5.f fVar;
        String str4;
        String str5;
        u5.f fVar2;
        AHERuntimeContext aHERuntimeContext;
        u5.f fVar3;
        u5.f fVar4;
        FalcoSpan falcoSpan;
        long j10;
        AHEngine aHEngine = this;
        AHETemplateItem aHETemplateItem2 = aHETemplateItem;
        AHEEngineConfig aHEEngineConfig = aHEngine.f4912a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1770208095")) {
            return (f0) iSurgeon.surgeon$dispatch("1770208095", new Object[]{aHEngine, context, aHERootView, aHETemplateItem2, jSONObject, Integer.valueOf(i10), aHERenderOptions});
        }
        String str6 = aHEngine.f4913b;
        try {
            if (aHETemplateItem2 == null) {
                b5.b.b(str6, "AHETemplate 为空 + positon=" + i10);
                f0<AHERootView> f0Var = new f0<>();
                f0Var.f(null);
                h hVar = new h(str6);
                h.a aVar2 = new h.a("Engine", "Engine_Render", 30015);
                StringBuilder sb2 = new StringBuilder("position=");
                sb2.append(i10);
                sb2.append("data=");
                sb2.append(jSONObject != null ? "data is not null" : "data is null");
                aVar2.f5163e = sb2.toString();
                hVar.f5156c.add(aVar2);
                f0Var.d(hVar);
                return f0Var;
            }
            if (!aHETemplateItem2.checkValid()) {
                f0<AHERootView> f0Var2 = new f0<>();
                f0Var2.f(null);
                h hVar2 = new h(str6);
                h.a aVar3 = new h.a("Engine", "Engine_Render", 30016);
                StringBuilder sb3 = new StringBuilder("参数校验不合法 position=");
                sb3.append(i10);
                sb3.append("data=");
                sb3.append(jSONObject != null ? "data is not null" : "data is null");
                aVar3.f5163e = sb3.toString();
                hVar2.f5156c.add(aVar3);
                f0Var2.d(hVar2);
                AHEAppMonitor.h(hVar2);
                return f0Var2;
            }
            AHETraceUtil.b("AHE-RenderTemplate", " : ", aHETemplateItem2.getIdentifier());
            if (m4.a.q(str6, aHEEngineConfig.f4784o, aHETemplateItem2)) {
                try {
                    if (!(aHERootView instanceof AHEOptimizeRootView) || ((AHEOptimizeRootView) aHERootView).isDowngradePipeline()) {
                        str4 = "deviceLevel";
                        str = "Engine_Render";
                        str5 = "initDelay";
                    } else {
                        u5.f fVar5 = u5.f.f16403a;
                        if (fVar5.d()) {
                            fVar5.g("AHEOptimizePipeline", "start optimize render " + aHETemplateItem2.name);
                        }
                        long jNanoTime = System.nanoTime();
                        AHERenderOptions aHERenderOptions2 = aHERenderOptions == null ? AHERenderOptions.f4818l : aHERenderOptions;
                        AHEOptimizeRootView aHEOptimizeRootView = (AHEOptimizeRootView) aHERootView;
                        str = "Engine_Render";
                        str4 = "deviceLevel";
                        str5 = "initDelay";
                        try {
                            AHERuntimeContext aHERuntimeContextA = aHEngine.A(context, aHEOptimizeRootView, aHETemplateItem2, jSONObject, aHEngine.f4896u, aHERenderOptions2);
                            f0<AHERootView> f0VarL = aHEngine.f4896u.l(aHEOptimizeRootView, aHERuntimeContextA, i10, aHERenderOptions2);
                            if (fVar5.d()) {
                                fVar2 = fVar5;
                                fVar2.g("AHEOptimizePipeline", "render error " + f0VarL.a().toString());
                            } else {
                                fVar2 = fVar5;
                            }
                            long jNanoTime2 = System.nanoTime() - jNanoTime;
                            aHERuntimeContextA.i0("renderTemplateTime", String.valueOf(jNanoTime2 / 1000000.0f));
                            try {
                                aHERuntimeContextA.i0("isNewPipeline", "true");
                                if (j.c() != null) {
                                    aHERuntimeContextA.i0(str4, String.valueOf(j.c().getDeviceLevel()));
                                }
                                AHEJSExportManager aHEJSExportManager = AHEJSExportManager.INSTANCE;
                                aHERuntimeContextA.i0(str5, String.valueOf(aHEJSExportManager.isEnableDelayed()));
                                String abParams = aHEJSExportManager.getAbParams();
                                if (abParams != null) {
                                    aHERuntimeContextA.i0("abParams", abParams);
                                }
                                if (m4.a.u()) {
                                    aHERuntimeContextA.F0(jNanoTime2, false, true);
                                    aHEngine = this;
                                    fVar3 = fVar2;
                                    aHERuntimeContext = aHERuntimeContextA;
                                } else {
                                    aHERuntimeContext = aHERuntimeContextA;
                                    fVar3 = fVar2;
                                    aHEngine = this;
                                    aHEngine.g0(aHETemplateItem, "Engine_Render", jNanoTime2, aHERuntimeContextA.g());
                                }
                                if (fVar3.d()) {
                                    fVar4 = fVar3;
                                    fVar4.g("AHEOptimizePipeline", "render performTrackData " + JSON.toJSONString(aHERuntimeContext.g()));
                                } else {
                                    fVar4 = fVar3;
                                }
                                AHEOptimizeRootView aHEOptimizeRootView2 = (AHEOptimizeRootView) f0VarL.f5124a;
                                if (aHEOptimizeRootView2 != null && aHEOptimizeRootView2.isDowngradePipeline()) {
                                    if (fVar4.d()) {
                                        fVar4.g("AHEOptimizePipeline", "render isDowngradePipeline, render in old pipeline ");
                                    }
                                }
                                if (aHERuntimeContext.W() != null) {
                                    aHERuntimeContext.W().a(null, true);
                                }
                                return f0VarL;
                            } catch (Throwable th2) {
                                th = th2;
                                aHETemplateItem2 = aHETemplateItem;
                                str2 = "Engine";
                                str3 = "AHEOptimizePipeline";
                                if (y()) {
                                    th.printStackTrace();
                                }
                                h hVar3 = new h(str6);
                                hVar3.f5155b = aHETemplateItem2;
                                aVar = new h.a(str2, str, 30004);
                                aVar.f5163e = n4.a.a(th);
                                hVar3.f5156c.add(aVar);
                                AHEAppMonitor.h(hVar3);
                                AHETraceUtil.c();
                                fVar = u5.f.f16403a;
                                if (!fVar.d()) {
                                    return null;
                                }
                                fVar.g(str3, "AHEOptimizePipeline  render exception: " + aVar.f5163e);
                                return null;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    str = "Engine_Render";
                }
            } else {
                str4 = "deviceLevel";
                str = "Engine_Render";
                str5 = "initDelay";
            }
            long jNanoTime3 = System.nanoTime();
            AHERenderOptions aHERenderOptions3 = aHERenderOptions == null ? AHERenderOptions.f4818l : aHERenderOptions;
            try {
                AHERuntimeContext aHERuntimeContextZ = aHEngine.z(context, aHERootView, aHETemplateItem, jSONObject, aHEngine.f4888m, aHERenderOptions3);
                if (aHERootView instanceof AHEOptimizeRootView) {
                    aHERuntimeContextZ.s0(((AHEOptimizeRootView) aHERootView).isDowngradePipeline());
                }
                if (aHERenderOptions3.d() != null) {
                    try {
                        if (aHEEngineConfig.s()) {
                            FalcoSpan falcoSpanE = c5.a.e("renderTemplateTime", aHERenderOptions3.d());
                            str3 = "AHEOptimizePipeline";
                            try {
                                str6 = str6;
                                try {
                                    try {
                                        str2 = "Engine";
                                        try {
                                            c5.a.p(falcoSpanE, "renderForTemplate", "templateInfo:name:" + aHETemplateItem.name + ",version:" + aHETemplateItem.version);
                                            aHERuntimeContextZ.y0(falcoSpanE);
                                            falcoSpan = falcoSpanE;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            aHETemplateItem2 = aHETemplateItem;
                                            if (y()) {
                                                th.printStackTrace();
                                            }
                                            h hVar4 = new h(str6);
                                            hVar4.f5155b = aHETemplateItem2;
                                            aVar = new h.a(str2, str, 30004);
                                            aVar.f5163e = n4.a.a(th);
                                            hVar4.f5156c.add(aVar);
                                            AHEAppMonitor.h(hVar4);
                                            AHETraceUtil.c();
                                            fVar = u5.f.f16403a;
                                            if (!fVar.d()) {
                                                return null;
                                            }
                                            fVar.g(str3, "AHEOptimizePipeline  render exception: " + aVar.f5163e);
                                            return null;
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        str2 = "Engine";
                                        aHETemplateItem2 = aHETemplateItem;
                                        if (y()) {
                                            th.printStackTrace();
                                        }
                                        h hVar5 = new h(str6);
                                        hVar5.f5155b = aHETemplateItem2;
                                        aVar = new h.a(str2, str, 30004);
                                        aVar.f5163e = n4.a.a(th);
                                        hVar5.f5156c.add(aVar);
                                        AHEAppMonitor.h(hVar5);
                                        AHETraceUtil.c();
                                        fVar = u5.f.f16403a;
                                        if (!fVar.d()) {
                                            return null;
                                        }
                                        fVar.g(str3, "AHEOptimizePipeline  render exception: " + aVar.f5163e);
                                        return null;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                str6 = str6;
                            }
                        } else {
                            str6 = str6;
                            str2 = "Engine";
                            str3 = "AHEOptimizePipeline";
                            falcoSpan = null;
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        str6 = str6;
                        str2 = "Engine";
                        str3 = "AHEOptimizePipeline";
                    }
                } else {
                    str6 = str6;
                    str2 = "Engine";
                    str3 = "AHEOptimizePipeline";
                    falcoSpan = null;
                }
                i4.b bVar = aHEngine.f4880e;
                if (bVar != null) {
                    bVar.j(aHERuntimeContextZ);
                }
                f0<AHERootView> f0VarM = aHEngine.f4888m.m(aHERootView, aHERuntimeContextZ, i10, aHERenderOptions3);
                if (y() && f0VarM != null && f0VarM.c()) {
                    b5.a.f("AEHybridX", f0VarM.a().toString());
                }
                long jNanoTime4 = System.nanoTime() - jNanoTime3;
                if (y()) {
                    f0VarM.e(new t());
                    f0VarM.b().f5316a = jNanoTime4 / 1000000.0f;
                }
                aHERuntimeContextZ.i0("renderTemplateTime", String.valueOf(jNanoTime4 / 1000000.0f));
                if (j.c() != null) {
                    aHERuntimeContextZ.i0(str4, String.valueOf(j.c().getDeviceLevel()));
                }
                AHEJSExportManager aHEJSExportManager2 = AHEJSExportManager.INSTANCE;
                aHERuntimeContextZ.i0(str5, String.valueOf(aHEJSExportManager2.isEnableDelayed()));
                String abParams2 = aHEJSExportManager2.getAbParams();
                if (abParams2 != null) {
                    aHERuntimeContextZ.i0("abParams", abParams2);
                }
                if (m4.a.u()) {
                    aHERuntimeContextZ.F0(jNanoTime4, false, true);
                    j10 = jNanoTime4;
                    aHETemplateItem2 = aHETemplateItem;
                } else {
                    j10 = jNanoTime4;
                    Map<String, String> mapG = aHERuntimeContextZ.g();
                    aHETemplateItem2 = aHETemplateItem;
                    try {
                        aHEngine.g0(aHETemplateItem2, "Engine_Render", j10, mapG);
                    } catch (Throwable th10) {
                        th = th10;
                        if (y()) {
                            th.printStackTrace();
                        }
                        h hVar6 = new h(str6);
                        hVar6.f5155b = aHETemplateItem2;
                        aVar = new h.a(str2, str, 30004);
                        aVar.f5163e = n4.a.a(th);
                        hVar6.f5156c.add(aVar);
                        AHEAppMonitor.h(hVar6);
                        AHETraceUtil.c();
                        fVar = u5.f.f16403a;
                        if (!fVar.d()) {
                            return null;
                        }
                        fVar.g(str3, "AHEOptimizePipeline  render exception: " + aVar.f5163e);
                        return null;
                    }
                }
                c5.a.k(falcoSpan);
                AHETraceUtil.c();
                com.ahe.android.hybridengine.monitor.e.a("AHE-RenderTemplate", j10, aHETemplateItem2);
                if (aHERuntimeContextZ.W() == null) {
                    return f0VarM;
                }
                aHERuntimeContextZ.W().a(null, true);
                return f0VarM;
            } catch (Throwable th11) {
                th = th11;
                aHETemplateItem2 = aHETemplateItem;
                str2 = "Engine";
                str3 = "AHEOptimizePipeline";
                if (y()) {
                    th.printStackTrace();
                }
                h hVar7 = new h(str6);
                hVar7.f5155b = aHETemplateItem2;
                aVar = new h.a(str2, str, 30004);
                aVar.f5163e = n4.a.a(th);
                hVar7.f5156c.add(aVar);
                AHEAppMonitor.h(hVar7);
                AHETraceUtil.c();
                fVar = u5.f.f16403a;
                if (!fVar.d()) {
                    return null;
                }
                fVar.g(str3, "AHEOptimizePipeline  render exception: " + aVar.f5163e);
                return null;
            }
        } catch (Throwable th12) {
            th = th12;
            str = "Engine_Render";
        }
    }

    public final f0<AHERootView> Y(Context context, JSONObject jSONObject, @NonNull AHERootView aHERootView, int i10, int i11, Object obj) {
        AHEngine aHEngine;
        Throwable th2;
        AHETemplateItem aHETemplateItem;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1544847099")) {
            return (f0) iSurgeon.surgeon$dispatch("-1544847099", new Object[]{this, context, jSONObject, aHERootView, Integer.valueOf(i10), Integer.valueOf(i11), obj});
        }
        try {
            aHETemplateItem = aHERootView.mTemplateItem;
            try {
                aHEngine = this;
                try {
                    return aHEngine.X(context, aHERootView, aHETemplateItem, jSONObject, -1, new AHERenderOptions.a().k(i10).c(i11).f(obj).a());
                } catch (Throwable th3) {
                    th = th3;
                    th2 = th;
                    if (y()) {
                        th2.printStackTrace();
                    }
                    h hVar = new h(aHEngine.f4913b);
                    hVar.f5155b = aHETemplateItem;
                    h.a aVar = new h.a("Engine", "Engine_Render", 30004);
                    aVar.f5163e = n4.a.a(th2);
                    hVar.f5156c.add(aVar);
                    AHEAppMonitor.h(hVar);
                    return null;
                }
            } catch (Throwable th4) {
                th = th4;
                aHEngine = this;
            }
        } catch (Throwable th5) {
            aHEngine = this;
            th2 = th5;
            aHETemplateItem = null;
        }
    }

    public final f0<AHERootView> Z(AHERootView aHERootView, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1917925887")) {
            return (f0) iSurgeon.surgeon$dispatch("1917925887", new Object[]{this, aHERootView, jSONObject});
        }
        String str = this.f4913b;
        try {
            if (aHERootView != null) {
                try {
                    if (aHERootView.getContext() != null && aHERootView.mTemplateItem != null) {
                        return Y(aHERootView.getContext(), jSONObject, aHERootView, o6.d.f(), o6.d.e(), null);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    if (y()) {
                        th3.printStackTrace();
                    }
                    h hVar = new h(str);
                    if (aHERootView != null) {
                        hVar.f5155b = aHERootView.mTemplateItem;
                    }
                    h.a aVar = new h.a("Engine", "Engine_Render", 30004);
                    aVar.f5163e = n4.a.a(th3);
                    hVar.f5156c.add(aVar);
                    AHEAppMonitor.h(hVar);
                    return new f0<>(hVar);
                }
            }
            h hVar2 = new h(str);
            h.a aVar2 = new h.a("Engine", "Engine_Render", 30004);
            aVar2.f5163e = "AHERootView == null || AHERootView.getContext() == null || AHERootView.AHETemplateItem == null";
            hVar2.f5156c.add(aVar2);
            AHEAppMonitor.h(hVar2);
            return new f0<>(hVar2);
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public final void a0(AHERootView aHERootView, JSONObject jSONObject, AHERenderOptions aHERenderOptions) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "735792148")) {
            return;
        }
        String str = this.f4913b;
        try {
            if (aHERootView != null) {
                try {
                    if (aHERootView.getContext() != null && aHERootView.mTemplateItem != null) {
                        X(aHERootView.getContext(), aHERootView, aHERootView.mTemplateItem, jSONObject, 0, aHERenderOptions);
                        return;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    if (y()) {
                        th3.printStackTrace();
                    }
                    h hVar = new h(str);
                    if (aHERootView != null) {
                        hVar.f5155b = aHERootView.mTemplateItem;
                    }
                    h.a aVar = new h.a("Engine", "Engine_Render", 30004);
                    aVar.f5163e = n4.a.a(th3);
                    hVar.f5156c.add(aVar);
                    AHEAppMonitor.h(hVar);
                    return;
                }
            }
            h hVar2 = new h(str);
            h.a aVar2 = new h.a("Engine", "Engine_Render", 30004);
            aVar2.f5163e = "AHERootView == null || AHERootView.getContext() == null || AHERootView.AHETemplateItem == null";
            hVar2.f5156c.add(aVar2);
            AHEAppMonitor.h(hVar2);
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public final void b0(Context context, AHETemplateItem aHETemplateItem, JSONObject jSONObject, int i10, AHERenderOptions aHERenderOptions, ANCHomeUltronAHEAdapterDelegate.HomeHolder.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-684414564")) {
            iSurgeon.surgeon$dispatch("-684414564", new Object[]{this, context, null, aHETemplateItem, jSONObject, Integer.valueOf(i10), aHERenderOptions, bVar});
            return;
        }
        i4.b bVar2 = this.f4880e;
        if (bVar2 == null) {
            bVar.a((AHERuntimeContext) null, (Throwable) null);
        } else {
            bVar2.A(new u0(this, aHERenderOptions, context, aHETemplateItem, jSONObject, bVar));
        }
    }

    public final void c0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1178851828")) {
            iSurgeon.surgeon$dispatch("1178851828", new Object[]{this});
            return;
        }
        u uVar = this.f4893r;
        if (uVar != null) {
            uVar.e();
        }
        i4.b bVar = this.f4880e;
        if (bVar != null) {
            bVar.w();
        }
        com.ahe.android.hybridengine.eventchain.g gVarQ = q();
        if (gVarQ != null) {
            gVarQ.l();
        }
    }

    public final void d(d5.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1068297246")) {
            iSurgeon.surgeon$dispatch("-1068297246", new Object[]{this, gVar});
            return;
        }
        d5.b bVar = this.f4891p;
        if (bVar != null) {
            if (bVar.d() == null) {
                bVar.g(new c());
            }
            bVar.b(gVar);
        }
    }

    public final void d0(AHERootView aHERootView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "663613741")) {
            iSurgeon.surgeon$dispatch("663613741", new Object[]{this, aHERootView});
            return;
        }
        if (this.f4897v == null) {
            g gVar = this.f4914c;
            j5.b bVar = new j5.b();
            bVar.f14199a = false;
            bVar.f14200b = false;
            bVar.f14201c = false;
            bVar.f14204f = new HashMap(8);
            UUID.randomUUID().toString();
            bVar.f14202d = new k0(gVar, false);
            AHEngine aHEngineE = gVar.e();
            aHEngineE.getClass();
            ISurgeon iSurgeon2 = $surgeonFlag;
            bVar.f14203e = new r(gVar, InstrumentAPI.support(iSurgeon2, "-1838070764") ? (l0) iSurgeon2.surgeon$dispatch("-1838070764", new Object[]{aHEngineE}) : aHEngineE.f4889n);
            this.f4897v = bVar;
        }
        this.f4897v.a(aHERootView);
        this.f4897v.b(aHERootView);
    }

    public final void e0(List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-443233335")) {
            return;
        }
        try {
            this.f4889n.m(list);
        } catch (Throwable th2) {
            if (y()) {
                th2.printStackTrace();
            }
            h hVar = new h(this.f4913b);
            h.a aVar = new h.a("Engine", "Engine_Download", 30019);
            aVar.f5163e = "downLoadTemplates error " + n4.a.a(th2);
            hVar.f5156c.add(aVar);
            AHEAppMonitor.h(hVar);
        }
    }

    public final void g(@NonNull Context context, @NonNull List list, @Nullable j4.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "826306084")) {
            iSurgeon.surgeon$dispatch("826306084", new Object[]{this, context, list, aVar, Boolean.TRUE});
            return;
        }
        i4.b bVar = this.f4880e;
        if (bVar == null) {
            return;
        }
        bVar.x(new w0(this, list, context, aVar));
    }

    public final void g0(AHETemplateItem aHETemplateItem, String str, long j10, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "274623377")) {
            iSurgeon.surgeon$dispatch("274623377", new Object[]{this, aHETemplateItem, str, Long.valueOf(j10), map});
        } else {
            AHEAppMonitor.l(0, this.f4913b, "Engine", str, aHETemplateItem, map, j10);
        }
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-435052708")) {
            iSurgeon.surgeon$dispatch("-435052708", new Object[]{this, Boolean.FALSE});
            return;
        }
        String str = this.f4913b;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m5.h.e().a(str);
    }

    public final void h0(d5.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1779985707")) {
            iSurgeon.surgeon$dispatch("-1779985707", new Object[]{this, gVar});
            return;
        }
        if (gVar != null) {
            try {
                d5.b bVar = this.f4891p;
                if (bVar == null) {
                    return;
                }
                bVar.h(gVar);
            } catch (Throwable th2) {
                n4.a.a(th2);
                h hVar = new h(this.f4912a.f4770a);
                h.a aVar = new h.a("Engine", "Engine_Register_Notification", 30017);
                aVar.f5163e = n4.a.a(th2);
                hVar.f5156c.add(aVar);
                AHEAppMonitor.h(hVar);
            }
        }
    }

    public final void i0(t5.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-171161020")) {
            iSurgeon.surgeon$dispatch("-171161020", new Object[]{this, aVar});
        } else {
            this.f4879d.e(aVar);
        }
    }

    public final f0<AHERootView> j(Context context, AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1596846258")) {
            return (f0) iSurgeon.surgeon$dispatch("1596846258", new Object[]{this, context, aHETemplateItem});
        }
        if (aHETemplateItem == null) {
            AHERootView aHERootView = new AHERootView(context);
            aHERootView.setLayoutParams(new ViewGroup.LayoutParams(0, 0));
            aHERootView.mTemplateItem = null;
            aHERootView.setBindingXManagerWeakReference(this.f4894s);
            return new f0<>(aHERootView);
        }
        if (m4.a.q(this.f4913b, this.f4912a.j(), aHETemplateItem)) {
            return this.f4896u.e(context, aHETemplateItem);
        }
        AHERootView aHERootView2 = new AHERootView(context);
        aHERootView2.setLayoutParams(new ViewGroup.LayoutParams(0, 0));
        aHERootView2.mTemplateItem = aHETemplateItem;
        aHERootView2.setBindingXManagerWeakReference(this.f4894s);
        aHERootView2.setAHEAnimationManagerWeakReference(this.f4895t);
        return new f0<>(aHERootView2);
    }

    public final void k(List<AHETemplateItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "774544515")) {
            iSurgeon.surgeon$dispatch("774544515", new Object[]{this, list});
            return;
        }
        try {
            this.f4889n.f(list);
        } catch (Throwable th2) {
            if (y()) {
                th2.printStackTrace();
            }
            h hVar = new h(this.f4913b);
            h.a aVar = new h.a("Engine", "Engine_Download", 30005);
            aVar.f5163e = "downLoadTemplates error " + n4.a.a(th2);
            hVar.f5156c.add(aVar);
            AHEAppMonitor.h(hVar);
        }
    }

    @Nullable
    public final AHETemplateItem l(AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1447750566")) {
            return (AHETemplateItem) iSurgeon.surgeon$dispatch("1447750566", new Object[]{this, aHETemplateItem});
        }
        l0 l0Var = this.f4889n;
        if (l0Var != null) {
            return l0Var.g(aHETemplateItem);
        }
        h hVar = new h(this.f4913b);
        h.a aVar = new h.a("Engine", "Engine_Fetch", 30005);
        aVar.f5163e = "fetchPresetTemplate AHETemplateManager == null";
        hVar.f5156c.add(aVar);
        AHEAppMonitor.h(hVar);
        return null;
    }

    public final AHETemplateItem m(AHETemplateItem aHETemplateItem) {
        String str = this.f4913b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "424732775")) {
            return (AHETemplateItem) iSurgeon.surgeon$dispatch("424732775", new Object[]{this, aHETemplateItem});
        }
        if (aHETemplateItem == null) {
            return null;
        }
        try {
            try {
                K(aHETemplateItem);
            } catch (Throwable th2) {
                n4.a.b(th2);
                h hVar = new h(str);
                h.a aVar = new h.a("Engine", "Engine_Fetch", 30006);
                hVar.f5155b = aHETemplateItem;
                aVar.f5163e = n4.a.a(th2);
                hVar.f5156c.add(aVar);
                AHEAppMonitor.h(hVar);
                aHETemplateItem.skipVersions = null;
            }
            long jNanoTime = System.nanoTime();
            AHETemplateItem aHETemplateItemH = this.f4889n.h(aHETemplateItem);
            long jNanoTime2 = System.nanoTime() - jNanoTime;
            u5.f fVar = u5.f.f16403a;
            if (fVar.d() && aHETemplateItemH.isBatchHotLoad()) {
                fVar.a("fetchTemplate time " + jNanoTime2);
            }
            g0(aHETemplateItem, "Engine_Fetch", jNanoTime2, AHEAppMonitor.c(jNanoTime2));
            return aHETemplateItemH;
        } catch (Throwable th3) {
            if (y()) {
                th3.printStackTrace();
            }
            h hVar2 = new h(str);
            h.a aVar2 = new h.a("Engine", "Engine_Fetch", 30006);
            hVar2.f5155b = aHETemplateItem;
            aVar2.f5163e = n4.a.a(th3);
            hVar2.f5156c.add(aVar2);
            AHEAppMonitor.h(hVar2);
            return null;
        }
    }

    public final l5.a n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1798178625")) {
            return (l5.a) iSurgeon.surgeon$dispatch("-1798178625", new Object[]{this});
        }
        return null;
    }

    @Nullable
    public final v5.b o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1759363523") ? (v5.b) iSurgeon.surgeon$dispatch("1759363523", new Object[]{this}) : this.f4901z;
    }

    public final com.ahe.android.hybridengine.eventchain.g q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1039427504") ? (com.ahe.android.hybridengine.eventchain.g) iSurgeon.surgeon$dispatch("1039427504", new Object[]{this}) : this.f4900y;
    }

    public final AHEHandlerThread r() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1133364839")) {
            return (AHEHandlerThread) iSurgeon.surgeon$dispatch("1133364839", new Object[]{this});
        }
        if (this.A == null) {
            AHEHandlerThread aHEHandlerThread = new AHEHandlerThread("AHESnapshot");
            this.A = aHEHandlerThread;
            aHEHandlerThread.start();
        }
        return this.A;
    }

    @Nullable
    public final i4.b s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1484599866") ? (i4.b) iSurgeon.surgeon$dispatch("-1484599866", new Object[]{this}) : this.f4880e;
    }

    public final Map<String, x> t() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "428556688")) {
            return (Map) iSurgeon.surgeon$dispatch("428556688", new Object[]{this});
        }
        if (this.f4899x == null) {
            this.f4899x = new ConcurrentHashMap();
        }
        return this.f4899x;
    }

    public final a0 u() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1206435467")) {
            return (a0) iSurgeon.surgeon$dispatch("1206435467", new Object[]{this});
        }
        return null;
    }

    public final l0 w() {
        p5.b bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1446630316")) {
            return (l0) iSurgeon.surgeon$dispatch("1446630316", new Object[]{this});
        }
        l0 l0Var = new l0(this.f4914c, D);
        if (y()) {
            try {
                Class<?> cls = Class.forName("com.taobao.android.dinamicx.AHEDevTemplateManager");
                Method method = cls.getMethod("getAHEDevFileManager", new Class[0]);
                l0 l0Var2 = null;
                if (method != null) {
                    method.setAccessible(true);
                    bVar = (p5.b) method.invoke(null, new Object[0]);
                } else {
                    bVar = null;
                }
                Method method2 = cls.getMethod("newAHEDevTemplateManager", g.class, Context.class);
                if (method2 != null) {
                    method2.setAccessible(true);
                    l0Var2 = (l0) method2.invoke(null, this.f4914c, D);
                }
                if (l0Var2 != null && bVar != null) {
                    p5.b.i(bVar);
                    return l0Var2;
                }
            } catch (Exception unused) {
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return l0Var;
    }

    public final AHERuntimeContext z(Context context, AHERootView aHERootView, AHETemplateItem aHETemplateItem, JSONObject jSONObject, d0 d0Var, AHERenderOptions aHERenderOptions) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1608507630")) {
            return (AHERuntimeContext) iSurgeon.surgeon$dispatch("1608507630", new Object[]{this, context, aHERootView, aHETemplateItem, jSONObject, d0Var, aHERenderOptions});
        }
        g gVar = this.f4914c;
        AHERuntimeContext aHERuntimeContext = new AHERuntimeContext();
        g0 g0Var = new g0(gVar);
        aHERuntimeContext.f4874r = g0Var;
        g0Var.f5141k = new WeakReference<>(context);
        g0 g0Var2 = aHERuntimeContext.f4874r;
        g0Var2.f5137g = this.f4881f;
        g0Var2.f5138h = this.f4882g;
        g0Var2.f5139i = new WeakReference<>(this.f4883h);
        g0 g0Var3 = aHERuntimeContext.f4874r;
        g0Var3.f5140j = this.f4884i;
        g0Var3.f5135e = this.f4885j;
        g0Var3.f5136f = this.f4886k;
        g0Var3.f5142l = new WeakReference<>(this.f4890o);
        aHERuntimeContext.f4874r.f5143m = new WeakReference<>(d0Var);
        g0 g0Var4 = aHERuntimeContext.f4874r;
        new WeakReference(this.f4891p);
        g0Var4.getClass();
        aHERuntimeContext.f4874r.f5152v = new WeakReference<>(aHERootView);
        aHERuntimeContext.f4874r.b();
        aHERuntimeContext.f4875s = aHETemplateItem;
        aHERuntimeContext.q0(jSONObject);
        h hVar = new h(this.f4913b);
        aHERuntimeContext.f4867k = hVar;
        hVar.f5155b = aHETemplateItem;
        aHERuntimeContext.f4872p = 0;
        if (aHERenderOptions != null) {
            aHERuntimeContext.f4874r.f5146p = aHERenderOptions.c();
            aHERuntimeContext.f4874r.f5147q = aHERenderOptions.i();
            aHERuntimeContext.f4874r.f5133c = aHERenderOptions.f();
            aHERuntimeContext.f4874r.f5131a = aHERenderOptions.j();
            aHERuntimeContext.f4874r.f5132b = aHERenderOptions.b();
            if (aHERenderOptions.g() != null) {
                aHERuntimeContext.f4874r.f5153w = new a5.a(aHERenderOptions.g(), aHERuntimeContext);
            }
        }
        if (aHERootView != null && aHETemplateItem != null && aHETemplateItem.hasScript() && aHERootView.findWorkHandler() != null) {
            aHERootView.findWorkHandler().post(new d(aHERootView, aHETemplateItem, aHERuntimeContext));
        }
        return aHERuntimeContext;
    }
}
