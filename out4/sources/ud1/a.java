package ud1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.x;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // ud1.c
    public final boolean a(@NotNull CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-399775709")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-399775709", new Object[]{this, charSequence})).booleanValue();
        }
        i.f(charSequence, "string");
        return charSequence.length() > 100;
    }

    @Override // ud1.c
    public final boolean b(@NotNull CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "452600292")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("452600292", new Object[]{this, charSequence})).booleanValue();
        }
        i.f(charSequence, "string");
        return x.d(charSequence.toString());
    }
}
