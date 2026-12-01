package pk0;

import com.ahe.android.hybridengine.r0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a extends r0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final IAncItemModel f65784a;

    public a(@Nullable IAncItemModel iAncItemModel) {
        this.f65784a = iAncItemModel;
    }

    @Nullable
    public final IAncItemModel a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-360037398") ? (IAncItemModel) iSurgeon.surgeon$dispatch("-360037398", new Object[]{this}) : this.f65784a;
    }
}
