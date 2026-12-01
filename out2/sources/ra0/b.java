package ra0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.channel.hybrid.multitab.view.MultiTabTitle;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ArrayList a = new ArrayList();
    public int b;

    @NotNull
    public final List<MultiTabTitle> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-758944938") ? (List) iSurgeon.surgeon$dispatch("-758944938", new Object[]{this}) : this.a;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "775463990") ? ((Integer) iSurgeon.surgeon$dispatch("775463990", new Object[]{this})).intValue() : this.b;
    }

    public final void c(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "733134228")) {
            iSurgeon.surgeon$dispatch("733134228", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.b = i;
        }
    }
}
