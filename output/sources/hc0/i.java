package hc0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv2.pojo.AreaSearchItem;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f54573a = new i();

    @NotNull
    public final h a(@NotNull AreaSearchItem searchItem, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1434312690")) {
            return (h) iSurgeon.surgeon$dispatch("1434312690", new Object[]{this, searchItem, Boolean.valueOf(z12)});
        }
        kotlin.jvm.internal.i.g(searchItem, "searchItem");
        return new h(searchItem, z12);
    }
}
