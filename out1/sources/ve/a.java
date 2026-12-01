package ve;

import android.os.RemoteException;
import anetwork.channel.aidl.ParcelableInputStream;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends InputStream {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ParcelableInputStream f16663a;

    public a(ParcelableInputStream parcelableInputStream) {
        this.f16663a = parcelableInputStream;
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "45959391")) {
            return ((Integer) iSurgeon.surgeon$dispatch("45959391", new Object[]{this})).intValue();
        }
        try {
            return this.f16663a.available();
        } catch (RemoteException e10) {
            throw new IOException(e10);
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "249095005")) {
            iSurgeon.surgeon$dispatch("249095005", new Object[]{this});
            return;
        }
        try {
            this.f16663a.close();
        } catch (RemoteException e10) {
            throw new IOException(e10);
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1330228530")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1330228530", new Object[]{this})).intValue();
        }
        try {
            return this.f16663a.readByte();
        } catch (RemoteException e10) {
            throw new IOException(e10);
        }
    }

    @Override // java.io.InputStream
    public final long skip(long j10) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1300422850")) {
            return ((Long) iSurgeon.surgeon$dispatch("1300422850", new Object[]{this, Long.valueOf(j10)})).longValue();
        }
        try {
            return this.f16663a.skip((int) j10);
        } catch (RemoteException e10) {
            throw new IOException(e10);
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1549152711")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1549152711", new Object[]{this, bArr})).intValue();
        }
        try {
            return this.f16663a.read(bArr);
        } catch (RemoteException e10) {
            throw new IOException(e10);
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1618851097")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1618851097", new Object[]{this, bArr, Integer.valueOf(i10), Integer.valueOf(i11)})).intValue();
        }
        try {
            return this.f16663a.readBytes(bArr, i10, i11);
        } catch (RemoteException e10) {
            throw new IOException(e10);
        }
    }
}
