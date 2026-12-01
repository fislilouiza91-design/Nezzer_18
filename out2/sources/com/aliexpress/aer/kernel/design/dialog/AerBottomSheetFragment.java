package com.aliexpress.aer.kernel.design.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.h;
import com.google.android.material.bottomsheet.i;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aliexpress/aer/kernel/design/dialog/AerBottomSheetFragment;", "Lcom/google/android/material/bottomsheet/i;", "res-common_release"}, k = 1, mv = {1, 4, 2})
public abstract class AerBottomSheetFragment extends i {

    @Nullable
    public BottomSheetBehavior<View> a;

    @NotNull
    public final p<? super View, ? super Integer, l> b;

    @NotNull
    public final kv1.a<l> c;
    public final Integer d;

    public static final class a extends BottomSheetBehavior.d {
        public final /* synthetic */ BottomSheetBehavior a;
        public final /* synthetic */ AerBottomSheetFragment b;

        public a(BottomSheetBehavior bottomSheetBehavior, AerBottomSheetFragment aerBottomSheetFragment) {
            this.a = bottomSheetBehavior;
            this.b = aerBottomSheetFragment;
        }

        public final void a(@NotNull View view, float f) {
            if (f < -0.9d) {
                BottomSheetBehavior bottomSheetBehavior = this.a;
                kotlin.jvm.internal.i.e(bottomSheetBehavior, "behavior");
                if (bottomSheetBehavior.F == 2) {
                    bottomSheetBehavior.H(5);
                }
            }
        }

        public final void b(@NotNull View view, int i) {
            AerBottomSheetFragment aerBottomSheetFragment = this.b;
            if (i == 5) {
                aerBottomSheetFragment.dismiss();
            }
            aerBottomSheetFragment.b.invoke(view, Integer.valueOf(i));
        }
    }

    public static final class b implements DialogInterface.OnShowListener {
        public final /* synthetic */ h a;

        public b(h hVar) {
            this.a = hVar;
        }

        @Override // android.content.DialogInterface.OnShowListener
        public final void onShow(DialogInterface dialogInterface) {
            BottomSheetBehavior bottomSheetBehaviorD = BottomSheetBehavior.D(this.a.findViewById(2131363070));
            kotlin.jvm.internal.i.e(bottomSheetBehaviorD, "behavior");
            bottomSheetBehaviorD.H(3);
        }
    }

    public AerBottomSheetFragment() {
        this(null);
    }

    public boolean F2() {
        return false;
    }

    public void _$_clearFindViewByIdCache() {
    }

    public final void onActivityCreated(@Nullable Bundle bundle) {
        super/*androidx.fragment.app.n*/.onActivityCreated(bundle);
        View view = getView();
        if (view != null) {
            Object parent = view.getParent();
            if (parent == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.View");
            }
            View view2 = (View) parent;
            view2.setBackgroundColor(0);
            BottomSheetBehavior<View> bottomSheetBehaviorD = BottomSheetBehavior.D(view2);
            a aVar = new a(bottomSheetBehaviorD, this);
            ArrayList arrayList = bottomSheetBehaviorD.P;
            arrayList.clear();
            arrayList.add(aVar);
            l lVar = l.a;
            this.a = bottomSheetBehaviorD;
        }
    }

    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        h hVarOnCreateDialog = super.onCreateDialog(bundle);
        if (F2()) {
            hVarOnCreateDialog.setOnShowListener(new b(hVarOnCreateDialog));
        }
        return hVarOnCreateDialog;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        Integer num = this.d;
        if (num == null) {
            return super/*androidx.fragment.app.Fragment*/.onCreateView(layoutInflater, viewGroup, bundle);
        }
        View viewInflate = layoutInflater.inflate(2131558647, viewGroup, false);
        if (viewInflate == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
        }
        ViewGroup viewGroup2 = (ViewGroup) viewInflate;
        layoutInflater.inflate(num.intValue(), viewGroup2, true);
        return viewGroup2;
    }

    public /* synthetic */ void onDestroyView() {
        super/*androidx.fragment.app.n*/.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public AerBottomSheetFragment(@LayoutRes @Nullable Integer num) {
        this.d = num;
        this.b = new p<View, Integer, l>() { // from class: com.aliexpress.aer.kernel.design.dialog.AerBottomSheetFragment$onStateChange$1
            public final void invoke(@NotNull View view, int i) {
                kotlin.jvm.internal.i.f(view, "<anonymous parameter 0>");
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((View) obj, ((Number) obj2).intValue());
                return l.a;
            }
        };
        this.c = new kv1.a<l>() { // from class: com.aliexpress.aer.kernel.design.dialog.AerBottomSheetFragment$close$1
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m63invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m63invoke() {
                this.this$0.dismiss();
            }
        };
    }
}
