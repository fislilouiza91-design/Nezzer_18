package com.alibaba.global.payment.sdk.repo;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.p002lifecycle.LiveData;
import androidx.p002lifecycle.d0;
import androidx.p002lifecycle.f0;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.arch.Status;
import com.alibaba.arch.h;
import com.alibaba.global.payment.sdk.front.PaymentFrontEngineViewModel;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.sdk.model.d;
import com.alibaba.global.payment.sdk.model.g;
import com.alibaba.global.payment.sdk.request.RequestHelper;
import com.alibaba.global.payment.sdk.util.n;
import com.alibaba.global.payment.sdk.util.p;
import com.alibaba.global.payment.sdk.util.q;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.datamodel.imp.DMContext;
import gd0.e;
import java.util.Map;
import kotlin.Pair;
import kotlin.c;
import kotlin.collections.i0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.i;
import kotlinx.coroutines.q0;
import kv1.l;
import mtopsdk.mtop.domain.MtopResponse;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nPaymentRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentRepository.kt\ncom/alibaba/global/payment/sdk/repo/PaymentRepository\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,157:1\n1#2:158\n*E\n"})
public class PaymentRepository {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final Context f11129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final xj.a f11130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Map<String, String> f11131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public UltronParser f11132d = h();

    public static final /* synthetic */ class a implements f0, f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Lambda f11133a;

        public a(l lVar) {
            this.f11133a = (Lambda) lVar;
        }

        @NotNull
        public final c<?> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2002459522") ? (c) iSurgeon.surgeon$dispatch("-2002459522", new Object[]{this}) : this.f11133a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-122594523")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-122594523", new Object[]{this, obj})).booleanValue();
            }
            if ((obj instanceof f0) && (obj instanceof f)) {
                return i.a(b(), ((f) obj).b());
            }
            return false;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1876572380") ? ((Integer) iSurgeon.surgeon$dispatch("1876572380", new Object[]{this})).intValue() : b().hashCode();
        }

        @Override // androidx.p002lifecycle.f0
        public final /* synthetic */ void onChanged(Object obj) {
            this.f11133a.invoke(obj);
        }
    }

    public PaymentRepository(@Nullable Context context, @NotNull xj.a aVar, @Nullable Map<String, String> map) {
        this.f11129a = context;
        this.f11130b = aVar;
        this.f11131c = map;
    }

    @NotNull
    public LiveData a(@NotNull hk.a aVar, @NotNull Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1362926501")) {
            return (LiveData) iSurgeon.surgeon$dispatch("1362926501", new Object[]{this, map, aVar});
        }
        i.f(aVar, "ultron");
        final d0 d0Var = new d0();
        final n nVar = new n();
        nVar.d();
        d0Var.m(new com.alibaba.arch.i(h.f9325e, null));
        p.e(fk.a.f13387a.f(), null);
        q.f(null, "Async_Cashier", i0.k(new Pair[]{new Pair(AHEScrollableLayout.MSG_PROPERTY_status, "start")}));
        gd0.a aVarA = e.a.a();
        String str = sj.f.f15911c;
        if (str == null) {
            str = "payment";
        }
        aVarA.p(str, false);
        RequestHelper.a aVar2 = RequestHelper.f11137f;
        xj.a aVar3 = this.f11130b;
        d0Var.n(aVar2.a(aVar3.b().a()).i(aVar3.b().b()).f(map).e(aVar3.a()).h(this.f11132d.f11051a, aVar).g(), new a(new l<com.alibaba.global.payment.sdk.request.c<? extends MtopResponse>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.repo.PaymentRepository$asyncRequest$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((com.alibaba.global.payment.sdk.request.c<? extends MtopResponse>) obj);
                return kotlin.l.a;
            }

            /* JADX WARN: Multi-variable type inference failed */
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
            public final void invoke(com.alibaba.global.payment.sdk.request.c<? extends MtopResponse> cVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "716470148")) {
                    iSurgeon2.surgeon$dispatch("716470148", new Object[]{this, cVar});
                    return;
                }
                d0<com.alibaba.arch.i<com.alibaba.global.payment.sdk.model.e>> d0Var2 = d0Var;
                Object obj = 0;
                obj = 0;
                if (cVar != null) {
                    final n nVar2 = nVar;
                    final PaymentRepository paymentRepository = this;
                    com.alibaba.arch.i<X> iVarB = cVar.b(new l<MtopResponse, com.alibaba.global.payment.sdk.model.e>() { // from class: com.alibaba.global.payment.sdk.repo.PaymentRepository$asyncRequest$1$1.1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Nullable
                        public final com.alibaba.global.payment.sdk.model.e invoke(@NotNull MtopResponse mtopResponse) {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "1077263655")) {
                                return (com.alibaba.global.payment.sdk.model.e) iSurgeon3.surgeon$dispatch("1077263655", new Object[]{this, mtopResponse});
                            }
                            i.f(mtopResponse, "it");
                            nVar2.c(mtopResponse);
                            UltronParser ultronParserC = paymentRepository.c();
                            byte[] bytedata = mtopResponse.getBytedata();
                            i.e(bytedata, "it.bytedata");
                            return ultronParserC.e(bytedata);
                        }
                    });
                    if (iVarB != 0) {
                        n nVar3 = nVar;
                        Status status = Status.SUCCESS;
                        Status status2 = iVarB.f9329a.f9326a;
                        fk.a aVar4 = fk.a.f13387a;
                        if (status == status2) {
                            p.e(aVar4.j(), null);
                            q.f(null, "Async_Cashier", i0.k(new Pair[]{new Pair(AHEScrollableLayout.MSG_PROPERTY_status, "success")}));
                        } else {
                            p.e(aVar4.g(), null);
                            q.e(null, "Async_Cashier", i0.k(new Pair[]{new Pair(AHEScrollableLayout.MSG_PROPERTY_status, "fail")}));
                        }
                        nVar3.b();
                        gd0.a aVarA2 = e.a.a();
                        String str2 = sj.f.f15911c;
                        if (str2 == null) {
                            str2 = "payment";
                        }
                        aVarA2.q(str2);
                        p.e(aVar4.h(), nVar3.a());
                        obj = iVarB;
                    }
                }
                d0Var2.m(obj);
            }
        }));
        return d0Var;
    }

    @NotNull
    public final d0 b(@NotNull hk.a aVar, @NotNull Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "540424274")) {
            return (d0) iSurgeon.surgeon$dispatch("540424274", new Object[]{this, map, aVar});
        }
        final d0 d0Var = new d0();
        final n nVar = new n();
        nVar.d();
        d0Var.m(new com.alibaba.arch.i(h.f9325e, null));
        RequestHelper.a aVar2 = RequestHelper.f11137f;
        xj.a aVar3 = this.f11130b;
        d0Var.n(aVar2.a(aVar3.b().a()).i(aVar3.b().b()).f(map).e(aVar3.a()).h(this.f11132d.f11051a, aVar).g(), new a(new l<com.alibaba.global.payment.sdk.request.c<? extends MtopResponse>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.repo.PaymentRepository$asyncSubPage$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((com.alibaba.global.payment.sdk.request.c<? extends MtopResponse>) obj);
                return kotlin.l.a;
            }

            /* JADX WARN: Code duplicated, block: B:11:0x003b  */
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
            public final void invoke(com.alibaba.global.payment.sdk.request.c<? extends MtopResponse> cVar) {
                Object objB;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1086198244")) {
                    iSurgeon2.surgeon$dispatch("1086198244", new Object[]{this, cVar});
                    return;
                }
                LiveData liveData = d0Var;
                if (cVar != null) {
                    final n nVar2 = nVar;
                    objB = cVar.b(new l<MtopResponse, byte[]>() { // from class: com.alibaba.global.payment.sdk.repo.PaymentRepository$asyncSubPage$1$1.1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(1);
                        }

                        @Nullable
                        public final byte[] invoke(@NotNull MtopResponse mtopResponse) {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "1914664206")) {
                                return (byte[]) iSurgeon3.surgeon$dispatch("1914664206", new Object[]{this, mtopResponse});
                            }
                            i.f(mtopResponse, "response");
                            nVar2.c(mtopResponse);
                            return mtopResponse.getBytedata();
                        }
                    });
                    if (objB != null) {
                        n nVar3 = nVar;
                        nVar3.b();
                        p.e(fk.a.f13387a.i(), nVar3.a());
                    } else {
                        objB = null;
                    }
                } else {
                    objB = null;
                }
                liveData.m(objB);
            }
        }));
        return d0Var;
    }

    @NotNull
    public final UltronParser c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1907948329") ? (UltronParser) iSurgeon.surgeon$dispatch("-1907948329", new Object[]{this}) : this.f11132d;
    }

    @NotNull
    public LiveData<com.alibaba.arch.i<com.alibaba.global.payment.sdk.model.e>> d(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-189408605")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-189408605", new Object[]{this, map});
        }
        final d0 d0Var = new d0();
        final n nVar = new n();
        nVar.d();
        d0Var.m(new com.alibaba.arch.i(h.f9325e, null));
        p.e(fk.a.f13387a.C(), null);
        gd0.a aVarA = e.a.a();
        String str = sj.f.f15911c;
        if (str == null) {
            str = "payment";
        }
        aVarA.p(str, false);
        RequestHelper.a aVar = RequestHelper.f11137f;
        xj.a aVar2 = this.f11130b;
        d0Var.n(aVar.a(aVar2.c().a()).i(aVar2.c().b()).f(map).e(aVar2.a()).g(), new a(new l<com.alibaba.global.payment.sdk.request.c<? extends MtopResponse>, kotlin.l>() { // from class: com.alibaba.global.payment.sdk.repo.PaymentRepository$render$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((com.alibaba.global.payment.sdk.request.c<? extends MtopResponse>) obj);
                return kotlin.l.a;
            }

            /* JADX WARN: Multi-variable type inference failed */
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
            public final void invoke(com.alibaba.global.payment.sdk.request.c<? extends MtopResponse> cVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1597644647")) {
                    iSurgeon2.surgeon$dispatch("1597644647", new Object[]{this, cVar});
                    return;
                }
                d0<com.alibaba.arch.i<com.alibaba.global.payment.sdk.model.e>> d0Var2 = d0Var;
                Object obj = 0;
                obj = 0;
                if (cVar != null) {
                    final n nVar2 = nVar;
                    final PaymentRepository paymentRepository = this;
                    com.alibaba.arch.i<X> iVarB = cVar.b(new l<MtopResponse, com.alibaba.global.payment.sdk.model.e>() { // from class: com.alibaba.global.payment.sdk.repo.PaymentRepository$render$1$1.1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Nullable
                        public final com.alibaba.global.payment.sdk.model.e invoke(@NotNull MtopResponse mtopResponse) {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "775884746")) {
                                return (com.alibaba.global.payment.sdk.model.e) iSurgeon3.surgeon$dispatch("775884746", new Object[]{this, mtopResponse});
                            }
                            i.f(mtopResponse, "it");
                            nVar2.c(mtopResponse);
                            PaymentRepository paymentRepository2 = paymentRepository;
                            paymentRepository2.e(paymentRepository2.h());
                            UltronParser ultronParserC = paymentRepository.c();
                            byte[] bytedata = mtopResponse.getBytedata();
                            i.e(bytedata, "it.bytedata");
                            return ultronParserC.e(bytedata);
                        }
                    });
                    if (iVarB != 0) {
                        n nVar3 = nVar;
                        Status status = Status.SUCCESS;
                        Status status2 = iVarB.f9329a.f9326a;
                        fk.a aVar3 = fk.a.f13387a;
                        if (status == status2) {
                            p.e(aVar3.D(), null);
                        }
                        nVar3.b();
                        gd0.a aVarA2 = e.a.a();
                        String str2 = sj.f.f15911c;
                        if (str2 == null) {
                            str2 = "payment";
                        }
                        aVarA2.q(str2);
                        p.e(aVar3.r(), nVar3.a());
                        obj = iVarB;
                    }
                }
                d0Var2.m(obj);
            }
        }));
        return d0Var;
    }

    public final void e(@NotNull UltronParser ultronParser) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1607851145")) {
            iSurgeon.surgeon$dispatch("1607851145", new Object[]{this, ultronParser});
        } else {
            i.f(ultronParser, "<set-?>");
            this.f11132d = ultronParser;
        }
    }

    @NotNull
    public final LiveData f(@NotNull hk.a aVar, @NotNull Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "523595658")) {
            return (LiveData) iSurgeon.surgeon$dispatch("523595658", new Object[]{this, map, aVar});
        }
        i.f(aVar, "ultronModel");
        return androidx.p002lifecycle.h.a(q0.a, new PaymentRepository$submit$1(map, this, aVar, null));
    }

    @NotNull
    public final String g(@NotNull hk.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1118587757")) {
            return (String) iSurgeon.surgeon$dispatch("1118587757", new Object[]{this, aVar});
        }
        i.f(aVar, "ultronModel");
        String strAsyncRequestData = this.f11132d.f11051a.getEngine().asyncRequestData(this.f11132d.f11051a, aVar.getData());
        i.e(strAsyncRequestData, "globalParser.dmContext.e…ser.dmContext, component)");
        return strAsyncRequestData;
    }

    @NotNull
    public final UltronParser h() {
        d dVarT0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-899776148")) {
            return (UltronParser) iSurgeon.surgeon$dispatch("-899776148", new Object[]{this});
        }
        DMContext dMContext = new DMContext(this.f11130b.d());
        Context context = this.f11129a;
        dMContext.setContext(context);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1421740712")) {
            dVarT0 = (d) iSurgeon2.surgeon$dispatch("1421740712", new Object[]{this});
        } else {
            i.d(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            dVarT0 = ((PaymentFrontEngineViewModel) androidx.fragment.app.p.a((FragmentActivity) context, PaymentFrontEngineViewModel.class)).T0();
        }
        Map<String, String> map = this.f11131c;
        com.alibaba.global.payment.sdk.model.b bVar = new com.alibaba.global.payment.sdk.model.b(dMContext, dVarT0, map);
        com.alibaba.global.payment.sdk.model.c cVar = com.alibaba.global.payment.sdk.model.c.f11061a;
        return new g(dMContext, bVar, map);
    }
}
