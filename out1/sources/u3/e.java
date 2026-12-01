package u3;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f16352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f16353b = 0;

    public e(InputStream inputStream) {
        this.f16352a = null;
        if (inputStream == null) {
            throw new NullPointerException("input stream cannot be null");
        }
        this.f16352a = inputStream;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        this.f16353b++;
        return this.f16352a.read();
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.f16352a.read(bArr, i10, i11);
        if (i12 != -1) {
            this.f16353b += (long) i12;
        }
        return i12;
    }
}
