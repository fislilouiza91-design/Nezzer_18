package hd1;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.felin.core.common.ContentLoadingFrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.widget.AliExpressWalletActionBar;
import com.aliexpress.w.library.widget.CommonError;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final ConstraintLayout a;

    @NonNull
    public final CommonError b;

    @NonNull
    public final ContentLoadingFrameLayout c;

    @NonNull
    public final RecyclerView d;

    public e0(@NonNull ConstraintLayout constraintLayout, @NonNull CommonError commonError, @NonNull ContentLoadingFrameLayout contentLoadingFrameLayout, @NonNull RecyclerView recyclerView) {
        this.a = constraintLayout;
        this.b = commonError;
        this.c = contentLoadingFrameLayout;
        this.d = recyclerView;
    }

    @NonNull
    public static e0 a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2026201543")) {
            return (e0) iSurgeon.surgeon$dispatch("-2026201543", new Object[]{view});
        }
        int i = 2131361908;
        if (((AliExpressWalletActionBar) view.findViewById(2131361908)) != null) {
            i = 2131364668;
            CommonError commonError = (CommonError) view.findViewById(2131364668);
            if (commonError != null) {
                i = 2131364734;
                ContentLoadingFrameLayout contentLoadingFrameLayoutFindViewById = view.findViewById(2131364734);
                if (contentLoadingFrameLayoutFindViewById != null) {
                    i = 2131366169;
                    RecyclerView recyclerViewFindViewById = view.findViewById(2131366169);
                    if (recyclerViewFindViewById != null) {
                        return new e0((ConstraintLayout) view, commonError, contentLoadingFrameLayoutFindViewById, recyclerViewFindViewById);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public final ConstraintLayout b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1934165985") ? (ConstraintLayout) iSurgeon.surgeon$dispatch("1934165985", new Object[]{this}) : this.a;
    }
}
