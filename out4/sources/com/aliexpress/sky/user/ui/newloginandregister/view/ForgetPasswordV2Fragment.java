package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.sky.auth.user.pojo.FindAccountInfo;
import com.alibaba.sky.auth.user.pojo.RetrievePasswordInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import com.taobao.orange.OrangeConfig;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/sky/user/ui/newloginandregister/view/ForgetPasswordV2Fragment;", "Ls61/c;", "<init>", "()V", "a", "SkyUser_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ForgetPasswordV2Fragment extends s61.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a i = new a();

    @Nullable
    public RetrievePasswordInfo a;

    @Nullable
    public FindAccountInfo b;

    @Nullable
    public t0 c;

    @Nullable
    public TextView d;

    @Nullable
    public TextView e;

    @Nullable
    public ImageView f;

    @Nullable
    public LinearLayoutCompat g;

    @Nullable
    public FrameLayout h;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1214389035") ? (String) iSurgeon.surgeon$dispatch("-1214389035", new Object[]{this}) : "ForgetPasswordV2Fragment";
        }
    }

    public static final class b implements zl.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ boolean c;

        public b(boolean z, boolean z2) {
            this.b = z;
            this.c = z2;
        }

        public final void a(@Nullable RetrievePasswordInfo retrievePasswordInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1993141870")) {
                iSurgeon.surgeon$dispatch("-1993141870", new Object[]{this, retrievePasswordInfo, null});
                return;
            }
            ForgetPasswordV2Fragment forgetPasswordV2Fragment = ForgetPasswordV2Fragment.this;
            if (ForgetPasswordV2Fragment.J2(forgetPasswordV2Fragment)) {
                if (this.b) {
                    ForgetPasswordV2Fragment.I2(forgetPasswordV2Fragment);
                }
                forgetPasswordV2Fragment.a = retrievePasswordInfo;
                if (this.c) {
                    forgetPasswordV2Fragment.N2();
                }
            }
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1524780166")) {
                iSurgeon.surgeon$dispatch("1524780166", new Object[]{this, 1099, "", null});
                return;
            }
            ForgetPasswordV2Fragment forgetPasswordV2Fragment = ForgetPasswordV2Fragment.this;
            if (ForgetPasswordV2Fragment.J2(forgetPasswordV2Fragment)) {
                if (this.b) {
                    ForgetPasswordV2Fragment.I2(forgetPasswordV2Fragment);
                }
                if (this.c) {
                    forgetPasswordV2Fragment.N2();
                }
            }
        }
    }

    public static final class c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ boolean c;

        public c(boolean z, boolean z2) {
            this.b = z;
            this.c = z2;
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1717435758")) {
                iSurgeon.surgeon$dispatch("1717435758", new Object[]{this, 1099, "", null});
                return;
            }
            ForgetPasswordV2Fragment forgetPasswordV2Fragment = ForgetPasswordV2Fragment.this;
            if (ForgetPasswordV2Fragment.J2(forgetPasswordV2Fragment)) {
                if (this.b) {
                    ForgetPasswordV2Fragment.I2(forgetPasswordV2Fragment);
                }
                if (this.c) {
                    forgetPasswordV2Fragment.M2();
                }
            }
        }

        public final void b(@Nullable FindAccountInfo findAccountInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "329112535")) {
                iSurgeon.surgeon$dispatch("329112535", new Object[]{this, findAccountInfo, null});
                return;
            }
            ForgetPasswordV2Fragment forgetPasswordV2Fragment = ForgetPasswordV2Fragment.this;
            if (ForgetPasswordV2Fragment.J2(forgetPasswordV2Fragment)) {
                if (this.b) {
                    ForgetPasswordV2Fragment.I2(forgetPasswordV2Fragment);
                }
                forgetPasswordV2Fragment.b = findAccountInfo;
                if (this.c) {
                    forgetPasswordV2Fragment.M2();
                }
            }
        }
    }

    public static void E2(ForgetPasswordV2Fragment forgetPasswordV2Fragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "44727436")) {
            iSurgeon.surgeon$dispatch("44727436", new Object[]{forgetPasswordV2Fragment, view});
        } else {
            forgetPasswordV2Fragment.L2(true, true);
        }
    }

    public static void F2(ForgetPasswordV2Fragment forgetPasswordV2Fragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1449185013")) {
            iSurgeon.surgeon$dispatch("-1449185013", new Object[]{forgetPasswordV2Fragment, view});
        } else {
            forgetPasswordV2Fragment.K2(true, true);
        }
    }

    public static void G2(ForgetPasswordV2Fragment forgetPasswordV2Fragment, String str, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "608607924")) {
            iSurgeon.surgeon$dispatch("608607924", new Object[]{forgetPasswordV2Fragment, str, view});
        } else {
            com.aliexpress.sky.user.manager.c0.g().h().k(forgetPasswordV2Fragment.getActivity(), str);
        }
    }

    public static void H2(ForgetPasswordV2Fragment forgetPasswordV2Fragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1538639885")) {
            iSurgeon.surgeon$dispatch("1538639885", new Object[]{forgetPasswordV2Fragment, view});
        } else {
            forgetPasswordV2Fragment.dismissAllowingStateLoss();
        }
    }

    public static final void I2(ForgetPasswordV2Fragment forgetPasswordV2Fragment) {
        forgetPasswordV2Fragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1989808697")) {
            iSurgeon.surgeon$dispatch("1989808697", new Object[]{forgetPasswordV2Fragment});
            return;
        }
        FrameLayout frameLayout = forgetPasswordV2Fragment.h;
        if (frameLayout == null) {
            return;
        }
        frameLayout.setVisibility(8);
    }

    public static final boolean J2(ForgetPasswordV2Fragment forgetPasswordV2Fragment) {
        forgetPasswordV2Fragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1303839628")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1303839628", new Object[]{forgetPasswordV2Fragment})).booleanValue();
        }
        FragmentActivity activity = forgetPasswordV2Fragment.getActivity();
        return (activity == null || activity.isFinishing() || forgetPasswordV2Fragment.isRemoving() || forgetPasswordV2Fragment.isDetached()) ? false : true;
    }

    public final void K2(boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1863095607")) {
            iSurgeon.surgeon$dispatch("-1863095607", new Object[]{this, Boolean.valueOf(z), Boolean.valueOf(z2)});
            return;
        }
        if (this.a != null) {
            if (z2) {
                N2();
                return;
            }
            return;
        }
        if (z) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "156590644")) {
                iSurgeon2.surgeon$dispatch("156590644", new Object[]{this});
            } else {
                FrameLayout frameLayout = this.h;
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                }
            }
        }
        pl.a.h().l(new b(z, z2));
    }

    public final void L2(boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-107209485")) {
            iSurgeon.surgeon$dispatch("-107209485", new Object[]{this, Boolean.valueOf(z), Boolean.valueOf(z2)});
            return;
        }
        if (this.b != null) {
            if (z2) {
                M2();
                return;
            }
            return;
        }
        if (z) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "156590644")) {
                iSurgeon2.surgeon$dispatch("156590644", new Object[]{this});
            } else {
                FrameLayout frameLayout = this.h;
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                }
            }
        }
        pl.a.h().g(new c(z, z2));
    }

    public final void M2() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-920365735")) {
            iSurgeon.surgeon$dispatch("-920365735", new Object[]{this});
            return;
        }
        String strA = com.aliexpress.sky.user.util.i.a.a();
        FindAccountInfo findAccountInfo = this.b;
        if (findAccountInfo != null && (str = findAccountInfo.returnObject) != null && !TextUtils.isEmpty(str)) {
            strA = str;
        }
        t0 t0Var = this.c;
        if (t0Var != null) {
            t0Var.a(strA);
        }
    }

    public final void N2() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "68174333")) {
            iSurgeon.surgeon$dispatch("68174333", new Object[]{this});
            return;
        }
        String strB = com.aliexpress.sky.user.util.i.a.b();
        RetrievePasswordInfo retrievePasswordInfo = this.a;
        if (retrievePasswordInfo != null && (str = retrievePasswordInfo.passwordRetrieveH5Url) != null && !TextUtils.isEmpty(str)) {
            strB = str;
        }
        t0 t0Var = this.c;
        if (t0Var != null) {
            t0Var.b(strB);
        }
    }

    public final void O2(@Nullable t0 t0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-714955802")) {
            iSurgeon.surgeon$dispatch("-714955802", new Object[]{this, t0Var});
        } else {
            this.c = t0Var;
        }
    }

    @Override // s61.c
    public final void onActivityCreated(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1838197723")) {
            iSurgeon.surgeon$dispatch("1838197723", new Object[]{this, bundle});
            return;
        }
        super.onActivityCreated(bundle);
        K2(false, false);
        L2(false, false);
    }

    @Override // s61.c
    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Window window;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1113634092")) {
            return (View) iSurgeon.surgeon$dispatch("1113634092", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(2131560771, viewGroup, false);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.requestWindowFeature(1);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setGravity(80);
        }
        this.d = (TextView) viewInflate.findViewById(2131367837);
        this.e = (TextView) viewInflate.findViewById(2131367382);
        this.f = (ImageView) viewInflate.findViewById(2131364194);
        this.g = viewInflate.findViewById(2131364675);
        this.h = (FrameLayout) viewInflate.findViewById(2131363516);
        return viewInflate;
    }

    @Override // s61.c
    public final void onResume() {
        Window window;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1610389291")) {
            iSurgeon.surgeon$dispatch("1610389291", new Object[]{this});
            return;
        }
        super.onResume();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setLayout(com.aliexpress.service.utils.a.i(getContext()), -2);
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        Object obj;
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1611077233")) {
            iSurgeon.surgeon$dispatch("1611077233", new Object[]{this, view, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        TextView textView = this.d;
        if (textView != null) {
            textView.setOnClickListener(new com.alibaba.global.payment.ui.widgets.q(this, 5));
        }
        TextView textView2 = this.e;
        if (textView2 != null) {
            textView2.setOnClickListener(new com.alibaba.global.payment.ui.widgets.r(this, 3));
        }
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setOnClickListener(new com.alibaba.global.payment.ui.widgets.s(this, 3));
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-922648176")) {
            iSurgeon2.surgeon$dispatch("-922648176", new Object[]{this});
            return;
        }
        String config = OrangeConfig.getInstance().getConfig("login_register", "sign_in_urls", (String) null);
        if (TextUtils.isEmpty(config)) {
            return;
        }
        try {
            JSONObject object = JSON.parseObject(config);
            if ((object != null ? object.getBooleanValue("enable") : false) && object != null) {
                String string = object.getJSONObject("urls").getString(tg0.i.e().c().getLanguage());
                if (string == null || !(!kotlin.text.w.E(string))) {
                    z = false;
                }
                if (z) {
                    LinearLayoutCompat linearLayoutCompat = this.g;
                    if (linearLayoutCompat != null) {
                        linearLayoutCompat.setVisibility(0);
                    }
                    LinearLayoutCompat linearLayoutCompat2 = this.g;
                    if (linearLayoutCompat2 != null) {
                        linearLayoutCompat2.setOnClickListener(new com.aliexpress.android.aeaicart.ui.floor.b(this, string, 2));
                    }
                }
            }
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Result.exceptionOrNull-impl(obj);
    }
}
