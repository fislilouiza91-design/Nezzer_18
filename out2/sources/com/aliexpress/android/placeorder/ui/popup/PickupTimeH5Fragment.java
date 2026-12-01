package com.aliexpress.android.placeorder.ui.popup;

import android.content.Context;
import android.os.Bundle;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.standardmodal.WVStandardEventCenter;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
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
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/popup/PickupTimeH5Fragment;", "Lcom/aliexpress/android/placeorder/ui/popup/POBaseDialogFragment;", "Lz0/b;", "<init>", "()V", "a", "CustomWebViewFragment", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PickupTimeH5Fragment extends POBaseDialogFragment implements z0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a n = new a();
    public Fragment i;

    @Nullable
    public String j;
    public View k;
    public final boolean l = b80.a.a.a();

    @NotNull
    public final kotlin.e m = kotlin.f.b(new kv1.a<IAdcService>() { // from class: com.aliexpress.android.placeorder.ui.popup.PickupTimeH5Fragment$adcService$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final IAdcService m904invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1251584") ? (IAdcService) iSurgeon.surgeon$dispatch("-1251584", new Object[]{this}) : (IAdcService) com.alibaba.droid.ripper.c.getServiceInstance(IAdcService.class);
        }
    });

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/popup/PickupTimeH5Fragment$CustomWebViewFragment;", "Lcom/aliexpress/component/webview/SimpleWebViewFragment;", "<init>", "()V", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class CustomWebViewFragment extends SimpleWebViewFragment {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final Animation onCreateAnimation(int i, boolean z, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-715910594")) {
                return (Animation) iSurgeon.surgeon$dispatch("-715910594", new Object[]{this, Integer.valueOf(i), Boolean.valueOf(z), Integer.valueOf(i2)});
            }
            return null;
        }

        public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "182411873")) {
                iSurgeon.surgeon$dispatch("182411873", new Object[]{this, view, bundle});
                return;
            }
            kotlin.jvm.internal.i.f(view, "view");
            super.onViewCreated(view, bundle);
            ((BaseWebViewFragment) this).k.setVisibility(8);
        }

        public final void w2(@Nullable WebView webView, @Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-589310974")) {
                iSurgeon.surgeon$dispatch("-589310974", new Object[]{this, webView, str, null});
            }
        }
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        public final void a(@Nullable android.taobao.windvane.webview.h hVar, @Nullable String str, @NotNull PickupTimeH5Fragment$onEvent$1$1 pickupTimeH5Fragment$onEvent$1$1, @NotNull PickupTimeH5Fragment$onEvent$1$2 pickupTimeH5Fragment$onEvent$1$2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "248633242")) {
                iSurgeon.surgeon$dispatch("248633242", new Object[]{this, hVar, str, pickupTimeH5Fragment$onEvent$1$1, pickupTimeH5Fragment$onEvent$1$2});
            } else if (((Boolean) pickupTimeH5Fragment$onEvent$1$1.invoke()).booleanValue()) {
                ((IAdcService) pickupTimeH5Fragment$onEvent$1$2.invoke()).postGlobalEvent("SAPickupTimePageData", JSON.parseObject(str));
            } else {
                WVStandardEventCenter.postNotificationToJS(hVar, "SAPickupTimePageData", str);
            }
        }

        @JvmStatic
        @NotNull
        public final Fragment b(@NotNull String str, @NotNull AnonymousClass1 anonymousClass1, @NotNull AnonymousClass2 anonymousClass2, @NotNull AnonymousClass3 anonymousClass3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-241917795")) {
                return (Fragment) iSurgeon.surgeon$dispatch("-241917795", new Object[]{this, str, anonymousClass1, anonymousClass2, anonymousClass3});
            }
            return ((Boolean) anonymousClass1.invoke()).booleanValue() ? ((IAdcService) anonymousClass2.invoke()).getFragment(str, null) : (Fragment) anonymousClass3.invoke();
        }
    }

    public static final IAdcService K2(PickupTimeH5Fragment pickupTimeH5Fragment) {
        pickupTimeH5Fragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1620527882")) {
            return (IAdcService) iSurgeon.surgeon$dispatch("-1620527882", new Object[]{pickupTimeH5Fragment});
        }
        Object value = pickupTimeH5Fragment.m.getValue();
        kotlin.jvm.internal.i.e(value, "<get-adcService>(...)");
        return (IAdcService) value;
    }

    public final boolean L2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2145282803") ? ((Boolean) iSurgeon.surgeon$dispatch("-2145282803", new Object[]{this})).booleanValue() : this.l;
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1033861974") ? (String) iSurgeon.surgeon$dispatch("1033861974", new Object[]{this}) : "PickupTime4PO";
    }

    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-162145602")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-162145602", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.POBaseDialogFragment
    public final void onCreate(@Nullable Bundle bundle) {
        Serializable serializable;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1007512588")) {
            iSurgeon.surgeon$dispatch("-1007512588", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setStyle(1, 2131952049);
        try {
            Bundle arguments = getArguments();
            this.j = (arguments == null || (serializable = arguments.getSerializable("floatFragJson")) == null) ? null : serializable.toString();
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        z0.d.c().a(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.aliexpress.android.placeorder.ui.popup.PickupTimeH5Fragment$onCreateView$1] */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.aliexpress.android.placeorder.ui.popup.PickupTimeH5Fragment$onCreateView$2] */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.aliexpress.android.placeorder.ui.popup.PickupTimeH5Fragment$onCreateView$3] */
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
        int iIntValue;
        Display defaultDisplay;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "427490064")) {
            return (View) iSurgeon.surgeon$dispatch("427490064", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(2131559517, (ViewGroup) null);
        kotlin.jvm.internal.i.e(viewInflate, "inflater.inflate(R.layou…popup_webcontainer, null)");
        this.k = viewInflate;
        Bundle arguments = getArguments();
        final String string = arguments != null ? arguments.getString("schema") : null;
        if (string == null) {
            string = "https://pre-fn.aliexpress.com/p/trade/timeSelect.html?_addShare=no&_login=yes&popup_ratio=0.8";
        }
        this.i = n.b(string, new kv1.a<Boolean>() { // from class: com.aliexpress.android.placeorder.ui.popup.PickupTimeH5Fragment.onCreateView.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Boolean m905invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon2, "-368750943") ? (Boolean) iSurgeon2.surgeon$dispatch("-368750943", new Object[]{this}) : Boolean.valueOf(PickupTimeH5Fragment.this.L2());
            }
        }, new kv1.a<IAdcService>() { // from class: com.aliexpress.android.placeorder.ui.popup.PickupTimeH5Fragment.onCreateView.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final IAdcService m906invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon2, "-2018590763") ? (IAdcService) iSurgeon2.surgeon$dispatch("-2018590763", new Object[]{this}) : PickupTimeH5Fragment.K2(PickupTimeH5Fragment.this);
            }
        }, new kv1.a<Fragment>() { // from class: com.aliexpress.android.placeorder.ui.popup.PickupTimeH5Fragment.onCreateView.3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Fragment m907invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1108787988")) {
                    return (Fragment) iSurgeon2.surgeon$dispatch("-1108787988", new Object[]{this});
                }
                CustomWebViewFragment customWebViewFragment = new CustomWebViewFragment();
                String str = string;
                customWebViewFragment.c3();
                customWebViewFragment.M2();
                customWebViewFragment.N2(str);
                return customWebViewFragment;
            }
        });
        View view = this.k;
        if (view == null) {
            kotlin.jvm.internal.i.o("containerView");
            throw null;
        }
        View viewFindViewById = view.findViewById(2131362901);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1452551688")) {
            iIntValue = ((Integer) iSurgeon2.surgeon$dispatch("1452551688", new Object[]{this})).intValue();
        } else {
            Context context = getContext();
            Object systemService = context != null ? context.getSystemService("window") : null;
            WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
            DisplayMetrics displayMetrics = new DisplayMetrics();
            if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
                defaultDisplay.getMetrics(displayMetrics);
            }
            iIntValue = displayMetrics.heightPixels;
        }
        viewFindViewById.setLayoutParams(new FrameLayout.LayoutParams(-1, (int) (((double) iIntValue) * 0.7d), 80));
        FragmentManager childFragmentManager = getChildFragmentManager();
        childFragmentManager.getClass();
        androidx.fragment.app.b bVar = new androidx.fragment.app.b(childFragmentManager);
        Fragment fragment = this.i;
        if (fragment == null) {
            kotlin.jvm.internal.i.o("mSimpleWebViewFragment");
            throw null;
        }
        bVar.j(2131362901, fragment, (String) null);
        bVar.k(0, 0, 0, 0);
        bVar.o(false);
        ke.i.f(getPage(), "showPage", new LinkedHashMap());
        View view2 = this.k;
        if (view2 != null) {
            return view2;
        }
        kotlin.jvm.internal.i.o("containerView");
        throw null;
    }

    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1822515764")) {
            iSurgeon.surgeon$dispatch("1822515764", new Object[]{this});
        } else {
            super.onDestroy();
            z0.d.c().f(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.aliexpress.android.placeorder.ui.popup.PickupTimeH5Fragment$onEvent$1$1] */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.aliexpress.android.placeorder.ui.popup.PickupTimeH5Fragment$onEvent$1$2] */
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
    public final z0.c onEvent(int i, @Nullable z0.a aVar, @NotNull Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1171935356")) {
            return (z0.c) iSurgeon.surgeon$dispatch("1171935356", new Object[]{this, Integer.valueOf(i), aVar, objArr});
        }
        if (i == 3005) {
            try {
                Object obj = objArr[0];
                JSONObject object = JSON.parseObject(obj != null ? obj.toString() : null);
                String string = object != null ? object.getString("event") : null;
                if (string != null) {
                    int iHashCode = string.hashCode();
                    if (iHashCode != -1619737400) {
                        if (iHashCode != 42159634) {
                            if (iHashCode == 55790013 && string.equals("SAPickupTimePageReady")) {
                                ke.i.F(getPage(), "SAPickupTimePageReady", new LinkedHashMap());
                                a aVar2 = n;
                                Object obj2 = objArr[1];
                                kotlin.jvm.internal.i.d(obj2, "null cannot be cast to non-null type android.taobao.windvane.jsbridge.WVCallBackContext");
                                aVar2.a(((WVCallBackContext) obj2).getWebview(), this.j, new kv1.a<Boolean>() { // from class: com.aliexpress.android.placeorder.ui.popup.PickupTimeH5Fragment$onEvent$1$1
                                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                    {
                                        super(0);
                                    }

                                    @NotNull
                                    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                                    public final Boolean m908invoke() {
                                        ISurgeon iSurgeon2 = $surgeonFlag;
                                        return InstrumentAPI.support(iSurgeon2, "1378546863") ? (Boolean) iSurgeon2.surgeon$dispatch("1378546863", new Object[]{this}) : Boolean.valueOf(this.$this_runCatching.L2());
                                    }
                                }, new kv1.a<IAdcService>() { // from class: com.aliexpress.android.placeorder.ui.popup.PickupTimeH5Fragment$onEvent$1$2
                                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                    {
                                        super(0);
                                    }

                                    @NotNull
                                    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                                    public final IAdcService m909invoke() {
                                        ISurgeon iSurgeon2 = $surgeonFlag;
                                        return InstrumentAPI.support(iSurgeon2, "115205347") ? (IAdcService) iSurgeon2.surgeon$dispatch("115205347", new Object[]{this}) : PickupTimeH5Fragment.K2(this.$this_runCatching);
                                    }
                                });
                                return new z0.c(true);
                            }
                        } else if (string.equals("SAPickupTimePageClose")) {
                            ke.i.F(getPage(), "SAPickupTimePageClose", new LinkedHashMap());
                            dismiss();
                        }
                    } else if (string.equals("SAPickupTimeConfirmed")) {
                        ke.i.F(getPage(), "SAPickupTimeConfirmed", new LinkedHashMap());
                        H2(10092, "sa_pickup_time_select_event", object.getJSONObject("param"));
                        dismiss();
                    }
                }
                Result.constructor-impl(kotlin.l.a);
                return null;
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
        return null;
    }
}
