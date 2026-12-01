package com.airbnb.lottie.parser.moshi;

import android.taobao.windvane.extra.uc.v;
import gz1.g;
import gz1.u;
import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import okio.ByteString;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class JsonReader implements Closeable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f6528e = new String[128];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f6530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String[] f6531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f6532d;

    public enum Token {
        BEGIN_ARRAY,
        END_ARRAY,
        BEGIN_OBJECT,
        END_OBJECT,
        NAME,
        STRING,
        NUMBER,
        BOOLEAN,
        NULL,
        END_DOCUMENT
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String[] f6533a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final u f6534b;

        public a(String[] strArr, u uVar) {
            this.f6533a = strArr;
            this.f6534b = uVar;
        }

        /* JADX WARN: Code duplicated, block: B:19:0x003a A[Catch: IOException -> 0x0070, TryCatch #0 {IOException -> 0x0070, blocks: (B:2:0x0000, B:3:0x000a, B:5:0x000d, B:7:0x001e, B:9:0x0026, B:21:0x0042, B:19:0x003a, B:20:0x003d, B:23:0x0047, B:24:0x004a, B:25:0x005b), top: B:30:0x0000 }] */
        public static a a(String... strArr) {
            String str;
            try {
                ByteString[] byteStringArr = new ByteString[strArr.length];
                g gVar = new g();
                for (int i10 = 0; i10 < strArr.length; i10++) {
                    String str2 = strArr[i10];
                    String[] strArr2 = JsonReader.f6528e;
                    gVar.q0(34);
                    int length = str2.length();
                    int i11 = 0;
                    for (int i12 = 0; i12 < length; i12++) {
                        char cCharAt = str2.charAt(i12);
                        if (cCharAt < 128) {
                            str = strArr2[cCharAt];
                            if (str != null) {
                                if (i11 < i12) {
                                    gVar.v0(i11, i12, str2);
                                }
                                gVar.w0(str);
                                i11 = i12 + 1;
                            }
                        } else {
                            if (cCharAt == 8232) {
                                str = "\\u2028";
                            } else if (cCharAt == 8233) {
                                str = "\\u2029";
                            }
                            if (i11 < i12) {
                                gVar.v0(i11, i12, str2);
                            }
                            gVar.w0(str);
                            i11 = i12 + 1;
                        }
                    }
                    if (i11 < length) {
                        gVar.v0(i11, length, str2);
                    }
                    gVar.q0(34);
                    gVar.B();
                    byteStringArr[i10] = gVar.G(gVar.b);
                }
                String[] strArr3 = (String[]) strArr.clone();
                u.c.getClass();
                return new a(strArr3, u.a.b(byteStringArr));
            } catch (IOException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            f6528e[i10] = String.format("\\u%04x", Integer.valueOf(i10));
        }
        String[] strArr = f6528e;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    public abstract String A() throws IOException;

    public abstract Token B() throws IOException;

    public final void C(int i10) {
        int i11 = this.f6529a;
        int[] iArr = this.f6530b;
        if (i11 == iArr.length) {
            if (i11 == 256) {
                throw new JsonDataException("Nesting too deep at " + n());
            }
            this.f6530b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f6531c;
            this.f6531c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.f6532d;
            this.f6532d = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f6530b;
        int i12 = this.f6529a;
        this.f6529a = i12 + 1;
        iArr3[i12] = i10;
    }

    public abstract int E(a aVar) throws IOException;

    public abstract void F() throws IOException;

    public abstract void G() throws IOException;

    public final void S(String str) throws JsonEncodingException {
        StringBuilder sbB = v.b(str, " at path ");
        sbB.append(n());
        throw new JsonEncodingException(sbB.toString());
    }

    public abstract void f() throws IOException;

    public abstract void h() throws IOException;

    public abstract void i() throws IOException;

    public abstract void k() throws IOException;

    public final String n() {
        int i10 = this.f6529a;
        int[] iArr = this.f6530b;
        String[] strArr = this.f6531c;
        int[] iArr2 = this.f6532d;
        StringBuilder sb2 = new StringBuilder("$");
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = iArr[i11];
            if (i12 == 1 || i12 == 2) {
                sb2.append('[');
                sb2.append(iArr2[i11]);
                sb2.append(']');
            } else if (i12 == 3 || i12 == 4 || i12 == 5) {
                sb2.append('.');
                String str = strArr[i11];
                if (str != null) {
                    sb2.append(str);
                }
            }
        }
        return sb2.toString();
    }

    public abstract boolean r() throws IOException;

    public abstract boolean s() throws IOException;

    public abstract double y() throws IOException;

    public abstract int z() throws IOException;
}
