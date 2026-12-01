package com.alibaba.global.payment.ui.fragments;

import aa0.c0;
import aa0.d0;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterViewFlipper;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.h1;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.n;
import androidx.p002lifecycle.x;
import com.alibaba.global.payment.sdk.compat.OnBackPressedDispatcher;
import com.alibaba.global.payment.sdk.pojo.NavToolbarData;
import com.alibaba.global.payment.sdk.util.p;
import com.alibaba.global.payment.sdk.util.q;
import com.alibaba.global.payment.ui.viewholder2.PaymentNavToolbarViewHolder$setToolBar$1$1;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0003\u0006\u0007\bB\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\t"}, d2 = {"Lcom/alibaba/global/payment/ui/fragments/PaymentContainerFragment;", "Landroidx/fragment/app/n;", "Lwj/c;", "Lnk/c;", "<init>", "()V", "a", "b", "HeightScale", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPaymentContainerFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentContainerFragment.kt\ncom/alibaba/global/payment/ui/fragments/PaymentContainerFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 FragmentKtx.kt\ncom/aliexpress/android/ktx/arch/FragmentKtxKt\n*L\n1#1,358:1\n1#2:359\n22#3,2:360\n*S KotlinDebug\n*F\n+ 1 PaymentContainerFragment.kt\ncom/alibaba/global/payment/ui/fragments/PaymentContainerFragment\n*L\n196#1:360,2\n*E\n"})
public final class PaymentContainerFragment extends n implements wj.c, nk.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public static final b f11246k = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public View f11247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public Fragment f11248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public HeightScale f11249c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public a f11251e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public View f11252f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public View f11253g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public TextView f11254h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public AdapterViewFlipper f11255i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f11250d = 1.0d;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final OnBackPressedDispatcher f11256j = new OnBackPressedDispatcher();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/alibaba/global/payment/ui/fragments/PaymentContainerFragment$HeightScale;", CodeInputView.EMPTY_TEXT, "(Ljava/lang/String;I)V", "MATCH_PARENT", "WRAP_CONTENT", "FIX_HEIGHT", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum HeightScale {
        MATCH_PARENT,
        WRAP_CONTENT,
        FIX_HEIGHT
    }

    public static final class a extends BaseAdapter {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Context f11257a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final ArrayList f11258b = new ArrayList();

        public a(@NotNull Context context) {
            this.f11257a = context;
        }

        public static void a(a aVar, NavToolbarData.FlipperItem flipperItem, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "193375270")) {
                iSurgeon.surgeon$dispatch("193375270", new Object[]{aVar, flipperItem, view});
                return;
            }
            dp0.h hVar = yj.a.f17351e;
            if (hVar != null) {
                hVar.a(aVar.f11257a, flipperItem.actionUrl, (Integer) null, (Bundle) null, (Integer) null);
            }
        }

        @Override // android.widget.Adapter
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final NavToolbarData.FlipperItem getItem(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1687424474") ? (NavToolbarData.FlipperItem) iSurgeon.surgeon$dispatch("-1687424474", new Object[]{this, Integer.valueOf(i10)}) : (NavToolbarData.FlipperItem) this.f11258b.get(i10);
        }

        public final void c(@Nullable List<? extends NavToolbarData.FlipperItem> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1238629461")) {
                iSurgeon.surgeon$dispatch("1238629461", new Object[]{this, list});
                return;
            }
            ArrayList arrayList = this.f11258b;
            arrayList.clear();
            arrayList.addAll(list);
            notifyDataSetChanged();
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "13267508") ? ((Integer) iSurgeon.surgeon$dispatch("13267508", new Object[]{this})).intValue() : this.f11258b.size();
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1644614101") ? ((Long) iSurgeon.surgeon$dispatch("-1644614101", new Object[]{this, Integer.valueOf(i10)})).longValue() : i10;
        }

        @Override // android.widget.Adapter
        @Nullable
        public final View getView(int i10, @Nullable View view, @Nullable ViewGroup viewGroup) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1410550971")) {
                return (View) iSurgeon.surgeon$dispatch("-1410550971", new Object[]{this, Integer.valueOf(i10), view, viewGroup});
            }
            if (view == null) {
                view = LayoutInflater.from(this.f11257a).inflate(2131560327, viewGroup, false);
            }
            NavToolbarData.FlipperItem item = getItem(i10);
            kotlin.jvm.internal.i.c(view);
            TextView textView = (TextView) view.findViewById(2131367478);
            textView.setText(item.text);
            try {
                obj = Result.constructor-impl(Integer.valueOf(Color.parseColor(item.textColor)));
            } catch (Throwable th2) {
                obj = Result.constructor-impl(kotlin.g.a(th2));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            Integer num = (Integer) obj;
            if (num != null) {
                textView.setTextColor(num.intValue());
            }
            ImageView imageView = (ImageView) view.findViewById(2131364269);
            if (TextUtils.isEmpty(item.icon)) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                dp0.f fVar = yj.a.f17348b;
                if (fVar != null) {
                    fVar.b(imageView, item.icon);
                }
            }
            ImageView imageView2 = (ImageView) view.findViewById(2131364370);
            if (TextUtils.isEmpty(item.endImg)) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                dp0.f fVar2 = yj.a.f17348b;
                if (fVar2 != null) {
                    fVar2.b(imageView2, item.endImg);
                }
            }
            view.setOnClickListener(new d0(this, item, 1));
            return view;
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final PaymentContainerFragment a(@NotNull Fragment fragment, @NotNull HeightScale heightScale) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "916287784")) {
                return (PaymentContainerFragment) iSurgeon.surgeon$dispatch("916287784", new Object[]{this, fragment, heightScale});
            }
            kotlin.jvm.internal.i.f(fragment, "childFragment");
            kotlin.jvm.internal.i.f(heightScale, "heightScale");
            PaymentContainerFragment paymentContainerFragment = new PaymentContainerFragment();
            paymentContainerFragment.f11248b = fragment;
            paymentContainerFragment.f11249c = heightScale;
            return paymentContainerFragment;
        }
    }

    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f11259a;

        static {
            int[] iArr = new int[HeightScale.values().length];
            try {
                iArr[HeightScale.MATCH_PARENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HeightScale.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HeightScale.FIX_HEIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f11259a = iArr;
        }
    }

    public static void E2(PaymentContainerFragment paymentContainerFragment, DialogInterface dialogInterface) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1872897581")) {
            iSurgeon.surgeon$dispatch("1872897581", new Object[]{paymentContainerFragment, dialogInterface});
        } else {
            paymentContainerFragment.I2();
        }
    }

    public static boolean F2(PaymentContainerFragment paymentContainerFragment, DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1581608339")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1581608339", new Object[]{paymentContainerFragment, dialogInterface, Integer.valueOf(i10), keyEvent})).booleanValue();
        }
        if (i10 == 4 && keyEvent.getAction() == 1) {
            return paymentContainerFragment.K2();
        }
        return false;
    }

    public static void G2(PaymentNavToolbarViewHolder$setToolBar$1$1 paymentNavToolbarViewHolder$setToolBar$1$1, PaymentContainerFragment paymentContainerFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1746643955")) {
            iSurgeon.surgeon$dispatch("-1746643955", new Object[]{paymentNavToolbarViewHolder$setToolBar$1$1, paymentContainerFragment, view});
            return;
        }
        kotlin.jvm.internal.i.f(paymentContainerFragment, "this$0");
        if (paymentNavToolbarViewHolder$setToolBar$1$1 == null || true != ((Boolean) paymentNavToolbarViewHolder$setToolBar$1$1.invoke()).booleanValue()) {
            paymentContainerFragment.K2();
        }
    }

    public static void H2(kv1.a aVar, PaymentContainerFragment paymentContainerFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1107688295")) {
            iSurgeon.surgeon$dispatch("1107688295", new Object[]{aVar, paymentContainerFragment, view});
            return;
        }
        kotlin.jvm.internal.i.f(paymentContainerFragment, "this$0");
        q.c(null, "backpress", i0.k(new Pair[]{new Pair("action", "close")}));
        if (aVar == null || true != ((Boolean) aVar.invoke()).booleanValue()) {
            paymentContainerFragment.I2();
            paymentContainerFragment.dismiss();
        }
    }

    public final void I2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2023482911")) {
            iSurgeon.surgeon$dispatch("-2023482911", new Object[]{this});
            return;
        }
        x xVarA = getChildFragmentManager().A(2131363101);
        if (xVarA instanceof l) {
            ((l) xVarA).Z();
        }
    }

    @Nullable
    public final Fragment J2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "160209180") ? (Fragment) iSurgeon.surgeon$dispatch("160209180", new Object[]{this}) : this.f11248b;
    }

    public final boolean K2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1383770726")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1383770726", new Object[]{this})).booleanValue();
        }
        q.c(null, "backpress", null);
        if (this.f11256j.c()) {
            return true;
        }
        if (getChildFragmentManager().D() > 0) {
            getChildFragmentManager().P();
            return true;
        }
        Dialog dialog = getDialog();
        if (!isCancelable() || dialog == null) {
            return false;
        }
        dialog.onBackPressed();
        return true;
    }

    public final void L2(double d10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1672103726")) {
            iSurgeon.surgeon$dispatch("-1672103726", new Object[]{this, Double.valueOf(d10)});
        } else if (d10 < 1.0d) {
            this.f11250d = d10;
        }
    }

    @Override // androidx.fragment.app.n
    public final void dismiss() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-851079048")) {
            iSurgeon.surgeon$dispatch("-851079048", new Object[]{this});
            return;
        }
        try {
            super.dismissAllowingStateLoss();
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    @Override // androidx.fragment.app.n
    public final void dismissAllowingStateLoss() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "747178935")) {
            iSurgeon.surgeon$dispatch("747178935", new Object[]{this});
            return;
        }
        try {
            super.dismissAllowingStateLoss();
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    @Override // wj.c
    @NotNull
    public final OnBackPressedDispatcher getOnPaymentBackPressedDispatcher() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-50120477") ? (OnBackPressedDispatcher) iSurgeon.surgeon$dispatch("-50120477", new Object[]{this}) : this.f11256j;
    }

    @Override // nk.c
    public final boolean isCloseIconEnable() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-844192292")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-844192292", new Object[]{this})).booleanValue();
        }
        View view = this.f11253g;
        return view != null && view.getVisibility() == 0;
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void onActivityCreated(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1585617908")) {
            iSurgeon.surgeon$dispatch("-1585617908", new Object[]{this, bundle});
            return;
        }
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.alibaba.global.payment.ui.fragments.h
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    PaymentContainerFragment.E2(this.f11273a, dialogInterface);
                }
            });
        }
        Dialog dialog3 = getDialog();
        Window window = dialog3 != null ? dialog3.getWindow() : null;
        if (window != null) {
            window.setWindowAnimations(2131951696);
            window.setDimAmount(0.55f);
            window.setFlags(2, 2);
            window.setGravity(80);
            h1.a(window, false);
            View view = this.f11247a;
            View viewFindViewById = view != null ? view.findViewById(2131365336) : null;
            View viewFindViewById2 = view != null ? view.findViewById(2131363101) : null;
            if (viewFindViewById2 != null) {
                if (this.f11249c != HeightScale.MATCH_PARENT || viewFindViewById == null) {
                    com.alibaba.global.payment.ui.edge.a.d(viewFindViewById2);
                } else {
                    com.alibaba.global.payment.ui.edge.a.e(viewFindViewById, viewFindViewById2);
                }
            }
        }
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1108365319")) {
            iSurgeon.surgeon$dispatch("1108365319", new Object[]{this, bundle});
        } else {
            super.onCreate(bundle);
            setStyle(1, 2131952138);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-330818275")) {
            return (View) iSurgeon.surgeon$dispatch("-330818275", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(2131560356, (ViewGroup) null);
        this.f11247a = viewInflate.findViewById(2131363111);
        View viewFindViewById = viewInflate.findViewById(2131365336);
        int paddingLeft = viewFindViewById.getPaddingLeft();
        int paddingTop = viewFindViewById.getPaddingTop();
        Context context = viewInflate.getContext();
        kotlin.jvm.internal.i.e(context, "view.context");
        viewFindViewById.setPadding(paddingLeft, com.alibaba.global.payment.sdk.util.h.a(context, 10.0f) + paddingTop, viewFindViewById.getPaddingRight(), viewFindViewById.getPaddingBottom());
        this.f11252f = viewInflate.findViewById(2131363583);
        this.f11253g = viewInflate.findViewById(2131363584);
        this.f11254h = (TextView) viewInflate.findViewById(2131363586);
        this.f11255i = (AdapterViewFlipper) viewInflate.findViewById(2131361936);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        Window window;
        Window window2;
        Window window3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1090333988")) {
            iSurgeon.surgeon$dispatch("-1090333988", new Object[]{this});
            return;
        }
        super.onResume();
        HeightScale heightScale = this.f11249c;
        int i10 = heightScale == null ? -1 : c.f11259a[heightScale.ordinal()];
        if (i10 == 1) {
            Dialog dialog = getDialog();
            if (dialog == null || (window = dialog.getWindow()) == null) {
                return;
            }
            window.setLayout(-1, -1);
            return;
        }
        if (i10 == 2) {
            Dialog dialog2 = getDialog();
            if (dialog2 == null || (window2 = dialog2.getWindow()) == null) {
                return;
            }
            window2.setLayout(-1, -2);
            return;
        }
        if (i10 != 3) {
            return;
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (window3 = dialog3.getWindow()) != null) {
            window3.setLayout(-1, -1);
        }
        View view = this.f11247a;
        if (view == null) {
            return;
        }
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, (int) (((double) getResources().getDisplayMetrics().heightPixels) * this.f11250d), 80));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        kotlin.l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1526650400")) {
            iSurgeon.surgeon$dispatch("1526650400", new Object[]{this, view, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        super.onViewCreated(view, bundle);
        Context context = getContext();
        if (context != null) {
            this.f11251e = new a(context);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "173188605")) {
            iSurgeon2.surgeon$dispatch("173188605", new Object[]{this});
        } else {
            Fragment fragment = this.f11248b;
            if (fragment != null) {
                FragmentManager childFragmentManager = getChildFragmentManager();
                kotlin.jvm.internal.i.e(childFragmentManager, "childFragmentManager");
                androidx.fragment.app.b bVar = new androidx.fragment.app.b(childFragmentManager);
                bVar.g(2131363101, fragment, null, 1);
                bVar.o(false);
            }
        }
        setBackIcon(false, null);
        setCloseIcon(true, null);
        try {
            Dialog dialog = getDialog();
            if (dialog != null) {
                dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.alibaba.global.payment.ui.fragments.i
                    @Override // android.content.DialogInterface.OnKeyListener
                    public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
                        return PaymentContainerFragment.F2(this.f11274a, dialogInterface, i10, keyEvent);
                    }
                });
                lVar = kotlin.l.a;
            } else {
                lVar = null;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
        p.g("PrePayment", "ShowPaymentMethodList", null);
    }

    @Override // nk.c
    public final void setBackIcon(boolean z10, @Nullable kv1.a<Boolean> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-672255173")) {
            iSurgeon.surgeon$dispatch("-672255173", new Object[]{this, Boolean.valueOf(z10), aVar});
            return;
        }
        View view = getView();
        View viewFindViewById = view != null ? view.findViewById(2131363583) : null;
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(z10 ? 0 : 8);
        }
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new j((PaymentNavToolbarViewHolder$setToolBar$1$1) aVar, this, 0));
        }
    }

    @Override // nk.c
    public final void setBarTitle(@Nullable String str, @Nullable NavToolbarData navToolbarData) {
        a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-888113200")) {
            iSurgeon.surgeon$dispatch("-888113200", new Object[]{this, str, navToolbarData});
            return;
        }
        if (str != null) {
            TextView textView = this.f11254h;
            if (textView != null) {
                textView.setText(str);
            }
            List<NavToolbarData.FlipperItem> list = navToolbarData != null ? navToolbarData.subContents : null;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1366837228")) {
                iSurgeon2.surgeon$dispatch("-1366837228", new Object[]{this, list});
                return;
            }
            List<NavToolbarData.FlipperItem> list2 = list;
            if (list2 == null || list2.isEmpty() || (aVar = this.f11251e) == null) {
                AdapterViewFlipper adapterViewFlipper = this.f11255i;
                if (adapterViewFlipper == null) {
                    return;
                }
                adapterViewFlipper.setVisibility(8);
                return;
            }
            AdapterViewFlipper adapterViewFlipper2 = this.f11255i;
            if (adapterViewFlipper2 != null) {
                adapterViewFlipper2.setAdapter(aVar);
                if (list.size() > 1) {
                    Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(getContext(), 2130837509);
                    adapterViewFlipper2.setInAnimation(animatorLoadAnimator instanceof ObjectAnimator ? (ObjectAnimator) animatorLoadAnimator : null);
                    Animator animatorLoadAnimator2 = AnimatorInflater.loadAnimator(getContext(), 2130837510);
                    adapterViewFlipper2.setOutAnimation(animatorLoadAnimator2 instanceof ObjectAnimator ? (ObjectAnimator) animatorLoadAnimator2 : null);
                    adapterViewFlipper2.setAutoStart(true);
                    adapterViewFlipper2.setAnimateFirstView(true);
                    adapterViewFlipper2.startFlipping();
                } else {
                    adapterViewFlipper2.setAutoStart(false);
                    adapterViewFlipper2.setAnimateFirstView(false);
                }
                a aVar2 = this.f11251e;
                kotlin.jvm.internal.i.c(aVar2);
                aVar2.c(list);
                adapterViewFlipper2.setVisibility(0);
            }
        }
    }

    @Override // nk.c
    public final void setCloseIcon(boolean z10, @Nullable kv1.a<Boolean> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-68659646")) {
            iSurgeon.surgeon$dispatch("-68659646", new Object[]{this, Boolean.valueOf(z10), aVar});
            return;
        }
        View view = getView();
        View viewFindViewById = view != null ? view.findViewById(2131363584) : null;
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(z10 ? 0 : 8);
        }
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new c0(aVar, this));
        }
    }

    @Override // nk.c
    public final void setImgTitle(@Nullable String str, @Nullable NavToolbarData navToolbarData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "118022016")) {
            iSurgeon.surgeon$dispatch("118022016", new Object[]{this, str, null});
        } else {
            nk.c.a.a(this, str, null);
        }
    }
}
