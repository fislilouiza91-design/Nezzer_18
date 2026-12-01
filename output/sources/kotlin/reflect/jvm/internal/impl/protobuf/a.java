package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class a implements m {
    protected int memoizedHashCode = 0;

    public UninitializedMessageException newUninitializedMessageException() {
        return new UninitializedMessageException(this);
    }

    public void writeDelimitedTo(OutputStream outputStream) throws IOException {
        int serializedSize = getSerializedSize();
        int iE = CodedOutputStream.e(serializedSize) + serializedSize;
        if (iE > 4096) {
            iE = 4096;
        }
        CodedOutputStream codedOutputStreamI = CodedOutputStream.i(outputStream, iE);
        codedOutputStreamI.t(serializedSize);
        writeTo(codedOutputStreamI);
        codedOutputStreamI.h();
    }

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.protobuf.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0706a<BuilderType extends AbstractC0706a> implements m.a {
        @Override // kotlin.reflect.jvm.internal.impl.protobuf.m.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public abstract BuilderType r(d dVar, e eVar) throws IOException;

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.protobuf.a$a$a, reason: collision with other inner class name */
        public static final class C0707a extends FilterInputStream {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f59033a;

            public C0707a(InputStream inputStream, int i12) {
                super(inputStream);
                this.f59033a = i12;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final int available() throws IOException {
                return Math.min(super.available(), this.f59033a);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final int read() throws IOException {
                if (this.f59033a <= 0) {
                    return -1;
                }
                int i12 = super.read();
                if (i12 >= 0) {
                    this.f59033a--;
                }
                return i12;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final long skip(long j12) throws IOException {
                long jSkip = super.skip(Math.min(j12, this.f59033a));
                if (jSkip >= 0) {
                    this.f59033a = (int) (((long) this.f59033a) - jSkip);
                }
                return jSkip;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final int read(byte[] bArr, int i12, int i13) throws IOException {
                int i14 = this.f59033a;
                if (i14 <= 0) {
                    return -1;
                }
                int i15 = super.read(bArr, i12, Math.min(i13, i14));
                if (i15 >= 0) {
                    this.f59033a -= i15;
                }
                return i15;
            }
        }
    }
}
