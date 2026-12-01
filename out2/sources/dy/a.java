package dy;

import android.view.View;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aesearch.common.floor.skeleton.SkeletonFloorHolder;
import com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerDelegate$1;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends st.a<b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final RcmdTabPageFragment$registerDelegate$1 a;

    public a(@Nullable RcmdTabPageFragment$registerDelegate$1 rcmdTabPageFragment$registerDelegate$1) {
        this.a = rcmdTabPageFragment$registerDelegate$1;
    }

    @Override // st.a
    @NotNull
    public final ANCHolder<b> create(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-256245961")) {
            return (ANCHolder) iSurgeon.surgeon$dispatch("-256245961", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131559279, viewGroup, viewGroup, "parent", false);
        i.e(viewB, "view");
        return new SkeletonFloorHolder(viewB, this.a);
    }
}
