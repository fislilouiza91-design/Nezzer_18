package ly;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final RcmdTabPageFragment a;

    @Nullable
    public final RecyclerView b;

    @Nullable
    public final ANCContainerView c;

    @Nullable
    public final x0 d;

    public b(@NotNull RcmdTabPageFragment rcmdTabPageFragment, @Nullable RecyclerView recyclerView, @Nullable ANCContainerView aNCContainerView, @Nullable x0 x0Var) {
        this.a = rcmdTabPageFragment;
        this.b = recyclerView;
        this.c = aNCContainerView;
        this.d = x0Var;
    }

    @Nullable
    public final x0 a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1898754867") ? (x0) iSurgeon.surgeon$dispatch("1898754867", new Object[]{this}) : this.d;
    }

    @Nullable
    public final ANCContainerView b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "746492303") ? (ANCContainerView) iSurgeon.surgeon$dispatch("746492303", new Object[]{this}) : this.c;
    }

    @NotNull
    public final Fragment c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "413269155") ? (Fragment) iSurgeon.surgeon$dispatch("413269155", new Object[]{this}) : this.a;
    }

    @Nullable
    public final RecyclerView d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "926569662") ? (RecyclerView) iSurgeon.surgeon$dispatch("926569662", new Object[]{this}) : this.b;
    }
}
