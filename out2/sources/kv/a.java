package kv;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @Nullable
    public static InterfaceC0155a b;

    /* JADX INFO: renamed from: kv.a$a, reason: collision with other inner class name */
    public interface InterfaceC0155a {
        void a();
    }

    @Nullable
    public final InterfaceC0155a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "651998807") ? (InterfaceC0155a) iSurgeon.surgeon$dispatch("651998807", new Object[]{this}) : b;
    }

    public final void b(@Nullable InterfaceC0155a interfaceC0155a) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1711141819")) {
            iSurgeon.surgeon$dispatch("-1711141819", new Object[]{this, interfaceC0155a});
        } else {
            b = interfaceC0155a;
        }
    }
}
