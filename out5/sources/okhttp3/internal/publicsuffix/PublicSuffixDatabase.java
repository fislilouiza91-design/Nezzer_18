package okhttp3.internal.publicsuffix;

import gz1.p;
import gz1.s;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.q;
import kotlin.collections.y;
import kotlin.io.b;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.sequences.v;
import kotlin.text.o;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wy1.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;", "", "<init>", "()V", "a", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class PublicSuffixDatabase {
    public static final byte[] e = {(byte) 42};
    public static final List<String> f = q.b("*");
    public static final PublicSuffixDatabase g = new PublicSuffixDatabase();
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final CountDownLatch b = new CountDownLatch(1);
    public byte[] c;
    public byte[] d;

    public static final class a {
        /* JADX WARN: Code duplicated, block: B:29:0x005e  */
        public static final String a(byte[] bArr, byte[][] bArr2, int i) {
            int i2;
            boolean z;
            int i3;
            int i4;
            int i5 = -1;
            byte[] bArr3 = PublicSuffixDatabase.e;
            int length = bArr.length;
            int i6 = 0;
            while (i6 < length) {
                int i7 = (i6 + length) / 2;
                while (i7 > i5 && bArr[i7] != ((byte) 10)) {
                    i7 += i5;
                }
                int i8 = i7 + 1;
                int i9 = 1;
                while (true) {
                    i2 = i8 + i9;
                    if (bArr[i2] == ((byte) 10)) {
                        break;
                    }
                    i9++;
                }
                int i10 = i2 - i8;
                int i11 = i;
                boolean z2 = false;
                int i12 = 0;
                int i13 = 0;
                while (true) {
                    if (z2) {
                        i3 = 46;
                        z = false;
                    } else {
                        byte b = bArr2[i11][i12];
                        byte[] bArr4 = d.a;
                        int i14 = b & 255;
                        z = z2;
                        i3 = i14;
                    }
                    byte b2 = bArr[i8 + i13];
                    byte[] bArr5 = d.a;
                    i4 = i3 - (b2 & 255);
                    if (i4 != 0) {
                        break;
                    }
                    i13++;
                    i12++;
                    if (i13 == i10) {
                        break;
                    }
                    if (bArr2[i11].length != i12) {
                        z2 = z;
                    } else {
                        if (i11 == bArr2.length - 1) {
                            break;
                        }
                        i11++;
                        z2 = true;
                        i12 = -1;
                    }
                }
                if (i4 >= 0) {
                    if (i4 <= 0) {
                        int i15 = i10 - i13;
                        int length2 = bArr2[i11].length - i12;
                        int length3 = bArr2.length;
                        for (int i16 = i11 + 1; i16 < length3; i16++) {
                            length2 += bArr2[i16].length;
                        }
                        if (length2 < i15) {
                            length = i7;
                        } else if (length2 <= i15) {
                            Charset UTF_8 = StandardCharsets.UTF_8;
                            i.e(UTF_8, "UTF_8");
                            return new String(bArr, i8, i10, UTF_8);
                        }
                    }
                    i6 = i2 + 1;
                } else {
                    length = i7;
                }
                i5 = -1;
            }
            return null;
        }
    }

    public static List c(String str) {
        List listN = w.N(str, new char[]{'.'});
        return i.a((String) y.P(listN), "") ? y.D(listN) : listN;
    }

    @Nullable
    public final String a(@NotNull String str) {
        String strA;
        String strA2;
        String strA3;
        List<String> listN;
        int size;
        int size2;
        int i = 0;
        String unicodeDomain = IDN.toUnicode(str);
        i.e(unicodeDomain, "unicodeDomain");
        List listC = c(unicodeDomain);
        if (this.a.get() || !this.a.compareAndSet(false, true)) {
            try {
                this.b.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            boolean z = false;
            while (true) {
                try {
                    try {
                        b();
                        break;
                    } catch (Throwable th) {
                        if (z) {
                            Thread.currentThread().interrupt();
                        }
                        throw th;
                    }
                } catch (InterruptedIOException unused2) {
                    Thread.interrupted();
                    z = true;
                } catch (IOException e2) {
                    okhttp3.internal.platform.i.c.getClass();
                    okhttp3.internal.platform.i.a.getClass();
                    okhttp3.internal.platform.i.i("Failed to read public suffix list", 5, e2);
                    if (z) {
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
        if (this.c == null) {
            throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
        }
        int size3 = listC.size();
        byte[][] bArr = new byte[size3][];
        for (int i2 = 0; i2 < size3; i2++) {
            String str2 = (String) listC.get(i2);
            Charset UTF_8 = StandardCharsets.UTF_8;
            i.e(UTF_8, "UTF_8");
            if (str2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            byte[] bytes = str2.getBytes(UTF_8);
            i.e(bytes, "(this as java.lang.String).getBytes(charset)");
            bArr[i2] = bytes;
        }
        int i3 = 0;
        while (true) {
            if (i3 >= size3) {
                strA = null;
                break;
            }
            byte[] bArr2 = this.c;
            if (bArr2 == null) {
                i.o("publicSuffixListBytes");
                throw null;
            }
            strA = a.a(bArr2, bArr, i3);
            if (strA != null) {
                break;
            }
            i3++;
        }
        if (size3 <= 1) {
            strA2 = null;
            break;
        }
        byte[][] bArr3 = (byte[][]) bArr.clone();
        int length = bArr3.length - 1;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                strA2 = null;
                break;
            }
            bArr3[i4] = e;
            byte[] bArr4 = this.c;
            if (bArr4 == null) {
                i.o("publicSuffixListBytes");
                throw null;
            }
            strA2 = a.a(bArr4, bArr3, i4);
            if (strA2 != null) {
                break;
            }
            i4++;
        }
        if (strA2 == null) {
            strA3 = null;
            break;
        }
        int i5 = size3 - 1;
        int i6 = 0;
        while (true) {
            if (i6 >= i5) {
                strA3 = null;
                break;
            }
            byte[] bArr5 = this.d;
            if (bArr5 == null) {
                i.o("publicSuffixExceptionListBytes");
                throw null;
            }
            strA3 = a.a(bArr5, bArr, i6);
            if (strA3 != null) {
                break;
            }
            i6++;
        }
        if (strA3 != null) {
            listN = w.N("!".concat(strA3), new char[]{'.'});
        } else if (strA == null && strA2 == null) {
            listN = f;
        } else {
            List<String> listN2 = strA != null ? w.N(strA, new char[]{'.'}) : EmptyList.INSTANCE;
            listN = strA2 != null ? w.N(strA2, new char[]{'.'}) : EmptyList.INSTANCE;
            if (listN2.size() > listN.size()) {
                listN = listN2;
            }
        }
        if (listC.size() == listN.size() && listN.get(0).charAt(0) != '!') {
            return null;
        }
        if (listN.get(0).charAt(0) == '!') {
            size = listC.size();
            size2 = listN.size();
        } else {
            size = listC.size();
            size2 = listN.size() + 1;
        }
        kotlin.sequences.i iVarE = v.e(y.y(c(str)), size - size2);
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        for (Object obj : iVarE) {
            i++;
            if (i > 1) {
                sb.append((CharSequence) ".");
            }
            o.a(sb, obj, null);
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    public final void b() throws IOException {
        InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
        if (resourceAsStream != null) {
            gz1.y yVarB = s.b(new p(s.f(resourceAsStream)));
            try {
                long jZ = yVarB.z();
                yVarB.C(jZ);
                byte[] bArrF = yVarB.a.F(jZ);
                long jZ2 = yVarB.z();
                yVarB.C(jZ2);
                byte[] bArrF2 = yVarB.a.F(jZ2);
                l lVar = l.a;
                yVarB.close();
                synchronized (this) {
                    this.c = bArrF;
                    this.d = bArrF2;
                }
                this.b.countDown();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    b.a(yVarB, th);
                    throw th2;
                }
            }
        }
    }
}
