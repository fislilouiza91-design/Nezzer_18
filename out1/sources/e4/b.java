package e4;

import anet.channel.session.h;
import com.alibaba.aliexpresshd.data.model.AgooPushMessageRecallInfo;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f13027b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f13028a;

    public b() {
        this.f13028a = new HashMap();
    }

    public static void b(Object obj) throws b.a.a.b {
        if (obj instanceof Double) {
            Double d10 = (Double) obj;
            if (d10.isInfinite() || d10.isNaN()) {
                throw new b.a.a.b("JSON does not allow non-finite numbers.");
            }
            return;
        }
        if (obj instanceof Float) {
            Float f10 = (Float) obj;
            if (f10.isInfinite() || f10.isNaN()) {
                throw new b.a.a.b("JSON does not allow non-finite numbers.");
            }
        }
    }

    public static String c(Object obj) throws b.a.a.b {
        if (obj == null || obj.equals(null)) {
            return "null";
        }
        if (obj instanceof Number) {
            Number number = (Number) obj;
            b(number);
            String string = number.toString();
            if (string.indexOf(46) <= 0 || string.indexOf(AgooPushMessageRecallInfo.STATUS_DISMISS_BY_SWIPE) >= 0 || string.indexOf(69) >= 0) {
                return string;
            }
            while (string.endsWith(SplashScreen.track.spmD)) {
                string = h.b(1, 0, string);
            }
            return string.endsWith(".") ? h.b(1, 0, string) : string;
        }
        if ((obj instanceof Boolean) || (obj instanceof b) || (obj instanceof e4.a)) {
            return obj.toString();
        }
        if (obj instanceof Map) {
            return new b((Map) obj).toString();
        }
        if (obj instanceof Collection) {
            return new e4.a((Collection) obj).toString();
        }
        if (!obj.getClass().isArray()) {
            return d(obj.toString());
        }
        e4.a aVar = new e4.a();
        if (!obj.getClass().isArray()) {
            throw new b.a.a.b("JSONArray initial value should be a string or collection or array.");
        }
        int length = Array.getLength(obj);
        for (int i10 = 0; i10 < length; i10++) {
            aVar.f13026a.add(Array.get(obj, i10));
        }
        return aVar.toString();
    }

    /* JADX WARN: Code duplicated, block: B:38:0x009b  */
    public static String d(String str) {
        if (str == null || str.length() == 0) {
            return "\"\"";
        }
        int length = str.length();
        StringBuffer stringBuffer = new StringBuffer(length + 4);
        stringBuffer.append('\"');
        int i10 = 0;
        char c10 = 0;
        while (i10 < length) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '\f') {
                stringBuffer.append("\\f");
            } else if (cCharAt == '\r') {
                stringBuffer.append("\\r");
            } else if (cCharAt == '\"') {
                stringBuffer.append('\\');
                stringBuffer.append(cCharAt);
            } else if (cCharAt == '/') {
                if (c10 == '<') {
                    stringBuffer.append('\\');
                }
                stringBuffer.append(cCharAt);
            } else if (cCharAt != '\\') {
                switch (cCharAt) {
                    case '\b':
                        stringBuffer.append("\\b");
                        break;
                    case '\t':
                        stringBuffer.append("\\t");
                        break;
                    case '\n':
                        stringBuffer.append("\\n");
                        break;
                    default:
                        if (cCharAt >= ' ' && ((cCharAt < 128 || cCharAt >= 160) && (cCharAt < 8192 || cCharAt >= 8448))) {
                            stringBuffer.append(cCharAt);
                        } else {
                            String str2 = "000" + Integer.toHexString(cCharAt);
                            stringBuffer.append("\\u" + str2.substring(str2.length() - 4));
                        }
                        break;
                }
            } else {
                stringBuffer.append('\\');
                stringBuffer.append(cCharAt);
            }
            i10++;
            c10 = cCharAt;
        }
        stringBuffer.append('\"');
        return stringBuffer.toString();
    }

    public final Object a(String str) throws b.a.a.b {
        Object obj = str == null ? null : this.f13028a.get(str);
        if (obj != null) {
            return obj;
        }
        throw new b.a.a.b("JSONObject[" + d(str) + "] not found.");
    }

    public final String toString() {
        Map map = this.f13028a;
        try {
            StringBuffer stringBuffer = new StringBuffer("{");
            for (Object obj : map.keySet()) {
                if (stringBuffer.length() > 1) {
                    stringBuffer.append(',');
                }
                stringBuffer.append(d(obj.toString()));
                stringBuffer.append(':');
                stringBuffer.append(c(map.get(obj)));
            }
            stringBuffer.append('}');
            return stringBuffer.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    public b(c cVar) throws b.a.a.b {
        this();
        if (cVar.e() != '{') {
            throw cVar.a("A JSONObject text must begin with '{'");
        }
        while (true) {
            char cE = cVar.e();
            if (cE == 0) {
                throw cVar.a("A JSONObject text must end with '}'");
            }
            if (cE == '}') {
                return;
            }
            cVar.c();
            String string = cVar.f().toString();
            char cE2 = cVar.e();
            if (cE2 == '=') {
                if (cVar.d() != '>') {
                    cVar.c();
                }
            } else if (cE2 != ':') {
                throw cVar.a("Expected a ':' after a key");
            }
            Object objF = cVar.f();
            if (string != null) {
                Map map = this.f13028a;
                if (objF != null) {
                    b(objF);
                    map.put(string, objF);
                } else {
                    map.remove(string);
                }
                char cE3 = cVar.e();
                if (cE3 != ',' && cE3 != ';') {
                    if (cE3 != '}') {
                        throw cVar.a("Expected a ',' or '}'");
                    }
                    return;
                } else if (cVar.e() == '}') {
                    return;
                } else {
                    cVar.c();
                }
            } else {
                throw new b.a.a.b("Null key.");
            }
        }
    }

    public static final class a {
        public final boolean equals(Object obj) {
            return obj == null || obj == this;
        }

        public final String toString() {
            return "null";
        }

        public final Object clone() {
            return this;
        }
    }

    public b(Map map) {
        this.f13028a = map;
    }
}
