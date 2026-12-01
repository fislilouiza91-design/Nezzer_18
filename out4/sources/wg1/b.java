package wg1;

import android.content.SharedPreferences;
import android.view.View;
import com.facebook.internal.p0;
import com.facebook.p;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.i0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    public static SharedPreferences c;

    @NotNull
    public static final b a = new b();

    @NotNull
    public static final LinkedHashMap b = new LinkedHashMap();

    @NotNull
    public static final AtomicBoolean d = new AtomicBoolean(false);

    @JvmStatic
    public static final void a(@NotNull String str, @NotNull String str2) {
        if (dh1.a.b(b.class)) {
            return;
        }
        try {
            i.f(str2, "predictedEvent");
            if (!d.get()) {
                a.c();
            }
            LinkedHashMap linkedHashMap = b;
            linkedHashMap.put(str, str2);
            SharedPreferences sharedPreferences = c;
            if (sharedPreferences == null) {
                i.o("shardPreferences");
                throw null;
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            p0 p0Var = p0.a;
            editorEdit.putString("SUGGESTED_EVENTS_HISTORY", p0.E(i0.q(linkedHashMap))).apply();
        } catch (Throwable th) {
            dh1.a.a(b.class, th);
        }
    }

    @JvmStatic
    @Nullable
    public static final String b(@NotNull View view, @NotNull String str) {
        if (dh1.a.b(b.class)) {
            return null;
        }
        try {
            i.f(str, "text");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("text", str);
                JSONArray jSONArray = new JSONArray();
                while (view != null) {
                    jSONArray.put(view.getClass().getSimpleName());
                    view = qg1.d.h(view);
                }
                jSONObject.put("classname", jSONArray);
            } catch (JSONException unused) {
            }
            p0 p0Var = p0.a;
            return p0.N(jSONObject.toString());
        } catch (Throwable th) {
            dh1.a.a(b.class, th);
            return null;
        }
    }

    public final void c() {
        String str = "";
        if (dh1.a.b(this)) {
            return;
        }
        try {
            AtomicBoolean atomicBoolean = d;
            if (atomicBoolean.get()) {
                return;
            }
            SharedPreferences sharedPreferences = p.a().getSharedPreferences("com.facebook.internal.SUGGESTED_EVENTS_HISTORY", 0);
            i.e(sharedPreferences, "FacebookSdk.getApplicationContext()\n            .getSharedPreferences(CLICKED_PATH_STORE, Context.MODE_PRIVATE)");
            c = sharedPreferences;
            LinkedHashMap linkedHashMap = b;
            p0 p0Var = p0.a;
            SharedPreferences sharedPreferences2 = c;
            if (sharedPreferences2 == null) {
                i.o("shardPreferences");
                throw null;
            }
            String string = sharedPreferences2.getString("SUGGESTED_EVENTS_HISTORY", "");
            if (string != null) {
                str = string;
            }
            linkedHashMap.putAll(p0.D(str));
            atomicBoolean.set(true);
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }
}
