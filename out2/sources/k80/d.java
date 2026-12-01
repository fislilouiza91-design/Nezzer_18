package k80;

import android.view.View;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.placeorder.ui.floors.divider.DividerSectionHolder;
import com.aliexpress.android.placeorder.viewmodel.g;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d extends st.a<jt.b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Lambda a;

    public d(@NotNull kv1.a<? extends g> aVar) {
        this.a = (Lambda) aVar;
    }

    @Override // st.a
    @NotNull
    public final ANCHolder<jt.b> create(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1156335631")) {
            return (ANCHolder) iSurgeon.surgeon$dispatch("1156335631", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131559266, viewGroup, viewGroup, "parent", false);
        i.e(viewB, "view");
        return new DividerSectionHolder(viewB, this.a);
    }
}
