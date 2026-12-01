package com.alibaba.global.payment.sdk.front;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.p002lifecycle.C0250e0;
import androidx.p002lifecycle.LiveData;
import androidx.p002lifecycle.d0;
import androidx.p002lifecycle.f0;
import androidx.p002lifecycle.u0;
import androidx.p002lifecycle.v0;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.arch.h;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.sdk.model.d;
import com.alibaba.global.payment.sdk.model.e;
import com.alibaba.global.payment.sdk.util.Transformations;
import com.alibaba.global.payment.sdk.viewmodel.base.page.BasePageViewModel;
import com.alibaba.global.payment.sdk.viewmodel.j;
import com.alibaba.global.payment.sdk.viewmodel.k;
import com.alibaba.global.payment.sdk.viewmodel.m;
import com.alibaba.global.payment.sdk.viewmodel.p;
import com.alibaba.global.payment.sdk.viewmodel.w;
import com.alibaba.global.payment.ui.viewmodel.b0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.core.container.vm.o;
import com.aliexpress.module.global.payment.front.AECardFormPaymentEngine;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import kotlin.collections.s;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/alibaba/global/payment/sdk/front/BaseFrontListViewModel;", "Landroidx/lifecycle/v0;", "Lcom/aliexpress/anc/core/container/vm/o;", "<init>", "()V", "global-payment-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseFrontListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseFrontListViewModel.kt\ncom/alibaba/global/payment/sdk/front/BaseFrontListViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,205:1\n1#2:206\n1855#3,2:207\n*S KotlinDebug\n*F\n+ 1 BaseFrontListViewModel.kt\ncom/alibaba/global/payment/sdk/front/BaseFrontListViewModel\n*L\n173#1:207,2\n*E\n"})
public class BaseFrontListViewModel extends v0 implements o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final C0250e0<e> f11079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public com.alibaba.global.payment.sdk.front.repo.b f11080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final d f11081c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final LiveData<List<IAncItemModel>> f11082d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final C0250e0 f11083e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final C0250e0 f11084f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final d0 f11085g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final d0 f11086h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final d0 f11087i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final d0<com.alibaba.arch.lifecycle.b<Boolean>> f11088j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<String>> f11089k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final C0250e0 f11090l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final C0250e0<Boolean> f11091m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final C0250e0<Boolean> f11092n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final C0250e0<h> f11093o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final C0250e0<List<List<IAncItemModel>>> f11094p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public final C0250e0<JSONObject> f11095q;

    public static final /* synthetic */ class a implements f0, f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ BaseFrontListViewModel$pageLoadingEvent$1$2 f11096a;

        public a(BaseFrontListViewModel$pageLoadingEvent$1$2 baseFrontListViewModel$pageLoadingEvent$1$2) {
            this.f11096a = baseFrontListViewModel$pageLoadingEvent$1$2;
        }

        @NotNull
        public final kotlin.c<?> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-707699587") ? (kotlin.c) iSurgeon.surgeon$dispatch("-707699587", new Object[]{this}) : this.f11096a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-541070202")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-541070202", new Object[]{this, obj})).booleanValue();
            }
            if ((obj instanceof f0) && (obj instanceof f)) {
                return i.a(b(), ((f) obj).b());
            }
            return false;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1171369021") ? ((Integer) iSurgeon.surgeon$dispatch("1171369021", new Object[]{this})).intValue() : b().hashCode();
        }

        @Override // androidx.p002lifecycle.f0
        public final /* synthetic */ void onChanged(Object obj) {
            invoke(obj);
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [com.alibaba.global.payment.sdk.front.BaseFrontListViewModel$pageLoadingEvent$1$2] */
    public BaseFrontListViewModel() {
        C0250e0<e> c0250e0 = new C0250e0<>();
        this.f11079a = c0250e0;
        this.f11081c = new d();
        this.f11082d = Transformations.a(c0250e0, new l<e, List<IAncItemModel>>() { // from class: com.alibaba.global.payment.sdk.front.BaseFrontListViewModel$floorList$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final List<IAncItemModel> invoke(@Nullable e eVar) {
                List<hk.a> listD;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-76832471")) {
                    return (List) iSurgeon.surgeon$dispatch("-76832471", new Object[]{this, eVar});
                }
                return (eVar == null || (listD = eVar.d()) == null) ? EmptyList.INSTANCE : listD;
            }
        });
        EmptyList emptyList = EmptyList.INSTANCE;
        this.f11083e = new C0250e0(emptyList);
        this.f11084f = new C0250e0(emptyList);
        this.f11085g = u0.d(c0250e0, new l<e, LiveData<com.alibaba.arch.lifecycle.b<hk.a>>>() { // from class: com.alibaba.global.payment.sdk.front.BaseFrontListViewModel$asyncCallEvent$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final LiveData<com.alibaba.arch.lifecycle.b<hk.a>> invoke(e eVar) {
                List<hk.a> listC;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-694502650")) {
                    return (LiveData) iSurgeon.surgeon$dispatch("-694502650", new Object[]{this, eVar});
                }
                if (eVar == null || (listC = eVar.c()) == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : listC) {
                    if (obj instanceof com.alibaba.global.payment.sdk.viewmodel.b) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(s.m(arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((com.alibaba.global.payment.sdk.viewmodel.b) ((com.alibaba.global.payment.sdk.viewmodel.a) it.next())).f());
                }
                int size = arrayList2.size();
                if (size == 0) {
                    return null;
                }
                if (size == 1) {
                    return (LiveData) arrayList2.get(0);
                }
                final d0 d0Var = new d0();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    d0Var.n((LiveData) it2.next(), new j(new l<com.alibaba.arch.lifecycle.b<? extends hk.a>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.front.BaseFrontListViewModel$asyncCallEvent$1$invoke$$inlined$mergeEvent$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((com.alibaba.arch.lifecycle.b<? extends hk.a>) obj2);
                            return kotlin.l.a;
                        }

                        public final void invoke(com.alibaba.arch.lifecycle.b<? extends hk.a> bVar) {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "-1380274704")) {
                                iSurgeon2.surgeon$dispatch("-1380274704", new Object[]{this, bVar});
                            } else {
                                d0Var.m(bVar);
                            }
                        }
                    }));
                }
                return d0Var;
            }
        });
        this.f11086h = u0.d(c0250e0, new l<e, LiveData<com.alibaba.arch.lifecycle.b<p.a>>>() { // from class: com.alibaba.global.payment.sdk.front.BaseFrontListViewModel$redirectEvent$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final LiveData<com.alibaba.arch.lifecycle.b<p.a>> invoke(e eVar) {
                List<hk.a> listC;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-67944038")) {
                    return (LiveData) iSurgeon.surgeon$dispatch("-67944038", new Object[]{this, eVar});
                }
                if (eVar == null || (listC = eVar.c()) == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : listC) {
                    if (obj instanceof p) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(s.m(arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((p) ((com.alibaba.global.payment.sdk.viewmodel.a) it.next())).u());
                }
                int size = arrayList2.size();
                if (size == 0) {
                    return null;
                }
                if (size == 1) {
                    return (LiveData) arrayList2.get(0);
                }
                final d0 d0Var = new d0();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    d0Var.n((LiveData) it2.next(), new j(new l<com.alibaba.arch.lifecycle.b<? extends p.a>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.front.BaseFrontListViewModel$redirectEvent$1$invoke$$inlined$mergeEvent$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((com.alibaba.arch.lifecycle.b<? extends p.a>) obj2);
                            return kotlin.l.a;
                        }

                        public final void invoke(com.alibaba.arch.lifecycle.b<? extends p.a> bVar) {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "1495858652")) {
                                iSurgeon2.surgeon$dispatch("1495858652", new Object[]{this, bVar});
                            } else {
                                d0Var.m(bVar);
                            }
                        }
                    }));
                }
                return d0Var;
            }
        });
        this.f11087i = u0.d(c0250e0, new l<e, LiveData<com.alibaba.arch.lifecycle.b<hk.a>>>() { // from class: com.alibaba.global.payment.sdk.front.BaseFrontListViewModel$ocrCardEvent$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final LiveData<com.alibaba.arch.lifecycle.b<hk.a>> invoke(e eVar) {
                List<hk.a> listC;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "451773210")) {
                    return (LiveData) iSurgeon.surgeon$dispatch("451773210", new Object[]{this, eVar});
                }
                if (eVar == null || (listC = eVar.c()) == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : listC) {
                    if (obj instanceof k) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(s.m(arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((k) ((com.alibaba.global.payment.sdk.viewmodel.a) it.next())).x());
                }
                int size = arrayList2.size();
                if (size == 0) {
                    return null;
                }
                if (size == 1) {
                    return (LiveData) arrayList2.get(0);
                }
                final d0 d0Var = new d0();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    d0Var.n((LiveData) it2.next(), new j(new l<com.alibaba.arch.lifecycle.b<? extends hk.a>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.front.BaseFrontListViewModel$ocrCardEvent$1$invoke$$inlined$mergeEvent$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((com.alibaba.arch.lifecycle.b<? extends hk.a>) obj2);
                            return kotlin.l.a;
                        }

                        public final void invoke(com.alibaba.arch.lifecycle.b<? extends hk.a> bVar) {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "591031388")) {
                                iSurgeon2.surgeon$dispatch("591031388", new Object[]{this, bVar});
                            } else {
                                d0Var.m(bVar);
                            }
                        }
                    }));
                }
                return d0Var;
            }
        });
        final d0<com.alibaba.arch.lifecycle.b<Boolean>> d0Var = new d0<>();
        d0Var.n(u0.d(c0250e0, new l<e, LiveData<com.alibaba.arch.lifecycle.b<Boolean>>>() { // from class: com.alibaba.global.payment.sdk.front.BaseFrontListViewModel$pageLoadingEvent$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final LiveData<com.alibaba.arch.lifecycle.b<Boolean>> invoke(e eVar) {
                List<hk.a> listC;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-353839924")) {
                    return (LiveData) iSurgeon.surgeon$dispatch("-353839924", new Object[]{this, eVar});
                }
                if (eVar == null || (listC = eVar.c()) == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : listC) {
                    if (obj instanceof m) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(s.m(arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((m) ((com.alibaba.global.payment.sdk.viewmodel.a) it.next())).n0());
                }
                int size = arrayList2.size();
                if (size == 0) {
                    return null;
                }
                if (size == 1) {
                    return (LiveData) arrayList2.get(0);
                }
                final d0 d0Var2 = new d0();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    d0Var2.n((LiveData) it2.next(), new j(new l<com.alibaba.arch.lifecycle.b<? extends Boolean>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.front.BaseFrontListViewModel$pageLoadingEvent$1$1$invoke$$inlined$mergeEvent$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((com.alibaba.arch.lifecycle.b<? extends Boolean>) obj2);
                            return kotlin.l.a;
                        }

                        public final void invoke(com.alibaba.arch.lifecycle.b<? extends Boolean> bVar) {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "1544067818")) {
                                iSurgeon2.surgeon$dispatch("1544067818", new Object[]{this, bVar});
                            } else {
                                d0Var2.m(bVar);
                            }
                        }
                    }));
                }
                return d0Var2;
            }
        }), new a(new l<com.alibaba.arch.lifecycle.b<? extends Boolean>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.front.BaseFrontListViewModel$pageLoadingEvent$1$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((com.alibaba.arch.lifecycle.b<Boolean>) obj);
                return kotlin.l.a;
            }

            public final void invoke(com.alibaba.arch.lifecycle.b<Boolean> bVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-423035603")) {
                    iSurgeon.surgeon$dispatch("-423035603", new Object[]{this, bVar});
                } else {
                    d0Var.m(bVar);
                }
            }
        }));
        this.f11088j = d0Var;
        this.f11089k = u0.d(c0250e0, new l<e, LiveData<com.alibaba.arch.lifecycle.b<String>>>() { // from class: com.alibaba.global.payment.sdk.front.BaseFrontListViewModel$toastEvent$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final LiveData<com.alibaba.arch.lifecycle.b<String>> invoke(e eVar) {
                List<hk.a> listC;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "54106291")) {
                    return (LiveData) iSurgeon.surgeon$dispatch("54106291", new Object[]{this, eVar});
                }
                if (eVar == null || (listC = eVar.c()) == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : listC) {
                    if (obj instanceof w) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(s.m(arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((w) ((com.alibaba.global.payment.sdk.viewmodel.a) it.next())).l());
                }
                int size = arrayList2.size();
                if (size == 0) {
                    return null;
                }
                if (size == 1) {
                    return (LiveData) arrayList2.get(0);
                }
                final d0 d0Var2 = new d0();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    d0Var2.n((LiveData) it2.next(), new j(new l<com.alibaba.arch.lifecycle.b<? extends String>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.front.BaseFrontListViewModel$toastEvent$1$invoke$$inlined$mergeEvent$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((com.alibaba.arch.lifecycle.b<? extends String>) obj2);
                            return kotlin.l.a;
                        }

                        public final void invoke(com.alibaba.arch.lifecycle.b<? extends String> bVar) {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "1516138211")) {
                                iSurgeon2.surgeon$dispatch("1516138211", new Object[]{this, bVar});
                            } else {
                                d0Var2.m(bVar);
                            }
                        }
                    }));
                }
                return d0Var2;
            }
        });
        this.f11090l = new C0250e0();
        this.f11091m = new C0250e0<>();
        this.f11092n = new C0250e0<>();
        this.f11093o = new C0250e0<>();
        this.f11094p = new C0250e0<>();
        new C0250e0();
        this.f11095q = new C0250e0<>();
    }

    public final void A(@Nullable com.aliexpress.anc.core.container.l.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1709206623")) {
            iSurgeon.surgeon$dispatch("1709206623", new Object[]{this, aVar});
        }
    }

    @NotNull
    public final LiveData<List<IAncItemModel>> H() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-915188505") ? (LiveData) iSurgeon.surgeon$dispatch("-915188505", new Object[]{this}) : this.f11084f;
    }

    @NotNull
    public LiveData<List<IAncItemModel>> L() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "722327397") ? (LiveData) iSurgeon.surgeon$dispatch("722327397", new Object[]{this}) : this.f11082d;
    }

    public final void N0(@NotNull List list, @NotNull BaseFrontListViewModel$submitBeforeValidateResult$1.AnonymousClass1 anonymousClass1, @NotNull l lVar) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "520404756")) {
            iSurgeon.surgeon$dispatch("520404756", new Object[]{this, list, anonymousClass1, lVar});
            return;
        }
        i.f(list, "sourceList");
        i.f(lVar, "errorAction");
        try {
            BasePageViewModel.f11180a.a(list.iterator(), new LinkedHashMap(), anonymousClass1, lVar);
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(g.a(th2));
        }
        if (Result.exceptionOrNull-impl(obj) != null) {
            lVar.invoke((Object) null);
        }
    }

    @NotNull
    public final LiveData<com.alibaba.arch.lifecycle.b<hk.a>> O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-806392293") ? (LiveData) iSurgeon.surgeon$dispatch("-806392293", new Object[]{this}) : this.f11085g;
    }

    @Nullable
    public final Map<String, Object> P0(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "915421458") ? (Map) iSurgeon.surgeon$dispatch("915421458", new Object[]{this, str}) : this.f11081c.b(str);
    }

    @Nullable
    public final com.alibaba.global.payment.sdk.front.repo.b S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "234751742") ? (com.alibaba.global.payment.sdk.front.repo.b) iSurgeon.surgeon$dispatch("234751742", new Object[]{this}) : this.f11080b;
    }

    @NotNull
    public final d T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-835764343") ? (d) iSurgeon.surgeon$dispatch("-835764343", new Object[]{this}) : this.f11081c;
    }

    @NotNull
    public final d0<com.alibaba.arch.lifecycle.b<Boolean>> U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1264633573") ? (d0) iSurgeon.surgeon$dispatch("-1264633573", new Object[]{this}) : this.f11088j;
    }

    @Nullable
    public final com.alibaba.global.payment.sdk.front.repo.b V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "121294491") ? (com.alibaba.global.payment.sdk.front.repo.b) iSurgeon.surgeon$dispatch("121294491", new Object[]{this}) : this.f11080b;
    }

    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<String>> W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "568484060") ? (C0250e0) iSurgeon.surgeon$dispatch("568484060", new Object[]{this}) : this.f11089k;
    }

    @NotNull
    public final C0250e0<e> X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2001322585") ? (C0250e0) iSurgeon.surgeon$dispatch("-2001322585", new Object[]{this}) : this.f11079a;
    }

    @Nullable
    public final e Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1020810665") ? (e) iSurgeon.surgeon$dispatch("1020810665", new Object[]{this}) : this.f11079a.d();
    }

    public final void Z0(@NotNull String str, @NotNull Map<String, ?> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-218454737")) {
            iSurgeon.surgeon$dispatch("-218454737", new Object[]{this, str, map});
        } else {
            i.f(map, AHEScrollableLayout.MSG_PROPERTY_data);
            this.f11081c.b(str).putAll(map);
        }
    }

    public final void a1(@NotNull com.alibaba.global.payment.sdk.front.repo.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-366849391")) {
            iSurgeon.surgeon$dispatch("-366849391", new Object[]{this, bVar});
        } else {
            this.f11080b = bVar;
        }
    }

    public final LiveData b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-935637852") ? (C0250e0) iSurgeon.surgeon$dispatch("-935637852", new Object[]{this}) : this.f11092n;
    }

    public final void b1(@NotNull Context context, @NotNull final b0 b0Var, @NotNull final AECardFormPaymentEngine.validateBefore.1 r15, @NotNull final AECardFormPaymentEngine.validateBefore.2 r16) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-131391303")) {
            iSurgeon.surgeon$dispatch("-131391303", new Object[]{this, context, b0Var, r15, r16});
            return;
        }
        e eVarY0 = Y0();
        if (eVarY0 == null) {
            r16.invoke((Object) null);
            return;
        }
        final ArrayList arrayList = new ArrayList();
        arrayList.addAll(eVarY0.d());
        List<hk.a> listE = eVarY0.e();
        if (listE != null) {
            arrayList.addAll(listE);
        }
        kv1.a<kotlin.l> aVar = new kv1.a<kotlin.l>() { // from class: com.alibaba.global.payment.sdk.front.BaseFrontListViewModel$submitBeforeValidateResult$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m211invoke();
                return kotlin.l.a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v1, types: [com.alibaba.global.payment.sdk.front.BaseFrontListViewModel$submitBeforeValidateResult$1$1] */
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
            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m211invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "682954252")) {
                    iSurgeon2.surgeon$dispatch("682954252", new Object[]{this});
                    return;
                }
                final BaseFrontListViewModel baseFrontListViewModel = this.this$0;
                List<hk.a> list = arrayList;
                final hk.a aVar2 = b0Var;
                final kv1.p<String, String, kotlin.l> pVar = r15;
                baseFrontListViewModel.N0(list, new l<Map<String, ? extends Object>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.front.BaseFrontListViewModel$submitBeforeValidateResult$1.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((Map<String, ? extends Object>) obj2);
                        return kotlin.l.a;
                    }

                    public final void invoke(@NotNull Map<String, ? extends Object> map) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-340305338")) {
                            iSurgeon3.surgeon$dispatch("-340305338", new Object[]{this, map});
                            return;
                        }
                        i.f(map, "collectData");
                        JSONObject fields = aVar2.getData().getFields();
                        String string = fields != null ? fields.getString("methodCode") : null;
                        if (string != null) {
                            baseFrontListViewModel.Z0(string, map);
                        }
                        aVar2.getData().record();
                        IDMComponent data = aVar2.getData();
                        Boolean bool = Boolean.TRUE;
                        data.writeFields("isSubmit", bool);
                        aVar2.getData().writeFields("submitted", bool);
                        com.alibaba.global.payment.sdk.front.repo.b bVarV0 = baseFrontListViewModel.V0();
                        String strG = bVarV0 != null ? bVarV0.g(aVar2) : null;
                        aVar2.getData().rollBack();
                        pVar.invoke(strG, string);
                    }
                }, r16);
            }
        };
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1910466443")) {
            iSurgeon2.surgeon$dispatch("-1910466443", new Object[]{this, arrayList, aVar, r16});
            return;
        }
        try {
            BasePageViewModel.f11180a.b(arrayList.iterator(), aVar, r16);
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(g.a(th2));
        }
        if (Result.exceptionOrNull-impl(obj) != null) {
            r16.invoke((Object) null);
        }
    }

    public final LiveData c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1843966517") ? (C0250e0) iSurgeon.surgeon$dispatch("-1843966517", new Object[]{this}) : this.f11093o;
    }

    public final void f0(@Nullable Context context, @Nullable Map<String, ? extends Object> map) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1878161888")) {
            iSurgeon.surgeon$dispatch("1878161888", new Object[]{this, context, map});
            return;
        }
        e eVarY0 = Y0();
        List<hk.a> listF = eVarY0 != null ? eVarY0.f() : null;
        if (listF == null || !(!listF.isEmpty())) {
            return;
        }
        for (lt.d dVar : listF) {
            Map<String, ? extends Object> mapE = (map == null || (obj = map.get("collectParams")) == null || !(obj instanceof Map)) ? i0.e() : (Map) obj;
            if ((dVar instanceof hk.b) && (context instanceof FragmentActivity)) {
                ((hk.b) dVar).f0(context, mapE);
            }
        }
    }

    public final LiveData g0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-416449394") ? (C0250e0) iSurgeon.surgeon$dispatch("-416449394", new Object[]{this}) : this.f11094p;
    }

    @NotNull
    public final LiveData<h> getState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-301366850") ? (LiveData) iSurgeon.surgeon$dispatch("-301366850", new Object[]{this}) : this.f11090l;
    }

    public final LiveData h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1499264236") ? (C0250e0) iSurgeon.surgeon$dispatch("-1499264236", new Object[]{this}) : this.f11091m;
    }

    public final LiveData i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2065157244") ? (C0250e0) iSurgeon.surgeon$dispatch("2065157244", new Object[]{this}) : this.f11095q;
    }

    public final void l0(@Nullable ANCContainerView.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1210891335")) {
            iSurgeon.surgeon$dispatch("1210891335", new Object[]{this, iVar});
        }
    }

    @NotNull
    public final LiveData<List<IAncItemModel>> n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1596740625") ? (LiveData) iSurgeon.surgeon$dispatch("1596740625", new Object[]{this}) : this.f11083e;
    }

    @NotNull
    public final LiveData<com.alibaba.arch.lifecycle.b<p.a>> u() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1503005039") ? (LiveData) iSurgeon.surgeon$dispatch("-1503005039", new Object[]{this}) : this.f11086h;
    }

    @NotNull
    public final LiveData<com.alibaba.arch.lifecycle.b<hk.a>> x() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1308853265") ? (LiveData) iSurgeon.surgeon$dispatch("-1308853265", new Object[]{this}) : this.f11087i;
    }
}
