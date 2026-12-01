package okhttp3;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class y {
    public e a;

    @NotNull
    public final t b;

    @NotNull
    public final String c;

    @NotNull
    public final s d;

    @Nullable
    public final c0 e;

    @NotNull
    public final Map<Class<?>, Object> f;

    public static class a {

        @Nullable
        public t a;

        @Nullable
        public c0 d;

        @NotNull
        public LinkedHashMap e = new LinkedHashMap();

        @NotNull
        public String b = "GET";

        @NotNull
        public s.a c = new s.a();

        @NotNull
        public final void a(@NotNull String name, @NotNull String value) {
            kotlin.jvm.internal.i.f(name, "name");
            kotlin.jvm.internal.i.f(value, "value");
            this.c.a(name, value);
        }

        @NotNull
        public final y b() {
            Map mapUnmodifiableMap;
            t tVar = this.a;
            if (tVar == null) {
                throw new IllegalStateException("url == null");
            }
            String str = this.b;
            s sVarD = this.c.d();
            c0 c0Var = this.d;
            LinkedHashMap toImmutableMap = this.e;
            byte[] bArr = wy1.d.a;
            kotlin.jvm.internal.i.f(toImmutableMap, "$this$toImmutableMap");
            if (toImmutableMap.isEmpty()) {
                mapUnmodifiableMap = i0.e();
            } else {
                mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(toImmutableMap));
                kotlin.jvm.internal.i.e(mapUnmodifiableMap, "Collections.unmodifiableMap(LinkedHashMap(this))");
            }
            return new y(tVar, str, sVarD, c0Var, mapUnmodifiableMap);
        }

        @NotNull
        public final void c(@NotNull String str, @NotNull String value) {
            kotlin.jvm.internal.i.f(value, "value");
            this.c.g(str, value);
        }

        @NotNull
        public final void d(@NotNull s headers) {
            kotlin.jvm.internal.i.f(headers, "headers");
            this.c = headers.e();
        }

        @NotNull
        public final void e(@NotNull String method, @Nullable c0 c0Var) {
            kotlin.jvm.internal.i.f(method, "method");
            if (method.length() <= 0) {
                throw new IllegalArgumentException("method.isEmpty() == true");
            }
            if (c0Var == null) {
                if (method.equals("POST") || method.equals("PUT") || method.equals("PATCH") || method.equals("PROPPATCH") || method.equals("REPORT")) {
                    throw new IllegalArgumentException(android.taobao.windvane.extra.uc.i.b("method ", method, " must have a request body.").toString());
                }
            } else if (!yy1.f.a(method)) {
                throw new IllegalArgumentException(android.taobao.windvane.extra.uc.i.b("method ", method, " must not have a request body.").toString());
            }
            this.b = method;
            this.d = c0Var;
        }

        @NotNull
        public final void f(@NotNull Class type, @Nullable Object obj) {
            kotlin.jvm.internal.i.f(type, "type");
            if (obj == null) {
                this.e.remove(type);
                return;
            }
            if (this.e.isEmpty()) {
                this.e = new LinkedHashMap();
            }
            LinkedHashMap linkedHashMap = this.e;
            Object objCast = type.cast(obj);
            kotlin.jvm.internal.i.c(objCast);
            linkedHashMap.put(type, objCast);
        }

        @NotNull
        public final void g(@NotNull String toHttpUrl) {
            kotlin.jvm.internal.i.f(toHttpUrl, "url");
            if (kotlin.text.t.t(toHttpUrl, "ws:", true)) {
                String strSubstring = toHttpUrl.substring(3);
                kotlin.jvm.internal.i.e(strSubstring, "(this as java.lang.String).substring(startIndex)");
                toHttpUrl = "http:".concat(strSubstring);
            } else if (kotlin.text.t.t(toHttpUrl, "wss:", true)) {
                String strSubstring2 = toHttpUrl.substring(4);
                kotlin.jvm.internal.i.e(strSubstring2, "(this as java.lang.String).substring(startIndex)");
                toHttpUrl = "https:".concat(strSubstring2);
            }
            t.l.getClass();
            kotlin.jvm.internal.i.f(toHttpUrl, "$this$toHttpUrl");
            t.a aVar = new t.a();
            aVar.c(null, toHttpUrl);
            this.a = aVar.b();
        }
    }

    public y(@NotNull t url, @NotNull String method, @NotNull s sVar, @Nullable c0 c0Var, @NotNull Map<Class<?>, ? extends Object> map) {
        kotlin.jvm.internal.i.f(url, "url");
        kotlin.jvm.internal.i.f(method, "method");
        this.b = url;
        this.c = method;
        this.d = sVar;
        this.e = c0Var;
        this.f = map;
    }

    @NotNull
    public final a a() {
        a aVar = new a();
        aVar.e = new LinkedHashMap();
        aVar.a = this.b;
        aVar.b = this.c;
        aVar.d = this.e;
        Map<Class<?>, Object> map = this.f;
        aVar.e = map.isEmpty() ? new LinkedHashMap() : i0.s(map);
        aVar.c = this.d.e();
        return aVar;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb = new StringBuilder("Request{method=");
        sb.append(this.c);
        sb.append(", url=");
        sb.append(this.b);
        s sVar = this.d;
        if (sVar.size() != 0) {
            sb.append(", headers=[");
            int i = 0;
            for (Pair<? extends String, ? extends String> pair : sVar) {
                int i2 = i + 1;
                if (i < 0) {
                    kotlin.collections.r.l();
                    throw null;
                }
                Pair<? extends String, ? extends String> pair2 = pair;
                String strComponent1 = pair2.component1();
                String strComponent2 = pair2.component2();
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(strComponent1);
                sb.append(':');
                sb.append(strComponent2);
                i = i2;
            }
            sb.append(']');
        }
        Map<Class<?>, Object> map = this.f;
        if (!map.isEmpty()) {
            sb.append(", tags=");
            sb.append(map);
        }
        sb.append('}');
        String string = sb.toString();
        kotlin.jvm.internal.i.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
