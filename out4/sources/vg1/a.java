package vg1;

import androidx.annotation.RestrictTo;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.o;
import com.facebook.internal.p0;
import com.facebook.p;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class a {
    public static boolean b;

    @NotNull
    public static final a a = new a();

    @NotNull
    public static final ArrayList c = new ArrayList();

    @NotNull
    public static final CopyOnWriteArraySet d = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: vg1.a$a, reason: collision with other inner class name */
    public static final class C0136a {

        @NotNull
        public String a;

        @NotNull
        public HashMap b;

        public C0136a() {
            throw null;
        }
    }

    public final String a(String str, String str2) {
        if (!dh1.a.b(this)) {
            try {
                for (C0136a c0136a : new ArrayList(c)) {
                    if (c0136a != null && i.a(str, c0136a.a)) {
                        for (String str3 : c0136a.b.keySet()) {
                            if (i.a(str2, str3)) {
                                return (String) c0136a.b.get(str3);
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            } catch (Throwable th) {
                dh1.a.a(this, th);
            }
        }
        return null;
    }

    public final void b() {
        String str;
        if (dh1.a.b(this)) {
            return;
        }
        try {
            FetchedAppSettingsManager fetchedAppSettingsManager = FetchedAppSettingsManager.a;
            o oVarH = FetchedAppSettingsManager.h(p.b(), false);
            if (oVarH != null && (str = oVarH.o) != null && str.length() != 0) {
                JSONObject jSONObject = new JSONObject(str);
                ArrayList arrayList = c;
                arrayList.clear();
                CopyOnWriteArraySet copyOnWriteArraySet = d;
                copyOnWriteArraySet.clear();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                    if (jSONObject2 != null) {
                        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("restrictive_param");
                        i.e(next, "key");
                        HashMap map = new HashMap();
                        C0136a c0136a = new C0136a();
                        c0136a.a = next;
                        c0136a.b = map;
                        if (jSONObjectOptJSONObject != null) {
                            c0136a.b = p0.i(jSONObjectOptJSONObject);
                            arrayList.add(c0136a);
                        }
                        if (jSONObject2.has("process_event_name")) {
                            copyOnWriteArraySet.add(next);
                        }
                    }
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }
}
