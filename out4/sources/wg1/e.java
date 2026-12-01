package wg1;

import android.app.Activity;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import com.facebook.appevents.ml.ModelManager;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.o;
import com.facebook.p;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class e {

    @NotNull
    public static final e a = new e();

    @NotNull
    public static final AtomicBoolean b = new AtomicBoolean(false);

    @NotNull
    public static final LinkedHashSet c = new LinkedHashSet();

    @NotNull
    public static final LinkedHashSet d = new LinkedHashSet();

    @JvmStatic
    public static final synchronized void a() {
        if (dh1.a.b(e.class)) {
            return;
        }
        try {
            p.d().execute(new d());
        } catch (Throwable th) {
            dh1.a.a(e.class, th);
        }
    }

    @JvmStatic
    public static final void d(@NotNull Activity activity) {
        if (dh1.a.b(e.class)) {
            return;
        }
        try {
            if (b.get()) {
                a aVar = a.a;
                boolean z = false;
                if (!dh1.a.b(a.class)) {
                    try {
                        z = a.f;
                    } catch (Throwable th) {
                        dh1.a.a(a.class, th);
                    }
                }
                if (z) {
                    if (c.isEmpty()) {
                        if (!d.isEmpty()) {
                        }
                    }
                    HashMap map = f.d;
                    f.a.a(activity);
                    return;
                }
            }
            HashMap map2 = f.d;
            f.a.b(activity);
        } catch (Exception unused) {
        } catch (Throwable th2) {
            dh1.a.a(e.class, th2);
        }
    }

    public final void b() {
        String str;
        if (dh1.a.b(this)) {
            return;
        }
        try {
            FetchedAppSettingsManager fetchedAppSettingsManager = FetchedAppSettingsManager.a;
            o oVarH = FetchedAppSettingsManager.h(p.b(), false);
            if (oVarH != null && (str = oVarH.n) != null) {
                c(str);
                if (c.isEmpty() && d.isEmpty()) {
                    return;
                }
                ModelManager modelManager = ModelManager.a;
                File fileD = ModelManager.d(ModelManager.Task.MTML_APP_EVENT_PREDICTION);
                if (fileD == null) {
                    return;
                }
                a.d(fileD);
                WeakReference<Activity> weakReference = com.facebook.appevents.internal.e.l;
                Activity activity = weakReference != null ? weakReference.get() : null;
                if (activity != null) {
                    d(activity);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }

    @VisibleForTesting(otherwise = 2)
    public final void c(@Nullable String str) {
        JSONArray jSONArray;
        int length;
        JSONArray jSONArray2;
        int length2;
        if (dh1.a.b(this)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i = 0;
            if (jSONObject.has("production_events") && (length2 = (jSONArray2 = jSONObject.getJSONArray("production_events")).length()) > 0) {
                int i2 = 0;
                while (true) {
                    int i3 = i2 + 1;
                    LinkedHashSet linkedHashSet = c;
                    String string = jSONArray2.getString(i2);
                    i.e(string, "jsonArray.getString(i)");
                    linkedHashSet.add(string);
                    if (i3 >= length2) {
                        break;
                    } else {
                        i2 = i3;
                    }
                }
            }
            if (!jSONObject.has("eligible_for_prediction_events") || (length = (jSONArray = jSONObject.getJSONArray("eligible_for_prediction_events")).length()) <= 0) {
                return;
            }
            while (true) {
                int i4 = i + 1;
                LinkedHashSet linkedHashSet2 = d;
                String string2 = jSONArray.getString(i);
                i.e(string2, "jsonArray.getString(i)");
                linkedHashSet2.add(string2);
                if (i4 >= length) {
                    return;
                } else {
                    i = i4;
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }
}
