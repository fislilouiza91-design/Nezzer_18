package eh1;

import androidx.annotation.RestrictTo;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public String f52230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public String f52231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public Long f52232c;

    public a(@Nullable String str) {
        Long lValueOf = Long.valueOf(System.currentTimeMillis() / ((long) 1000));
        this.f52232c = lValueOf;
        this.f52231b = str;
        StringBuffer stringBuffer = new StringBuffer("error_log_");
        stringBuffer.append(lValueOf.longValue());
        stringBuffer.append(".json");
        String string = stringBuffer.toString();
        i.e(string, "StringBuffer()\n            .append(InstrumentUtility.ERROR_REPORT_PREFIX)\n            .append(timestamp as Long)\n            .append(\".json\")\n            .toString()");
        this.f52230a = string;
    }

    @NotNull
    public final String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            Long l12 = this.f52232c;
            if (l12 != null) {
                jSONObject.put("timestamp", l12);
            }
            jSONObject.put("error_message", this.f52231b);
        } catch (JSONException unused) {
            jSONObject = null;
        }
        if (jSONObject == null) {
            return super.toString();
        }
        String string = jSONObject.toString();
        i.e(string, "params.toString()");
        return string;
    }
}
