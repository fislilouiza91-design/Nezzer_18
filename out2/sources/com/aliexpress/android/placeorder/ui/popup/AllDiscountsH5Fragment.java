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
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/popup/AllDiscountsH5Fragment;", "Lcom/aliexpress/android/placeorder/ui/popup/POBaseDialogFragment;", "Lz0/b;", "<init>", "()V", "AllDiscountWebViewFragment", "a", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AllDiscountsH5Fragment extends POBaseDialogFragment implements z0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a m = new a();

    @Nullable
    public String i;
    public View j;
    public final boolean k = b80.a.a.a();

    @NotNull
    public final kotlin.e l = kotlin.f.b(new kv1.a<IAdcService>() { // from class: com.aliexpress.android.placeorder.ui.popup.AllDiscountsH5Fragment$adcService$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final IAdcService m898invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "960228744") ? (IAdcService) iSurgeon.surgeon$dispatch("960228744", new Object[]{this}) : (IAdcService) com.alibaba.droid.ripper.c.getServiceInstance(IAdcService.class);
        }
    });

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/popup/AllDiscountsH5Fragment$AllDiscountWebViewFragment;", "Lcom/aliexpress/component/webview/SimpleWebViewFragment;", "<init>", "()V", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class AllDiscountWebViewFragment extends SimpleWebViewFragment {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final Animation onCreateAnimation(int i, boolean z, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-127683237")) {
                return (Animation) iSurgeon.surgeon$dispatch("-127683237", new Object[]{this, Integer.valueOf(i), Boolean.valueOf(z), Integer.valueOf(i2)});
            }
            return null;
        }

        public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "147269822")) {
                iSurgeon.surgeon$dispatch("147269822", new Object[]{this, view, bundle});
                return;
            }
            kotlin.jvm.internal.i.f(view, "view");
            super.onViewCreated(view, bundle);
            ((BaseWebViewFragment) this).k.setVisibility(8);
        }

        public final void w2(@Nullable WebView webView, @Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1479530811")) {
                iSurgeon.surgeon$dispatch("-1479530811", new Object[]{this, webView, str, null});
            }
        }
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        public final void a(@Nullable android.taobao.windvane.webview.h hVar, @Nullable String str, @NotNull AllDiscountsH5Fragment$postReadyDataForEvent$1 allDiscountsH5Fragment$postReadyDataForEvent$1, @NotNull AllDiscountsH5Fragment$postReadyDataForEvent$2 allDiscountsH5Fragment$postReadyDataForEvent$2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1628721170")) {
                iSurgeon.surgeon$dispatch("1628721170", new Object[]{this, hVar, str, allDiscountsH5Fragment$postReadyDataForEvent$1, allDiscountsH5Fragment$postReadyDataForEvent$2});
            } else if (((Boolean) allDiscountsH5Fragment$postReadyDataForEvent$1.invoke()).booleanValue()) {
                ((IAdcService) allDiscountsH5Fragment$postReadyDataForEvent$2.invoke()).postGlobalEvent("po_all_discounts_data", JSON.parseObject(str));
            } else {
                WVStandardEventCenter.postNotificationToJS(hVar, "po_all_discounts_data", str);
            }
        }

        @JvmStatic
        @NotNull
        public final Fragment b(@NotNull String str, @NotNull AllDiscountsH5Fragment$onCreateView$contentFragment$1 allDiscountsH5Fragment$onCreateView$contentFragment$1, @NotNull AllDiscountsH5Fragment$onCreateView$contentFragment$2 allDiscountsH5Fragment$onCreateView$contentFragment$2, @NotNull AllDiscountsH5Fragment$onCreateView$contentFragment$3 allDiscountsH5Fragment$onCreateView$contentFragment$3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-43633387")) {
                return (Fragment) iSurgeon.surgeon$dispatch("-43633387", new Object[]{this, str, allDiscountsH5Fragment$onCreateView$contentFragment$1, allDiscountsH5Fragment$onCreateView$contentFragment$2, allDiscountsH5Fragment$onCreateView$contentFragment$3});
            }
            return ((Boolean) allDiscountsH5Fragment$onCreateView$contentFragment$1.invoke()).booleanValue() ? ((IAdcService) allDiscountsH5Fragment$onCreateView$contentFragment$2.invoke()).getFragment(str, null) : (Fragment) allDiscountsH5Fragment$onCreateView$contentFragment$3.invoke();
        }
    }

    public static final IAdcService K2(AllDiscountsH5Fragment allDiscountsH5Fragment) {
        allDiscountsH5Fragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1476312706")) {
            return (IAdcService) iSurgeon.surgeon$dispatch("-1476312706", new Object[]{allDiscountsH5Fragment});
        }
        Object value = allDiscountsH5Fragment.l.getValue();
        kotlin.jvm.internal.i.e(value, "<get-adcService>(...)");
        return (IAdcService) value;
    }

    public final boolean L2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1334783877") ? ((Boolean) iSurgeon.surgeon$dispatch("1334783877", new Object[]{this})).booleanValue() : this.k;
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1390238670") ? (String) iSurgeon.surgeon$dispatch("1390238670", new Object[]{this}) : "AllDiscounts4PO";
    }

    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "47323462")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("47323462", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.POBaseDialogFragment
    public final void onCreate(@Nullable Bundle bundle) {
        Serializable serializable;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1348517764")) {
            iSurgeon.surgeon$dispatch("-1348517764", new Object[]{this, bundle});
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
        z0.d.c().a(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.aliexpress.android.placeorder.ui.popup.AllDiscountsH5Fragment$onCreateView$contentFragment$1] */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.aliexpress.android.placeorder.ui.popup.AllDiscountsH5Fragment$onCreateView$contentFragment$2] */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.aliexpress.android.placeorder.ui.popup.AllDiscountsH5Fragment$onCreateView$contentFragment$3] */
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
        if (InstrumentAPI.support(iSurgeon, "2031806856")) {
            return (View) iSurgeon.surgeon$dispatch("2031806856", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(2131559517, (ViewGroup) null);
        kotlin.jvm.internal.i.e(viewInflate, "inflater.inflate(R.layou…popup_webcontainer, null)");
        this.j = viewInflate;
        Bundle arguments = getArguments();
        final String string = arguments != null ? arguments.getString("schema") : null;
        if (string == null) {
            string = "https://m.aliexpress.com/p/trade/alldiscount.html";
        }
        Fragment fragmentB = m.b(string, new kv1.a<Boolean>() { // from class: com.aliexpress.android.placeorder.ui.popup.AllDiscountsH5Fragment$onCreateView$contentFragment$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Boolean m899invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon2, "1934026564") ? (Boolean) iSurgeon2.surgeon$dispatch("1934026564", new Object[]{this}) : Boolean.valueOf(this.this$0.L2());
            }
        }, new kv1.a<IAdcService>() { // from class: com.aliexpress.android.placeorder.ui.popup.AllDiscountsH5Fragment$onCreateView$contentFragment$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final IAdcService m900invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon2, "1392170488") ? (IAdcService) iSurgeon2.surgeon$dispatch("1392170488", new Object[]{this}) : AllDiscountsH5Fragment.K2(this.this$0);
            }
        }, new kv1.a<Fragment>() { // from class: com.aliexpress.android.placeorder.ui.popup.AllDiscountsH5Fragment$onCreateView$contentFragment$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Fragment m901invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-2043280087")) {
                    return (Fragment) iSurgeon2.surgeon$dispatch("-2043280087", new Object[]{this});
                }
                AllDiscountsH5Fragment.AllDiscountWebViewFragment allDiscountWebViewFragment = new AllDiscountsH5Fragment.AllDiscountWebViewFragment();
                String str = string;
                AllDiscountsH5Fragment allDiscountsH5Fragment = this;
                allDiscountWebViewFragment.c3();
                allDiscountWebViewFragment.M2();
                allDiscountWebViewFragment.N2(str);
                allDiscountsH5Fragment.getClass();
                return allDiscountWebViewFragment;
            }
        });
        View view = this.j;
        if (view == null) {
            kotlin.jvm.internal.i.o("containerView");
            throw null;
        }
        View viewFindViewById = view.findViewById(2131362901);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-643841920")) {
            iIntValue = ((Integer) iSurgeon2.surgeon$dispatch("-643841920", new Object[]{this})).intValue();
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
        bVar.j(2131362901, fragmentB, (String) null);
        bVar.k(0, 0, 0, 0);
        bVar.o(false);
        ke.i.f(getPage(), "showPage", new LinkedHashMap());
        View view2 = this.j;
        if (view2 != null) {
            return view2;
        }
        kotlin.jvm.internal.i.o("containerView");
        throw null;
    }

    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2031984828")) {
            iSurgeon.surgeon$dispatch("2031984828", new Object[]{this});
        } else {
            super.onDestroy();
            z0.d.c().f(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.aliexpress.android.placeorder.ui.popup.AllDiscountsH5Fragment$postReadyDataForEvent$1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.aliexpress.android.placeorder.ui.popup.AllDiscountsH5Fragment$postReadyDataForEvent$2] */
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
        if (InstrumentAPI.support(iSurgeon, "-1258021116")) {
            return (z0.c) iSurgeon.surgeon$dispatch("-1258021116", new Object[]{this, Integer.valueOf(i), aVar, objArr});
        }
        if (i == 3005) {
            try {
                Object obj = objArr[0];
                JSONObject object = JSON.parseObject(obj != null ? obj.toString() : null);
                String string = object != null ? object.getString("event") : null;
                if (string != null) {
                    int iHashCode = string.hashCode();
                    if (iHashCode != 559759853) {
                        if (iHashCode != 573390232) {
                            if (iHashCode == 624185255 && string.equals("po_all_discounts_select")) {
                                ke.i.F(getPage(), "po_all_discounts_select", new LinkedHashMap());
                                H2(10090, "po_all_discounts_select_event", object.getJSONObject("param"));
                                dismiss();
                            }
                        } else if (string.equals("po_all_discounts_ready")) {
                            ke.i.F(getPage(), "po_all_discounts_ready", new LinkedHashMap());
                            Object obj2 = objArr[1];
                            kotlin.jvm.internal.i.d(obj2, "null cannot be cast to non-null type android.taobao.windvane.jsbridge.WVCallBackContext");
                            android.taobao.windvane.webview.h webview = ((WVCallBackContext) obj2).getWebview();
                            String str = this.i;
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "-1431757561")) {
                                iSurgeon2.surgeon$dispatch("-1431757561", new Object[]{this, webview, str});
                            } else {
                                m.a(webview, str, new kv1.a<Boolean>() { // from class: com.aliexpress.android.placeorder.ui.popup.AllDiscountsH5Fragment$postReadyDataForEvent$1
                                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                    {
                                        super(0);
                                    }

                                    @NotNull
                                    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                                    public final Boolean m902invoke() {
                                        ISurgeon iSurgeon3 = $surgeonFlag;
                                        return InstrumentAPI.support(iSurgeon3, "-1422218735") ? (Boolean) iSurgeon3.surgeon$dispatch("-1422218735", new Object[]{this}) : Boolean.valueOf(this.this$0.L2());
                                    }
                                }, new kv1.a<IAdcService>() { // from class: com.aliexpress.android.placeorder.ui.popup.AllDiscountsH5Fragment$postReadyDataForEvent$2
                                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                    {
                                        super(0);
                                    }

                                    @NotNull
                                    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                                    public final IAdcService m903invoke() {
                                        ISurgeon iSurgeon3 = $surgeonFlag;
                                        return InstrumentAPI.support(iSurgeon3, "-1869507771") ? (IAdcService) iSurgeon3.surgeon$dispatch("-1869507771", new Object[]{this}) : AllDiscountsH5Fragment.K2(this.this$0);
                                    }
                                });
                            }
                            return new z0.c(true);
                        }
                    } else if (string.equals("po_all_discounts_close")) {
                        ke.i.F(getPage(), "po_all_discounts_close", new LinkedHashMap());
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
