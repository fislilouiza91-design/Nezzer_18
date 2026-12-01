package az1;

import com.taobao.orange.OConstant;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import gz1.y;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmField;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {

    @NotNull
    public static final az1.a[] a;

    @NotNull
    public static final Map<ByteString, Integer> b;

    public static final class a {
        public final y b;

        @JvmField
        public int e;

        @JvmField
        public int f;
        public int g = 4096;
        public final ArrayList a = new ArrayList();

        @JvmField
        @NotNull
        public az1.a[] c = new az1.a[8];
        public int d = 7;

        public a(n.b bVar) {
            this.b = gz1.s.b(bVar);
        }

        public final int a(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.c.length;
                while (true) {
                    length--;
                    i2 = this.d;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    az1.a aVar = this.c[length];
                    kotlin.jvm.internal.i.c(aVar);
                    int i4 = aVar.a;
                    i -= i4;
                    this.f -= i4;
                    this.e--;
                    i3++;
                }
                az1.a[] aVarArr = this.c;
                System.arraycopy(aVarArr, i2 + 1, aVarArr, i2 + 1 + i3, this.e);
                this.d += i3;
            }
            return i3;
        }

        public final ByteString b(int i) throws IOException {
            if (i >= 0) {
                az1.a[] aVarArr = b.a;
                if (i <= aVarArr.length - 1) {
                    return aVarArr[i].b;
                }
            }
            int length = this.d + 1 + (i - b.a.length);
            if (length >= 0) {
                az1.a[] aVarArr2 = this.c;
                if (length < aVarArr2.length) {
                    az1.a aVar = aVarArr2[length];
                    kotlin.jvm.internal.i.c(aVar);
                    return aVar.b;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        public final void c(az1.a aVar) {
            this.a.add(aVar);
            int i = this.g;
            int i2 = aVar.a;
            if (i2 > i) {
                az1.a[] aVarArr = this.c;
                kotlin.collections.l.g(aVarArr, null, 0, aVarArr.length);
                this.d = this.c.length - 1;
                this.e = 0;
                this.f = 0;
                return;
            }
            a((this.f + i2) - i);
            int i3 = this.e + 1;
            az1.a[] aVarArr2 = this.c;
            if (i3 > aVarArr2.length) {
                az1.a[] aVarArr3 = new az1.a[aVarArr2.length * 2];
                System.arraycopy(aVarArr2, 0, aVarArr3, aVarArr2.length, aVarArr2.length);
                this.d = this.c.length - 1;
                this.c = aVarArr3;
            }
            int i4 = this.d;
            this.d = i4 - 1;
            this.c[i4] = aVar;
            this.e++;
            this.f += i2;
        }

        @NotNull
        public final ByteString d() throws IOException {
            int i;
            y source = this.b;
            byte bN = source.n();
            byte[] bArr = wy1.d.a;
            int i2 = bN & 255;
            int i3 = 0;
            boolean z = (bN & 128) == 128;
            long jE = e(i2, 127);
            if (!z) {
                return source.r(jE);
            }
            gz1.g gVar = new gz1.g();
            int[] iArr = q.a;
            kotlin.jvm.internal.i.f(source, "source");
            q.a aVar = q.c;
            q.a aVar2 = aVar;
            int i4 = 0;
            for (long j = 0; j < jE; j++) {
                byte bN2 = source.n();
                byte[] bArr2 = wy1.d.a;
                i3 = (i3 << 8) | (bN2 & 255);
                i4 += 8;
                while (i4 >= 8) {
                    int i5 = i4 - 8;
                    q.a[] aVarArr = aVar2.a;
                    kotlin.jvm.internal.i.c(aVarArr);
                    aVar2 = aVarArr[(i3 >>> i5) & 255];
                    kotlin.jvm.internal.i.c(aVar2);
                    if (aVar2.a == null) {
                        gVar.q0(aVar2.b);
                        i4 -= aVar2.c;
                        aVar2 = aVar;
                    } else {
                        i4 = i5;
                    }
                }
            }
            while (i4 > 0) {
                q.a[] aVarArr2 = aVar2.a;
                kotlin.jvm.internal.i.c(aVarArr2);
                q.a aVar3 = aVarArr2[(i3 << (8 - i4)) & 255];
                kotlin.jvm.internal.i.c(aVar3);
                if (aVar3.a != null || (i = aVar3.c) > i4) {
                    break;
                }
                gVar.q0(aVar3.b);
                i4 -= i;
                aVar2 = aVar;
            }
            return gVar.G(gVar.b);
        }

        public final int e(int i, int i2) throws IOException {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                byte bN = this.b.n();
                byte[] bArr = wy1.d.a;
                int i5 = bN & 255;
                if ((bN & 128) == 0) {
                    return i2 + (i5 << i4);
                }
                i2 += (bN & 127) << i4;
                i4 += 7;
            }
        }
    }

    /* JADX INFO: renamed from: az1.b$b, reason: collision with other inner class name */
    public static final class C0001b {
        public boolean b;

        @JvmField
        public int f;

        @JvmField
        public int g;
        public final gz1.g h;
        public int a = Integer.MAX_VALUE;

        @JvmField
        public int c = 4096;

        @JvmField
        @NotNull
        public az1.a[] d = new az1.a[8];
        public int e = 7;

        public C0001b(gz1.g gVar) {
            this.h = gVar;
        }

        public final void a(int i) {
            int i2;
            if (i > 0) {
                int length = this.d.length - 1;
                int i3 = 0;
                while (true) {
                    i2 = this.e;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    az1.a aVar = this.d[length];
                    kotlin.jvm.internal.i.c(aVar);
                    i -= aVar.a;
                    int i4 = this.g;
                    az1.a aVar2 = this.d[length];
                    kotlin.jvm.internal.i.c(aVar2);
                    this.g = i4 - aVar2.a;
                    this.f--;
                    i3++;
                    length--;
                }
                az1.a[] aVarArr = this.d;
                int i5 = i2 + 1;
                System.arraycopy(aVarArr, i5, aVarArr, i5 + i3, this.f);
                az1.a[] aVarArr2 = this.d;
                int i6 = this.e + 1;
                Arrays.fill(aVarArr2, i6, i6 + i3, (Object) null);
                this.e += i3;
            }
        }

        public final void b(az1.a aVar) {
            int i = this.c;
            int i2 = aVar.a;
            if (i2 > i) {
                az1.a[] aVarArr = this.d;
                kotlin.collections.l.g(aVarArr, null, 0, aVarArr.length);
                this.e = this.d.length - 1;
                this.f = 0;
                this.g = 0;
                return;
            }
            a((this.g + i2) - i);
            int i3 = this.f + 1;
            az1.a[] aVarArr2 = this.d;
            if (i3 > aVarArr2.length) {
                az1.a[] aVarArr3 = new az1.a[aVarArr2.length * 2];
                System.arraycopy(aVarArr2, 0, aVarArr3, aVarArr2.length, aVarArr2.length);
                this.e = this.d.length - 1;
                this.d = aVarArr3;
            }
            int i4 = this.e;
            this.e = i4 - 1;
            this.d[i4] = aVar;
            this.f++;
            this.g += i2;
        }

        public final void c(@NotNull ByteString data) throws IOException {
            kotlin.jvm.internal.i.f(data, "data");
            gz1.g gVar = this.h;
            int[] iArr = q.a;
            int size = data.size();
            long j = 0;
            for (int i = 0; i < size; i++) {
                byte b = data.getByte(i);
                byte[] bArr = wy1.d.a;
                j += (long) q.b[b & 255];
            }
            if (((int) ((j + ((long) 7)) >> 3)) >= data.size()) {
                e(data.size(), 127, 0);
                gVar.o0(data);
                return;
            }
            gz1.g gVar2 = new gz1.g();
            int[] iArr2 = q.a;
            int size2 = data.size();
            long j2 = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < size2; i3++) {
                byte b2 = data.getByte(i3);
                byte[] bArr2 = wy1.d.a;
                int i4 = b2 & 255;
                int i5 = q.a[i4];
                byte b3 = q.b[i4];
                j2 = (j2 << b3) | ((long) i5);
                i2 += b3;
                while (i2 >= 8) {
                    i2 -= 8;
                    gVar2.q0((int) (j2 >> i2));
                }
            }
            if (i2 > 0) {
                gVar2.q0((int) ((255 >>> i2) | (j2 << (8 - i2))));
            }
            ByteString byteStringG = gVar2.G(gVar2.b);
            e(byteStringG.size(), 127, 128);
            gVar.o0(byteStringG);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x0070  */
        /* JADX WARN: Code duplicated, block: B:29:0x0079  */
        /* JADX WARN: Code duplicated, block: B:31:0x0088  */
        /* JADX WARN: Code duplicated, block: B:34:0x009f A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:35:0x00a1  */
        /* JADX WARN: Code duplicated, block: B:38:0x00ae  */
        /* JADX WARN: Code duplicated, block: B:39:0x00b6  */
        /* JADX WARN: Code duplicated, block: B:41:0x00ba  */
        /* JADX WARN: Code duplicated, block: B:42:0x00c9  */
        /* JADX WARN: Code duplicated, block: B:47:0x00e2  */
        /* JADX WARN: Code duplicated, block: B:55:0x0097 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:58:0x00a9 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:59:0x00a9 A[SYNTHETIC] */
        public final void d(@NotNull ArrayList arrayList) throws IOException {
            int length;
            int length2;
            int i;
            int length3;
            az1.a aVar;
            az1.a aVar2;
            if (this.b) {
                int i2 = this.a;
                if (i2 < this.c) {
                    e(i2, 31, 32);
                }
                this.b = false;
                this.a = Integer.MAX_VALUE;
                e(this.c, 31, 32);
            }
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                az1.a aVar3 = (az1.a) arrayList.get(i3);
                ByteString asciiLowercase = aVar3.b.toAsciiLowercase();
                Integer num = b.b.get(asciiLowercase);
                ByteString byteString = aVar3.c;
                if (num != null) {
                    int iIntValue = num.intValue();
                    length2 = iIntValue + 1;
                    if (2 <= length2 && 7 >= length2) {
                        az1.a[] aVarArr = b.a;
                        if (kotlin.jvm.internal.i.a(aVarArr[iIntValue].c, byteString)) {
                            length = length2;
                        } else if (kotlin.jvm.internal.i.a(aVarArr[length2].c, byteString)) {
                            length2 = iIntValue + 2;
                            length = length2;
                        }
                        if (length2 == -1) {
                            length3 = this.d.length;
                            for (i = this.e + 1; i < length3; i++) {
                                aVar = this.d[i];
                                kotlin.jvm.internal.i.c(aVar);
                                if (kotlin.jvm.internal.i.a(aVar.b, asciiLowercase)) {
                                    aVar2 = this.d[i];
                                    kotlin.jvm.internal.i.c(aVar2);
                                    if (kotlin.jvm.internal.i.a(aVar2.c, byteString)) {
                                        length2 = b.a.length + (i - this.e);
                                        break;
                                    } else if (length == -1) {
                                        length = (i - this.e) + b.a.length;
                                    }
                                }
                            }
                        }
                        if (length2 != -1) {
                            e(length2, 127, 128);
                        } else if (length == -1) {
                            this.h.q0(64);
                            c(asciiLowercase);
                            c(byteString);
                            b(aVar3);
                        } else if (asciiLowercase.startsWith(az1.a.d) || kotlin.jvm.internal.i.a(az1.a.i, asciiLowercase)) {
                            e(length, 63, 64);
                            c(byteString);
                            b(aVar3);
                        } else {
                            e(length, 15, 0);
                            c(byteString);
                        }
                    }
                    length = length2;
                } else {
                    length = -1;
                }
                length2 = -1;
                if (length2 == -1) {
                    length3 = this.d.length;
                    while (i < length3) {
                        aVar = this.d[i];
                        kotlin.jvm.internal.i.c(aVar);
                        if (kotlin.jvm.internal.i.a(aVar.b, asciiLowercase)) {
                            aVar2 = this.d[i];
                            kotlin.jvm.internal.i.c(aVar2);
                            if (kotlin.jvm.internal.i.a(aVar2.c, byteString)) {
                                length2 = b.a.length + (i - this.e);
                                break;
                            } else if (length == -1) {
                                length = (i - this.e) + b.a.length;
                            }
                        }
                    }
                }
                if (length2 != -1) {
                    e(length2, 127, 128);
                } else if (length == -1) {
                    this.h.q0(64);
                    c(asciiLowercase);
                    c(byteString);
                    b(aVar3);
                } else if (asciiLowercase.startsWith(az1.a.d)) {
                    e(length, 63, 64);
                    c(byteString);
                    b(aVar3);
                } else {
                    e(length, 63, 64);
                    c(byteString);
                    b(aVar3);
                }
            }
        }

        public final void e(int i, int i2, int i3) {
            gz1.g gVar = this.h;
            if (i < i2) {
                gVar.q0(i | i3);
                return;
            }
            gVar.q0(i3 | i2);
            int i4 = i - i2;
            while (i4 >= 128) {
                gVar.q0(128 | (i4 & 127));
                i4 >>>= 7;
            }
            gVar.q0(i4);
        }
    }

    static {
        az1.a aVar = new az1.a("", az1.a.i);
        ByteString byteString = az1.a.f;
        az1.a aVar2 = new az1.a("GET", byteString);
        az1.a aVar3 = new az1.a("POST", byteString);
        ByteString byteString2 = az1.a.g;
        az1.a aVar4 = new az1.a("/", byteString2);
        az1.a aVar5 = new az1.a("/index.html", byteString2);
        ByteString byteString3 = az1.a.h;
        az1.a aVar6 = new az1.a(OConstant.HTTP, byteString3);
        az1.a aVar7 = new az1.a(OConstant.HTTPS, byteString3);
        ByteString byteString4 = az1.a.e;
        az1.a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, new az1.a("200", byteString4), new az1.a("204", byteString4), new az1.a("206", byteString4), new az1.a("304", byteString4), new az1.a("400", byteString4), new az1.a("404", byteString4), new az1.a("500", byteString4), new az1.a("accept-charset", ""), new az1.a("accept-encoding", "gzip, deflate"), new az1.a("accept-language", ""), new az1.a("accept-ranges", ""), new az1.a("accept", ""), new az1.a("access-control-allow-origin", ""), new az1.a("age", ""), new az1.a("allow", ""), new az1.a("authorization", ""), new az1.a("cache-control", ""), new az1.a("content-disposition", ""), new az1.a("content-encoding", ""), new az1.a("content-language", ""), new az1.a("content-length", ""), new az1.a("content-location", ""), new az1.a("content-range", ""), new az1.a("content-type", ""), new az1.a("cookie", ""), new az1.a("date", ""), new az1.a("etag", ""), new az1.a("expect", ""), new az1.a("expires", ""), new az1.a("from", ""), new az1.a("host", ""), new az1.a("if-match", ""), new az1.a("if-modified-since", ""), new az1.a("if-none-match", ""), new az1.a("if-range", ""), new az1.a("if-unmodified-since", ""), new az1.a("last-modified", ""), new az1.a("link", ""), new az1.a("location", ""), new az1.a("max-forwards", ""), new az1.a("proxy-authenticate", ""), new az1.a("proxy-authorization", ""), new az1.a("range", ""), new az1.a(MtopJSBridge.MtopJSParam.REFERER, ""), new az1.a("refresh", ""), new az1.a("retry-after", ""), new az1.a("server", ""), new az1.a("set-cookie", ""), new az1.a("strict-transport-security", ""), new az1.a("transfer-encoding", ""), new az1.a(MtopJSBridge.MtopJSParam.USER_AGENT, ""), new az1.a("vary", ""), new az1.a("via", ""), new az1.a("www-authenticate", "")};
        a = aVarArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        for (int i = 0; i < 61; i++) {
            if (!linkedHashMap.containsKey(aVarArr[i].b)) {
                linkedHashMap.put(aVarArr[i].b, Integer.valueOf(i));
            }
        }
        Map<ByteString, Integer> mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        kotlin.jvm.internal.i.e(mapUnmodifiableMap, "Collections.unmodifiableMap(result)");
        b = mapUnmodifiableMap;
    }

    @NotNull
    public static void a(@NotNull ByteString name) throws IOException {
        kotlin.jvm.internal.i.f(name, "name");
        int size = name.size();
        for (int i = 0; i < size; i++) {
            byte b2 = (byte) 65;
            byte b3 = (byte) 90;
            byte b4 = name.getByte(i);
            if (b2 <= b4 && b3 >= b4) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + name.utf8());
            }
        }
    }
}
