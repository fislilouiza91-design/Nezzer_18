package y7;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ly7/b;", "Ly7/a;", "<init>", "()V", "module-search-activate_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // y7.a
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1365772260")) {
            return (String) iSurgeon.surgeon$dispatch("-1365772260", new Object[]{this});
        }
        return getTItemType() + "_list";
    }
}
