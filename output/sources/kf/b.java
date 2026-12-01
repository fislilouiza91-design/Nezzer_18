package kf;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f57732b = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f57733a = new a();

    public static b c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1024770208") ? (b) iSurgeon.surgeon$dispatch("-1024770208", new Object[0]) : f57732b;
    }

    public final byte[] a(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-70419060") ? (byte[]) iSurgeon.surgeon$dispatch("-70419060", new Object[]{this, Integer.valueOf(i12)}) : this.f57733a.a(i12);
    }

    public final ByteArrayOutputStream b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-656660818") ? (ByteArrayOutputStream) iSurgeon.surgeon$dispatch("-656660818", new Object[]{this}) : new c(this.f57733a);
    }

    public final void d(byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1152812737")) {
            iSurgeon.surgeon$dispatch("-1152812737", new Object[]{this, bArr});
        } else {
            this.f57733a.b(bArr);
        }
    }
}
