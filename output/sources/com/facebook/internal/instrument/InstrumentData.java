package com.facebook.internal.instrument;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.RestrictTo;
import com.facebook.internal.p0;
import com.facebook.p;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.io.File;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import org.android.agoo.common.Config;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class InstrumentData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public String f42596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public Type f42597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public JSONArray f42598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public String f42599d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public String f42600e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public String f42601f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public Long f42602g;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0016R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/facebook/internal/instrument/InstrumentData$Type;", "", "(Ljava/lang/String;I)V", "logPrefix", "", "getLogPrefix", "()Ljava/lang/String;", "toString", "Unknown", "Analysis", "AnrReport", "CrashReport", "CrashShield", "ThreadCheck", "facebook-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum Type {
        Unknown,
        Analysis,
        AnrReport,
        CrashReport,
        CrashShield,
        ThreadCheck;

        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f42603a;

            static {
                int[] iArr = new int[Type.valuesCustom().length];
                iArr[Type.Analysis.ordinal()] = 1;
                iArr[Type.AnrReport.ordinal()] = 2;
                iArr[Type.CrashReport.ordinal()] = 3;
                iArr[Type.CrashShield.ordinal()] = 4;
                iArr[Type.ThreadCheck.ordinal()] = 5;
                f42603a = iArr;
            }
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static Type[] valuesCustom() {
            Type[] typeArrValuesCustom = values();
            return (Type[]) Arrays.copyOf(typeArrValuesCustom, typeArrValuesCustom.length);
        }

        @NotNull
        public final String getLogPrefix() {
            int i12 = a.f42603a[ordinal()];
            if (i12 == 1) {
                return "analysis_log_";
            }
            if (i12 == 2) {
                return "anr_log_";
            }
            if (i12 == 3) {
                return "crash_log_";
            }
            if (i12 != 4) {
                return i12 != 5 ? "Unknown" : "thread_check_log_";
            }
            return "shield_log_";
        }

        @Override // java.lang.Enum
        @NotNull
        public String toString() {
            int i12 = a.f42603a[ordinal()];
            if (i12 == 1) {
                return "Analysis";
            }
            if (i12 == 2) {
                return "AnrReport";
            }
            if (i12 == 3) {
                return "CrashReport";
            }
            if (i12 != 4) {
                return i12 != 5 ? "Unknown" : "ThreadCheck";
            }
            return "CrashShield";
        }
    }

    public static final class a {
        @JvmStatic
        @NotNull
        public static final InstrumentData a(@Nullable String str, @Nullable String str2) {
            InstrumentData instrumentData = new InstrumentData();
            instrumentData.f42597b = Type.AnrReport;
            p0 p0Var = p0.f42653a;
            Context contextA = p.a();
            String str3 = null;
            try {
                PackageInfo packageInfo = contextA.getPackageManager().getPackageInfo(contextA.getPackageName(), 0);
                if (packageInfo != null) {
                    str3 = packageInfo.versionName;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
            instrumentData.f42599d = str3;
            instrumentData.f42600e = str;
            instrumentData.f42601f = str2;
            Long lValueOf = Long.valueOf(System.currentTimeMillis() / ((long) 1000));
            instrumentData.f42602g = lValueOf;
            StringBuffer stringBuffer = new StringBuffer("anr_log_");
            stringBuffer.append(String.valueOf(lValueOf));
            stringBuffer.append(".json");
            String string = stringBuffer.toString();
            i.e(string, "StringBuffer()\n            .append(InstrumentUtility.ANR_REPORT_PREFIX)\n            .append(timestamp.toString())\n            .append(\".json\")\n            .toString()");
            instrumentData.f42596a = string;
            return instrumentData;
        }

        @JvmStatic
        @NotNull
        public static final InstrumentData b(@Nullable Throwable th2, @NotNull Type t7) {
            String str;
            i.f(t7, "t");
            InstrumentData instrumentData = new InstrumentData();
            instrumentData.f42597b = t7;
            p0 p0Var = p0.f42653a;
            Context contextA = p.a();
            Throwable th3 = null;
            try {
                PackageInfo packageInfo = contextA.getPackageManager().getPackageInfo(contextA.getPackageName(), 0);
                str = packageInfo == null ? null : packageInfo.versionName;
            } catch (PackageManager.NameNotFoundException unused) {
            }
            instrumentData.f42599d = str;
            instrumentData.f42600e = th2.getCause() == null ? th2.toString() : String.valueOf(th2.getCause());
            JSONArray jSONArray = new JSONArray();
            while (th2 != null && th2 != th3) {
                StackTraceElement[] stackTrace = th2.getStackTrace();
                i.e(stackTrace, "t.stackTrace");
                int length = stackTrace.length;
                int i12 = 0;
                while (i12 < length) {
                    StackTraceElement stackTraceElement = stackTrace[i12];
                    i12++;
                    jSONArray.put(stackTraceElement.toString());
                }
                th3 = th2;
                th2 = th2.getCause();
            }
            instrumentData.f42601f = jSONArray.toString();
            Long lValueOf = Long.valueOf(System.currentTimeMillis() / ((long) 1000));
            instrumentData.f42602g = lValueOf;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(t7.getLogPrefix());
            stringBuffer.append(String.valueOf(lValueOf));
            stringBuffer.append(".json");
            String string = stringBuffer.toString();
            i.e(string, "StringBuffer().append(t.logPrefix).append(timestamp.toString()).append(\".json\").toString()");
            instrumentData.f42596a = string;
            return instrumentData;
        }

        @JvmStatic
        @NotNull
        public static final InstrumentData c(@NotNull File file) {
            Type type;
            i.f(file, "file");
            InstrumentData instrumentData = new InstrumentData();
            String name = file.getName();
            i.e(name, "file.name");
            instrumentData.f42596a = name;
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
            instrumentData.f42597b = type;
            JSONObject jSONObjectE = ah1.i.e(name);
            if (jSONObjectE != null) {
                instrumentData.f42602g = Long.valueOf(jSONObjectE.optLong("timestamp", 0L));
                instrumentData.f42599d = jSONObjectE.optString(Config.PROPERTY_APP_VERSION, null);
                instrumentData.f42600e = jSONObjectE.optString(TLogEventConst.PARAM_UPLOAD_REASON, null);
                instrumentData.f42601f = jSONObjectE.optString("callstack", null);
                instrumentData.f42598c = jSONObjectE.optJSONArray("feature_names");
            }
            return instrumentData;
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f42604a;

        static {
            int[] iArr = new int[Type.valuesCustom().length];
            iArr[Type.Analysis.ordinal()] = 1;
            iArr[Type.AnrReport.ordinal()] = 2;
            iArr[Type.CrashReport.ordinal()] = 3;
            iArr[Type.CrashShield.ordinal()] = 4;
            iArr[Type.ThreadCheck.ordinal()] = 5;
            f42604a = iArr;
        }
    }

    public final boolean a() {
        Type type = this.f42597b;
        int i12 = type == null ? -1 : b.f42604a[type.ordinal()];
        Long l12 = this.f42602g;
        if (i12 == 1) {
            return (this.f42598c == null || l12 == null) ? false : true;
        }
        String str = this.f42601f;
        if (i12 != 2) {
            return ((i12 != 3 && i12 != 4 && i12 != 5) || str == null || l12 == null) ? false : true;
        }
        return (str == null || this.f42600e == null || l12 == null) ? false : true;
    }

    public final void b() {
        if (a()) {
            ah1.i.g(this.f42596a, toString());
        }
    }

    @NotNull
    public final String toString() {
        Type type = this.f42597b;
        int i12 = type == null ? -1 : b.f42604a[type.ordinal()];
        Long l12 = this.f42602g;
        JSONObject jSONObject = null;
        try {
            if (i12 == 1) {
                JSONObject jSONObject2 = new JSONObject();
                JSONArray jSONArray = this.f42598c;
                if (jSONArray != null) {
                    jSONObject2.put("feature_names", jSONArray);
                }
                if (l12 != null) {
                    jSONObject2.put("timestamp", l12);
                }
                jSONObject = jSONObject2;
            } else if (i12 == 2 || i12 == 3 || i12 == 4 || i12 == 5) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("device_os_version", Build.VERSION.RELEASE);
                jSONObject3.put("device_model", Build.MODEL);
                String str = this.f42599d;
                if (str != null) {
                    jSONObject3.put(Config.PROPERTY_APP_VERSION, str);
                }
                if (l12 != null) {
                    jSONObject3.put("timestamp", l12);
                }
                String str2 = this.f42600e;
                if (str2 != null) {
                    jSONObject3.put(TLogEventConst.PARAM_UPLOAD_REASON, str2);
                }
                String str3 = this.f42601f;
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
