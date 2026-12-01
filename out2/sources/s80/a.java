package s80;

import android.view.View;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.placeorder.ui.floors.semiclearance.SemiClearanceHolder;
import com.aliexpress.android.placeorder.ui.floors.semiclearance.SemiClearanceViewModel;
import com.aliexpress.android.placeorder.ui.h;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends h<SemiClearanceViewModel> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // st.a
    @NotNull
    public final ANCHolder<SemiClearanceViewModel> create(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-681508656")) {
            return (ANCHolder) iSurgeon.surgeon$dispatch("-681508656", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131559500, viewGroup, viewGroup, "parent", false);
        i.e(viewB, "view");
        return new SemiClearanceHolder(viewB);
    }
}
