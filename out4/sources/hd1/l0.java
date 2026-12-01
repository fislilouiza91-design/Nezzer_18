package hd1;

import android.view.View;
import androidx.annotation.NonNull;
import com.alibaba.felin.core.common.ContentLoadingFrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.w.library.widget.CommonError;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final ANCContainerView a;

    @NonNull
    public final CommonError b;

    @NonNull
    public final ContentLoadingFrameLayout c;

    public l0(@NonNull ANCContainerView aNCContainerView, @NonNull CommonError commonError, @NonNull ContentLoadingFrameLayout contentLoadingFrameLayout) {
        this.a = aNCContainerView;
        this.b = commonError;
        this.c = contentLoadingFrameLayout;
    }

    @NonNull
    public static l0 a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2028422977")) {
            return (l0) iSurgeon.surgeon$dispatch("2028422977", new Object[]{view});
        }
        int i = 2131363590;
        ANCContainerView aNCContainerViewFindViewById = view.findViewById(2131363590);
        if (aNCContainerViewFindViewById != null) {
            i = 2131364668;
            CommonError commonError = (CommonError) view.findViewById(2131364668);
            if (commonError != null) {
                i = 2131364734;
                ContentLoadingFrameLayout contentLoadingFrameLayoutFindViewById = view.findViewById(2131364734);
                if (contentLoadingFrameLayoutFindViewById != null) {
                    return new l0(aNCContainerViewFindViewById, commonError, contentLoadingFrameLayoutFindViewById);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
