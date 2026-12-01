package com.aliexpress.android.aesearch.recommend.module.waterfall;

import android.content.Context;
import androidx.lifecycle.a1;
import androidx.lifecycle.v0;
import androidx.lifecycle.w0;
import androidx.lifecycle.z0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.adc.bridge.api.SnapshotApi;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.android.aesearch.common.addcartoverlay.repo.AddCartOverlayFatigueRepoImpl;
import com.aliexpress.android.aesearch.common.floor.product.usecase.P4PUseCase;
import com.aliexpress.android.aesearch.recommend.module.jarvis.usecase.JarvisRequestUseCase;
import com.aliexpress.android.aesearch.recommend.module.waterfall.types.LoadMoreState;
import com.aliexpress.android.aesearch.recommend.module.waterfall.usecase.KrComplianceUseCase;
import com.aliexpress.android.aesearch.recommend.module.waterfall.usecase.RecommendUserBehaviorUseCase;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.r;
import kotlin.collections.v;
import kotlin.collections.y;
import kotlin.l;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.n1;
import kotlinx.coroutines.flow.p1;
import kotlinx.coroutines.flow.q1;
import kotlinx.coroutines.flow.r1;
import kotlinx.coroutines.flow.w1;
import kotlinx.coroutines.flow.x1;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/aesearch/recommend/module/waterfall/RcmdTabPageViewModel;", "Landroidx/lifecycle/v0;", "a", "b", "harness-ae-recommend_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class RcmdTabPageViewModel extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a Y = new a();

    @NotNull
    public final ArrayList A;

    @NotNull
    public final ez.e B;

    @NotNull
    public String C;

    @Nullable
    public bz.g D;

    @NotNull
    public final q1 E;

    @NotNull
    public final q1 F;

    @NotNull
    public final StateFlowImpl G;

    @NotNull
    public final n1 H;

    @NotNull
    public final StateFlowImpl I;

    @NotNull
    public final n1 J;
    public int K;
    public boolean L;

    @NotNull
    public final dy.e M;

    @NotNull
    public final KrComplianceUseCase N;
    public boolean O;

    @Nullable
    public kz.a P;

    @Nullable
    public yy.b Q;
    public int R;
    public boolean S;
    public int T;

    @NotNull
    public Object V;
    public boolean W;

    @NotNull
    public final kotlin.e X;

    @NotNull
    public final com.aliexpress.android.aesearch.recommend.module.waterfall.usecase.c a;

    @NotNull
    public final cy.a b;

    @NotNull
    public final P4PUseCase c;

    @NotNull
    public final zx.a d;

    @NotNull
    public final RecommendUserBehaviorUseCase e;

    @NotNull
    public final Map<String, JSONObject> f;

    @NotNull
    public final String g;

    @NotNull
    public final JarvisRequestUseCase h;

    @NotNull
    public final com.aliexpress.android.aesearch.recommend.module.jarvis.usecase.a i;

    @NotNull
    public final String j;

    @NotNull
    public final px.a k;

    @NotNull
    public final mx.c l;
    public boolean m;

    @NotNull
    public final q1 n;

    @NotNull
    public final q1 o;

    @NotNull
    public final sx.a p;

    @NotNull
    public final Map<String, String> q;

    @Nullable
    public JSONObject r;

    @Nullable
    public JSONObject s;

    @NotNull
    public final LinkedHashMap t;

    @NotNull
    public final LinkedHashMap u;

    @NotNull
    public String v;

    @Nullable
    public String w;

    @Nullable
    public String x;

    @NotNull
    public final ArrayList y;

    @NotNull
    public final ArrayList z;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static final Map a(Map map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1623967060")) {
                return (Map) iSurgeon.surgeon$dispatch("1623967060", new Object[]{RcmdTabPageViewModel.Y, map});
            }
            JSONObject jSONObject = (JSONObject) map.get("tppParams");
            if (jSONObject == null) {
                return new LinkedHashMap();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (String str : jSONObject.keySet()) {
                if (!kotlin.jvm.internal.i.a(str, "themeRecommendInfoLv1") && !kotlin.jvm.internal.i.a(str, "themeRecommendInfoLv2")) {
                    kotlin.jvm.internal.i.e(str, "key");
                    String string = jSONObject.getString(str);
                    if (string == null) {
                        string = InitSecurityBridge.BLANK_STRING;
                    }
                    linkedHashMap.put(str, string);
                }
            }
            return linkedHashMap;
        }
    }

    public static final class b implements z0.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public static final a l = new a();

        @NotNull
        public final String a;

        @NotNull
        public final Map<String, JSONObject> b;

        @NotNull
        public final String c;

        @NotNull
        public final com.aliexpress.android.aesearch.recommend.module.waterfall.usecase.c d;

        @NotNull
        public final cy.a e;

        @NotNull
        public final P4PUseCase f;

        @NotNull
        public final zx.a g;

        @NotNull
        public final JarvisRequestUseCase h;

        @NotNull
        public final com.aliexpress.android.aesearch.recommend.module.jarvis.usecase.a i;

        @NotNull
        public final RecommendUserBehaviorUseCase j;

        @NotNull
        public final px.a k;

        public static final class a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public static final String a(Map map) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1715101470")) {
                    return (String) iSurgeon.surgeon$dispatch("1715101470", new Object[]{b.l, map});
                }
                JSONObject jSONObject = (JSONObject) map.get("tppParams");
                String string = jSONObject != null ? jSONObject.getString("scenario") : null;
                return string == null ? InitSecurityBridge.BLANK_STRING : string;
            }
        }

        public b(String str, Map map, kx.b bVar, String str2) {
            com.aliexpress.android.aesearch.recommend.module.waterfall.usecase.c cVarA = com.aliexpress.android.aesearch.recommend.module.waterfall.usecase.c.i.a(str, bVar, str2, a.a(map));
            j jVar = j.a;
            cy.a aVarA = jVar.a();
            P4PUseCase p4PUseCaseB = jVar.b();
            zx.a aVar = new zx.a();
            JarvisRequestUseCase jarvisRequestUseCase = new JarvisRequestUseCase(3, new kv1.a<Map<String, ? extends String>>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageViewModel$Factory$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                public final Map<String, String> invoke() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "-108247442") ? (Map) iSurgeon.surgeon$dispatch("-108247442", new Object[]{this}) : bz.f.a.d();
                }
            }, new kv1.a<String>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageViewModel$Factory$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                public final String invoke() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "1076694600")) {
                        return (String) iSurgeon.surgeon$dispatch("1076694600", new Object[]{this});
                    }
                    String jSONString = bz.f.a.a().toJSONString();
                    kotlin.jvm.internal.i.e(jSONString, "RcmdParamHelper.buildBas…raConfig().toJSONString()");
                    return jSONString;
                }
            });
            com.aliexpress.android.aesearch.recommend.module.jarvis.usecase.a aVar2 = new com.aliexpress.android.aesearch.recommend.module.jarvis.usecase.a(null);
            RecommendUserBehaviorUseCase recommendUserBehaviorUseCase = new RecommendUserBehaviorUseCase();
            px.a aVar3 = new px.a(new nx.a(), new kv1.a<Boolean>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageViewModel$Factory$3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final Boolean m451invoke() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "-759834508") ? (Boolean) iSurgeon.surgeon$dispatch("-759834508", new Object[]{this}) : Boolean.valueOf(y51.c.b().a().isDebug());
                }
            });
            kotlin.jvm.internal.i.f(map, "baseRequestParams");
            kotlin.jvm.internal.i.f(str2, "pageName");
            kotlin.jvm.internal.i.f(cVarA, "useCase");
            kotlin.jvm.internal.i.f(aVarA, "cardFeedbackUseCase");
            kotlin.jvm.internal.i.f(p4PUseCaseB, "p4pUseCase");
            this.a = str;
            this.b = map;
            this.c = str2;
            this.d = cVarA;
            this.e = aVarA;
            this.f = p4PUseCaseB;
            this.g = aVar;
            this.h = jarvisRequestUseCase;
            this.i = aVar2;
            this.j = recommendUserBehaviorUseCase;
            this.k = aVar3;
        }

        public final /* synthetic */ v0 a(Class cls, i2.c cVar) {
            return a1.a(this, cls, cVar);
        }

        @NotNull
        public final <T extends v0> T b(@NotNull Class<T> cls) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2037556271")) {
                return (T) iSurgeon.surgeon$dispatch("-2037556271", new Object[]{this, cls});
            }
            kotlin.jvm.internal.i.f(cls, "modelClass");
            return new RcmdTabPageViewModel(this.d, this.e, this.f, this.g, this.j, this.b, this.a, this.h, this.i, this.c, this.k, new mx.c(null));
        }
    }

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[KrComplianceUseCase.RoundState.values().length];
            iArr[KrComplianceUseCase.RoundState.PAGE_LIMIT_REACHED.ordinal()] = 1;
            iArr[KrComplianceUseCase.RoundState.SERVER_NO_MORE.ordinal()] = 2;
            iArr[KrComplianceUseCase.RoundState.CONTINUE.ordinal()] = 3;
            a = iArr;
        }
    }

    public RcmdTabPageViewModel() {
        com.aliexpress.android.aesearch.recommend.module.waterfall.usecase.c cVar = new com.aliexpress.android.aesearch.recommend.module.waterfall.usecase.c(null, null, null, null, SecExceptionCode.SEC_ERROR_INIT_PLUGIN_UPDATED_ERROR);
        j jVar = j.a;
        this(cVar, jVar.a(), jVar.b(), new zx.a(), new RecommendUserBehaviorUseCase(), i0.e(), InitSecurityBridge.BLANK_STRING, new JarvisRequestUseCase(15, null, null), new com.aliexpress.android.aesearch.recommend.module.jarvis.usecase.a(null), InitSecurityBridge.BLANK_STRING, new px.a(new nx.a(), new kv1.a<Boolean>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageViewModel.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Boolean m448invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-348921284") ? (Boolean) iSurgeon.surgeon$dispatch("-348921284", new Object[]{this}) : Boolean.valueOf(y51.c.b().a().isDebug());
            }
        }), new mx.c(null));
    }

    public static final void N0(RcmdTabPageViewModel rcmdTabPageViewModel, hz.c cVar, boolean z) {
        rcmdTabPageViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-826120265")) {
            iSurgeon.surgeon$dispatch("-826120265", new Object[]{rcmdTabPageViewModel, cVar, Boolean.valueOf(z)});
            return;
        }
        try {
            if (z) {
                rcmdTabPageViewModel.V0(cVar);
            } else {
                rcmdTabPageViewModel.P0(cVar);
            }
        } catch (Exception e) {
            rcmdTabPageViewModel.f2(z ? "refresh" : "loadMore", e);
        }
    }

    public static void c2(RcmdTabPageViewModel rcmdTabPageViewModel) {
        Map mapE = i0.e();
        rcmdTabPageViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1122727750")) {
            iSurgeon.surgeon$dispatch("-1122727750", new Object[]{rcmdTabPageViewModel, mapE});
            return;
        }
        rcmdTabPageViewModel.T0(1, true);
        rcmdTabPageViewModel.A2();
        rcmdTabPageViewModel.I.setValue(LoadMoreState.LOADING);
        kotlinx.coroutines.f.a(w0.a(rcmdTabPageViewModel), q0.b, (CoroutineStart) null, new RcmdTabPageViewModel$refresh$1(rcmdTabPageViewModel, i0.m(rcmdTabPageViewModel.q, mapE), null), 2);
    }

    public static Map q2(RcmdTabPageViewModel rcmdTabPageViewModel) {
        Map<String, String> mapE = i0.e();
        rcmdTabPageViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "831196317")) {
            return (Map) iSurgeon.surgeon$dispatch("831196317", new Object[]{rcmdTabPageViewModel, mapE});
        }
        if (ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdTabPageVM", ": ", "snapshotFullRefreshRequestSegments: tabId=", sb);
            sbA.append(rcmdTabPageViewModel.g);
            sb.append(sbA.toString());
            System.out.println((Object) sb.toString());
        }
        rcmdTabPageViewModel.T0(1, true);
        return rcmdTabPageViewModel.Y0(mapE);
    }

    @NotNull
    public final List<List<wx.a>> A1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "394008709") ? (List) iSurgeon.surgeon$dispatch("394008709", new Object[]{this}) : this.A;
    }

    public final void A2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1149459553")) {
            iSurgeon.surgeon$dispatch("-1149459553", new Object[]{this});
            return;
        }
        Map<String, String> map = this.q;
        String str = map.get("scenario");
        if (str == null) {
            str = InitSecurityBridge.BLANK_STRING;
        }
        if (str.length() > 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        String jSONString = jSONObject.toJSONString();
        kotlin.jvm.internal.i.e(jSONString, SnapshotApi.NAME);
        qx.a.a.c(this.j, this.p.a(jSONString));
    }

    @NotNull
    public final ez.e B1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "539281249") ? (ez.e) iSurgeon.surgeon$dispatch("539281249", new Object[]{this}) : this.B;
    }

    public final void C1(@NotNull com.aliexpress.android.aesearch.common.floor.product.d dVar, @NotNull JSONObject jSONObject, @NotNull String str) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1532717390")) {
            iSurgeon.surgeon$dispatch("1532717390", new Object[]{this, dVar, jSONObject, str});
            return;
        }
        JSONObject jSONObjectC1 = dVar.c1();
        if (jSONObjectC1 == null || (string = jSONObjectC1.getString("clickUrl")) == null) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("p4p");
            string = jSONObject2 != null ? jSONObject2.getString("clickUrl") : null;
        }
        if (string == null || string.length() == 0) {
            return;
        }
        this.c.a(string, str);
    }

    public final void D1(@Nullable String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-275054572")) {
            iSurgeon.surgeon$dispatch("-275054572", new Object[]{this, str, str2});
        } else {
            this.c.a(str, str2);
        }
    }

    public final void E1(@Nullable String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "506562034")) {
            iSurgeon.surgeon$dispatch("506562034", new Object[]{this, str, str2});
        } else {
            this.c.b(str, str2);
        }
    }

    public final boolean F1(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-405164871") ? ((Boolean) iSurgeon.surgeon$dispatch("-405164871", new Object[]{this, jSONObject})).booleanValue() : o1().d(jSONObject);
    }

    public final boolean G1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2091314059") ? ((Boolean) iSurgeon.surgeon$dispatch("-2091314059", new Object[]{this})).booleanValue() : kotlin.jvm.internal.i.a(this.g, "recommendThemeTab");
    }

    public final void H1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1768949161")) {
            iSurgeon.surgeon$dispatch("1768949161", new Object[]{this});
            return;
        }
        int i = this.K + 1;
        if (ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdTabPageVM", ": ", "loadMore: tabId=", sb);
            sbA.append(this.g);
            sbA.append(", currentPage=");
            sbA.append(this.K);
            sbA.append(", nextPage=");
            sbA.append(i);
            sbA.append(", floorsCount=");
            sbA.append(this.z.size());
            sb.append(sbA.toString());
            System.out.println((Object) sb.toString());
        }
        T0(i, false);
        A2();
        this.I.setValue(LoadMoreState.LOADING);
        kotlinx.coroutines.f.a(w0.a(this), q0.b, (CoroutineStart) null, new RcmdTabPageViewModel$loadMore$2(this, i0.q(this.q), i, null), 2);
    }

    public final boolean I1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1331144023")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1331144023", new Object[]{this})).booleanValue();
        }
        if (this.m) {
            return false;
        }
        this.m = true;
        return true;
    }

    public final boolean J1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1504759805")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1504759805", new Object[]{this})).booleanValue();
        }
        StateFlowImpl stateFlowImpl = this.I;
        LoadMoreState loadMoreState = (LoadMoreState) stateFlowImpl.getValue();
        LoadMoreState loadMoreState2 = LoadMoreState.LOADING;
        String str = this.g;
        if (loadMoreState != loadMoreState2 && loadMoreState != LoadMoreState.DISABLED && loadMoreState != LoadMoreState.NO_MORE) {
            if (ky.b.a.b()) {
                StringBuilder sb = new StringBuilder();
                sb.append(ky.b.a("RcmdTabPageVM"));
                sb.append(": ");
                sb.append("markLoadingForHostRequest accepted: tabId=" + str);
                System.out.println((Object) sb.toString());
            }
            stateFlowImpl.setValue(loadMoreState2);
            return true;
        }
        if (ky.b.a.b()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(ky.b.a("RcmdTabPageVM"));
            sb2.append(": ");
            sb2.append("markLoadingForHostRequest rejected: state=" + loadMoreState + ", tabId=" + str);
            System.out.println((Object) sb2.toString());
        }
        return false;
    }

    public final LoadMoreState K1(hz.c cVar) {
        fy.a aVarF;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2074784829")) {
            return (LoadMoreState) iSurgeon.surgeon$dispatch("-2074784829", new Object[]{this, cVar});
        }
        if (!cVar.h() && this.O) {
            return LoadMoreState.DISABLED;
        }
        if (!cVar.h()) {
            return LoadMoreState.ERROR;
        }
        if (cVar.g()) {
            return LoadMoreState.DISABLED;
        }
        if (this.O && (this.K - this.T >= 13 || ((aVarF = cVar.f()) != null && !aVarF.c()))) {
            return LoadMoreState.DISABLED;
        }
        if (cVar.b().isEmpty()) {
            return LoadMoreState.ERROR;
        }
        fy.a aVarF2 = cVar.f();
        return (aVarF2 == null || aVarF2.c() || this.O) ? LoadMoreState.IDLE : LoadMoreState.NO_MORE;
    }

    public final void L1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-824096677")) {
            iSurgeon.surgeon$dispatch("-824096677", new Object[]{this});
        } else {
            this.E.a(l.a);
        }
    }

    public final void M1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1511867329")) {
            iSurgeon.surgeon$dispatch("1511867329", new Object[]{this});
            return;
        }
        o1().f();
        o1().g(null);
        o1().a();
    }

    public final void O0() {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-473273336")) {
            iSurgeon.surgeon$dispatch("-473273336", new Object[]{this});
            return;
        }
        kz.a aVar = this.P;
        if (aVar == null) {
            return;
        }
        yy.b bVar = new yy.b(aVar);
        this.Q = bVar;
        ArrayList arrayList = this.z;
        int size = arrayList.size();
        KrComplianceUseCase.a aVarA = KrComplianceUseCase.a(this.N, y.i0(arrayList));
        this.R = aVarA.c();
        arrayList.clear();
        int iB = aVarA.b();
        for (int i2 = 0; i2 < iB; i2++) {
            arrayList.add(aVarA.a(i2));
        }
        arrayList.add(bVar);
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if ((((wx.a) it.next()) instanceof dy.b) && (i = i + 1) < 0) {
                    r.k();
                    throw null;
                }
            }
        }
        if (ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            sb.append(ky.b.a("RcmdTabPageVM"));
            sb.append(": ");
            sb.append("appendComplianceFloors: cellCount=" + size + ", skeletonsAdded=" + i + ", skeletonStartPos=" + this.R + ", totalFloors=" + arrayList.size() + ", currentPage=" + this.K + ", roundStartPage=" + this.T);
            System.out.println((Object) sb.toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:137:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:140:0x0418  */
    /* JADX WARN: Code duplicated, block: B:142:0x0458  */
    /* JADX WARN: Code duplicated, block: B:145:0x0460  */
    /* JADX WARN: Code duplicated, block: B:148:0x046a  */
    /* JADX WARN: Code duplicated, block: B:170:0x0481 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x0476 A[SYNTHETIC] */
    public final void P0(hz.c cVar) {
        String str;
        int i;
        int i2;
        int i3;
        LoadMoreState loadMoreStateH2;
        Iterator it;
        int i4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-888069571")) {
            iSurgeon.surgeon$dispatch("-888069571", new Object[]{this, cVar});
            return;
        }
        boolean z = this.O;
        ArrayList arrayList = this.z;
        StateFlowImpl stateFlowImpl = this.G;
        StateFlowImpl stateFlowImpl2 = this.I;
        if (!z || this.Q == null) {
            str = ", newCells=";
            if (cVar.h() && !cVar.b().isEmpty()) {
                arrayList.addAll(cVar.b());
                X1();
                stateFlowImpl.setValue(cVar.f());
            }
            stateFlowImpl2.setValue(h2(cVar));
        } else {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1560708603")) {
                iSurgeon2.surgeon$dispatch("1560708603", new Object[]{this, cVar});
            } else {
                yy.b bVar = this.Q;
                if (bVar != null) {
                    if (arrayList == null || !arrayList.isEmpty()) {
                        Iterator it2 = arrayList.iterator();
                        i = 0;
                        while (it2.hasNext()) {
                            if ((((wx.a) it2.next()) instanceof dy.b) && (i = i + 1) < 0) {
                                r.k();
                                throw null;
                            }
                        }
                    } else {
                        i = 0;
                    }
                    ky.b bVar2 = ky.b.a;
                    if (bVar2.b()) {
                        StringBuilder sb = new StringBuilder();
                        StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdTabPageVM", ": ", "applyComplianceAppend: currentPage=", sb);
                        i2 = 0;
                        sbA.append(this.K);
                        sbA.append(", roundStartPage=");
                        sbA.append(this.T);
                        sbA.append(", waitingNewRound=");
                        sbA.append(this.S);
                        sbA.append(", success=");
                        sbA.append(cVar.h());
                        sbA.append(", newCells=");
                        sbA.append(cVar.b().size());
                        sbA.append(", skeletonsBefore=");
                        sbA.append(i);
                        sbA.append(", hasMore=");
                        fy.a aVarF = cVar.f();
                        sbA.append(aVarF != null ? Boolean.valueOf(aVarF.c()) : null);
                        sbA.append(", floorsSize=");
                        sbA.append(arrayList.size());
                        sb.append(sbA.toString());
                        System.out.println((Object) sb.toString());
                    } else {
                        i2 = 0;
                    }
                    boolean z2 = this.S;
                    KrComplianceUseCase krComplianceUseCase = this.N;
                    if (z2) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "1117644652")) {
                            str = ", newCells=";
                            Object[] objArr = new Object[3];
                            objArr[i2] = this;
                            objArr[1] = bVar;
                            objArr[2] = cVar;
                            iSurgeon3.surgeon$dispatch("1117644652", objArr);
                        } else {
                            str = ", newCells=";
                            this.S = false;
                            arrayList.remove(bVar);
                            this.Q = null;
                            if (cVar.h() && !cVar.b().isEmpty()) {
                                ISurgeon iSurgeon4 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon4, "-1200652767")) {
                                    iSurgeon4.surgeon$dispatch("-1200652767", new Object[]{this, cVar});
                                } else {
                                    KrComplianceUseCase.b bVarB = krComplianceUseCase.b(y.i0(arrayList), cVar.b());
                                    arrayList.addAll(bVarB.a());
                                    this.R = bVarB.c();
                                    if (bVarB.b() > 0) {
                                        int iB = bVarB.b();
                                        for (int i5 = 0; i5 < iB; i5++) {
                                            arrayList.add(new dy.b());
                                        }
                                    }
                                    yy.b bVarI1 = i1();
                                    if (bVarI1 != null) {
                                        bVarI1.Z0(InitSecurityBridge.BLANK_STRING);
                                        fy.a aVarF2 = cVar.f();
                                        bVarI1.Y0(!((aVarF2 == null || aVarF2.c()) ? false : true));
                                        if (ky.b.a.b()) {
                                            StringBuilder sb2 = new StringBuilder();
                                            StringBuilder sbA2 = com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdTabPageVM", ": ", "applyComplianceAppend [NEW_ROUND_SUCCESS]: newCells=", sb2);
                                            sbA2.append(cVar.b().size());
                                            sbA2.append(", skeletonsAdded=");
                                            sbA2.append(bVarB.b());
                                            sbA2.append(", skeletonStartPos=");
                                            sbA2.append(this.R);
                                            sbA2.append(", totalFloors=");
                                            sbA2.append(arrayList.size());
                                            sb2.append(sbA2.toString());
                                            System.out.println((Object) sb2.toString());
                                        }
                                    }
                                }
                            } else if (!cVar.h()) {
                                ISurgeon iSurgeon5 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon5, "1182312600")) {
                                    iSurgeon5.surgeon$dispatch("1182312600", new Object[]{this});
                                } else {
                                    yy.b bVarI2 = i1();
                                    if (bVarI2 != null) {
                                        bVarI2.Z0("error");
                                        bVarI2.Y0(false);
                                        if (bVar2.b()) {
                                            System.out.println((Object) com.aliexpress.android.aesearch.category.module.categorynav.c.a(new StringBuilder(), "RcmdTabPageVM", ": applyComplianceAppend [NEW_ROUND_FAILED]"));
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        str = ", newCells=";
                        ISurgeon iSurgeon6 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon6, "-522406028")) {
                            iSurgeon6.surgeon$dispatch("-522406028", new Object[]{this, bVar, cVar});
                        } else {
                            if (cVar.h() && !cVar.b().isEmpty()) {
                                int iE = krComplianceUseCase.e(arrayList, cVar.b(), this.R);
                                this.R += iE;
                                bVar.Z0(InitSecurityBridge.BLANK_STRING);
                                if (arrayList == null || !arrayList.isEmpty()) {
                                    Iterator it3 = arrayList.iterator();
                                    i3 = 0;
                                    while (it3.hasNext()) {
                                        if ((((wx.a) it3.next()) instanceof dy.b) && (i3 = i3 + 1) < 0) {
                                            r.k();
                                            throw null;
                                        }
                                    }
                                } else {
                                    i3 = 0;
                                }
                                if (ky.b.a.b()) {
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append(ky.b.a("RcmdTabPageVM"));
                                    sb3.append(": ");
                                    sb3.append("handleNormalPageResult [REPLACE]: added=" + iE + ", skeletonStartPos=" + this.R + ", skeletonsAfter=" + i3 + ", totalFloors=" + arrayList.size());
                                    System.out.println((Object) sb3.toString());
                                }
                            } else if (!cVar.h()) {
                                bVar.Z0("error");
                                krComplianceUseCase.c(arrayList);
                                if (bVar2.b()) {
                                    System.out.println((Object) com.aliexpress.android.aesearch.category.module.categorynav.c.a(new StringBuilder(), "RcmdTabPageVM", ": handleNormalPageResult [FAILED]: cleared skeletons"));
                                }
                            }
                            ISurgeon iSurgeon7 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon7, "-1458281180")) {
                                i2 = 0;
                                iSurgeon7.surgeon$dispatch("-1458281180", new Object[]{this, bVar, cVar});
                            } else {
                                i2 = 0;
                                fy.a aVarF3 = cVar.f();
                                boolean z3 = !((aVarF3 == null || aVarF3.c()) ? false : true);
                                int i6 = this.K - this.T;
                                KrComplianceUseCase.RoundState roundStateD = krComplianceUseCase.d(i6, z3);
                                ky.b bVar3 = ky.b.a;
                                if (bVar3.b()) {
                                    StringBuilder sb4 = new StringBuilder();
                                    sb4.append(ky.b.a("RcmdTabPageVM"));
                                    sb4.append(": ");
                                    sb4.append("applyRoundStateEvaluation: pagesInRound=" + i6 + ", roundState=" + roundStateD + ", serverHasMore=" + z3);
                                    System.out.println((Object) sb4.toString());
                                }
                                int i7 = c.a[roundStateD.ordinal()];
                                if (i7 == 1 || i7 == 2) {
                                    krComplianceUseCase.c(arrayList);
                                    bVar.Y0(true);
                                    if (bVar3.b()) {
                                        StringBuilder sb5 = new StringBuilder();
                                        sb5.append(ky.b.a("RcmdTabPageVM"));
                                        sb5.append(": ");
                                        sb5.append("applyRoundStateEvaluation [VIEW_MORE]: cleared skeletons, reason=" + roundStateD);
                                        System.out.println((Object) sb5.toString());
                                    }
                                } else if (i7 == 3) {
                                    bVar.Y0(true);
                                }
                            }
                        }
                    }
                    if (cVar.h()) {
                        stateFlowImpl.setValue(cVar.f());
                    }
                    X1();
                    loadMoreStateH2 = h2(cVar);
                    stateFlowImpl2.setValue(loadMoreStateH2);
                    if (ky.b.a.b()) {
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append(ky.b.a("RcmdTabPageVM"));
                        sb6.append(": ");
                        StringBuilder sb7 = new StringBuilder("applyAppendResult [COMPLIANCE]: nextLoadMoreState=");
                        sb7.append(loadMoreStateH2);
                        sb7.append(", currentPage=");
                        sb7.append(this.K);
                        sb7.append(", roundStartPage=");
                        sb7.append(this.T);
                        sb7.append(", pagesInRound=");
                        sb7.append(this.K - this.T);
                        sb7.append(", skeletons=");
                        if (arrayList == null && arrayList.isEmpty()) {
                            i4 = 0;
                        } else {
                            it = arrayList.iterator();
                            while (it.hasNext()) {
                                if (!(((wx.a) it.next()) instanceof dy.b) && (i2 = i2 + 1) < 0) {
                                    r.k();
                                    throw null;
                                }
                            }
                            i4 = i2;
                        }
                        sb7.append(i4);
                        sb6.append(sb7.toString());
                        System.out.println((Object) sb6.toString());
                    }
                }
                i2 = 0;
                if (cVar.h()) {
                    stateFlowImpl.setValue(cVar.f());
                }
                X1();
                loadMoreStateH2 = h2(cVar);
                stateFlowImpl2.setValue(loadMoreStateH2);
                if (ky.b.a.b()) {
                    StringBuilder sb8 = new StringBuilder();
                    sb8.append(ky.b.a("RcmdTabPageVM"));
                    sb8.append(": ");
                    StringBuilder sb9 = new StringBuilder("applyAppendResult [COMPLIANCE]: nextLoadMoreState=");
                    sb9.append(loadMoreStateH2);
                    sb9.append(", currentPage=");
                    sb9.append(this.K);
                    sb9.append(", roundStartPage=");
                    sb9.append(this.T);
                    sb9.append(", pagesInRound=");
                    sb9.append(this.K - this.T);
                    sb9.append(", skeletons=");
                    if (arrayList == null) {
                        it = arrayList.iterator();
                        while (it.hasNext()) {
                            if (!(((wx.a) it.next()) instanceof dy.b)) {
                                r.k();
                                throw null;
                            }
                        }
                        i4 = i2;
                    } else {
                        it = arrayList.iterator();
                        while (it.hasNext()) {
                            if (!(((wx.a) it.next()) instanceof dy.b)) {
                                r.k();
                                throw null;
                            }
                        }
                        i4 = i2;
                    }
                    sb9.append(i4);
                    sb8.append(sb9.toString());
                    System.out.println((Object) sb8.toString());
                }
            }
            str = ", newCells=";
            i2 = 0;
            if (cVar.h()) {
                stateFlowImpl.setValue(cVar.f());
            }
            X1();
            loadMoreStateH2 = h2(cVar);
            stateFlowImpl2.setValue(loadMoreStateH2);
            if (ky.b.a.b()) {
                StringBuilder sb10 = new StringBuilder();
                sb10.append(ky.b.a("RcmdTabPageVM"));
                sb10.append(": ");
                StringBuilder sb11 = new StringBuilder("applyAppendResult [COMPLIANCE]: nextLoadMoreState=");
                sb11.append(loadMoreStateH2);
                sb11.append(", currentPage=");
                sb11.append(this.K);
                sb11.append(", roundStartPage=");
                sb11.append(this.T);
                sb11.append(", pagesInRound=");
                sb11.append(this.K - this.T);
                sb11.append(", skeletons=");
                if (arrayList == null) {
                    it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (!(((wx.a) it.next()) instanceof dy.b)) {
                            r.k();
                            throw null;
                        }
                    }
                    i4 = i2;
                } else {
                    it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (!(((wx.a) it.next()) instanceof dy.b)) {
                            r.k();
                            throw null;
                        }
                    }
                    i4 = i2;
                }
                sb11.append(i4);
                sb10.append(sb11.toString());
                System.out.println((Object) sb10.toString());
            }
        }
        if (ky.b.a.b()) {
            StringBuilder sb12 = new StringBuilder();
            StringBuilder sbA3 = com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdTabPageVM", ": ", "applyAppendResult: tabId=", sb12);
            sbA3.append(this.g);
            sbA3.append(str);
            sbA3.append(cVar.b().size());
            sbA3.append(", totalFloors=");
            sbA3.append(arrayList.size());
            sbA3.append(", loadMoreState=");
            sbA3.append(stateFlowImpl2.getValue());
            sbA3.append(", compliance=");
            System.out.println((Object) a8.a.b(sbA3, this.O, sb12));
        }
        L1();
    }

    @Nullable
    public final sy.c Q1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1132403676")) {
            return (sy.c) iSurgeon.surgeon$dispatch("-1132403676", new Object[]{this});
        }
        com.aliexpress.android.aesearch.recommend.module.jarvis.usecase.a aVar = this.i;
        if (!aVar.c()) {
            return null;
        }
        boolean zD = aVar.d(System.currentTimeMillis());
        sy.c cVarB = aVar.b();
        if (zD) {
            return cVarB;
        }
        return null;
    }

    public final void R1(int i, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "197766573")) {
            iSurgeon.surgeon$dispatch("197766573", new Object[]{this, str, Integer.valueOf(i)});
        } else {
            kotlin.jvm.internal.i.f(str, "productId");
            this.e.b(i, str);
        }
    }

    public final void S0(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1193213140")) {
            iSurgeon.surgeon$dispatch("-1193213140", new Object[]{this, str});
            return;
        }
        kotlin.jvm.internal.i.f(str, "newTag");
        if (str.length() == 0 || str.equals(this.C)) {
            return;
        }
        this.C = str;
        bz.g gVar = this.D;
        if (gVar != null) {
            gVar.c(str);
        }
        if (ky.b.a.b()) {
            System.out.println((Object) (ky.b.a("RcmdTabPageVM") + ": " + "snapshot setRemoteDataTag: ".concat(str)));
        }
    }

    public final void S1(int i, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1778049590")) {
            iSurgeon.surgeon$dispatch("-1778049590", new Object[]{this, str, Integer.valueOf(i)});
        } else {
            this.e.c(i, str);
        }
    }

    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.Iterable, java.lang.Object] */
    public final void T0(int i, boolean z) {
        ArrayList arrayList;
        int i2;
        JSONObject jSONObjectF;
        int iA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-429848437")) {
            iSurgeon.surgeon$dispatch("-429848437", new Object[]{this, Integer.valueOf(i), Boolean.valueOf(z)});
            return;
        }
        String strValueOf = String.valueOf(i);
        Map<String, String> map = this.q;
        map.put("page", strValueOf);
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-1530257946");
        bz.f fVar = bz.f.a;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("-1530257946", new Object[]{this});
        } else {
            for (Map.Entry<String, String> entry : fVar.b().entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        JSONObject jSONObject = null;
        if (InstrumentAPI.support(iSurgeon3, "1004115265")) {
            iSurgeon3.surgeon$dispatch("1004115265", new Object[]{this, Boolean.valueOf(z)});
        } else {
            if (!z && ((arrayList = this.z) == null || !arrayList.isEmpty())) {
                Iterator it = arrayList.iterator();
                i2 = 0;
                while (it.hasNext()) {
                    if (!(((wx.a) it.next()) instanceof tx.b) && (i2 = i2 + 1) < 0) {
                        r.k();
                        throw null;
                    }
                }
            } else {
                i2 = 0;
            }
            map.put("cardCount", String.valueOf(i2));
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-1146945590")) {
            iSurgeon4.surgeon$dispatch("-1146945590", new Object[]{this});
        } else {
            Iterator it2 = this.V.iterator();
            while (it2.hasNext()) {
                map.remove((String) it2.next());
            }
            this.V = EmptySet.INSTANCE;
            fy.a aVar = (fy.a) this.G.getValue();
            if (aVar != null && (jSONObjectF = aVar.f()) != null) {
                jSONObject = jSONObjectF.getJSONObject("extInfo");
            }
            if (jSONObject != null && !jSONObject.isEmpty()) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                for (String str : jSONObject.keySet()) {
                    String string = jSONObject.getString(str);
                    if (string != null) {
                        kotlin.jvm.internal.i.e(str, "key");
                        map.put(str, string);
                        linkedHashSet.add(str);
                    }
                }
                this.V = linkedHashSet;
            }
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "989576679")) {
            iSurgeon5.surgeon$dispatch("989576679", new Object[]{this});
        } else {
            JSONObject jSONObjectA = fVar.a();
            for (Map.Entry<String, String> entry2 : this.e.a().entrySet()) {
                jSONObjectA.put(entry2.getKey(), entry2.getValue());
            }
            String jSONString = jSONObjectA.toJSONString();
            kotlin.jvm.internal.i.e(jSONString, "extraConfig.toJSONString()");
            map.put("extraConfig", jSONString);
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "-1977793684")) {
            iSurgeon6.surgeon$dispatch("-1977793684", new Object[]{this});
        } else {
            JSONObject jSONObjectA2 = this.h.a();
            if (jSONObjectA2 != null) {
                String jSONString2 = jSONObjectA2.toJSONString();
                kotlin.jvm.internal.i.e(jSONString2, "expInfo.toJSONString()");
                map.put("jarvisExpInfo", jSONString2);
            } else {
                map.remove("jarvisExpInfo");
            }
        }
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "506384936")) {
            iSurgeon7.surgeon$dispatch("506384936", new Object[]{this, Integer.valueOf(i)});
        } else if (!G1() && i == 1 && (iA = this.l.a()) > 0) {
            map.put("dayFloorFatigue", String.valueOf(iA));
        } else {
            map.remove("dayFloorFatigue");
        }
        ISurgeon iSurgeon8 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon8, "1120925849")) {
            iSurgeon8.surgeon$dispatch("1120925849", new Object[]{this});
            return;
        }
        for (Map.Entry<String, String> entry3 : this.k.a("668").entrySet()) {
            map.put(entry3.getKey(), entry3.getValue());
        }
    }

    public final void U0(@Nullable JSONObject jSONObject, @Nullable String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-537556335")) {
            iSurgeon.surgeon$dispatch("-537556335", new Object[]{this, jSONObject, Boolean.valueOf(z), str});
            return;
        }
        if (ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdTabPageVM", ": ", "applyExternalData: tabId=", sb);
            sbA.append(this.g);
            sbA.append(", isRefresh=");
            sbA.append(z);
            sbA.append(", dataIsNull=");
            sbA.append(jSONObject == null);
            sbA.append(", error=");
            sbA.append(str);
            sb.append(sbA.toString());
            System.out.println((Object) sb.toString());
        }
        try {
            j1(jSONObject, str, z);
        } catch (Exception e) {
            f2(z ? "refresh" : "loadMore", e);
        }
    }

    @Nullable
    public final jx.b U1() {
        String strB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2080684656")) {
            return (jx.b) iSurgeon.surgeon$dispatch("-2080684656", new Object[]{this});
        }
        jx.b bVarC = o1().c();
        if (bVarC == null || (strB = o1().b()) == null || !strB.equals(bVarC.c())) {
            return null;
        }
        return bVarC;
    }

    public final void V0(hz.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-334233475")) {
            iSurgeon.surgeon$dispatch("-334233475", new Object[]{this, cVar});
            return;
        }
        ArrayList arrayList = this.y;
        arrayList.clear();
        arrayList.addAll(cVar.e());
        ArrayList arrayList2 = this.z;
        arrayList2.clear();
        arrayList2.addAll(cVar.b());
        if (this.O) {
            this.Q = null;
            this.R = 0;
            if (cVar.h() && !cVar.b().isEmpty()) {
                O0();
            } else if (!cVar.h()) {
                yy.b bVarI1 = i1();
                if (bVarI1 != null) {
                    bVarI1.Z0("error");
                }
                if (bVarI1 != null) {
                    bVarI1.Y0(false);
                }
            }
        }
        X1();
        this.G.setValue(cVar.f());
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1117921334")) {
            iSurgeon2.surgeon$dispatch("-1117921334", new Object[]{this});
        } else {
            o1().a();
            o1().g(null);
        }
        LoadMoreState loadMoreStateK1 = K1(cVar);
        this.I.setValue(loadMoreStateK1);
        if (ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdTabPageVM", ": ", "applyReplaceResult: tabId=", sb);
            sbA.append(this.g);
            sbA.append(", cells=");
            sbA.append(cVar.b().size());
            sbA.append(", listHeader=");
            sbA.append(arrayList.size());
            sbA.append(", hasCategoryNav=");
            sbA.append(cVar.c());
            sbA.append(", loadMoreState=");
            sbA.append(loadMoreStateK1);
            sbA.append(", hasMore=");
            fy.a aVarF = cVar.f();
            sbA.append(aVarF != null ? Boolean.valueOf(aVarF.c()) : null);
            sbA.append(", compliance=");
            System.out.println((Object) a8.a.b(sbA, this.O, sb));
        }
        this.L = true;
        L1();
    }

    public final void V1(boolean z) {
        yy.b bVar;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-122128413")) {
            iSurgeon.surgeon$dispatch("-122128413", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (this.O && (bVar = this.Q) != null) {
            boolean zB = ky.b.a.b();
            ArrayList arrayList = this.z;
            if (zB) {
                StringBuilder sb = new StringBuilder();
                sb.append(ky.b.a("RcmdTabPageVM"));
                sb.append(": ");
                StringBuilder sb2 = new StringBuilder("prepareNewRound: clearSkeletons=");
                sb2.append(z);
                sb2.append(", currentPage=");
                sb2.append(this.K);
                sb2.append(", oldRoundStartPage=");
                sb2.append(this.T);
                sb2.append(", floorsSize=");
                sb2.append(arrayList.size());
                sb2.append(", skeletons=");
                if (!(arrayList != null) || !arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if ((((wx.a) it.next()) instanceof dy.b) && (i = i + 1) < 0) {
                            r.k();
                            throw null;
                        }
                    }
                }
                sb2.append(i);
                sb.append(sb2.toString());
                System.out.println((Object) sb.toString());
            }
            bVar.Z0("loading");
            this.S = true;
            this.T = this.K;
            if (z) {
                this.N.c(arrayList);
            }
            X1();
            this.I.setValue(LoadMoreState.IDLE);
            L1();
        }
    }

    public final void W0(@NotNull bz.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1849868038")) {
            iSurgeon.surgeon$dispatch("1849868038", new Object[]{this, gVar});
        } else {
            this.D = gVar;
        }
    }

    public final void W1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "838427983")) {
            iSurgeon.surgeon$dispatch("838427983", new Object[]{this});
        } else {
            X1();
            L1();
        }
    }

    public final void X0(@Nullable JSONObject jSONObject, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-585992996")) {
            iSurgeon.surgeon$dispatch("-585992996", new Object[]{this, jSONObject, Boolean.valueOf(z)});
            return;
        }
        if (ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdTabPageVM", ": ", "bindPage: tabId=", sb);
            sbA.append(this.g);
            sbA.append(", isForYou=");
            sbA.append(G1());
            sbA.append(", pageIsNull=");
            sbA.append(jSONObject == null);
            sbA.append(", isCache=");
            sbA.append(z);
            sb.append(sbA.toString());
            System.out.println((Object) sb.toString());
        }
        try {
            hz.c cVarD = this.a.d(jSONObject);
            this.K = cVarD.h() ? 1 : 0;
            if (z) {
                List<wx.a> listB = cVarD.b();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listB) {
                    if (obj instanceof com.aliexpress.android.aesearch.common.floor.product.d) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((com.aliexpress.android.aesearch.common.floor.product.d) it.next()).q1();
                }
            }
            V0(cVarD);
        } catch (Exception e) {
            f2("tabChange", e);
        }
    }

    public final void X1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-730826979")) {
            iSurgeon.surgeon$dispatch("-730826979", new Object[]{this});
            return;
        }
        ArrayList arrayList = this.A;
        arrayList.clear();
        ArrayList arrayList2 = this.y;
        if (!arrayList2.isEmpty()) {
            arrayList.add(y.i0(arrayList2));
        }
        ArrayList arrayList3 = this.z;
        if (arrayList3.isEmpty()) {
            return;
        }
        arrayList.add(y.i0(arrayList3));
    }

    public final Map<String, JSONObject> Y0(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1458139716")) {
            return (Map) iSurgeon.surgeon$dispatch("1458139716", new Object[]{this, map});
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : i0.m(this.q, map).entrySet()) {
            jSONObject.put((String) entry.getKey(), (String) entry.getValue());
        }
        JSONObject jSONObject2 = this.r;
        if (jSONObject2 != null) {
            jSONObject.put("themeRecommendInfoLv1", jSONObject2);
        }
        JSONObject jSONObject3 = this.s;
        if (jSONObject3 != null) {
            jSONObject.put("themeRecommendInfoLv2", jSONObject3);
        }
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = this.f.get("categoryNavTppParams");
        if (jSONObject5 == null) {
            jSONObject5 = new JSONObject();
        }
        for (Map.Entry entry2 : jSONObject5.entrySet()) {
            jSONObject4.put((String) entry2.getKey(), entry2.getValue());
        }
        for (Map.Entry<String, String> entry3 : bz.a.a.b().entrySet()) {
            jSONObject4.put(entry3.getKey(), entry3.getValue());
        }
        jSONObject4.put("categoryThemeTab", this.v);
        String str = this.w;
        if (str != null) {
            jSONObject4.put("rankIds", str);
        }
        String str2 = this.x;
        if (str2 != null) {
            jSONObject4.put("secondThemeTab", str2);
        } else {
            jSONObject4.remove("secondThemeTab");
        }
        return i0.i(new Pair[]{new Pair("tppParams", jSONObject), new Pair("categoryNavTppParams", jSONObject4)});
    }

    public final void Y1(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "143425880")) {
            iSurgeon.surgeon$dispatch("143425880", new Object[]{this, str});
        } else {
            o1().g(str);
        }
    }

    public final void Z0(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "903096825")) {
            iSurgeon.surgeon$dispatch("903096825", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            this.d.a(this.z, i, i2, "rec");
        }
    }

    public final void a1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1116555128")) {
            iSurgeon.surgeon$dispatch("-1116555128", new Object[]{this});
        } else {
            o1().g(null);
        }
    }

    public final void a2(hz.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "628141048")) {
            iSurgeon.surgeon$dispatch("628141048", new Object[]{this, cVar});
        } else if (cVar.d()) {
            this.l.b();
            this.n.a(cVar);
        }
    }

    public final void b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1838972215")) {
            iSurgeon.surgeon$dispatch("1838972215", new Object[]{this});
        } else {
            this.w = null;
            this.x = null;
        }
    }

    public final void c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1467454642")) {
            iSurgeon.surgeon$dispatch("1467454642", new Object[]{this});
            return;
        }
        LinkedHashMap linkedHashMap = this.u;
        Iterator it = linkedHashMap.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            LinkedHashMap linkedHashMap2 = this.t;
            if (!zHasNext) {
                linkedHashMap2.clear();
                linkedHashMap.clear();
                return;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            Map<String, String> map = this.q;
            if (kotlin.jvm.internal.i.a(map.get(str), str2)) {
                String str3 = (String) linkedHashMap2.get(str);
                if (str3 == null) {
                    map.remove(str);
                } else {
                    map.put(str, str3);
                }
            }
        }
    }

    public final void d1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-56450284")) {
            iSurgeon.surgeon$dispatch("-56450284", new Object[]{this});
        } else {
            this.i.a();
        }
    }

    public final void d2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "456445473")) {
            iSurgeon.surgeon$dispatch("456445473", new Object[]{this});
            return;
        }
        ArrayList arrayList = this.z;
        if (y.Q(arrayList) instanceof tx.b) {
            v.v(arrayList);
            X1();
            this.I.setValue(LoadMoreState.LOADING);
            L1();
        }
    }

    public final void e1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "567785028")) {
            iSurgeon.surgeon$dispatch("567785028", new Object[]{this});
        } else {
            this.B.a();
            this.D = null;
        }
    }

    public final void e2(@Nullable JSONObject jSONObject, @NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "294846525")) {
            iSurgeon.surgeon$dispatch("294846525", new Object[]{this, jSONObject, str, str2});
        } else {
            this.c.c(jSONObject, str, str2);
        }
    }

    public final void f1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2138423990")) {
            iSurgeon.surgeon$dispatch("-2138423990", new Object[]{this});
        } else {
            this.s = null;
        }
    }

    public final void f2(String str, Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1404791421")) {
            iSurgeon.surgeon$dispatch("-1404791421", new Object[]{this, str, exc});
            return;
        }
        String str2 = this.q.get("scenario");
        if (str2 == null) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        qx.a aVar = qx.a.a;
        String message = exc.getMessage();
        if (message == null) {
            message = "unknown render error";
        }
        aVar.a(this.j, "30001", message, i0.i(new Pair[]{new Pair("renderType", "loadData"), new Pair("renderOperate", str), new Pair("scenario", str2)}));
    }

    @Nullable
    public final Integer g1() {
        int i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1335152170")) {
            return (Integer) iSurgeon.surgeon$dispatch("-1335152170", new Object[]{this});
        }
        if (!this.O) {
            return null;
        }
        ArrayList arrayList = this.z;
        if ((arrayList != null) && arrayList.isEmpty()) {
            i = 0;
        } else {
            Iterator it = arrayList.iterator();
            i = 0;
            while (it.hasNext()) {
                if ((((wx.a) it.next()) instanceof dy.b) && (i = i + 1) < 0) {
                    r.k();
                    throw null;
                }
            }
        }
        return Integer.valueOf(i + (this.Q != null ? 1 : 0) + 6);
    }

    public final void g2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1114065811")) {
            iSurgeon.surgeon$dispatch("1114065811", new Object[]{this});
        } else {
            this.m = false;
        }
    }

    public final void h1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-171140077")) {
            iSurgeon.surgeon$dispatch("-171140077", new Object[]{this});
        } else {
            this.L = false;
        }
    }

    public final LoadMoreState h2(hz.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "207221300")) {
            return (LoadMoreState) iSurgeon.surgeon$dispatch("207221300", new Object[]{this, cVar});
        }
        fy.a aVarF = cVar.f();
        return (aVarF == null || aVarF.c()) ? K1(cVar) : LoadMoreState.NO_MORE;
    }

    public final yy.b i1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-936512099")) {
            return (yy.b) iSurgeon.surgeon$dispatch("-936512099", new Object[]{this});
        }
        kz.a aVar = this.P;
        if (aVar == null) {
            return null;
        }
        yy.b bVar = new yy.b(aVar);
        this.Q = bVar;
        this.z.add(bVar);
        return bVar;
    }

    public final void i2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1694641416")) {
            iSurgeon.surgeon$dispatch("-1694641416", new Object[]{this});
        } else {
            V1(false);
        }
    }

    public final void j1(JSONObject jSONObject, String str, boolean z) {
        hz.c cVarD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1984237572")) {
            iSurgeon.surgeon$dispatch("-1984237572", new Object[]{this, jSONObject, Boolean.valueOf(z), str});
            return;
        }
        if (str != null) {
            EmptyList emptyList = EmptyList.INSTANCE;
            cVarD = new hz.c((List) emptyList, (List) emptyList, (fy.a) null, new hz.b(-3, str), false, false, SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED);
        } else {
            cVarD = this.a.d(jSONObject);
        }
        a2(cVarD);
        boolean z2 = z || cVarD.c();
        if (z2 != z && ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdTabPageVM", ": ", "applyExternalData: upgrade to refresh by hasCategoryNav=true, tabId=", sb);
            sbA.append(this.g);
            sb.append(sbA.toString());
            System.out.println((Object) sb.toString());
        }
        if (z2) {
            this.K = cVarD.h() ? 1 : 0;
            V0(cVarD);
        } else {
            if (cVarD.h() && !cVarD.b().isEmpty()) {
                this.K++;
            }
            P0(cVarD);
        }
        if (ky.b.a.b()) {
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sbA2 = com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdTabPageVM", ": ", "applyExternalData done: success=", sb2);
            sbA2.append(cVarD.h());
            sbA2.append(", cells=");
            sbA2.append(cVarD.b().size());
            sbA2.append(", currentPage=");
            sbA2.append(this.K);
            sb2.append(sbA2.toString());
            System.out.println((Object) sb2.toString());
        }
    }

    public final void j2(int i, @NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2078052832")) {
            iSurgeon.surgeon$dispatch("-2078052832", new Object[]{this, Integer.valueOf(i), jSONObject});
            return;
        }
        kotlin.jvm.internal.i.f(jSONObject, "jsonObject");
        jSONObject.put("SP_REMOTE_DATA_TAG", this.C);
        bz.g gVar = this.D;
        if (gVar != null) {
            gVar.a(i, jSONObject);
        }
    }

    public final void k2(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "28794309")) {
            iSurgeon.surgeon$dispatch("28794309", new Object[]{this, context});
            return;
        }
        bz.g gVar = this.D;
        if (gVar != null) {
            gVar.b(context, this.C, this.z);
        }
    }

    public final void l2(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1757208682")) {
            iSurgeon.surgeon$dispatch("-1757208682", new Object[]{this, str, str2});
        } else {
            this.w = str;
            this.x = str2;
        }
    }

    public final void m1(@NotNull kz.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "819248692")) {
            iSurgeon.surgeon$dispatch("819248692", new Object[]{this, aVar});
            return;
        }
        kotlin.jvm.internal.i.f(aVar, ManifestProperty.FetchType.CONFIG);
        this.O = true;
        this.P = aVar;
        this.a.g();
        boolean zB = ky.b.a.b();
        ArrayList arrayList = this.z;
        if (zB) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdTabPageVM", ": ", "enableCompliance: templateName=", sb);
            sbA.append(aVar.c());
            sbA.append(", appearAfter=");
            sbA.append(aVar.a());
            sbA.append(", floorsSize=");
            sbA.append(arrayList.size());
            sb.append(sbA.toString());
            System.out.println((Object) sb.toString());
        }
        if (arrayList.isEmpty()) {
            return;
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((wx.a) it.next()) instanceof dy.b) {
                    return;
                }
            }
        }
        this.Q = null;
        this.R = 0;
        O0();
        X1();
        L1();
    }

    public final void m2(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "6342321")) {
            iSurgeon.surgeon$dispatch("6342321", new Object[]{this, jSONObject});
        } else {
            this.s = jSONObject;
        }
    }

    public final void n1(@Nullable String str, @NotNull JSONObject jSONObject, @NotNull wx.a aVar, @NotNull kv1.l<? super String, l> lVar, @NotNull kv1.a<l> aVar2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1800676962")) {
            iSurgeon.surgeon$dispatch("1800676962", new Object[]{this, str, jSONObject, aVar, lVar, aVar2});
            return;
        }
        kotlin.jvm.internal.i.f(lVar, "onSuccess");
        kotlin.jvm.internal.i.f(aVar2, "onError");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-8471335")) {
            iSurgeon2.surgeon$dispatch("-8471335", new Object[]{this, aVar});
        } else if (this.z.remove(aVar) || this.y.remove(aVar)) {
            X1();
            L1();
        }
        kotlinx.coroutines.f.a(w0.a(this), q0.b, (CoroutineStart) null, new RcmdTabPageViewModel$executeFeedback$1(this, str, jSONObject, lVar, aVar2, null), 2);
    }

    public final boolean n2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1216150696")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1216150696", new Object[]{this})).booleanValue();
        }
        if (this.W || this.z.isEmpty()) {
            return false;
        }
        this.W = true;
        return true;
    }

    @NotNull
    public final com.aliexpress.android.aesearch.common.addcartoverlay.usecase.a o1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1388657108") ? (com.aliexpress.android.aesearch.common.addcartoverlay.usecase.a) iSurgeon.surgeon$dispatch("1388657108", new Object[]{this}) : (com.aliexpress.android.aesearch.common.addcartoverlay.usecase.a) this.X.getValue();
    }

    public final void o2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2127269562")) {
            iSurgeon.surgeon$dispatch("2127269562", new Object[]{this});
            return;
        }
        List<wx.a> listA = this.M.a(false);
        this.y.clear();
        ArrayList arrayList = this.z;
        arrayList.clear();
        arrayList.addAll(listA);
        X1();
        this.I.setValue(LoadMoreState.LOADING);
        L1();
    }

    @NotNull
    public final Map<String, String> p1() {
        JSONObject jSONObjectF;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "700397679")) {
            return (Map) iSurgeon.surgeon$dispatch("700397679", new Object[]{this});
        }
        fy.a aVar = (fy.a) this.G.getValue();
        JSONObject jSONObject = (aVar == null || (jSONObjectF = aVar.f()) == null) ? null : jSONObjectF.getJSONObject("extInfo");
        if (jSONObject == null) {
            return i0.e();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : jSONObject.keySet()) {
            String string = jSONObject.getString(str);
            if (string != null) {
                kotlin.jvm.internal.i.e(str, "key");
                linkedHashMap.put(str, string);
            }
        }
        return linkedHashMap;
    }

    public final void p2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-393670364")) {
            iSurgeon.surgeon$dispatch("-393670364", new Object[]{this});
            return;
        }
        List<wx.a> listA = this.M.a(false);
        ArrayList arrayList = this.z;
        arrayList.clear();
        arrayList.addAll(listA);
        X1();
        this.I.setValue(LoadMoreState.LOADING);
        L1();
    }

    public final int q1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-293968411") ? ((Integer) iSurgeon.surgeon$dispatch("-293968411", new Object[]{this})).intValue() : this.K;
    }

    @NotNull
    public final p1<l> r1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-126405635") ? (p1) iSurgeon.surgeon$dispatch("-126405635", new Object[]{this}) : this.F;
    }

    @NotNull
    public final Map<String, JSONObject> r2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1231691573")) {
            return (Map) iSurgeon.surgeon$dispatch("-1231691573", new Object[]{this});
        }
        if (ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdTabPageVM", ": ", "snapshotLoadMoreRequestSegments: tabId=", sb);
            sbA.append(this.g);
            sbA.append(", nextPage=");
            sbA.append(this.K + 1);
            sb.append(sbA.toString());
            System.out.println((Object) sb.toString());
        }
        T0(this.K + 1, false);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1562992986")) {
            return (Map) iSurgeon2.surgeon$dispatch("-1562992986", new Object[]{this});
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, String> entry : this.q.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        JSONObject jSONObject2 = this.r;
        if (jSONObject2 != null) {
            jSONObject.put("themeRecommendInfoLv1", jSONObject2);
        }
        JSONObject jSONObject3 = this.s;
        if (jSONObject3 != null) {
            jSONObject.put("themeRecommendInfoLv2", jSONObject3);
        }
        return h0.b(new Pair("tppParams", jSONObject));
    }

    @NotNull
    public final List<wx.a> s1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "548380990") ? (List) iSurgeon.surgeon$dispatch("548380990", new Object[]{this}) : this.z;
    }

    @NotNull
    public final Map<String, JSONObject> s2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-772473398")) {
            return (Map) iSurgeon.surgeon$dispatch("-772473398", new Object[]{this});
        }
        T0(1, true);
        return Y0(i0.e());
    }

    @NotNull
    public final com.aliexpress.android.aesearch.recommend.module.jarvis.usecase.a t1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1393995023") ? (com.aliexpress.android.aesearch.recommend.module.jarvis.usecase.a) iSurgeon.surgeon$dispatch("1393995023", new Object[]{this}) : this.i;
    }

    public final void t2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-398151279")) {
            iSurgeon.surgeon$dispatch("-398151279", new Object[]{this});
        } else {
            V1(true);
        }
    }

    @NotNull
    public final List<wx.a> u1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1367067369") ? (List) iSurgeon.surgeon$dispatch("1367067369", new Object[]{this}) : this.y;
    }

    public final void u2(@NotNull String str, int i, int i2, @NotNull JSONObject jSONObject, @Nullable JSONObject jSONObject2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-980568727")) {
            iSurgeon.surgeon$dispatch("-980568727", new Object[]{this, str, Integer.valueOf(i), Integer.valueOf(i2), jSONObject, jSONObject2});
        } else {
            kotlin.jvm.internal.i.f(str, "productId");
            com.aliexpress.android.aesearch.common.addcartoverlay.usecase.a.i(o1(), new jx.e(str, i, i2, jSONObject, jSONObject2));
        }
    }

    @NotNull
    public final w1<LoadMoreState> v1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-718228101") ? (w1) iSurgeon.surgeon$dispatch("-718228101", new Object[]{this}) : this.J;
    }

    public final void w2(@NotNull String str, int i, final int i2, @NotNull JSONObject jSONObject, @NotNull Map<String, String> map, @Nullable final JSONObject jSONObject2, @Nullable final JSONObject jSONObject3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "307892232")) {
            iSurgeon.surgeon$dispatch("307892232", new Object[]{this, str, Integer.valueOf(i), Integer.valueOf(i2), jSONObject, map, jSONObject2, jSONObject3});
            return;
        }
        kotlin.jvm.internal.i.f(str, "productId");
        kotlin.jvm.internal.i.f(map, "extInfo");
        String str2 = this.q.get("scenario");
        if (str2 == null) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        String str3 = str2;
        JarvisRequestUseCase jarvisRequestUseCase = this.h;
        if (jarvisRequestUseCase.g(i, str, str3, map)) {
            jarvisRequestUseCase.c(str);
            this.i.a();
            jarvisRequestUseCase.b(new sy.b(str, i, map, str3, jSONObject, jSONObject2), new kv1.l<sy.e, l>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageViewModel$triggerJarvis$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((sy.e) obj);
                    return l.a;
                }

                public final void invoke(@Nullable sy.e eVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1447682709")) {
                        iSurgeon2.surgeon$dispatch("-1447682709", new Object[]{this, eVar});
                    } else {
                        if (eVar == null) {
                            return;
                        }
                        this.t1().e(new sy.c(eVar.a(), eVar.d(), eVar.c(), jSONObject2, eVar.a().getBooleanValue("animate"), eVar.a().getLongValue("delayedExposureTime"), System.currentTimeMillis(), i2, jSONObject3));
                    }
                }
            });
        }
    }

    @NotNull
    public final p1<hz.c> x1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1100887220") ? (p1) iSurgeon.surgeon$dispatch("1100887220", new Object[]{this}) : this.o;
    }

    public final void x2(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2074998560")) {
            iSurgeon.surgeon$dispatch("-2074998560", new Object[]{this, str});
        } else {
            this.v = str;
        }
    }

    @NotNull
    public final w1<fy.a> y1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-393304050") ? (w1) iSurgeon.surgeon$dispatch("-393304050", new Object[]{this}) : this.H;
    }

    public final void y2(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1623096175")) {
            iSurgeon.surgeon$dispatch("-1623096175", new Object[]{this, map});
            return;
        }
        kotlin.jvm.internal.i.f(map, "params");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            LinkedHashMap linkedHashMap = this.t;
            boolean zContainsKey = linkedHashMap.containsKey(key);
            Map<String, String> map2 = this.q;
            if (!zContainsKey) {
                linkedHashMap.put(key, map2.get(key));
            }
            this.u.put(key, value);
            map2.put(key, value);
        }
    }

    public final boolean z1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1297063682") ? ((Boolean) iSurgeon.surgeon$dispatch("-1297063682", new Object[]{this})).booleanValue() : this.L;
    }

    public final void z2(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "580947495")) {
            iSurgeon.surgeon$dispatch("580947495", new Object[]{this, jSONObject});
        } else {
            this.r = jSONObject;
        }
    }

    public RcmdTabPageViewModel(@NotNull com.aliexpress.android.aesearch.recommend.module.waterfall.usecase.c cVar, @NotNull cy.a aVar, @NotNull P4PUseCase p4PUseCase, @NotNull zx.a aVar2, @NotNull RecommendUserBehaviorUseCase recommendUserBehaviorUseCase, @NotNull Map<String, ? extends JSONObject> map, @NotNull String str, @NotNull JarvisRequestUseCase jarvisRequestUseCase, @NotNull com.aliexpress.android.aesearch.recommend.module.jarvis.usecase.a aVar3, @NotNull String str2, @NotNull px.a aVar4, @NotNull mx.c cVar2) {
        kotlin.jvm.internal.i.f(cVar, "useCase");
        kotlin.jvm.internal.i.f(aVar, "cardFeedbackUseCase");
        kotlin.jvm.internal.i.f(p4PUseCase, "p4pUseCase");
        kotlin.jvm.internal.i.f(aVar2, "detailPreloadUseCase");
        kotlin.jvm.internal.i.f(recommendUserBehaviorUseCase, "behaviorUseCase");
        kotlin.jvm.internal.i.f(map, "baseRequestParams");
        kotlin.jvm.internal.i.f(str, "tabId");
        kotlin.jvm.internal.i.f(jarvisRequestUseCase, "jarvisRequestUseCase");
        kotlin.jvm.internal.i.f(aVar3, "jarvisDisplayUseCase");
        kotlin.jvm.internal.i.f(str2, "pageName");
        kotlin.jvm.internal.i.f(aVar4, "debugParamUseCase");
        this.a = cVar;
        this.b = aVar;
        this.c = p4PUseCase;
        this.d = aVar2;
        this.e = recommendUserBehaviorUseCase;
        this.f = map;
        this.g = str;
        this.h = jarvisRequestUseCase;
        this.i = aVar3;
        this.j = str2;
        this.k = aVar4;
        this.l = cVar2;
        q1 q1VarA = r1.a(1, 5);
        this.n = q1VarA;
        this.o = q1VarA;
        this.p = new sx.a();
        this.q = a.a(map);
        JSONObject jSONObject = map.get("tppParams");
        this.r = jSONObject != null ? jSONObject.getJSONObject("themeRecommendInfoLv1") : null;
        this.t = new LinkedHashMap();
        this.u = new LinkedHashMap();
        this.v = str;
        this.y = new ArrayList();
        this.z = new ArrayList();
        this.A = new ArrayList();
        this.B = new ez.e();
        this.C = InitSecurityBridge.BLANK_STRING;
        q1 q1VarA2 = r1.a(1, 4);
        this.E = q1VarA2;
        this.F = q1VarA2;
        StateFlowImpl stateFlowImplA = x1.a((Object) null);
        this.G = stateFlowImplA;
        this.H = new n1(stateFlowImplA);
        StateFlowImpl stateFlowImplA2 = x1.a(LoadMoreState.IDLE);
        this.I = stateFlowImplA2;
        this.J = new n1(stateFlowImplA2);
        this.M = new dy.e();
        this.N = new KrComplianceUseCase();
        this.V = EmptySet.INSTANCE;
        this.X = kotlin.f.b(new kv1.a<com.aliexpress.android.aesearch.common.addcartoverlay.usecase.a>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageViewModel$addCartOverlayUseCase$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final com.aliexpress.android.aesearch.common.addcartoverlay.usecase.a m452invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-175936468")) {
                    return (com.aliexpress.android.aesearch.common.addcartoverlay.usecase.a) iSurgeon.surgeon$dispatch("-175936468", new Object[]{this});
                }
                AddCartOverlayFatigueRepoImpl addCartOverlayFatigueRepoImpl = new AddCartOverlayFatigueRepoImpl("668");
                String str3 = this.this$0.q.get("scenario");
                if (str3 == null) {
                    str3 = InitSecurityBridge.BLANK_STRING;
                }
                if (str3.length() == 0) {
                    str3 = "appJustForYouNew";
                }
                String str4 = str3;
                String strC = addCartOverlayFatigueRepoImpl.c();
                final RcmdTabPageViewModel rcmdTabPageViewModel = this.this$0;
                kv1.a<Integer> aVar5 = new kv1.a<Integer>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageViewModel$addCartOverlayUseCase$2.2
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(0);
                    }

                    @NotNull
                    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                    public final Integer m453invoke() {
                        JSONObject jSONObjectE;
                        int iIntValue = 1;
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "1466304179")) {
                            return (Integer) iSurgeon2.surgeon$dispatch("1466304179", new Object[]{this});
                        }
                        fy.a aVar6 = (fy.a) rcmdTabPageViewModel.G.getValue();
                        if (aVar6 != null && (jSONObjectE = aVar6.e()) != null) {
                            int intValue = jSONObjectE.getIntValue("page");
                            Integer numValueOf = Integer.valueOf(intValue);
                            if (intValue <= 0) {
                                numValueOf = null;
                            }
                            if (numValueOf != null) {
                                iIntValue = numValueOf.intValue();
                            }
                        }
                        return Integer.valueOf(iIntValue);
                    }
                };
                final RcmdTabPageViewModel rcmdTabPageViewModel2 = this.this$0;
                kv1.a<JSONObject> aVar6 = new kv1.a<JSONObject>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageViewModel$addCartOverlayUseCase$2.3
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(0);
                    }

                    @Nullable
                    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                    public final JSONObject m454invoke() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-364030197")) {
                            return (JSONObject) iSurgeon2.surgeon$dispatch("-364030197", new Object[]{this});
                        }
                        fy.a aVar7 = (fy.a) rcmdTabPageViewModel2.G.getValue();
                        if (aVar7 != null) {
                            return aVar7.e();
                        }
                        return null;
                    }
                };
                final RcmdTabPageViewModel rcmdTabPageViewModel3 = this.this$0;
                return new com.aliexpress.android.aesearch.common.addcartoverlay.usecase.a("668", str4, addCartOverlayFatigueRepoImpl, strC, aVar5, aVar6, null, new kv1.a<Map<String, ? extends String>>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageViewModel$addCartOverlayUseCase$2.4
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(0);
                    }

                    @NotNull
                    public final Map<String, String> invoke() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon2, "-337459713") ? (Map) iSurgeon2.surgeon$dispatch("-337459713", new Object[]{this}) : rcmdTabPageViewModel3.e.a();
                    }
                }, new kv1.a<String>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageViewModel$addCartOverlayUseCase$2.5
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @NotNull
                    public final String invoke() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon2, "1611929879") ? (String) iSurgeon2.surgeon$dispatch("1611929879", new Object[]{this}) : bz.f.a.e();
                    }
                }, SecExceptionCode.SEC_ERROR_INIT_LOAD_CLASS_ERROR);
            }
        });
    }
}
