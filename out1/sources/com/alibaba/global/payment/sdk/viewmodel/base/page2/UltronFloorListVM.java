package com.alibaba.global.payment.sdk.viewmodel.base.page2;

import androidx.p002lifecycle.C0250e0;
import androidx.p002lifecycle.LiveData;
import androidx.p002lifecycle.d0;
import androidx.p002lifecycle.f0;
import androidx.p002lifecycle.v0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.arch.h;
import com.alibaba.arch.i;
import com.alibaba.arch.lifecycle.d;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.sdk.model.e;
import com.alibaba.global.payment.sdk.util.Transformations;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.core.container.vm.o;
import com.taobao.android.ultron.common.model.IDMComponent;
import hk.p;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.c;
import kotlin.collections.v;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.f;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nUltronFloorListVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UltronFloorListVM.kt\ncom/alibaba/global/payment/sdk/viewmodel/base/page2/UltronFloorListVM\n+ 2 LiveDataUtil.kt\ncom/alibaba/arch/lifecycle/LiveDataUtilKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,133:1\n12#2,2:134\n14#2,5:143\n352#3,7:136\n*S KotlinDebug\n*F\n+ 1 UltronFloorListVM.kt\ncom/alibaba/global/payment/sdk/viewmodel/base/page2/UltronFloorListVM\n*L\n96#1:134,2\n96#1:143,5\n96#1:136,7\n*E\n"})
public class UltronFloorListVM<Param> extends v0 implements o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final C0250e0<Param> f11186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final C0250e0<i<e>> f11187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final UltronFloorListVM$data$1 f11188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final LiveData<Boolean> f11189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final LiveData<Boolean> f11190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final LiveData<h> f11191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final LiveData<List<IAncItemModel>> f11192g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final LiveData<List<IAncItemModel>> f11193h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final LiveData<List<IAncItemModel>> f11194i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final LiveData<List<IAncItemModel>> f11195j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final LiveData<com.alibaba.arch.lifecycle.b<List<IAncItemModel>>> f11196k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final LiveData<com.alibaba.arch.lifecycle.b<List<IAncItemModel>>> f11197l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final LiveData<com.alibaba.arch.lifecycle.b<List<IAncItemModel>>> f11198m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final LiveData<com.alibaba.arch.lifecycle.b<List<AHETemplateItem>>> f11199n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final LiveData<JSONObject> f11200o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final LiveData<List<hk.a>> f11201p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public final LiveData<IDMComponent> f11202q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public final C0250e0<Boolean> f11203r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public final C0250e0<Boolean> f11204s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    public final C0250e0<h> f11205t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    public final C0250e0<List<List<IAncItemModel>>> f11206u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NotNull
    public final C0250e0<JSONObject> f11207v;

    public static final /* synthetic */ class a implements f0, f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ UltronFloorListVM$data$1.AnonymousClass1 f11208a;

        public a(UltronFloorListVM$data$1.AnonymousClass1 anonymousClass1) {
            this.f11208a = anonymousClass1;
        }

        @NotNull
        public final c<?> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-180231431") ? (c) iSurgeon.surgeon$dispatch("-180231431", new Object[]{this}) : this.f11208a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2048746614")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-2048746614", new Object[]{this, obj})).booleanValue();
            }
            if ((obj instanceof f0) && (obj instanceof f)) {
                return kotlin.jvm.internal.i.a(b(), ((f) obj).b());
            }
            return false;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-593829055") ? ((Integer) iSurgeon.surgeon$dispatch("-593829055", new Object[]{this})).intValue() : b().hashCode();
        }

        @Override // androidx.p002lifecycle.f0
        public final /* synthetic */ void onChanged(Object obj) {
            invoke(obj);
        }
    }

    @SourceDebugExtension({"SMAP\nLiveDataUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LiveDataUtil.kt\ncom/alibaba/arch/lifecycle/LiveDataUtilKt$safeValue$observer$1$1\n*L\n1#1,18:1\n*E\n"})
    public static final class b<T> implements f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f11209a = new b();

        @Override // androidx.p002lifecycle.f0
        public final void onChanged(@Nullable T t7) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1409037126")) {
                iSurgeon.surgeon$dispatch("1409037126", new Object[]{this, t7});
            }
        }
    }

    public UltronFloorListVM(@NotNull C0250e0<Param> c0250e0, @NotNull C0250e0<i<e>> c0250e1) {
        this.f11186a = c0250e0;
        this.f11187b = c0250e1;
        UltronFloorListVM$data$1 ultronFloorListVM$data$1 = new UltronFloorListVM$data$1(this);
        this.f11188c = ultronFloorListVM$data$1;
        this.f11189d = Transformations.a(c0250e1, new l<i<e>, Boolean>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.UltronFloorListVM$pageLoading$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: Code duplicated, block: B:12:0x002d  */
            @Nullable
            public final Boolean invoke(@Nullable i<e> iVar) {
                boolean z10;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "692528121")) {
                    return (Boolean) iSurgeon.surgeon$dispatch("692528121", new Object[]{this, iVar});
                }
                if (iVar != null) {
                    h hVar = h.f9324d;
                    z10 = kotlin.jvm.internal.i.a(iVar.f9329a, h.f9325e) && iVar.f9330b == null;
                }
                return Boolean.valueOf(z10);
            }
        });
        this.f11190e = Transformations.a(c0250e1, new l<i<e>, Boolean>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.UltronFloorListVM$pageError$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final Boolean invoke(@Nullable i<e> iVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-134502715")) {
                    return (Boolean) iSurgeon.surgeon$dispatch("-134502715", new Object[]{this, iVar});
                }
                return Boolean.valueOf(iVar != null && iVar.f9329a.a() && iVar.f9330b == null);
            }
        });
        this.f11191f = Transformations.a(c0250e1, new l<i<e>, h>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.UltronFloorListVM$state$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final h invoke(@Nullable i<e> iVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1195163766")) {
                    return (h) iSurgeon.surgeon$dispatch("1195163766", new Object[]{this, iVar});
                }
                if (iVar != null) {
                    return iVar.f9329a;
                }
                return null;
            }
        });
        this.f11192g = Transformations.a(ultronFloorListVM$data$1, new l<e, List<IAncItemModel>>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.UltronFloorListVM$topSticky$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final List<IAncItemModel> invoke(@Nullable e eVar) {
                List<hk.a> listH;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-270560135")) {
                    return (List) iSurgeon.surgeon$dispatch("-270560135", new Object[]{this, eVar});
                }
                return (eVar == null || (listH = eVar.h()) == null) ? new ArrayList() : listH;
            }
        });
        this.f11193h = Transformations.a(ultronFloorListVM$data$1, new l<e, List<IAncItemModel>>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.UltronFloorListVM$floorList$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final List<IAncItemModel> invoke(@Nullable e eVar) {
                List<hk.a> listD;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-853941595")) {
                    return (List) iSurgeon.surgeon$dispatch("-853941595", new Object[]{this, eVar});
                }
                return (eVar == null || (listD = eVar.d()) == null) ? new ArrayList() : listD;
            }
        });
        this.f11194i = Transformations.a(ultronFloorListVM$data$1, new l<e, List<IAncItemModel>>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.UltronFloorListVM$bottomSticky$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final List<IAncItemModel> invoke(@Nullable e eVar) {
                List<hk.a> listG;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1460051063")) {
                    return (List) iSurgeon.surgeon$dispatch("-1460051063", new Object[]{this, eVar});
                }
                return (eVar == null || (listG = eVar.g()) == null) ? new ArrayList() : listG;
            }
        });
        this.f11195j = Transformations.a(ultronFloorListVM$data$1, new l<e, List<IAncItemModel>>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.UltronFloorListVM$sdkList$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final List<IAncItemModel> invoke(@Nullable e eVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-753537517")) {
                    return (List) iSurgeon.surgeon$dispatch("-753537517", new Object[]{this, eVar});
                }
                if (eVar != null) {
                    return eVar.m();
                }
                return null;
            }
        });
        this.f11196k = Transformations.a(ultronFloorListVM$data$1, new l<e, com.alibaba.arch.lifecycle.b<List<IAncItemModel>>>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.UltronFloorListVM$actionEvent$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final com.alibaba.arch.lifecycle.b<List<IAncItemModel>> invoke(@Nullable e eVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1736798592")) {
                    return (com.alibaba.arch.lifecycle.b) iSurgeon.surgeon$dispatch("1736798592", new Object[]{this, eVar});
                }
                return new com.alibaba.arch.lifecycle.b<>(eVar != null ? eVar.a() : null);
            }
        });
        this.f11197l = Transformations.a(ultronFloorListVM$data$1, new l<e, com.alibaba.arch.lifecycle.b<List<IAncItemModel>>>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.UltronFloorListVM$popoverEvent$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final com.alibaba.arch.lifecycle.b<List<IAncItemModel>> invoke(@Nullable e eVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-82642197")) {
                    return (com.alibaba.arch.lifecycle.b) iSurgeon.surgeon$dispatch("-82642197", new Object[]{this, eVar});
                }
                return new com.alibaba.arch.lifecycle.b<>(eVar != null ? eVar.k() : null);
            }
        });
        this.f11198m = Transformations.a(ultronFloorListVM$data$1, new l<e, com.alibaba.arch.lifecycle.b<List<IAncItemModel>>>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.UltronFloorListVM$gopAsyncEvent$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final com.alibaba.arch.lifecycle.b<List<IAncItemModel>> invoke(@Nullable e eVar) {
                List<hk.a> listC;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1792991458")) {
                    return (com.alibaba.arch.lifecycle.b) iSurgeon.surgeon$dispatch("1792991458", new Object[]{this, eVar});
                }
                return new com.alibaba.arch.lifecycle.b<>((eVar == null || (listC = eVar.c()) == null) ? null : v.t(listC, p.class));
            }
        });
        this.f11199n = Transformations.a(ultronFloorListVM$data$1, new l<e, com.alibaba.arch.lifecycle.b<List<AHETemplateItem>>>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.UltronFloorListVM$aheRenderEvent$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final com.alibaba.arch.lifecycle.b<List<AHETemplateItem>> invoke(@Nullable e eVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-364338596")) {
                    return (com.alibaba.arch.lifecycle.b) iSurgeon.surgeon$dispatch("-364338596", new Object[]{this, eVar});
                }
                return new com.alibaba.arch.lifecycle.b<>(eVar != null ? eVar.b() : null);
            }
        });
        this.f11200o = Transformations.a(ultronFloorListVM$data$1, new l<e, JSONObject>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.UltronFloorListVM$pageBg$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final JSONObject invoke(@Nullable e eVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1453824286")) {
                    return (JSONObject) iSurgeon.surgeon$dispatch("1453824286", new Object[]{this, eVar});
                }
                if (eVar != null) {
                    return eVar.j();
                }
                return null;
            }
        });
        this.f11201p = Transformations.a(ultronFloorListVM$data$1, new l<e, List<hk.a>>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.UltronFloorListVM$allList$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final List<hk.a> invoke(@Nullable e eVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1818783930")) {
                    return (List) iSurgeon.surgeon$dispatch("1818783930", new Object[]{this, eVar});
                }
                if (eVar == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(eVar.h());
                arrayList.addAll(eVar.d());
                arrayList.addAll(eVar.g());
                arrayList.addAll(eVar.k());
                arrayList.addAll(eVar.a());
                arrayList.addAll(eVar.e());
                arrayList.addAll(eVar.o());
                arrayList.addAll(eVar.m());
                List<hk.a> listF = eVar.f();
                if (listF != null) {
                    arrayList.addAll(listF);
                }
                return arrayList;
            }
        });
        this.f11202q = Transformations.a(ultronFloorListVM$data$1, new l<e, IDMComponent>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.UltronFloorListVM$rootComponent$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final IDMComponent invoke(@Nullable e eVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-286046763")) {
                    return (IDMComponent) iSurgeon.surgeon$dispatch("-286046763", new Object[]{this, eVar});
                }
                if (eVar != null) {
                    return eVar.l();
                }
                return null;
            }
        });
        this.f11203r = new C0250e0<>();
        this.f11204s = new C0250e0<>();
        this.f11205t = new C0250e0<>();
        this.f11206u = new C0250e0<>();
        new C0250e0();
        this.f11207v = new C0250e0<>();
    }

    public final void A(@Nullable com.aliexpress.anc.core.container.l.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2058292517")) {
            iSurgeon.surgeon$dispatch("-2058292517", new Object[]{this, aVar});
        }
    }

    @NotNull
    public final LiveData<List<IAncItemModel>> H() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "198245987") ? (LiveData) iSurgeon.surgeon$dispatch("198245987", new Object[]{this}) : this.f11194i;
    }

    @NotNull
    public LiveData<List<IAncItemModel>> L() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1308557463") ? (LiveData) iSurgeon.surgeon$dispatch("-1308557463", new Object[]{this}) : this.f11193h;
    }

    @NotNull
    public final LiveData<com.alibaba.arch.lifecycle.b<List<IAncItemModel>>> N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1633894767") ? (LiveData) iSurgeon.surgeon$dispatch("1633894767", new Object[]{this}) : this.f11196k;
    }

    @NotNull
    public final LiveData<com.alibaba.arch.lifecycle.b<List<AHETemplateItem>>> O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1138161423") ? (LiveData) iSurgeon.surgeon$dispatch("-1138161423", new Object[]{this}) : this.f11199n;
    }

    @NotNull
    public final LiveData<List<hk.a>> P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1549075148") ? (LiveData) iSurgeon.surgeon$dispatch("-1549075148", new Object[]{this}) : this.f11201p;
    }

    @NotNull
    public final LiveData<e> S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "448837101") ? (LiveData) iSurgeon.surgeon$dispatch("448837101", new Object[]{this}) : this.f11188c;
    }

    @NotNull
    public final LiveData<com.alibaba.arch.lifecycle.b<List<IAncItemModel>>> T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1887961203") ? (LiveData) iSurgeon.surgeon$dispatch("-1887961203", new Object[]{this}) : this.f11198m;
    }

    @NotNull
    public final LiveData<JSONObject> U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "248685731") ? (LiveData) iSurgeon.surgeon$dispatch("248685731", new Object[]{this}) : this.f11200o;
    }

    @NotNull
    public final LiveData<Boolean> V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1704156262") ? (LiveData) iSurgeon.surgeon$dispatch("-1704156262", new Object[]{this}) : this.f11190e;
    }

    @NotNull
    public final LiveData<com.alibaba.arch.lifecycle.b<List<IAncItemModel>>> W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1320220862") ? (LiveData) iSurgeon.surgeon$dispatch("-1320220862", new Object[]{this}) : this.f11197l;
    }

    @NotNull
    public final LiveData<IDMComponent> X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "910783192") ? (LiveData) iSurgeon.surgeon$dispatch("910783192", new Object[]{this}) : this.f11202q;
    }

    @NotNull
    public final LiveData<List<IAncItemModel>> Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1778134011") ? (LiveData) iSurgeon.surgeon$dispatch("1778134011", new Object[]{this}) : this.f11195j;
    }

    public void Z0(@Nullable e eVar, @Nullable e eVar2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-824541486")) {
            iSurgeon.surgeon$dispatch("-824541486", new Object[]{this, eVar, eVar2});
        }
    }

    public final void a1(@Nullable e eVar) {
        Object objD;
        h hVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1177905937")) {
            iSurgeon.surgeon$dispatch("1177905937", new Object[]{this, eVar});
            return;
        }
        C0250e0<i<e>> c0250e0 = this.f11187b;
        if (!(c0250e0 instanceof d0) || c0250e0.e()) {
            objD = c0250e0.d();
        } else {
            LinkedHashMap linkedHashMap = d.f9339a;
            Object obj = linkedHashMap.get(i.class);
            if (obj == null) {
                obj = b.f11209a;
                linkedHashMap.put(i.class, obj);
            }
            f0 f0Var = (f0) obj;
            objD = android.taobao.windvane.extra.uc.v.a(c0250e0, f0Var, f0Var);
        }
        i iVar = (i) objD;
        if (iVar == null || (hVar = iVar.f9329a) == null) {
            hVar = h.f9324d;
        }
        c0250e0.m(new i<>(hVar, eVar));
    }

    public final LiveData b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-371947744") ? (C0250e0) iSurgeon.surgeon$dispatch("-371947744", new Object[]{this}) : this.f11204s;
    }

    public final LiveData c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "635550535") ? (C0250e0) iSurgeon.surgeon$dispatch("635550535", new Object[]{this}) : this.f11205t;
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2146458434")) {
            iSurgeon.surgeon$dispatch("2146458434", new Object[]{this});
        } else {
            C0250e0<Param> c0250e0 = this.f11186a;
            c0250e0.m(c0250e0.d());
        }
    }

    public final LiveData g0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2028490130") ? (C0250e0) iSurgeon.surgeon$dispatch("2028490130", new Object[]{this}) : this.f11206u;
    }

    @NotNull
    public final LiveData<Boolean> getPageLoading() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1906104998") ? (LiveData) iSurgeon.surgeon$dispatch("1906104998", new Object[]{this}) : this.f11189d;
    }

    @NotNull
    public final LiveData<h> getState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-977712190") ? (LiveData) iSurgeon.surgeon$dispatch("-977712190", new Object[]{this}) : this.f11191f;
    }

    public final LiveData h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1929384168") ? (C0250e0) iSurgeon.surgeon$dispatch("-1929384168", new Object[]{this}) : this.f11203r;
    }

    public final LiveData i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "249707000") ? (C0250e0) iSurgeon.surgeon$dispatch("249707000", new Object[]{this}) : this.f11207v;
    }

    public final void l0(@Nullable ANCContainerView.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-711756213")) {
            iSurgeon.surgeon$dispatch("-711756213", new Object[]{this, iVar});
        } else {
            e();
        }
    }

    @NotNull
    public final LiveData<List<IAncItemModel>> n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-434144235") ? (LiveData) iSurgeon.surgeon$dispatch("-434144235", new Object[]{this}) : this.f11192g;
    }
}
