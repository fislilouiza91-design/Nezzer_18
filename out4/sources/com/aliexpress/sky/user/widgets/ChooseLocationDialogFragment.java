package com.aliexpress.sky.user.widgets;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.alibaba.global.payment.ui.widgets.t1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/sky/user/widgets/ChooseLocationDialogFragment;", "Ls61/c;", "<init>", "()V", "a", "SkyUser_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ChooseLocationDialogFragment extends s61.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a b = new a();
    public View a;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1663379922") ? (String) iSurgeon.surgeon$dispatch("1663379922", new Object[]{this}) : "user_choose_location_dialog";
        }
    }

    public static void E2(ChooseLocationDialogFragment chooseLocationDialogFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-414454393")) {
            iSurgeon.surgeon$dispatch("-414454393", new Object[]{chooseLocationDialogFragment, view});
        } else {
            chooseLocationDialogFragment.dismissAllowingStateLoss();
        }
    }

    @Override // s61.c
    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "983789135")) {
            return (View) iSurgeon.surgeon$dispatch("983789135", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        return layoutInflater.inflate(2131560762, viewGroup, false);
    }

    @Override // s61.c
    public final void onResume() {
        Window window;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1159493518")) {
            iSurgeon.surgeon$dispatch("1159493518", new Object[]{this});
            return;
        }
        super.onResume();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setBackgroundDrawableResource(2131234219);
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1529345582")) {
            iSurgeon.surgeon$dispatch("1529345582", new Object[]{this, view, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        View viewFindViewById = view.findViewById(2131367205);
        kotlin.jvm.internal.i.e(viewFindViewById, "view.findViewById(R.id.tv_confirm)");
        this.a = viewFindViewById;
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCancelable(false);
        }
        View view2 = this.a;
        if (view2 != null) {
            view2.setOnClickListener(new t1(this, 5));
        } else {
            kotlin.jvm.internal.i.o("tvConfirm");
            throw null;
        }
    }
}
