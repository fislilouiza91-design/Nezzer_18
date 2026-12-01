package com.alibaba.global.payment.ui.fragments;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.p;
import androidx.p002lifecycle.LiveData;
import androidx.p002lifecycle.a1;
import androidx.p002lifecycle.f0;
import androidx.p002lifecycle.r0;
import androidx.p002lifecycle.v0;
import androidx.p002lifecycle.z0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.ahe.android.hybridengine.x0;
import com.alibaba.aliexpresshd.home.ui.t;
import com.alibaba.aliexpresshd.push.o;
import com.alibaba.arch.Status;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.sdk.request.RequestHelper;
import com.alibaba.global.payment.sdk.viewmodel.a0;
import com.alibaba.global.payment.sdk.viewmodel.b0;
import com.alibaba.global.payment.sdk.viewmodel.base.page2.PaymentPageViewModel;
import com.alibaba.global.payment.sdk.viewmodel.z;
import com.alibaba.global.payment.ui.adapter.PaymentAheAdapterDelegate2;
import com.alibaba.global.payment.ui.pojo.ErrorInfo;
import com.alibaba.global.payment.ui.viewmodel.PaymentPaymentResultActionViewModel;
import com.alibaba.global.payment.ui.viewmodel.e0;
import com.alibaba.global.payment.ui.viewmodel.u;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.aesearch.category.module.categorynav.CategoryNavModule;
import com.aliexpress.android.ktx.arch.AppKtKt;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment;
import com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import com.aliexpress.module.cart.dynamic_island.AddonViewManager;
import com.aliexpress.module.global.payment.test.AEFrontPaymentTestFragment;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import com.aliexpress.module.myae.MyProfileFragment;
import com.aliexpress.w.library.page.bonus.fragment.BaseBonusListFragment;
import com.aliexpress.w.library.page.open.rep.OpenWalletCPFRepository;
import com.aliexpress.w.library.page.open.rep.OpenWalletResultRepository;
import com.aliexpress.w.library.page.open.rep.OpenWalletStartRepository;
import com.aliexpress.w.library.page.open.rep.OpenWalletValuePageRepository;
import com.aliexpress.w.library.page.open.rep.OpenWalletVerifyCodeRepository;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.v;
import kotlin.collections.y;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/alibaba/global/payment/ui/fragments/BasePaymentFragment2;", "Landroidx/fragment/app/Fragment;", "Lcom/alibaba/global/payment/ui/fragments/g;", "<init>", "()V", "FailedViewException", "a", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBasePaymentFragment2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasePaymentFragment2.kt\ncom/alibaba/global/payment/ui/fragments/BasePaymentFragment2\n+ 2 AppKt.kt\ncom/aliexpress/android/ktx/arch/AppKtKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,463:1\n28#2,3:464\n1855#3,2:467\n800#3,11:469\n1855#3,2:480\n1855#3,2:482\n*S KotlinDebug\n*F\n+ 1 BasePaymentFragment2.kt\ncom/alibaba/global/payment/ui/fragments/BasePaymentFragment2\n*L\n58#1:464,3\n93#1:467,2\n172#1:469,11\n173#1:480,2\n248#1:482,2\n*E\n"})
public abstract class BasePaymentFragment2 extends Fragment implements g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public k f11239c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final x0 f11242f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final PaymentAheAdapterDelegate2 f11243g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final HashMap<String, String> f11237a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final kotlin.e f11238b = AppKtKt.a(new kv1.a<PaymentPageViewModel>() { // from class: com.alibaba.global.payment.ui.fragments.BasePaymentFragment2$viewModel$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final PaymentPageViewModel m222invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "275027328") ? (PaymentPageViewModel) iSurgeon.surgeon$dispatch("275027328", new Object[]{this}) : this.this$0.f3();
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final kotlin.e f11240d = AppKtKt.a(new kv1.a<dk.a>() { // from class: com.alibaba.global.payment.ui.fragments.BasePaymentFragment2$special$$inlined$requireActivityLazyViewModelProvider$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.v0, dk.a] */
        /* JADX WARN: Type inference failed for: r0v5, types: [androidx.lifecycle.v0, dk.a] */
        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final dk.a m220invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-522170586") ? (v0) iSurgeon.surgeon$dispatch("-522170586", new Object[]{this}) : p.a(this.requireActivity(), dk.a.class);
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final LinkedHashSet f11241e = new LinkedHashSet();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/alibaba/global/payment/ui/fragments/BasePaymentFragment2$FailedViewException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", CodeInputView.EMPTY_TEXT, "(Ljava/lang/String;)V", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class FailedViewException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FailedViewException(@NotNull String str) {
            super(str);
            kotlin.jvm.internal.i.f(str, "message");
        }
    }

    public static final class a implements z0.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final LinkedHashMap f11244a = new LinkedHashMap();

        @Override // androidx.lifecycle.z0.b
        public final /* synthetic */ v0 a(Class cls, i2.c cVar) {
            return a1.a(this, cls, cVar);
        }

        @Override // androidx.lifecycle.z0.b
        @NotNull
        public final <T extends v0> T b(@NotNull Class<T> cls) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1153201387")) {
                return (T) iSurgeon.surgeon$dispatch("1153201387", new Object[]{this, cls});
            }
            kotlin.jvm.internal.i.f(cls, "modelClass");
            kv1.a aVar = (kv1.a) this.f11244a.get(cls);
            if (aVar == null) {
                throw new IllegalArgumentException(r0.a(cls, "Unknown model class "));
            }
            Object objInvoke = aVar.invoke();
            kotlin.jvm.internal.i.d(objInvoke, "null cannot be cast to non-null type T of com.alibaba.global.payment.ui.fragments.BasePaymentFragment2.ViewModelFactory.create");
            return (T) objInvoke;
        }

        public final void c(@NotNull kv1.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-47186765")) {
                iSurgeon.surgeon$dispatch("-47186765", new Object[]{this, PaymentPageViewModel.class, aVar});
            } else {
                this.f11244a.put(PaymentPageViewModel.class, aVar);
            }
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f11245a;

        static {
            int[] iArr = new int[Status.values().length];
            try {
                iArr[Status.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Status.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Status.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f11245a = iArr;
        }
    }

    public BasePaymentFragment2() {
        ISurgeon iSurgeon = $surgeonFlag;
        x0 x0Var = InstrumentAPI.support(iSurgeon, "919719521") ? (x0) iSurgeon.surgeon$dispatch("919719521", new Object[]{this}) : new x0(com.lazada.msg.ui.component.translationpanel.i.a("payment", true));
        this.f11242f = x0Var;
        this.f11243g = new PaymentAheAdapterDelegate2(x0Var);
    }

    public static void E2(final BasePaymentFragment2 basePaymentFragment2, final com.alibaba.arch.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1072430540")) {
            iSurgeon.surgeon$dispatch("1072430540", new Object[]{basePaymentFragment2, iVar});
        } else {
            kotlin.jvm.internal.i.f(basePaymentFragment2, "this$0");
            basePaymentFragment2.Y2(iVar != null ? iVar.f9329a : null, false, new kv1.a<kotlin.l>() { // from class: com.alibaba.global.payment.ui.fragments.BasePaymentFragment2$asyncCallBackground$1$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m218invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m218invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-933130704")) {
                        iSurgeon2.surgeon$dispatch("-933130704", new Object[]{this});
                        return;
                    }
                    PaymentPageViewModel paymentPageViewModelX2 = this.this$0.X2();
                    com.alibaba.arch.i<com.alibaba.global.payment.sdk.model.e> iVar2 = iVar;
                    paymentPageViewModelX2.a1(iVar2 != null ? iVar2.f9330b : null);
                }
            });
        }
    }

    public static void F2(BasePaymentFragment2 basePaymentFragment2, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1880157782")) {
            iSurgeon.surgeon$dispatch("-1880157782", new Object[]{basePaymentFragment2, bool});
            return;
        }
        kotlin.jvm.internal.i.f(basePaymentFragment2, "this$0");
        if (!kotlin.jvm.internal.i.a(bool, Boolean.TRUE)) {
            basePaymentFragment2.a3();
            return;
        }
        k kVar = basePaymentFragment2.f11239c;
        if (kVar != null) {
            kVar.dismissAllowingStateLoss();
        }
        basePaymentFragment2.l3();
    }

    public static void G2(hk.a aVar, final BasePaymentFragment2 basePaymentFragment2, final com.alibaba.arch.i iVar) {
        com.alibaba.arch.h hVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2046239635")) {
            iSurgeon.surgeon$dispatch("2046239635", new Object[]{basePaymentFragment2, aVar, iVar});
            return;
        }
        kotlin.jvm.internal.i.f(basePaymentFragment2, "this$0");
        kotlin.jvm.internal.i.f(aVar, "$model");
        basePaymentFragment2.Y2(iVar != null ? iVar.f9329a : null, true, new kv1.a<kotlin.l>() { // from class: com.alibaba.global.payment.ui.fragments.BasePaymentFragment2$submit$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m221invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m221invoke() {
                com.alibaba.global.payment.sdk.repo.b bVar;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-293139756")) {
                    iSurgeon2.surgeon$dispatch("-293139756", new Object[]{this});
                    return;
                }
                PaymentPageViewModel paymentPageViewModelX2 = this.this$0.X2();
                com.alibaba.arch.i<com.alibaba.global.payment.sdk.repo.b> iVar2 = iVar;
                paymentPageViewModelX2.a1((iVar2 == null || (bVar = iVar2.f9330b) == null) ? null : bVar.a());
            }
        });
        if (iVar == null || (hVar = iVar.f9329a) == null || !hVar.a()) {
            return;
        }
        aVar.getData().rollBack();
    }

    public static void H2(BasePaymentFragment2 basePaymentFragment2, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-3674964")) {
            iSurgeon.surgeon$dispatch("-3674964", new Object[]{basePaymentFragment2, bool});
            return;
        }
        kotlin.jvm.internal.i.f(basePaymentFragment2, "this$0");
        com.alibaba.arch.h hVarD = basePaymentFragment2.X2().getState().d();
        if (!kotlin.jvm.internal.i.a(bool, Boolean.TRUE) || hVarD == null) {
            basePaymentFragment2.Z2();
            return;
        }
        ErrorInfo errorInfo = new ErrorInfo();
        errorInfo.setErrMsg(hVarD.f9327b);
        basePaymentFragment2.k3(errorInfo);
    }

    public static void I2(BasePaymentFragment2 basePaymentFragment2, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1208878947")) {
            iSurgeon.surgeon$dispatch("1208878947", new Object[]{basePaymentFragment2, list});
            return;
        }
        kotlin.jvm.internal.i.f(basePaymentFragment2, "this$0");
        LinkedHashSet linkedHashSet = basePaymentFragment2.f11241e;
        if (list == null) {
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                ((hk.a) it.next()).onCleared();
            }
            linkedHashSet.clear();
            return;
        }
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            hk.a aVar = (hk.a) it2.next();
            if (!list.contains(aVar)) {
                it2.remove();
                aVar.onCleared();
            }
        }
        linkedHashSet.addAll(list);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003d  */
    public static void J2(final hk.a aVar, final BasePaymentFragment2 basePaymentFragment2, final com.alibaba.arch.i iVar) {
        com.alibaba.arch.h hVar;
        com.alibaba.arch.h hVar2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1714946381")) {
            iSurgeon.surgeon$dispatch("1714946381", new Object[]{aVar, basePaymentFragment2, iVar});
            return;
        }
        kotlin.jvm.internal.i.f(basePaymentFragment2, "this$0");
        if (((iVar == null || (hVar2 = iVar.f9329a) == null) ? null : hVar2.f9326a) == Status.SUCCESS) {
            aVar.getData().rollBack();
        } else {
            if (((iVar == null || (hVar = iVar.f9329a) == null) ? null : hVar.f9326a) == Status.ERROR) {
                aVar.getData().rollBack();
            }
        }
        basePaymentFragment2.Y2(iVar != null ? iVar.f9329a : null, true, new kv1.a<kotlin.l>() { // from class: com.alibaba.global.payment.ui.fragments.BasePaymentFragment2$asyncSubPage$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m219invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m219invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-750044359")) {
                    iSurgeon2.surgeon$dispatch("-750044359", new Object[]{this});
                    return;
                }
                lt.d dVar = aVar;
                String strX0 = dVar instanceof b0 ? ((b0) dVar).x0() : CodeInputView.EMPTY_TEXT;
                BasePaymentFragment2 basePaymentFragment3 = basePaymentFragment2;
                com.alibaba.arch.i<byte[]> iVar2 = iVar;
                basePaymentFragment3.d3(strX0, iVar2 != null ? iVar2.f9330b : null);
            }
        });
    }

    public static void K2(final BasePaymentFragment2 basePaymentFragment2, final com.alibaba.arch.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1022059581")) {
            iSurgeon.surgeon$dispatch("1022059581", new Object[]{basePaymentFragment2, iVar});
        } else {
            kotlin.jvm.internal.i.f(basePaymentFragment2, "this$0");
            basePaymentFragment2.Y2(iVar != null ? iVar.f9329a : null, true, new kv1.a<kotlin.l>() { // from class: com.alibaba.global.payment.ui.fragments.BasePaymentFragment2$asyncCall$1$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m217invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m217invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "768900158")) {
                        iSurgeon2.surgeon$dispatch("768900158", new Object[]{this});
                        return;
                    }
                    PaymentPageViewModel paymentPageViewModelX2 = this.this$0.X2();
                    com.alibaba.arch.i<com.alibaba.global.payment.sdk.model.e> iVar2 = iVar;
                    paymentPageViewModelX2.a1(iVar2 != null ? iVar2.f9330b : null);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0057  */
    public static void L2(BasePaymentFragment2 basePaymentFragment2, List list) {
        String strO;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2054899093")) {
            iSurgeon.surgeon$dispatch("2054899093", new Object[]{basePaymentFragment2, list});
            return;
        }
        kotlin.jvm.internal.i.f(basePaymentFragment2, "this$0");
        List<IAncItemModel> listD = basePaymentFragment2.X2().L().d();
        if (listD != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listD) {
                if (obj instanceof hk.f) {
                    arrayList.add(obj);
                }
            }
            hk.f fVar = (hk.f) y.I(arrayList);
            if (fVar != null) {
                strO = fVar.O();
            } else {
                strO = null;
            }
        } else {
            strO = null;
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                hk.g gVar = (IAncItemModel) it.next();
                if (gVar instanceof hk.g) {
                    gVar.t0(basePaymentFragment2.getActivity(), strO);
                }
            }
        }
    }

    public static final dk.a M2(BasePaymentFragment2 basePaymentFragment2) {
        basePaymentFragment2.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2112265085") ? (dk.a) iSurgeon.surgeon$dispatch("2112265085", new Object[]{basePaymentFragment2}) : (dk.a) basePaymentFragment2.f11240d.getValue();
    }

    public static final void N2(BasePaymentFragment2 basePaymentFragment2, com.alibaba.global.payment.sdk.viewmodel.p.a aVar) {
        basePaymentFragment2.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2144910739")) {
            iSurgeon.surgeon$dispatch("-2144910739", new Object[]{basePaymentFragment2, aVar});
            return;
        }
        FragmentActivity activity = basePaymentFragment2.getActivity();
        if (activity != null) {
            dp0.h hVar = yj.a.f17351e;
            if (hVar != null) {
                rh.g.a(hVar, activity, aVar.d(), null, aVar.a(), 16);
            }
            if (aVar.b()) {
                activity.finish();
            }
        }
    }

    public static final void O2(BasePaymentFragment2 basePaymentFragment2, e0 e0Var) {
        basePaymentFragment2.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-246008926")) {
            iSurgeon.surgeon$dispatch("-246008926", new Object[]{basePaymentFragment2, e0Var});
            return;
        }
        String strD1 = e0Var.d1();
        FragmentActivity activity = basePaymentFragment2.getActivity();
        if (activity != null) {
            if (o.b("ae_payment_config", "resultPageSingleTop", "true")) {
                dp0.h hVar = yj.a.f17351e;
                if (hVar != null) {
                    hVar.a(activity, strD1, (Integer) null, (Bundle) null, 67108864);
                }
            } else {
                dp0.h hVar2 = yj.a.f17351e;
                if (hVar2 != null) {
                    rh.g.a(hVar2, activity, strD1, null, null, 16);
                }
            }
            activity.finish();
        }
    }

    public static /* synthetic */ void o3(BasePaymentFragment2 basePaymentFragment2, String str, int i10) {
        basePaymentFragment2.n3(str, (i10 & 2) != 0, null, null);
    }

    @Override // com.alibaba.global.payment.ui.fragments.g
    public void L0(@NotNull byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-752308238")) {
            iSurgeon.surgeon$dispatch("-752308238", new Object[]{this, bArr});
        } else {
            kotlin.jvm.internal.i.f(bArr, "renderData");
        }
    }

    @SuppressLint({"FragmentLiveDataObserve"})
    public final void P2(@NotNull hk.a aVar) {
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1859752783")) {
            iSurgeon.surgeon$dispatch("1859752783", new Object[]{this, aVar});
            return;
        }
        kotlin.jvm.internal.i.f(aVar, "model");
        LiveData<com.alibaba.arch.i<com.alibaba.global.payment.sdk.model.e>> liveDataG1 = X2().g1(aVar);
        if (liveDataG1 != null) {
            liveDataG1.f(this, new f0() { // from class: com.alibaba.global.payment.ui.fragments.a
                @Override // androidx.p002lifecycle.f0
                public final void onChanged(Object obj) {
                    switch (i10) {
                        case 0:
                            BasePaymentFragment2.K2((BasePaymentFragment2) this, (com.alibaba.arch.i) obj);
                            break;
                        case 1:
                            AIProductDetailFragment.b3((AIProductDetailFragment) this, (JSONObject) obj);
                            break;
                        case 2:
                            KRHomeFragmentV5.M2((KRHomeFragmentV5) this, (List) obj);
                            break;
                        case 3:
                            MyProfileFragment.H2((MyProfileFragment.onCreateView.2) this, obj);
                            break;
                        case 4:
                            OpenWalletCPFRepository.a((OpenWalletCPFRepository.verifyCPF.1.1) this, obj);
                            break;
                        default:
                            pt.e.o((pt.e) this, (pt.e.b) obj);
                            break;
                    }
                }
            });
        }
    }

    public final void Q2(@NotNull hk.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-273118847")) {
            iSurgeon.surgeon$dispatch("-273118847", new Object[]{this, aVar});
            return;
        }
        LiveData<com.alibaba.arch.i<com.alibaba.global.payment.sdk.model.e>> liveDataG1 = X2().g1(aVar);
        if (liveDataG1 != null) {
            liveDataG1.f(this, new t(this, 1));
        }
    }

    @SuppressLint({"FragmentLiveDataObserve"})
    public final void R2(@NotNull final hk.a aVar) {
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "63125976")) {
            iSurgeon.surgeon$dispatch("63125976", new Object[]{this, aVar});
            return;
        }
        LiveData<com.alibaba.arch.i<byte[]>> liveDataH1 = X2().h1(aVar);
        if (liveDataH1 != null) {
            liveDataH1.f(this, new f0() { // from class: com.alibaba.global.payment.ui.fragments.f
                @Override // androidx.p002lifecycle.f0
                public final void onChanged(Object obj) {
                    switch (i10) {
                        case 0:
                            BasePaymentFragment2.J2((hk.a) aVar, (BasePaymentFragment2) this, (com.alibaba.arch.i) obj);
                            break;
                        case 1:
                            CategoryNavModule.n((com.aliexpress.android.aesearch.category.module.categorynav.a) aVar, (CategoryNavModule) this, (Integer) obj);
                            break;
                        default:
                            kq0.b.b((FragmentActivity) aVar, (kq0.b) this, (Boolean) obj);
                            break;
                    }
                }
            });
        }
    }

    public void S2(@NotNull kv1.l<? super Map<String, ? extends Object>, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2116956563")) {
            iSurgeon.surgeon$dispatch("-2116956563", new Object[]{this, lVar});
        }
    }

    @NotNull
    public final PaymentAheAdapterDelegate2 T2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1625512336") ? (PaymentAheAdapterDelegate2) iSurgeon.surgeon$dispatch("-1625512336", new Object[]{this}) : this.f11243g;
    }

    @NotNull
    public abstract String U2();

    @NotNull
    public final HashMap<String, String> V2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "888372043") ? (HashMap) iSurgeon.surgeon$dispatch("888372043", new Object[]{this}) : this.f11237a;
    }

    @Nullable
    public final k W2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "139250492") ? (k) iSurgeon.surgeon$dispatch("139250492", new Object[]{this}) : this.f11239c;
    }

    @NotNull
    public final PaymentPageViewModel X2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "604376360") ? (PaymentPageViewModel) iSurgeon.surgeon$dispatch("604376360", new Object[]{this}) : (PaymentPageViewModel) this.f11238b.getValue();
    }

    public final void Y2(@Nullable com.alibaba.arch.h hVar, boolean z10, @NotNull kv1.a<kotlin.l> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "527193808")) {
            iSurgeon.surgeon$dispatch("527193808", new Object[]{this, hVar, Boolean.valueOf(z10), aVar});
            return;
        }
        if (z10) {
            Status status = hVar != null ? hVar.f9326a : null;
            int i10 = status == null ? -1 : b.f11245a[status.ordinal()];
            if (i10 == 1) {
                l3();
                k kVar = this.f11239c;
                if (kVar != null) {
                    kVar.dismissAllowingStateLoss();
                }
            } else if (i10 == 2 || i10 == 3) {
                a3();
            }
        }
        if (hVar != null && hVar.a()) {
            Throwable th2 = hVar.f9328c;
            boolean z11 = th2 instanceof FailedViewException;
            String str = hVar.f9327b;
            if (z11) {
                ErrorInfo errorInfo = new ErrorInfo();
                errorInfo.setErrMsg(str);
                k3(errorInfo);
                a3();
            } else if (!TextUtils.isEmpty(str)) {
                o3(this, str, 12);
            } else if (th2 instanceof RequestHelper.UnknownException) {
                Context context = getContext();
                o3(this, context != null ? context.getString(2131887848) : null, 12);
            }
        }
        if (kotlin.jvm.internal.i.a(hVar, com.alibaba.arch.h.f9324d)) {
            a3();
            Z2();
            aVar.invoke();
        }
    }

    public void Z2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1753342082")) {
            iSurgeon.surgeon$dispatch("1753342082", new Object[]{this});
        }
    }

    public void a3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1274163483")) {
            iSurgeon.surgeon$dispatch("-1274163483", new Object[]{this});
        }
    }

    public final void b3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1102460121")) {
            iSurgeon.surgeon$dispatch("1102460121", new Object[]{this});
            return;
        }
        k kVar = this.f11239c;
        if (kVar != null) {
            kVar.dismiss();
        }
    }

    public abstract void c3(@NotNull View view);

    public void d3(@NotNull String str, @Nullable byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-643781818")) {
            iSurgeon.surgeon$dispatch("-643781818", new Object[]{this, bArr, str});
        } else {
            kotlin.jvm.internal.i.f(str, "methodCode");
        }
    }

    @SuppressLint({"FragmentLiveDataObserve"})
    public void e3() {
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2056407813")) {
            iSurgeon.surgeon$dispatch("-2056407813", new Object[]{this});
            return;
        }
        X2().q1().f(this, new com.alibaba.arch.lifecycle.c(new kv1.l<hk.a, kotlin.l>() { // from class: com.alibaba.global.payment.ui.fragments.BasePaymentFragment2$onBindViewModels$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((hk.a) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull hk.a aVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-762734701")) {
                    iSurgeon2.surgeon$dispatch("-762734701", new Object[]{this, aVar});
                } else {
                    kotlin.jvm.internal.i.f(aVar, "it");
                    this.this$0.P2(aVar);
                }
            }
        }));
        X2().s1().f(this, new com.alibaba.arch.lifecycle.c(new kv1.l<hk.a, kotlin.l>() { // from class: com.alibaba.global.payment.ui.fragments.BasePaymentFragment2$onBindViewModels$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((hk.a) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull hk.a aVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "175796914")) {
                    iSurgeon2.surgeon$dispatch("175796914", new Object[]{this, aVar});
                } else {
                    kotlin.jvm.internal.i.f(aVar, "it");
                    this.this$0.m3(aVar);
                }
            }
        }));
        X2().T().f(this, new com.alibaba.arch.lifecycle.c(new kv1.l<hk.a, kotlin.l>() { // from class: com.alibaba.global.payment.ui.fragments.BasePaymentFragment2$onBindViewModels$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((hk.a) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull hk.a aVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1114328529")) {
                    iSurgeon2.surgeon$dispatch("1114328529", new Object[]{this, aVar});
                } else {
                    kotlin.jvm.internal.i.f(aVar, "it");
                    this.this$0.X2().e();
                }
            }
        }));
        X2().j1().f(this, new com.alibaba.arch.lifecycle.c(new kv1.l<hk.a, kotlin.l>() { // from class: com.alibaba.global.payment.ui.fragments.BasePaymentFragment2$onBindViewModels$4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((hk.a) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull hk.a aVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "2052860144")) {
                    iSurgeon2.surgeon$dispatch("2052860144", new Object[]{this, aVar});
                } else {
                    kotlin.jvm.internal.i.f(aVar, "it");
                    this.this$0.P2(aVar);
                }
            }
        }));
        X2().m1().f(this, new com.alibaba.arch.lifecycle.c(new kv1.l<com.alibaba.global.payment.sdk.viewmodel.y<hk.a>, kotlin.l>() { // from class: com.alibaba.global.payment.ui.fragments.BasePaymentFragment2$onBindViewModels$5
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((com.alibaba.global.payment.sdk.viewmodel.y<hk.a>) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull com.alibaba.global.payment.sdk.viewmodel.y<hk.a> yVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1856852615")) {
                    iSurgeon2.surgeon$dispatch("1856852615", new Object[]{this, yVar});
                    return;
                }
                kotlin.jvm.internal.i.f(yVar, "it");
                if (yVar.b() != null) {
                    if (yVar.a()) {
                        BasePaymentFragment2 basePaymentFragment2 = this.this$0;
                        hk.a aVarB = yVar.b();
                        kotlin.jvm.internal.i.c(aVarB);
                        basePaymentFragment2.Q2(aVarB);
                        return;
                    }
                    BasePaymentFragment2 basePaymentFragment3 = this.this$0;
                    hk.a aVarB2 = yVar.b();
                    kotlin.jvm.internal.i.c(aVarB2);
                    basePaymentFragment3.P2(aVarB2);
                }
            }
        }));
        X2().r1().f(this, new com.alibaba.arch.lifecycle.c(new kv1.l<hk.a, kotlin.l>() { // from class: com.alibaba.global.payment.ui.fragments.BasePaymentFragment2$onBindViewModels$6
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((hk.a) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull hk.a aVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-365043922")) {
                    iSurgeon2.surgeon$dispatch("-365043922", new Object[]{this, aVar});
                } else {
                    kotlin.jvm.internal.i.f(aVar, "it");
                    this.this$0.R2(aVar);
                }
            }
        }));
        X2().t().f(this, new com.alibaba.arch.lifecycle.c(new kv1.l<hk.a, kotlin.l>() { // from class: com.alibaba.global.payment.ui.fragments.BasePaymentFragment2$onBindViewModels$7
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((hk.a) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull hk.a aVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "573487693")) {
                    iSurgeon2.surgeon$dispatch("573487693", new Object[]{this, aVar});
                } else {
                    kotlin.jvm.internal.i.f(aVar, "it");
                    this.this$0.R2(aVar);
                }
            }
        }));
        X2().a().f(this, new com.alibaba.arch.lifecycle.c(new kv1.l<a0, kotlin.l>() { // from class: com.alibaba.global.payment.ui.fragments.BasePaymentFragment2$onBindViewModels$8
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((a0) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull a0 a0Var) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-341304247")) {
                    iSurgeon2.surgeon$dispatch("-341304247", new Object[]{this, a0Var});
                } else {
                    kotlin.jvm.internal.i.f(a0Var, "it");
                    this.this$0.X2().B1(a0Var);
                }
            }
        }));
        X2().w0().f(this, new com.alibaba.arch.lifecycle.c(new kv1.l<z, kotlin.l>() { // from class: com.alibaba.global.payment.ui.fragments.BasePaymentFragment2$onBindViewModels$9
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((z) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull z zVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1346230300")) {
                    iSurgeon2.surgeon$dispatch("1346230300", new Object[]{this, zVar});
                } else {
                    kotlin.jvm.internal.i.f(zVar, "it");
                    this.this$0.X2().z1(zVar);
                }
            }
        }));
        X2().u().f(this, new com.alibaba.arch.lifecycle.c(new kv1.l<com.alibaba.global.payment.sdk.viewmodel.p.a, kotlin.l>() { // from class: com.alibaba.global.payment.ui.fragments.BasePaymentFragment2$onBindViewModels$10
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((com.alibaba.global.payment.sdk.viewmodel.p.a) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull com.alibaba.global.payment.sdk.viewmodel.p.a aVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "274519973")) {
                    iSurgeon2.surgeon$dispatch("274519973", new Object[]{this, aVar});
                } else {
                    kotlin.jvm.internal.i.f(aVar, "it");
                    BasePaymentFragment2.N2(this.this$0, aVar);
                }
            }
        }));
        X2().N0().f(this, new com.alibaba.arch.lifecycle.c(new kv1.l<List<? extends IAncItemModel>, kotlin.l>() { // from class: com.alibaba.global.payment.ui.fragments.BasePaymentFragment2$onBindViewModels$11
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List<? extends IAncItemModel>) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable List<? extends IAncItemModel> list) {
                e0 e0Var;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1304801610")) {
                    iSurgeon2.surgeon$dispatch("1304801610", new Object[]{this, list});
                } else {
                    if (list == null || (e0Var = (e0) y.I(v.t(list, e0.class))) == null) {
                        return;
                    }
                    BasePaymentFragment2.O2(this.this$0, e0Var);
                }
            }
        }));
        X2().W0().f(this, new com.alibaba.arch.lifecycle.c(new kv1.l<List<? extends IAncItemModel>, kotlin.l>() { // from class: com.alibaba.global.payment.ui.fragments.BasePaymentFragment2$onBindViewModels$12
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List<? extends IAncItemModel>) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable List<? extends IAncItemModel> list) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1050065065")) {
                    iSurgeon2.surgeon$dispatch("1050065065", new Object[]{this, list});
                    return;
                }
                if (list != null) {
                    ArrayList arrayListT = v.t(list, hk.o.class);
                    BasePaymentFragment2 basePaymentFragment2 = this.this$0;
                    if (arrayListT.isEmpty()) {
                        return;
                    }
                    basePaymentFragment2.j3(k.f11278c.a(arrayListT));
                    FragmentActivity activity = basePaymentFragment2.getActivity();
                    kotlin.jvm.internal.i.d(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
                    kotlin.jvm.internal.i.e(supportFragmentManager, "activity as androidx.fra…y).supportFragmentManager");
                    k kVarW2 = basePaymentFragment2.W2();
                    if (kVarW2 != null) {
                        kVarW2.show(supportFragmentManager, "PaymentPopoverDialogFragment");
                    }
                }
            }
        }));
        X2().u1().f(this, new com.alibaba.arch.lifecycle.c(new kv1.l<String, kotlin.l>() { // from class: com.alibaba.global.payment.ui.fragments.BasePaymentFragment2$onBindViewModels$13
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable String str) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-843189471")) {
                    iSurgeon2.surgeon$dispatch("-843189471", new Object[]{this, str});
                } else {
                    if (str == null || str.length() <= 0) {
                        return;
                    }
                    BasePaymentFragment2.o3(this.this$0, str, 12);
                }
            }
        }));
        X2().p1().f(this, new com.alibaba.arch.lifecycle.c(new kv1.l<Boolean, kotlin.l>() { // from class: com.alibaba.global.payment.ui.fragments.BasePaymentFragment2$onBindViewModels$14
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return kotlin.l.a;
            }

            public final void invoke(boolean z10) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1783391458")) {
                    iSurgeon2.surgeon$dispatch("-1783391458", new Object[]{this, Boolean.valueOf(z10)});
                    return;
                }
                if (!z10) {
                    this.this$0.a3();
                    return;
                }
                k kVarW2 = this.this$0.W2();
                if (kVarW2 != null) {
                    kVarW2.dismissAllowingStateLoss();
                }
                this.this$0.l3();
            }
        }));
        X2().v1().f(this, new com.alibaba.arch.lifecycle.c(new kv1.l<kv1.l<? super Map<String, ? extends Object>, ? extends kotlin.l>, kotlin.l>() { // from class: com.alibaba.global.payment.ui.fragments.BasePaymentFragment2$onBindViewModels$15
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((kv1.l<? super Map<String, ? extends Object>, kotlin.l>) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull kv1.l<? super Map<String, ? extends Object>, kotlin.l> lVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1465173403")) {
                    iSurgeon2.surgeon$dispatch("1465173403", new Object[]{this, lVar});
                } else {
                    kotlin.jvm.internal.i.f(lVar, "it");
                    this.this$0.S2(lVar);
                }
            }
        }));
        X2().Y0().f(this, new f0() { // from class: com.alibaba.global.payment.ui.fragments.b
            @Override // androidx.p002lifecycle.f0
            public final void onChanged(Object obj) {
                switch (i10) {
                    case 0:
                        BasePaymentFragment2.L2((BasePaymentFragment2) this, (List) obj);
                        break;
                    case 1:
                        AIProductDetailFragment.g3((AIProductDetailFragment) this, (c60.c) obj);
                        break;
                    case 2:
                        AIProductDetailViewModel.O0((AIProductDetailViewModel) this, (z50.d) obj);
                        break;
                    case 3:
                        AddonViewManager.a((AddonViewManager) this, (JSONObject) obj);
                        break;
                    case 4:
                        AEFrontPaymentTestFragment.P2((AEFrontPaymentTestFragment) this, (com.alibaba.global.payment.sdk.request.c) obj);
                        break;
                    case 5:
                        OpenWalletResultRepository.a((OpenWalletResultRepository.tryAgain.1.1) this, obj);
                        break;
                    default:
                        pt.e.q((pt.e) this, (pt.e.c) obj);
                        break;
                }
            }
        });
        X2().getPageLoading().f(this, new f0() { // from class: com.alibaba.global.payment.ui.fragments.c
            @Override // androidx.p002lifecycle.f0
            public final void onChanged(Object obj) {
                switch (i10) {
                    case 0:
                        BasePaymentFragment2.F2((BasePaymentFragment2) this, (Boolean) obj);
                        break;
                    case 1:
                        AIProductDetailViewModel.S0((AIProductDetailViewModel.findSimilarChipVisible.1.recompute.1) this, (Boolean) obj);
                        break;
                    case 2:
                        KRHomeFragmentV5.m3((KRHomeFragmentV5) this, (com.aliexpress.module.home.homev3.dx.i) obj);
                        break;
                    default:
                        OpenWalletStartRepository.a((OpenWalletStartRepository.getRenderData.1.1) this, obj);
                        break;
                }
            }
        });
        X2().V0().f(this, new f0() { // from class: com.alibaba.global.payment.ui.fragments.d
            @Override // androidx.p002lifecycle.f0
            public final void onChanged(Object obj) {
                switch (i10) {
                    case 0:
                        BasePaymentFragment2.H2((BasePaymentFragment2) this, (Boolean) obj);
                        break;
                    case 1:
                        AIProductDetailViewModel.T0((AIProductDetailViewModel.findSimilarChipVisible.1.recompute.1) this, (Boolean) obj);
                        break;
                    case 2:
                        OpenWalletValuePageRepository.a((OpenWalletValuePageRepository.requestPage.1.1) this, obj);
                        break;
                    default:
                        BaseBonusListFragment.N2((BaseBonusListFragment) this, (com.alibaba.arch.i) obj);
                        break;
                }
            }
        });
        X2().O0().f(this, new com.alibaba.arch.lifecycle.c(new kv1.l<List<? extends AHETemplateItem>, kotlin.l>() { // from class: com.alibaba.global.payment.ui.fragments.BasePaymentFragment2$onBindViewModels$19
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List<? extends AHETemplateItem>) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable List<? extends AHETemplateItem> list) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-733090750")) {
                    iSurgeon2.surgeon$dispatch("-733090750", new Object[]{this, list});
                } else if (list != null) {
                    BasePaymentFragment2 basePaymentFragment2 = this.this$0;
                    if (list.isEmpty()) {
                        return;
                    }
                    basePaymentFragment2.f11243g.x(list);
                }
            }
        }));
        X2().z().f(this, new com.alibaba.arch.lifecycle.c(new kv1.l<Map<String, ? extends Object>, kotlin.l>() { // from class: com.alibaba.global.payment.ui.fragments.BasePaymentFragment2$onBindViewModels$20
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Map<String, ? extends Object>) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull Map<String, ? extends Object> map) {
                List<hk.a> listD;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-876069206")) {
                    iSurgeon2.surgeon$dispatch("-876069206", new Object[]{this, map});
                    return;
                }
                kotlin.jvm.internal.i.f(map, AHEScrollableLayout.MSG_PROPERTY_data);
                LiveData<List<hk.a>> liveDataP0 = this.this$0.X2().P0();
                if (liveDataP0 == null || (listD = liveDataP0.d()) == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : listD) {
                    if (obj instanceof hk.j) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((hk.j) it.next()).o0(map);
                }
            }
        }));
        X2().n1().f(this, new com.alibaba.arch.lifecycle.c(new kv1.l<Boolean, kotlin.l>() { // from class: com.alibaba.global.payment.ui.fragments.BasePaymentFragment2$onBindViewModels$21
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return kotlin.l.a;
            }

            public final void invoke(boolean z10) {
                k kVarW2;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1408741062")) {
                    iSurgeon2.surgeon$dispatch("-1408741062", new Object[]{this, Boolean.valueOf(z10)});
                } else {
                    if (!z10 || (kVarW2 = this.this$0.W2()) == null) {
                        return;
                    }
                    kVarW2.dismissAllowingStateLoss();
                }
            }
        }));
        final FragmentActivity activity = getActivity();
        if (activity != null) {
            X2().W().l(activity);
            X2().W().f(this, new com.alibaba.arch.lifecycle.c(new kv1.l<hk.a, kotlin.l>() { // from class: com.alibaba.global.payment.ui.fragments.BasePaymentFragment2$onBindViewModels$22
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((hk.a) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull hk.a aVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "334370462")) {
                        iSurgeon2.surgeon$dispatch("334370462", new Object[]{this, aVar});
                        return;
                    }
                    kotlin.jvm.internal.i.f(aVar, "it");
                    if (aVar instanceof com.alibaba.global.payment.ui.viewmodel.o) {
                        BasePaymentFragment2.M2(this.this$0).N0().b(activity, aVar.getData().getFields());
                    }
                }
            }));
        }
        X2().P0().f(this, new f0() { // from class: com.alibaba.global.payment.ui.fragments.e
            @Override // androidx.p002lifecycle.f0
            public final void onChanged(Object obj) {
                switch (i10) {
                    case 0:
                        BasePaymentFragment2.I2((BasePaymentFragment2) this, (List) obj);
                        break;
                    case 1:
                        AIDetailBottomBarHelper.g((AIDetailBottomBarHelper) this, (JSONObject) obj);
                        break;
                    case 2:
                        AIProductDetailViewModel.V0((AIProductDetailViewModel.findSimilarChipVisible.1.recompute.1) this, (Boolean) obj);
                        break;
                    case 3:
                        KRHomeFragmentV5.E2((FragmentActivity) this, (JSONObject) obj);
                        break;
                    case 4:
                        OpenWalletVerifyCodeRepository.a((OpenWalletVerifyCodeRepository.verifySmsCode.1.1) this, obj);
                        break;
                    case 5:
                        nq0.b.a((nq0.b) this, (Boolean) obj);
                        break;
                    default:
                        BaseBonusListFragment.I2((BaseBonusListFragment) this, (com.alibaba.arch.i) obj);
                        break;
                }
            }
        });
    }

    @NotNull
    public abstract PaymentPageViewModel f3();

    public void g3(@NotNull x0 x0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1103720252")) {
            iSurgeon.surgeon$dispatch("-1103720252", new Object[]{this, x0Var});
        } else {
            kotlin.jvm.internal.i.f(x0Var, "dxEngine");
        }
    }

    @Nullable
    public abstract String getSPM_B();

    public void h3() {
        com.alibaba.global.payment.sdk.model.c cVar = com.alibaba.global.payment.sdk.model.c.f11061a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1690560216")) {
            iSurgeon.surgeon$dispatch("-1690560216", new Object[]{this, cVar});
            return;
        }
        cVar.c("native$payButton", new com.alibaba.global.payment.ui.viewmodel.b0.a());
        cVar.c("native$paymentResultAction", PaymentPaymentResultActionViewModel.f11698g);
        cVar.c("native$placeOrderResultAction", e0.f11746f);
        cVar.c("native$groupBuy", u.f11838f);
        cVar.c("native$bridgeGop", hk.p.f13821i.a());
    }

    public final void i3(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1790936042")) {
            iSurgeon.surgeon$dispatch("1790936042", new Object[]{this, str});
            return;
        }
        Object context = getContext();
        if (!(context instanceof nk.b) || TextUtils.isEmpty(str)) {
            return;
        }
        ((nk.c) context).setBarTitle(str, null);
    }

    public final void j3(@Nullable k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2040712720")) {
            iSurgeon.surgeon$dispatch("2040712720", new Object[]{this, kVar});
        } else {
            this.f11239c = kVar;
        }
    }

    public void k3(@NotNull ErrorInfo errorInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "69415652")) {
            iSurgeon.surgeon$dispatch("69415652", new Object[]{this, errorInfo});
        }
    }

    public void l3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-665147040")) {
            iSurgeon.surgeon$dispatch("-665147040", new Object[]{this});
        }
    }

    @SuppressLint({"FragmentLiveDataObserve"})
    public final void m3(@NotNull hk.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-300325901")) {
            iSurgeon.surgeon$dispatch("-300325901", new Object[]{this, aVar});
        } else {
            kotlin.jvm.internal.i.f(aVar, "model");
            X2().E1(getContext(), aVar).f(this, new com.alibaba.aliexpresshd.home.ui.o(this, aVar, 1));
        }
    }

    public void n3(@Nullable String str, boolean z10, @Nullable String str2, @Nullable String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1841699871")) {
            iSurgeon.surgeon$dispatch("-1841699871", new Object[]{this, str, Boolean.valueOf(z10), null, null});
        } else {
            Toast.makeText(getContext(), str, 1).show();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        Context applicationContext;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "242098410")) {
            iSurgeon.surgeon$dispatch("242098410", new Object[]{this, bundle});
            return;
        }
        super.onActivityCreated(bundle);
        Context context = getContext();
        if (context != null && (applicationContext = context.getApplicationContext()) != null) {
            sj.f.f15910b = applicationContext;
        }
        sj.f.f15911c = U2();
        sj.f.f15912d = getSPM_B();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1207939817")) {
            iSurgeon.surgeon$dispatch("1207939817", new Object[]{this});
            return;
        }
        super.onDestroy();
        LinkedHashSet linkedHashSet = this.f11241e;
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            ((hk.a) it.next()).onCleared();
        }
        linkedHashSet.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "729612674")) {
            iSurgeon.surgeon$dispatch("729612674", new Object[]{this, view, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        super.onViewCreated(view, bundle);
        sj.f.f15911c = U2();
        sj.f.f15912d = getSPM_B();
        com.alibaba.global.payment.sdk.model.c cVar = com.alibaba.global.payment.sdk.model.c.f11061a;
        h3();
        c3(view);
        g3(this.f11242f);
        e3();
    }
}
