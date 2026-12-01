package okhttp3;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e {
    public static final b n = new b();
    public final boolean a;
    public final boolean b;
    public final int c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final int h;
    public final int i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public String m;

    public static final class a {
        public boolean a;
        public boolean b;
        public int c = -1;
        public boolean d;

        @NotNull
        public final e a() {
            return new e(this.a, this.b, -1, -1, false, false, false, this.c, -1, this.d, false, false, null);
        }
    }

    public static final class b {
        /* JADX WARN: Code duplicated, block: B:110:0x01a8 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:111:0x0062 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:112:0x0068 A[EDGE_INSN: B:112:0x0068->B:22:0x0068 BREAK  A[LOOP:2: B:16:0x004a->B:20:0x005b], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:15:0x0043  */
        /* JADX WARN: Code duplicated, block: B:17:0x004c  */
        /* JADX WARN: Code duplicated, block: B:20:0x005b A[LOOP:2: B:16:0x004a->B:20:0x005b, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:51:0x0107  */
        /* JADX WARN: Code duplicated, block: B:54:0x0113  */
        /* JADX WARN: Code duplicated, block: B:55:0x0117  */
        /* JADX WARN: Code duplicated, block: B:57:0x011f  */
        /* JADX WARN: Code duplicated, block: B:58:0x0123  */
        /* JADX WARN: Code duplicated, block: B:60:0x012b  */
        /* JADX WARN: Code duplicated, block: B:61:0x0133  */
        /* JADX WARN: Code duplicated, block: B:63:0x013c  */
        /* JADX WARN: Code duplicated, block: B:64:0x0143  */
        /* JADX WARN: Code duplicated, block: B:66:0x014b  */
        /* JADX WARN: Code duplicated, block: B:67:0x014e  */
        /* JADX WARN: Code duplicated, block: B:69:0x0156  */
        /* JADX WARN: Code duplicated, block: B:70:0x0159  */
        /* JADX WARN: Code duplicated, block: B:72:0x0161  */
        /* JADX WARN: Code duplicated, block: B:73:0x0164  */
        /* JADX WARN: Code duplicated, block: B:75:0x016c  */
        /* JADX WARN: Code duplicated, block: B:76:0x0177  */
        /* JADX WARN: Code duplicated, block: B:78:0x017f  */
        /* JADX WARN: Code duplicated, block: B:79:0x0187  */
        /* JADX WARN: Code duplicated, block: B:81:0x0190  */
        /* JADX WARN: Code duplicated, block: B:82:0x0193  */
        /* JADX WARN: Code duplicated, block: B:84:0x019b  */
        /* JADX WARN: Code duplicated, block: B:85:0x019e  */
        /* JADX WARN: Code duplicated, block: B:87:0x01a6  */
        @JvmStatic
        @NotNull
        public static e a(@NotNull s sVar) {
            int i;
            int length;
            int length2;
            int i2;
            String string;
            String strSubstring;
            int length3;
            s sVar2 = sVar;
            int size = sVar2.size();
            boolean z = true;
            int i3 = 0;
            boolean z2 = true;
            String str = null;
            boolean z3 = false;
            boolean z4 = false;
            int iX = -1;
            int iX2 = -1;
            boolean z5 = false;
            boolean z6 = false;
            boolean z7 = false;
            int iX3 = -1;
            int iX4 = -1;
            boolean z8 = false;
            boolean z9 = false;
            boolean z10 = false;
            while (i3 < size) {
                String strC = sVar2.c(i3);
                String strJ = sVar2.j(i3);
                if (kotlin.text.t.m(strC, "Cache-Control", z)) {
                    if (str == null) {
                        str = strJ;
                    }
                    i = 0;
                    while (i < strJ.length()) {
                        length = strJ.length();
                        length2 = i;
                        while (true) {
                            if (length2 < length) {
                                i2 = size;
                                length2 = strJ.length();
                                break;
                            }
                            i2 = size;
                            if (kotlin.text.w.v("=,;", strJ.charAt(length2))) {
                                break;
                            }
                            length2++;
                            size = i2;
                        }
                        String strSubstring2 = strJ.substring(i, length2);
                        kotlin.jvm.internal.i.e(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        string = kotlin.text.w.X(strSubstring2).toString();
                        if (length2 != strJ.length() || strJ.charAt(length2) == ',' || strJ.charAt(length2) == ';') {
                            i = length2 + 1;
                            strSubstring = null;
                        } else {
                            int length4 = length2 + 1;
                            byte[] bArr = wy1.d.a;
                            int length5 = strJ.length();
                            while (true) {
                                if (length4 >= length5) {
                                    length4 = strJ.length();
                                    break;
                                }
                                char cCharAt = strJ.charAt(length4);
                                int i4 = length5;
                                if (cCharAt != ' ' && cCharAt != '\t') {
                                    break;
                                }
                                length4++;
                                length5 = i4;
                            }
                            if (length4 >= strJ.length() || strJ.charAt(length4) != '\"') {
                                int length6 = strJ.length();
                                int i5 = length4;
                                while (true) {
                                    if (i5 >= length6) {
                                        length3 = strJ.length();
                                        break;
                                    }
                                    int i6 = length6;
                                    int i7 = i5;
                                    if (kotlin.text.w.v(",;", strJ.charAt(i5))) {
                                        length3 = i7;
                                        break;
                                    }
                                    i5 = i7 + 1;
                                    length6 = i6;
                                }
                                String strSubstring3 = strJ.substring(length4, length3);
                                kotlin.jvm.internal.i.e(strSubstring3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                String string2 = kotlin.text.w.X(strSubstring3).toString();
                                i = length3;
                                strSubstring = string2;
                            } else {
                                int i8 = length4 + 1;
                                int iB = kotlin.text.w.B(strJ, '\"', i8, 4);
                                strSubstring = strJ.substring(i8, iB);
                                kotlin.jvm.internal.i.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                i = iB + 1;
                            }
                        }
                        if ("no-cache".equalsIgnoreCase(string)) {
                            z3 = true;
                        } else if ("no-store".equalsIgnoreCase(string)) {
                            z4 = true;
                        } else if ("max-age".equalsIgnoreCase(string)) {
                            iX = wy1.d.x(-1, strSubstring);
                        } else if ("s-maxage".equalsIgnoreCase(string)) {
                            iX2 = wy1.d.x(-1, strSubstring);
                        } else if ("private".equalsIgnoreCase(string)) {
                            z5 = true;
                        } else if ("public".equalsIgnoreCase(string)) {
                            z6 = true;
                        } else if ("must-revalidate".equalsIgnoreCase(string)) {
                            z7 = true;
                        } else if ("max-stale".equalsIgnoreCase(string)) {
                            iX3 = wy1.d.x(Integer.MAX_VALUE, strSubstring);
                        } else if ("min-fresh".equalsIgnoreCase(string)) {
                            iX4 = wy1.d.x(-1, strSubstring);
                        } else if ("only-if-cached".equalsIgnoreCase(string)) {
                            z8 = true;
                        } else if ("no-transform".equalsIgnoreCase(string)) {
                            z9 = true;
                        } else if ("immutable".equalsIgnoreCase(string)) {
                            z10 = true;
                        }
                        size = i2;
                    }
                    i3++;
                    sVar2 = sVar;
                    size = size;
                    z = true;
                } else {
                    if (kotlin.text.t.m(strC, "Pragma", z)) {
                    }
                    i3++;
                    sVar2 = sVar;
                    size = size;
                    z = true;
                }
                z2 = false;
                i = 0;
                while (i < strJ.length()) {
                    length = strJ.length();
                    length2 = i;
                    while (true) {
                        if (length2 < length) {
                            i2 = size;
                            length2 = strJ.length();
                            break;
                        }
                        i2 = size;
                        if (kotlin.text.w.v("=,;", strJ.charAt(length2))) {
                            break;
                            break;
                        }
                        length2++;
                        size = i2;
                    }
                    String strSubstring4 = strJ.substring(i, length2);
                    kotlin.jvm.internal.i.e(strSubstring4, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    string = kotlin.text.w.X(strSubstring4).toString();
                    if (length2 != strJ.length()) {
                        i = length2 + 1;
                        strSubstring = null;
                    } else {
                        i = length2 + 1;
                        strSubstring = null;
                    }
                    if ("no-cache".equalsIgnoreCase(string)) {
                        z3 = true;
                    } else if ("no-store".equalsIgnoreCase(string)) {
                        z4 = true;
                    } else if ("max-age".equalsIgnoreCase(string)) {
                        iX = wy1.d.x(-1, strSubstring);
                    } else if ("s-maxage".equalsIgnoreCase(string)) {
                        iX2 = wy1.d.x(-1, strSubstring);
                    } else if ("private".equalsIgnoreCase(string)) {
                        z5 = true;
                    } else if ("public".equalsIgnoreCase(string)) {
                        z6 = true;
                    } else if ("must-revalidate".equalsIgnoreCase(string)) {
                        z7 = true;
                    } else if ("max-stale".equalsIgnoreCase(string)) {
                        iX3 = wy1.d.x(Integer.MAX_VALUE, strSubstring);
                    } else if ("min-fresh".equalsIgnoreCase(string)) {
                        iX4 = wy1.d.x(-1, strSubstring);
                    } else if ("only-if-cached".equalsIgnoreCase(string)) {
                        z8 = true;
                    } else if ("no-transform".equalsIgnoreCase(string)) {
                        z9 = true;
                    } else if ("immutable".equalsIgnoreCase(string)) {
                        z10 = true;
                    }
                    size = i2;
                }
                i3++;
                sVar2 = sVar;
                size = size;
                z = true;
            }
            return new e(z3, z4, iX, iX2, z5, z6, z7, iX3, iX4, z8, z9, z10, !z2 ? null : str);
        }
    }

    static {
        a aVar = new a();
        aVar.a = true;
        aVar.a();
        a aVar2 = new a();
        aVar2.d = true;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        kotlin.jvm.internal.i.f(timeUnit, "timeUnit");
        long j = Integer.MAX_VALUE;
        long seconds = timeUnit.toSeconds(j);
        aVar2.c = seconds <= j ? (int) seconds : Integer.MAX_VALUE;
        aVar2.a();
    }

    public e(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, String str) {
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = i2;
        this.e = z3;
        this.f = z4;
        this.g = z5;
        this.h = i3;
        this.i = i4;
        this.j = z6;
        this.k = z7;
        this.l = z8;
        this.m = str;
    }

    @NotNull
    public final String toString() {
        String str = this.m;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        if (this.a) {
            sb.append("no-cache, ");
        }
        if (this.b) {
            sb.append("no-store, ");
        }
        int i = this.c;
        if (i != -1) {
            sb.append("max-age=");
            sb.append(i);
            sb.append(", ");
        }
        int i2 = this.d;
        if (i2 != -1) {
            sb.append("s-maxage=");
            sb.append(i2);
            sb.append(", ");
        }
        if (this.e) {
            sb.append("private, ");
        }
        if (this.f) {
            sb.append("public, ");
        }
        if (this.g) {
            sb.append("must-revalidate, ");
        }
        int i3 = this.h;
        if (i3 != -1) {
            sb.append("max-stale=");
            sb.append(i3);
            sb.append(", ");
        }
        int i4 = this.i;
        if (i4 != -1) {
            sb.append("min-fresh=");
            sb.append(i4);
            sb.append(", ");
        }
        if (this.j) {
            sb.append("only-if-cached, ");
        }
        if (this.k) {
            sb.append("no-transform, ");
        }
        if (this.l) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        sb.delete(sb.length() - 2, sb.length());
        String string = sb.toString();
        kotlin.jvm.internal.i.e(string, "StringBuilder().apply(builderAction).toString()");
        this.m = string;
        return string;
    }
}
