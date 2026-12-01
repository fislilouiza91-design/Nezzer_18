package ud1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f70583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f70584b;

    public b(int i12, int i13) {
        this.f70583a = i12;
        this.f70584b = i13;
    }

    @Override // ud1.c
    public final boolean a(@NotNull CharSequence string) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "848269831")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("848269831", new Object[]{this, string})).booleanValue();
        }
        i.f(string, "string");
        return string.length() > this.f70583a;
    }

    @Override // ud1.c
    public final boolean b(@NotNull CharSequence string) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "487306368")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("487306368", new Object[]{this, string})).booleanValue();
        }
        i.f(string, "string");
        return string.length() <= this.f70583a && string.length() >= this.f70584b;
    }
}
