package r10;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import dy.e;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e a = new e();
    public boolean b;

    @NotNull
    public final List<wx.a> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-76622039") ? (List) iSurgeon.surgeon$dispatch("-76622039", new Object[]{this}) : this.a.a(true ^ this.b);
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "177767749")) {
            iSurgeon.surgeon$dispatch("177767749", new Object[]{this});
        } else {
            this.b = true;
        }
    }
}
