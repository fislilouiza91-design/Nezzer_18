package com.facebook.internal.instrument;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.RestrictTo;
import com.facebook.internal.p0;
import com.facebook.p;
import com.taobao.alivfsadapter.MonitorCacheEvent;
import java.io.File;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class InstrumentData {

    @NotNull
    public String a;

    @Nullable
    public Type b;

    @Nullable
    public JSONArray c;

    @Nullable
    public String d;

    @Nullable
    public String e;

    @Nullable
    public String f;

    @Nullable
    public Long g;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0016R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/facebook/internal/instrument/InstrumentData$Type;", "", "(Ljava/lang/String;I)V", "logPrefix", "", "getLogPrefix", "()Ljava/lang/String;", "toString", "Unknown", "Analysis", "AnrReport", "CrashReport", "CrashShield", "ThreadCheck", "facebook-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum Type {
        Unknown,
        Analysis,
        AnrReport,
        CrashReport,
        CrashShield,
        ThreadCheck;

        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[Type.valuesCustom().length];
                iArr[Type.Analysis.ordinal()] = 1;
                iArr[Type.AnrReport.ordinal()] = 2;
                iArr[Type.CrashReport.ordinal()] = 3;
                iArr[Type.CrashShield.ordinal()] = 4;
                iArr[Type.ThreadCheck.ordinal()] = 5;
                a = iArr;
            }
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static Type[] valuesCustom() {
            Type[] typeArrValuesCustom = values();
            return (Type[]) Arrays.copyOf(typeArrValuesCustom, typeArrValuesCustom.length);
        }

        @NotNull
        public final String getLogPrefix() {
            int i = a.a[ordinal()];
            if (i == 1) {
                return "analysis_log_";
            }
            if (i == 2) {
                return "anr_log_";
            }
            if (i == 3) {
                return "crash_log_";
            }
            if (i != 4) {
                return i != 5 ? "Unknown" : "thread_check_log_";
            }
            return "shield_log_";
        }

        @Override // java.lang.Enum
        @NotNull
        public String toString() {
            int i = a.a[ordinal()];
            if (i == 1) {
                return "Analysis";
            }
            if (i == 2) {
                return "AnrReport";
            }
            if (i == 3) {
                return "CrashReport";
            }
            if (i != 4) {
                return i != 5 ? "Unknown" : "ThreadCheck";
            }
            return "CrashShield";
        }
    }

    public static final class a {
        @JvmStatic
        @NotNull
        public static final InstrumentData a(@Nullable String str, @Nullable String str2) {
            InstrumentData instrumentData = new InstrumentData();
            instrumentData.b = Type.AnrReport;
            p0 p0Var = p0.a;
            Context contextA = p.a();
            String str3 = null;
            try {
                PackageInfo packageInfo = contextA.getPackageManager().getPackageInfo(contextA.getPackageName(), 0);
                if (packageInfo != null) {
                    str3 = packageInfo.versionName;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
            instrumentData.d = str3;
            instrumentData.e = str;
            instrumentData.f = str2;
            Long lValueOf = Long.valueOf(System.currentTimeMillis() / ((long) 1000));
            instrumentData.g = lValueOf;
            StringBuffer stringBuffer = new StringBuffer("anr_log_");
            stringBuffer.append(String.valueOf(lValueOf));
            stringBuffer.append(".json");
            String string = stringBuffer.toString();
            i.e(string, "StringBuffer()\n            .append(InstrumentUtility.ANR_REPORT_PREFIX)\n            .append(timestamp.toString())\n            .append(\".json\")\n            .toString()");
            instrumentData.a = string;
            return instrumentData;
        }

        @JvmStatic
        @NotNull
        public static final InstrumentData b(@Nullable Throwable th, @NotNull Type type) {
            String str;
            i.f(type, "t");
            InstrumentData instrumentData = new InstrumentData();
            instrumentData.b = type;
            p0 p0Var = p0.a;
            Context contextA = p.a();
            Throwable th2 = null;
            try {
                PackageInfo packageInfo = contextA.getPackageManager().getPackageInfo(contextA.getPackageName(), 0);
                str = packageInfo == null ? null : packageInfo.versionName;
            } catch (PackageManager.NameNotFoundException unused) {
            }
            instrumentData.d = str;
            instrumentData.e = th.getCause() == null ? th.toString() : String.valueOf(th.getCause());
            JSONArray jSONArray = new JSONArray();
            while (th != null && th != th2) {
                StackTraceElement[] stackTrace = th.getStackTrace();
                i.e(stackTrace, "t.stackTrace");
                int length = stackTrace.length;
                int i = 0;
                while (i < length) {
                    StackTraceElement stackTraceElement = stackTrace[i];
                    i++;
                    jSONArray.put(stackTraceElement.toString());
                }
                th2 = th;
                th = th.getCause();
            }
            instrumentData.f = jSONArray.toString();
            Long lValueOf = Long.valueOf(System.currentTimeMillis() / ((long) 1000));
            instrumentData.g = lValueOf;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(type.getLogPrefix());
            stringBuffer.append(String.valueOf(lValueOf));
            stringBuffer.append(".json");
            String string = stringBuffer.toString();
            i.e(string, "StringBuffer().append(t.logPrefix).append(timestamp.toString()).append(\".json\").toString()");
            instrumentData.a = string;
            return instrumentData;
        }

        @JvmStatic
        @NotNull
        public static final InstrumentData c(@NotNull File file) {
            Type type;
            i.f(file, MonitorCacheEvent.CACHE_FILE);
            InstrumentData instrumentData = new InstrumentData();
            String name = file.getName();
            i.e(name, "file.name");
            instrumentData.a = name;
            if (t.t(name, "crash_log_", false)) {
                type = Type.CrashReport;
            } else if (t.t(name, "shield_log_", false)) {
                type = Type.CrashShield;
            } else if (t.t(name, "thread_check_log_", false)) {
                type = Type.ThreadCheck;
            } else if (t.t(name, "analysis_log_", false)) {
                type = Type.Analysis;
            } else {
                type = t.t(name, "anr_log_", false) ? Type.AnrReport : Type.Unknown;
            }
            instrumentData.b = type;
            JSONObject jSONObjectE = ah1.i.e(name);
            if (jSONObjectE != null) {
                instrumentData.g = Long.valueOf(jSONObjectE.optLong("timestamp", 0L));
                instrumentData.d = jSONObjectE.optString("app_version", null);
                instrumentData.e = jSONObjectE.optString("reason", null);
                instrumentData.f = jSONObjectE.optString("callstack", null);
                instrumentData.c = jSONObjectE.optJSONArray("feature_names");
            }
            return instrumentData;
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Type.valuesCustom().length];
            iArr[Type.Analysis.ordinal()] = 1;
            iArr[Type.AnrReport.ordinal()] = 2;
            iArr[Type.CrashReport.ordinal()] = 3;
            iArr[Type.CrashShield.ordinal()] = 4;
            iArr[Type.ThreadCheck.ordinal()] = 5;
            a = iArr;
        }
    }

    public final boolean a() {
        Type type = this.b;
        int i = type == null ? -1 : b.a[type.ordinal()];
        Long l = this.g;
        if (i == 1) {
            return (this.c == null || l == null) ? false : true;
        }
        String str = this.f;
        if (i != 2) {
            return ((i != 3 && i != 4 && i != 5) || str == null || l == null) ? false : true;
        }
        return (str == null || this.e == null || l == null) ? false : true;
    }

    public final void b() {
        if (a()) {
            ah1.i.g(this.a, toString());
        }
    }

    @NotNull
    public final String toString() {
        Type type = this.b;
        int i = type == null ? -1 : b.a[type.ordinal()];
        Long l = this.g;
        JSONObject jSONObject = null;
        try {
            if (i == 1) {
                JSONObject jSONObject2 = new JSONObject();
                JSONArray jSONArray = this.c;
                if (jSONArray != null) {
                    jSONObject2.put("feature_names", jSONArray);
                }
                if (l != null) {
                    jSONObject2.put("timestamp", l);
                }
                jSONObject = jSONObject2;
            } else if (i == 2 || i == 3 || i == 4 || i == 5) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("device_os_version", Build.VERSION.RELEASE);
                jSONObject3.put("device_model", Build.MODEL);
                String str = this.d;
                if (str != null) {
                    jSONObject3.put("app_version", str);
                }
                if (l != null) {
                    jSONObject3.put("timestamp", l);
                }
                String str2 = this.e;
                if (str2 != null) {
                    jSONObject3.put("reason", str2);
                }
                String str3 = this.f;
                if (str3 != null) {
                    jSONObject3.put("callstack", str3);
                }
                if (type != null) {
                    jSONObject3.put("type", type);
                }
                jSONObject = jSONObject3;
            }
        } catch (JSONException unused) {
        }
        if (jSONObject == null) {
            String string = new JSONObject().toString();
            i.e(string, "JSONObject().toString()");
            return string;
        }
        String string2 = jSONObject.toString();
        i.e(string2, "params.toString()");
        return string2;
    }
}
