package og1;

import androidx.annotation.RestrictTo;
import com.taobao.analysis.v3.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class d {

    @NotNull
    public static final CopyOnWriteArraySet d = new CopyOnWriteArraySet();

    @NotNull
    public final String a;

    @NotNull
    public final String b;

    @NotNull
    public final List<String> c;

    public static final class a {
        public static void a(JSONObject jSONObject) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("k");
                    String strOptString2 = jSONObjectOptJSONObject.optString("v");
                    i.e(strOptString, "k");
                    if (strOptString.length() != 0) {
                        CopyOnWriteArraySet copyOnWriteArraySetA = d.a();
                        i.e(next, "key");
                        List listM = w.M(strOptString, new String[]{Constants.Symbol.COMMA}, 0, 6);
                        i.e(strOptString2, "v");
                        copyOnWriteArraySetA.add(new d(next, strOptString2, listM));
                    }
                }
            }
        }
    }

    public d() {
        throw null;
    }

    public d(String str, String str2, List list) {
        this.a = str;
        this.b = str2;
        this.c = list;
    }

    public static final /* synthetic */ CopyOnWriteArraySet a() {
        if (dh1.a.b(d.class)) {
            return null;
        }
        try {
            return d;
        } catch (Throwable th) {
            dh1.a.a(d.class, th);
            return null;
        }
    }

    @NotNull
    public final ArrayList b() {
        if (dh1.a.b(this)) {
            return null;
        }
        try {
            return new ArrayList(this.c);
        } catch (Throwable th) {
            dh1.a.a(this, th);
            return null;
        }
    }

    @NotNull
    public final String c() {
        if (dh1.a.b(this)) {
            return null;
        }
        try {
            return this.a;
        } catch (Throwable th) {
            dh1.a.a(this, th);
            return null;
        }
    }
}
