package wy1;

import gz1.d0;
import gz1.g;
import gz1.j;
import gz1.u;
import gz1.y;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.Field;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.collections.r;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.i;
import kotlin.text.Regex;
import kotlin.text.w;
import okhttp3.c0;
import okhttp3.e0;
import okhttp3.f0;
import okhttp3.s;
import okhttp3.t;
import okhttp3.x;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@JvmName(name = "Util")
public final class d {

    @JvmField
    @NotNull
    public static final byte[] a;

    @JvmField
    @NotNull
    public static final s b;

    @JvmField
    @NotNull
    public static final f0 c;
    public static final u d;

    @JvmField
    @NotNull
    public static final TimeZone e;
    public static final Regex f;

    @JvmField
    @NotNull
    public static final String g;

    static {
        byte[] bArr = new byte[0];
        a = bArr;
        s.b.getClass();
        b = s.b.c(new String[0]);
        e0.b.getClass();
        g gVar = new g();
        gVar.p0(bArr, 0, 0);
        c = new f0(gVar, null, 0);
        c0.a.getClass();
        c0.a.b(bArr, null, 0);
        u.a aVar = u.c;
        ByteString.INSTANCE.getClass();
        ByteString[] byteStringArr = {ByteString.Companion.b("efbbbf"), ByteString.Companion.b("feff"), ByteString.Companion.b("fffe"), ByteString.Companion.b("0000ffff"), ByteString.Companion.b("ffff0000")};
        aVar.getClass();
        d = u.a.b(byteStringArr);
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        i.c(timeZone);
        e = timeZone;
        f = new Regex("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        g = w.J(w.I(x.class.getName(), "okhttp3."), "Client");
    }

    public static final boolean a(@NotNull t canReuseConnectionFor, @NotNull t other) {
        i.f(canReuseConnectionFor, "$this$canReuseConnectionFor");
        i.f(other, "other");
        return i.a(canReuseConnectionFor.e, other.e) && canReuseConnectionFor.f == other.f && i.a(canReuseConnectionFor.b, other.b);
    }

    public static final int b(long j, @Nullable TimeUnit timeUnit) {
        if (j < 0) {
            throw new IllegalStateException("timeout".concat(" < 0").toString());
        }
        if (timeUnit == null) {
            throw new IllegalStateException("unit == null");
        }
        long millis = timeUnit.toMillis(j);
        if (millis > Integer.MAX_VALUE) {
            throw new IllegalArgumentException("timeout".concat(" too large.").toString());
        }
        if (millis != 0 || j <= 0) {
            return (int) millis;
        }
        throw new IllegalArgumentException("timeout".concat(" too small.").toString());
    }

    public static final void c(@NotNull Closeable closeQuietly) {
        i.f(closeQuietly, "$this$closeQuietly");
        try {
            closeQuietly.close();
        } catch (RuntimeException e2) {
            throw e2;
        } catch (Exception unused) {
        }
    }

    public static final void d(@NotNull Socket closeQuietly) {
        i.f(closeQuietly, "$this$closeQuietly");
        try {
            closeQuietly.close();
        } catch (AssertionError e2) {
            throw e2;
        } catch (RuntimeException e3) {
            throw e3;
        } catch (Exception unused) {
        }
    }

    public static final int e(int i, int i2, @NotNull String delimiterOffset, @NotNull String str) {
        i.f(delimiterOffset, "$this$delimiterOffset");
        while (i < i2) {
            if (w.v(str, delimiterOffset.charAt(i))) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int f(@NotNull String delimiterOffset, int i, char c2, int i2) {
        i.f(delimiterOffset, "$this$delimiterOffset");
        while (i < i2) {
            if (delimiterOffset.charAt(i) == c2) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final boolean g(@NotNull d0 d0Var) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        i.f(timeUnit, "timeUnit");
        try {
            return t(d0Var, 100);
        } catch (IOException unused) {
            return false;
        }
    }

    @NotNull
    public static final String h(@NotNull String format, @NotNull Object... objArr) {
        i.f(format, "format");
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    public static final boolean i(@NotNull String[] hasIntersection, @Nullable String[] strArr, @NotNull Comparator<? super String> comparator) {
        i.f(hasIntersection, "$this$hasIntersection");
        i.f(comparator, "comparator");
        if (hasIntersection.length != 0 && strArr != null && strArr.length != 0) {
            for (String str : hasIntersection) {
                for (String str2 : strArr) {
                    if (comparator.compare(str, str2) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final long j(@NotNull okhttp3.d0 d0Var) {
        String strA = d0Var.g.a("Content-Length");
        if (strA == null) {
            return -1L;
        }
        try {
            return Long.parseLong(strA);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    @SafeVarargs
    @NotNull
    public static final <T> List<T> k(@NotNull T... elements) {
        i.f(elements, "elements");
        Object[] objArr = (Object[]) elements.clone();
        List<T> listUnmodifiableList = Collections.unmodifiableList(r.g(Arrays.copyOf(objArr, objArr.length)));
        i.e(listUnmodifiableList, "Collections.unmodifiable…istOf(*elements.clone()))");
        return listUnmodifiableList;
    }

    public static final int l(@NotNull String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (i.h(cCharAt, 31) <= 0 || i.h(cCharAt, 127) >= 0) {
                return i;
            }
        }
        return -1;
    }

    public static final int m(int i, int i2, @NotNull String indexOfFirstNonAsciiWhitespace) {
        i.f(indexOfFirstNonAsciiWhitespace, "$this$indexOfFirstNonAsciiWhitespace");
        while (i < i2) {
            char cCharAt = indexOfFirstNonAsciiWhitespace.charAt(i);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int n(int i, int i2, @NotNull String indexOfLastNonAsciiWhitespace) {
        i.f(indexOfLastNonAsciiWhitespace, "$this$indexOfLastNonAsciiWhitespace");
        int i3 = i2 - 1;
        if (i3 >= i) {
            while (true) {
                char cCharAt = indexOfLastNonAsciiWhitespace.charAt(i3);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i3 + 1;
                }
                if (i3 == i) {
                    break;
                }
                i3--;
            }
        }
        return i;
    }

    @NotNull
    public static final String[] o(@NotNull String[] strArr, @NotNull String[] other, @NotNull Comparator<? super String> comparator) {
        i.f(other, "other");
        i.f(comparator, "comparator");
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            for (String str2 : other) {
                if (comparator.compare(str, str2) == 0) {
                    arrayList.add(str);
                    break;
                }
            }
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return (String[]) array;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public static final int p(char c2) {
        if ('0' <= c2 && '9' >= c2) {
            return c2 - '0';
        }
        if ('a' <= c2 && 'f' >= c2) {
            return c2 - 'W';
        }
        if ('A' <= c2 && 'F' >= c2) {
            return c2 - '7';
        }
        return -1;
    }

    @NotNull
    public static final Charset q(@NotNull j readBomAsCharset, @NotNull Charset charset) throws IOException {
        i.f(readBomAsCharset, "$this$readBomAsCharset");
        i.f(charset, "default");
        int iP = readBomAsCharset.P(d);
        if (iP == -1) {
            return charset;
        }
        if (iP == 0) {
            Charset UTF_8 = StandardCharsets.UTF_8;
            i.e(UTF_8, "UTF_8");
            return UTF_8;
        }
        if (iP == 1) {
            Charset UTF_16BE = StandardCharsets.UTF_16BE;
            i.e(UTF_16BE, "UTF_16BE");
            return UTF_16BE;
        }
        if (iP == 2) {
            Charset UTF_16LE = StandardCharsets.UTF_16LE;
            i.e(UTF_16LE, "UTF_16LE");
            return UTF_16LE;
        }
        if (iP == 3) {
            kotlin.text.d.a.getClass();
            Charset charset2 = kotlin.text.d.e;
            if (charset2 != null) {
                return charset2;
            }
            Charset charsetForName = Charset.forName("UTF-32BE");
            i.e(charsetForName, "forName(...)");
            kotlin.text.d.e = charsetForName;
            return charsetForName;
        }
        if (iP != 4) {
            throw new AssertionError();
        }
        kotlin.text.d.a.getClass();
        Charset charset3 = kotlin.text.d.d;
        if (charset3 != null) {
            return charset3;
        }
        Charset charsetForName2 = Charset.forName("UTF-32LE");
        i.e(charsetForName2, "forName(...)");
        kotlin.text.d.d = charsetForName2;
        return charsetForName2;
    }

    @Nullable
    public static final Object r(@NotNull Class fieldType, @NotNull Object obj, @NotNull String str) throws IllegalAccessException {
        Object objR;
        i.f(fieldType, "fieldType");
        Class<?> superclass = obj.getClass();
        while (true) {
            Object objCast = null;
            if (superclass.equals(Object.class)) {
                if (str.equals("delegate") || (objR = r(Object.class, obj, "delegate")) == null) {
                    return null;
                }
                return r(fieldType, objR, str);
            }
            try {
                Field field = superclass.getDeclaredField(str);
                i.e(field, "field");
                field.setAccessible(true);
                Object obj2 = field.get(obj);
                if (fieldType.isInstance(obj2)) {
                    objCast = fieldType.cast(obj2);
                }
                return objCast;
            } catch (NoSuchFieldException unused) {
                superclass = superclass.getSuperclass();
                i.e(superclass, "c.superclass");
            }
        }
    }

    public static final int s(@NotNull y readMedium) throws IOException {
        i.f(readMedium, "$this$readMedium");
        return (readMedium.n() & 255) | ((readMedium.n() & 255) << 16) | ((readMedium.n() & 255) << 8);
    }

    public static final boolean t(@NotNull d0 d0Var, int i) throws IOException {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        i.f(timeUnit, "timeUnit");
        long jNanoTime = System.nanoTime();
        long jC = d0Var.d().e() ? d0Var.d().c() - jNanoTime : Long.MAX_VALUE;
        d0Var.d().d(Math.min(jC, timeUnit.toNanos(i)) + jNanoTime);
        try {
            g gVar = new g();
            while (d0Var.v(gVar, 8192L) != -1) {
                gVar.f();
            }
            if (jC == Long.MAX_VALUE) {
                d0Var.d().a();
                return true;
            }
            d0Var.d().d(jNanoTime + jC);
            return true;
        } catch (InterruptedIOException unused) {
            if (jC == Long.MAX_VALUE) {
                d0Var.d().a();
                return false;
            }
            d0Var.d().d(jNanoTime + jC);
            return false;
        } catch (Throwable th) {
            if (jC == Long.MAX_VALUE) {
                d0Var.d().a();
            } else {
                d0Var.d().d(jNanoTime + jC);
            }
            throw th;
        }
    }

    @NotNull
    public static final s u(@NotNull List<az1.a> toHeaders) {
        i.f(toHeaders, "$this$toHeaders");
        s.a aVar = new s.a();
        for (az1.a aVar2 : toHeaders) {
            aVar.c(aVar2.b.utf8(), aVar2.c.utf8());
        }
        return aVar.d();
    }

    @NotNull
    public static final String v(@NotNull t toHostHeader, boolean z) {
        i.f(toHostHeader, "$this$toHostHeader");
        String strC = toHostHeader.e;
        if (w.u(strC, ":", false)) {
            strC = androidx.room.j.c(']', "[", strC);
        }
        int i = toHostHeader.f;
        if (!z) {
            t.l.getClass();
            if (i == t.b.b(toHostHeader.b)) {
                return strC;
            }
        }
        return strC + ':' + i;
    }

    @NotNull
    public static final <T> List<T> w(@NotNull List<? extends T> toImmutableList) {
        i.f(toImmutableList, "$this$toImmutableList");
        List<T> listUnmodifiableList = Collections.unmodifiableList(kotlin.collections.y.j0(toImmutableList));
        i.e(listUnmodifiableList, "Collections.unmodifiableList(toMutableList())");
        return listUnmodifiableList;
    }

    public static final int x(int i, @Nullable String str) {
        if (str != null) {
            try {
                long j = Long.parseLong(str);
                if (j > Integer.MAX_VALUE) {
                    return Integer.MAX_VALUE;
                }
                if (j < 0) {
                    return 0;
                }
                return (int) j;
            } catch (NumberFormatException unused) {
            }
        }
        return i;
    }

    @NotNull
    public static final String y(int i, int i2, @NotNull String str) {
        int iM = m(i, i2, str);
        String strSubstring = str.substring(iM, n(iM, i2, str));
        i.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    @NotNull
    public static final void z(@NotNull IOException withSuppressed, @NotNull List suppressed) {
        i.f(withSuppressed, "$this$withSuppressed");
        i.f(suppressed, "suppressed");
        if (suppressed.size() > 1) {
            System.out.println(suppressed);
        }
        Iterator it = suppressed.iterator();
        while (it.hasNext()) {
            kotlin.b.a(withSuppressed, (Exception) it.next());
        }
    }
}
