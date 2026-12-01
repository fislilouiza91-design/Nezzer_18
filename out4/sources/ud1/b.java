package ud1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int a;
    public final int b;

    public b(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // ud1.c
    public final boolean a(@NotNull CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "848269831")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("848269831", new Object[]{this, charSequence})).booleanValue();
        }
        i.f(charSequence, "string");
        return charSequence.length() > this.a;
    }

    @Override // ud1.c
    public final boolean b(@NotNull CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "487306368")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("487306368", new Object[]{this, charSequence})).booleanValue();
        }
        i.f(charSequence, "string");
        return charSequence.length() <= this.a && charSequence.length() >= this.b;
    }
}
