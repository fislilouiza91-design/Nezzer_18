package j90;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.net.NetType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @NotNull
    public static final String[] b = {"mtop.ae.ld.querydetail.ultron", "mtop.ae.ld.querydetail.ultron", "1.0", NetType.POST};

    @NotNull
    public final String[] a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1979358948") ? (String[]) iSurgeon.surgeon$dispatch("1979358948", new Object[]{this}) : b;
    }
}
