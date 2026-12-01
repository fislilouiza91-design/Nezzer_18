package kf;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c extends ByteArrayOutputStream {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f57734a;

    public c(a aVar) {
        this.f57734a = aVar;
        ((ByteArrayOutputStream) this).buf = aVar.a(Math.max(256, 256));
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1733671328")) {
            iSurgeon.surgeon$dispatch("-1733671328", new Object[]{this});
            return;
        }
        this.f57734a.b(((ByteArrayOutputStream) this).buf);
        ((ByteArrayOutputStream) this).buf = null;
        super.close();
    }

    public final void f(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1252800789")) {
            iSurgeon.surgeon$dispatch("-1252800789", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        int i13 = ((ByteArrayOutputStream) this).count;
        if (i13 + i12 <= ((ByteArrayOutputStream) this).buf.length) {
            return;
        }
        int i14 = (i13 + i12) * 2;
        a aVar = this.f57734a;
        byte[] bArrA = aVar.a(i14);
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
            this.f57734a.b(((ByteArrayOutputStream) this).buf);
            super.finalize();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public final synchronized void write(byte[] bArr, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1501805056")) {
            iSurgeon.surgeon$dispatch("1501805056", new Object[]{this, bArr, Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            f(i13);
            super.write(bArr, i12, i13);
        }
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public final synchronized void write(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1166944010")) {
            iSurgeon.surgeon$dispatch("1166944010", new Object[]{this, Integer.valueOf(i12)});
        } else {
            f(1);
            super.write(i12);
        }
    }
}
