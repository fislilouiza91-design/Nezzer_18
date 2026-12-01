package hd1;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.bonus.view.LoadMoreRecyclerView;
import com.aliexpress.w.library.widget.AliExpressWalletActionBar;
import com.aliexpress.w.library.widget.CommonEmpty;
import com.aliexpress.w.library.widget.CommonError;
import com.aliexpress.w.library.widget.FilterView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final ConstraintLayout a;

    @NonNull
    public final AliExpressWalletActionBar b;

    @NonNull
    public final FilterView c;

    @NonNull
    public final CommonEmpty d;

    @NonNull
    public final CommonError e;

    @NonNull
    public final LoadMoreRecyclerView f;

    @NonNull
    public final SwipeRefreshLayout g;

    public p(@NonNull ConstraintLayout constraintLayout, @NonNull AliExpressWalletActionBar aliExpressWalletActionBar, @NonNull FilterView filterView, @NonNull CommonEmpty commonEmpty, @NonNull CommonError commonError, @NonNull LoadMoreRecyclerView loadMoreRecyclerView, @NonNull SwipeRefreshLayout swipeRefreshLayout) {
        this.a = constraintLayout;
        this.b = aliExpressWalletActionBar;
        this.c = filterView;
        this.d = commonEmpty;
        this.e = commonError;
        this.f = loadMoreRecyclerView;
        this.g = swipeRefreshLayout;
    }

    @NonNull
    public static p a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-513904455")) {
            return (p) iSurgeon.surgeon$dispatch("-513904455", new Object[]{view});
        }
        int i = 2131361908;
        AliExpressWalletActionBar aliExpressWalletActionBar = (AliExpressWalletActionBar) view.findViewById(2131361908);
        if (aliExpressWalletActionBar != null) {
            i = 2131363449;
            FilterView filterView = (FilterView) view.findViewById(2131363449);
            if (filterView != null) {
                i = 2131364679;
                if (((LinearLayout) view.findViewById(2131364679)) != null) {
                    i = 2131364767;
                    CommonEmpty commonEmpty = (CommonEmpty) view.findViewById(2131364767);
                    if (commonEmpty != null) {
                        i = 2131364768;
                        CommonError commonError = (CommonError) view.findViewById(2131364768);
                        if (commonError != null) {
                            i = 2131366144;
                            LoadMoreRecyclerView loadMoreRecyclerView = (LoadMoreRecyclerView) view.findViewById(2131366144);
                            if (loadMoreRecyclerView != null) {
                                i = 2131366608;
                                SwipeRefreshLayout swipeRefreshLayoutFindViewById = view.findViewById(2131366608);
                                if (swipeRefreshLayoutFindViewById != null) {
                                    return new p((ConstraintLayout) view, aliExpressWalletActionBar, filterView, commonEmpty, commonError, loadMoreRecyclerView, swipeRefreshLayoutFindViewById);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public final ConstraintLayout b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2019722430") ? (ConstraintLayout) iSurgeon.surgeon$dispatch("-2019722430", new Object[]{this}) : this.a;
    }
}
