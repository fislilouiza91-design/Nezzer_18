package androidx.exifinterface.media;

import android.content.res.AssetManager;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.OsConstants;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.ActivityChooserView;
import androidx.core.os.l;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class ExifInterface {
    public static final String[] E;
    public static final int[] F;
    public static final byte[] G;
    public static final d H;
    public static final d[][] I;
    public static final d[] J;
    public static final HashMap<Integer, d>[] K;
    public static final HashMap<String, d>[] L;
    public static final HashSet<String> M;
    public static final HashMap<Integer, Integer> N;
    public static final Charset O;
    public static final byte[] P;
    public static final byte[] Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FileDescriptor f2386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AssetManager.AssetInputStream f2387c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2388d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap<String, c>[] f2389e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashSet f2390f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ByteOrder f2391g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2392h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2393i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2394j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2395k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2396l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final boolean f2371m = Log.isLoggable("ExifInterface", 3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final List<Integer> f2372n = Arrays.asList(1, 6, 3, 8);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final List<Integer> f2373o = Arrays.asList(2, 7, 4, 5);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f2374p = {8, 8, 8};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int[] f2375q = {8};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final byte[] f2376r = {-1, -40, -1};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final byte[] f2377s = {102, 116, 121, 112};

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final byte[] f2378t = {109, 105, 102, 49};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final byte[] f2379u = {104, 101, 105, 99};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final byte[] f2380v = {79, 76, 89, 77, 80, 0};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final byte[] f2381w = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final byte[] f2382x = {-119, 80, 78, 71, 13, 10, 26, 10};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final byte[] f2383y = {101, 88, 73, 102};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final byte[] f2384z = {73, 72, 68, 82};
    public static final byte[] A = {73, 69, 78, 68};
    public static final byte[] B = {82, 73, 70, 70};
    public static final byte[] C = {87, 69, 66, 80};
    public static final byte[] D = {69, 88, 73, 70};

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface ExifStreamType {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface IfdType {
    }

    public class a extends MediaDataSource {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f2397a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ f f2398b;

        public a(f fVar) {
            this.f2398b = fVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
        }

        @Override // android.media.MediaDataSource
        public final long getSize() throws IOException {
            return -1L;
        }

        @Override // android.media.MediaDataSource
        public final int readAt(long j10, byte[] bArr, int i10, int i11) throws IOException {
            if (i11 == 0) {
                return 0;
            }
            if (j10 < 0) {
                return -1;
            }
            try {
                long j11 = this.f2397a;
                if (j11 != j10) {
                    if (j11 >= 0 && j10 >= j11 + ((long) this.f2398b.f2401a.available())) {
                        return -1;
                    }
                    this.f2398b.h(j10);
                    this.f2397a = j10;
                }
                if (i11 > this.f2398b.f2401a.available()) {
                    i11 = this.f2398b.f2401a.available();
                }
                int i12 = this.f2398b.read(bArr, i10, i11);
                if (i12 >= 0) {
                    this.f2397a += (long) i12;
                    return i12;
                }
            } catch (IOException unused) {
            }
            this.f2397a = -1L;
            return -1;
        }
    }

    public static class b extends InputStream implements DataInput {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final ByteOrder f2399e = ByteOrder.LITTLE_ENDIAN;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final ByteOrder f2400f = ByteOrder.BIG_ENDIAN;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final DataInputStream f2401a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ByteOrder f2402b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2403c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f2404d;

        public b(byte[] bArr) throws IOException {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
            this(byteArrayInputStream, 0);
        }

        @Override // java.io.InputStream
        public final int available() throws IOException {
            return this.f2401a.available();
        }

        public final void f(int i10) throws IOException {
            int i11 = 0;
            while (i11 < i10) {
                DataInputStream dataInputStream = this.f2401a;
                int i12 = i10 - i11;
                int iSkip = (int) dataInputStream.skip(i12);
                if (iSkip <= 0) {
                    if (this.f2404d == null) {
                        this.f2404d = new byte[AHEWidgetNode.AHE_WIDGET_NODE_IS_PRE_RENDERED];
                    }
                    iSkip = dataInputStream.read(this.f2404d, 0, Math.min(AHEWidgetNode.AHE_WIDGET_NODE_IS_PRE_RENDERED, i12));
                    if (iSkip == -1) {
                        throw new EOFException(l.c(i10, "Reached EOF while skipping ", " bytes."));
                    }
                }
                i11 += iSkip;
            }
            this.f2403c += i11;
        }

        @Override // java.io.InputStream
        public final void mark(int i10) {
            throw new UnsupportedOperationException("Mark is currently unsupported");
        }

        @Override // java.io.InputStream
        public final int read() throws IOException {
            this.f2403c++;
            return this.f2401a.read();
        }

        @Override // java.io.DataInput
        public final boolean readBoolean() throws IOException {
            this.f2403c++;
            return this.f2401a.readBoolean();
        }

        @Override // java.io.DataInput
        public final byte readByte() throws IOException {
            this.f2403c++;
            int i10 = this.f2401a.read();
            if (i10 >= 0) {
                return (byte) i10;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public final char readChar() throws IOException {
            this.f2403c += 2;
            return this.f2401a.readChar();
        }

        @Override // java.io.DataInput
        public final double readDouble() throws IOException {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public final float readFloat() throws IOException {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public final void readFully(byte[] bArr, int i10, int i11) throws IOException {
            this.f2403c += i11;
            this.f2401a.readFully(bArr, i10, i11);
        }

        @Override // java.io.DataInput
        public final int readInt() throws IOException {
            this.f2403c += 4;
            DataInputStream dataInputStream = this.f2401a;
            int i10 = dataInputStream.read();
            int i11 = dataInputStream.read();
            int i12 = dataInputStream.read();
            int i13 = dataInputStream.read();
            if ((i10 | i11 | i12 | i13) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f2402b;
            if (byteOrder == f2399e) {
                return (i13 << 24) + (i12 << 16) + (i11 << 8) + i10;
            }
            if (byteOrder == f2400f) {
                return (i10 << 24) + (i11 << 16) + (i12 << 8) + i13;
            }
            throw new IOException("Invalid byte order: " + this.f2402b);
        }

        @Override // java.io.DataInput
        public final String readLine() throws IOException {
            return null;
        }

        @Override // java.io.DataInput
        public final long readLong() throws IOException {
            long j10;
            long j11;
            this.f2403c += 8;
            DataInputStream dataInputStream = this.f2401a;
            int i10 = dataInputStream.read();
            int i11 = dataInputStream.read();
            int i12 = dataInputStream.read();
            int i13 = dataInputStream.read();
            int i14 = dataInputStream.read();
            int i15 = dataInputStream.read();
            int i16 = dataInputStream.read();
            int i17 = dataInputStream.read();
            if ((i10 | i11 | i12 | i13 | i14 | i15 | i16 | i17) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f2402b;
            if (byteOrder == f2399e) {
                j10 = (((long) i17) << 56) + (((long) i16) << 48) + (((long) i15) << 40) + (((long) i14) << 32) + (((long) i13) << 24) + (((long) i12) << 16) + (((long) i11) << 8);
                j11 = i10;
            } else {
                if (byteOrder != f2400f) {
                    throw new IOException("Invalid byte order: " + this.f2402b);
                }
                j10 = (((long) i10) << 56) + (((long) i11) << 48) + (((long) i12) << 40) + (((long) i13) << 32) + (((long) i14) << 24) + (((long) i15) << 16) + (((long) i16) << 8);
                j11 = i17;
            }
            return j10 + j11;
        }

        @Override // java.io.DataInput
        public final short readShort() throws IOException {
            this.f2403c += 2;
            DataInputStream dataInputStream = this.f2401a;
            int i10 = dataInputStream.read();
            int i11 = dataInputStream.read();
            if ((i10 | i11) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f2402b;
            if (byteOrder == f2399e) {
                return (short) ((i11 << 8) + i10);
            }
            if (byteOrder == f2400f) {
                return (short) ((i10 << 8) + i11);
            }
            throw new IOException("Invalid byte order: " + this.f2402b);
        }

        @Override // java.io.DataInput
        public final String readUTF() throws IOException {
            this.f2403c += 2;
            return this.f2401a.readUTF();
        }

        @Override // java.io.DataInput
        public final int readUnsignedByte() throws IOException {
            this.f2403c++;
            return this.f2401a.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public final int readUnsignedShort() throws IOException {
            this.f2403c += 2;
            DataInputStream dataInputStream = this.f2401a;
            int i10 = dataInputStream.read();
            int i11 = dataInputStream.read();
            if ((i10 | i11) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f2402b;
            if (byteOrder == f2399e) {
                return (i11 << 8) + i10;
            }
            if (byteOrder == f2400f) {
                return (i10 << 8) + i11;
            }
            throw new IOException("Invalid byte order: " + this.f2402b);
        }

        @Override // java.io.InputStream
        public final void reset() {
            throw new UnsupportedOperationException("Reset is currently unsupported");
        }

        @Override // java.io.DataInput
        public final int skipBytes(int i10) throws IOException {
            throw new UnsupportedOperationException("skipBytes is currently unsupported");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public b(InputStream inputStream) throws IOException {
            this(inputStream, 0);
            ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        }

        public b(InputStream inputStream, int i10) throws IOException {
            ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
            this.f2402b = byteOrder;
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.f2401a = dataInputStream;
            dataInputStream.mark(0);
            this.f2403c = 0;
            this.f2402b = byteOrder;
        }

        @Override // java.io.InputStream
        public final int read(byte[] bArr, int i10, int i11) throws IOException {
            int i12 = this.f2401a.read(bArr, i10, i11);
            this.f2403c += i12;
            return i12;
        }

        @Override // java.io.DataInput
        public final void readFully(byte[] bArr) throws IOException {
            this.f2403c += bArr.length;
            this.f2401a.readFully(bArr);
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f2405a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f2406b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f2407c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f2408d;

        public c(int i10, int i11, byte[] bArr) {
            this(-1L, i10, i11, bArr);
        }

        public static c a(long j10, ByteOrder byteOrder) {
            long[] jArr = {j10};
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ExifInterface.F[4]]);
            byteBufferWrap.order(byteOrder);
            byteBufferWrap.putInt((int) jArr[0]);
            return new c(4, 1, byteBufferWrap.array());
        }

        public static c b(e eVar, ByteOrder byteOrder) {
            e[] eVarArr = {eVar};
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ExifInterface.F[5]]);
            byteBufferWrap.order(byteOrder);
            e eVar2 = eVarArr[0];
            byteBufferWrap.putInt((int) eVar2.f2413a);
            byteBufferWrap.putInt((int) eVar2.f2414b);
            return new c(5, 1, byteBufferWrap.array());
        }

        public static c c(int i10, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ExifInterface.F[3]]);
            byteBufferWrap.order(byteOrder);
            byteBufferWrap.putShort((short) new int[]{i10}[0]);
            return new c(3, 1, byteBufferWrap.array());
        }

        public final double d(ByteOrder byteOrder) throws Throwable {
            Object objG = g(byteOrder);
            if (objG == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            }
            if (objG instanceof String) {
                return Double.parseDouble((String) objG);
            }
            if (objG instanceof long[]) {
                long[] jArr = (long[]) objG;
                if (jArr.length == 1) {
                    return jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objG instanceof int[]) {
                int[] iArr = (int[]) objG;
                if (iArr.length == 1) {
                    return iArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objG instanceof double[]) {
                double[] dArr = (double[]) objG;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objG instanceof e[])) {
                throw new NumberFormatException("Couldn't find a double value");
            }
            e[] eVarArr = (e[]) objG;
            if (eVarArr.length != 1) {
                throw new NumberFormatException("There are more than one component");
            }
            e eVar = eVarArr[0];
            return eVar.f2413a / eVar.f2414b;
        }

        public final int e(ByteOrder byteOrder) throws Throwable {
            Object objG = g(byteOrder);
            if (objG == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            }
            if (objG instanceof String) {
                return Integer.parseInt((String) objG);
            }
            if (objG instanceof long[]) {
                long[] jArr = (long[]) objG;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objG instanceof int[])) {
                throw new NumberFormatException("Couldn't find a integer value");
            }
            int[] iArr = (int[]) objG;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }

        public final String f(ByteOrder byteOrder) throws Throwable {
            Object objG = g(byteOrder);
            if (objG == null) {
                return null;
            }
            if (objG instanceof String) {
                return (String) objG;
            }
            StringBuilder sb2 = new StringBuilder();
            int i10 = 0;
            if (objG instanceof long[]) {
                long[] jArr = (long[]) objG;
                while (i10 < jArr.length) {
                    sb2.append(jArr[i10]);
                    i10++;
                    if (i10 != jArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (objG instanceof int[]) {
                int[] iArr = (int[]) objG;
                while (i10 < iArr.length) {
                    sb2.append(iArr[i10]);
                    i10++;
                    if (i10 != iArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (objG instanceof double[]) {
                double[] dArr = (double[]) objG;
                while (i10 < dArr.length) {
                    sb2.append(dArr[i10]);
                    i10++;
                    if (i10 != dArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (!(objG instanceof e[])) {
                return null;
            }
            e[] eVarArr = (e[]) objG;
            while (i10 < eVarArr.length) {
                sb2.append(eVarArr[i10].f2413a);
                sb2.append('/');
                sb2.append(eVarArr[i10].f2414b);
                i10++;
                if (i10 != eVarArr.length) {
                    sb2.append(",");
                }
            }
            return sb2.toString();
        }

        /* JADX WARN: Type inference failed for: r13v17, types: [int[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r13v18, types: [java.io.Serializable, long[]] */
        /* JADX WARN: Type inference failed for: r13v19, types: [androidx.exifinterface.media.ExifInterface$e[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r13v20, types: [int[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r13v21, types: [int[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r13v22, types: [androidx.exifinterface.media.ExifInterface$e[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r13v23, types: [double[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r13v24, types: [double[], java.io.Serializable] */
        public final Serializable g(ByteOrder byteOrder) throws Throwable {
            b bVar;
            byte b10;
            int length = 0;
            byte[] bArr = this.f2408d;
            b bVar2 = null;
            try {
                try {
                    bVar = new b(bArr);
                    try {
                        bVar.f2402b = byteOrder;
                        int i10 = this.f2405a;
                        int i11 = this.f2406b;
                        switch (i10) {
                            case 1:
                            case 6:
                                if (bArr.length != 1 || (b10 = bArr[0]) < 0 || b10 > 1) {
                                    String str = new String(bArr, ExifInterface.O);
                                    try {
                                        bVar.close();
                                        break;
                                    } catch (IOException unused) {
                                    }
                                    return str;
                                }
                                String str2 = new String(new char[]{(char) (b10 + 48)});
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException unused2) {
                                }
                                return str2;
                            case 2:
                            case 7:
                                if (i11 >= ExifInterface.G.length) {
                                    int i12 = 0;
                                    while (true) {
                                        byte[] bArr2 = ExifInterface.G;
                                        if (i12 >= bArr2.length) {
                                            length = bArr2.length;
                                        } else if (bArr[i12] == bArr2[i12]) {
                                            i12++;
                                        }
                                    }
                                }
                                StringBuilder sb2 = new StringBuilder();
                                try {
                                    while (length < i11) {
                                        byte b11 = bArr[length];
                                        if (b11 == 0) {
                                            String string = sb2.toString();
                                            bVar.close();
                                            return string;
                                        }
                                        if (b11 >= 32) {
                                            sb2.append((char) b11);
                                        } else {
                                            sb2.append('?');
                                        }
                                        length++;
                                    }
                                    bVar.close();
                                    break;
                                } catch (IOException unused3) {
                                }
                                String string2 = sb2.toString();
                                return string2;
                            case 3:
                                ?? r13 = new int[i11];
                                while (length < i11) {
                                    r13[length] = bVar.readUnsignedShort();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException unused4) {
                                }
                                return r13;
                            case 4:
                                ?? r14 = new long[i11];
                                while (length < i11) {
                                    r14[length] = ((long) bVar.readInt()) & 4294967295L;
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException unused5) {
                                }
                                return r14;
                            case 5:
                                ?? r15 = new e[i11];
                                while (length < i11) {
                                    r15[length] = new e(((long) bVar.readInt()) & 4294967295L, ((long) bVar.readInt()) & 4294967295L);
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException unused6) {
                                }
                                return r15;
                            case 8:
                                ?? r16 = new int[i11];
                                while (length < i11) {
                                    r16[length] = bVar.readShort();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException unused7) {
                                }
                                return r16;
                            case 9:
                                ?? r17 = new int[i11];
                                while (length < i11) {
                                    r17[length] = bVar.readInt();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException unused8) {
                                }
                                return r17;
                            case 10:
                                ?? r18 = new e[i11];
                                while (length < i11) {
                                    r18[length] = new e(bVar.readInt(), bVar.readInt());
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException unused9) {
                                }
                                return r18;
                            case 11:
                                ?? r19 = new double[i11];
                                while (length < i11) {
                                    r19[length] = bVar.readFloat();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException unused10) {
                                }
                                return r19;
                            case 12:
                                ?? r110 = new double[i11];
                                while (length < i11) {
                                    r110[length] = bVar.readDouble();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException unused11) {
                                }
                                return r110;
                            default:
                                bVar.close();
                                return null;
                        }
                    } catch (IOException unused12) {
                        if (bVar != null) {
                            bVar.close();
                        }
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        bVar2 = bVar;
                        if (bVar2 != null) {
                            try {
                                bVar2.close();
                            } catch (IOException unused13) {
                            }
                        }
                        throw th;
                    }
                } catch (IOException unused14) {
                    return null;
                }
            } catch (IOException unused15) {
                bVar = null;
            } catch (Throwable th3) {
                th = th3;
            }
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("(");
            sb2.append(ExifInterface.E[this.f2405a]);
            sb2.append(", data length:");
            return com.alibaba.fastjson.serializer.b.c(this.f2408d.length, ")", sb2);
        }

        public c(long j10, int i10, int i11, byte[] bArr) {
            this.f2405a = i10;
            this.f2406b = i11;
            this.f2407c = j10;
            this.f2408d = bArr;
        }
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f2413a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f2414b;

        public e(long j10, long j11) {
            if (j11 == 0) {
                this.f2413a = 0L;
                this.f2414b = 1L;
            } else {
                this.f2413a = j10;
                this.f2414b = j11;
            }
        }

        public final String toString() {
            return this.f2413a + "/" + this.f2414b;
        }
    }

    static {
        "VP8X".getBytes(Charset.defaultCharset());
        "VP8L".getBytes(Charset.defaultCharset());
        "VP8 ".getBytes(Charset.defaultCharset());
        "ANIM".getBytes(Charset.defaultCharset());
        "ANMF".getBytes(Charset.defaultCharset());
        E = new String[]{CodeInputView.EMPTY_TEXT, "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        F = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        G = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        d[] dVarArr = {new d("NewSubfileType", 254, 4), new d("SubfileType", 255, 4), new d("ImageWidth", 256, 3, 4), new d("ImageLength", 257, 3, 4), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d("StripOffsets", 273, 3, 4), new d("Orientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d("RowsPerStrip", 278, 3, 4), new d("StripByteCounts", 279, 3, 4), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", 301, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("SensorTopBorder", 4, 4), new d("SensorLeftBorder", 5, 4), new d("SensorBottomBorder", 6, 4), new d("SensorRightBorder", 7, 4), new d("ISO", 23, 3), new d("JpgFromRaw", 46, 7), new d("Xmp", 700, 1)};
        d[] dVarArr2 = {new d("ExposureTime", 33434, 5), new d("FNumber", 33437, 5), new d("ExposureProgram", 34850, 3), new d("SpectralSensitivity", 34852, 2), new d("PhotographicSensitivity", 34855, 3), new d("OECF", 34856, 7), new d("SensitivityType", 34864, 3), new d("StandardOutputSensitivity", 34865, 4), new d("RecommendedExposureIndex", 34866, 4), new d("ISOSpeed", 34867, 4), new d("ISOSpeedLatitudeyyy", 34868, 4), new d("ISOSpeedLatitudezzz", 34869, 4), new d("ExifVersion", 36864, 2), new d("DateTimeOriginal", 36867, 2), new d("DateTimeDigitized", 36868, 2), new d("OffsetTime", 36880, 2), new d("OffsetTimeOriginal", 36881, 2), new d("OffsetTimeDigitized", 36882, 2), new d("ComponentsConfiguration", 37121, 7), new d("CompressedBitsPerPixel", 37122, 5), new d("ShutterSpeedValue", 37377, 10), new d("ApertureValue", 37378, 5), new d("BrightnessValue", 37379, 10), new d("ExposureBiasValue", 37380, 10), new d("MaxApertureValue", 37381, 5), new d("SubjectDistance", 37382, 5), new d("MeteringMode", 37383, 3), new d("LightSource", 37384, 3), new d("Flash", 37385, 3), new d("FocalLength", 37386, 5), new d("SubjectArea", 37396, 3), new d("MakerNote", 37500, 7), new d("UserComment", 37510, 7), new d("SubSecTime", 37520, 2), new d("SubSecTimeOriginal", 37521, 2), new d("SubSecTimeDigitized", 37522, 2), new d("FlashpixVersion", 40960, 7), new d("ColorSpace", 40961, 3), new d("PixelXDimension", 40962, 3, 4), new d("PixelYDimension", 40963, 3, 4), new d("RelatedSoundFile", 40964, 2), new d("InteroperabilityIFDPointer", 40965, 4), new d("FlashEnergy", 41483, 5), new d("SpatialFrequencyResponse", 41484, 7), new d("FocalPlaneXResolution", 41486, 5), new d("FocalPlaneYResolution", 41487, 5), new d("FocalPlaneResolutionUnit", 41488, 3), new d("SubjectLocation", 41492, 3), new d("ExposureIndex", 41493, 5), new d("SensingMethod", 41495, 3), new d("FileSource", 41728, 7), new d("SceneType", 41729, 7), new d("CFAPattern", 41730, 7), new d("CustomRendered", 41985, 3), new d("ExposureMode", 41986, 3), new d("WhiteBalance", 41987, 3), new d("DigitalZoomRatio", 41988, 5), new d("FocalLengthIn35mmFilm", 41989, 3), new d("SceneCaptureType", 41990, 3), new d("GainControl", 41991, 3), new d("Contrast", 41992, 3), new d("Saturation", 41993, 3), new d("Sharpness", 41994, 3), new d("DeviceSettingDescription", 41995, 7), new d("SubjectDistanceRange", 41996, 3), new d("ImageUniqueID", 42016, 2), new d("CameraOwnerName", 42032, 2), new d("BodySerialNumber", 42033, 2), new d("LensSpecification", 42034, 5), new d("LensMake", 42035, 2), new d("LensModel", 42036, 2), new d("Gamma", 42240, 5), new d("DNGVersion", 50706, 1), new d("DefaultCropSize", 50720, 3, 4)};
        d[] dVarArr3 = {new d("GPSVersionID", 0, 1), new d("GPSLatitudeRef", 1, 2), new d("GPSLatitude", 2, 5, 10), new d("GPSLongitudeRef", 3, 2), new d("GPSLongitude", 4, 5, 10), new d("GPSAltitudeRef", 5, 1), new d("GPSAltitude", 6, 5), new d("GPSTimeStamp", 7, 5), new d("GPSSatellites", 8, 2), new d("GPSStatus", 9, 2), new d("GPSMeasureMode", 10, 2), new d("GPSDOP", 11, 5), new d("GPSSpeedRef", 12, 2), new d("GPSSpeed", 13, 5), new d("GPSTrackRef", 14, 2), new d("GPSTrack", 15, 5), new d("GPSImgDirectionRef", 16, 2), new d("GPSImgDirection", 17, 5), new d("GPSMapDatum", 18, 2), new d("GPSDestLatitudeRef", 19, 2), new d("GPSDestLatitude", 20, 5), new d("GPSDestLongitudeRef", 21, 2), new d("GPSDestLongitude", 22, 5), new d("GPSDestBearingRef", 23, 2), new d("GPSDestBearing", 24, 5), new d("GPSDestDistanceRef", 25, 2), new d("GPSDestDistance", 26, 5), new d("GPSProcessingMethod", 27, 7), new d("GPSAreaInformation", 28, 7), new d("GPSDateStamp", 29, 2), new d("GPSDifferential", 30, 3), new d("GPSHPositioningError", 31, 5)};
        d[] dVarArr4 = {new d("InteroperabilityIndex", 1, 2)};
        d[] dVarArr5 = {new d("NewSubfileType", 254, 4), new d("SubfileType", 255, 4), new d("ThumbnailImageWidth", 256, 3, 4), new d("ThumbnailImageLength", 257, 3, 4), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d("StripOffsets", 273, 3, 4), new d("ThumbnailOrientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d("RowsPerStrip", 278, 3, 4), new d("StripByteCounts", 279, 3, 4), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", 301, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("DNGVersion", 50706, 1), new d("DefaultCropSize", 50720, 3, 4)};
        H = new d("StripOffsets", 273, 3);
        I = new d[][]{dVarArr, dVarArr2, dVarArr3, dVarArr4, dVarArr5, dVarArr, new d[]{new d("ThumbnailImage", 256, 7), new d("CameraSettingsIFDPointer", 8224, 4), new d("ImageProcessingIFDPointer", 8256, 4)}, new d[]{new d("PreviewImageStart", 257, 4), new d("PreviewImageLength", 258, 4)}, new d[]{new d("AspectFrame", 4371, 3)}, new d[]{new d("ColorSpace", 55, 3)}};
        J = new d[]{new d("SubIFDPointer", 330, 4), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("InteroperabilityIFDPointer", 40965, 4), new d("CameraSettingsIFDPointer", 8224, 1), new d("ImageProcessingIFDPointer", 8256, 1)};
        K = new HashMap[10];
        L = new HashMap[10];
        M = new HashSet<>(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        N = new HashMap<>();
        Charset charsetForName = Charset.forName("US-ASCII");
        O = charsetForName;
        P = "Exif\u0000\u0000".getBytes(charsetForName);
        Q = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        int i10 = 0;
        while (true) {
            d[][] dVarArr6 = I;
            if (i10 >= dVarArr6.length) {
                HashMap<Integer, Integer> map = N;
                d[] dVarArr7 = J;
                map.put(Integer.valueOf(dVarArr7[0].f2409a), 5);
                map.put(Integer.valueOf(dVarArr7[1].f2409a), 1);
                map.put(Integer.valueOf(dVarArr7[2].f2409a), 2);
                map.put(Integer.valueOf(dVarArr7[3].f2409a), 3);
                map.put(Integer.valueOf(dVarArr7[4].f2409a), 7);
                map.put(Integer.valueOf(dVarArr7[5].f2409a), 8);
                Pattern.compile(".*[1-9].*");
                Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            K[i10] = new HashMap<>();
            L[i10] = new HashMap<>();
            for (d dVar : dVarArr6[i10]) {
                K[i10].put(Integer.valueOf(dVar.f2409a), dVar);
                L[i10].put(dVar.f2410b, dVar);
            }
            i10++;
        }
    }

    public ExifInterface(@NonNull InputStream inputStream) throws Throwable {
        d[][] dVarArr = I;
        this.f2389e = new HashMap[dVarArr.length];
        this.f2390f = new HashSet(dVarArr.length);
        this.f2391g = ByteOrder.BIG_ENDIAN;
        this.f2385a = null;
        if (inputStream instanceof AssetManager.AssetInputStream) {
            this.f2387c = (AssetManager.AssetInputStream) inputStream;
            this.f2386b = null;
        } else if (inputStream instanceof FileInputStream) {
            FileInputStream fileInputStream = (FileInputStream) inputStream;
            try {
                androidx.exifinterface.media.a.C0022a.c(fileInputStream.getFD(), 0L, OsConstants.SEEK_CUR);
                this.f2387c = null;
                this.f2386b = fileInputStream.getFD();
            } catch (Exception unused) {
                this.f2387c = null;
                this.f2386b = null;
            }
        } else {
            this.f2387c = null;
            this.f2386b = null;
        }
        boolean z10 = f2371m;
        for (int i10 = 0; i10 < I.length; i10++) {
            try {
                this.f2389e[i10] = new HashMap<>();
            } catch (IOException | UnsupportedOperationException unused2) {
                a();
                if (!z10) {
                    return;
                }
            } catch (Throwable th2) {
                a();
                if (z10) {
                    p();
                }
                throw th2;
            }
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
        int iF = f(bufferedInputStream);
        this.f2388d = iF;
        if (iF == 4 || iF == 9 || iF == 13 || iF == 14) {
            b bVar = new b(bufferedInputStream);
            int i11 = this.f2388d;
            if (i11 == 4) {
                e(bVar, 0, 0);
            } else if (i11 == 13) {
                h(bVar);
            } else if (i11 == 9) {
                i(bVar);
            } else if (i11 == 14) {
                l(bVar);
            }
        } else {
            f fVar = new f(bufferedInputStream);
            int i12 = this.f2388d;
            if (i12 == 12) {
                d(fVar);
            } else if (i12 == 7) {
                g(fVar);
            } else if (i12 == 10) {
                k(fVar);
            } else {
                j(fVar);
            }
            fVar.h(this.f2393i);
            u(fVar);
        }
        a();
        if (!z10) {
            return;
        }
        p();
    }

    public static ByteOrder q(b bVar) throws IOException {
        short s10 = bVar.readShort();
        if (s10 == 18761) {
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s10 == 19789) {
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s10));
    }

    public final void a() {
        String strB = b("DateTimeOriginal");
        HashMap<String, c>[] mapArr = this.f2389e;
        if (strB != null && b("DateTime") == null) {
            HashMap<String, c> map = mapArr[0];
            byte[] bytes = strB.concat("\u0000").getBytes(O);
            map.put("DateTime", new c(2, bytes.length, bytes));
        }
        if (b("ImageWidth") == null) {
            mapArr[0].put("ImageWidth", c.a(0L, this.f2391g));
        }
        if (b("ImageLength") == null) {
            mapArr[0].put("ImageLength", c.a(0L, this.f2391g));
        }
        if (b("Orientation") == null) {
            mapArr[0].put("Orientation", c.a(0L, this.f2391g));
        }
        if (b("LightSource") == null) {
            mapArr[1].put("LightSource", c.a(0L, this.f2391g));
        }
    }

    @Nullable
    public final String b(@NonNull String str) {
        c cVarC = c(str);
        if (cVarC != null) {
            if (!M.contains(str)) {
                return cVarC.f(this.f2391g);
            }
            if (str.equals("GPSTimeStamp")) {
                int i10 = cVarC.f2405a;
                if (i10 == 5 || i10 == 10) {
                    e[] eVarArr = (e[]) cVarC.g(this.f2391g);
                    if (eVarArr == null || eVarArr.length != 3) {
                        Arrays.toString(eVarArr);
                        return null;
                    }
                    e eVar = eVarArr[0];
                    Integer numValueOf = Integer.valueOf((int) (eVar.f2413a / eVar.f2414b));
                    e eVar2 = eVarArr[1];
                    Integer numValueOf2 = Integer.valueOf((int) (eVar2.f2413a / eVar2.f2414b));
                    e eVar3 = eVarArr[2];
                    return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (eVar3.f2413a / eVar3.f2414b)));
                }
            } else {
                try {
                    return Double.toString(cVarC.d(this.f2391g));
                } catch (NumberFormatException unused) {
                }
            }
        }
        return null;
    }

    @Nullable
    public final c c(@NonNull String str) {
        if ("ISOSpeedRatings".equals(str)) {
            str = "PhotographicSensitivity";
        }
        for (int i10 = 0; i10 < I.length; i10++) {
            c cVar = this.f2389e[i10].get(str);
            if (cVar != null) {
                return cVar;
            }
        }
        return null;
    }

    public final void d(f fVar) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i10;
        if (Build.VERSION.SDK_INT < 28) {
            throw new UnsupportedOperationException("Reading EXIF from HEIF files is supported from SDK 28 and above");
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                androidx.exifinterface.media.a.b.a(mediaMetadataRetriever, new a(fVar));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                HashMap<String, c>[] mapArr = this.f2389e;
                if (strExtractMetadata != null) {
                    mapArr[0].put("ImageWidth", c.c(Integer.parseInt(strExtractMetadata), this.f2391g));
                }
                if (strExtractMetadata2 != null) {
                    mapArr[0].put("ImageLength", c.c(Integer.parseInt(strExtractMetadata2), this.f2391g));
                }
                if (strExtractMetadata3 != null) {
                    int i11 = Integer.parseInt(strExtractMetadata3);
                    if (i11 == 90) {
                        i10 = 6;
                    } else if (i11 != 180) {
                        i10 = i11 != 270 ? 1 : 8;
                    } else {
                        i10 = 3;
                    }
                    mapArr[0].put("Orientation", c.c(i10, this.f2391g));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i12 = Integer.parseInt(strExtractMetadata4);
                    int i13 = Integer.parseInt(strExtractMetadata5);
                    if (i13 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    fVar.h(i12);
                    byte[] bArr = new byte[6];
                    if (fVar.read(bArr) != 6) {
                        throw new IOException("Can't read identifier");
                    }
                    int i14 = i12 + 6;
                    int i15 = i13 - 6;
                    if (!Arrays.equals(bArr, P)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i15];
                    if (fVar.read(bArr2) != i15) {
                        throw new IOException("Can't read exif");
                    }
                    this.f2393i = i14;
                    r(0, bArr2);
                }
                mediaMetadataRetriever.release();
            } catch (RuntimeException unused) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
            }
        } catch (Throwable th2) {
            mediaMetadataRetriever.release();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0153 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x0148 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x006b A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:36:0x0072  */
    /* JADX WARN: Code duplicated, block: B:37:0x0075  */
    /* JADX WARN: Code duplicated, block: B:40:0x0089  */
    /* JADX WARN: Code duplicated, block: B:41:0x008c  */
    /* JADX WARN: Code duplicated, block: B:71:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:74:0x0105 A[LOOP:2: B:69:0x00fb->B:74:0x0105, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x0117  */
    /* JADX WARN: Code duplicated, block: B:82:0x014c A[LOOP:0: B:10:0x0024->B:82:0x014c, LOOP_END] */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1092)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public final void e(androidx.exifinterface.media.ExifInterface.b r23, int r24, int r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.e(androidx.exifinterface.media.ExifInterface$b, int, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:104:0x012e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:106:0x0131  */
    /* JADX WARN: Code duplicated, block: B:109:0x0137  */
    /* JADX WARN: Code duplicated, block: B:112:0x013f A[LOOP:2: B:107:0x0132->B:112:0x013f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:115:0x0145 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:117:0x0148  */
    /* JADX WARN: Code duplicated, block: B:120:0x014e  */
    /* JADX WARN: Code duplicated, block: B:123:0x0156 A[LOOP:3: B:118:0x0149->B:123:0x0156, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:127:0x015f  */
    /* JADX WARN: Code duplicated, block: B:130:0x0169 A[LOOP:4: B:125:0x015a->B:130:0x0169, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:133:0x016f A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:148:0x00f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:0x0142 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x013d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x0159 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:0x0154 A[EDGE_INSN: B:158:0x0154->B:122:0x0154 BREAK  A[LOOP:3: B:118:0x0149->B:123:0x0156], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x0154 A[EDGE_INSN: B:159:0x0154->B:122:0x0154 BREAK  A[LOOP:3: B:118:0x0149->B:123:0x0156], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x016c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x010d  */
    /* JADX WARN: Code duplicated, block: B:89:0x010f  */
    public final int f(BufferedInputStream bufferedInputStream) throws Throwable {
        b bVar;
        b bVar2;
        b bVar3;
        b bVar4;
        boolean z10;
        b bVar5;
        b bVar6;
        boolean z11;
        int i10;
        byte[] bArr;
        boolean z12;
        int i11;
        byte[] bArr2;
        int i12;
        byte[] bArr3;
        boolean z13;
        b bVar7;
        short s10;
        long j10;
        bufferedInputStream.mark(5000);
        byte[] bArr4 = new byte[5000];
        bufferedInputStream.read(bArr4);
        bufferedInputStream.reset();
        int i13 = 0;
        while (true) {
            byte[] bArr5 = f2376r;
            if (i13 >= bArr5.length) {
                return 4;
            }
            if (bArr4[i13] != bArr5[i13]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                for (int i14 = 0; i14 < bytes.length; i14++) {
                    if (bArr4[i14] != bytes[i14]) {
                        try {
                            bVar2 = new b(bArr4);
                            try {
                                try {
                                    try {
                                        long j11 = bVar2.readInt();
                                        byte[] bArr6 = new byte[4];
                                        bVar2.read(bArr6);
                                        if (Arrays.equals(bArr6, f2377s)) {
                                            if (j11 == 1) {
                                                j11 = bVar2.readLong();
                                                j10 = 16;
                                                if (j11 < 16) {
                                                }
                                            } else {
                                                j10 = 8;
                                            }
                                            long j12 = 5000;
                                            if (j11 > j12) {
                                                j11 = j12;
                                            }
                                            long j13 = j11 - j10;
                                            if (j13 >= 8) {
                                                byte[] bArr7 = new byte[4];
                                                boolean z14 = false;
                                                boolean z15 = false;
                                                for (long j14 = 0; j14 < j13 / 4 && bVar2.read(bArr7) == 4; j14++) {
                                                    if (j14 != 1) {
                                                        if (Arrays.equals(bArr7, f2378t)) {
                                                            z14 = true;
                                                        } else if (Arrays.equals(bArr7, f2379u)) {
                                                            z15 = true;
                                                        }
                                                        if (z14 && z15) {
                                                            bVar2.close();
                                                            return 12;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } catch (Exception unused) {
                                        if (bVar2 != null) {
                                        }
                                        bVar4 = new b(bArr4);
                                        ByteOrder byteOrderQ = q(bVar4);
                                        this.f2391g = byteOrderQ;
                                        bVar4.f2402b = byteOrderQ;
                                        s10 = bVar4.readShort();
                                        if (s10 != 20306) {
                                            z10 = true;
                                        } else {
                                            z10 = true;
                                        }
                                        bVar4.close();
                                        if (z10) {
                                            return 7;
                                        }
                                        try {
                                            bVar7 = new b(bArr4);
                                            try {
                                                ByteOrder byteOrderQ2 = q(bVar7);
                                                this.f2391g = byteOrderQ2;
                                                bVar7.f2402b = byteOrderQ2;
                                                if (bVar7.readShort() == 85) {
                                                    z11 = true;
                                                } else {
                                                    z11 = false;
                                                }
                                                bVar7.close();
                                            } catch (Exception unused2) {
                                                bVar6 = bVar7;
                                                if (bVar6 != null) {
                                                    bVar6.close();
                                                }
                                                z11 = false;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                bVar5 = bVar7;
                                                if (bVar5 != null) {
                                                    bVar5.close();
                                                }
                                                throw th;
                                            }
                                        } catch (Exception unused3) {
                                            bVar6 = null;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            bVar5 = null;
                                        }
                                        if (z11) {
                                            return 10;
                                        }
                                        i10 = 0;
                                        while (true) {
                                            bArr = f2382x;
                                            if (i10 < bArr.length) {
                                                z12 = true;
                                                break;
                                            }
                                            if (bArr4[i10] != bArr[i10]) {
                                                z12 = false;
                                                break;
                                            }
                                            i10++;
                                        }
                                        if (z12) {
                                            return 13;
                                        }
                                        i11 = 0;
                                        while (true) {
                                            bArr2 = B;
                                            if (i11 < bArr2.length) {
                                                i12 = 0;
                                                while (true) {
                                                    bArr3 = C;
                                                    if (i12 < bArr3.length) {
                                                        z13 = true;
                                                    } else {
                                                        if (bArr4[bArr2.length + i12 + 4] != bArr3[i12]) {
                                                            break;
                                                        }
                                                        i12++;
                                                    }
                                                    if (z13) {
                                                        return 14;
                                                    }
                                                    return 0;
                                                }
                                            }
                                            if (bArr4[i11] != bArr2[i11]) {
                                                break;
                                            }
                                            i11++;
                                        }
                                        z13 = false;
                                        if (z13) {
                                            return 14;
                                        }
                                        return 0;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        bVar = bVar2;
                                        if (bVar != null) {
                                            bVar.close();
                                        }
                                        throw th;
                                    }
                                    ByteOrder byteOrderQ3 = q(bVar4);
                                    this.f2391g = byteOrderQ3;
                                    bVar4.f2402b = byteOrderQ3;
                                    s10 = bVar4.readShort();
                                    if (s10 != 20306 || s10 == 21330) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    bVar4.close();
                                } catch (Exception unused4) {
                                    if (bVar4 != null) {
                                        bVar4.close();
                                    }
                                    z10 = false;
                                } catch (Throwable th5) {
                                    th = th5;
                                    bVar3 = bVar4;
                                    if (bVar3 != null) {
                                        bVar3.close();
                                    }
                                    throw th;
                                }
                                bVar4 = new b(bArr4);
                            } catch (Exception unused5) {
                                bVar4 = null;
                            } catch (Throwable th6) {
                                th = th6;
                                bVar3 = null;
                            }
                        } catch (Exception unused6) {
                            bVar2 = null;
                        } catch (Throwable th7) {
                            th = th7;
                            bVar = null;
                        }
                        bVar2.close();
                        if (z10) {
                            return 7;
                        }
                        bVar7 = new b(bArr4);
                        ByteOrder byteOrderQ4 = q(bVar7);
                        this.f2391g = byteOrderQ4;
                        bVar7.f2402b = byteOrderQ4;
                        if (bVar7.readShort() == 85) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        bVar7.close();
                        if (z11) {
                            return 10;
                        }
                        i10 = 0;
                        while (true) {
                            bArr = f2382x;
                            if (i10 < bArr.length) {
                                z12 = true;
                                break;
                            }
                            if (bArr4[i10] != bArr[i10]) {
                                z12 = false;
                                break;
                            }
                            i10++;
                        }
                        if (z12) {
                            return 13;
                        }
                        i11 = 0;
                        while (true) {
                            bArr2 = B;
                            if (i11 < bArr2.length) {
                                i12 = 0;
                                while (true) {
                                    bArr3 = C;
                                    if (i12 < bArr3.length) {
                                        z13 = true;
                                    } else {
                                        if (bArr4[bArr2.length + i12 + 4] != bArr3[i12]) {
                                            break;
                                            break;
                                        }
                                        i12++;
                                    }
                                    if (z13) {
                                        return 14;
                                    }
                                    return 0;
                                }
                            }
                            if (bArr4[i11] != bArr2[i11]) {
                                break;
                                break;
                            }
                            i11++;
                        }
                        z13 = false;
                        if (z13) {
                            return 14;
                        }
                        return 0;
                    }
                }
                return 9;
            }
            i13++;
        }
    }

    public final void g(f fVar) throws Throwable {
        int i10;
        int i11;
        j(fVar);
        HashMap<String, c>[] mapArr = this.f2389e;
        c cVar = mapArr[1].get("MakerNote");
        if (cVar != null) {
            f fVar2 = new f(cVar.f2408d);
            fVar2.f2402b = this.f2391g;
            byte[] bArr = f2380v;
            byte[] bArr2 = new byte[bArr.length];
            fVar2.readFully(bArr2);
            fVar2.h(0L);
            byte[] bArr3 = f2381w;
            byte[] bArr4 = new byte[bArr3.length];
            fVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                fVar2.h(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                fVar2.h(12L);
            }
            s(fVar2, 6);
            c cVar2 = mapArr[7].get("PreviewImageStart");
            c cVar3 = mapArr[7].get("PreviewImageLength");
            if (cVar2 != null && cVar3 != null) {
                mapArr[5].put("JPEGInterchangeFormat", cVar2);
                mapArr[5].put("JPEGInterchangeFormatLength", cVar3);
            }
            c cVar4 = mapArr[8].get("AspectFrame");
            if (cVar4 != null) {
                int[] iArr = (int[]) cVar4.g(this.f2391g);
                if (iArr == null || iArr.length != 4) {
                    Arrays.toString(iArr);
                    return;
                }
                int i12 = iArr[2];
                int i13 = iArr[0];
                if (i12 <= i13 || (i10 = iArr[3]) <= (i11 = iArr[1])) {
                    return;
                }
                int i14 = (i12 - i13) + 1;
                int i15 = (i10 - i11) + 1;
                if (i14 < i15) {
                    int i16 = i14 + i15;
                    i15 = i16 - i15;
                    i14 = i16 - i15;
                }
                c cVarC = c.c(i14, this.f2391g);
                c cVarC2 = c.c(i15, this.f2391g);
                mapArr[0].put("ImageWidth", cVarC);
                mapArr[0].put("ImageLength", cVarC2);
            }
        }
    }

    public final void h(b bVar) throws Throwable {
        if (f2371m) {
            Objects.toString(bVar);
        }
        bVar.f2402b = ByteOrder.BIG_ENDIAN;
        byte[] bArr = f2382x;
        bVar.f(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int i10 = bVar.readInt();
                byte[] bArr2 = new byte[4];
                if (bVar.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing PNG chunktype");
                }
                int i11 = length + 8;
                if (i11 == 16 && !Arrays.equals(bArr2, f2384z)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, A)) {
                    return;
                }
                if (Arrays.equals(bArr2, f2383y)) {
                    byte[] bArr3 = new byte[i10];
                    if (bVar.read(bArr3) != i10) {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + androidx.exifinterface.media.a.a(bArr2));
                    }
                    int i12 = bVar.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == i12) {
                        this.f2393i = i11;
                        r(0, bArr3);
                        x();
                        u(new b(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i12 + ", calculated CRC value: " + crc32.getValue());
                }
                int i13 = i10 + 4;
                bVar.f(i13);
                length = i11 + i13;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    public final void i(b bVar) throws Throwable {
        if (f2371m) {
            Objects.toString(bVar);
        }
        bVar.f(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        bVar.read(bArr);
        bVar.read(bArr2);
        bVar.read(bArr3);
        int i10 = ByteBuffer.wrap(bArr).getInt();
        int i11 = ByteBuffer.wrap(bArr2).getInt();
        int i12 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i11];
        bVar.f(i10 - bVar.f2403c);
        bVar.read(bArr4);
        e(new b(bArr4), i10, 5);
        bVar.f(i12 - bVar.f2403c);
        bVar.f2402b = ByteOrder.BIG_ENDIAN;
        int i13 = bVar.readInt();
        for (int i14 = 0; i14 < i13; i14++) {
            int unsignedShort = bVar.readUnsignedShort();
            int unsignedShort2 = bVar.readUnsignedShort();
            if (unsignedShort == H.f2409a) {
                short s10 = bVar.readShort();
                short s11 = bVar.readShort();
                c cVarC = c.c(s10, this.f2391g);
                c cVarC2 = c.c(s11, this.f2391g);
                HashMap<String, c>[] mapArr = this.f2389e;
                mapArr[0].put("ImageLength", cVarC);
                mapArr[0].put("ImageWidth", cVarC2);
                return;
            }
            bVar.f(unsignedShort2);
        }
    }

    public final void j(f fVar) throws Throwable {
        o(fVar);
        s(fVar, 0);
        w(fVar, 0);
        w(fVar, 5);
        w(fVar, 4);
        x();
        if (this.f2388d == 8) {
            HashMap<String, c>[] mapArr = this.f2389e;
            c cVar = mapArr[1].get("MakerNote");
            if (cVar != null) {
                f fVar2 = new f(cVar.f2408d);
                fVar2.f2402b = this.f2391g;
                fVar2.f(6);
                s(fVar2, 9);
                c cVar2 = mapArr[9].get("ColorSpace");
                if (cVar2 != null) {
                    mapArr[1].put("ColorSpace", cVar2);
                }
            }
        }
    }

    public final void k(f fVar) throws Throwable {
        if (f2371m) {
            Objects.toString(fVar);
        }
        j(fVar);
        HashMap<String, c>[] mapArr = this.f2389e;
        c cVar = mapArr[0].get("JpgFromRaw");
        if (cVar != null) {
            e(new b(cVar.f2408d), (int) cVar.f2407c, 5);
        }
        c cVar2 = mapArr[0].get("ISO");
        c cVar3 = mapArr[1].get("PhotographicSensitivity");
        if (cVar2 == null || cVar3 != null) {
            return;
        }
        mapArr[1].put("PhotographicSensitivity", cVar2);
    }

    public final void l(b bVar) throws Throwable {
        if (f2371m) {
            Objects.toString(bVar);
        }
        bVar.f2402b = ByteOrder.LITTLE_ENDIAN;
        bVar.f(B.length);
        int i10 = bVar.readInt() + 8;
        byte[] bArr = C;
        bVar.f(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                if (bVar.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing WebP chunktype");
                }
                int i11 = bVar.readInt();
                int i12 = length + 8;
                if (Arrays.equals(D, bArr2)) {
                    byte[] bArr3 = new byte[i11];
                    if (bVar.read(bArr3) == i11) {
                        this.f2393i = i12;
                        r(0, bArr3);
                        u(new b(bArr3));
                        return;
                    } else {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + androidx.exifinterface.media.a.a(bArr2));
                    }
                }
                if (i11 % 2 == 1) {
                    i11++;
                }
                length = i12 + i11;
                if (length == i10) {
                    return;
                }
                if (length > i10) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                bVar.f(i11);
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    public final void m(b bVar, HashMap map) throws Throwable {
        c cVar = (c) map.get("JPEGInterchangeFormat");
        c cVar2 = (c) map.get("JPEGInterchangeFormatLength");
        if (cVar == null || cVar2 == null) {
            return;
        }
        int iE = cVar.e(this.f2391g);
        int iE2 = cVar2.e(this.f2391g);
        if (this.f2388d == 7) {
            iE += this.f2394j;
        }
        if (iE > 0 && iE2 > 0 && this.f2385a == null && this.f2387c == null && this.f2386b == null) {
            bVar.skip(iE);
            bVar.read(new byte[iE2]);
        }
    }

    public final boolean n(HashMap map) throws IOException {
        c cVar = (c) map.get("ImageLength");
        c cVar2 = (c) map.get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            return false;
        }
        return cVar.e(this.f2391g) <= 512 && cVar2.e(this.f2391g) <= 512;
    }

    public final void o(f fVar) throws IOException {
        ByteOrder byteOrderQ = q(fVar);
        this.f2391g = byteOrderQ;
        fVar.f2402b = byteOrderQ;
        int unsignedShort = fVar.readUnsignedShort();
        int i10 = this.f2388d;
        if (i10 != 7 && i10 != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i11 = fVar.readInt();
        if (i11 < 8) {
            throw new IOException(androidx.appcompat.view.menu.c.a(i11, "Invalid first Ifd offset: "));
        }
        int i12 = i11 - 8;
        if (i12 > 0) {
            fVar.f(i12);
        }
    }

    public final void p() throws Throwable {
        int i10 = 0;
        while (true) {
            HashMap<String, c>[] mapArr = this.f2389e;
            if (i10 >= mapArr.length) {
                return;
            }
            mapArr[i10].size();
            for (Map.Entry<String, c> entry : mapArr[i10].entrySet()) {
                c value = entry.getValue();
                entry.getKey();
                value.toString();
                value.f(this.f2391g);
            }
            i10++;
        }
    }

    public final void r(int i10, byte[] bArr) throws IOException {
        f fVar = new f(bArr);
        o(fVar);
        s(fVar, i10);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01be  */
    /* JADX WARN: Code duplicated, block: B:105:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:107:0x0203  */
    /* JADX WARN: Code duplicated, block: B:108:0x0207  */
    /* JADX WARN: Code duplicated, block: B:122:0x0242  */
    /* JADX WARN: Code duplicated, block: B:143:0x0245 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:67:0x0104  */
    /* JADX WARN: Code duplicated, block: B:69:0x010e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0110  */
    /* JADX WARN: Code duplicated, block: B:71:0x0115  */
    /* JADX WARN: Code duplicated, block: B:77:0x015d  */
    /* JADX WARN: Code duplicated, block: B:80:0x0173  */
    /* JADX WARN: Code duplicated, block: B:82:0x0176  */
    /* JADX WARN: Code duplicated, block: B:84:0x0179  */
    /* JADX WARN: Code duplicated, block: B:86:0x017d  */
    /* JADX WARN: Code duplicated, block: B:93:0x018e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0193  */
    /* JADX WARN: Code duplicated, block: B:95:0x019f  */
    /* JADX WARN: Code duplicated, block: B:97:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:98:0x01b9  */
    public final void s(f fVar, int i10) throws IOException {
        HashMap<String, c>[] mapArr;
        boolean z10;
        long j10;
        int i11;
        boolean z11;
        HashMap<String, c>[] mapArr2;
        Integer num;
        String str;
        int unsignedShort;
        long j11;
        int i12;
        int i13 = 5;
        Integer numValueOf = Integer.valueOf(fVar.f2403c);
        HashSet hashSet = this.f2390f;
        hashSet.add(numValueOf);
        short s10 = fVar.readShort();
        if (s10 <= 0) {
            return;
        }
        short s11 = 0;
        while (true) {
            mapArr = this.f2389e;
            z10 = f2371m;
            if (s11 >= s10) {
                break;
            }
            int unsignedShort2 = fVar.readUnsignedShort();
            int unsignedShort3 = fVar.readUnsignedShort();
            int i14 = fVar.readInt();
            short s12 = s10;
            long j12 = ((long) fVar.f2403c) + 4;
            d dVar = K[i10].get(Integer.valueOf(unsignedShort2));
            if (z10) {
                Integer numValueOf2 = Integer.valueOf(i10);
                Integer numValueOf3 = Integer.valueOf(unsignedShort2);
                String str2 = dVar != null ? dVar.f2410b : null;
                Integer numValueOf4 = Integer.valueOf(unsignedShort3);
                Integer numValueOf5 = Integer.valueOf(i14);
                Object[] objArr = new Object[i13];
                objArr[0] = numValueOf2;
                objArr[1] = numValueOf3;
                objArr[2] = str2;
                objArr[3] = numValueOf4;
                objArr[4] = numValueOf5;
                String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", objArr);
            }
            if (dVar != null && unsignedShort3 > 0) {
                int[] iArr = F;
                if (unsignedShort3 < iArr.length) {
                    int i15 = dVar.f2411c;
                    if (i15 == 7 || unsignedShort3 == 7 || i15 == unsignedShort3 || (i11 = dVar.f2412d) == unsignedShort3 || (((i15 == 4 || i11 == 4) && unsignedShort3 == 3) || (((i15 == 9 || i11 == 9) && unsignedShort3 == 8) || ((i15 == 12 || i11 == 12) && unsignedShort3 == 11)))) {
                        if (unsignedShort3 == 7) {
                            unsignedShort3 = i15;
                        }
                        j10 = ((long) iArr[unsignedShort3]) * ((long) i14);
                        z11 = j10 >= 0 && j10 <= 2147483647L;
                    } else if (z10) {
                        String str3 = E[unsignedShort3];
                    }
                }
                if (z11) {
                    if (j10 > 4) {
                        i12 = fVar.readInt();
                        mapArr2 = mapArr;
                        if (this.f2388d != 7) {
                            if ("MakerNote".equals(dVar.f2410b)) {
                                this.f2394j = i12;
                            } else if (i10 != 6 && "ThumbnailImage".equals(dVar.f2410b)) {
                                this.f2395k = i12;
                                this.f2396l = i14;
                                c cVarC = c.c(6, this.f2391g);
                                c cVarA = c.a(this.f2395k, this.f2391g);
                                c cVarA2 = c.a(this.f2396l, this.f2391g);
                                mapArr2[4].put("Compression", cVarC);
                                mapArr2[4].put("JPEGInterchangeFormat", cVarA);
                                mapArr2[4].put("JPEGInterchangeFormatLength", cVarA2);
                            }
                        }
                        fVar.h(i12);
                    } else {
                        mapArr2 = mapArr;
                        z10 = z10;
                        i14 = i14;
                    }
                    num = N.get(Integer.valueOf(unsignedShort2));
                    if (num != null) {
                        if (unsignedShort3 != 3) {
                            if (unsignedShort3 != 4) {
                                j11 = ((long) fVar.readInt()) & 4294967295L;
                            } else if (unsignedShort3 == 8) {
                                unsignedShort = fVar.readShort();
                            } else if (unsignedShort3 != 9 || unsignedShort3 == 13) {
                                unsignedShort = fVar.readInt();
                            } else {
                                j11 = -1;
                            }
                            if (z10) {
                                String.format("Offset: %d, tagName: %s", Long.valueOf(j11), dVar.f2410b);
                            }
                            if (j11 > 0 && !hashSet.contains(Integer.valueOf((int) j11))) {
                                fVar.h(j11);
                                s(fVar, num.intValue());
                            }
                            fVar.h(j12);
                        } else {
                            unsignedShort = fVar.readUnsignedShort();
                        }
                        j11 = unsignedShort;
                        if (z10) {
                            String.format("Offset: %d, tagName: %s", Long.valueOf(j11), dVar.f2410b);
                        }
                        if (j11 > 0) {
                            fVar.h(j11);
                            s(fVar, num.intValue());
                        }
                        fVar.h(j12);
                    } else {
                        int i16 = fVar.f2403c + this.f2393i;
                        byte[] bArr = new byte[(int) j10];
                        fVar.readFully(bArr);
                        c cVar = new c(i16, unsignedShort3, i14, bArr);
                        mapArr2[i10].put(dVar.f2410b, cVar);
                        str = dVar.f2410b;
                        if ("DNGVersion".equals(str)) {
                            this.f2388d = 3;
                        }
                        if (((!"Make".equals(str) || "Model".equals(str)) && cVar.f(this.f2391g).contains("PENTAX")) || ("Compression".equals(str) && cVar.e(this.f2391g) == 65535)) {
                            this.f2388d = 8;
                        }
                        if (fVar.f2403c != j12) {
                            fVar.h(j12);
                        }
                    }
                } else {
                    fVar.h(j12);
                    s11 = s11;
                }
                s11 = (short) (s11 + 1);
                s10 = s12;
                i13 = 5;
            }
            j10 = 0;
            if (z11) {
                fVar.h(j12);
                s11 = s11;
            } else {
                if (j10 > 4) {
                    i12 = fVar.readInt();
                    mapArr2 = mapArr;
                    if (this.f2388d != 7) {
                        if ("MakerNote".equals(dVar.f2410b)) {
                            this.f2394j = i12;
                        } else if (i10 != 6) {
                        }
                    }
                    fVar.h(i12);
                } else {
                    mapArr2 = mapArr;
                    z10 = z10;
                    i14 = i14;
                }
                num = N.get(Integer.valueOf(unsignedShort2));
                if (num != null) {
                    if (unsignedShort3 != 3) {
                        if (unsignedShort3 != 4) {
                            j11 = ((long) fVar.readInt()) & 4294967295L;
                        } else if (unsignedShort3 == 8) {
                            if (unsignedShort3 != 9) {
                            }
                            unsignedShort = fVar.readInt();
                        } else {
                            unsignedShort = fVar.readShort();
                        }
                        if (z10) {
                            String.format("Offset: %d, tagName: %s", Long.valueOf(j11), dVar.f2410b);
                        }
                        if (j11 > 0) {
                            fVar.h(j11);
                            s(fVar, num.intValue());
                        }
                        fVar.h(j12);
                    } else {
                        unsignedShort = fVar.readUnsignedShort();
                    }
                    j11 = unsignedShort;
                    if (z10) {
                        String.format("Offset: %d, tagName: %s", Long.valueOf(j11), dVar.f2410b);
                    }
                    if (j11 > 0) {
                        fVar.h(j11);
                        s(fVar, num.intValue());
                    }
                    fVar.h(j12);
                } else {
                    int i17 = fVar.f2403c + this.f2393i;
                    byte[] bArr2 = new byte[(int) j10];
                    fVar.readFully(bArr2);
                    c cVar2 = new c(i17, unsignedShort3, i14, bArr2);
                    mapArr2[i10].put(dVar.f2410b, cVar2);
                    str = dVar.f2410b;
                    if ("DNGVersion".equals(str)) {
                        this.f2388d = 3;
                    }
                    if (!"Make".equals(str)) {
                    }
                    this.f2388d = 8;
                    if (fVar.f2403c != j12) {
                        fVar.h(j12);
                    }
                }
            }
            s11 = (short) (s11 + 1);
            s10 = s12;
            i13 = 5;
        }
        int i18 = fVar.readInt();
        if (z10) {
            String.format("nextIfdOffset: %d", Integer.valueOf(i18));
        }
        long j13 = i18;
        if (j13 <= 0 || hashSet.contains(Integer.valueOf(i18))) {
            return;
        }
        fVar.h(j13);
        if (mapArr[4].isEmpty()) {
            s(fVar, 4);
        } else if (mapArr[5].isEmpty()) {
            s(fVar, 5);
        }
    }

    public final void t(int i10, String str, String str2) {
        HashMap<String, c>[] mapArr = this.f2389e;
        if (mapArr[i10].isEmpty() || mapArr[i10].get(str) == null) {
            return;
        }
        HashMap<String, c> map = mapArr[i10];
        map.put(str2, map.get(str));
        mapArr[i10].remove(str);
    }

    public final void u(b bVar) throws Throwable {
        c cVar;
        HashMap<String, c> map = this.f2389e[4];
        c cVar2 = map.get("Compression");
        if (cVar2 == null) {
            m(bVar, map);
            return;
        }
        int iE = cVar2.e(this.f2391g);
        if (iE != 1) {
            if (iE == 6) {
                m(bVar, map);
                return;
            } else if (iE != 7) {
                return;
            }
        }
        c cVar3 = map.get("BitsPerSample");
        if (cVar3 != null) {
            int[] iArr = (int[]) cVar3.g(this.f2391g);
            int[] iArr2 = f2374p;
            if (!Arrays.equals(iArr2, iArr)) {
                if (this.f2388d != 3 || (cVar = map.get("PhotometricInterpretation")) == null) {
                    return;
                }
                int iE2 = cVar.e(this.f2391g);
                if ((iE2 != 1 || !Arrays.equals(iArr, f2375q)) && (iE2 != 6 || !Arrays.equals(iArr, iArr2))) {
                    return;
                }
            }
            c cVar4 = map.get("StripOffsets");
            c cVar5 = map.get("StripByteCounts");
            if (cVar4 == null || cVar5 == null) {
                return;
            }
            long[] jArrB = androidx.exifinterface.media.a.b(cVar4.g(this.f2391g));
            long[] jArrB2 = androidx.exifinterface.media.a.b(cVar5.g(this.f2391g));
            if (jArrB == null || jArrB.length == 0 || jArrB2 == null || jArrB2.length == 0 || jArrB.length != jArrB2.length) {
                return;
            }
            long j10 = 0;
            for (long j11 : jArrB2) {
                j10 += j11;
            }
            byte[] bArr = new byte[(int) j10];
            this.f2392h = true;
            int i10 = 0;
            int i11 = 0;
            for (int i12 = 0; i12 < jArrB.length; i12++) {
                int i13 = (int) jArrB[i12];
                int i14 = (int) jArrB2[i12];
                if (i12 < jArrB.length - 1 && i13 + i14 != jArrB[i12 + 1]) {
                    this.f2392h = false;
                }
                int i15 = i13 - i10;
                if (i15 < 0) {
                    return;
                }
                long j12 = i15;
                if (bVar.skip(j12) != j12) {
                    return;
                }
                int i16 = i10 + i15;
                byte[] bArr2 = new byte[i14];
                if (bVar.read(bArr2) != i14) {
                    return;
                }
                i10 = i16 + i14;
                System.arraycopy(bArr2, 0, bArr, i11, i14);
                i11 += i14;
            }
            if (this.f2392h) {
                long j13 = jArrB[0];
            }
        }
    }

    public final void v(int i10, int i11) throws Throwable {
        HashMap<String, c>[] mapArr = this.f2389e;
        if (mapArr[i10].isEmpty() || mapArr[i11].isEmpty()) {
            return;
        }
        c cVar = mapArr[i10].get("ImageLength");
        c cVar2 = mapArr[i10].get("ImageWidth");
        c cVar3 = mapArr[i11].get("ImageLength");
        c cVar4 = mapArr[i11].get("ImageWidth");
        if (cVar == null || cVar2 == null || cVar3 == null || cVar4 == null) {
            return;
        }
        int iE = cVar.e(this.f2391g);
        int iE2 = cVar2.e(this.f2391g);
        int iE3 = cVar3.e(this.f2391g);
        int iE4 = cVar4.e(this.f2391g);
        if (iE >= iE3 || iE2 >= iE4) {
            return;
        }
        HashMap<String, c> map = mapArr[i10];
        mapArr[i10] = mapArr[i11];
        mapArr[i11] = map;
    }

    public final void w(f fVar, int i10) throws Throwable {
        c cVarC;
        c cVarC2;
        HashMap<String, c>[] mapArr = this.f2389e;
        c cVar = mapArr[i10].get("DefaultCropSize");
        c cVar2 = mapArr[i10].get("SensorTopBorder");
        c cVar3 = mapArr[i10].get("SensorLeftBorder");
        c cVar4 = mapArr[i10].get("SensorBottomBorder");
        c cVar5 = mapArr[i10].get("SensorRightBorder");
        if (cVar != null) {
            if (cVar.f2405a == 5) {
                e[] eVarArr = (e[]) cVar.g(this.f2391g);
                if (eVarArr == null || eVarArr.length != 2) {
                    Arrays.toString(eVarArr);
                    return;
                } else {
                    cVarC = c.b(eVarArr[0], this.f2391g);
                    cVarC2 = c.b(eVarArr[1], this.f2391g);
                }
            } else {
                int[] iArr = (int[]) cVar.g(this.f2391g);
                if (iArr == null || iArr.length != 2) {
                    Arrays.toString(iArr);
                    return;
                } else {
                    cVarC = c.c(iArr[0], this.f2391g);
                    cVarC2 = c.c(iArr[1], this.f2391g);
                }
            }
            mapArr[i10].put("ImageWidth", cVarC);
            mapArr[i10].put("ImageLength", cVarC2);
            return;
        }
        if (cVar2 != null && cVar3 != null && cVar4 != null && cVar5 != null) {
            int iE = cVar2.e(this.f2391g);
            int iE2 = cVar4.e(this.f2391g);
            int iE3 = cVar5.e(this.f2391g);
            int iE4 = cVar3.e(this.f2391g);
            if (iE2 <= iE || iE3 <= iE4) {
                return;
            }
            c cVarC3 = c.c(iE2 - iE, this.f2391g);
            c cVarC4 = c.c(iE3 - iE4, this.f2391g);
            mapArr[i10].put("ImageLength", cVarC3);
            mapArr[i10].put("ImageWidth", cVarC4);
            return;
        }
        c cVar6 = mapArr[i10].get("ImageLength");
        c cVar7 = mapArr[i10].get("ImageWidth");
        if (cVar6 == null || cVar7 == null) {
            c cVar8 = mapArr[i10].get("JPEGInterchangeFormat");
            c cVar9 = mapArr[i10].get("JPEGInterchangeFormatLength");
            if (cVar8 == null || cVar9 == null) {
                return;
            }
            int iE5 = cVar8.e(this.f2391g);
            int iE6 = cVar8.e(this.f2391g);
            fVar.h(iE5);
            byte[] bArr = new byte[iE6];
            fVar.read(bArr);
            e(new b(bArr), iE5, i10);
        }
    }

    public final void x() throws Throwable {
        v(0, 5);
        v(0, 4);
        v(5, 4);
        HashMap<String, c>[] mapArr = this.f2389e;
        c cVar = mapArr[1].get("PixelXDimension");
        c cVar2 = mapArr[1].get("PixelYDimension");
        if (cVar != null && cVar2 != null) {
            mapArr[0].put("ImageWidth", cVar);
            mapArr[0].put("ImageLength", cVar2);
        }
        if (mapArr[4].isEmpty() && n(mapArr[5])) {
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap<>();
        }
        n(mapArr[4]);
        t(0, "ThumbnailOrientation", "Orientation");
        t(0, "ThumbnailImageLength", "ImageLength");
        t(0, "ThumbnailImageWidth", "ImageWidth");
        t(5, "ThumbnailOrientation", "Orientation");
        t(5, "ThumbnailImageLength", "ImageLength");
        t(5, "ThumbnailImageWidth", "ImageWidth");
        t(4, "Orientation", "ThumbnailOrientation");
        t(4, "ImageLength", "ThumbnailImageLength");
        t(4, "ImageWidth", "ThumbnailImageWidth");
    }

    public static class f extends b {
        public f(byte[] bArr) throws IOException {
            super(bArr);
            this.f2401a.mark(ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED);
        }

        public final void h(long j10) throws IOException {
            int i10 = this.f2403c;
            if (i10 > j10) {
                this.f2403c = 0;
                this.f2401a.reset();
            } else {
                j10 -= (long) i10;
            }
            f((int) j10);
        }

        public f(InputStream inputStream) throws IOException {
            super(inputStream);
            if (inputStream.markSupported()) {
                this.f2401a.mark(ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED);
                return;
            }
            throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f2409a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f2410b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f2411c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f2412d;

        public d(String str, int i10, int i11) {
            this.f2410b = str;
            this.f2409a = i10;
            this.f2411c = i11;
            this.f2412d = -1;
        }

        public d(String str, int i10, int i11, int i12) {
            this.f2410b = str;
            this.f2409a = i10;
            this.f2411c = i11;
            this.f2412d = i12;
        }
    }
}
