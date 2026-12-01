package com.bumptech.glide.load.resource.bitmap;

import androidx.annotation.NonNull;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class DefaultImageHeaderParser implements ImageHeaderParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f41695a = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f41696b = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    public interface Reader {

        public static final class EndOfFileException extends IOException {
            private static final long serialVersionUID = 1;

            public EndOfFileException() {
                super("Unexpectedly reached end of a file");
            }
        }

        int a() throws IOException;

        int b(int i12, byte[] bArr) throws IOException;

        short c() throws IOException;

        long skip(long j12) throws IOException;
    }

    public static final class a implements Reader {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ByteBuffer f41697a;

        public a(ByteBuffer byteBuffer) {
            this.f41697a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public final int a() throws Reader.EndOfFileException {
            return (c() << 8) | c();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public final int b(int i12, byte[] bArr) {
            ByteBuffer byteBuffer = this.f41697a;
            int iMin = Math.min(i12, byteBuffer.remaining());
            if (iMin == 0) {
                return -1;
            }
            byteBuffer.get(bArr, 0, iMin);
            return iMin;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public final short c() throws Reader.EndOfFileException {
            ByteBuffer byteBuffer = this.f41697a;
            if (byteBuffer.remaining() >= 1) {
                return (short) (byteBuffer.get() & Draft_75.END_OF_FRAME);
            }
            throw new Reader.EndOfFileException();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public final long skip(long j12) {
            ByteBuffer byteBuffer = this.f41697a;
            int iMin = (int) Math.min(byteBuffer.remaining(), j12);
            byteBuffer.position(byteBuffer.position() + iMin);
            return iMin;
        }
    }

    public static final class b implements Reader {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InputStream f41698a;

        public b(InputStream inputStream) {
            this.f41698a = inputStream;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public final int a() throws IOException {
            return (c() << 8) | c();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public final int b(int i12, byte[] bArr) throws IOException {
            int i13 = 0;
            int i14 = 0;
            while (i13 < i12 && (i14 = this.f41698a.read(bArr, i13, i12 - i13)) != -1) {
                i13 += i14;
            }
            if (i13 == 0 && i14 == -1) {
                throw new Reader.EndOfFileException();
            }
            return i13;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public final short c() throws IOException {
            int i12 = this.f41698a.read();
            if (i12 != -1) {
                return (short) i12;
            }
            throw new Reader.EndOfFileException();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public final long skip(long j12) throws IOException {
            if (j12 < 0) {
                return 0L;
            }
            long j13 = j12;
            while (j13 > 0) {
                InputStream inputStream = this.f41698a;
                long jSkip = inputStream.skip(j13);
                if (jSkip > 0) {
                    j13 -= jSkip;
                } else {
                    if (inputStream.read() == -1) {
                        break;
                    }
                    j13--;
                }
            }
            return j12 - j13;
        }
    }

    public static int e(Reader reader, com.bumptech.glide.load.engine.bitmap_recycle.b bVar) throws IOException {
        int iA;
        short sC;
        try {
            int iA2 = reader.a();
            if ((iA2 & 65496) != 65496 && iA2 != 19789 && iA2 != 18761) {
                return -1;
            }
            while (true) {
                if (reader.c() == 255 && (sC = reader.c()) != 218 && sC != 217) {
                    iA = reader.a() - 2;
                    if (sC == 225) {
                        break;
                    }
                    long j12 = iA;
                    if (reader.skip(j12) != j12) {
                        iA = -1;
                        break;
                    }
                } else {
                    iA = -1;
                    break;
                }
            }
            if (iA == -1) {
                return -1;
            }
            byte[] bArr = (byte[]) bVar.b(iA, byte[].class);
            try {
                return g(reader, bArr, iA);
            } finally {
                bVar.put(bArr);
            }
        } catch (Reader.EndOfFileException unused) {
        }
    }

    @NonNull
    public static ImageHeaderParser.ImageType f(Reader reader) throws IOException {
        try {
            int iA = reader.a();
            if (iA == 65496) {
                return ImageHeaderParser.ImageType.JPEG;
            }
            int iC = (iA << 8) | reader.c();
            if (iC == 4671814) {
                return ImageHeaderParser.ImageType.GIF;
            }
            int iC2 = (iC << 8) | reader.c();
            if (iC2 == -1991225785) {
                reader.skip(21L);
                try {
                    return reader.c() >= 3 ? ImageHeaderParser.ImageType.PNG_A : ImageHeaderParser.ImageType.PNG;
                } catch (Reader.EndOfFileException unused) {
                    return ImageHeaderParser.ImageType.PNG;
                }
            }
            if (iC2 == 1380533830) {
                reader.skip(4L);
                if (((reader.a() << 16) | reader.a()) != 1464156752) {
                    return ImageHeaderParser.ImageType.UNKNOWN;
                }
                int iA2 = (reader.a() << 16) | reader.a();
                if ((iA2 & (-256)) != 1448097792) {
                    return ImageHeaderParser.ImageType.UNKNOWN;
                }
                int i12 = iA2 & CommonSearchBar.STROKE_ALPHA_OPAQUE;
                if (i12 != 88) {
                    if (i12 != 76) {
                        return ImageHeaderParser.ImageType.WEBP;
                    }
                    reader.skip(4L);
                    return (reader.c() & 8) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
                }
                reader.skip(4L);
                short sC = reader.c();
                if ((sC & 2) != 0) {
                    return ImageHeaderParser.ImageType.ANIMATED_WEBP;
                }
                return (sC & 16) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
            }
            if (((reader.a() << 16) | reader.a()) != 1718909296) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int iA3 = (reader.a() << 16) | reader.a();
            if (iA3 == 1635150195) {
                return ImageHeaderParser.ImageType.ANIMATED_AVIF;
            }
            int i13 = 0;
            boolean z12 = iA3 == 1635150182;
            reader.skip(4L);
            int i14 = iC2 - 16;
            if (i14 % 4 == 0) {
                while (i13 < 5 && i14 > 0) {
                    int iA4 = (reader.a() << 16) | reader.a();
                    if (iA4 == 1635150195) {
                        return ImageHeaderParser.ImageType.ANIMATED_AVIF;
                    }
                    if (iA4 == 1635150182) {
                        z12 = true;
                    }
                    i13++;
                    i14 -= 4;
                }
            }
            return z12 ? ImageHeaderParser.ImageType.AVIF : ImageHeaderParser.ImageType.UNKNOWN;
        } catch (Reader.EndOfFileException unused2) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
    }

    public static int g(Reader reader, byte[] bArr, int i12) throws IOException {
        int i13;
        int i14;
        if (reader.b(i12, bArr) == i12) {
            byte[] bArr2 = f41695a;
            boolean z12 = bArr != null && i12 > bArr2.length;
            if (z12) {
                for (int i15 = 0; i15 < bArr2.length; i15++) {
                    if (bArr[i15] != bArr2[i15]) {
                        z12 = false;
                        break;
                    }
                }
            }
            if (z12) {
                ByteBuffer byteBuffer = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i12);
                short s12 = byteBuffer.remaining() - 6 >= 2 ? byteBuffer.getShort(6) : (short) -1;
                byteBuffer.order(s12 != 18761 ? s12 != 19789 ? ByteOrder.BIG_ENDIAN : ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
                int i16 = byteBuffer.remaining() - 10 >= 4 ? byteBuffer.getInt(10) : -1;
                int i17 = i16 + 6;
                short s13 = byteBuffer.remaining() - i17 >= 2 ? byteBuffer.getShort(i17) : (short) -1;
                for (int i18 = 0; i18 < s13; i18++) {
                    int i19 = (i18 * 12) + i16 + 8;
                    if ((byteBuffer.remaining() - i19 >= 2 ? byteBuffer.getShort(i19) : (short) -1) == 274) {
                        int i22 = i19 + 2;
                        short s14 = byteBuffer.remaining() - i22 >= 2 ? byteBuffer.getShort(i22) : (short) -1;
                        if (s14 >= 1 && s14 <= 12) {
                            int i23 = i19 + 4;
                            int i24 = byteBuffer.remaining() - i23 >= 4 ? byteBuffer.getInt(i23) : -1;
                            if (i24 >= 0 && (i13 = i24 + f41696b[s14]) <= 4 && (i14 = i19 + 8) >= 0 && i14 <= byteBuffer.remaining() && i13 >= 0 && i13 + i14 <= byteBuffer.remaining()) {
                                if (byteBuffer.remaining() - i14 >= 2) {
                                    return byteBuffer.getShort(i14);
                                }
                                return -1;
                            }
                        }
                    }
                }
            }
        }
        return -1;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    @NonNull
    public final ImageHeaderParser.ImageType a(@NonNull ByteBuffer byteBuffer) throws IOException {
        uf1.l.c(byteBuffer, "Argument must not be null");
        return f(new a(byteBuffer));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public final int b(@NonNull ByteBuffer byteBuffer, @NonNull com.bumptech.glide.load.engine.bitmap_recycle.b bVar) throws IOException {
        a aVar = new a(byteBuffer);
        uf1.l.c(bVar, "Argument must not be null");
        return e(aVar, bVar);
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    @NonNull
    public final ImageHeaderParser.ImageType c(@NonNull InputStream inputStream) throws IOException {
        return f(new b(inputStream));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public final int d(@NonNull InputStream inputStream, @NonNull com.bumptech.glide.load.engine.bitmap_recycle.b bVar) throws IOException {
        b bVar2 = new b(inputStream);
        uf1.l.c(bVar, "Argument must not be null");
        return e(bVar2, bVar);
    }
}
