package kf;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c extends ByteArrayOutputStream {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f14450a;

    public c(a aVar) {
        this.f14450a = aVar;
        ((ByteArrayOutputStream) this).buf = aVar.a(Math.max(256, 256));
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1733671328")) {
            iSurgeon.surgeon$dispatch("-1733671328", new Object[]{this});
            return;
        }
        this.f14450a.b(((ByteArrayOutputStream) this).buf);
        ((ByteArrayOutputStream) this).buf = null;
        super.close();
    }

    public final void f(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1252800789")) {
            iSurgeon.surgeon$dispatch("-1252800789", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        int i11 = ((ByteArrayOutputStream) this).count;
        if (i11 + i10 <= ((ByteArrayOutputStream) this).buf.length) {
            return;
        }
        int i12 = (i11 + i10) * 2;
        a aVar = this.f14450a;
        byte[] bArrA = aVar.a(i12);
        System.arraycopy(((ByteArrayOutputStream) this).buf, 0, bArrA, 0, ((ByteArrayOutputStream) this).count);
        aVar.b(((ByteArrayOutputStream) this).buf);
        ((ByteArrayOutputStream) this).buf = bArrA;
    }

    public final void finalize() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1266726956")) {
            iSurgeon.surgeon$dispatch("-1266726956", new Object[]{this});
            return;
        }
        try {
            this.f14450a.b(((ByteArrayOutputStream) this).buf);
            super.finalize();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public final synchronized void write(byte[] bArr, int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1501805056")) {
            iSurgeon.surgeon$dispatch("1501805056", new Object[]{this, bArr, Integer.valueOf(i10), Integer.valueOf(i11)});
        } else {
            f(i11);
            super.write(bArr, i10, i11);
        }
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public final synchronized void write(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1166944010")) {
            iSurgeon.surgeon$dispatch("1166944010", new Object[]{this, Integer.valueOf(i10)});
        } else {
            f(1);
            super.write(i10);
        }
    }
}
