package w10;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import du.d;
import java.util.ArrayList;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ b b;

    public a(ArrayList arrayList, b bVar) {
        this.a = arrayList;
        this.b = bVar;
    }

    @Override // du.d
    public final void error(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "28899371")) {
            iSurgeon.surgeon$dispatch("28899371", new Object[]{this, str, str2});
        }
    }

    @Override // du.d
    public final void success(@NotNull String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-524979376")) {
            iSurgeon.surgeon$dispatch("-524979376", new Object[]{this, str, str2});
            return;
        }
        i.f(str, "query");
        if (str2 == null || str2.length() == 0) {
            return;
        }
        this.a.addAll(b.a(this.b, str, str2));
    }
}
