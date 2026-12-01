package com.aliexpress.sky.user.ui.fragments;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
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
import com.aliexpress.sky.user.util.j;
import com.aliexpress.sky.user.widgets.k;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/sky/user/ui/fragments/SkyDetainUserDialogFragment;", "Ls61/c;", "<init>", "()V", "a", "SkyUser_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSkyDetainUserDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SkyDetainUserDialogFragment.kt\ncom/aliexpress/sky/user/ui/fragments/SkyDetainUserDialogFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,180:1\n1#2:181\n*E\n"})
public final class SkyDetainUserDialogFragment extends s61.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a n = new a();

    @Nullable
    public SkyShellActivity.a a;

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
    public RemoteImageView j;

    @Nullable
    public TextView k;

    @Nullable
    public TextView l;

    @Nullable
    public ImageView m;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "479658849") ? (String) iSurgeon.surgeon$dispatch("479658849", new Object[]{this}) : "SkyDetainUserDialogFragment";
        }
    }

    public static final class b extends te.d<Bitmap> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b(Context context) {
            super(context);
        }

        public final void c(Object obj) {
            l lVar;
            Bitmap bitmap = (Bitmap) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-669805958")) {
                iSurgeon.surgeon$dispatch("-669805958", new Object[]{this, bitmap});
                return;
            }
            SkyDetainUserDialogFragment skyDetainUserDialogFragment = SkyDetainUserDialogFragment.this;
            if (skyDetainUserDialogFragment.isAdded()) {
                try {
                    int i = com.aliexpress.service.utils.a.i(getContext()) - com.aliexpress.service.utils.a.a(getContext(), 76.0f);
                    RemoteImageView remoteImageView = skyDetainUserDialogFragment.j;
                    if (remoteImageView != null) {
                        remoteImageView.setImageBitmap(j.a(bitmap, i));
                        lVar = l.a;
                    } else {
                        lVar = null;
                    }
                    Result.constructor-impl(lVar);
                } catch (Throwable th) {
                    Result.constructor-impl(g.a(th));
                }
            }
        }
    }

    public static void E2(SkyDetainUserDialogFragment skyDetainUserDialogFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "924306776")) {
            iSurgeon.surgeon$dispatch("924306776", new Object[]{skyDetainUserDialogFragment, view});
            return;
        }
        i.f(skyDetainUserDialogFragment, "this$0");
        SkyShellActivity.a aVar = skyDetainUserDialogFragment.a;
        if (aVar != null) {
            aVar.a();
        }
        skyDetainUserDialogFragment.H2("Retention_pop_leave");
        Dialog dialog = skyDetainUserDialogFragment.getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    public static void F2(SkyDetainUserDialogFragment skyDetainUserDialogFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "538939993")) {
            iSurgeon.surgeon$dispatch("538939993", new Object[]{skyDetainUserDialogFragment, view});
            return;
        }
        i.f(skyDetainUserDialogFragment, "this$0");
        SkyShellActivity.a aVar = skyDetainUserDialogFragment.a;
        if (aVar != null) {
            aVar.b();
        }
        skyDetainUserDialogFragment.H2("Retention_pop_close");
        Dialog dialog = skyDetainUserDialogFragment.getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    public static void G2(SkyDetainUserDialogFragment skyDetainUserDialogFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1309673559")) {
            iSurgeon.surgeon$dispatch("1309673559", new Object[]{skyDetainUserDialogFragment, view});
            return;
        }
        i.f(skyDetainUserDialogFragment, "this$0");
        SkyShellActivity.a aVar = skyDetainUserDialogFragment.a;
        if (aVar != null) {
            aVar.c();
        }
        skyDetainUserDialogFragment.H2("Retention_pop_clk");
        Dialog dialog = skyDetainUserDialogFragment.getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    public final void H2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "321420425")) {
            iSurgeon.surgeon$dispatch("321420425", new Object[]{this, str});
            return;
        }
        HashMap map = new HashMap();
        map.put(FirebaseAnalytics.Param.LOCATION, SkyConfigManager.l().n(false));
        c0.o("Login_Register", str, map);
    }

    public final void I2(@NotNull m61.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2103192179")) {
            iSurgeon.surgeon$dispatch("2103192179", new Object[]{this, bVar});
        } else {
            this.a = (SkyShellActivity.a) bVar;
        }
    }

    public final void J2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1097496337")) {
            iSurgeon.surgeon$dispatch("-1097496337", new Object[]{this, Boolean.FALSE});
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
        if (InstrumentAPI.support(iSurgeon, "-2141696268")) {
            iSurgeon.surgeon$dispatch("-2141696268", new Object[]{this});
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
            RemoteImageView remoteImageView = this.j;
            if (remoteImageView != null) {
                remoteImageView.setVisibility(0);
            }
            te.g.n().q(new b(getContext()), RequestParams.p().O0(str3).e(true));
        }
        String str4 = this.e;
        if (str4 != null && (textView2 = this.k) != null) {
            textView2.setText(str4);
        }
        String str5 = this.f;
        if (str5 == null || (textView = this.l) == null) {
            return;
        }
        textView.setText(str5);
    }

    public final void L2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-240675159")) {
            iSurgeon.surgeon$dispatch("-240675159", new Object[]{this});
            return;
        }
        TextView textView = this.k;
        if (textView != null) {
            textView.setOnClickListener(new com.aliexpress.android.placeorder.ui.floors.productitem.g(this, 3));
        }
        TextView textView2 = this.l;
        if (textView2 != null) {
            textView2.setOnClickListener(new k(this, 1));
        }
        ImageView imageView = this.m;
        if (imageView != null) {
            imageView.setOnClickListener(new com.aliexpress.sky.user.widgets.l(this, 2));
        }
    }

    public final void M2(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-219310206")) {
            iSurgeon.surgeon$dispatch("-219310206", new Object[]{this, str, str2, str3, str4, str5});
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
        if (InstrumentAPI.support(iSurgeon, "-1089524192")) {
            return (View) iSurgeon.surgeon$dispatch("-1089524192", new Object[]{this, layoutInflater, viewGroup, bundle});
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
            Result.constructor-impl(g.a(th));
        }
        View viewInflate = layoutInflater.inflate(2131560752, viewGroup, false);
        this.h = (TextView) viewInflate.findViewById(2131367294);
        this.i = (TextView) viewInflate.findViewById(2131367292);
        this.j = viewInflate.findViewById(2131363082);
        this.k = (TextView) viewInflate.findViewById(2131367291);
        this.l = (TextView) viewInflate.findViewById(2131367290);
        this.m = (ImageView) viewInflate.findViewById(2131364194);
        return viewInflate;
    }

    @Override // s61.c
    public final void onResume() {
        Window window;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1571351777")) {
            iSurgeon.surgeon$dispatch("-1571351777", new Object[]{this});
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
        if (InstrumentAPI.support(iSurgeon, "1231170045")) {
            iSurgeon.surgeon$dispatch("1231170045", new Object[]{this, view, bundle});
            return;
        }
        i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        try {
            K2();
            L2();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-881203233")) {
                iSurgeon2.surgeon$dispatch("-881203233", new Object[]{this});
            } else {
                HashMap map = new HashMap();
                map.put(FirebaseAnalytics.Param.LOCATION, SkyConfigManager.l().n(false));
                c0.h("Login_Register", "Retention_pop_exp", map);
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }
}
