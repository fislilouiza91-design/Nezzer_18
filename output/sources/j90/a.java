package j90;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f56983a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final String[] f56984b = {"mtop.ae.ld.querydetail.ultron", "mtop.ae.ld.querydetail.ultron", "1.0", "POST"};

    @NotNull
    public final String[] a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1979358948") ? (String[]) iSurgeon.surgeon$dispatch("1979358948", new Object[]{this}) : f56984b;
    }
}
