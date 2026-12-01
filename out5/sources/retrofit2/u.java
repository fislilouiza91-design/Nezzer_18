package retrofit2;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;
import okhttp3.c0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class u<T> {

    public static final class a<T> extends u<T> {
        public final Method a;
        public final int b;
        public final retrofit2.h<T, c0> c;

        public a(Method method, int i, retrofit2.h<T, c0> hVar) {
            this.a = method;
            this.b = i;
            this.c = hVar;
        }

        @Override // retrofit2.u
        public final void a(x xVar, @Nullable T t) {
            Method method = this.a;
            int i = this.b;
            if (t == null) {
                throw b0.j(method, i, "Body parameter value must not be null.", new Object[0]);
            }
            try {
                xVar.k = this.c.a(t);
            } catch (IOException e) {
                throw b0.k(method, e, i, "Unable to convert " + t + " to RequestBody", new Object[0]);
            }
        }
    }

    public static final class b<T> extends u<T> {
        public final String a;
        public final retrofit2.h<T, String> b;
        public final boolean c;

        public b(String str, retrofit2.h<T, String> hVar, boolean z) {
            Objects.requireNonNull(str, "name == null");
            this.a = str;
            this.b = hVar;
            this.c = z;
        }

        @Override // retrofit2.u
        public final void a(x xVar, @Nullable T t) throws IOException {
            String strA;
            if (t == null || (strA = this.b.a(t)) == null) {
                return;
            }
            xVar.a(this.a, strA, this.c);
        }
    }

    public static final class c<T> extends u<Map<String, T>> {
        public final Method a;
        public final int b;
        public final retrofit2.h<T, String> c;
        public final boolean d;

        public c(Method method, int i, retrofit2.h<T, String> hVar, boolean z) {
            this.a = method;
            this.b = i;
            this.c = hVar;
            this.d = z;
        }

        @Override // retrofit2.u
        public final void a(x xVar, @Nullable Object obj) throws IOException {
            Map map = (Map) obj;
            Method method = this.a;
            int i = this.b;
            if (map == null) {
                throw b0.j(method, i, "Field map was null.", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw b0.j(method, i, "Field map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value == null) {
                    throw b0.j(method, i, android.taobao.windvane.extra.uc.i.b("Field map contained null value for key '", str, "'."), new Object[0]);
                }
                retrofit2.h<T, String> hVar = this.c;
                String strA = hVar.a((T) value);
                if (strA == null) {
                    throw b0.j(method, i, "Field map value '" + value + "' converted to null by " + hVar.getClass().getName() + " for key '" + str + "'.", new Object[0]);
                }
                xVar.a(str, strA, this.d);
            }
        }
    }

    public static final class d<T> extends u<T> {
        public final String a;
        public final retrofit2.h<T, String> b;

        public d(String str, retrofit2.h<T, String> hVar) {
            Objects.requireNonNull(str, "name == null");
            this.a = str;
            this.b = hVar;
        }

        @Override // retrofit2.u
        public final void a(x xVar, @Nullable T t) throws IOException {
            String strA;
            if (t == null || (strA = this.b.a(t)) == null) {
                return;
            }
            xVar.b(this.a, strA);
        }
    }

    public static final class e<T> extends u<Map<String, T>> {
        public final Method a;
        public final int b;
        public final retrofit2.h<T, String> c;

        public e(Method method, int i, retrofit2.h<T, String> hVar) {
            this.a = method;
            this.b = i;
            this.c = hVar;
        }

        @Override // retrofit2.u
        public final void a(x xVar, @Nullable Object obj) throws IOException {
            Map map = (Map) obj;
            Method method = this.a;
            int i = this.b;
            if (map == null) {
                throw b0.j(method, i, "Header map was null.", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw b0.j(method, i, "Header map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value == null) {
                    throw b0.j(method, i, android.taobao.windvane.extra.uc.i.b("Header map contained null value for key '", str, "'."), new Object[0]);
                }
                xVar.b(str, this.c.a((T) value));
            }
        }
    }

    public static final class f extends u<okhttp3.s> {
        public final Method a;
        public final int b;

        public f(Method method, int i) {
            this.a = method;
            this.b = i;
        }

        @Override // retrofit2.u
        public final void a(x xVar, @Nullable okhttp3.s sVar) throws IOException {
            okhttp3.s sVar2 = sVar;
            if (sVar2 == null) {
                throw b0.j(this.a, this.b, "Headers parameter must not be null.", new Object[0]);
            }
            okhttp3.s.a aVar = xVar.f;
            aVar.getClass();
            int size = sVar2.size();
            for (int i = 0; i < size; i++) {
                aVar.c(sVar2.c(i), sVar2.j(i));
            }
        }
    }

    public static final class g<T> extends u<T> {
        public final Method a;
        public final int b;
        public final okhttp3.s c;
        public final retrofit2.h<T, c0> d;

        public g(Method method, int i, okhttp3.s sVar, retrofit2.h<T, c0> hVar) {
            this.a = method;
            this.b = i;
            this.c = sVar;
            this.d = hVar;
        }

        @Override // retrofit2.u
        public final void a(x xVar, @Nullable T t) {
            if (t == null) {
                return;
            }
            try {
                c0 body = this.d.a(t);
                okhttp3.s sVar = this.c;
                okhttp3.w.a aVar = xVar.i;
                aVar.getClass();
                kotlin.jvm.internal.i.f(body, "body");
                okhttp3.w.c.c.getClass();
                aVar.c.add(okhttp3.w.c.a.a(sVar, body));
            } catch (IOException e) {
                throw b0.j(this.a, this.b, "Unable to convert " + t + " to RequestBody", e);
            }
        }
    }

    public static final class h<T> extends u<Map<String, T>> {
        public final Method a;
        public final int b;
        public final retrofit2.h<T, c0> c;
        public final String d;

        public h(Method method, int i, retrofit2.h<T, c0> hVar, String str) {
            this.a = method;
            this.b = i;
            this.c = hVar;
            this.d = str;
        }

        @Override // retrofit2.u
        public final void a(x xVar, @Nullable Object obj) throws IOException, CloneNotSupportedException {
            Map map = (Map) obj;
            Method method = this.a;
            int i = this.b;
            if (map == null) {
                throw b0.j(method, i, "Part map was null.", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw b0.j(method, i, "Part map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value == null) {
                    throw b0.j(method, i, android.taobao.windvane.extra.uc.i.b("Part map contained null value for key '", str, "'."), new Object[0]);
                }
                String[] strArr = {"Content-Disposition", android.taobao.windvane.extra.uc.i.b("form-data; name=\"", str, "\""), "Content-Transfer-Encoding", this.d};
                okhttp3.s.b.getClass();
                okhttp3.s sVarC = okhttp3.s.b.c(strArr);
                c0 body = this.c.a((T) value);
                okhttp3.w.a aVar = xVar.i;
                aVar.getClass();
                kotlin.jvm.internal.i.f(body, "body");
                okhttp3.w.c.c.getClass();
                aVar.c.add(okhttp3.w.c.a.a(sVarC, body));
            }
        }
    }

    public static final class i<T> extends u<T> {
        public final Method a;
        public final int b;
        public final String c;
        public final retrofit2.h<T, String> d;
        public final boolean e;

        public i(Method method, int i, String str, retrofit2.h<T, String> hVar, boolean z) {
            this.a = method;
            this.b = i;
            Objects.requireNonNull(str, "name == null");
            this.c = str;
            this.d = hVar;
            this.e = z;
        }

        @Override // retrofit2.u
        public final void a(x xVar, @Nullable T t) throws IOException {
            String strJ0;
            String str = this.c;
            if (t == null) {
                throw b0.j(this.a, this.b, android.taobao.windvane.extra.uc.i.b("Path parameter \"", str, "\" value must not be null."), new Object[0]);
            }
            String strA = this.d.a(t);
            if (xVar.c == null) {
                throw new AssertionError();
            }
            int length = strA.length();
            int iCharCount = 0;
            while (true) {
                if (iCharCount >= length) {
                    strJ0 = strA;
                    break;
                }
                int iCodePointAt = strA.codePointAt(iCharCount);
                boolean z = this.e;
                int i = 47;
                int i2 = -1;
                if (iCodePointAt < 32 || iCodePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt) != -1 || (!z && (iCodePointAt == 47 || iCodePointAt == 37))) {
                    gz1.g gVar = new gz1.g();
                    gVar.v0(0, iCharCount, strA);
                    gz1.g gVar2 = null;
                    while (iCharCount < length) {
                        int iCodePointAt2 = strA.codePointAt(iCharCount);
                        if (!z || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                            if (iCodePointAt2 < 32 || iCodePointAt2 >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt2) != i2 || (!z && (iCodePointAt2 == i || iCodePointAt2 == 37))) {
                                if (gVar2 == null) {
                                    gVar2 = new gz1.g();
                                }
                                gVar2.x0(iCodePointAt2);
                                while (!gVar2.z()) {
                                    byte B = gVar2.B();
                                    gVar.q0(37);
                                    char[] cArr = x.l;
                                    gVar.q0(cArr[((B & 255) >> 4) & 15]);
                                    gVar.q0(cArr[B & 15]);
                                }
                            } else {
                                gVar.x0(iCodePointAt2);
                            }
                        }
                        iCharCount += Character.charCount(iCodePointAt2);
                        i = 47;
                        i2 = -1;
                    }
                    strJ0 = gVar.j0();
                    break;
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
            String strReplace = xVar.c.replace("{" + str + "}", strJ0);
            if (x.m.matcher(strReplace).matches()) {
                throw new IllegalArgumentException("@Path parameters shouldn't perform path traversal ('.' or '..'): ".concat(strA));
            }
            xVar.c = strReplace;
        }
    }

    public static final class j<T> extends u<T> {
        public final String a;
        public final retrofit2.h<T, String> b;
        public final boolean c;

        public j(String str, retrofit2.h<T, String> hVar, boolean z) {
            Objects.requireNonNull(str, "name == null");
            this.a = str;
            this.b = hVar;
            this.c = z;
        }

        @Override // retrofit2.u
        public final void a(x xVar, @Nullable T t) throws IOException {
            String strA;
            if (t == null || (strA = this.b.a(t)) == null) {
                return;
            }
            xVar.c(this.a, strA, this.c);
        }
    }

    public static final class k<T> extends u<Map<String, T>> {
        public final Method a;
        public final int b;
        public final retrofit2.h<T, String> c;
        public final boolean d;

        public k(Method method, int i, retrofit2.h<T, String> hVar, boolean z) {
            this.a = method;
            this.b = i;
            this.c = hVar;
            this.d = z;
        }

        @Override // retrofit2.u
        public final void a(x xVar, @Nullable Object obj) throws IOException {
            Map map = (Map) obj;
            Method method = this.a;
            int i = this.b;
            if (map == null) {
                throw b0.j(method, i, "Query map was null", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw b0.j(method, i, "Query map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value == null) {
                    throw b0.j(method, i, android.taobao.windvane.extra.uc.i.b("Query map contained null value for key '", str, "'."), new Object[0]);
                }
                retrofit2.h<T, String> hVar = this.c;
                String strA = hVar.a((T) value);
                if (strA == null) {
                    throw b0.j(method, i, "Query map value '" + value + "' converted to null by " + hVar.getClass().getName() + " for key '" + str + "'.", new Object[0]);
                }
                xVar.c(str, strA, this.d);
            }
        }
    }

    public static final class l<T> extends u<T> {
        public final retrofit2.h<T, String> a;
        public final boolean b;

        public l(retrofit2.h<T, String> hVar, boolean z) {
            this.a = hVar;
            this.b = z;
        }

        @Override // retrofit2.u
        public final void a(x xVar, @Nullable T t) throws IOException {
            if (t == null) {
                return;
            }
            xVar.c(this.a.a(t), null, this.b);
        }
    }

    public static final class m extends u<okhttp3.w.c> {
        public static final m a = new m();

        @Override // retrofit2.u
        public final void a(x xVar, @Nullable okhttp3.w.c cVar) throws IOException {
            okhttp3.w.c cVar2 = cVar;
            if (cVar2 != null) {
                okhttp3.w.a aVar = xVar.i;
                aVar.getClass();
                aVar.c.add(cVar2);
            }
        }
    }

    public static final class n extends u<Object> {
        public final Method a;
        public final int b;

        public n(Method method, int i) {
            this.a = method;
            this.b = i;
        }

        @Override // retrofit2.u
        public final void a(x xVar, @Nullable Object obj) {
            if (obj != null) {
                xVar.c = obj.toString();
            } else {
                throw b0.j(this.a, this.b, "@Url parameter is null.", new Object[0]);
            }
        }
    }

    public static final class o<T> extends u<T> {
        public final Class<T> a;

        public o(Class<T> cls) {
            this.a = cls;
        }

        @Override // retrofit2.u
        public final void a(x xVar, @Nullable T t) {
            xVar.e.f(this.a, t);
        }
    }

    public abstract void a(x xVar, @Nullable T t) throws IOException;
}
