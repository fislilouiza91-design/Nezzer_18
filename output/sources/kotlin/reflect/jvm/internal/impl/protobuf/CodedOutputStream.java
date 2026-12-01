package kotlin.reflect.jvm.internal.impl.protobuf;

import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class CodedOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f59013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f59014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f59015c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OutputStream f59016d;

    public static class OutOfSpaceException extends IOException {
        public OutOfSpaceException() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }
    }

    public CodedOutputStream(OutputStream outputStream, byte[] bArr) {
        this.f59016d = outputStream;
        this.f59013a = bArr;
        this.f59014b = bArr.length;
    }

    public static int a(int i12, int i13) {
        return c(i13) + g(i12);
    }

    public static int b(int i12, int i13) {
        return c(i13) + g(i12);
    }

    public static int c(int i12) {
        if (i12 >= 0) {
            return e(i12);
        }
        return 10;
    }

    public static int d(int i12, m mVar) {
        int iG = g(i12);
        int serializedSize = mVar.getSerializedSize();
        return e(serializedSize) + serializedSize + iG;
    }

    public static int e(int i12) {
        if ((i12 & (-128)) == 0) {
            return 1;
        }
        if ((i12 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i12) == 0) {
            return 3;
        }
        return (i12 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int f(long j12) {
        if (((-128) & j12) == 0) {
            return 1;
        }
        if (((-16384) & j12) == 0) {
            return 2;
        }
        if (((-2097152) & j12) == 0) {
            return 3;
        }
        if (((-268435456) & j12) == 0) {
            return 4;
        }
        if (((-34359738368L) & j12) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j12) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j12) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j12) == 0) {
            return 8;
        }
        return (j12 & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    public static int g(int i12) {
        return e(i12 << 3);
    }

    public static CodedOutputStream i(OutputStream outputStream, int i12) {
        return new CodedOutputStream(outputStream, new byte[i12]);
    }

    public final void h() throws IOException {
        if (this.f59016d != null) {
            j();
        }
    }

    public final void j() throws IOException {
        OutputStream outputStream = this.f59016d;
        if (outputStream == null) {
            throw new OutOfSpaceException();
        }
        outputStream.write(this.f59013a, 0, this.f59015c);
        this.f59015c = 0;
    }

    public final void k(int i12, int i13) throws IOException {
        v(i12, 0);
        m(i13);
    }

    public final void l(int i12, int i13) throws IOException {
        v(i12, 0);
        m(i13);
    }

    public final void m(int i12) throws IOException {
        if (i12 >= 0) {
            t(i12);
        } else {
            u(i12);
        }
    }

    public final void n(int i12, m mVar) throws IOException {
        v(i12, 2);
        t(mVar.getSerializedSize());
        mVar.writeTo(this);
    }

    public final void o(int i12) throws IOException {
        byte b12 = (byte) i12;
        if (this.f59015c == this.f59014b) {
            j();
        }
        int i13 = this.f59015c;
        this.f59015c = i13 + 1;
        this.f59013a[i13] = b12;
    }

    public final void p(c cVar) throws IOException {
        int size = cVar.size();
        int i12 = this.f59015c;
        int i13 = this.f59014b;
        int i14 = i13 - i12;
        byte[] bArr = this.f59013a;
        if (i14 >= size) {
            cVar.c(bArr, 0, i12, size);
            this.f59015c += size;
            return;
        }
        cVar.c(bArr, 0, i12, i14);
        int i15 = size - i14;
        this.f59015c = i13;
        j();
        if (i15 <= i13) {
            cVar.c(bArr, i14, 0, i15);
            this.f59015c = i15;
            return;
        }
        if (i14 < 0) {
            StringBuilder sb2 = new StringBuilder(30);
            sb2.append("Source offset < 0: ");
            sb2.append(i14);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        if (i15 < 0) {
            StringBuilder sb3 = new StringBuilder(23);
            sb3.append("Length < 0: ");
            sb3.append(i15);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
        int i16 = i14 + i15;
        if (i16 <= cVar.size()) {
            if (i15 > 0) {
                cVar.s(this.f59016d, i14, i15);
            }
        } else {
            StringBuilder sb4 = new StringBuilder(39);
            sb4.append("Source end offset exceeded: ");
            sb4.append(i16);
            throw new IndexOutOfBoundsException(sb4.toString());
        }
    }

    public final void q(byte[] bArr) throws IOException {
        int length = bArr.length;
        int i12 = this.f59015c;
        int i13 = this.f59014b;
        int i14 = i13 - i12;
        byte[] bArr2 = this.f59013a;
        if (i14 >= length) {
            System.arraycopy(bArr, 0, bArr2, i12, length);
            this.f59015c += length;
            return;
        }
        System.arraycopy(bArr, 0, bArr2, i12, i14);
        int i15 = length - i14;
        this.f59015c = i13;
        j();
        if (i15 > i13) {
            this.f59016d.write(bArr, i14, i15);
        } else {
            System.arraycopy(bArr, i14, bArr2, 0, i15);
            this.f59015c = i15;
        }
    }

    public final void r(int i12) throws IOException {
        o(i12 & CommonSearchBar.STROKE_ALPHA_OPAQUE);
        o((i12 >> 8) & CommonSearchBar.STROKE_ALPHA_OPAQUE);
        o((i12 >> 16) & CommonSearchBar.STROKE_ALPHA_OPAQUE);
        o((i12 >> 24) & CommonSearchBar.STROKE_ALPHA_OPAQUE);
    }

    public final void s(long j12) throws IOException {
        o(((int) j12) & CommonSearchBar.STROKE_ALPHA_OPAQUE);
        o(((int) (j12 >> 8)) & CommonSearchBar.STROKE_ALPHA_OPAQUE);
        o(((int) (j12 >> 16)) & CommonSearchBar.STROKE_ALPHA_OPAQUE);
        o(((int) (j12 >> 24)) & CommonSearchBar.STROKE_ALPHA_OPAQUE);
        o(((int) (j12 >> 32)) & CommonSearchBar.STROKE_ALPHA_OPAQUE);
        o(((int) (j12 >> 40)) & CommonSearchBar.STROKE_ALPHA_OPAQUE);
        o(((int) (j12 >> 48)) & CommonSearchBar.STROKE_ALPHA_OPAQUE);
        o(((int) (j12 >> 56)) & CommonSearchBar.STROKE_ALPHA_OPAQUE);
    }

    public final void t(int i12) throws IOException {
        while ((i12 & (-128)) != 0) {
            o((i12 & SecExceptionCode.SEC_ERROR_INIT_PLUGIN_UPDATED_ERROR) | 128);
            i12 >>>= 7;
        }
        o(i12);
    }

    public final void u(long j12) throws IOException {
        while (((-128) & j12) != 0) {
            o((((int) j12) & SecExceptionCode.SEC_ERROR_INIT_PLUGIN_UPDATED_ERROR) | 128);
            j12 >>>= 7;
        }
        o((int) j12);
    }

    public final void v(int i12, int i13) throws IOException {
        t((i12 << 3) | i13);
    }
}
