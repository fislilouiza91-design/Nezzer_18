package nf;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.h;
import com.google.android.material.bottomsheet.i;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnf/a;", "Lcom/google/android/material/bottomsheet/i;", "<init>", "()V", "res-common_release"}, k = 1, mv = {1, 4, 2})
public abstract class a extends i {
    public abstract float F2();

    @NotNull
    public abstract View G2();

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        if (getContext() == null) {
            return super.onCreateDialog(bundle);
        }
        Context context = getContext();
        kotlin.jvm.internal.i.c(context);
        h hVar = new h(context, 2131952122);
        View viewG2 = G2();
        float fF2 = F2();
        Resources system = Resources.getSystem();
        kotlin.jvm.internal.i.e(system, "Resources.getSystem()");
        hVar.setContentView(viewG2, new ViewGroup.LayoutParams(-1, (int) (fF2 * system.getDisplayMetrics().heightPixels)));
        BottomSheetBehavior bottomSheetBehaviorD = BottomSheetBehavior.D(hVar.findViewById(2131363070));
        kotlin.jvm.internal.i.e(bottomSheetBehaviorD, "BottomSheetBehavior.from(bottomSheet)");
        bottomSheetBehaviorD.H(3);
        return hVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void onDestroyView() {
        super/*androidx.fragment.app.n*/.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public void _$_clearFindViewByIdCache() {
    }
}
