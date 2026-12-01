package kv;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f60334a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public static InterfaceC0724a f60335b;

    /* JADX INFO: renamed from: kv.a$a, reason: collision with other inner class name */
    public interface InterfaceC0724a {
        void a();
    }

    @Nullable
    public final InterfaceC0724a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "651998807") ? (InterfaceC0724a) iSurgeon.surgeon$dispatch("651998807", new Object[]{this}) : f60335b;
    }

    public final void b(@Nullable InterfaceC0724a interfaceC0724a) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1711141819")) {
            iSurgeon.surgeon$dispatch("-1711141819", new Object[]{this, interfaceC0724a});
        } else {
            f60335b = interfaceC0724a;
        }
    }
}
