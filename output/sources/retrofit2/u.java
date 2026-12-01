package retrofit2;

import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;
import okhttp3.c0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class u<T> {

    public static final class a<T> extends u<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f67276a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f67277b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final retrofit2.h<T, c0> f67278c;

        public a(Method method, int i12, retrofit2.h<T, c0> hVar) {
            this.f67276a = method;
            this.f67277b = i12;
            this.f67278c = hVar;
        }

        @Override // retrofit2.u
        public final void a(x xVar, @Nullable T t7) {
            Method method = this.f67276a;
            int i12 = this.f67277b;
            if (t7 == null) {
                throw b0.j(method, i12, "Body parameter value must not be null.", new Object[0]);
            }
            try {
                xVar.f67335k = this.f67278c.a(t7);
            } catch (IOException e12) {
                throw b0.k(method, e12, i12, "Unable to convert " + t7 + " to RequestBody", new Object[0]);
            }
        }
    }

    public static final class b<T> extends u<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f67279a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final retrofit2.h<T, String> f67280b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f67281c;

        public b(String str, retrofit2.h<T, String> hVar, boolean z12) {
            Objects.requireNonNull(str, "name == null");
            this.f67279a = str;
            this.f67280b = hVar;
            this.f67281c = z12;
        }

        @Override // retrofit2.u
        public final void a(x xVar, @Nullable T t7) throws IOException {
            String strA;
            if (t7 == null || (strA = this.f67280b.a(t7)) == null) {
                return;
            }
            xVar.a(this.f67279a, strA, this.f67281c);
        }
    }

    public static final class c<T> extends u<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f67282a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f67283b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final retrofit2.h<T, String> f67284c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f67285d;

        public c(Method method, int i12, retrofit2.h<T, String> hVar, boolean z12) {
            this.f67282a = method;
            this.f67283b = i12;
            this.f67284c = hVar;
            this.f67285d = z12;
        }

        @Override // retrofit2.u
        public final void a(x xVar, @Nullable Object obj) throws IOException {
            Map map = (Map) obj;
            Method method = this.f67282a;
            int i12 = this.f67283b;
            if (map == null) {
                throw b0.j(method, i12, "Field map was null.", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw b0.j(method, i12, "Field map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value == null) {
                    throw b0.j(method, i12, android.taobao.windvane.extra.uc.i.b("Field map contained null value for key '", str, "'."), new Object[0]);
                }
                retrofit2.h<T, String> hVar = this.f67284c;
                String strA = hVar.a((T) value);
                if (strA == null) {
                    throw b0.j(method, i12, "Field map value '" + value + "' converted to null by " + hVar.getClass().getName() + " for key '" + str + "'.", new Object[0]);
                }
                xVar.a(str, strA, this.f67285d);
            }
        }
    }

    public static final class d<T> extends u<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f67286a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final retrofit2.h<T, String> f67287b;

        public d(String str, retrofit2.h<T, String> hVar) {
            Objects.requireNonNull(str, "name == null");
            this.f67286a = str;
            this.f67287b = hVar;
        }

        @Override // retrofit2.u
        public final void a(x xVar, @Nullable T t7) throws IOException {
            String strA;
            if (t7 == null || (strA = this.f67287b.a(t7)) == null) {
                return;
            }
            xVar.b(this.f67286a, strA);
        }
    }

    public static final class e<T> extends u<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f67288a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f67289b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final retrofit2.h<T, String> f67290c;

        public e(Method method, int i12, retrofit2.h<T, String> hVar) {
            this.f67288a = method;
            this.f67289b = i12;
            this.f67290c = hVar;
        }

        @Override // retrofit2.u
        public final void a(x xVar, @Nullable Object obj) throws IOException {
            Map map = (Map) obj;
            Method method = this.f67288a;
            int i12 = this.f67289b;
            if (map == null) {
                throw b0.j(method, i12, "Header map was null.", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw b0.j(method, i12, "Header map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value == null) {
                    throw b0.j(method, i12, android.taobao.windvane.extra.uc.i.b("Header map contained null value for key '", str, "'."), new Object[0]);
                }
                xVar.b(str, this.f67290c.a((T) value));
            }
        }
    }

    public static final class f extends u<okhttp3.s> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f67291a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f67292b;

        public f(Method method, int i12) {
            this.f67291a = method;
            this.f67292b = i12;
        }

        @Override // retrofit2.u
        public final void a(x xVar, @Nullable okhttp3.s sVar) throws IOException {
            okhttp3.s sVar2 = sVar;
            if (sVar2 == null) {
                throw b0.j(this.f67291a, this.f67292b, "Headers parameter must not be null.", new Object[0]);
            }
            okhttp3.s.a aVar = xVar.f67330f;
            aVar.getClass();
            int size = sVar2.size();
            for (int i12 = 0; i12 < size; i12++) {
                aVar.c(sVar2.c(i12), sVar2.j(i12));
            }
        }
    }

    public static final class g<T> extends u<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f67293a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f67294b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final okhttp3.s f67295c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final retrofit2.h<T, c0> f67296d;

        public g(Method method, int i12, okhttp3.s sVar, retrofit2.h<T, c0> hVar) {
            this.f67293a = method;
            this.f67294b = i12;
            this.f67295c = sVar;
            this.f67296d = hVar;
        }

        @Override // retrofit2.u
        public final void a(x xVar, @Nullable T t7) {
            if (t7 == null) {
                return;
            }
            try {
                c0 body = this.f67296d.a(t7);
                okhttp3.s sVar = this.f67295c;
                okhttp3.w.a aVar = xVar.f67333i;
                aVar.getClass();
                kotlin.jvm.internal.i.f(body, "body");
                okhttp3.w.c.f64784c.getClass();
                aVar.f64783c.add(okhttp3.w.c.a.a(sVar, body));
            } catch (IOException e12) {
                throw b0.j(this.f67293a, this.f67294b, "Unable to convert " + t7 + " to RequestBody", e12);
            }
        }
    }

    public static final class h<T> extends u<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f67297a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f67298b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final retrofit2.h<T, c0> f67299c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f67300d;

        public h(Method method, int i12, retrofit2.h<T, c0> hVar, String str) {
            this.f67297a = method;
            this.f67298b = i12;
            this.f67299c = hVar;
            this.f67300d = str;
        }

        @Override // retrofit2.u
        public final void a(x xVar, @Nullable Object obj) throws IOException, CloneNotSupportedException {
            Map map = (Map) obj;
            Method method = this.f67297a;
            int i12 = this.f67298b;
            if (map == null) {
                throw b0.j(method, i12, "Part map was null.", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw b0.j(method, i12, "Part map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value == null) {
                    throw b0.j(method, i12, android.taobao.windvane.extra.uc.i.b("Part map contained null value for key '", str, "'."), new Object[0]);
                }
                String[] strArr = {"Content-Disposition", android.taobao.windvane.extra.uc.i.b("form-data; name=\"", str, "\""), "Content-Transfer-Encoding", this.f67300d};
                okhttp3.s.f64743b.getClass();
                okhttp3.s sVarC = okhttp3.s.b.c(strArr);
                c0 body = this.f67299c.a((T) value);
                okhttp3.w.a aVar = xVar.f67333i;
                aVar.getClass();
                kotlin.jvm.internal.i.f(body, "body");
                okhttp3.w.c.f64784c.getClass();
                aVar.f64783c.add(okhttp3.w.c.a.a(sVarC, body));
            }
        }
    }

    public static final class i<T> extends u<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f67301a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f67302b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f67303c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final retrofit2.h<T, String> f67304d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f67305e;

        public i(Method method, int i12, String str, retrofit2.h<T, String> hVar, boolean z12) {
            this.f67301a = method;
            this.f67302b = i12;
            Objects.requireNonNull(str, "name == null");
            this.f67303c = str;
            this.f67304d = hVar;
            this.f67305e = z12;
        }

        @Override // retrofit2.u
        public final void a(x xVar, @Nullable T t7) throws IOException {
            String strJ0;
            String str = this.f67303c;
            if (t7 == null) {
                throw b0.j(this.f67301a, this.f67302b, android.taobao.windvane.extra.uc.i.b("Path parameter \"", str, "\" value must not be null."), new Object[0]);
            }
            String strA = this.f67304d.a(t7);
            if (xVar.f67327c == null) {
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
                boolean z12 = this.f67305e;
                int i12 = 47;
                int i13 = -1;
                if (iCodePointAt < 32 || iCodePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt) != -1 || (!z12 && (iCodePointAt == 47 || iCodePointAt == 37))) {
                    gz1.g gVar = new gz1.g();
                    gVar.v0(0, iCharCount, strA);
                    gz1.g gVar2 = null;
                    while (iCharCount < length) {
                        int iCodePointAt2 = strA.codePointAt(iCharCount);
                        if (!z12 || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                            if (iCodePointAt2 < 32 || iCodePointAt2 >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt2) != i13 || (!z12 && (iCodePointAt2 == i12 || iCodePointAt2 == 37))) {
                                if (gVar2 == null) {
                                    gVar2 = new gz1.g();
                                }
                                gVar2.x0(iCodePointAt2);
                                while (!gVar2.z()) {
                                    byte B = gVar2.B();
                                    int i14 = B & Draft_75.END_OF_FRAME;
                                    gVar.q0(37);
                                    char[] cArr = x.f67323l;
                                    gVar.q0(cArr[(i14 >> 4) & 15]);
                                    gVar.q0(cArr[B & 15]);
                                }
                            } else {
                                gVar.x0(iCodePointAt2);
                            }
                        }
                        iCharCount += Character.charCount(iCodePointAt2);
                        i12 = 47;
                        i13 = -1;
                    }
                    strJ0 = gVar.j0();
                    break;
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
            String strReplace = xVar.f67327c.replace("{" + str + "}", strJ0);
            if (x.f67324m.matcher(strReplace).matches()) {
                throw new IllegalArgumentException("@Path parameters shouldn't perform path traversal ('.' or '..'): ".concat(strA));
            }
            xVar.f67327c = strReplace;
        }
    }

    public static final class j<T> extends u<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f67306a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final retrofit2.h<T, String> f67307b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f67308c;

        public j(String str, retrofit2.h<T, String> hVar, boolean z12) {
            Objects.requireNonNull(str, "name == null");
            this.f67306a = str;
            this.f67307b = hVar;
            this.f67308c = z12;
        }

        @Override // retrofit2.u
        public final void a(x xVar, @Nullable T t7) throws IOException {
            String strA;
            if (t7 == null || (strA = this.f67307b.a(t7)) == null) {
                return;
            }
            xVar.c(this.f67306a, strA, this.f67308c);
        }
    }

    public static final class k<T> extends u<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f67309a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f67310b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final retrofit2.h<T, String> f67311c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f67312d;

        public k(Method method, int i12, retrofit2.h<T, String> hVar, boolean z12) {
            this.f67309a = method;
            this.f67310b = i12;
            this.f67311c = hVar;
            this.f67312d = z12;
        }

        @Override // retrofit2.u
        public final void a(x xVar, @Nullable Object obj) throws IOException {
            Map map = (Map) obj;
            Method method = this.f67309a;
            int i12 = this.f67310b;
            if (map == null) {
                throw b0.j(method, i12, "Query map was null", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw b0.j(method, i12, "Query map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value == null) {
                    throw b0.j(method, i12, android.taobao.windvane.extra.uc.i.b("Query map contained null value for key '", str, "'."), new Object[0]);
                }
                retrofit2.h<T, String> hVar = this.f67311c;
                String strA = hVar.a((T) value);
                if (strA == null) {
                    throw b0.j(method, i12, "Query map value '" + value + "' converted to null by " + hVar.getClass().getName() + " for key '" + str + "'.", new Object[0]);
                }
                xVar.c(str, strA, this.f67312d);
            }
        }
    }

    public static final class l<T> extends u<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final retrofit2.h<T, String> f67313a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f67314b;

        public l(retrofit2.h<T, String> hVar, boolean z12) {
            this.f67313a = hVar;
            this.f67314b = z12;
        }

        @Override // retrofit2.u
        public final void a(x xVar, @Nullable T t7) throws IOException {
            if (t7 == null) {
                return;
            }
            xVar.c(this.f67313a.a(t7), null, this.f67314b);
        }
    }

    public static final class m extends u<okhttp3.w.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final m f67315a = new m();

        @Override // retrofit2.u
        public final void a(x xVar, @Nullable okhttp3.w.c cVar) throws IOException {
            okhttp3.w.c cVar2 = cVar;
            if (cVar2 != null) {
                okhttp3.w.a aVar = xVar.f67333i;
                aVar.getClass();
                aVar.f64783c.add(cVar2);
            }
        }
    }

    public static final class n extends u<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f67316a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f67317b;

        public n(Method method, int i12) {
            this.f67316a = method;
            this.f67317b = i12;
        }

        @Override // retrofit2.u
        public final void a(x xVar, @Nullable Object obj) {
            if (obj != null) {
                xVar.f67327c = obj.toString();
            } else {
                throw b0.j(this.f67316a, this.f67317b, "@Url parameter is null.", new Object[0]);
            }
        }
    }

    public static final class o<T> extends u<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<T> f67318a;

        public o(Class<T> cls) {
            this.f67318a = cls;
        }

        @Override // retrofit2.u
        public final void a(x xVar, @Nullable T t7) {
            xVar.f67329e.f(this.f67318a, t7);
        }
    }

    public abstract void a(x xVar, @Nullable T t7) throws IOException;
}
