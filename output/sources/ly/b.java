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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final RcmdTabPageFragment f61543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final RecyclerView f61544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final ANCContainerView f61545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final x0 f61546d;

    public b(@NotNull RcmdTabPageFragment rcmdTabPageFragment, @Nullable RecyclerView recyclerView, @Nullable ANCContainerView aNCContainerView, @Nullable x0 x0Var) {
        this.f61543a = rcmdTabPageFragment;
        this.f61544b = recyclerView;
        this.f61545c = aNCContainerView;
        this.f61546d = x0Var;
    }

    @Nullable
    public final x0 a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1898754867") ? (x0) iSurgeon.surgeon$dispatch("1898754867", new Object[]{this}) : this.f61546d;
    }

    @Nullable
    public final ANCContainerView b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "746492303") ? (ANCContainerView) iSurgeon.surgeon$dispatch("746492303", new Object[]{this}) : this.f61545c;
    }

    @NotNull
    public final Fragment c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "413269155") ? (Fragment) iSurgeon.surgeon$dispatch("413269155", new Object[]{this}) : this.f61543a;
    }

    @Nullable
    public final RecyclerView d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "926569662") ? (RecyclerView) iSurgeon.surgeon$dispatch("926569662", new Object[]{this}) : this.f61544b;
    }
}
