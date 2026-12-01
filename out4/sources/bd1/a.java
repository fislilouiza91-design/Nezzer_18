package bd1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.counter.signup.ui.PurchaseSelectorView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final b a;

    @NonNull
    public final b b;

    public a(@NonNull b bVar, @NonNull b bVar2) {
        this.a = bVar;
        this.b = bVar2;
    }

    @NonNull
    public static a a(@NonNull LayoutInflater layoutInflater, @Nullable PurchaseSelectorView purchaseSelectorView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2053729504")) {
            return (a) iSurgeon.surgeon$dispatch("-2053729504", new Object[]{layoutInflater, purchaseSelectorView, Boolean.TRUE});
        }
        View viewInflate = layoutInflater.inflate(2131560987, (ViewGroup) purchaseSelectorView, false);
        purchaseSelectorView.addView(viewInflate);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "861934713")) {
            return (a) iSurgeon2.surgeon$dispatch("861934713", new Object[]{viewInflate});
        }
        int i = 2131366294;
        View viewFindViewById = viewInflate.findViewById(2131366294);
        if (viewFindViewById != null) {
            b bVarA = b.a(viewFindViewById);
            View viewFindViewById2 = viewInflate.findViewById(2131366297);
            if (viewFindViewById2 != null) {
                return new a(bVarA, b.a(viewFindViewById2));
            }
            i = 2131366297;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }
}
