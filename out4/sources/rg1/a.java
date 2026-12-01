package rg1;

import androidx.annotation.RestrictTo;
import com.facebook.appevents.AppEvent;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.o;
import com.facebook.internal.p0;
import com.facebook.p;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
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
    public static final HashSet d = new HashSet();

    /* JADX INFO: renamed from: rg1.a$a, reason: collision with other inner class name */
    public static final class C0121a {

        @NotNull
        public String a;

        @NotNull
        public ArrayList b;

        public C0121a() {
            throw null;
        }
    }

    @JvmStatic
    public static final void b(@NotNull ArrayList arrayList) {
        if (dh1.a.b(a.class)) {
            return;
        }
        try {
            i.f(arrayList, ProtocolConst.KEY_EVENTS);
            if (b) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (d.contains(((AppEvent) it.next()).getName())) {
                        it.remove();
                    }
                }
            }
        } catch (Throwable th) {
            dh1.a.a(a.class, th);
        }
    }

    public final synchronized void a() {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            FetchedAppSettingsManager fetchedAppSettingsManager = FetchedAppSettingsManager.a;
            o oVarH = FetchedAppSettingsManager.h(p.b(), false);
            if (oVarH == null) {
                return;
            }
            String str = oVarH.o;
            if (str != null && str.length() > 0) {
                JSONObject jSONObject = new JSONObject(str);
                c.clear();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                    if (jSONObject2 != null) {
                        if (jSONObject2.optBoolean("is_deprecated_event")) {
                            HashSet hashSet = d;
                            i.e(next, "key");
                            hashSet.add(next);
                        } else {
                            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("deprecated_param");
                            i.e(next, "key");
                            ArrayList arrayList = new ArrayList();
                            C0121a c0121a = new C0121a();
                            c0121a.a = next;
                            c0121a.b = arrayList;
                            if (jSONArrayOptJSONArray != null) {
                                c0121a.b = p0.g(jSONArrayOptJSONArray);
                            }
                            c.add(c0121a);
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
