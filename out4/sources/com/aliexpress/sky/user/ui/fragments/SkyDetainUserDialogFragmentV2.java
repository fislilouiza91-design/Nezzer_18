package com.aliexpress.sky.user.ui.fragments;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.manager.SkyConfigManager;
import com.aliexpress.sky.user.ui.SkyShellActivity;
import com.aliexpress.sky.user.util.c0;
import com.aliexpress.sky.user.widgets.m;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import te.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/sky/user/ui/fragments/SkyDetainUserDialogFragmentV2;", "Ls61/c;", "<init>", "()V", "SkyUser_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSkyDetainUserDialogFragmentV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SkyDetainUserDialogFragmentV2.kt\ncom/aliexpress/sky/user/ui/fragments/SkyDetainUserDialogFragmentV2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,181:1\n1#2:182\n*E\n"})
public final class SkyDetainUserDialogFragmentV2 extends s61.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public SkyShellActivity.f a;

    @Nullable
    public String b;

    @Nullable
    public String c;

    @Nullable
    public String d;

    @Nullable
    public String e;

    @Nullable
    public String f;
    public boolean g = true;

    @Nullable
    public TextView h;

    @Nullable
    public TextView i;

    @Nullable
    public TextView j;

    @Nullable
    public TextView k;

    @Nullable
    public RemoteImageView l;

    @Nullable
    public ImageView m;

    public static void E2(SkyDetainUserDialogFragmentV2 skyDetainUserDialogFragmentV2, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-390348655")) {
            iSurgeon.surgeon$dispatch("-390348655", new Object[]{skyDetainUserDialogFragmentV2, view});
            return;
        }
        i.f(skyDetainUserDialogFragmentV2, "this$0");
        SkyShellActivity.f fVar = skyDetainUserDialogFragmentV2.a;
        if (fVar != null) {
            fVar.b();
        }
        skyDetainUserDialogFragmentV2.H2("Retention_pop_close");
        Dialog dialog = skyDetainUserDialogFragmentV2.getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    public static void F2(SkyDetainUserDialogFragmentV2 skyDetainUserDialogFragmentV2, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "579942352")) {
            iSurgeon.surgeon$dispatch("579942352", new Object[]{skyDetainUserDialogFragmentV2, view});
            return;
        }
        i.f(skyDetainUserDialogFragmentV2, "this$0");
        SkyShellActivity.f fVar = skyDetainUserDialogFragmentV2.a;
        if (fVar != null) {
            fVar.a();
        }
        skyDetainUserDialogFragmentV2.H2("Retention_pop_leave");
        Dialog dialog = skyDetainUserDialogFragmentV2.getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    public static void G2(SkyDetainUserDialogFragmentV2 skyDetainUserDialogFragmentV2, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1550233359")) {
            iSurgeon.surgeon$dispatch("1550233359", new Object[]{skyDetainUserDialogFragmentV2, view});
            return;
        }
        i.f(skyDetainUserDialogFragmentV2, "this$0");
        SkyShellActivity.f fVar = skyDetainUserDialogFragmentV2.a;
        if (fVar != null) {
            fVar.c();
        }
        skyDetainUserDialogFragmentV2.H2("Retention_pop_clk");
        Dialog dialog = skyDetainUserDialogFragmentV2.getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    public final void H2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1898691099")) {
            iSurgeon.surgeon$dispatch("-1898691099", new Object[]{this, str});
            return;
        }
        HashMap map = new HashMap();
        map.put(FirebaseAnalytics.Param.LOCATION, SkyConfigManager.l().n(false));
        c0.o("Login_Register", str, map);
    }

    public final void I2(@NotNull m61.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "869008279")) {
            iSurgeon.surgeon$dispatch("869008279", new Object[]{this, bVar});
        } else {
            this.a = (SkyShellActivity.f) bVar;
        }
    }

    public final void J2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1041478419")) {
            iSurgeon.surgeon$dispatch("1041478419", new Object[]{this, Boolean.FALSE});
        } else {
            this.g = false;
        }
    }

    public final void K2() {
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "162081560")) {
            iSurgeon.surgeon$dispatch("162081560", new Object[]{this});
            return;
        }
        String str = this.b;
        if (str != null && (textView4 = this.h) != null) {
            textView4.setText(str);
        }
        String str2 = this.c;
        if (str2 != null && (textView3 = this.i) != null) {
            textView3.setText(str2);
        }
        String str3 = this.d;
        if (str3 != null) {
            RemoteImageView remoteImageView = this.l;
            if (remoteImageView != null) {
                remoteImageView.setVisibility(0);
            }
            g.n().q(new s61.f(this, getContext()), RequestParams.p().O0(str3).e(true));
        }
        String str4 = this.e;
        if (str4 != null && (textView2 = this.j) != null) {
            textView2.setText(str4);
        }
        String str5 = this.f;
        if (str5 == null || (textView = this.k) == null) {
            return;
        }
        textView.setText(str5);
    }

    public final void L2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1838006523")) {
            iSurgeon.surgeon$dispatch("-1838006523", new Object[]{this});
            return;
        }
        TextView textView = this.j;
        if (textView != null) {
            textView.setOnClickListener(new m(this, 2));
        }
        TextView textView2 = this.k;
        if (textView2 != null) {
            textView2.setOnClickListener(new com.aliexpress.android.moduleaidetail.ui.description.a(this, 4));
        }
        ImageView imageView = this.m;
        if (imageView != null) {
            imageView.setOnClickListener(new com.aliexpress.android.moduleaidetail.ui.description.e(this, 5));
        }
    }

    public final void M2(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1944816930")) {
            iSurgeon.surgeon$dispatch("-1944816930", new Object[]{this, str, str2, str3, str4, str5});
            return;
        }
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
    }

    @Override // s61.c
    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Window window;
        Dialog dialog;
        Window window2;
        Window window3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1073155140")) {
            return (View) iSurgeon.surgeon$dispatch("1073155140", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        i.f(layoutInflater, "inflater");
        Dialog dialog2 = getDialog();
        l lVar = null;
        WindowManager.LayoutParams attributes = (dialog2 == null || (window3 = dialog2.getWindow()) == null) ? null : window3.getAttributes();
        if (attributes != null) {
            attributes.gravity = 17;
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null) {
            dialog3.setCanceledOnTouchOutside(false);
        }
        Dialog dialog4 = getDialog();
        if (dialog4 != null && (window2 = dialog4.getWindow()) != null) {
            window2.requestFeature(1);
        }
        if (!this.g && (dialog = getDialog()) != null) {
            dialog.setCancelable(false);
        }
        try {
            Dialog dialog5 = getDialog();
            if (dialog5 != null && (window = dialog5.getWindow()) != null) {
                window.setBackgroundDrawable(new ColorDrawable(0));
                lVar = l.a;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        View viewInflate = layoutInflater.inflate(2131560753, viewGroup, false);
        this.h = (TextView) viewInflate.findViewById(2131367294);
        this.i = (TextView) viewInflate.findViewById(2131367292);
        this.l = viewInflate.findViewById(2131363082);
        this.j = (TextView) viewInflate.findViewById(2131367291);
        this.k = (TextView) viewInflate.findViewById(2131367290);
        this.m = (ImageView) viewInflate.findViewById(2131364194);
        return viewInflate;
    }

    @Override // s61.c
    public final void onResume() {
        Window window;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2109253699")) {
            iSurgeon.surgeon$dispatch("2109253699", new Object[]{this});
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
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2113160793")) {
            iSurgeon.surgeon$dispatch("2113160793", new Object[]{this, view, bundle});
            return;
        }
        i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        try {
            K2();
            L2();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1141132035")) {
                iSurgeon2.surgeon$dispatch("1141132035", new Object[]{this});
            } else {
                HashMap map = new HashMap();
                map.put(FirebaseAnalytics.Param.LOCATION, SkyConfigManager.l().n(false));
                c0.h("Login_Register", "Retention_pop_exp", map);
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
