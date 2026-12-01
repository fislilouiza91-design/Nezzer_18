package com.alibaba.global.payment.sdk.viewmodel.base.page2;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.p002lifecycle.C0250e0;
import androidx.p002lifecycle.LiveData;
import androidx.p002lifecycle.d0;
import androidx.p002lifecycle.f0;
import androidx.p002lifecycle.u0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.sdk.model.e;
import com.alibaba.global.payment.sdk.pojo.VMValidateResult;
import com.alibaba.global.payment.sdk.repo.PaymentRepository;
import com.alibaba.global.payment.sdk.util.Transformations;
import com.alibaba.global.payment.sdk.viewmodel.a0;
import com.alibaba.global.payment.sdk.viewmodel.base.page.BasePageViewModel;
import com.alibaba.global.payment.sdk.viewmodel.d;
import com.alibaba.global.payment.sdk.viewmodel.g;
import com.alibaba.global.payment.sdk.viewmodel.h;
import com.alibaba.global.payment.sdk.viewmodel.j;
import com.alibaba.global.payment.sdk.viewmodel.k;
import com.alibaba.global.payment.sdk.viewmodel.m;
import com.alibaba.global.payment.sdk.viewmodel.n;
import com.alibaba.global.payment.sdk.viewmodel.o;
import com.alibaba.global.payment.sdk.viewmodel.p;
import com.alibaba.global.payment.sdk.viewmodel.q;
import com.alibaba.global.payment.sdk.viewmodel.r;
import com.alibaba.global.payment.sdk.viewmodel.t;
import com.alibaba.global.payment.sdk.viewmodel.u;
import com.alibaba.global.payment.sdk.viewmodel.v;
import com.alibaba.global.payment.sdk.viewmodel.w;
import com.alibaba.global.payment.sdk.viewmodel.x;
import com.alibaba.global.payment.sdk.viewmodel.y;
import com.alibaba.global.payment.sdk.viewmodel.z;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.c;
import kotlin.collections.i0;
import kotlin.collections.s;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nPaymentPageViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentPageViewModel.kt\ncom/alibaba/global/payment/sdk/viewmodel/base/page2/PaymentPageViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,357:1\n1855#2,2:358\n819#2:360\n847#2,2:361\n1855#2,2:363\n1855#2,2:365\n1855#2,2:367\n*S KotlinDebug\n*F\n+ 1 PaymentPageViewModel.kt\ncom/alibaba/global/payment/sdk/viewmodel/base/page2/PaymentPageViewModel\n*L\n301#1:358,2\n311#1:360\n311#1:361,2\n312#1:363,2\n322#1:365,2\n346#1:367,2\n*E\n"})
public class PaymentPageViewModel extends com.alibaba.global.payment.sdk.viewmodel.base.page2.a<Map<String, ? extends String>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a Y = new a();

    @NotNull
    public final LiveData<String> A;

    @NotNull
    public final d0 B;

    @NotNull
    public final d0 C;

    @NotNull
    public final d0 D;

    @NotNull
    public final d0 E;

    @NotNull
    public final d0 F;

    @NotNull
    public final d0 G;

    @NotNull
    public final d0 H;

    @NotNull
    public final d0 I;

    @NotNull
    public final d0 J;

    @NotNull
    public final d0 K;

    @NotNull
    public final d0 L;

    @NotNull
    public final d0 M;

    @NotNull
    public final d0 N;

    @NotNull
    public final d0 O;

    @NotNull
    public final d0 P;

    @NotNull
    public final d0 Q;

    @NotNull
    public final d0<com.alibaba.arch.lifecycle.b<Boolean>> R;

    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<String>> S;

    @NotNull
    public final d0 T;

    @NotNull
    public final d0 V;

    @NotNull
    public final d0 W;

    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<l<Map<String, ? extends Object>, kotlin.l>>> X;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NotNull
    public final C0250e0<Map<String, String>> f11181w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NotNull
    public final PaymentRepository f11182x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f11183y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final boolean f11184z;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1326587661") ? (String) iSurgeon.surgeon$dispatch("1326587661", new Object[]{this}) : "PaymentPageViewModel";
        }
    }

    public static final /* synthetic */ class b implements f0, f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PaymentPageViewModel$pageLoadingEvent$1$2 f11185a;

        public b(PaymentPageViewModel$pageLoadingEvent$1$2 paymentPageViewModel$pageLoadingEvent$1$2) {
            this.f11185a = paymentPageViewModel$pageLoadingEvent$1$2;
        }

        @NotNull
        public final c<?> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1513350201") ? (c) iSurgeon.surgeon$dispatch("-1513350201", new Object[]{this}) : this.f11185a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "96720764")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("96720764", new Object[]{this, obj})).booleanValue();
            }
            if ((obj instanceof f0) && (obj instanceof f)) {
                return i.a(b(), ((f) obj).b());
            }
            return false;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1216758579") ? ((Integer) iSurgeon.surgeon$dispatch("1216758579", new Object[]{this})).intValue() : b().hashCode();
        }

        @Override // androidx.p002lifecycle.f0
        public final /* synthetic */ void onChanged(Object obj) {
            invoke(obj);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$pageLoadingEvent$1$2] */
    public PaymentPageViewModel(@NotNull C0250e0<Map<String, String>> c0250e0, @NotNull final PaymentRepository paymentRepository) {
        super(c0250e0, u0.d(c0250e0, new l<Map<String, String>, LiveData<com.alibaba.arch.i<e>>>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            @Nullable
            public final LiveData<com.alibaba.arch.i<e>> invoke(Map<String, String> map) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "340581211")) {
                    return (LiveData) iSurgeon.surgeon$dispatch("340581211", new Object[]{this, map});
                }
                PaymentRepository paymentRepository2 = paymentRepository;
                i.e(map, "it");
                return paymentRepository2.d(map);
            }
        }));
        this.f11181w = c0250e0;
        this.f11182x = paymentRepository;
        this.f11183y = true;
        this.f11184z = a9.f.b("ae_payment_config", "android_add_issubmit", "true", "true");
        this.A = Transformations.a(X0(), new l<IDMComponent, String>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$title$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            @Nullable
            public final String invoke(@Nullable IDMComponent iDMComponent) {
                JSONObject fields;
                JSONObject fields2;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-216569646")) {
                    return (String) iSurgeon.surgeon$dispatch("-216569646", new Object[]{this, iDMComponent});
                }
                this.this$0.D1(i.a((iDMComponent == null || (fields2 = iDMComponent.getFields()) == null) ? null : fields2.getString("newInteraction"), "true"));
                if (iDMComponent == null || (fields = iDMComponent.getFields()) == null) {
                    return null;
                }
                return fields.getString("title");
            }
        });
        this.B = u0.d(P0(), new l<List<hk.a>, LiveData<com.alibaba.arch.lifecycle.b<hk.a>>>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$selectEvent$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final LiveData<com.alibaba.arch.lifecycle.b<hk.a>> invoke(@Nullable List<hk.a> list) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1939116959")) {
                    return (LiveData) iSurgeon.surgeon$dispatch("-1939116959", new Object[]{this, list});
                }
                if (list == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof t) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(s.m(arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((t) ((com.alibaba.global.payment.sdk.viewmodel.a) it.next())).B0());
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
                    d0Var.n((LiveData) it2.next(), new j(new l<com.alibaba.arch.lifecycle.b<? extends hk.a>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$selectEvent$1$invoke$$inlined$mergeEvent$1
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
                            if (InstrumentAPI.support(iSurgeon2, "104651846")) {
                                iSurgeon2.surgeon$dispatch("104651846", new Object[]{this, bVar});
                            } else {
                                d0Var.m(bVar);
                            }
                        }
                    }));
                }
                return d0Var;
            }
        });
        this.C = u0.d(P0(), new l<List<hk.a>, LiveData<com.alibaba.arch.lifecycle.b<hk.a>>>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$submitEvent$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final LiveData<com.alibaba.arch.lifecycle.b<hk.a>> invoke(@Nullable List<hk.a> list) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-2031505795")) {
                    return (LiveData) iSurgeon.surgeon$dispatch("-2031505795", new Object[]{this, list});
                }
                if (list == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof v) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(s.m(arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((v) ((com.alibaba.global.payment.sdk.viewmodel.a) it.next())).g());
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
                    d0Var.n((LiveData) it2.next(), new j(new l<com.alibaba.arch.lifecycle.b<? extends hk.a>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$submitEvent$1$invoke$$inlined$mergeEvent$1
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
                            if (InstrumentAPI.support(iSurgeon2, "1576455338")) {
                                iSurgeon2.surgeon$dispatch("1576455338", new Object[]{this, bVar});
                            } else {
                                d0Var.m(bVar);
                            }
                        }
                    }));
                }
                return d0Var;
            }
        });
        this.D = u0.d(P0(), new l<List<hk.a>, LiveData<com.alibaba.arch.lifecycle.b<hk.a>>>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$refreshEvent$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final LiveData<com.alibaba.arch.lifecycle.b<hk.a>> invoke(@Nullable List<hk.a> list) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-632809182")) {
                    return (LiveData) iSurgeon.surgeon$dispatch("-632809182", new Object[]{this, list});
                }
                if (list == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof q) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(s.m(arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((q) ((com.alibaba.global.payment.sdk.viewmodel.a) it.next())).T());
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
                    d0Var.n((LiveData) it2.next(), new j(new l<com.alibaba.arch.lifecycle.b<? extends hk.a>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$refreshEvent$1$invoke$$inlined$mergeEvent$1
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
                            if (InstrumentAPI.support(iSurgeon2, "803950053")) {
                                iSurgeon2.surgeon$dispatch("803950053", new Object[]{this, bVar});
                            } else {
                                d0Var.m(bVar);
                            }
                        }
                    }));
                }
                return d0Var;
            }
        });
        this.E = u0.d(P0(), new l<List<hk.a>, LiveData<com.alibaba.arch.lifecycle.b<hk.a>>>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$asyncCallEvent$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final LiveData<com.alibaba.arch.lifecycle.b<hk.a>> invoke(@Nullable List<hk.a> list) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-528023359")) {
                    return (LiveData) iSurgeon.surgeon$dispatch("-528023359", new Object[]{this, list});
                }
                if (list == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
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
                    d0Var.n((LiveData) it2.next(), new j(new l<com.alibaba.arch.lifecycle.b<? extends hk.a>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$asyncCallEvent$1$invoke$$inlined$mergeEvent$1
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
                            if (InstrumentAPI.support(iSurgeon2, "987835366")) {
                                iSurgeon2.surgeon$dispatch("987835366", new Object[]{this, bVar});
                            } else {
                                d0Var.m(bVar);
                            }
                        }
                    }));
                }
                return d0Var;
            }
        });
        this.F = u0.d(P0(), new l<List<hk.a>, LiveData<com.alibaba.arch.lifecycle.b<y<hk.a>>>>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$asyncCallExtendEvent$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final LiveData<com.alibaba.arch.lifecycle.b<y<hk.a>>> invoke(@Nullable List<hk.a> list) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "850569787")) {
                    return (LiveData) iSurgeon.surgeon$dispatch("850569787", new Object[]{this, list});
                }
                if (list == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof x) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(s.m(arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((x) ((com.alibaba.global.payment.sdk.viewmodel.a) it.next())).w());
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
                    d0Var.n((LiveData) it2.next(), new j(new l<com.alibaba.arch.lifecycle.b<? extends y<hk.a>>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$asyncCallExtendEvent$1$invoke$$inlined$mergeEvent$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((com.alibaba.arch.lifecycle.b<? extends y<hk.a>>) obj2);
                            return kotlin.l.a;
                        }

                        public final void invoke(com.alibaba.arch.lifecycle.b<? extends y<hk.a>> bVar) {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "-461698004")) {
                                iSurgeon2.surgeon$dispatch("-461698004", new Object[]{this, bVar});
                            } else {
                                d0Var.m(bVar);
                            }
                        }
                    }));
                }
                return d0Var;
            }
        });
        this.G = u0.d(P0(), new l<List<hk.a>, LiveData<com.alibaba.arch.lifecycle.b<hk.a>>>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$subPageCallEvent$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final LiveData<com.alibaba.arch.lifecycle.b<hk.a>> invoke(@Nullable List<hk.a> list) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1193951692")) {
                    return (LiveData) iSurgeon.surgeon$dispatch("-1193951692", new Object[]{this, list});
                }
                if (list == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof u) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(s.m(arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((u) ((com.alibaba.global.payment.sdk.viewmodel.a) it.next())).c0());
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
                    d0Var.n((LiveData) it2.next(), new j(new l<com.alibaba.arch.lifecycle.b<? extends hk.a>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$subPageCallEvent$1$invoke$$inlined$mergeEvent$1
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
                            if (InstrumentAPI.support(iSurgeon2, "1019911059")) {
                                iSurgeon2.surgeon$dispatch("1019911059", new Object[]{this, bVar});
                            } else {
                                d0Var.m(bVar);
                            }
                        }
                    }));
                }
                return d0Var;
            }
        });
        this.H = u0.d(P0(), new l<List<hk.a>, LiveData<com.alibaba.arch.lifecycle.b<hk.a>>>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$editEvent$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final LiveData<com.alibaba.arch.lifecycle.b<hk.a>> invoke(@Nullable List<hk.a> list) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1973398703")) {
                    return (LiveData) iSurgeon.surgeon$dispatch("1973398703", new Object[]{this, list});
                }
                if (list == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof com.alibaba.global.payment.sdk.viewmodel.i) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(s.m(arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((com.alibaba.global.payment.sdk.viewmodel.i) ((com.alibaba.global.payment.sdk.viewmodel.a) it.next())).t());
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
                    d0Var.n((LiveData) it2.next(), new j(new l<com.alibaba.arch.lifecycle.b<? extends hk.a>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$editEvent$1$invoke$$inlined$mergeEvent$1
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
                            if (InstrumentAPI.support(iSurgeon2, "292547896")) {
                                iSurgeon2.surgeon$dispatch("292547896", new Object[]{this, bVar});
                            } else {
                                d0Var.m(bVar);
                            }
                        }
                    }));
                }
                return d0Var;
            }
        });
        this.I = u0.d(P0(), new l<List<hk.a>, LiveData<com.alibaba.arch.lifecycle.b<String>>>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$saveEvent$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final LiveData<com.alibaba.arch.lifecycle.b<String>> invoke(@Nullable List<hk.a> list) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-2139150110")) {
                    return (LiveData) iSurgeon.surgeon$dispatch("-2139150110", new Object[]{this, list});
                }
                if (list == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof com.alibaba.global.payment.sdk.viewmodel.s) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(s.m(arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((com.alibaba.global.payment.sdk.viewmodel.s) ((com.alibaba.global.payment.sdk.viewmodel.a) it.next())).q());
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
                    d0Var.n((LiveData) it2.next(), new j(new l<com.alibaba.arch.lifecycle.b<? extends String>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$saveEvent$1$invoke$$inlined$mergeEvent$1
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
                            if (InstrumentAPI.support(iSurgeon2, "222602789")) {
                                iSurgeon2.surgeon$dispatch("222602789", new Object[]{this, bVar});
                            } else {
                                d0Var.m(bVar);
                            }
                        }
                    }));
                }
                return d0Var;
            }
        });
        u0.d(P0(), new l<List<hk.a>, LiveData<com.alibaba.arch.lifecycle.b<String>>>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$popEvent$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final LiveData<com.alibaba.arch.lifecycle.b<String>> invoke(@Nullable List<hk.a> list) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "687986328")) {
                    return (LiveData) iSurgeon.surgeon$dispatch("687986328", new Object[]{this, list});
                }
                if (list == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof n) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(s.m(arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((n) ((com.alibaba.global.payment.sdk.viewmodel.a) it.next())).m0());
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
                    d0Var.n((LiveData) it2.next(), new j(new l<com.alibaba.arch.lifecycle.b<? extends String>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$popEvent$1$invoke$$inlined$mergeEvent$1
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
                            if (InstrumentAPI.support(iSurgeon2, "1282359471")) {
                                iSurgeon2.surgeon$dispatch("1282359471", new Object[]{this, bVar});
                            } else {
                                d0Var.m(bVar);
                            }
                        }
                    }));
                }
                return d0Var;
            }
        });
        this.J = u0.d(P0(), new l<List<hk.a>, LiveData<com.alibaba.arch.lifecycle.b<a0>>>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$reloadEvent$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final LiveData<com.alibaba.arch.lifecycle.b<a0>> invoke(@Nullable List<hk.a> list) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1010969538")) {
                    return (LiveData) iSurgeon.surgeon$dispatch("-1010969538", new Object[]{this, list});
                }
                if (list == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof r) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(s.m(arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((r) ((com.alibaba.global.payment.sdk.viewmodel.a) it.next())).a());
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
                    d0Var.n((LiveData) it2.next(), new j(new l<com.alibaba.arch.lifecycle.b<? extends a0>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$reloadEvent$1$invoke$$inlined$mergeEvent$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((com.alibaba.arch.lifecycle.b<? extends a0>) obj2);
                            return kotlin.l.a;
                        }

                        public final void invoke(com.alibaba.arch.lifecycle.b<? extends a0> bVar) {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "765535561")) {
                                iSurgeon2.surgeon$dispatch("765535561", new Object[]{this, bVar});
                            } else {
                                d0Var.m(bVar);
                            }
                        }
                    }));
                }
                return d0Var;
            }
        });
        this.K = u0.d(P0(), new l<List<hk.a>, LiveData<com.alibaba.arch.lifecycle.b<z>>>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$processDataEvent$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final LiveData<com.alibaba.arch.lifecycle.b<z>> invoke(@Nullable List<hk.a> list) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1547632640")) {
                    return (LiveData) iSurgeon.surgeon$dispatch("-1547632640", new Object[]{this, list});
                }
                if (list == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof o) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(s.m(arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((o) ((com.alibaba.global.payment.sdk.viewmodel.a) it.next())).w0());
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
                    d0Var.n((LiveData) it2.next(), new j(new l<com.alibaba.arch.lifecycle.b<? extends z>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$processDataEvent$1$invoke$$inlined$mergeEvent$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((com.alibaba.arch.lifecycle.b<? extends z>) obj2);
                            return kotlin.l.a;
                        }

                        public final void invoke(com.alibaba.arch.lifecycle.b<? extends z> bVar) {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "-2006675897")) {
                                iSurgeon2.surgeon$dispatch("-2006675897", new Object[]{this, bVar});
                            } else {
                                d0Var.m(bVar);
                            }
                        }
                    }));
                }
                return d0Var;
            }
        });
        this.L = u0.d(P0(), new l<List<hk.a>, LiveData<com.alibaba.arch.lifecycle.b<String>>>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$downloadEvent$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final LiveData<com.alibaba.arch.lifecycle.b<String>> invoke(@Nullable List<hk.a> list) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1863354579")) {
                    return (LiveData) iSurgeon.surgeon$dispatch("-1863354579", new Object[]{this, list});
                }
                if (list == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof h) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(s.m(arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((h) ((com.alibaba.global.payment.sdk.viewmodel.a) it.next())).p0());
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
                    d0Var.n((LiveData) it2.next(), new j(new l<com.alibaba.arch.lifecycle.b<? extends String>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$downloadEvent$1$invoke$$inlined$mergeEvent$1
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
                            if (InstrumentAPI.support(iSurgeon2, "-225483270")) {
                                iSurgeon2.surgeon$dispatch("-225483270", new Object[]{this, bVar});
                            } else {
                                d0Var.m(bVar);
                            }
                        }
                    }));
                }
                return d0Var;
            }
        });
        this.M = u0.d(P0(), new l<List<hk.a>, LiveData<com.alibaba.arch.lifecycle.b<p.a>>>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$redirectEvent$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final LiveData<com.alibaba.arch.lifecycle.b<p.a>> invoke(@Nullable List<hk.a> list) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "40946561")) {
                    return (LiveData) iSurgeon.surgeon$dispatch("40946561", new Object[]{this, list});
                }
                if (list == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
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
                    d0Var.n((LiveData) it2.next(), new j(new l<com.alibaba.arch.lifecycle.b<? extends p.a>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$redirectEvent$1$invoke$$inlined$mergeEvent$1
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
                            if (InstrumentAPI.support(iSurgeon2, "48228646")) {
                                iSurgeon2.surgeon$dispatch("48228646", new Object[]{this, bVar});
                            } else {
                                d0Var.m(bVar);
                            }
                        }
                    }));
                }
                return d0Var;
            }
        });
        this.N = u0.d(P0(), new l<List<hk.a>, LiveData<com.alibaba.arch.lifecycle.b<String>>>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$collapseEvent$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final LiveData<com.alibaba.arch.lifecycle.b<String>> invoke(@Nullable List<hk.a> list) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "2078846866")) {
                    return (LiveData) iSurgeon.surgeon$dispatch("2078846866", new Object[]{this, list});
                }
                if (list == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof d) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(s.m(arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((d) ((com.alibaba.global.payment.sdk.viewmodel.a) it.next())).r0());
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
                    d0Var.n((LiveData) it2.next(), new j(new l<com.alibaba.arch.lifecycle.b<? extends String>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$collapseEvent$1$invoke$$inlined$mergeEvent$1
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
                            if (InstrumentAPI.support(iSurgeon2, "347390325")) {
                                iSurgeon2.surgeon$dispatch("347390325", new Object[]{this, bVar});
                            } else {
                                d0Var.m(bVar);
                            }
                        }
                    }));
                }
                return d0Var;
            }
        });
        this.O = u0.d(P0(), new l<List<hk.a>, LiveData<com.alibaba.arch.lifecycle.b<String>>>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$pageInteractionEvent$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final LiveData<com.alibaba.arch.lifecycle.b<String>> invoke(@Nullable List<hk.a> list) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-126774454")) {
                    return (LiveData) iSurgeon.surgeon$dispatch("-126774454", new Object[]{this, list});
                }
                if (list == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof com.alibaba.global.payment.sdk.viewmodel.l) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(s.m(arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((com.alibaba.global.payment.sdk.viewmodel.l) ((com.alibaba.global.payment.sdk.viewmodel.a) it.next())).J0());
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
                    d0Var.n((LiveData) it2.next(), new j(new l<com.alibaba.arch.lifecycle.b<? extends String>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$pageInteractionEvent$1$invoke$$inlined$mergeEvent$1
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
                            if (InstrumentAPI.support(iSurgeon2, "-124448067")) {
                                iSurgeon2.surgeon$dispatch("-124448067", new Object[]{this, bVar});
                            } else {
                                d0Var.m(bVar);
                            }
                        }
                    }));
                }
                return d0Var;
            }
        });
        this.P = u0.d(P0(), new l<List<hk.a>, LiveData<com.alibaba.arch.lifecycle.b<hk.a>>>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$countryPickerEvent$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final LiveData<com.alibaba.arch.lifecycle.b<hk.a>> invoke(@Nullable List<hk.a> list) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-176340085")) {
                    return (LiveData) iSurgeon.surgeon$dispatch("-176340085", new Object[]{this, list});
                }
                if (list == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof com.alibaba.global.payment.sdk.viewmodel.e) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(s.m(arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((com.alibaba.global.payment.sdk.viewmodel.e) ((com.alibaba.global.payment.sdk.viewmodel.a) it.next())).C0());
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
                    d0Var.n((LiveData) it2.next(), new j(new l<com.alibaba.arch.lifecycle.b<? extends hk.a>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$countryPickerEvent$1$invoke$$inlined$mergeEvent$1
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
                            if (InstrumentAPI.support(iSurgeon2, "623038684")) {
                                iSurgeon2.surgeon$dispatch("623038684", new Object[]{this, bVar});
                            } else {
                                d0Var.m(bVar);
                            }
                        }
                    }));
                }
                return d0Var;
            }
        });
        this.Q = u0.d(P0(), new l<List<hk.a>, LiveData<com.alibaba.arch.lifecycle.b<hk.a>>>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$ocrCardEvent$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final LiveData<com.alibaba.arch.lifecycle.b<hk.a>> invoke(@Nullable List<hk.a> list) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "405949525")) {
                    return (LiveData) iSurgeon.surgeon$dispatch("405949525", new Object[]{this, list});
                }
                if (list == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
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
                    d0Var.n((LiveData) it2.next(), new j(new l<com.alibaba.arch.lifecycle.b<? extends hk.a>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$ocrCardEvent$1$invoke$$inlined$mergeEvent$1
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
                            if (InstrumentAPI.support(iSurgeon2, "682880978")) {
                                iSurgeon2.surgeon$dispatch("682880978", new Object[]{this, bVar});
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
        d0Var.n(u0.d(P0(), new l<List<hk.a>, LiveData<com.alibaba.arch.lifecycle.b<Boolean>>>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$pageLoadingEvent$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final LiveData<com.alibaba.arch.lifecycle.b<Boolean>> invoke(@Nullable List<hk.a> list) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-834134777")) {
                    return (LiveData) iSurgeon.surgeon$dispatch("-834134777", new Object[]{this, list});
                }
                if (list == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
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
                    d0Var2.n((LiveData) it2.next(), new j(new l<com.alibaba.arch.lifecycle.b<? extends Boolean>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$pageLoadingEvent$1$1$invoke$$inlined$mergeEvent$1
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
                            if (InstrumentAPI.support(iSurgeon2, "-718066208")) {
                                iSurgeon2.surgeon$dispatch("-718066208", new Object[]{this, bVar});
                            } else {
                                d0Var2.m(bVar);
                            }
                        }
                    }));
                }
                return d0Var2;
            }
        }), new b(new l<com.alibaba.arch.lifecycle.b<? extends Boolean>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$pageLoadingEvent$1$2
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
                if (InstrumentAPI.support(iSurgeon, "-927685001")) {
                    iSurgeon.surgeon$dispatch("-927685001", new Object[]{this, bVar});
                } else {
                    d0Var.m(bVar);
                }
            }
        }));
        this.R = d0Var;
        this.S = u0.d(P0(), new l<List<hk.a>, LiveData<com.alibaba.arch.lifecycle.b<String>>>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$toastEvent$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final LiveData<com.alibaba.arch.lifecycle.b<String>> invoke(@Nullable List<hk.a> list) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1666380882")) {
                    return (LiveData) iSurgeon.surgeon$dispatch("-1666380882", new Object[]{this, list});
                }
                if (list == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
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
                    d0Var2.n((LiveData) it2.next(), new j(new l<com.alibaba.arch.lifecycle.b<? extends String>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$toastEvent$1$invoke$$inlined$mergeEvent$1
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
                            if (InstrumentAPI.support(iSurgeon2, "-1808902183")) {
                                iSurgeon2.surgeon$dispatch("-1808902183", new Object[]{this, bVar});
                            } else {
                                d0Var2.m(bVar);
                            }
                        }
                    }));
                }
                return d0Var2;
            }
        });
        this.T = u0.d(P0(), new l<List<hk.a>, LiveData<com.alibaba.arch.lifecycle.b<Map<String, Object>>>>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$dataChangeNotifyEvent$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final LiveData<com.alibaba.arch.lifecycle.b<Map<String, Object>>> invoke(@Nullable List<hk.a> list) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "414288456")) {
                    return (LiveData) iSurgeon.surgeon$dispatch("414288456", new Object[]{this, list});
                }
                if (list == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof com.alibaba.global.payment.sdk.viewmodel.f) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(s.m(arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((com.alibaba.global.payment.sdk.viewmodel.f) ((com.alibaba.global.payment.sdk.viewmodel.a) it.next())).z());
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
                    d0Var2.n((LiveData) it2.next(), new j(new l<com.alibaba.arch.lifecycle.b<? extends Map<String, ? extends Object>>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$dataChangeNotifyEvent$1$invoke$$inlined$mergeEvent$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((com.alibaba.arch.lifecycle.b<? extends Map<String, ? extends Object>>) obj2);
                            return kotlin.l.a;
                        }

                        public final void invoke(com.alibaba.arch.lifecycle.b<? extends Map<String, ? extends Object>> bVar) {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "-259518721")) {
                                iSurgeon2.surgeon$dispatch("-259518721", new Object[]{this, bVar});
                            } else {
                                d0Var2.m(bVar);
                            }
                        }
                    }));
                }
                return d0Var2;
            }
        });
        this.V = u0.d(P0(), new l<List<hk.a>, LiveData<com.alibaba.arch.lifecycle.b<Boolean>>>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$dialogDisMissEvent$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final LiveData<com.alibaba.arch.lifecycle.b<Boolean>> invoke(@Nullable List<hk.a> list) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "523655049")) {
                    return (LiveData) iSurgeon.surgeon$dispatch("523655049", new Object[]{this, list});
                }
                if (list == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof g) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(s.m(arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((g) ((com.alibaba.global.payment.sdk.viewmodel.a) it.next())).M0());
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
                    d0Var2.n((LiveData) it2.next(), new j(new l<com.alibaba.arch.lifecycle.b<? extends Boolean>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$dialogDisMissEvent$1$invoke$$inlined$mergeEvent$1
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
                            if (InstrumentAPI.support(iSurgeon2, "474320926")) {
                                iSurgeon2.surgeon$dispatch("474320926", new Object[]{this, bVar});
                            } else {
                                d0Var2.m(bVar);
                            }
                        }
                    }));
                }
                return d0Var2;
            }
        });
        this.W = u0.d(P0(), new l<List<hk.a>, LiveData<com.alibaba.arch.lifecycle.b<hk.a>>>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$ddcEvent$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final LiveData<com.alibaba.arch.lifecycle.b<hk.a>> invoke(@Nullable List<hk.a> list) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1215081302")) {
                    return (LiveData) iSurgeon.surgeon$dispatch("-1215081302", new Object[]{this, list});
                }
                if (list == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof com.alibaba.global.payment.sdk.viewmodel.c) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(s.m(arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((com.alibaba.global.payment.sdk.viewmodel.c) ((com.alibaba.global.payment.sdk.viewmodel.a) it.next())).W());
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
                    d0Var2.n((LiveData) it2.next(), new j(new l<com.alibaba.arch.lifecycle.b<? extends hk.a>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$ddcEvent$1$invoke$$inlined$mergeEvent$1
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
                            if (InstrumentAPI.support(iSurgeon2, "1528960349")) {
                                iSurgeon2.surgeon$dispatch("1528960349", new Object[]{this, bVar});
                            } else {
                                d0Var2.m(bVar);
                            }
                        }
                    }));
                }
                return d0Var2;
            }
        });
        this.X = new C0250e0<>();
    }

    public static final void d1(PaymentPageViewModel paymentPageViewModel, PaymentPageViewModel$submit$1.AnonymousClass1.C00921.C00931 c00931, l lVar) {
        kotlin.l lVar2;
        Object it;
        paymentPageViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1746635491")) {
            iSurgeon.surgeon$dispatch("-1746635491", new Object[]{paymentPageViewModel, c00931, lVar});
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            List<IAncItemModel> listD = paymentPageViewModel.Y0().d();
            if (listD == null || (it = listD.iterator()) == null) {
                lVar2 = null;
            } else {
                BasePageViewModel.f11180a.a(it, linkedHashMap, c00931, lVar);
                lVar2 = kotlin.l.a;
            }
            Result.constructor-impl(lVar2);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    public static final void e1(PaymentPageViewModel paymentPageViewModel, PaymentPageViewModel$submit$1.AnonymousClass1.C00921 c00921) {
        List<hk.a> listO;
        paymentPageViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1524582426")) {
            iSurgeon.surgeon$dispatch("-1524582426", new Object[]{paymentPageViewModel, c00921});
            return;
        }
        e eVarD = paymentPageViewModel.S0().d();
        if (eVarD == null || (listO = eVarD.o()) == null || !(!listO.isEmpty())) {
            c00921.invoke(new LinkedHashMap());
        } else {
            paymentPageViewModel.X.j(new com.alibaba.arch.lifecycle.b<>(c00921));
        }
    }

    public static final void f1(PaymentPageViewModel paymentPageViewModel, Context context, Map map) {
        List<hk.a> listF;
        e eVarD;
        List<hk.a> listF2;
        paymentPageViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1866421674")) {
            iSurgeon.surgeon$dispatch("-1866421674", new Object[]{paymentPageViewModel, context, map});
            return;
        }
        e eVarD2 = paymentPageViewModel.S0().d();
        if (eVarD2 == null || (listF = eVarD2.f()) == null || !(!listF.isEmpty()) || (eVarD = paymentPageViewModel.S0().d()) == null || (listF2 = eVarD.f()) == null) {
            return;
        }
        for (lt.d dVar : listF2) {
            Object obj = map.get("collectParams");
            Map<String, ? extends Object> mapE = (obj == null || !(obj instanceof Map)) ? i0.e() : (Map) obj;
            if ((dVar instanceof hk.b) && (context instanceof FragmentActivity)) {
                ((hk.b) dVar).f0(context, mapE);
            }
        }
    }

    public final void A1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-382308630")) {
            ((Boolean) iSurgeon.surgeon$dispatch("-382308630", new Object[]{this, "onResume"})).getClass();
            return;
        }
        List<hk.a> listD = P0().d();
        if (listD != null) {
            Iterator it = kotlin.collections.v.t(listD, hk.m.class).iterator();
            while (it.hasNext()) {
                ((hk.m) it.next()).E0();
            }
        }
    }

    public final void B1(@NotNull a0 a0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "638630915")) {
            iSurgeon.surgeon$dispatch("638630915", new Object[]{this, a0Var});
            return;
        }
        e eVarD = S0().d();
        if (eVarD != null) {
            a1(a0Var.a(eVarD));
        }
    }

    @NotNull
    public final LiveData<com.alibaba.arch.lifecycle.b<hk.a>> C0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-664309969") ? (LiveData) iSurgeon.surgeon$dispatch("-664309969", new Object[]{this}) : this.P;
    }

    public final void C1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "215832413")) {
            iSurgeon.surgeon$dispatch("215832413", new Object[]{this});
            return;
        }
        List<hk.a> listD = P0().d();
        if (listD != null) {
            Iterator it = kotlin.collections.v.t(listD, hk.i.class).iterator();
            while (it.hasNext()) {
                ((hk.i) it.next()).y();
            }
        }
    }

    public final void D1(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-959945283")) {
            iSurgeon.surgeon$dispatch("-959945283", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f11183y = z10;
        }
    }

    @NotNull
    public final LiveData<com.alibaba.arch.i<com.alibaba.global.payment.sdk.repo.b>> E1(@Nullable final Context context, @NotNull final hk.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2056039722")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-2056039722", new Object[]{this, context, aVar});
        }
        i.f(aVar, "viewModel");
        final d0 d0Var = new d0();
        d0Var.m(new com.alibaba.arch.i(com.alibaba.arch.h.f9325e, null));
        final l<Object, kotlin.l> lVar = new l<Object, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$submit$errorAction$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m214invoke(obj);
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m214invoke(@Nullable Object obj) {
                com.alibaba.arch.i<com.alibaba.global.payment.sdk.repo.b> iVar;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1667828534")) {
                    iSurgeon2.surgeon$dispatch("-1667828534", new Object[]{this, obj});
                    return;
                }
                d0<com.alibaba.arch.i<com.alibaba.global.payment.sdk.repo.b>> d0Var2 = d0Var;
                if (obj instanceof VMValidateResult) {
                    String validateFailedMsg = ((VMValidateResult) obj).getValidateFailedMsg();
                    com.alibaba.arch.h hVar = com.alibaba.arch.h.f9324d;
                    iVar = new com.alibaba.arch.i<>(com.alibaba.arch.h.a.a(validateFailedMsg, null), null);
                } else {
                    com.alibaba.arch.h hVar2 = com.alibaba.arch.h.f9324d;
                    iVar = new com.alibaba.arch.i<>(com.alibaba.arch.h.a.a(null, null), null);
                }
                d0Var2.m(iVar);
            }
        };
        c1(new kv1.a<kotlin.l>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$submit$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m213invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m213invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1086344344")) {
                    iSurgeon2.surgeon$dispatch("-1086344344", new Object[]{this});
                    return;
                }
                final PaymentPageViewModel paymentPageViewModel = this.this$0;
                final l<Object, kotlin.l> lVar2 = lVar;
                final Context context2 = context;
                final hk.a aVar2 = aVar;
                final d0<com.alibaba.arch.i<com.alibaba.global.payment.sdk.repo.b>> d0Var2 = d0Var;
                paymentPageViewModel.b1(new l<Map<String, ? extends Object>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$submit$1.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Map<String, ? extends Object>) obj);
                        return kotlin.l.a;
                    }

                    /* JADX WARN: Type inference failed for: r1v1, types: [com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$submit$1$1$1] */
                    public final void invoke(@NotNull final Map<String, ? extends Object> map) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-1516726166")) {
                            iSurgeon3.surgeon$dispatch("-1516726166", new Object[]{this, map});
                            return;
                        }
                        i.f(map, "collectData");
                        final PaymentPageViewModel paymentPageViewModel2 = paymentPageViewModel;
                        final l<Object, kotlin.l> lVar3 = lVar2;
                        final Context context3 = context2;
                        final hk.a aVar3 = aVar2;
                        final d0<com.alibaba.arch.i<com.alibaba.global.payment.sdk.repo.b>> d0Var3 = d0Var2;
                        PaymentPageViewModel.e1(paymentPageViewModel2, new l<Map<String, ? extends Object>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel.submit.1.1.1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            /* JADX INFO: renamed from: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$submit$1$1$1$1, reason: invalid class name and collision with other inner class name */
                            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT, "sdkCollectData", "Lkotlin/l;", "invoke", "(Ljava/util/Map;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                            public static final class C00931 extends Lambda implements l<Map<String, ? extends Object>, kotlin.l> {
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                                final /* synthetic */ Map<String, Object> $collectData;
                                final /* synthetic */ Context $context;
                                final /* synthetic */ d0<com.alibaba.arch.i<com.alibaba.global.payment.sdk.repo.b>> $result;
                                final /* synthetic */ Map<String, Object> $validateCollectData;
                                final /* synthetic */ hk.a $viewModel;
                                final /* synthetic */ PaymentPageViewModel this$0;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                public C00931(PaymentPageViewModel paymentPageViewModel, Context context, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, hk.a aVar, d0<com.alibaba.arch.i<com.alibaba.global.payment.sdk.repo.b>> d0Var) {
                                    super(1);
                                    this.this$0 = paymentPageViewModel;
                                    this.$context = context;
                                    this.$collectData = map;
                                    this.$validateCollectData = map2;
                                    this.$viewModel = aVar;
                                    this.$result = d0Var;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final void invoke$lambda$2$lambda$1(d0 d0Var, Map map, com.alibaba.arch.i iVar) {
                                    ISurgeon iSurgeon = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon, "1329970337")) {
                                        iSurgeon.surgeon$dispatch("1329970337", new Object[]{d0Var, map, iVar});
                                        return;
                                    }
                                    i.f(d0Var, "$result");
                                    i.f(map, "$allCollectData");
                                    if (iVar != null) {
                                        Pair pair = (Pair) iVar.f9330b;
                                        d0Var.m(new com.alibaba.arch.i(iVar.f9329a, new com.alibaba.global.payment.sdk.repo.b(pair != null ? (e) pair.getFirst() : null, map)));
                                    } else {
                                        com.alibaba.arch.h hVar = com.alibaba.arch.h.f9324d;
                                        d0Var.m(new com.alibaba.arch.i(com.alibaba.arch.h.a.a(null, null), null));
                                    }
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((Map<String, ? extends Object>) obj);
                                    return kotlin.l.a;
                                }

                                public final void invoke(@NotNull Map<String, ? extends Object> map) {
                                    final int i10 = 0;
                                    ISurgeon iSurgeon = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon, "339895620")) {
                                        iSurgeon.surgeon$dispatch("339895620", new Object[]{this, map});
                                        return;
                                    }
                                    i.f(map, "sdkCollectData");
                                    final LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    Map<String, Object> map2 = this.$collectData;
                                    Map<String, Object> map3 = this.$validateCollectData;
                                    linkedHashMap.putAll(map2);
                                    linkedHashMap.putAll(map3);
                                    linkedHashMap.putAll(map);
                                    PaymentPageViewModel.f1(this.this$0, this.$context, linkedHashMap);
                                    Map<String, String> mapD = this.this$0.f11181w.d();
                                    if (mapD != null) {
                                        PaymentPageViewModel paymentPageViewModel = this.this$0;
                                        hk.a aVar = this.$viewModel;
                                        final d0<com.alibaba.arch.i<com.alibaba.global.payment.sdk.repo.b>> d0Var = this.$result;
                                        if (paymentPageViewModel.f11184z) {
                                            aVar.getData().record();
                                            aVar.getData().writeFields("isSubmit", Boolean.TRUE);
                                        }
                                        aVar.getData().writeFields("submitted", Boolean.TRUE);
                                        d0Var.n(paymentPageViewModel.f11182x.f(aVar, mapD), 
                                        /*  JADX ERROR: Method code generation error
                                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0075: INVOKE 
                                              (r4v0 'd0Var' androidx.lifecycle.d0<com.alibaba.arch.i<com.alibaba.global.payment.sdk.repo.b>>)
                                              (wrap androidx.lifecycle.LiveData:0x006c: INVOKE 
                                              (wrap com.alibaba.global.payment.sdk.repo.PaymentRepository:0x006a: IGET (r2v3 'paymentPageViewModel' com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel) A[WRAPPED] (LINE:14) com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel.x com.alibaba.global.payment.sdk.repo.PaymentRepository)
                                              (r3v2 'aVar' hk.a)
                                              (r9v5 'mapD' java.util.Map<java.lang.String, java.lang.String>)
                                             VIRTUAL call: com.alibaba.global.payment.sdk.repo.PaymentRepository.f(hk.a, java.util.Map):androidx.lifecycle.LiveData A[MD:(hk.a, java.util.Map):androidx.lifecycle.LiveData (m), WRAPPED] (LINE:14))
                                              (wrap androidx.lifecycle.f0<? super S>:0x0072: CONSTRUCTOR 
                                              (r4v0 'd0Var' androidx.lifecycle.d0<com.alibaba.arch.i<com.alibaba.global.payment.sdk.repo.b>> A[DONT_INLINE])
                                              (r1v2 'linkedHashMap' java.util.LinkedHashMap A[DONT_INLINE])
                                              (r0v0 'i10' int A[DONT_INLINE])
                                             A[MD:(java.lang.Object, java.lang.Object, int):void (m), WRAPPED] call: com.alibaba.global.payment.sdk.viewmodel.base.page2.b.<init>(java.lang.Object, java.lang.Object, int):void type: CONSTRUCTOR)
                                             VIRTUAL call: androidx.lifecycle.d0.n(androidx.lifecycle.LiveData, androidx.lifecycle.f0):void A[MD:<S>:(androidx.lifecycle.LiveData<S>, androidx.lifecycle.f0<? super S>):void (m)] (LINE:14) in method: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel.submit.1.1.1.1.invoke(java.util.Map<java.lang.String, ? extends java.lang.Object>):void, file: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.alibaba.global.payment.sdk.viewmodel.base.page2.b, state: NOT_LOADED
                                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                            	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                                            	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                            	... 27 more
                                            */
                                        /*
                                            this = this;
                                            r0 = 0
                                            com.alibaba.surgeon.bridge.ISurgeon r1 = com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$submit$1.AnonymousClass1.C00921.C00931.$surgeonFlag
                                            java.lang.String r2 = "339895620"
                                            boolean r3 = com.alibaba.surgeon.instrument.InstrumentAPI.support(r1, r2)
                                            if (r3 == 0) goto L17
                                            r3 = 2
                                            java.lang.Object[] r3 = new java.lang.Object[r3]
                                            r3[r0] = r8
                                            r0 = 1
                                            r3[r0] = r9
                                            r1.surgeon$dispatch(r2, r3)
                                            return
                                        L17:
                                            java.lang.String r1 = "sdkCollectData"
                                            kotlin.jvm.internal.i.f(r9, r1)
                                            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
                                            r1.<init>()
                                            java.util.Map<java.lang.String, java.lang.Object> r2 = r8.$collectData
                                            java.util.Map<java.lang.String, java.lang.Object> r3 = r8.$validateCollectData
                                            r1.putAll(r2)
                                            r1.putAll(r3)
                                            r1.putAll(r9)
                                            com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel r9 = r8.this$0
                                            android.content.Context r2 = r8.$context
                                            com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel.f1(r9, r2, r1)
                                            com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel r9 = r8.this$0
                                            androidx.lifecycle.e0<java.util.Map<java.lang.String, java.lang.String>> r9 = r9.f11181w
                                            java.lang.Object r9 = r9.d()
                                            java.util.Map r9 = (java.util.Map) r9
                                            if (r9 == 0) goto L78
                                            com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel r2 = r8.this$0
                                            hk.a r3 = r8.$viewModel
                                            androidx.lifecycle.d0<com.alibaba.arch.i<com.alibaba.global.payment.sdk.repo.b>> r4 = r8.$result
                                            boolean r5 = r2.f11184z
                                            if (r5 == 0) goto L5e
                                            com.taobao.android.ultron.common.model.IDMComponent r5 = r3.getData()
                                            r5.record()
                                            com.taobao.android.ultron.common.model.IDMComponent r5 = r3.getData()
                                            java.lang.Boolean r6 = java.lang.Boolean.TRUE
                                            java.lang.String r7 = "isSubmit"
                                            r5.writeFields(r7, r6)
                                        L5e:
                                            com.taobao.android.ultron.common.model.IDMComponent r5 = r3.getData()
                                            java.lang.Boolean r6 = java.lang.Boolean.TRUE
                                            java.lang.String r7 = "submitted"
                                            r5.writeFields(r7, r6)
                                            com.alibaba.global.payment.sdk.repo.PaymentRepository r2 = r2.f11182x
                                            androidx.lifecycle.LiveData r9 = r2.f(r3, r9)
                                            com.alibaba.global.payment.sdk.viewmodel.base.page2.b r2 = new com.alibaba.global.payment.sdk.viewmodel.base.page2.b
                                            r2.<init>(r4, r1, r0)
                                            r4.n(r9, r2)
                                        L78:
                                            return
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$submit$1.AnonymousClass1.C00921.C00931.invoke(java.util.Map):void");
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((Map<String, ? extends Object>) obj);
                                    return kotlin.l.a;
                                }

                                public final void invoke(@NotNull Map<String, ? extends Object> map2) {
                                    ISurgeon iSurgeon4 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon4, "958604919")) {
                                        iSurgeon4.surgeon$dispatch("958604919", new Object[]{this, map2});
                                        return;
                                    }
                                    i.f(map2, "validateCollectData");
                                    PaymentPageViewModel paymentPageViewModel3 = paymentPageViewModel2;
                                    PaymentPageViewModel.d1(paymentPageViewModel3, new C00931(paymentPageViewModel3, context3, map, map2, aVar3, d0Var3), lVar3);
                                }
                            });
                        }
                    }, lVar);
                }
            }, lVar);
            return d0Var;
        }

        @NotNull
        public final LiveData<com.alibaba.arch.i<Pair<String, Map<String, Object>>>> F1(@Nullable final Context context, @NotNull final hk.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1057715025")) {
                return (LiveData) iSurgeon.surgeon$dispatch("1057715025", new Object[]{this, context, aVar});
            }
            final C0250e0 c0250e0 = new C0250e0();
            c0250e0.m(new com.alibaba.arch.i(com.alibaba.arch.h.f9325e, null));
            final l<Object, kotlin.l> lVar = new l<Object, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$submitSelected$errorAction$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m216invoke(obj);
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m216invoke(@Nullable Object obj) {
                    com.alibaba.arch.i<Pair<String, Map<String, Object>>> iVar;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-48701905")) {
                        iSurgeon2.surgeon$dispatch("-48701905", new Object[]{this, obj});
                        return;
                    }
                    C0250e0<com.alibaba.arch.i<Pair<String, Map<String, Object>>>> c0250e1 = c0250e0;
                    if (obj instanceof VMValidateResult) {
                        String validateFailedMsg = ((VMValidateResult) obj).getValidateFailedMsg();
                        com.alibaba.arch.h hVar = com.alibaba.arch.h.f9324d;
                        iVar = new com.alibaba.arch.i<>(com.alibaba.arch.h.a.a(validateFailedMsg, null), null);
                    } else {
                        com.alibaba.arch.h hVar2 = com.alibaba.arch.h.f9324d;
                        iVar = new com.alibaba.arch.i<>(com.alibaba.arch.h.a.a(null, null), null);
                    }
                    c0250e1.m(iVar);
                }
            };
            c1(new kv1.a<kotlin.l>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$submitSelected$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m215invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m215invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-794907763")) {
                        iSurgeon2.surgeon$dispatch("-794907763", new Object[]{this});
                        return;
                    }
                    final PaymentPageViewModel paymentPageViewModel = this.this$0;
                    final Context context2 = context;
                    final hk.a aVar2 = aVar;
                    final C0250e0<com.alibaba.arch.i<Pair<String, Map<String, Object>>>> c0250e1 = c0250e0;
                    paymentPageViewModel.b1(new l<Map<String, ? extends Object>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel$submitSelected$1.1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((Map<String, ? extends Object>) obj);
                            return kotlin.l.a;
                        }

                        public final void invoke(@NotNull Map<String, ? extends Object> map) {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "2015252197")) {
                                iSurgeon3.surgeon$dispatch("2015252197", new Object[]{this, map});
                                return;
                            }
                            i.f(map, "collectData");
                            PaymentPageViewModel.f1(paymentPageViewModel, context2, map);
                            aVar2.getData().writeFields("submitted", Boolean.TRUE);
                            c0250e1.j(new com.alibaba.arch.i<>(com.alibaba.arch.h.f9324d, new Pair(paymentPageViewModel.f11182x.g(aVar2), map)));
                        }
                    }, lVar);
                }
            }, lVar);
            return c0250e0;
        }

        @NotNull
        public final LiveData<com.alibaba.arch.lifecycle.b<hk.a>> T() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-10717498") ? (LiveData) iSurgeon.surgeon$dispatch("-10717498", new Object[]{this}) : this.D;
        }

        @NotNull
        public final LiveData<com.alibaba.arch.lifecycle.b<hk.a>> W() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-105557042") ? (LiveData) iSurgeon.surgeon$dispatch("-105557042", new Object[]{this}) : this.W;
        }

        @NotNull
        public final LiveData<com.alibaba.arch.lifecycle.b<a0>> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1246424900") ? (LiveData) iSurgeon.surgeon$dispatch("1246424900", new Object[]{this}) : this.J;
        }

        @Nullable
        public final LiveData<com.alibaba.arch.i<e>> g1(@NotNull hk.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1211879546")) {
                return (LiveData) iSurgeon.surgeon$dispatch("-1211879546", new Object[]{this, aVar});
            }
            i.f(aVar, "viewModel");
            Map<String, String> mapD = this.f11181w.d();
            if (mapD == null) {
                return null;
            }
            return this.f11182x.a(aVar, mapD);
        }

        @Nullable
        public final LiveData<com.alibaba.arch.i<byte[]>> h1(@NotNull hk.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1100236513")) {
                return (LiveData) iSurgeon.surgeon$dispatch("1100236513", new Object[]{this, aVar});
            }
            Map<String, String> mapD = this.f11181w.d();
            if (mapD == null) {
                return null;
            }
            return this.f11182x.b(aVar, mapD);
        }

        @Nullable
        public final String i1(@NotNull hk.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-339702248")) {
                return (String) iSurgeon.surgeon$dispatch("-339702248", new Object[]{this, aVar});
            }
            i.f(aVar, "model");
            return this.f11182x.g(aVar);
        }

        @NotNull
        public final LiveData<com.alibaba.arch.lifecycle.b<hk.a>> j1() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1520768155") ? (LiveData) iSurgeon.surgeon$dispatch("-1520768155", new Object[]{this}) : this.E;
        }

        @NotNull
        public final LiveData<com.alibaba.arch.lifecycle.b<y<hk.a>>> m1() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1115448863") ? (LiveData) iSurgeon.surgeon$dispatch("1115448863", new Object[]{this}) : this.F;
        }

        @NotNull
        public final LiveData<com.alibaba.arch.lifecycle.b<Boolean>> n1() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1885698899") ? (LiveData) iSurgeon.surgeon$dispatch("-1885698899", new Object[]{this}) : this.V;
        }

        @NotNull
        public final LiveData<com.alibaba.arch.lifecycle.b<String>> o1() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2023160850") ? (LiveData) iSurgeon.surgeon$dispatch("-2023160850", new Object[]{this}) : this.O;
        }

        @NotNull
        public final LiveData<com.alibaba.arch.lifecycle.b<String>> p0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "936153779") ? (LiveData) iSurgeon.surgeon$dispatch("936153779", new Object[]{this}) : this.L;
        }

        @NotNull
        public final d0<com.alibaba.arch.lifecycle.b<Boolean>> p1() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1246879259") ? (d0) iSurgeon.surgeon$dispatch("-1246879259", new Object[]{this}) : this.R;
        }

        @NotNull
        public final LiveData<com.alibaba.arch.lifecycle.b<String>> q() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1773348136") ? (LiveData) iSurgeon.surgeon$dispatch("1773348136", new Object[]{this}) : this.I;
        }

        @NotNull
        public final LiveData<com.alibaba.arch.lifecycle.b<hk.a>> q1() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1959324967") ? (LiveData) iSurgeon.surgeon$dispatch("1959324967", new Object[]{this}) : this.B;
        }

        @NotNull
        public final LiveData<com.alibaba.arch.lifecycle.b<String>> r0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "7667544") ? (LiveData) iSurgeon.surgeon$dispatch("7667544", new Object[]{this}) : this.N;
        }

        @NotNull
        public final LiveData<com.alibaba.arch.lifecycle.b<hk.a>> r1() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1034864344") ? (LiveData) iSurgeon.surgeon$dispatch("1034864344", new Object[]{this}) : this.G;
        }

        @NotNull
        public final LiveData<com.alibaba.arch.lifecycle.b<hk.a>> s1() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1737988675") ? (LiveData) iSurgeon.surgeon$dispatch("1737988675", new Object[]{this}) : this.C;
        }

        @NotNull
        public final LiveData<com.alibaba.arch.lifecycle.b<hk.a>> t() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "917917493") ? (LiveData) iSurgeon.surgeon$dispatch("917917493", new Object[]{this}) : this.H;
        }

        @NotNull
        public final LiveData<String> t1() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2123582835") ? (LiveData) iSurgeon.surgeon$dispatch("-2123582835", new Object[]{this}) : this.A;
        }

        @NotNull
        public final LiveData<com.alibaba.arch.lifecycle.b<p.a>> u() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-833312761") ? (LiveData) iSurgeon.surgeon$dispatch("-833312761", new Object[]{this}) : this.M;
        }

        @NotNull
        public final C0250e0<com.alibaba.arch.lifecycle.b<String>> u1() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "160130898") ? (C0250e0) iSurgeon.surgeon$dispatch("160130898", new Object[]{this}) : this.S;
        }

        @NotNull
        public final C0250e0<com.alibaba.arch.lifecycle.b<l<Map<String, ? extends Object>, kotlin.l>>> v1() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1834608467") ? (C0250e0) iSurgeon.surgeon$dispatch("-1834608467", new Object[]{this}) : this.X;
        }

        @NotNull
        public final LiveData<com.alibaba.arch.lifecycle.b<z>> w0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "714256292") ? (LiveData) iSurgeon.surgeon$dispatch("714256292", new Object[]{this}) : this.K;
        }

        @NotNull
        public final LiveData<com.alibaba.arch.lifecycle.b<hk.a>> x() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "98223033") ? (LiveData) iSurgeon.surgeon$dispatch("98223033", new Object[]{this}) : this.Q;
        }

        public final boolean x1() {
            boolean z10 = false;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-326155524")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-326155524", new Object[]{this})).booleanValue();
            }
            List<hk.a> listD = P0().d();
            if (listD != null) {
                ArrayList arrayListT = kotlin.collections.v.t(listD, hk.c.class);
                ArrayList arrayList = new ArrayList();
                for (Object obj : arrayListT) {
                    String strA = com.alibaba.global.payment.sdk.model.f.a(((hk.c) obj).getData());
                    if (strA == null || !strA.equalsIgnoreCase("validate")) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((hk.c) it.next()).T0()) {
                        z10 = true;
                    }
                }
            }
            return z10;
        }

        public final boolean y1() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2089567431") ? ((Boolean) iSurgeon.surgeon$dispatch("2089567431", new Object[]{this})).booleanValue() : this.f11183y;
        }

        @NotNull
        public final LiveData<com.alibaba.arch.lifecycle.b<Map<String, Object>>> z() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1404419954") ? (LiveData) iSurgeon.surgeon$dispatch("-1404419954", new Object[]{this}) : this.T;
        }

        public final void z1(@NotNull z zVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1987180432")) {
                iSurgeon.surgeon$dispatch("1987180432", new Object[]{this, zVar});
            } else if (S0().d() != null) {
                zVar.a();
            }
        }
    }
