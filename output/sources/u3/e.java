package u3;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f70279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f70280b = 0;

    public e(InputStream inputStream) {
        this.f70279a = null;
        if (inputStream == null) {
            throw new NullPointerException("input stream cannot be null");
        }
        this.f70279a = inputStream;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        this.f70280b++;
        return this.f70279a.read();
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i12, int i13) throws IOException {
        int i14 = this.f70279a.read(bArr, i12, i13);
        if (i14 != -1) {
            this.f70280b += (long) i14;
        }
        return i14;
    }
}
