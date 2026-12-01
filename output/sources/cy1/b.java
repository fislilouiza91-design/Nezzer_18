package cy1;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class b {

    public static class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f50578a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ byte[] f50579b;

        public a(String str, byte[] bArr) {
            this.f50578a = str;
            this.f50579b = bArr;
        }

        @Override // cy1.b
        public final long contentLength() {
            return this.f50579b.length;
        }

        @Override // cy1.b
        public final String contentType() {
            return this.f50578a;
        }

        @Override // cy1.b
        public final void writeTo(OutputStream outputStream) throws IOException {
            outputStream.write(this.f50579b);
        }
    }

    public static b create(String str, byte[] bArr) throws Exception {
        if (bArr != null) {
            return new a(str, bArr);
        }
        throw new NullPointerException("content == null");
    }

    public long contentLength() {
        return -1L;
    }

    public abstract String contentType();

    public abstract void writeTo(OutputStream outputStream) throws IOException;
}
