package com.aliexpress.android.aehome.modules.searchBar;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.h;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.aehome.modules.base.BaseHomeModule;
import com.aliexpress.android.aehome.modules.searchBar.types.RefreshReason;
import com.aliexpress.android.aehome.modules.searchBar.ui.SearchBarSnapshotController;
import com.aliexpress.android.aehome.modules.searchBar.ui.d;
import com.aliexpress.android.aehome.modules.searchBar.viewmodel.AtmosphereSubscriber;
import com.aliexpress.android.aehome.modules.searchBar.viewmodel.SearchBarRefreshHub;
import com.aliexpress.android.aehome.modules.searchBar.viewmodel.f;
import com.aliexpress.android.aehome.page.preload.HomePreloadManager;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.taobao.android.ultron.common.model.IDMComponent;
import hw.g;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kotlin.text.s;
import kotlin.text.t;
import kv1.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vv.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class SearchBarModule extends BaseHomeModule {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public LinearLayout c;

    @Nullable
    public x0 d;

    @Nullable
    public String e;

    @Nullable
    public AHETemplateItem f;

    @Nullable
    public String g;

    @Nullable
    public AHERootView h;

    @Nullable
    public volatile e i;

    @Nullable
    public hw.c j;

    @Nullable
    public f k;

    @Nullable
    public SearchBarRefreshHub l;

    @Nullable
    public AtmosphereSubscriber m;

    @Nullable
    public SearchBarSnapshotController n;

    @Nullable
    public volatile zv.b o;
    public volatile boolean p;

    @Nullable
    public d q;

    @Nullable
    public vv.d r;

    @NotNull
    public g s;
    public boolean t;

    @Nullable
    public com.aliexpress.component.ahe.event.a u;
    public volatile boolean v;

    public static final void q(SearchBarModule searchBarModule) {
        zv.b bVar;
        searchBarModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1730007638")) {
            iSurgeon.surgeon$dispatch("1730007638", new Object[]{searchBarModule});
            return;
        }
        f fVar = searchBarModule.k;
        if (fVar == null || (bVar = searchBarModule.o) == null || !searchBarModule.p) {
            return;
        }
        searchBarModule.p = false;
        fVar.d(RefreshReason.Network);
        vw.e eVar = vw.e.a;
        if (eVar.f()) {
            String str = "[SearchBar] refreshOnNetworkData template changed → scheduleRender name=" + bVar.S0() + " v=" + bVar.U0();
            StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
            sb.append("[SearchBar] refreshOnNetworkData template changed → scheduleRender name=" + bVar.S0() + " v=" + bVar.U0());
            System.out.println((Object) sb.toString());
            if (eVar.g()) {
                eVar.a().add(str);
            }
        }
    }

    @Override // com.aliexpress.android.aehome.modules.base.BaseHomeModule
    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1616841926")) {
            iSurgeon.surgeon$dispatch("-1616841926", new Object[]{this});
            return;
        }
        f fVar = this.k;
        if (fVar != null) {
            fVar.a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [com.aliexpress.android.aehome.modules.searchBar.SearchBarModule$wireRendererChain$motion$1] */
    /* JADX WARN: Type inference failed for: r13v2, types: [com.aliexpress.android.aehome.modules.searchBar.SearchBarModule$wireRendererChain$engine$2] */
    /* JADX WARN: Type inference failed for: r15v0, types: [com.aliexpress.android.aehome.modules.searchBar.SearchBarModule$wireRendererChain$engine$1] */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.aliexpress.android.aehome.modules.searchBar.SearchBarModule$wireRendererChain$engine$5] */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.aliexpress.android.aehome.modules.searchBar.SearchBarModule$wireRendererChain$engine$3] */
    /* JADX WARN: Type inference failed for: r7v4, types: [com.aliexpress.android.aehome.modules.searchBar.SearchBarModule$wireRendererChain$hub$1] */
    /* JADX WARN: Type inference failed for: r7v7, types: [com.aliexpress.android.aehome.modules.searchBar.SearchBarModule$wireRendererChain$atmosphere$1] */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.aliexpress.android.aehome.modules.searchBar.SearchBarModule$wireRendererChain$engine$4] */
    /* JADX WARN: Type inference failed for: r8v2, types: [com.aliexpress.android.aehome.modules.searchBar.SearchBarModule$wireRendererChain$atmosphere$2] */
    @Override // com.aliexpress.android.aehome.modules.base.BaseHomeModule
    public final void g(@NotNull com.aliexpress.android.aehome.modules.base.c cVar) {
        char c;
        vv.d dVarD;
        int i;
        f fVar;
        HomePreloadManager homePreloadManager;
        iw.c cVarO;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-231758946")) {
            iSurgeon.surgeon$dispatch("-231758946", new Object[]{this, cVar});
            return;
        }
        i.f(cVar, "context");
        this.u = cVar.b();
        LinearLayout linearLayout = (LinearLayout) cVar.e().findViewById(2131363799);
        this.c = linearLayout;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        } else if (vw.e.a.f()) {
            System.out.println((Object) "HomeFlowLog_New: [SearchBar] home_search_bar_host not found, module degraded");
        }
        this.d = cVar.a();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1679664126")) {
            iSurgeon2.surgeon$dispatch("-1679664126", new Object[]{this, cVar});
            i = 1;
            c = 0;
        } else {
            final hw.c cVar2 = new hw.c();
            gw.a aVar = new gw.a();
            gw.b bVar = new gw.b();
            hw.e eVar = new hw.e(new hw.f());
            b bVar2 = b.a;
            SearchBarSnapshotController searchBarSnapshotController = new SearchBarSnapshotController(eVar);
            this.n = searchBarSnapshotController;
            com.aliexpress.android.aehome.modules.searchBar.viewmodel.d dVar = new com.aliexpress.android.aehome.modules.searchBar.viewmodel.d();
            com.aliexpress.android.aehome.modules.searchBar.ui.f fVar2 = new com.aliexpress.android.aehome.modules.searchBar.ui.f(cVar2, dVar, new com.aliexpress.android.aehome.modules.searchBar.ui.e(aVar), new com.aliexpress.android.aehome.modules.searchBar.viewmodel.b(aVar));
            final d dVar2 = new d(new l<String, kotlin.l>() { // from class: com.aliexpress.android.aehome.modules.searchBar.SearchBarModule$wireRendererChain$motion$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((String) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull String str) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-75020396")) {
                        iSurgeon3.surgeon$dispatch("-75020396", new Object[]{this, str});
                    } else {
                        i.f(str, "hex");
                        cVar2.e(i0.i(new Pair[]{new Pair("motionBorderColor", str), new Pair("motionLeftIconColor", str), new Pair("motionRightIconColor", str)}));
                    }
                }
            });
            this.q = dVar2;
            c = 0;
            final f fVar3 = new f(cVar2, new com.aliexpress.android.aehome.modules.searchBar.ui.c(new kv1.a<x0>() { // from class: com.aliexpress.android.aehome.modules.searchBar.SearchBarModule$wireRendererChain$engine$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @Nullable
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final x0 m232invoke() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon3, "-327860821") ? (x0) iSurgeon3.surgeon$dispatch("-327860821", new Object[]{this}) : this.this$0.d;
                }
            }, new kv1.a<ViewGroup>() { // from class: com.aliexpress.android.aehome.modules.searchBar.SearchBarModule$wireRendererChain$engine$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @Nullable
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final ViewGroup m233invoke() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon3, "-2004832552") ? (ViewGroup) iSurgeon3.surgeon$dispatch("-2004832552", new Object[]{this}) : this.this$0.c;
                }
            }, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aehome.modules.searchBar.SearchBarModule$wireRendererChain$engine$3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m234invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m234invoke() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "1941401596")) {
                        iSurgeon3.surgeon$dispatch("1941401596", new Object[]{this});
                        return;
                    }
                    f fVar4 = this.this$0.k;
                    if (fVar4 != null) {
                        fVar4.b();
                    }
                }
            }, new l<AHERootView, kotlin.l>() { // from class: com.aliexpress.android.aehome.modules.searchBar.SearchBarModule$wireRendererChain$engine$4
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((AHERootView) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull AHERootView aHERootView) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-570402313")) {
                        iSurgeon3.surgeon$dispatch("-570402313", new Object[]{this, aHERootView});
                    } else {
                        i.f(aHERootView, "rootView");
                        dVar2.c(aHERootView);
                    }
                }
            }, new kv1.a<com.aliexpress.component.ahe.event.a>() { // from class: com.aliexpress.android.aehome.modules.searchBar.SearchBarModule$wireRendererChain$engine$5
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @Nullable
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final com.aliexpress.component.ahe.event.a m235invoke() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon3, "1819866402") ? (com.aliexpress.component.ahe.event.a) iSurgeon3.surgeon$dispatch("1819866402", new Object[]{this}) : this.this$0.u;
                }
            }), new com.aliexpress.android.aehome.modules.searchBar.viewmodel.g(searchBarSnapshotController), new com.aliexpress.android.aehome.modules.searchBar.viewmodel.a(fVar2), new com.aliexpress.android.aehome.modules.searchBar.viewmodel.e(bVar), new com.aliexpress.android.aehome.modules.searchBar.viewmodel.c(aVar), com.aliexpress.android.aehome.modules.searchBar.ui.f.c);
            dVar.a(fVar3);
            SearchBarRefreshHub searchBarRefreshHub = new SearchBarRefreshHub(cVar.c(), new p<Map<String, ? extends Object>, RefreshReason, kotlin.l>() { // from class: com.aliexpress.android.aehome.modules.searchBar.SearchBarModule$wireRendererChain$hub$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Map<String, ? extends Object>) obj, (RefreshReason) obj2);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull Map<String, ? extends Object> map, @NotNull RefreshReason refreshReason) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "752932101")) {
                        iSurgeon3.surgeon$dispatch("752932101", new Object[]{this, map, refreshReason});
                        return;
                    }
                    i.f(map, "patch");
                    i.f(refreshReason, "reason");
                    if (!map.isEmpty()) {
                        cVar2.d(map);
                    }
                    fVar3.d(refreshReason);
                }
            });
            searchBarRefreshHub.b();
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1059537781")) {
                dVarD = (vv.d) iSurgeon3.surgeon$dispatch("-1059537781", new Object[]{this, cVar});
            } else {
                qw.a aVarF = cVar.f();
                qw.b bVar3 = aVarF instanceof qw.b ? (qw.b) aVarF : null;
                dVarD = bVar3 != null ? bVar3.d() : null;
                if (dVarD == null && vw.e.a.f()) {
                    System.out.println((Object) "HomeFlowLog_New: [SearchBar] topScrollProvider null at attach; motion disabled");
                }
            }
            AtmosphereSubscriber atmosphereSubscriber = new AtmosphereSubscriber(cVar.c(), new p<Map<String, ? extends Object>, RefreshReason, kotlin.l>() { // from class: com.aliexpress.android.aehome.modules.searchBar.SearchBarModule$wireRendererChain$atmosphere$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Map<String, ? extends Object>) obj, (RefreshReason) obj2);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull Map<String, ? extends Object> map, @NotNull RefreshReason refreshReason) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "1035392090")) {
                        iSurgeon4.surgeon$dispatch("1035392090", new Object[]{this, map, refreshReason});
                        return;
                    }
                    i.f(map, "patch");
                    i.f(refreshReason, "reason");
                    if (!map.isEmpty()) {
                        cVar2.e(map);
                    }
                    fVar3.d(refreshReason);
                }
            }, new kv1.a<Boolean>() { // from class: com.aliexpress.android.aehome.modules.searchBar.SearchBarModule$wireRendererChain$atmosphere$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final Boolean m231invoke() {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon4, "-875821190") ? (Boolean) iSurgeon4.surgeon$dispatch("-875821190", new Object[]{this}) : Boolean.valueOf(this.this$0.v);
                }
            });
            atmosphereSubscriber.c();
            if (dVarD != null) {
                dVarD.a(dVar2);
            }
            this.r = dVarD;
            this.j = cVar2;
            this.k = fVar3;
            this.l = searchBarRefreshHub;
            this.m = atmosphereSubscriber;
            this.s = new hw.b();
            if (this.t) {
                i = 1;
            } else {
                aVar.b();
                i = 1;
                this.t = true;
            }
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1176761444")) {
            Object[] objArr = new Object[i];
            objArr[c] = this;
            iSurgeon4.surgeon$dispatch("1176761444", objArr);
        } else {
            hw.c cVar3 = this.j;
            if (cVar3 != null && (fVar = this.k) != null && (cVarO = (homePreloadManager = HomePreloadManager.a).o()) != null) {
                Object obj = cVarO.b().get(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
                JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
                if (jSONObject != null) {
                    jSONObject.remove("searchShadingEntry");
                }
                if (jSONObject != null) {
                    jSONObject.remove("searchCarouselEntry");
                }
                if (jSONObject != null) {
                    jSONObject.remove("querys");
                }
                RefreshReason refreshReason = RefreshReason.Snapshot;
                cVar3.a(refreshReason, cVarO);
                fVar.d(refreshReason);
                homePreloadManager.d();
                vw.e eVar2 = vw.e.a;
                if (eVar2.f()) {
                    StringBuilder sb = new StringBuilder("[SearchBar] consumed preloaded snapshot tagId=");
                    sb.append(cVarO.h());
                    sb.append(" hasTpl=");
                    sb.append(cVarO.i() != null);
                    sb.append(" shadingStripped=");
                    sb.append(jSONObject != null);
                    String string = sb.toString();
                    StringBuilder sb2 = new StringBuilder("HomeFlowLog_New: ");
                    StringBuilder sb3 = new StringBuilder("[SearchBar] consumed preloaded snapshot tagId=");
                    sb3.append(cVarO.h());
                    sb3.append(" hasTpl=");
                    sb3.append(cVarO.i() != null);
                    sb3.append(" shadingStripped=");
                    boolean z = i;
                    if (jSONObject == null) {
                        z = 0;
                    }
                    System.out.println((Object) a8.a.b(sb3, z, sb2));
                    if (eVar2.g()) {
                        eVar2.a().add(string);
                    }
                }
            }
        }
        o("home.page.theme.changed", new l<e, kotlin.l>() { // from class: com.aliexpress.android.aehome.modules.searchBar.SearchBarModule$onCreate$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke((e) obj2);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable e eVar3) {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "-271934436")) {
                    iSurgeon5.surgeon$dispatch("-271934436", new Object[]{this, eVar3});
                } else if (eVar3 != null) {
                    SearchBarModule searchBarModule = this.this$0;
                    searchBarModule.i = eVar3;
                    searchBarModule.t();
                }
            }
        });
        o("home.page.data.network.received", new l<Object, kotlin.l>() { // from class: com.aliexpress.android.aehome.modules.searchBar.SearchBarModule$onCreate$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                m230invoke(obj2);
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m230invoke(@Nullable Object obj2) {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "-748123798")) {
                    iSurgeon5.surgeon$dispatch("-748123798", new Object[]{this, obj2});
                } else {
                    SearchBarModule.q(this.this$0);
                    this.this$0.r();
                }
            }
        });
    }

    @Override // com.aliexpress.android.aehome.modules.base.BaseHomeModule
    public final void h() {
        vv.d dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-698632773")) {
            iSurgeon.surgeon$dispatch("-698632773", new Object[]{this});
            return;
        }
        SearchBarRefreshHub searchBarRefreshHub = this.l;
        if (searchBarRefreshHub != null) {
            searchBarRefreshHub.c();
        }
        AtmosphereSubscriber atmosphereSubscriber = this.m;
        if (atmosphereSubscriber != null) {
            atmosphereSubscriber.d();
        }
        d dVar2 = this.q;
        if (dVar2 != null && (dVar = this.r) != null) {
            dVar.b(dVar2);
        }
        this.l = null;
        this.m = null;
        this.k = null;
        this.j = null;
        this.q = null;
        this.r = null;
        this.n = null;
        this.o = null;
        s();
        this.f = null;
        this.e = null;
        this.c = null;
        this.d = null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x022b  */
    /* JADX WARN: Code duplicated, block: B:102:0x0243  */
    /* JADX WARN: Code duplicated, block: B:104:0x024b  */
    /* JADX WARN: Code duplicated, block: B:105:0x024e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0251  */
    /* JADX WARN: Code duplicated, block: B:108:0x0255  */
    /* JADX WARN: Code duplicated, block: B:110:0x0267  */
    /* JADX WARN: Code duplicated, block: B:119:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:120:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:126:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:127:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:131:0x0316  */
    /* JADX WARN: Code duplicated, block: B:133:0x0324  */
    /* JADX WARN: Code duplicated, block: B:137:0x0331  */
    /* JADX WARN: Code duplicated, block: B:139:0x033f  */
    /* JADX WARN: Code duplicated, block: B:140:0x0355  */
    /* JADX WARN: Code duplicated, block: B:150:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:152:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:153:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:156:0x0407  */
    /* JADX WARN: Code duplicated, block: B:157:0x040c  */
    /* JADX WARN: Code duplicated, block: B:160:0x0434  */
    /* JADX WARN: Code duplicated, block: B:161:0x043d  */
    /* JADX WARN: Code duplicated, block: B:164:0x0446  */
    /* JADX WARN: Code duplicated, block: B:165:0x044b  */
    /* JADX WARN: Code duplicated, block: B:168:0x0465  */
    /* JADX WARN: Code duplicated, block: B:171:0x0470  */
    /* JADX WARN: Code duplicated, block: B:172:0x0478  */
    /* JADX WARN: Code duplicated, block: B:175:0x047c  */
    /* JADX WARN: Code duplicated, block: B:177:0x047f  */
    /* JADX WARN: Code duplicated, block: B:178:0x0487  */
    /* JADX WARN: Code duplicated, block: B:181:0x048c  */
    /* JADX WARN: Code duplicated, block: B:182:0x048f  */
    /* JADX WARN: Code duplicated, block: B:184:0x0492  */
    /* JADX WARN: Code duplicated, block: B:185:0x049a  */
    /* JADX WARN: Code duplicated, block: B:188:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:189:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:191:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:192:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:194:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:195:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:198:0x027c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:98:0x021b  */
    @Override // com.aliexpress.android.aehome.modules.base.BaseHomeModule
    public final void m(@Nullable com.aliexpress.android.aehome.modules.base.b bVar) {
        char c;
        x0 x0Var;
        AHEngine aHEngineH;
        String str;
        char c2;
        char c3;
        AHETemplateItem aHETemplateItemF;
        char c4;
        ISurgeon iSurgeon;
        AHERootView aHERootView;
        ISurgeon iSurgeon2;
        f0 f0VarD;
        AHERootView aHERootView2;
        AHERootView aHERootView3;
        Boolean boolValueOf;
        d dVar;
        AHERootView aHERootView4;
        ISurgeon iSurgeon3;
        f0 f0VarX;
        vw.e eVar;
        Boolean boolValueOf2;
        h hVarA;
        String string;
        Boolean boolValueOf3;
        h hVarA2;
        JSONObject jSONObject;
        Object obj;
        JSONObject jSONObject2;
        Object obj2;
        ISurgeon iSurgeon4;
        boolean zM;
        boolean zBooleanValue;
        AHETemplateItem aHETemplateItemI;
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-506591612")) {
            iSurgeon5.surgeon$dispatch("-506591612", new Object[]{this, bVar});
            return;
        }
        iw.a aVar = bVar instanceof iw.a ? (iw.a) bVar : null;
        if (aVar == null) {
            return;
        }
        zv.b bVar2 = (zv.b) y.I(aVar.a());
        if (bVar2 == null) {
            s();
            this.o = null;
            return;
        }
        IDMComponent iDMComponentO0 = bVar2.O0();
        JSONObject data = iDMComponentO0 != null ? iDMComponentO0.getData() : null;
        hw.c cVar = this.j;
        if (cVar != null) {
            cVar.f(data != null ? data.getJSONObject("events") : null);
        }
        if (cVar == null || data == null) {
            c = 3;
        } else {
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "2503756")) {
                zBooleanValue = ((Boolean) iSurgeon6.surgeon$dispatch("2503756", new Object[]{this, bVar2, cVar})).booleanValue();
            } else {
                iw.c cVarG = cVar.g();
                if (cVarG == null || (aHETemplateItemI = cVarG.i()) == null || !i.a(aHETemplateItemI.name, bVar2.S0())) {
                    zBooleanValue = true;
                } else {
                    long j = aHETemplateItemI.version;
                    Long lI = s.i(bVar2.U0());
                    if (j == (lI != null ? lI.longValue() : 1L) && i.a(aHETemplateItemI.templateUrl, bVar2.T0())) {
                        zBooleanValue = false;
                    } else {
                        zBooleanValue = true;
                    }
                }
            }
            this.p = zBooleanValue;
            AHETemplateItem aHETemplateItem = new AHETemplateItem();
            aHETemplateItem.name = bVar2.S0();
            Long lI2 = s.i(bVar2.U0());
            aHETemplateItem.version = lI2 != null ? lI2.longValue() : 1L;
            aHETemplateItem.templateUrl = bVar2.T0();
            c = 3;
            cVar.a(RefreshReason.Network, new iw.c(aHETemplateItem, data, null, false, InitSecurityBridge.BLANK_STRING, 484));
        }
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon7, "-1301336964")) {
            LinearLayout linearLayout = this.c;
            if (linearLayout != null && (x0Var = this.d) != null && (aHEngineH = x0Var.h()) != null) {
                IDMComponent iDMComponentO1 = bVar2.O0();
                JSONObject data2 = iDMComponentO1 != null ? iDMComponentO1.getData() : null;
                if (data2 != null) {
                    ISurgeon iSurgeon8 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon8, "2134101406")) {
                        str = (String) iSurgeon8.surgeon$dispatch("2134101406", new Object[]{this, bVar2});
                    } else {
                        str = bVar2.S0() + ':' + bVar2.U0() + ':' + bVar2.T0();
                    }
                    ISurgeon iSurgeon9 = $surgeonFlag;
                    c2 = 1;
                    if (InstrumentAPI.support(iSurgeon9, "905589091")) {
                        c3 = 0;
                        Object[] objArr = new Object[4];
                        objArr[0] = this;
                        objArr[1] = x0Var;
                        objArr[2] = bVar2;
                        objArr[c] = str;
                        aHETemplateItemF = (AHETemplateItem) iSurgeon9.surgeon$dispatch("905589091", objArr);
                    } else {
                        c3 = 0;
                        aHETemplateItemF = this.f;
                        if (!i.a(this.e, str) || aHETemplateItemF == null) {
                            AHETemplateItem aHETemplateItem2 = new AHETemplateItem();
                            aHETemplateItem2.name = bVar2.S0();
                            Long lI3 = s.i(bVar2.U0());
                            aHETemplateItem2.version = lI3 != null ? lI3.longValue() : 1L;
                            aHETemplateItem2.templateUrl = bVar2.T0();
                            aHETemplateItemF = x0Var.f(aHETemplateItem2);
                            if (aHETemplateItemF != null) {
                                c4 = 4;
                                this.f = aHETemplateItemF;
                                this.e = str;
                            } else if (vw.e.a.f()) {
                                StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                                c4 = 4;
                                sb.append("[SearchBar] fetchTemplate null floor=" + bVar2.getFloorName() + " v=" + bVar2.U0());
                                System.out.println((Object) sb.toString());
                            }
                        }
                        if (aHETemplateItemF != null) {
                            iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-210842056")) {
                                Object[] objArr2 = new Object[6];
                                objArr2[c3] = this;
                                objArr2[1] = x0Var;
                                objArr2[2] = linearLayout;
                                objArr2[c] = aHETemplateItemF;
                                objArr2[c4] = bVar2;
                                objArr2[5] = str;
                                aHERootView3 = (AHERootView) iSurgeon.surgeon$dispatch("-210842056", objArr2);
                            } else {
                                if (i.a(this.g, str)) {
                                    aHERootView = this.h;
                                } else {
                                    aHERootView = null;
                                }
                                if (aHERootView != null) {
                                    aHERootView4 = aHERootView;
                                } else {
                                    linearLayout.removeAllViews();
                                    this.h = null;
                                    this.g = null;
                                    iSurgeon2 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon2, "1819801811")) {
                                        Object[] objArr3 = new Object[5];
                                        objArr3[c3] = this;
                                        objArr3[1] = x0Var;
                                        objArr3[2] = linearLayout;
                                        objArr3[c] = aHETemplateItemF;
                                        objArr3[c4] = bVar2;
                                        aHERootView3 = (AHERootView) iSurgeon2.surgeon$dispatch("1819801811", objArr3);
                                    } else {
                                        try {
                                            f0VarD = x0Var.d(linearLayout.getContext(), linearLayout, aHETemplateItemF);
                                        } catch (Throwable th) {
                                            if (vw.e.a.f()) {
                                                StringBuilder sb2 = new StringBuilder("HomeFlowLog_New: ");
                                                sb2.append("[SearchBar] createView THREW floor=" + bVar2.getFloorName() + ": " + th.getClass().getSimpleName() + ": " + th.getMessage());
                                                System.out.println((Object) sb2.toString());
                                            }
                                            f0VarD = null;
                                        }
                                        if (f0VarD != null) {
                                            aHERootView2 = (AHERootView) f0VarD.a;
                                        } else {
                                            aHERootView2 = null;
                                        }
                                        if (aHERootView2 == null && vw.e.a.f()) {
                                            StringBuilder sb3 = new StringBuilder("HomeFlowLog_New: ");
                                            StringBuilder sb4 = new StringBuilder("[SearchBar] createView null floor=");
                                            sb4.append(bVar2.getFloorName());
                                            sb4.append(" hasError=");
                                            if (f0VarD != null) {
                                                boolValueOf = Boolean.valueOf(f0VarD.c());
                                            } else {
                                                boolValueOf = null;
                                            }
                                            sb4.append(boolValueOf);
                                            sb3.append(sb4.toString());
                                            System.out.println((Object) sb3.toString());
                                        }
                                        aHERootView3 = aHERootView2;
                                    }
                                    if (aHERootView3 != null) {
                                        linearLayout.addView((View) aHERootView3, new ViewGroup.LayoutParams(-1, -2));
                                        dVar = this.q;
                                        if (dVar != null) {
                                            dVar.c(aHERootView3);
                                        }
                                        this.h = aHERootView3;
                                        this.g = str;
                                    }
                                }
                                if (aHERootView4 != null) {
                                    linearLayout.setVisibility(0);
                                    iSurgeon3 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon3, "-1561028913")) {
                                        Object[] objArr4 = new Object[6];
                                        objArr4[0] = this;
                                        objArr4[1] = aHEngineH;
                                        objArr4[2] = aHERootView4;
                                        objArr4[c] = aHETemplateItemF;
                                        objArr4[c4] = data2;
                                        objArr4[5] = bVar2;
                                        iSurgeon3.surgeon$dispatch("-1561028913", objArr4);
                                    } else {
                                        try {
                                            f0VarX = aHEngineH.X(aHERootView4.getContext(), aHERootView4, aHETemplateItemF, hw.d.a.a(data2), 0, new AHERenderOptions.a().k(o6.d.f()).c(o6.d.e()).j(this.u).a());
                                        } catch (Throwable th2) {
                                            if (vw.e.a.f()) {
                                                StringBuilder sb5 = new StringBuilder("HomeFlowLog_New: ");
                                                sb5.append("[SearchBar] renderTemplate THREW floor=" + bVar2.getFloorName() + ": " + th2.getClass().getSimpleName() + ": " + th2.getMessage());
                                                System.out.println((Object) sb5.toString());
                                            }
                                            f0VarX = null;
                                        }
                                        eVar = vw.e.a;
                                        if (eVar.f()) {
                                            StringBuilder sb6 = new StringBuilder("[SearchBar] rendered floor=");
                                            sb6.append(bVar2.getFloorName());
                                            sb6.append(" v=");
                                            sb6.append(bVar2.U0());
                                            sb6.append(" hasError=");
                                            if (f0VarX != null) {
                                                boolValueOf2 = Boolean.valueOf(f0VarX.c());
                                            } else {
                                                boolValueOf2 = null;
                                            }
                                            sb6.append(boolValueOf2);
                                            sb6.append(" err=");
                                            if (f0VarX != null) {
                                                hVarA = f0VarX.a();
                                            } else {
                                                hVarA = null;
                                            }
                                            sb6.append(hVarA);
                                            string = sb6.toString();
                                            StringBuilder sb7 = new StringBuilder("HomeFlowLog_New: ");
                                            StringBuilder sb8 = new StringBuilder("[SearchBar] rendered floor=");
                                            sb8.append(bVar2.getFloorName());
                                            sb8.append(" v=");
                                            sb8.append(bVar2.U0());
                                            sb8.append(" hasError=");
                                            if (f0VarX != null) {
                                                boolValueOf3 = Boolean.valueOf(f0VarX.c());
                                            } else {
                                                boolValueOf3 = null;
                                            }
                                            sb8.append(boolValueOf3);
                                            sb8.append(" err=");
                                            if (f0VarX != null) {
                                                hVarA2 = f0VarX.a();
                                            } else {
                                                hVarA2 = null;
                                            }
                                            sb8.append(hVarA2);
                                            sb7.append(sb8.toString());
                                            System.out.println((Object) sb7.toString());
                                            if (eVar.g()) {
                                                eVar.a().add(string);
                                            }
                                        }
                                    }
                                }
                            }
                            aHERootView4 = aHERootView3;
                            if (aHERootView4 != null) {
                                linearLayout.setVisibility(0);
                                iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "-1561028913")) {
                                    Object[] objArr5 = new Object[6];
                                    objArr5[0] = this;
                                    objArr5[1] = aHEngineH;
                                    objArr5[2] = aHERootView4;
                                    objArr5[c] = aHETemplateItemF;
                                    objArr5[c4] = data2;
                                    objArr5[5] = bVar2;
                                    iSurgeon3.surgeon$dispatch("-1561028913", objArr5);
                                } else {
                                    f0VarX = aHEngineH.X(aHERootView4.getContext(), aHERootView4, aHETemplateItemF, hw.d.a.a(data2), 0, new AHERenderOptions.a().k(o6.d.f()).c(o6.d.e()).j(this.u).a());
                                    eVar = vw.e.a;
                                    if (eVar.f()) {
                                        StringBuilder sb9 = new StringBuilder("[SearchBar] rendered floor=");
                                        sb9.append(bVar2.getFloorName());
                                        sb9.append(" v=");
                                        sb9.append(bVar2.U0());
                                        sb9.append(" hasError=");
                                        if (f0VarX != null) {
                                            boolValueOf2 = Boolean.valueOf(f0VarX.c());
                                        } else {
                                            boolValueOf2 = null;
                                        }
                                        sb9.append(boolValueOf2);
                                        sb9.append(" err=");
                                        if (f0VarX != null) {
                                            hVarA = f0VarX.a();
                                        } else {
                                            hVarA = null;
                                        }
                                        sb9.append(hVarA);
                                        string = sb9.toString();
                                        StringBuilder sb10 = new StringBuilder("HomeFlowLog_New: ");
                                        StringBuilder sb11 = new StringBuilder("[SearchBar] rendered floor=");
                                        sb11.append(bVar2.getFloorName());
                                        sb11.append(" v=");
                                        sb11.append(bVar2.U0());
                                        sb11.append(" hasError=");
                                        if (f0VarX != null) {
                                            boolValueOf3 = Boolean.valueOf(f0VarX.c());
                                        } else {
                                            boolValueOf3 = null;
                                        }
                                        sb11.append(boolValueOf3);
                                        sb11.append(" err=");
                                        if (f0VarX != null) {
                                            hVarA2 = f0VarX.a();
                                        } else {
                                            hVarA2 = null;
                                        }
                                        sb11.append(hVarA2);
                                        sb10.append(sb11.toString());
                                        System.out.println((Object) sb10.toString());
                                        if (eVar.g()) {
                                            eVar.a().add(string);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    c4 = 4;
                    if (aHETemplateItemF != null) {
                        iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "-210842056")) {
                            Object[] objArr6 = new Object[6];
                            objArr6[c3] = this;
                            objArr6[1] = x0Var;
                            objArr6[2] = linearLayout;
                            objArr6[c] = aHETemplateItemF;
                            objArr6[c4] = bVar2;
                            objArr6[5] = str;
                            aHERootView3 = (AHERootView) iSurgeon.surgeon$dispatch("-210842056", objArr6);
                        } else {
                            if (i.a(this.g, str)) {
                                aHERootView = this.h;
                            } else {
                                aHERootView = null;
                            }
                            if (aHERootView != null) {
                                aHERootView4 = aHERootView;
                            } else {
                                linearLayout.removeAllViews();
                                this.h = null;
                                this.g = null;
                                iSurgeon2 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon2, "1819801811")) {
                                    Object[] objArr7 = new Object[5];
                                    objArr7[c3] = this;
                                    objArr7[1] = x0Var;
                                    objArr7[2] = linearLayout;
                                    objArr7[c] = aHETemplateItemF;
                                    objArr7[c4] = bVar2;
                                    aHERootView3 = (AHERootView) iSurgeon2.surgeon$dispatch("1819801811", objArr7);
                                } else {
                                    f0VarD = x0Var.d(linearLayout.getContext(), linearLayout, aHETemplateItemF);
                                    if (f0VarD != null) {
                                        aHERootView2 = (AHERootView) f0VarD.a;
                                    } else {
                                        aHERootView2 = null;
                                    }
                                    if (aHERootView2 == null) {
                                        StringBuilder sb12 = new StringBuilder("HomeFlowLog_New: ");
                                        StringBuilder sb13 = new StringBuilder("[SearchBar] createView null floor=");
                                        sb13.append(bVar2.getFloorName());
                                        sb13.append(" hasError=");
                                        if (f0VarD != null) {
                                            boolValueOf = Boolean.valueOf(f0VarD.c());
                                        } else {
                                            boolValueOf = null;
                                        }
                                        sb13.append(boolValueOf);
                                        sb12.append(sb13.toString());
                                        System.out.println((Object) sb12.toString());
                                    }
                                    aHERootView3 = aHERootView2;
                                }
                                if (aHERootView3 != null) {
                                    linearLayout.addView((View) aHERootView3, new ViewGroup.LayoutParams(-1, -2));
                                    dVar = this.q;
                                    if (dVar != null) {
                                        dVar.c(aHERootView3);
                                    }
                                    this.h = aHERootView3;
                                    this.g = str;
                                }
                            }
                            if (aHERootView4 != null) {
                                linearLayout.setVisibility(0);
                                iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "-1561028913")) {
                                    Object[] objArr8 = new Object[6];
                                    objArr8[0] = this;
                                    objArr8[1] = aHEngineH;
                                    objArr8[2] = aHERootView4;
                                    objArr8[c] = aHETemplateItemF;
                                    objArr8[c4] = data2;
                                    objArr8[5] = bVar2;
                                    iSurgeon3.surgeon$dispatch("-1561028913", objArr8);
                                } else {
                                    f0VarX = aHEngineH.X(aHERootView4.getContext(), aHERootView4, aHETemplateItemF, hw.d.a.a(data2), 0, new AHERenderOptions.a().k(o6.d.f()).c(o6.d.e()).j(this.u).a());
                                    eVar = vw.e.a;
                                    if (eVar.f()) {
                                        StringBuilder sb14 = new StringBuilder("[SearchBar] rendered floor=");
                                        sb14.append(bVar2.getFloorName());
                                        sb14.append(" v=");
                                        sb14.append(bVar2.U0());
                                        sb14.append(" hasError=");
                                        if (f0VarX != null) {
                                            boolValueOf2 = Boolean.valueOf(f0VarX.c());
                                        } else {
                                            boolValueOf2 = null;
                                        }
                                        sb14.append(boolValueOf2);
                                        sb14.append(" err=");
                                        if (f0VarX != null) {
                                            hVarA = f0VarX.a();
                                        } else {
                                            hVarA = null;
                                        }
                                        sb14.append(hVarA);
                                        string = sb14.toString();
                                        StringBuilder sb15 = new StringBuilder("HomeFlowLog_New: ");
                                        StringBuilder sb16 = new StringBuilder("[SearchBar] rendered floor=");
                                        sb16.append(bVar2.getFloorName());
                                        sb16.append(" v=");
                                        sb16.append(bVar2.U0());
                                        sb16.append(" hasError=");
                                        if (f0VarX != null) {
                                            boolValueOf3 = Boolean.valueOf(f0VarX.c());
                                        } else {
                                            boolValueOf3 = null;
                                        }
                                        sb16.append(boolValueOf3);
                                        sb16.append(" err=");
                                        if (f0VarX != null) {
                                            hVarA2 = f0VarX.a();
                                        } else {
                                            hVarA2 = null;
                                        }
                                        sb16.append(hVarA2);
                                        sb15.append(sb16.toString());
                                        System.out.println((Object) sb15.toString());
                                        if (eVar.g()) {
                                            eVar.a().add(string);
                                        }
                                    }
                                }
                            }
                        }
                        aHERootView4 = aHERootView3;
                        if (aHERootView4 != null) {
                            linearLayout.setVisibility(0);
                            iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "-1561028913")) {
                                Object[] objArr9 = new Object[6];
                                objArr9[0] = this;
                                objArr9[1] = aHEngineH;
                                objArr9[2] = aHERootView4;
                                objArr9[c] = aHETemplateItemF;
                                objArr9[c4] = data2;
                                objArr9[5] = bVar2;
                                iSurgeon3.surgeon$dispatch("-1561028913", objArr9);
                            } else {
                                f0VarX = aHEngineH.X(aHERootView4.getContext(), aHERootView4, aHETemplateItemF, hw.d.a.a(data2), 0, new AHERenderOptions.a().k(o6.d.f()).c(o6.d.e()).j(this.u).a());
                                eVar = vw.e.a;
                                if (eVar.f()) {
                                    StringBuilder sb17 = new StringBuilder("[SearchBar] rendered floor=");
                                    sb17.append(bVar2.getFloorName());
                                    sb17.append(" v=");
                                    sb17.append(bVar2.U0());
                                    sb17.append(" hasError=");
                                    if (f0VarX != null) {
                                        boolValueOf2 = Boolean.valueOf(f0VarX.c());
                                    } else {
                                        boolValueOf2 = null;
                                    }
                                    sb17.append(boolValueOf2);
                                    sb17.append(" err=");
                                    if (f0VarX != null) {
                                        hVarA = f0VarX.a();
                                    } else {
                                        hVarA = null;
                                    }
                                    sb17.append(hVarA);
                                    string = sb17.toString();
                                    StringBuilder sb18 = new StringBuilder("HomeFlowLog_New: ");
                                    StringBuilder sb19 = new StringBuilder("[SearchBar] rendered floor=");
                                    sb19.append(bVar2.getFloorName());
                                    sb19.append(" v=");
                                    sb19.append(bVar2.U0());
                                    sb19.append(" hasError=");
                                    if (f0VarX != null) {
                                        boolValueOf3 = Boolean.valueOf(f0VarX.c());
                                    } else {
                                        boolValueOf3 = null;
                                    }
                                    sb19.append(boolValueOf3);
                                    sb19.append(" err=");
                                    if (f0VarX != null) {
                                        hVarA2 = f0VarX.a();
                                    } else {
                                        hVarA2 = null;
                                    }
                                    sb19.append(hVarA2);
                                    sb18.append(sb19.toString());
                                    System.out.println((Object) sb18.toString());
                                    if (eVar.g()) {
                                        eVar.a().add(string);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            this.o = bVar2;
            if (data != null) {
                jSONObject = data.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
            } else {
                jSONObject = null;
            }
            if (jSONObject == null) {
                jSONObject = null;
            }
            if (jSONObject != null) {
                obj = jSONObject.get("ae_home_config");
            } else {
                obj = null;
            }
            if (obj instanceof JSONObject) {
                jSONObject2 = (JSONObject) obj;
            } else {
                jSONObject2 = null;
            }
            if (jSONObject2 != null) {
                obj2 = jSONObject2.get("isEnableTranslateMotion");
            } else {
                obj2 = null;
            }
            iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "1673464874")) {
                Object[] objArr10 = new Object[2];
                objArr10[0] = this;
                objArr10[c2] = obj2;
                zM = ((Boolean) iSurgeon4.surgeon$dispatch("1673464874", objArr10)).booleanValue();
            } else if (obj2 instanceof Boolean) {
                zM = ((Boolean) obj2).booleanValue();
            } else if (obj2 instanceof String) {
                zM = t.m((String) obj2, "true", true);
            } else {
                zM = false;
            }
            this.v = zM;
            t();
        }
        iSurgeon7.surgeon$dispatch("-1301336964", new Object[]{this, bVar2});
        c2 = 1;
        this.o = bVar2;
        if (data != null) {
            jSONObject = data.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
        } else {
            jSONObject = null;
        }
        if (jSONObject == null) {
            jSONObject = null;
        }
        if (jSONObject != null) {
            obj = jSONObject.get("ae_home_config");
        } else {
            obj = null;
        }
        if (obj instanceof JSONObject) {
            jSONObject2 = (JSONObject) obj;
        } else {
            jSONObject2 = null;
        }
        if (jSONObject2 != null) {
            obj2 = jSONObject2.get("isEnableTranslateMotion");
        } else {
            obj2 = null;
        }
        iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1673464874")) {
            Object[] objArr11 = new Object[2];
            objArr11[0] = this;
            objArr11[c2] = obj2;
            zM = ((Boolean) iSurgeon4.surgeon$dispatch("1673464874", objArr11)).booleanValue();
        } else if (obj2 instanceof Boolean) {
            zM = ((Boolean) obj2).booleanValue();
        } else if (obj2 instanceof String) {
            zM = t.m((String) obj2, "true", true);
        } else {
            zM = false;
        }
        this.v = zM;
        t();
    }

    @Override // com.aliexpress.android.aehome.modules.base.BaseHomeModule
    public final void p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1948159861")) {
            iSurgeon.surgeon$dispatch("1948159861", new Object[]{this});
            return;
        }
        f fVar = this.k;
        if (fVar != null) {
            fVar.c();
        }
        r();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.aliexpress.android.aehome.modules.searchBar.SearchBarModule$fetchShadingOnVisible$1] */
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
    public final void r() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1767216243")) {
            iSurgeon.surgeon$dispatch("1767216243", new Object[]{this});
            return;
        }
        final f fVar = this.k;
        if (fVar == null) {
            return;
        }
        this.s.a(new p<Map<String, ? extends Object>, Throwable, kotlin.l>() { // from class: com.aliexpress.android.aehome.modules.searchBar.SearchBarModule$fetchShadingOnVisible$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Map<String, ? extends Object>) obj, (Throwable) obj2);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable Map<String, ? extends Object> map, @Nullable Throwable th) {
                String message;
                SearchBarSnapshotController searchBarSnapshotController;
                iw.c cVarG;
                JSONObject jSONObjectB;
                IDMComponent iDMComponentO0;
                JSONObject data;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-806137504")) {
                    iSurgeon2.surgeon$dispatch("-806137504", new Object[]{this, map, th});
                    return;
                }
                if (th != null || map == null) {
                    if (vw.e.a.f()) {
                        StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                        if (th == null || (message = th.getMessage()) == null) {
                            message = "result=null";
                        }
                        sb.append("[SearchBar] fetchShadingOnVisible failed: ".concat(message));
                        System.out.println((Object) sb.toString());
                        return;
                    }
                    return;
                }
                SearchBarModule searchBarModule = this.this$0;
                hw.c cVar = searchBarModule.j;
                if (cVar == null) {
                    return;
                }
                zv.b bVar = searchBarModule.o;
                iw.c cVarA = null;
                JSONObject jSONObject = (bVar == null || (iDMComponentO0 = bVar.O0()) == null || (data = iDMComponentO0.getData()) == null) ? null : data.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
                if (jSONObject == null) {
                    iw.c cVarG2 = cVar.g();
                    Object obj = (cVarG2 == null || (jSONObjectB = cVarG2.b()) == null) ? null : jSONObjectB.get(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
                    jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
                }
                if (jSONObject != null) {
                    for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                } else {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putAll(map);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, jSONObject2);
                    cVar.a(RefreshReason.Network, new iw.c(com.aliexpress.android.aehome.modules.searchBar.ui.f.c, jSONObject3, null, false, null, SecExceptionCode.SEC_ERROR_DYN_STORE));
                }
                fVar.d(RefreshReason.Network);
                hw.c cVar2 = this.this$0.j;
                if (cVar2 != null && (cVarG = cVar2.g()) != null) {
                    cVarA = iw.c.a(cVarG, null, SecExceptionCode.SEC_ERROR_DYN_STORE_GET_SYS_PROPERTIES_FAILED);
                }
                if (cVarA == null || (searchBarSnapshotController = this.this$0.n) == null) {
                    return;
                }
                searchBarSnapshotController.b(cVarA);
            }
        });
    }

    public final void s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2030395658")) {
            iSurgeon.surgeon$dispatch("-2030395658", new Object[]{this});
            return;
        }
        LinearLayout linearLayout = this.c;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
        this.h = null;
        this.g = null;
    }

    public final void t() {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "417299627")) {
            iSurgeon.surgeon$dispatch("417299627", new Object[]{this});
            return;
        }
        e eVar = this.i;
        if (eVar == null) {
            return;
        }
        boolean z2 = this.v;
        d dVar = this.q;
        if (dVar != null) {
            if (eVar.d() && z2) {
                z = true;
            }
            dVar.d(z);
        }
    }
}
