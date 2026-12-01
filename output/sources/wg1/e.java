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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final e f72064a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final AtomicBoolean f72065b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final LinkedHashSet f72066c = new LinkedHashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final LinkedHashSet f72067d = new LinkedHashSet();

    @JvmStatic
    public static final synchronized void a() {
        if (dh1.a.b(e.class)) {
            return;
        }
        try {
            p.d().execute(new d());
        } catch (Throwable th2) {
            dh1.a.a(e.class, th2);
        }
    }

    @JvmStatic
    public static final void d(@NotNull Activity activity) {
        if (dh1.a.b(e.class)) {
            return;
        }
        try {
            if (f72065b.get()) {
                a aVar = a.f72052a;
                boolean z12 = false;
                if (!dh1.a.b(a.class)) {
                    try {
                        z12 = a.f72057f;
                    } catch (Throwable th2) {
                        dh1.a.a(a.class, th2);
                    }
                }
                if (z12) {
                    if (f72066c.isEmpty()) {
                        if (!f72067d.isEmpty()) {
                        }
                    }
                    HashMap map = f.f72068d;
                    f.a.a(activity);
                    return;
                }
            }
            HashMap map2 = f.f72068d;
            f.a.b(activity);
        } catch (Exception unused) {
        } catch (Throwable th3) {
            dh1.a.a(e.class, th3);
        }
    }

    public final void b() {
        String str;
        if (dh1.a.b(this)) {
            return;
        }
        try {
            FetchedAppSettingsManager fetchedAppSettingsManager = FetchedAppSettingsManager.f42524a;
            o oVarH = FetchedAppSettingsManager.h(p.b(), false);
            if (oVarH != null && (str = oVarH.f42643n) != null) {
                c(str);
                if (f72066c.isEmpty() && f72067d.isEmpty()) {
                    return;
                }
                ModelManager modelManager = ModelManager.f42432a;
                File fileD = ModelManager.d(ModelManager.Task.MTML_APP_EVENT_PREDICTION);
                if (fileD == null) {
                    return;
                }
                a.d(fileD);
                WeakReference<Activity> weakReference = com.facebook.appevents.internal.e.f42409l;
                Activity activity = weakReference != null ? weakReference.get() : null;
                if (activity != null) {
                    d(activity);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th2) {
            dh1.a.a(this, th2);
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
            int i12 = 0;
            if (jSONObject.has("production_events") && (length2 = (jSONArray2 = jSONObject.getJSONArray("production_events")).length()) > 0) {
                int i13 = 0;
                while (true) {
                    int i14 = i13 + 1;
                    LinkedHashSet linkedHashSet = f72066c;
                    String string = jSONArray2.getString(i13);
                    i.e(string, "jsonArray.getString(i)");
                    linkedHashSet.add(string);
                    if (i14 >= length2) {
                        break;
                    } else {
                        i13 = i14;
                    }
                }
            }
            if (!jSONObject.has("eligible_for_prediction_events") || (length = (jSONArray = jSONObject.getJSONArray("eligible_for_prediction_events")).length()) <= 0) {
                return;
            }
            while (true) {
                int i15 = i12 + 1;
                LinkedHashSet linkedHashSet2 = f72067d;
                String string2 = jSONArray.getString(i12);
                i.e(string2, "jsonArray.getString(i)");
                linkedHashSet2.add(string2);
                if (i15 >= length) {
                    return;
                } else {
                    i12 = i15;
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th2) {
            dh1.a.a(this, th2);
        }
    }
}
