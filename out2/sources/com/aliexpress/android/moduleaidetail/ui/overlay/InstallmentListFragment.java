package com.aliexpress.android.moduleaidetail.ui.overlay;

import android.app.Dialog;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.p;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.res.widget.dialog.BottomSheetRecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.e0;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.h;
import com.google.android.material.bottomsheet.i;
import java.util.List;
import kotlin.Metadata;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/overlay/InstallmentListFragment;", "Lcom/google/android/material/bottomsheet/i;", "<init>", "()V", "a", "b", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class InstallmentListFragment extends i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public com.aliexpress.android.moduleaidetail.ui.overlay.c a;

    @Nullable
    public g50.a b;
    public b c;

    @Nullable
    public b60.c d;

    public static final class a extends RecyclerView.ViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final g50.c a;

        public a(@NotNull g50.c cVar) {
            super(((ViewDataBinding) cVar).d);
            this.a = cVar;
        }

        @NotNull
        public final g50.c S() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2052543917") ? (g50.c) iSurgeon.surgeon$dispatch("-2052543917", new Object[]{this}) : this.a;
        }
    }

    public static final class b extends RecyclerView.Adapter<a> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final LayoutInflater a;

        @Nullable
        public b60.c b;

        public b(@NotNull LayoutInflater layoutInflater) {
            this.a = layoutInflater;
        }

        public final int getItemCount() {
            List<b60.b> listC;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-810028859")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-810028859", new Object[]{this})).intValue();
            }
            b60.c cVar = this.b;
            if (cVar == null || (listC = cVar.c()) == null) {
                return 0;
            }
            return listC.size();
        }

        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            List<b60.b> listC;
            a aVar = (a) viewHolder;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1622888533")) {
                iSurgeon.surgeon$dispatch("1622888533", new Object[]{this, aVar, Integer.valueOf(i)});
                return;
            }
            kotlin.jvm.internal.i.f(aVar, "holder");
            g50.c cVarS = aVar.S();
            b60.c cVar = this.b;
            cVarS.q(new com.aliexpress.android.moduleaidetail.ui.overlay.a((cVar == null || (listC = cVar.c()) == null) ? null : listC.get(i), this.b));
        }

        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1383855871")) {
                return (a) iSurgeon.surgeon$dispatch("-1383855871", new Object[]{this, viewGroup, Integer.valueOf(i)});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            g50.c cVarP = g50.c.p(this.a, viewGroup);
            kotlin.jvm.internal.i.e(cVarP, "inflate(inflater, parent, false)");
            return new a(cVarP);
        }

        public final void p(@Nullable b60.c cVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1539593861")) {
                iSurgeon.surgeon$dispatch("-1539593861", new Object[]{this, cVar});
            } else {
                this.b = cVar;
            }
        }
    }

    public static final class c extends h {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void onStart() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2016345363")) {
                iSurgeon.surgeon$dispatch("-2016345363", new Object[]{this});
                return;
            }
            super.onStart();
            l lVar = l.a;
            View viewFindViewById = findViewById(2131363070);
            if (viewFindViewById != null) {
                BottomSheetBehavior.D(viewFindViewById).H(3);
            }
        }
    }

    public static void F2(InstallmentListFragment installmentListFragment, b60.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-222021745")) {
            iSurgeon.surgeon$dispatch("-222021745", new Object[]{installmentListFragment, cVar});
            return;
        }
        b bVar = installmentListFragment.c;
        if (bVar == null) {
            kotlin.jvm.internal.i.o("adapter");
            throw null;
        }
        bVar.p(cVar);
        b bVar2 = installmentListFragment.c;
        if (bVar2 != null) {
            bVar2.notifyDataSetChanged();
        } else {
            kotlin.jvm.internal.i.o("adapter");
            throw null;
        }
    }

    public final void G2(@Nullable b60.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-29873571")) {
            iSurgeon.surgeon$dispatch("-29873571", new Object[]{this, cVar});
            return;
        }
        this.d = cVar;
        com.aliexpress.android.moduleaidetail.ui.overlay.c cVar2 = this.a;
        if (cVar2 != null) {
            cVar2.U0(cVar);
        }
    }

    public final int getTheme() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "821265658")) {
            return ((Integer) iSurgeon.surgeon$dispatch("821265658", new Object[]{this})).intValue();
        }
        return 2131951640;
    }

    @NotNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1441599886") ? (Dialog) iSurgeon.surgeon$dispatch("-1441599886", new Object[]{this, bundle}) : new c(requireContext(), getTheme());
    }

    @NotNull
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1098883505")) {
            return (View) iSurgeon.surgeon$dispatch("-1098883505", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        g50.a aVarP = g50.a.p(getLayoutInflater(), viewGroup);
        this.b = aVarP;
        aVarP.m(this);
        View view = ((ViewDataBinding) aVarP).d;
        kotlin.jvm.internal.i.e(view, "inflate(layoutInflater, …ner = this\n        }.root");
        return view;
    }

    public final void onDestroyView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "282762672")) {
            iSurgeon.surgeon$dispatch("282762672", new Object[]{this});
            return;
        }
        super/*androidx.fragment.app.n*/.onDestroyView();
        com.aliexpress.android.moduleaidetail.ui.overlay.c cVar = this.a;
        if (cVar != null) {
            if (cVar == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            cVar.S0().l(this);
            com.aliexpress.android.moduleaidetail.ui.overlay.c cVar2 = this.a;
            if (cVar2 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            cVar2.P0().l(this);
        }
        this.b = null;
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        g50.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1169095122")) {
            iSurgeon.surgeon$dispatch("-1169095122", new Object[]{this, view, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity == null || (aVar = this.b) == null) {
            return;
        }
        com.aliexpress.android.moduleaidetail.ui.overlay.c cVar = (com.aliexpress.android.moduleaidetail.ui.overlay.c) p.a(activity, com.aliexpress.android.moduleaidetail.ui.overlay.c.class);
        cVar.U0(this.d);
        aVar.q(cVar);
        this.a = cVar;
        DividerItemDecoration dividerItemDecoration = new DividerItemDecoration(activity, 1);
        Drawable drawableB = ContextCompat.c.b(activity, 2131230987);
        if (drawableB != null) {
            dividerItemDecoration.setDrawable(drawableB);
        }
        BottomSheetRecyclerView bottomSheetRecyclerView = aVar.t;
        bottomSheetRecyclerView.addItemDecoration(dividerItemDecoration);
        LayoutInflater layoutInflater = getLayoutInflater();
        kotlin.jvm.internal.i.e(layoutInflater, "layoutInflater");
        b bVar = new b(layoutInflater);
        this.c = bVar;
        bottomSheetRecyclerView.setAdapter(bVar);
        com.aliexpress.android.moduleaidetail.ui.overlay.c cVar2 = this.a;
        if (cVar2 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        cVar2.S0().f(this, new e0(this, 1));
        com.aliexpress.android.moduleaidetail.ui.overlay.c cVar3 = this.a;
        if (cVar3 != null) {
            cVar3.P0().f(this, new com.alibaba.arch.lifecycle.c(new kv1.l<l, l>() { // from class: com.aliexpress.android.moduleaidetail.ui.overlay.InstallmentListFragment.onViewCreated.5
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((l) obj);
                    return l.a;
                }

                public final void invoke(@NotNull l lVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-953109602")) {
                        iSurgeon2.surgeon$dispatch("-953109602", new Object[]{this, lVar});
                    } else {
                        kotlin.jvm.internal.i.f(lVar, "it");
                        InstallmentListFragment.this.dismissAllowingStateLoss();
                    }
                }
            }));
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }
}
