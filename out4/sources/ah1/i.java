package ah1;

import androidx.annotation.RestrictTo;
import com.facebook.GraphRequest;
import com.facebook.internal.p0;
import com.facebook.p;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.JvmStatic;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class i {
    @JvmStatic
    public static final void a(@Nullable String str) {
        File fileB = b();
        if (fileB == null || str == null) {
            return;
        }
        new File(fileB, str).delete();
    }

    @JvmStatic
    @Nullable
    public static final File b() {
        File file = new File(p.a().getCacheDir(), "instrument");
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    @JvmStatic
    public static final boolean c(@NotNull StackTraceElement stackTraceElement) {
        String className = stackTraceElement.getClassName();
        kotlin.jvm.internal.i.e(className, "element.className");
        if (t.t(className, "com.facebook", false)) {
            return true;
        }
        String className2 = stackTraceElement.getClassName();
        kotlin.jvm.internal.i.e(className2, "element.className");
        return t.t(className2, "com.meta", false);
    }

    @JvmStatic
    public static final boolean d(@Nullable Thread thread) {
        StackTraceElement[] stackTrace = thread.getStackTrace();
        if (stackTrace != null) {
            for (StackTraceElement stackTraceElement : stackTrace) {
                kotlin.jvm.internal.i.e(stackTraceElement, "element");
                if (c(stackTraceElement)) {
                    String className = stackTraceElement.getClassName();
                    kotlin.jvm.internal.i.e(className, "element.className");
                    if (!t.t(className, "com.facebook.appevents.codeless", false)) {
                        String className2 = stackTraceElement.getClassName();
                        kotlin.jvm.internal.i.e(className2, "element.className");
                        if (!t.t(className2, "com.facebook.appevents.suggestedevents", false)) {
                            return true;
                        }
                    }
                    String methodName = stackTraceElement.getMethodName();
                    kotlin.jvm.internal.i.e(methodName, "element.methodName");
                    if (t.t(methodName, "onClick", false)) {
                        continue;
                    } else {
                        String methodName2 = stackTraceElement.getMethodName();
                        kotlin.jvm.internal.i.e(methodName2, "element.methodName");
                        if (t.t(methodName2, "onItemClick", false)) {
                            continue;
                        } else {
                            String methodName3 = stackTraceElement.getMethodName();
                            kotlin.jvm.internal.i.e(methodName3, "element.methodName");
                            if (!t.t(methodName3, "onTouch", false)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @JvmStatic
    @Nullable
    public static final JSONObject e(@Nullable String str) {
        File fileB = b();
        if (fileB == null) {
            return null;
        }
        try {
            return new JSONObject(p0.J(new FileInputStream(new File(fileB, str))));
        } catch (Exception unused) {
            a(str);
            return null;
        }
    }

    @JvmStatic
    public static final void f(@Nullable String str, @NotNull JSONArray jSONArray, @Nullable GraphRequest.b bVar) {
        if (jSONArray.length() == 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(str, jSONArray.toString());
            JSONObject jSONObjectO = p0.o();
            if (jSONObjectO != null) {
                Iterator<String> itKeys = jSONObjectO.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObjectO.get(next));
                }
            }
            String str2 = GraphRequest.j;
            GraphRequest.c.h(null, String.format("%s/instruments", Arrays.copyOf(new Object[]{p.b()}, 1)), jSONObject, bVar).d();
        } catch (JSONException unused) {
        }
    }

    @JvmStatic
    public static final void g(@Nullable String str, @Nullable String str2) {
        File fileB = b();
        if (fileB == null || str == null || str2 == null) {
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(fileB, str));
            byte[] bytes = str2.getBytes(kotlin.text.d.b);
            kotlin.jvm.internal.i.e(bytes, "(this as java.lang.String).getBytes(charset)");
            fileOutputStream.write(bytes);
            fileOutputStream.close();
        } catch (Exception unused) {
        }
    }
}
