package com.aliexpress.sky.user.ui.passkey;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.global.payment.ui.widgets.r0;
import com.alibaba.global.payment.ui.widgets.s0;
import com.alibaba.global.payment.ui.widgets.w0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.util.c0;
import com.aliexpress.sky.user.util.x;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s61.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/sky/user/ui/passkey/MoreWaysToLoginDialog;", "Ls61/c;", "<init>", "()V", "SkyUser_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MoreWaysToLoginDialog extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final w61.a b;

    public static final class a implements w61.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // w61.a
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1278160606")) {
                iSurgeon.surgeon$dispatch("-1278160606", new Object[]{this});
            }
        }

        @Override // w61.a
        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-606198604")) {
                iSurgeon.surgeon$dispatch("-606198604", new Object[]{this});
            }
        }

        @Override // w61.a
        public final void c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-318607985")) {
                iSurgeon.surgeon$dispatch("-318607985", new Object[]{this});
            }
        }
    }

    public MoreWaysToLoginDialog(@NotNull FragmentActivity fragmentActivity, @NotNull String str, @NotNull w61.a aVar) {
        this.a = str;
        this.b = aVar;
    }

    public static void E2(MoreWaysToLoginDialog moreWaysToLoginDialog, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1773640684")) {
            iSurgeon.surgeon$dispatch("-1773640684", new Object[]{moreWaysToLoginDialog, view});
            return;
        }
        moreWaysToLoginDialog.dismiss();
        c0.o("Login_Register", "LoginPasskey_Clk", null);
        moreWaysToLoginDialog.b.c();
    }

    public static void F2(MoreWaysToLoginDialog moreWaysToLoginDialog, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1244721645")) {
            iSurgeon.surgeon$dispatch("-1244721645", new Object[]{moreWaysToLoginDialog, view});
        } else {
            moreWaysToLoginDialog.dismiss();
            moreWaysToLoginDialog.b.a();
        }
    }

    public static void G2(MoreWaysToLoginDialog moreWaysToLoginDialog, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-715802606")) {
            iSurgeon.surgeon$dispatch("-715802606", new Object[]{moreWaysToLoginDialog, view});
        } else {
            moreWaysToLoginDialog.dismiss();
            moreWaysToLoginDialog.b.b();
        }
    }

    public static void H2(MoreWaysToLoginDialog moreWaysToLoginDialog, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1992407573")) {
            iSurgeon.surgeon$dispatch("1992407573", new Object[]{moreWaysToLoginDialog, view});
        } else {
            moreWaysToLoginDialog.dismiss();
        }
    }

    @Override // s61.c
    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1480900181")) {
            iSurgeon.surgeon$dispatch("1480900181", new Object[]{this, bundle});
        } else {
            super.onCreate(bundle);
            setStyle(1, 2131952381);
        }
    }

    @Override // s61.c
    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1713553935")) {
            return (View) iSurgeon.surgeon$dispatch("1713553935", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        i.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(2131560748, viewGroup, false);
        TextView textView = (TextView) viewInflate.findViewById(2131367927);
        if (i.a(this.a, "email")) {
            textView.setText(2131890893);
            textView.setOnClickListener(new r0(this, 6));
        } else {
            textView.setText(2131886925);
            textView.setOnClickListener(new s0(this, 6));
        }
        viewInflate.findViewById(2131366068).setOnClickListener(new com.aliexpress.android.aesearch.srp.module.shoppingcartfloating.a(this, 6));
        viewInflate.findViewById(2131364302).setOnClickListener(new w0(this, 6));
        x.c(viewInflate);
        return viewInflate;
    }

    public MoreWaysToLoginDialog() {
        this(new FragmentActivity(), "", new a());
    }
}
