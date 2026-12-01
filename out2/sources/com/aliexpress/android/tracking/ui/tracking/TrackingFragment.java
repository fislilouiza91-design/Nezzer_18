package com.aliexpress.android.tracking.ui.tracking;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpresshd.home.splash.x;
import com.alibaba.arch.h;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.ui.widgets.q;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCAdapterHelper;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.android.moduleaidetail.ui.j0;
import com.aliexpress.android.moduleaidetail.ui.k0;
import com.aliexpress.android.moduleaidetail.ui.l0;
import com.aliexpress.android.moduleaidetail.ui.m0;
import com.aliexpress.android.tracking.ui.floors.rcmd.RcmdProvider;
import com.aliexpress.android.tracking.ui.render.TrackingRenderContext;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.module.launcher.BaseInitApplication;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kb0.c;
import kotlin.Metadata;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import kotlin.l;
import lt.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/android/tracking/ui/tracking/TrackingFragment;", "Lcom/aliexpress/framework/base/AEBasicFragment;", "<init>", "()V", "a", "b", "harness-tracking_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TrackingFragment extends AEBasicFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a i = new a();
    public com.aliexpress.android.tracking.ui.tracking.a b;
    public q90.b c;
    public TrackingRenderContext d;
    public m90.a e;

    @NotNull
    public final io.reactivex.disposables.a a = new io.reactivex.disposables.a();

    @NotNull
    public final e f = f.b(new kv1.a<o90.a>() { // from class: com.aliexpress.android.tracking.ui.tracking.TrackingFragment$ultronTracker$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        @NotNull
        public final o90.a invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1767012980")) {
                return (o90.a) iSurgeon.surgeon$dispatch("1767012980", new Object[]{this});
            }
            TrackingFragment trackingFragment = this.this$0;
            return new o90.a(trackingFragment, new c(trackingFragment.getPageId()));
        }
    });

    @NotNull
    public final n90.a g = new n90.a(new kv1.a<Boolean>() { // from class: com.aliexpress.android.tracking.ui.tracking.TrackingFragment$pageEventGateway$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Boolean m955invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1104102028") ? (Boolean) iSurgeon.surgeon$dispatch("1104102028", new Object[]{this}) : Boolean.valueOf(this.this$0.isAlive());
        }
    });

    @NotNull
    public final n90.b h = new n90.b();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        @NotNull
        public final TrackingFragment a(@Nullable Uri uri) {
            HashMap map;
            Set<String> queryParameterNames;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-810648489")) {
                return (TrackingFragment) iSurgeon.surgeon$dispatch("-810648489", new Object[]{this, uri});
            }
            TrackingFragment trackingFragment = new TrackingFragment();
            Bundle bundle = new Bundle();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1859665274")) {
                map = (HashMap) iSurgeon2.surgeon$dispatch("1859665274", new Object[]{TrackingFragment.i, uri});
            } else {
                HashMap map2 = new HashMap();
                if (uri != null && (queryParameterNames = uri.getQueryParameterNames()) != null) {
                    for (String str : queryParameterNames) {
                        String queryParameter = uri.getQueryParameter(str);
                        if (queryParameter != null) {
                            i.e(str, "key");
                            map2.put(str, queryParameter);
                        }
                    }
                }
                map = map2;
            }
            bundle.putSerializable("params_key", map);
            trackingFragment.setArguments(bundle);
            return trackingFragment;
        }
    }

    public final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public final void a(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1288092817")) {
                iSurgeon.surgeon$dispatch("-1288092817", new Object[]{this, str});
                return;
            }
            q90.b bVar = TrackingFragment.this.c;
            if (bVar != null) {
                bVar.x1(str);
            } else {
                i.o("viewModel");
                throw null;
            }
        }

        public final void b(@NotNull Activity activity, @NotNull JSONObject jSONObject, @Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2100649577")) {
                iSurgeon.surgeon$dispatch("-2100649577", new Object[]{this, activity, jSONObject, obj});
                return;
            }
            i.f(activity, "activity");
            i.f(jSONObject, AHEWrapperView.DATA);
            com.aliexpress.android.tracking.ui.dialog.c.g.a(activity, jSONObject, obj);
        }

        public final void c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "492765346")) {
                iSurgeon.surgeon$dispatch("492765346", new Object[]{this});
                return;
            }
            q90.b bVar = TrackingFragment.this.c;
            if (bVar != null) {
                bVar.u1();
            } else {
                i.o("viewModel");
                throw null;
            }
        }

        public final void d(@Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1837109019")) {
                iSurgeon.surgeon$dispatch("1837109019", new Object[]{this, jSONObject});
                return;
            }
            q90.b bVar = TrackingFragment.this.c;
            if (bVar != null) {
                bVar.q1(jSONObject);
            } else {
                i.o("viewModel");
                throw null;
            }
        }
    }

    public static final class c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2022862336")) {
                iSurgeon.surgeon$dispatch("-2022862336", new Object[]{this});
                return;
            }
            q90.b bVar = TrackingFragment.this.c;
            if (bVar != null) {
                bVar.v1();
            } else {
                i.o("viewModel");
                throw null;
            }
        }
    }

    public static final class d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public d() {
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1392903757")) {
                iSurgeon.surgeon$dispatch("-1392903757", new Object[]{this});
                return;
            }
            q90.b bVar = TrackingFragment.this.c;
            if (bVar != null) {
                bVar.u1();
            } else {
                i.o("viewModel");
                throw null;
            }
        }
    }

    public static void E2(TrackingFragment trackingFragment, HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-549742185")) {
            iSurgeon.surgeon$dispatch("-549742185", new Object[]{trackingFragment, map});
        } else {
            ke.i.B(trackingFragment, true, map);
        }
    }

    public static void F2(TrackingFragment trackingFragment, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1826420921")) {
            iSurgeon.surgeon$dispatch("-1826420921", new Object[]{trackingFragment, str});
            return;
        }
        if (str != null) {
            m90.a aVar = trackingFragment.e;
            if (aVar != null) {
                aVar.b(str);
            } else {
                i.o("rcmdController");
                throw null;
            }
        }
    }

    public static void G2(TrackingFragment trackingFragment, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1560295175")) {
            iSurgeon.surgeon$dispatch("1560295175", new Object[]{trackingFragment, str});
            return;
        }
        com.aliexpress.android.tracking.ui.tracking.a aVar = trackingFragment.b;
        if (aVar != null) {
            aVar.e(str);
        } else {
            i.o("views");
            throw null;
        }
    }

    public static void H2(TrackingFragment trackingFragment, h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "487115976")) {
            iSurgeon.surgeon$dispatch("487115976", new Object[]{trackingFragment, hVar});
            return;
        }
        com.aliexpress.android.tracking.ui.tracking.a aVar = trackingFragment.b;
        if (aVar != null) {
            aVar.d(hVar != null ? hVar.a : null);
        } else {
            i.o("views");
            throw null;
        }
    }

    public static void I2(TrackingFragment trackingFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2142466411")) {
            iSurgeon.surgeon$dispatch("2142466411", new Object[]{trackingFragment, view});
            return;
        }
        q90.b bVar = trackingFragment.c;
        if (bVar != null) {
            bVar.v1();
        } else {
            i.o("viewModel");
            throw null;
        }
    }

    public static void J2(TrackingFragment trackingFragment, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1042940875")) {
            iSurgeon.surgeon$dispatch("1042940875", new Object[]{trackingFragment, list});
            return;
        }
        if (list != null) {
            TrackingRenderContext trackingRenderContext = trackingFragment.d;
            if (trackingRenderContext != null) {
                trackingRenderContext.d(list);
            } else {
                i.o("renderContext");
                throw null;
            }
        }
    }

    public static void K2(TrackingFragment trackingFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "933224172")) {
            iSurgeon.surgeon$dispatch("933224172", new Object[]{trackingFragment, view});
            return;
        }
        FragmentActivity activity = trackingFragment.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-886357294") ? (String) iSurgeon.surgeon$dispatch("-886357294", new Object[]{this}) : "AEShippingTracking";
    }

    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-117732670")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-117732670", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1590310152")) {
            iSurgeon.surgeon$dispatch("-1590310152", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        this.h.a(new c());
        this.g.a(new d());
    }

    /* JADX WARN: Type inference failed for: r15v0, types: [com.aliexpress.android.tracking.ui.tracking.TrackingFragment$initComponents$components$1] */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.aliexpress.android.tracking.ui.tracking.TrackingFragment$initComponents$components$3] */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.aliexpress.android.tracking.ui.tracking.TrackingFragment$initComponents$components$2] */
    /* JADX WARN: Type inference failed for: r8v9, types: [com.aliexpress.android.tracking.ui.tracking.TrackingFragment$initComponents$2] */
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
    @NotNull
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        char c2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-9168500")) {
            return (View) iSurgeon.surgeon$dispatch("-9168500", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        i.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(2131560720, viewGroup, false);
        i.e(viewInflate, "rootView");
        this.b = new com.aliexpress.android.tracking.ui.tracking.a(viewInflate);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-808603023")) {
            iSurgeon2.surgeon$dispatch("-808603023", new Object[]{this});
            c2 = 0;
        } else {
            Bundle arguments = getArguments();
            Serializable serializable = arguments != null ? arguments.getSerializable("params_key") : null;
            HashMap<String, String> map = serializable instanceof HashMap ? (HashMap) serializable : null;
            h90.a aVar = h90.a.a;
            BaseInitApplication context = getContext();
            if (context == null) {
                context = com.aidc.immortal.a.a;
            }
            i.e(context, "context ?: ApplicationContext.getContext()");
            if (map == null) {
                map = new HashMap<>();
            }
            c2 = 0;
            h90.a.C0130a c0130aA = aVar.a(context, this.a, map, new h90.a.b(new kv1.a<l>() { // from class: com.aliexpress.android.tracking.ui.tracking.TrackingFragment$initComponents$components$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m953invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m953invoke() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-1061876414")) {
                        iSurgeon3.surgeon$dispatch("-1061876414", new Object[]{this});
                        return;
                    }
                    m90.a aVar2 = this.this$0.e;
                    if (aVar2 != null) {
                        aVar2.c();
                    } else {
                        i.o("rcmdController");
                        throw null;
                    }
                }
            }, new kv1.a<l>() { // from class: com.aliexpress.android.tracking.ui.tracking.TrackingFragment$initComponents$components$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m954invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m954invoke() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-932793695")) {
                        iSurgeon3.surgeon$dispatch("-932793695", new Object[]{this});
                    } else {
                        fd0.a.a.a().b(this.this$0.getPage());
                    }
                }
            }, new kv1.l<lt.d, l>() { // from class: com.aliexpress.android.tracking.ui.tracking.TrackingFragment$initComponents$components$3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((d) obj);
                    return l.a;
                }

                public final void invoke(@NotNull d dVar) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-826907703")) {
                        iSurgeon3.surgeon$dispatch("-826907703", new Object[]{this, dVar});
                        return;
                    }
                    i.f(dVar, "floor");
                    a aVar2 = this.this$0.b;
                    if (aVar2 != null) {
                        aVar2.a().notifyItemDataSetChanged(dVar);
                    } else {
                        i.o("views");
                        throw null;
                    }
                }
            }));
            this.c = c0130aA.b();
            com.aliexpress.android.tracking.ui.tracking.a aVar2 = this.b;
            if (aVar2 == null) {
                i.o("views");
                throw null;
            }
            ANCContainerView aNCContainerViewA = aVar2.a();
            Lifecycle lifecycle = getLifecycle();
            i.e(lifecycle, "lifecycle");
            m90.a aVar3 = new m90.a(aNCContainerViewA, lifecycle, this);
            q90.b bVar = this.c;
            if (bVar == null) {
                i.o("viewModel");
                throw null;
            }
            q90.d dVarT1 = bVar.t1();
            if (dVarT1 == null) {
                dVarT1 = null;
            }
            aVar3.a(dVarT1);
            this.e = aVar3;
            c0130aA.a().a(new RcmdProvider.a());
            com.aliexpress.android.tracking.ui.tracking.a aVar4 = this.b;
            if (aVar4 == null) {
                i.o("views");
                throw null;
            }
            ANCAdapterHelper adapterHelper = aVar4.a().getAdapterHelper();
            ISurgeon iSurgeon3 = $surgeonFlag;
            adapterHelper.n(new RcmdProvider(InstrumentAPI.support(iSurgeon3, "1410583516") ? (o90.a) iSurgeon3.surgeon$dispatch("1410583516", new Object[]{this}) : (o90.a) this.f.getValue(), new kv1.a<l>() { // from class: com.aliexpress.android.tracking.ui.tracking.TrackingFragment$initComponents$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m952invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m952invoke() {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-41150015")) {
                        iSurgeon4.surgeon$dispatch("-41150015", new Object[]{this});
                        return;
                    }
                    m90.a aVar5 = this.this$0.e;
                    if (aVar5 != null) {
                        aVar5.d();
                    } else {
                        i.o("rcmdController");
                        throw null;
                    }
                }
            }), "shipping_tracking_more_to_love");
        }
        com.aliexpress.android.tracking.ui.tracking.a aVar5 = this.b;
        if (aVar5 == null) {
            i.o("views");
            throw null;
        }
        aVar5.c().setOnClickListener(new x(this, 5));
        com.aliexpress.android.tracking.ui.tracking.a aVar6 = this.b;
        if (aVar6 == null) {
            i.o("views");
            throw null;
        }
        aVar6.b().setOnClickListener(new q(this, 4));
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1094376175")) {
            Object[] objArr = new Object[1];
            objArr[c2] = this;
            iSurgeon4.surgeon$dispatch("1094376175", objArr);
        } else {
            com.aliexpress.android.tracking.ui.tracking.a aVar7 = this.b;
            if (aVar7 == null) {
                i.o("views");
                throw null;
            }
            ANCContainerView aNCContainerViewA2 = aVar7.a();
            Lifecycle lifecycle2 = getLifecycle();
            i.e(lifecycle2, "lifecycle");
            aNCContainerViewA2.bindObserver(lifecycle2);
            RecyclerView recyclerView = aNCContainerViewA2.getRecyclerView();
            if (recyclerView != null) {
                recyclerView.setItemAnimator((RecyclerView.ItemAnimator) null);
            }
            q90.b bVar2 = this.c;
            if (bVar2 == null) {
                i.o("viewModel");
                throw null;
            }
            aNCContainerViewA2.setViewModel(bVar2);
            aNCContainerViewA2.setLayoutType(ANCContainerView.LayoutType.LAYOUT_STAGGERED);
            com.aliexpress.android.tracking.ui.tracking.a aVar8 = this.b;
            if (aVar8 == null) {
                i.o("views");
                throw null;
            }
            this.d = new TrackingRenderContext(aVar8.a(), this, new b());
            Lifecycle lifecycle3 = getLifecycle();
            TrackingRenderContext trackingRenderContext = this.d;
            if (trackingRenderContext == null) {
                i.o("renderContext");
                throw null;
            }
            lifecycle3.a(trackingRenderContext);
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-1866552708")) {
            Object[] objArr2 = new Object[1];
            objArr2[c2] = this;
            iSurgeon5.surgeon$dispatch("-1866552708", objArr2);
        } else {
            q90.b bVar3 = this.c;
            if (bVar3 == null) {
                i.o("viewModel");
                throw null;
            }
            q90.d dVarT2 = bVar3.t1();
            dVarT2.getState().f(getViewLifecycleOwner(), new j0(this, 2));
            dVarT2.P().f(getViewLifecycleOwner(), new k0(this, 1));
            dVarT2.Q().f(getViewLifecycleOwner(), new l0(this, 1));
            dVarT2.O().f(getViewLifecycleOwner(), new com.alibaba.global.payment.cards.a(this, 3));
            q90.b bVar4 = this.c;
            if (bVar4 == null) {
                i.o("viewModel");
                throw null;
            }
            bVar4.s1().f(getViewLifecycleOwner(), new m0(this, 2));
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "213056874")) {
            Object[] objArr3 = new Object[1];
            objArr3[c2] = this;
            iSurgeon6.surgeon$dispatch("213056874", objArr3);
            return viewInflate;
        }
        Context context2 = getContext();
        if (context2 != null && g90.a.a.a()) {
            ToastUtil.b(context2, 0, "harness tracking");
        }
        return viewInflate;
    }

    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1866928696")) {
            iSurgeon.surgeon$dispatch("1866928696", new Object[]{this});
            return;
        }
        this.g.b();
        this.h.b();
        this.a.dispose();
        super.onDestroy();
    }

    public final void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1113267317")) {
            iSurgeon.surgeon$dispatch("-1113267317", new Object[]{this});
            return;
        }
        super.onResume();
        q90.b bVar = this.c;
        if (bVar != null) {
            bVar.r1();
        } else {
            i.o("viewModel");
            throw null;
        }
    }
}
