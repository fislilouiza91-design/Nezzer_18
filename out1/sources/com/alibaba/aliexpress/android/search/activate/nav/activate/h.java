package com.alibaba.aliexpress.android.search.activate.nav.activate;

import android.content.Intent;
import android.text.TextUtils;
import androidx.p002lifecycle.C0250e0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.aliexpress.android.search.activate.bean.ActivateTppResult;
import com.alibaba.aliexpress.android.search.activate.bean.EventSearchDoorAtmosphere;
import com.alibaba.aliexpress.android.search.activate.bean.HeaderAtmosphereBean;
import com.alibaba.aliexpress.android.search.activate.net.ActivateRepository;
import com.alibaba.aliexpress.android.search.core.searchbox.bean.AeSearchBarActionPointDTO;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.service.utils.x;
import io.reactivex.internal.functions.Functions;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import uu1.l;
import uu1.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nActivateViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivateViewModel.kt\ncom/alibaba/aliexpress/android/search/activate/nav/activate/ActivateViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,135:1\n1855#2,2:136\n1855#2,2:138\n*S KotlinDebug\n*F\n+ 1 ActivateViewModel.kt\ncom/alibaba/aliexpress/android/search/activate/nav/activate/ActivateViewModel\n*L\n100#1:136,2\n113#1:138,2\n*E\n"})
public final class h extends com.aliexpress.anc.core.container.vm.j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final a f6680o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.h> f6681p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public final C0250e0<List<AHETemplateItem>> f6682q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public final ActivateRepository f6683r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public final C0250e0<ActivateTppResult> f6684s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public io.reactivex.disposables.a f6685t;

    public static final class a extends pt.e<List<? extends IAncItemModel>> {
    }

    public h(@NotNull a aVar, @Nullable x0 x0Var) {
        super(new C0250e0(aVar));
        this.f6680o = aVar;
        this.f6681p = new C0250e0<>();
        this.f6682q = new C0250e0<>();
        this.f6683r = new ActivateRepository(x0Var);
        this.f6684s = new C0250e0<>();
    }

    public static void p1(ActivateViewModel$refresh$2 activateViewModel$refresh$2, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1075259081")) {
            iSurgeon.surgeon$dispatch("-1075259081", new Object[]{activateViewModel$refresh$2, obj});
        } else {
            activateViewModel$refresh$2.invoke(obj);
        }
    }

    public static void q1(ActivateViewModel$refresh$1 activateViewModel$refresh$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1513268584")) {
            iSurgeon.surgeon$dispatch("-1513268584", new Object[]{activateViewModel$refresh$1, obj});
        } else {
            activateViewModel$refresh$1.invoke(obj);
        }
    }

    public static void u1(h hVar, io.reactivex.disposables.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-472698119")) {
            iSurgeon.surgeon$dispatch("-472698119", new Object[]{hVar, aVar, null});
        } else {
            hVar.f6685t = aVar;
        }
    }

    public final void l0(@Nullable ANCContainerView.i iVar) {
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-264153712")) {
            iSurgeon.surgeon$dispatch("-264153712", new Object[]{this, iVar});
            return;
        }
        getState().m(com.alibaba.arch.h.f9325e);
        io.reactivex.disposables.a aVar = this.f6685t;
        if (aVar == null) {
            kotlin.jvm.internal.i.o("mDisposable");
            throw null;
        }
        l<ActivateTppResult> lVarG = this.f6683r.g();
        r rVar = wu1.a.a;
        ar1.e.b(rVar);
        aVar.b(lVarG.g(rVar).i(new f(new kv1.l<ActivateTppResult, kotlin.l>() { // from class: com.alibaba.aliexpress.android.search.activate.nav.activate.ActivateViewModel$refresh$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ActivateTppResult) obj);
                return kotlin.l.a;
            }

            public final void invoke(ActivateTppResult activateTppResult) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "942692123")) {
                    iSurgeon2.surgeon$dispatch("942692123", new Object[]{this, activateTppResult});
                    return;
                }
                com.aliexpress.service.utils.l.a("ActivateViewModel", "refresh", new Object[]{null});
                this.this$0.f6680o.z(activateTppResult.dynamicCellList, (Object) null, (Object) null);
                this.this$0.s1().m(activateTppResult.aheTemplateItemList);
                this.this$0.r1().m(activateTppResult);
                this.this$0.getState().m(com.alibaba.arch.h.f9324d);
                HeaderAtmosphereBean headerAtmosphereBean = activateTppResult.headerAtmosphere;
                if (headerAtmosphereBean != null) {
                    if (x.f(headerAtmosphereBean.color) || headerAtmosphereBean.image != null) {
                        vm.e.a().c(new EventSearchDoorAtmosphere(headerAtmosphereBean));
                    }
                }
            }
        }, i10), new g(new kv1.l<Throwable, kotlin.l>() { // from class: com.alibaba.aliexpress.android.search.activate.nav.activate.ActivateViewModel$refresh$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return kotlin.l.a;
            }

            public final void invoke(Throwable th2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1768729024")) {
                    iSurgeon2.surgeon$dispatch("-1768729024", new Object[]{this, th2});
                    return;
                }
                C0250e0<com.alibaba.arch.h> state = this.this$0.getState();
                com.alibaba.arch.h hVar = com.alibaba.arch.h.f9324d;
                state.m(com.alibaba.arch.h.a.a("something goes wrong", th2));
            }
        }, i10), Functions.c));
    }

    @NotNull
    public final C0250e0<ActivateTppResult> r1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "843808576") ? (C0250e0) iSurgeon.surgeon$dispatch("843808576", new Object[]{this}) : this.f6684s;
    }

    @NotNull
    public final C0250e0<List<AHETemplateItem>> s1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-787205907") ? (C0250e0) iSurgeon.surgeon$dispatch("-787205907", new Object[]{this}) : this.f6682q;
    }

    @NotNull
    /* JADX INFO: renamed from: t1, reason: merged with bridge method [inline-methods] */
    public final C0250e0<com.alibaba.arch.h> getState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "447104701") ? (C0250e0) iSurgeon.surgeon$dispatch("447104701", new Object[]{this}) : this.f6681p;
    }

    public final void v1(@Nullable Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1923008430")) {
            iSurgeon.surgeon$dispatch("1923008430", new Object[]{this, intent});
            return;
        }
        if (intent != null) {
            HashMap map = new HashMap();
            Map<String, String> mapQ = i8.b.f13995a.q(intent);
            String str = mapQ.get("commonTransferData");
            if (str != null) {
                try {
                    Object obj = JSON.parse(str);
                    if (obj instanceof JSONObject) {
                        Set<String> setKeySet = ((JSONObject) obj).keySet();
                        kotlin.jvm.internal.i.e(setKeySet, "transferData.keys");
                        for (String str2 : setKeySet) {
                            kotlin.jvm.internal.i.e(str2, "key");
                            map.put(str2, CodeInputView.EMPTY_TEXT + ((JSONObject) obj).get(str2));
                        }
                    }
                } catch (Exception e10) {
                    com.aliexpress.service.utils.l.c("ActivateViewModel", "parse commonTransferData failed: " + str + ", " + e10, new Object[0]);
                }
                map.put("extraParams", str);
            }
            String str3 = mapQ.get("extraParams");
            if (str3 != null) {
                try {
                    Object obj2 = JSON.parse(str3);
                    if (obj2 instanceof JSONObject) {
                        Set<String> setKeySet2 = ((JSONObject) obj2).keySet();
                        kotlin.jvm.internal.i.e(setKeySet2, "transferData.keys");
                        for (String str4 : setKeySet2) {
                            kotlin.jvm.internal.i.e(str4, "key");
                            map.put(str4, CodeInputView.EMPTY_TEXT + ((JSONObject) obj2).get(str4));
                        }
                    }
                } catch (Exception e11) {
                    com.aliexpress.service.utils.l.c("ActivateViewModel", "parse extraParams failed: " + str3 + ", " + e11, new Object[0]);
                }
                map.put("extraParams", str3);
            }
            map.putAll(mapQ);
            map.put("querypage", "Page_Search");
            AeSearchBarActionPointDTO aeSearchBarActionPointDTOC = oa.c.a().c();
            if (aeSearchBarActionPointDTOC != null && !TextUtils.isEmpty(aeSearchBarActionPointDTOC.query)) {
                String str5 = aeSearchBarActionPointDTOC.query;
                kotlin.jvm.internal.i.e(str5, "newShading.query");
                map.put("shading_query", str5);
            }
            this.f6683r.i(map);
        }
    }
}
