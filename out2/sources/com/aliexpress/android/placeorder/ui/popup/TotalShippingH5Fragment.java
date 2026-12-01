package com.aliexpress.android.placeorder.ui.popup;

import android.os.Bundle;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.standardmodal.WVStandardEventCenter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.module.service.IAdcService;
import com.aliexpress.component.webview.BaseWebViewFragment;
import com.aliexpress.component.webview.SimpleWebViewFragment;
import com.uc.webview.export.WebView;
import java.io.Serializable;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/popup/TotalShippingH5Fragment;", "Lcom/aliexpress/android/placeorder/ui/popup/POBaseDialogFragment;", "Lz0/b;", "<init>", "()V", "a", "TotalShippingWebViewFragment", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TotalShippingH5Fragment extends POBaseDialogFragment implements z0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a l = new a();

    @Nullable
    public String i;
    public final boolean j = b80.a.a.a();

    @NotNull
    public final kotlin.e k = kotlin.f.b(new kv1.a<IAdcService>() { // from class: com.aliexpress.android.placeorder.ui.popup.TotalShippingH5Fragment$adcService$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final IAdcService m910invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "917132995") ? (IAdcService) iSurgeon.surgeon$dispatch("917132995", new Object[]{this}) : (IAdcService) com.alibaba.droid.ripper.c.getServiceInstance(IAdcService.class);
        }
    });

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/popup/TotalShippingH5Fragment$TotalShippingWebViewFragment;", "Lcom/aliexpress/component/webview/SimpleWebViewFragment;", "<init>", "()V", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class TotalShippingWebViewFragment extends SimpleWebViewFragment {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final Animation onCreateAnimation(int i, boolean z, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "73632688")) {
                return (Animation) iSurgeon.surgeon$dispatch("73632688", new Object[]{this, Integer.valueOf(i), Boolean.valueOf(z), Integer.valueOf(i2)});
            }
            return null;
        }

        public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1979879507")) {
                iSurgeon.surgeon$dispatch("1979879507", new Object[]{this, view, bundle});
                return;
            }
            kotlin.jvm.internal.i.f(view, "view");
            super.onViewCreated(view, bundle);
            ((BaseWebViewFragment) this).k.setVisibility(8);
        }

        public final void w2(@Nullable WebView webView, @Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-972946608")) {
                iSurgeon.surgeon$dispatch("-972946608", new Object[]{this, webView, str, null});
            }
        }
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        public final void a(@Nullable android.taobao.windvane.webview.h hVar, @Nullable String str, @NotNull TotalShippingH5Fragment$onEvent$1$1 totalShippingH5Fragment$onEvent$1$1, @NotNull TotalShippingH5Fragment$onEvent$1$2 totalShippingH5Fragment$onEvent$1$2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-69177993")) {
                iSurgeon.surgeon$dispatch("-69177993", new Object[]{this, hVar, str, totalShippingH5Fragment$onEvent$1$1, totalShippingH5Fragment$onEvent$1$2});
            } else if (((Boolean) totalShippingH5Fragment$onEvent$1$1.invoke()).booleanValue()) {
                ((IAdcService) totalShippingH5Fragment$onEvent$1$2.invoke()).postGlobalEvent("po_shipping_data", JSON.parseObject(str));
            } else {
                WVStandardEventCenter.postNotificationToJS(hVar, "po_shipping_data", str);
            }
        }

        @JvmStatic
        @NotNull
        public final Fragment b(@NotNull TotalShippingH5Fragment$onCreateView$contentFragment$1 totalShippingH5Fragment$onCreateView$contentFragment$1, @NotNull TotalShippingH5Fragment$onCreateView$contentFragment$2 totalShippingH5Fragment$onCreateView$contentFragment$2, @NotNull TotalShippingH5Fragment$onCreateView$contentFragment$3 totalShippingH5Fragment$onCreateView$contentFragment$3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "127531258")) {
                return (Fragment) iSurgeon.surgeon$dispatch("127531258", new Object[]{this, "https://m.aliexpress.com/p/trade/alldiscount.html?from=shipping", totalShippingH5Fragment$onCreateView$contentFragment$1, totalShippingH5Fragment$onCreateView$contentFragment$2, totalShippingH5Fragment$onCreateView$contentFragment$3});
            }
            return ((Boolean) totalShippingH5Fragment$onCreateView$contentFragment$1.invoke()).booleanValue() ? ((IAdcService) totalShippingH5Fragment$onCreateView$contentFragment$2.invoke()).getFragment("https://m.aliexpress.com/p/trade/alldiscount.html?from=shipping", null) : (Fragment) totalShippingH5Fragment$onCreateView$contentFragment$3.invoke();
        }
    }

    public static final IAdcService K2(TotalShippingH5Fragment totalShippingH5Fragment) {
        totalShippingH5Fragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-841354503")) {
            return (IAdcService) iSurgeon.surgeon$dispatch("-841354503", new Object[]{totalShippingH5Fragment});
        }
        Object value = totalShippingH5Fragment.k.getValue();
        kotlin.jvm.internal.i.e(value, "<get-adcService>(...)");
        return (IAdcService) value;
    }

    public final boolean L2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-596464726") ? ((Boolean) iSurgeon.surgeon$dispatch("-596464726", new Object[]{this})).booleanValue() : this.j;
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.POBaseDialogFragment
    public final void onCreate(@Nullable Bundle bundle) {
        Serializable serializable;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-746283529")) {
            iSurgeon.surgeon$dispatch("-746283529", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setStyle(1, 2131952049);
        try {
            Bundle arguments = getArguments();
            this.i = (arguments == null || (serializable = arguments.getSerializable("floatFragJson")) == null) ? null : serializable.toString();
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.aliexpress.android.placeorder.ui.popup.TotalShippingH5Fragment$onCreateView$contentFragment$1] */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.aliexpress.android.placeorder.ui.popup.TotalShippingH5Fragment$onCreateView$contentFragment$2] */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.aliexpress.android.placeorder.ui.popup.TotalShippingH5Fragment$onCreateView$contentFragment$3] */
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
    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "951335213")) {
            return (View) iSurgeon.surgeon$dispatch("951335213", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(2131559517, (ViewGroup) null);
        Fragment fragmentB = l.b(new kv1.a<Boolean>() { // from class: com.aliexpress.android.placeorder.ui.popup.TotalShippingH5Fragment$onCreateView$contentFragment$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Boolean m911invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon2, "1561431615") ? (Boolean) iSurgeon2.surgeon$dispatch("1561431615", new Object[]{this}) : Boolean.valueOf(this.this$0.L2());
            }
        }, new kv1.a<IAdcService>() { // from class: com.aliexpress.android.placeorder.ui.popup.TotalShippingH5Fragment$onCreateView$contentFragment$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final IAdcService m912invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon2, "1497728627") ? (IAdcService) iSurgeon2.surgeon$dispatch("1497728627", new Object[]{this}) : TotalShippingH5Fragment.K2(this.this$0);
            }
        }, new kv1.a<Fragment>() { // from class: com.aliexpress.android.placeorder.ui.popup.TotalShippingH5Fragment$onCreateView$contentFragment$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Fragment m913invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1713517042")) {
                    return (Fragment) iSurgeon2.surgeon$dispatch("-1713517042", new Object[]{this});
                }
                TotalShippingH5Fragment.TotalShippingWebViewFragment totalShippingWebViewFragment = new TotalShippingH5Fragment.TotalShippingWebViewFragment();
                TotalShippingH5Fragment totalShippingH5Fragment = this.this$0;
                totalShippingWebViewFragment.c3();
                totalShippingWebViewFragment.M2();
                totalShippingWebViewFragment.N2("https://m.aliexpress.com/p/trade/alldiscount.html?from=shipping");
                totalShippingH5Fragment.getClass();
                return totalShippingWebViewFragment;
            }
        });
        viewInflate.findViewById(2131362901).setLayoutParams(new FrameLayout.LayoutParams(-1, (int) (((double) com.aliexpress.service.utils.a.h(getContext())) * 0.7d), 80));
        z0.d.c().a(this);
        FragmentManager childFragmentManager = getChildFragmentManager();
        childFragmentManager.getClass();
        androidx.fragment.app.b bVar = new androidx.fragment.app.b(childFragmentManager);
        bVar.j(2131362901, fragmentB, (String) null);
        bVar.k(0, 0, 0, 0);
        bVar.o(false);
        return viewInflate;
    }

    public final void onDestroyView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1957987602")) {
            iSurgeon.surgeon$dispatch("1957987602", new Object[]{this});
        } else {
            super/*androidx.fragment.app.n*/.onDestroyView();
            z0.d.c().f(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.aliexpress.android.placeorder.ui.popup.TotalShippingH5Fragment$onEvent$1$1] */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.aliexpress.android.placeorder.ui.popup.TotalShippingH5Fragment$onEvent$1$2] */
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
    public final z0.c onEvent(int i, @Nullable z0.a aVar, @NotNull Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-247358657")) {
            return (z0.c) iSurgeon.surgeon$dispatch("-247358657", new Object[]{this, Integer.valueOf(i), aVar, objArr});
        }
        if (i != 3005) {
            return new z0.c(false);
        }
        try {
            Object obj = objArr[0];
            JSONObject object = JSON.parseObject(obj != null ? obj.toString() : null);
            String string = object != null ? object.getString("event") : null;
            if (string != null) {
                int iHashCode = string.hashCode();
                if (iHashCode != 1113176685) {
                    if (iHashCode != 1545365095) {
                        if (iHashCode == 1558995474 && string.equals("po_shipping_ready")) {
                            a aVar2 = l;
                            Object obj2 = objArr[1];
                            kotlin.jvm.internal.i.d(obj2, "null cannot be cast to non-null type android.taobao.windvane.jsbridge.WVCallBackContext");
                            aVar2.a(((WVCallBackContext) obj2).getWebview(), this.i, new kv1.a<Boolean>() { // from class: com.aliexpress.android.placeorder.ui.popup.TotalShippingH5Fragment$onEvent$1$1
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                {
                                    super(0);
                                }

                                @NotNull
                                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                                public final Boolean m914invoke() {
                                    ISurgeon iSurgeon2 = $surgeonFlag;
                                    return InstrumentAPI.support(iSurgeon2, "1646296588") ? (Boolean) iSurgeon2.surgeon$dispatch("1646296588", new Object[]{this}) : Boolean.valueOf(this.$this_runCatching.L2());
                                }
                            }, new kv1.a<IAdcService>() { // from class: com.aliexpress.android.placeorder.ui.popup.TotalShippingH5Fragment$onEvent$1$2
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                {
                                    super(0);
                                }

                                @NotNull
                                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                                public final IAdcService m915invoke() {
                                    ISurgeon iSurgeon2 = $surgeonFlag;
                                    return InstrumentAPI.support(iSurgeon2, "144830656") ? (IAdcService) iSurgeon2.surgeon$dispatch("144830656", new Object[]{this}) : TotalShippingH5Fragment.K2(this.$this_runCatching);
                                }
                            });
                            return new z0.c(true);
                        }
                    } else if (string.equals("po_shipping_close")) {
                        ke.i.F(getPage(), "po_shipping_close", new LinkedHashMap());
                        dismiss();
                    }
                } else if (string.equals("po_shipping_select")) {
                    ke.i.F(getPage(), "po_shipping_select", new LinkedHashMap());
                    H2(10091, "po_shipping_select_event", object.getJSONObject("param"));
                    dismiss();
                }
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        return new z0.c(true);
    }
}
