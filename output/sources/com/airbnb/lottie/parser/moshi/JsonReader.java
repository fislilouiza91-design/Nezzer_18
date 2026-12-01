package com.airbnb.lottie.parser.moshi;

import android.taobao.windvane.extra.uc.v;
import com.aliexpress.module.navigation.service.pojo.WeexUrlConvertRule;
import gz1.g;
import gz1.u;
import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import okio.ByteString;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class JsonReader implements Closeable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f8632e = new String[128];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f8634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String[] f8635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f8636d;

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
        public final String[] f8637a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final u f8638b;

        public a(String[] strArr, u uVar) {
            this.f8637a = strArr;
            this.f8638b = uVar;
        }

        /* JADX WARN: Code duplicated, block: B:19:0x003a A[Catch: IOException -> 0x0070, TryCatch #0 {IOException -> 0x0070, blocks: (B:2:0x0000, B:3:0x000a, B:5:0x000d, B:7:0x001e, B:9:0x0026, B:21:0x0042, B:19:0x003a, B:20:0x003d, B:23:0x0047, B:24:0x004a, B:25:0x005b), top: B:30:0x0000 }] */
        public static a a(String... strArr) {
            String str;
            try {
                ByteString[] byteStringArr = new ByteString[strArr.length];
                g gVar = new g();
                for (int i12 = 0; i12 < strArr.length; i12++) {
                    String str2 = strArr[i12];
                    String[] strArr2 = JsonReader.f8632e;
                    gVar.q0(34);
                    int length = str2.length();
                    int i13 = 0;
                    for (int i14 = 0; i14 < length; i14++) {
                        char cCharAt = str2.charAt(i14);
                        if (cCharAt < 128) {
                            str = strArr2[cCharAt];
                            if (str != null) {
                                if (i13 < i14) {
                                    gVar.v0(i13, i14, str2);
                                }
                                gVar.w0(str);
                                i13 = i14 + 1;
                            }
                        } else {
                            if (cCharAt == 8232) {
                                str = "\\u2028";
                            } else if (cCharAt == 8233) {
                                str = "\\u2029";
                            }
                            if (i13 < i14) {
                                gVar.v0(i13, i14, str2);
                            }
                            gVar.w0(str);
                            i13 = i14 + 1;
                        }
                    }
                    if (i13 < length) {
                        gVar.v0(i13, length, str2);
                    }
                    gVar.q0(34);
                    gVar.B();
                    byteStringArr[i12] = gVar.G(gVar.f54220b);
                }
                String[] strArr3 = (String[]) strArr.clone();
                u.f54246c.getClass();
                return new a(strArr3, u.a.b(byteStringArr));
            } catch (IOException e12) {
                throw new AssertionError(e12);
            }
        }
    }

    static {
        for (int i12 = 0; i12 <= 31; i12++) {
            f8632e[i12] = String.format("\\u%04x", Integer.valueOf(i12));
        }
        String[] strArr = f8632e;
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

    public final void C(int i12) {
        int i13 = this.f8633a;
        int[] iArr = this.f8634b;
        if (i13 == iArr.length) {
            if (i13 == 256) {
                throw new JsonDataException("Nesting too deep at " + n());
            }
            this.f8634b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f8635c;
            this.f8635c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.f8636d;
            this.f8636d = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f8634b;
        int i14 = this.f8633a;
        this.f8633a = i14 + 1;
        iArr3[i14] = i12;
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
        int i12 = this.f8633a;
        int[] iArr = this.f8634b;
        String[] strArr = this.f8635c;
        int[] iArr2 = this.f8636d;
        StringBuilder sb2 = new StringBuilder(WeexUrlConvertRule.KEY_QUERY_PATH_VALUE);
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = iArr[i13];
            if (i14 == 1 || i14 == 2) {
                sb2.append('[');
                sb2.append(iArr2[i13]);
                sb2.append(']');
            } else if (i14 == 3 || i14 == 4 || i14 == 5) {
                sb2.append('.');
                String str = strArr[i13];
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
