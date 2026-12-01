package hd1;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.felin.core.common.ContentLoadingFrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.widget.ActivateButton;
import com.aliexpress.w.library.widget.OpenWalletPageBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class r {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final View a;

    @NonNull
    public final ContentLoadingFrameLayout b;

    @NonNull
    public final RecyclerView c;

    @NonNull
    public final OpenWalletPageBar d;

    @NonNull
    public final ActivateButton e;

    public r(@NonNull View view, @NonNull ContentLoadingFrameLayout contentLoadingFrameLayout, @NonNull RecyclerView recyclerView, @NonNull OpenWalletPageBar openWalletPageBar, @NonNull ActivateButton activateButton) {
        this.a = view;
        this.b = contentLoadingFrameLayout;
        this.c = recyclerView;
        this.d = openWalletPageBar;
        this.e = activateButton;
    }

    @NonNull
    public static r a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-585810279")) {
            return (r) iSurgeon.surgeon$dispatch("-585810279", new Object[]{view});
        }
        int i = 2131362324;
        View viewFindViewById = view.findViewById(2131362324);
        if (viewFindViewById != null) {
            i = 2131364734;
            ContentLoadingFrameLayout contentLoadingFrameLayoutFindViewById = view.findViewById(2131364734);
            if (contentLoadingFrameLayoutFindViewById != null) {
                i = 2131366139;
                RecyclerView recyclerViewFindViewById = view.findViewById(2131366139);
                if (recyclerViewFindViewById != null) {
                    i = 2131366823;
                    OpenWalletPageBar openWalletPageBar = (OpenWalletPageBar) view.findViewById(2131366823);
                    if (openWalletPageBar != null) {
                        i = 2131366988;
                        ActivateButton activateButton = (ActivateButton) view.findViewById(2131366988);
                        if (activateButton != null) {
                            return new r(viewFindViewById, contentLoadingFrameLayoutFindViewById, recyclerViewFindViewById, openWalletPageBar, activateButton);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
