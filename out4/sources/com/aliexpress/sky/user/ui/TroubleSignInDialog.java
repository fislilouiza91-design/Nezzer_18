package com.aliexpress.sky.user.ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.alibaba.sky.auth.snsuser.bean.LoginErrorInfo;
import com.alibaba.sky.auth.snsuser.bean.SnsLoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.dialog.s;
import com.aliexpress.android.aeaicart.ui.dialog.t;
import com.aliexpress.sky.user.manager.SkyConfigManager;
import com.aliexpress.sky.user.ui.newloginandregister.view.SNSLoginView;
import com.lazada.msg.ui.component.quickreplypanel.beans.QuickReplyInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/sky/user/ui/TroubleSignInDialog;", "Ls61/c;", "<init>", "()V", "a", "SkyUser_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TroubleSignInDialog extends s61.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a b = new a();

    @Nullable
    public String a;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final TroubleSignInDialog a(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "921553223")) {
                return (TroubleSignInDialog) iSurgeon.surgeon$dispatch("921553223", new Object[]{this, str});
            }
            TroubleSignInDialog troubleSignInDialog = new TroubleSignInDialog();
            Bundle bundle = new Bundle();
            bundle.putString("shipTo", str);
            troubleSignInDialog.setArguments(bundle);
            return troubleSignInDialog;
        }
    }

    public static final class b implements SNSLoginView.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // com.aliexpress.sky.user.ui.newloginandregister.view.SNSLoginView.b
        @NotNull
        public final String getSelectedCountryCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1325692975") ? (String) iSurgeon.surgeon$dispatch("-1325692975", new Object[]{this}) : TroubleSignInDialog.G2(TroubleSignInDialog.this);
        }
    }

    public static final class c implements SNSLoginView.d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // com.aliexpress.sky.user.ui.newloginandregister.view.SNSLoginView.d
        public final void a(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-932915044")) {
                iSurgeon.surgeon$dispatch("-932915044", new Object[]{this, str});
            } else {
                kotlin.jvm.internal.i.f(str, "snsName");
            }
        }

        @Override // com.aliexpress.sky.user.ui.newloginandregister.view.SNSLoginView.d
        public final void b(@NotNull String str, @Nullable SnsLoginInfo snsLoginInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1196391226")) {
                iSurgeon.surgeon$dispatch("-1196391226", new Object[]{this, str, snsLoginInfo});
            } else {
                kotlin.jvm.internal.i.f(str, "snsName");
                TroubleSignInDialog.this.dismiss();
            }
        }

        @Override // com.aliexpress.sky.user.ui.newloginandregister.view.SNSLoginView.d
        public final void c(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1345105584")) {
                iSurgeon.surgeon$dispatch("-1345105584", new Object[]{this, str});
            } else {
                kotlin.jvm.internal.i.f(str, "snsName");
            }
        }

        @Override // com.aliexpress.sky.user.ui.newloginandregister.view.SNSLoginView.d
        public final void d(@NotNull String str, @Nullable LoginErrorInfo loginErrorInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1444724020")) {
                iSurgeon.surgeon$dispatch("1444724020", new Object[]{this, str, loginErrorInfo});
            } else {
                kotlin.jvm.internal.i.f(str, "snsName");
            }
        }
    }

    public static void E2(TroubleSignInDialog troubleSignInDialog, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "394573876")) {
            iSurgeon.surgeon$dispatch("394573876", new Object[]{troubleSignInDialog, view});
        } else {
            troubleSignInDialog.dismiss();
        }
    }

    public static void F2(TroubleSignInDialog troubleSignInDialog, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "878249203")) {
            iSurgeon.surgeon$dispatch("878249203", new Object[]{troubleSignInDialog, view});
            return;
        }
        troubleSignInDialog.dismiss();
        Context context = troubleSignInDialog.getContext();
        if (context instanceof Activity) {
            ((Activity) context).finish();
        }
    }

    public static final String G2(TroubleSignInDialog troubleSignInDialog) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-804067446")) {
            return (String) iSurgeon.surgeon$dispatch("-804067446", new Object[]{troubleSignInDialog});
        }
        String str = troubleSignInDialog.a;
        if (str != null && str.length() > 0) {
            return str;
        }
        if (!(troubleSignInDialog.getContext() instanceof com.aliexpress.sky.user.ui.a)) {
            String strN = SkyConfigManager.l().n(false);
            kotlin.jvm.internal.i.e(strN, "getInstance().getRecommendedCountryCode(false)");
            return strN;
        }
        Object context = troubleSignInDialog.getContext();
        kotlin.jvm.internal.i.d(context, "null cannot be cast to non-null type com.aliexpress.sky.user.ui.RegisterDataProvider");
        String selectedCountryCode = ((com.aliexpress.sky.user.ui.a) context).getSelectedCountryCode();
        kotlin.jvm.internal.i.e(selectedCountryCode, "{\n            (context a…ctedCountryCode\n        }");
        return selectedCountryCode;
    }

    public final void onCancel(@NotNull DialogInterface dialogInterface) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-24318551")) {
            iSurgeon.surgeon$dispatch("-24318551", new Object[]{this, dialogInterface});
        } else {
            kotlin.jvm.internal.i.f(dialogInterface, QuickReplyInfo.ACTION_TYPE_DIALOG);
            super.onCancel(dialogInterface);
        }
    }

    @Override // s61.c
    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1115168167")) {
            iSurgeon.surgeon$dispatch("-1115168167", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setStyle(1, 2131952381);
        Bundle arguments = getArguments();
        this.a = arguments != null ? arguments.getString("shipTo") : null;
    }

    @Override // s61.c
    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "196989835")) {
            return (View) iSurgeon.surgeon$dispatch("196989835", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(2131560751, viewGroup, false);
        SNSLoginView sNSLoginView = (SNSLoginView) viewInflate.findViewById(2131366465);
        sNSLoginView.setup(getActivity(), "TroubleSignIn", new b(), new c());
        sNSLoginView.getAgreementView().setVisibility(8);
        TextView moreOptionView = sNSLoginView.getMoreOptionView();
        Context context = getContext();
        moreOptionView.setText(context != null ? context.getText(2131890552) : null);
        sNSLoginView.getMoreOptionView().setOnClickListener(new s(this, 2));
        viewInflate.findViewById(2131364194).setOnClickListener(new t(this, 1));
        return viewInflate;
    }

    public final void onDismiss(@NotNull DialogInterface dialogInterface) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1613434941")) {
            iSurgeon.surgeon$dispatch("1613434941", new Object[]{this, dialogInterface});
        } else {
            kotlin.jvm.internal.i.f(dialogInterface, QuickReplyInfo.ACTION_TYPE_DIALOG);
            super.onDismiss(dialogInterface);
        }
    }
}
