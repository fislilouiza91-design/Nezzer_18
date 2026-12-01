package hd1;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.bonus.view.LoadMoreRecyclerView;
import com.aliexpress.w.library.widget.CommonEmpty;
import com.aliexpress.w.library.widget.CommonError;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final CommonEmpty a;

    @NonNull
    public final CommonError b;

    @NonNull
    public final LinearLayout c;

    @NonNull
    public final LinearLayout d;

    @NonNull
    public final LoadMoreRecyclerView e;

    @NonNull
    public final SwipeRefreshLayout f;

    @NonNull
    public final TextView g;

    @NonNull
    public final TextView h;

    @NonNull
    public final TextView i;

    public q(@NonNull CommonEmpty commonEmpty, @NonNull CommonError commonError, @NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull LoadMoreRecyclerView loadMoreRecyclerView, @NonNull SwipeRefreshLayout swipeRefreshLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.a = commonEmpty;
        this.b = commonError;
        this.c = linearLayout;
        this.d = linearLayout2;
        this.e = loadMoreRecyclerView;
        this.f = swipeRefreshLayout;
        this.g = textView;
        this.h = textView2;
        this.i = textView3;
    }

    @NonNull
    public static q a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-614071149")) {
            return (q) iSurgeon.surgeon$dispatch("-614071149", new Object[]{view});
        }
        int i = 2131364767;
        CommonEmpty commonEmpty = (CommonEmpty) view.findViewById(2131364767);
        if (commonEmpty != null) {
            i = 2131364768;
            CommonError commonError = (CommonError) view.findViewById(2131364768);
            if (commonError != null) {
                i = 2131364773;
                LinearLayout linearLayout = (LinearLayout) view.findViewById(2131364773);
                if (linearLayout != null) {
                    i = 2131364885;
                    LinearLayout linearLayout2 = (LinearLayout) view.findViewById(2131364885);
                    if (linearLayout2 != null) {
                        i = 2131366144;
                        LoadMoreRecyclerView loadMoreRecyclerView = (LoadMoreRecyclerView) view.findViewById(2131366144);
                        if (loadMoreRecyclerView != null) {
                            i = 2131366608;
                            SwipeRefreshLayout swipeRefreshLayoutFindViewById = view.findViewById(2131366608);
                            if (swipeRefreshLayoutFindViewById != null) {
                                i = 2131367260;
                                TextView textView = (TextView) view.findViewById(2131367260);
                                if (textView != null) {
                                    i = 2131367489;
                                    TextView textView2 = (TextView) view.findViewById(2131367489);
                                    if (textView2 != null) {
                                        i = 2131368080;
                                        TextView textView3 = (TextView) view.findViewById(2131368080);
                                        if (textView3 != null) {
                                            return new q(commonEmpty, commonError, linearLayout, linearLayout2, loadMoreRecyclerView, swipeRefreshLayoutFindViewById, textView, textView2, textView3);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
