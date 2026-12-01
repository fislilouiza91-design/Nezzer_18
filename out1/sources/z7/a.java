package z7;

import com.alibaba.aliexpress.android.search.activate.bean.ActivateTppResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final ActivateTppResult f17429a;

    public a(@Nullable ActivateTppResult activateTppResult) {
        this.f17429a = activateTppResult;
    }

    @Nullable
    public final ActivateTppResult a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "740806590") ? (ActivateTppResult) iSurgeon.surgeon$dispatch("740806590", new Object[]{this}) : this.f17429a;
    }
}
