package ch1;

import ah1.f;
import ah1.i;
import androidx.annotation.RestrictTo;
import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.facebook.internal.instrument.InstrumentData;
import com.facebook.internal.p0;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.d0;
import kotlin.collections.y;
import kotlin.ranges.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class c implements Thread.UncaughtExceptionHandler {

    @NotNull
    public static final a b = new a();

    @Nullable
    public static c c;

    @Nullable
    public final Thread.UncaughtExceptionHandler a;

    public static final class a {
        public static void a() {
            File[] fileArrListFiles;
            if (p0.y()) {
                return;
            }
            File fileB = i.b();
            if (fileB == null) {
                fileArrListFiles = new File[0];
            } else {
                fileArrListFiles = fileB.listFiles(new f());
                if (fileArrListFiles == null) {
                    fileArrListFiles = new File[0];
                }
            }
            ArrayList arrayList = new ArrayList(fileArrListFiles.length);
            for (File file : fileArrListFiles) {
                arrayList.add(InstrumentData.a.c(file));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((InstrumentData) obj).a()) {
                    arrayList2.add(obj);
                }
            }
            final List listE0 = y.e0(arrayList2, new ch1.a());
            JSONArray jSONArray = new JSONArray();
            d0 it = h.e(0, Math.min(listE0.size(), 5)).iterator();
            while (it.hasNext()) {
                jSONArray.put(listE0.get(it.c()));
            }
            i.f("crash_reports", jSONArray, new GraphRequest.b() { // from class: ch1.b
                @Override // com.facebook.GraphRequest.b
                public final void a(GraphResponse graphResponse) {
                    List list = listE0;
                    try {
                        if (graphResponse.c == null) {
                            JSONObject jSONObject = graphResponse.d;
                            if (kotlin.jvm.internal.i.a(jSONObject == null ? null : Boolean.valueOf(jSONObject.getBoolean("success")), Boolean.TRUE)) {
                                Iterator it2 = list.iterator();
                                while (it2.hasNext()) {
                                    i.a(((InstrumentData) it2.next()).a);
                                }
                            }
                        }
                    } catch (JSONException unused) {
                    }
                }
            });
        }
    }

    public c(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.a = uncaughtExceptionHandler;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(@NotNull Thread thread, @NotNull Throwable th) {
        kotlin.jvm.internal.i.f(thread, "t");
        kotlin.jvm.internal.i.f(th, "e");
        Throwable th2 = null;
        loop0: for (Throwable cause = th; cause != null && cause != th2; cause = cause.getCause()) {
            StackTraceElement[] stackTrace = cause.getStackTrace();
            kotlin.jvm.internal.i.e(stackTrace, "t.stackTrace");
            int length = stackTrace.length;
            int i = 0;
            while (i < length) {
                StackTraceElement stackTraceElement = stackTrace[i];
                i++;
                kotlin.jvm.internal.i.e(stackTraceElement, "element");
                if (i.c(stackTraceElement)) {
                    ah1.b.a(th);
                    InstrumentData.a.b(th, InstrumentData.Type.CrashReport).b();
                    break loop0;
                }
            }
            th2 = cause;
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.a;
        if (uncaughtExceptionHandler == null) {
            return;
        }
        uncaughtExceptionHandler.uncaughtException(thread, th);
    }
}
