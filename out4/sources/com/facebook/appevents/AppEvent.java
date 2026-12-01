package com.facebook.appevents;

import android.os.Bundle;
import androidx.annotation.RestrictTo;
import com.facebook.AuthenticationTokenClaims;
import com.facebook.FacebookException;
import com.facebook.LoggingBehavior;
import com.facebook.appevents.integrity.ProtectedModeManager;
import com.facebook.appevents.integrity.b;
import com.facebook.appevents.integrity.d;
import com.facebook.appevents.integrity.e;
import com.facebook.appevents.internal.f;
import com.facebook.internal.d0;
import com.facebook.internal.p0;
import com.facebook.p;
import com.taobao.accs.connection.ConnectionServiceManager;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.y;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import vg1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0007\u0018\u0000 -2\u00020\u0001:\u0002./BG\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fB+\b\u0012\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\t\u0012\u0006\u0010\u0012\u001a\u00020\t\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u0014J=\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00182\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\t¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0015¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0002H\u0016¢\u0006\u0004\b$\u0010\u001fR\u0017\u0010%\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010#R\u0017\u0010\u0011\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0011\u0010(\u001a\u0004\b\u0011\u0010!R\u0014\u0010\u0012\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010(R\u0017\u0010)\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u001fR\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010*R\u0011\u0010,\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b,\u0010!¨\u00060"}, d2 = {"Lcom/facebook/appevents/AppEvent;", "Ljava/io/Serializable;", "", "contextName", "eventName", "", "valueToSum", "Landroid/os/Bundle;", "parameters", "", "isImplicitlyLogged", "isInBackground", "Ljava/util/UUID;", "currentSessionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Landroid/os/Bundle;ZZLjava/util/UUID;)V", "jsonString", "isImplicit", "inBackground", "checksum", "(Ljava/lang/String;ZZLjava/lang/String;)V", "Lorg/json/JSONObject;", "getJSONObjectForAppEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Landroid/os/Bundle;Ljava/util/UUID;)Lorg/json/JSONObject;", "", "validateParameters", "(Landroid/os/Bundle;)Ljava/util/Map;", "", "writeReplace", "()Ljava/lang/Object;", "calculateChecksum", "()Ljava/lang/String;", "getIsImplicit", "()Z", "getJSONObject", "()Lorg/json/JSONObject;", "toString", "jsonObject", "Lorg/json/JSONObject;", "getJsonObject", "Z", AuthenticationTokenClaims.JSON_KEY_NAME, "Ljava/lang/String;", "getName", "isChecksumValid", "Companion", "a", "SerializationProxyV2", "facebook-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class AppEvent implements Serializable {
    private static final int MAX_IDENTIFIER_LENGTH = 40;
    private static final long serialVersionUID = 1;

    @Nullable
    private final String checksum;
    private final boolean inBackground;
    private final boolean isImplicit;

    @NotNull
    private final JSONObject jsonObject;

    @NotNull
    private final String name;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    private static final HashSet<String> validatedIdentifiers = new HashSet<>();

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000eR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/facebook/appevents/AppEvent$SerializationProxyV2;", "Ljava/io/Serializable;", "", "jsonString", "", "isImplicit", "inBackground", "checksum", "<init>", "(Ljava/lang/String;ZZLjava/lang/String;)V", "", "readResolve", "()Ljava/lang/Object;", "Ljava/lang/String;", "Z", "Companion", "a", "facebook-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class SerializationProxyV2 implements Serializable {
        private static final long serialVersionUID = 20160803001L;

        @Nullable
        private final String checksum;
        private final boolean inBackground;
        private final boolean isImplicit;

        @NotNull
        private final String jsonString;

        public SerializationProxyV2(@NotNull String str, boolean z, boolean z2, @Nullable String str2) {
            i.f(str, "jsonString");
            this.jsonString = str;
            this.isImplicit = z;
            this.inBackground = z2;
            this.checksum = str2;
        }

        private final Object readResolve() throws ObjectStreamException, JSONException {
            return new AppEvent(this.jsonString, this.isImplicit, this.inBackground, this.checksum, null);
        }
    }

    /* JADX INFO: renamed from: com.facebook.appevents.AppEvent$a, reason: from kotlin metadata */
    public static final class Companion {
        public static final void a(Companion companion, String str) {
            boolean zContains;
            companion.getClass();
            if (str == null || str.length() == 0 || str.length() > 40) {
                if (str == null) {
                    str = "<None Provided>";
                }
                throw new FacebookException(String.format(Locale.ROOT, "Identifier '%s' must be less than %d characters", Arrays.copyOf(new Object[]{str, 40}, 2)));
            }
            synchronized (AppEvent.validatedIdentifiers) {
                zContains = AppEvent.validatedIdentifiers.contains(str);
                l lVar = l.a;
            }
            if (zContains) {
                return;
            }
            if (!new Regex("^[0-9a-zA-Z_]+[0-9a-zA-Z _-]*$").matches(str)) {
                throw new FacebookException(String.format("Skipping event named '%s' due to illegal name - must be under 40 chars and alphanumeric, _, - or space, and not start with a space or hyphen.", Arrays.copyOf(new Object[]{str}, 1)));
            }
            synchronized (AppEvent.validatedIdentifiers) {
                AppEvent.validatedIdentifiers.add(str);
            }
        }
    }

    public /* synthetic */ AppEvent(String str, boolean z, boolean z2, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, z2, str2);
    }

    private final String calculateChecksum() {
        Companion companion = INSTANCE;
        String string = this.jsonObject.toString();
        i.e(string, "jsonObject.toString()");
        companion.getClass();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            Charset charsetForName = Charset.forName("UTF-8");
            i.e(charsetForName, "Charset.forName(charsetName)");
            byte[] bytes = string.getBytes(charsetForName);
            i.e(bytes, "(this as java.lang.String).getBytes(charset)");
            messageDigest.update(bytes, 0, bytes.length);
            byte[] bArrDigest = messageDigest.digest();
            i.e(bArrDigest, "digest.digest()");
            return f.a(bArrDigest);
        } catch (UnsupportedEncodingException unused) {
            p0 p0Var = p0.a;
            p pVar = p.a;
            return "1";
        } catch (NoSuchAlgorithmException unused2) {
            p0 p0Var2 = p0.a;
            p pVar2 = p.a;
            return ConnectionServiceManager.TYPE_NONE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0037  */
    /* JADX WARN: Code duplicated, block: B:19:0x003c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    /* JADX WARN: Code duplicated, block: B:25:0x0052 A[PHI: r4
      0x0052: PHI (r4v4 java.lang.String) = (r4v0 java.lang.String), (r4v0 java.lang.String), (r4v3 java.lang.String) binds: [B:24:0x0050, B:45:0x0095, B:42:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x0058 A[Catch: all -> 0x0094, TRY_LEAVE, TryCatch #1 {all -> 0x0094, blocks: (B:26:0x0054, B:28:0x0058, B:41:0x008e, B:31:0x0064, B:32:0x006e, B:34:0x0074, B:37:0x0085), top: B:67:0x0054, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0074 A[Catch: all -> 0x008d, TryCatch #3 {all -> 0x008d, blocks: (B:31:0x0064, B:32:0x006e, B:34:0x0074, B:37:0x0085), top: B:70:0x0064, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cc A[LOOP:1: B:52:0x00c6->B:54:0x00cc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:59:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:67:0x0054 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x0064 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private final JSONObject getJSONObjectForAppEvent(String contextName, String eventName, Double valueToSum, Bundle parameters, UUID currentSessionId) throws JSONException {
        String str;
        boolean zContains;
        Map<String, String> mapValidateParameters;
        d dVar;
        HashSet hashSet;
        Companion.a(INSTANCE, eventName);
        JSONObject jSONObject = new JSONObject();
        a aVar = a.a;
        String str2 = null;
        if (dh1.a.b(a.class)) {
            str = null;
        } else {
            try {
                if (a.b) {
                    a aVar2 = a.a;
                    aVar2.getClass();
                    if (dh1.a.b(aVar2)) {
                        zContains = false;
                    } else {
                        try {
                            zContains = a.d.contains(eventName);
                        } catch (Throwable th) {
                            dh1.a.a(aVar2, th);
                            zContains = false;
                            if (zContains) {
                                str = "_removed_";
                            } else {
                                str = eventName;
                            }
                            if (i.a(str, eventName)) {
                                d dVar2 = d.a;
                                if (dh1.a.b(d.class)) {
                                    eventName = str2;
                                } else {
                                    try {
                                        if (d.b) {
                                            dVar = d.a;
                                            dVar.getClass();
                                            if (!dh1.a.b(dVar)) {
                                                try {
                                                    for (String str3 : d.c.keySet()) {
                                                        hashSet = (HashSet) d.c.get(str3);
                                                        if (hashSet != null) {
                                                            str2 = str3;
                                                            break;
                                                        }
                                                    }
                                                } catch (Throwable th2) {
                                                    dh1.a.a(dVar, th2);
                                                }
                                            }
                                            if (str2 != null) {
                                                eventName = str2;
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        dh1.a.a(d.class, th3);
                                    }
                                }
                                str = eventName;
                            }
                            jSONObject.put("_eventName", str);
                            jSONObject.put("_logTime", System.currentTimeMillis() / ((long) 1000));
                            jSONObject.put("_ui", contextName);
                            if (currentSessionId != null) {
                                jSONObject.put("_session_id", currentSessionId);
                            }
                            if (parameters != null) {
                                mapValidateParameters = validateParameters(parameters);
                                for (String str4 : mapValidateParameters.keySet()) {
                                    jSONObject.put(str4, mapValidateParameters.get(str4));
                                }
                            }
                            if (valueToSum != null) {
                                jSONObject.put("_valueToSum", valueToSum.doubleValue());
                            }
                            if (this.inBackground) {
                                jSONObject.put("_inBackground", "1");
                            }
                            if (this.isImplicit) {
                                jSONObject.put("_implicitlyLogged", "1");
                            } else {
                                d0.a aVar3 = d0.d;
                                LoggingBehavior loggingBehavior = LoggingBehavior.APP_EVENTS;
                                String string = jSONObject.toString();
                                i.e(string, "eventObject.toString()");
                                d0.a.b(loggingBehavior, "AppEvents", "Created app event '%s'", string);
                            }
                            return jSONObject;
                        }
                    }
                    if (zContains) {
                        str = "_removed_";
                    } else {
                        str = eventName;
                    }
                } else {
                    str = eventName;
                }
            } catch (Throwable th4) {
                dh1.a.a(a.class, th4);
                str = null;
            }
        }
        if (i.a(str, eventName)) {
            d dVar3 = d.a;
            if (dh1.a.b(d.class)) {
                eventName = str2;
            } else if (d.b) {
                dVar = d.a;
                dVar.getClass();
                if (!dh1.a.b(dVar)) {
                    while (r5.hasNext()) {
                        hashSet = (HashSet) d.c.get(str3);
                        if (hashSet != null && hashSet.contains(eventName)) {
                            str2 = str3;
                            break;
                        }
                    }
                }
                if (str2 != null) {
                    eventName = str2;
                }
            }
            str = eventName;
        }
        jSONObject.put("_eventName", str);
        jSONObject.put("_logTime", System.currentTimeMillis() / ((long) 1000));
        jSONObject.put("_ui", contextName);
        if (currentSessionId != null) {
            jSONObject.put("_session_id", currentSessionId);
        }
        if (parameters != null) {
            mapValidateParameters = validateParameters(parameters);
            while (r10.hasNext()) {
                jSONObject.put(str4, mapValidateParameters.get(str4));
            }
        }
        if (valueToSum != null) {
            jSONObject.put("_valueToSum", valueToSum.doubleValue());
        }
        if (this.inBackground) {
            jSONObject.put("_inBackground", "1");
        }
        if (this.isImplicit) {
            jSONObject.put("_implicitlyLogged", "1");
        } else {
            d0.a aVar4 = d0.d;
            LoggingBehavior loggingBehavior2 = LoggingBehavior.APP_EVENTS;
            String string2 = jSONObject.toString();
            i.e(string2, "eventObject.toString()");
            d0.a.b(loggingBehavior2, "AppEvents", "Created app event '%s'", string2);
        }
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:149:0x00da A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x0087 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x00f4 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0079  */
    /* JADX WARN: Code duplicated, block: B:28:0x008e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0090 A[Catch: all -> 0x009b, TryCatch #6 {all -> 0x009b, blocks: (B:26:0x0087, B:29:0x0090, B:31:0x0094, B:39:0x00a8, B:40:0x00ad, B:41:0x00c2, B:43:0x00c8, B:57:0x00f4, B:58:0x00fb, B:60:0x00ff, B:62:0x0105, B:36:0x009e), top: B:156:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x009e A[Catch: all -> 0x009b, TryCatch #6 {all -> 0x009b, blocks: (B:26:0x0087, B:29:0x0090, B:31:0x0094, B:39:0x00a8, B:40:0x00ad, B:41:0x00c2, B:43:0x00c8, B:57:0x00f4, B:58:0x00fb, B:60:0x00ff, B:62:0x0105, B:36:0x009e), top: B:156:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a8 A[Catch: all -> 0x009b, TRY_LEAVE, TryCatch #6 {all -> 0x009b, blocks: (B:26:0x0087, B:29:0x0090, B:31:0x0094, B:39:0x00a8, B:40:0x00ad, B:41:0x00c2, B:43:0x00c8, B:57:0x00f4, B:58:0x00fb, B:60:0x00ff, B:62:0x0105, B:36:0x009e), top: B:156:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c8 A[Catch: all -> 0x009b, Exception -> 0x00ff, TRY_LEAVE, TryCatch #0 {Exception -> 0x00ff, blocks: (B:40:0x00ad, B:41:0x00c2, B:43:0x00c8, B:57:0x00f4, B:58:0x00fb), top: B:145:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00e2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:62:0x0105 A[Catch: all -> 0x009b, TRY_LEAVE, TryCatch #6 {all -> 0x009b, blocks: (B:26:0x0087, B:29:0x0090, B:31:0x0094, B:39:0x00a8, B:40:0x00ad, B:41:0x00c2, B:43:0x00c8, B:57:0x00f4, B:58:0x00fb, B:60:0x00ff, B:62:0x0105, B:36:0x009e), top: B:156:0x0087 }] */
    private final Map<String, String> validateParameters(Bundle parameters) {
        String str;
        HashSet<String> hashSet;
        JSONArray jSONArray;
        e eVar;
        HashMap map = new HashMap();
        for (String str2 : parameters.keySet()) {
            Companion companion = INSTANCE;
            i.e(str2, "key");
            Companion.a(companion, str2);
            Object obj = parameters.get(str2);
            if (!(obj instanceof String) && !(obj instanceof Number)) {
                throw new FacebookException(String.format("Parameter value '%s' for key '%s' should be a string or a numeric type.", Arrays.copyOf(new Object[]{obj, str2}, 2)));
            }
            map.put(str2, obj.toString());
        }
        ProtectedModeManager protectedModeManager = ProtectedModeManager.a;
        protectedModeManager.getClass();
        if (dh1.a.b(protectedModeManager)) {
            e eVar2 = e.a;
            str = this.name;
            if (!dh1.a.b(e.class)) {
                try {
                    i.f(str, "eventName");
                    if (e.b) {
                        hashSet = e.c;
                        if (hashSet == null && !hashSet.isEmpty()) {
                            jSONArray = new JSONArray();
                            HashSet hashSet2 = (HashSet) e.d.get(str);
                            for (String str3 : new ArrayList(map.keySet())) {
                                eVar = e.a;
                                eVar.getClass();
                                if (dh1.a.b(eVar)) {
                                    if (!e.c.contains(str3)) {
                                    }
                                    map.remove(str3);
                                    jSONArray.put(str3);
                                }
                            }
                            if (jSONArray.length() > 0) {
                                map.put("_filteredKey", jSONArray.toString());
                            }
                        } else if (e.d.containsKey(str)) {
                            jSONArray = new JSONArray();
                            try {
                                HashSet hashSet3 = (HashSet) e.d.get(str);
                                while (r3.hasNext()) {
                                    eVar = e.a;
                                    eVar.getClass();
                                    if (dh1.a.b(eVar)) {
                                        try {
                                            if (!e.c.contains(str3) || (hashSet3 != null && !hashSet3.isEmpty() && hashSet3.contains(str3))) {
                                                map.remove(str3);
                                                jSONArray.put(str3);
                                            }
                                        } catch (Throwable th) {
                                            dh1.a.a(eVar, th);
                                        }
                                    }
                                }
                            } catch (Exception unused) {
                            }
                            if (jSONArray.length() > 0) {
                                map.put("_filteredKey", jSONArray.toString());
                            }
                        }
                    }
                } catch (Throwable th2) {
                    dh1.a.a(e.class, th2);
                }
            }
        } else {
            try {
                if (!parameters.containsKey("pm") || !i.a(parameters.get("pm"), "1")) {
                    e eVar3 = e.a;
                    str = this.name;
                    if (!dh1.a.b(e.class)) {
                        i.f(str, "eventName");
                        if (e.b) {
                            hashSet = e.c;
                            if (hashSet == null) {
                                if (e.d.containsKey(str)) {
                                    jSONArray = new JSONArray();
                                    HashSet hashSet4 = (HashSet) e.d.get(str);
                                    while (r3.hasNext()) {
                                        eVar = e.a;
                                        eVar.getClass();
                                        if (dh1.a.b(eVar)) {
                                            if (!e.c.contains(str3)) {
                                            }
                                            map.remove(str3);
                                            jSONArray.put(str3);
                                        }
                                    }
                                    if (jSONArray.length() > 0) {
                                        map.put("_filteredKey", jSONArray.toString());
                                    }
                                }
                            } else if (e.d.containsKey(str)) {
                                jSONArray = new JSONArray();
                                HashSet hashSet5 = (HashSet) e.d.get(str);
                                while (r3.hasNext()) {
                                    eVar = e.a;
                                    eVar.getClass();
                                    if (dh1.a.b(eVar)) {
                                        if (!e.c.contains(str3)) {
                                        }
                                        map.remove(str3);
                                        jSONArray.put(str3);
                                    }
                                }
                                if (jSONArray.length() > 0) {
                                    map.put("_filteredKey", jSONArray.toString());
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th3) {
                dh1.a.a(protectedModeManager, th3);
            }
        }
        b bVar = b.a;
        if (!dh1.a.b(b.class)) {
            try {
                if (b.b && !map.isEmpty()) {
                    try {
                        List<String> listI0 = y.i0(map.keySet());
                        JSONObject jSONObject = new JSONObject();
                        for (String str4 : listI0) {
                            Object obj2 = map.get(str4);
                            if (obj2 == null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            String str5 = (String) obj2;
                            b bVar2 = b.a;
                            if (bVar2.a(str4) || bVar2.a(str5)) {
                                map.remove(str4);
                                if (!b.c) {
                                    str5 = "";
                                }
                                jSONObject.put(str4, str5);
                            }
                        }
                        if (jSONObject.length() != 0) {
                            String string = jSONObject.toString();
                            i.e(string, "restrictiveParamJson.toString()");
                            map.put("_onDeviceParams", string);
                        }
                    } catch (Exception unused2) {
                    }
                }
            } catch (Throwable th4) {
                dh1.a.a(b.class, th4);
            }
        }
        a aVar = a.a;
        String str6 = this.name;
        if (!dh1.a.b(a.class)) {
            try {
                i.f(str6, "eventName");
                if (a.b) {
                    HashMap map2 = new HashMap();
                    for (String str7 : new ArrayList(map.keySet())) {
                        String strA = a.a.a(str6, str7);
                        if (strA != null) {
                            map2.put(str7, strA);
                            map.remove(str7);
                        }
                    }
                    if (!map2.isEmpty()) {
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            for (Map.Entry entry : map2.entrySet()) {
                                jSONObject2.put((String) entry.getKey(), (String) entry.getValue());
                            }
                            map.put("_restrictedParams", jSONObject2.toString());
                        } catch (JSONException unused3) {
                        }
                    }
                }
            } catch (Throwable th5) {
                dh1.a.a(a.class, th5);
            }
        }
        rg1.a aVar2 = rg1.a.a;
        String str8 = this.name;
        if (!dh1.a.b(rg1.a.class)) {
            try {
                i.f(str8, "eventName");
                if (rg1.a.b) {
                    ArrayList<String> arrayList = new ArrayList(map.keySet());
                    for (rg1.a.C0121a c0121a : new ArrayList(rg1.a.c)) {
                        if (i.a(c0121a.a, str8)) {
                            for (String str9 : arrayList) {
                                if (c0121a.b.contains(str9)) {
                                    map.remove(str9);
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th6) {
                dh1.a.a(rg1.a.class, th6);
            }
        }
        return map;
    }

    private final Object writeReplace() throws ObjectStreamException {
        String string = this.jsonObject.toString();
        i.e(string, "jsonObject.toString()");
        return new SerializationProxyV2(string, this.isImplicit, this.inBackground, this.checksum);
    }

    public final boolean getIsImplicit() {
        return this.isImplicit;
    }

    @NotNull
    /* JADX INFO: renamed from: getJSONObject, reason: from getter */
    public final JSONObject getJsonObject() {
        return this.jsonObject;
    }

    @NotNull
    public final JSONObject getJsonObject() {
        return this.jsonObject;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final boolean isChecksumValid() {
        if (this.checksum == null) {
            return true;
        }
        return i.a(calculateChecksum(), this.checksum);
    }

    public final boolean isImplicit() {
        return this.isImplicit;
    }

    @NotNull
    public String toString() {
        return String.format("\"%s\", implicit: %b, json: %s", Arrays.copyOf(new Object[]{this.jsonObject.optString("_eventName"), Boolean.valueOf(this.isImplicit), this.jsonObject.toString()}, 3));
    }

    public AppEvent(@NotNull String str, @NotNull String str2, @Nullable Double d, @Nullable Bundle bundle, boolean z, boolean z2, @Nullable UUID uuid) throws JSONException, FacebookException {
        i.f(str, "contextName");
        i.f(str2, "eventName");
        this.isImplicit = z;
        this.inBackground = z2;
        this.name = str2;
        this.jsonObject = getJSONObjectForAppEvent(str, str2, d, bundle, uuid);
        this.checksum = calculateChecksum();
    }

    private AppEvent(String str, boolean z, boolean z2, String str2) {
        JSONObject jSONObject = new JSONObject(str);
        this.jsonObject = jSONObject;
        this.isImplicit = z;
        String strOptString = jSONObject.optString("_eventName");
        i.e(strOptString, "jsonObject.optString(Constants.EVENT_NAME_EVENT_KEY)");
        this.name = strOptString;
        this.checksum = str2;
        this.inBackground = z2;
    }
}
