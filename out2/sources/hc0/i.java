package hc0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv2.pojo.AreaSearchItem;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final i a = new i();

    @NotNull
    public final h a(@NotNull AreaSearchItem areaSearchItem, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1434312690")) {
            return (h) iSurgeon.surgeon$dispatch("1434312690", new Object[]{this, areaSearchItem, Boolean.valueOf(z)});
        }
        kotlin.jvm.internal.i.g(areaSearchItem, "searchItem");
        return new h(areaSearchItem, z);
    }
}
