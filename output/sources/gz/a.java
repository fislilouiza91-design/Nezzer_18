package gz;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct.repo.DaiCacheDataSource;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final DaiCacheDataSource f54193a;

    public a(@NotNull DaiCacheDataSource daiCacheDataSource) {
        this.f54193a = daiCacheDataSource;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1002909170")) {
            iSurgeon.surgeon$dispatch("-1002909170", new Object[]{this});
        } else {
            this.f54193a.a();
        }
    }

    @NotNull
    public final List<fz.b> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "988258240") ? (List) iSurgeon.surgeon$dispatch("988258240", new Object[]{this}) : this.f54193a.c();
    }
}
