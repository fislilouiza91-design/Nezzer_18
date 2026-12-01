package cx1;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Message;
import androidx.annotation.NonNull;
import dx1.e;
import dx1.g;
import i20.f;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import lib.android.paypal.com.magnessdk.Environment;
import lib.android.paypal.com.magnessdk.c;
import lib.android.paypal.com.magnessdk.h;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b extends e {
    public final c.h.d a;
    public HashMap b = new HashMap();
    public final g c;
    public final dx1.b d;
    public final f e;
    public final JSONObject f;
    public final boolean g;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[c.h.d.values().length];
            a = iArr;
            try {
                iArr[c.h.d.DEVICE_INFO_URL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[c.h.d.SANDBOX_DEVICE_INFO_URL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[c.h.d.PRODUCTION_JSON_URL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[c.h.d.AUDIT_JSON_URL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public b(@NonNull c.h.d dVar, @NonNull JSONObject jSONObject, boolean z, @NonNull f fVar, @NonNull g gVar) {
        this.a = dVar;
        this.f = jSONObject;
        this.g = z;
        this.c = gVar;
        this.e = fVar;
        fVar.getClass();
        this.d = new dx1.b();
    }

    public final String b() throws Exception {
        boolean z = true;
        JSONObject jSONObject = this.f;
        int i = a.a[this.a.ordinal()];
        if (i != 1 && i != 2) {
            return jSONObject.toString();
        }
        HashMap map = new HashMap();
        map.put("appGuid", jSONObject.optString(c.d.APP_GUID.toString()));
        map.put("libraryVersion", String.format(Locale.US, "Dyson/%S (%S %S)", jSONObject.optString(c.d.COMP_VERSION.toString()), jSONObject.optString(c.d.OS_TYPE.toString()), Build.VERSION.RELEASE));
        map.put("additionalData", jSONObject.toString());
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : map.entrySet()) {
            if (z) {
                z = false;
            } else {
                sb.append("&");
            }
            sb.append(URLEncoder.encode((String) entry.getKey(), "UTF-8"));
            sb.append("=");
            sb.append(URLEncoder.encode((String) entry.getValue(), "UTF-8"));
        }
        boolean z2 = lib.android.paypal.com.magnessdk.log.a.a;
        String string = sb.toString();
        if (string == null) {
            return null;
        }
        return string;
    }

    public final String c() {
        f fVar = this.e;
        if (fVar == null || this.c == null) {
            return null;
        }
        int[] iArr = a.a;
        c.h.d dVar = this.a;
        int i = iArr[dVar.ordinal()];
        if (i == 1 || i == 2) {
            return ((Environment) fVar.e) == Environment.LIVE ? lib.android.paypal.com.magnessdk.b.b().a.a.optString(c.j.CONF_ENDPOINT_URL.toString(), c.h.d.DEVICE_INFO_URL.toString()) : c.h.d.SANDBOX_DEVICE_INFO_URL.toString();
        }
        if (i != 3 && i != 4) {
            return dVar.toString();
        }
        Environment environment = (Environment) fVar.e;
        Environment environment2 = Environment.LIVE;
        boolean z = this.g;
        if (environment == environment2) {
            return z ? c.h.d.AUDIT_JSON_URL.toString() : c.h.d.PRODUCTION_JSON_URL.toString();
        }
        return z ? c.h.d.SANDBOX_AUDIT_JSON_URL.toString() : c.h.d.SANDBOX_PROD_JSON_URL.toString();
    }

    @Override // java.lang.Runnable
    public final void run() {
        g gVar = this.c;
        if (gVar == null) {
            return;
        }
        f fVar = this.e;
        if (fVar != null) {
            try {
                Context context = (Context) fVar.d;
                int i = a.a[this.a.ordinal()];
                HashMap map = null;
                if (i == 1 || i == 2) {
                    if (context != null) {
                        map = new HashMap();
                        map.put("X-PAYPAL-RESPONSE-DATA-FORMAT", "NV");
                        map.put("X-PAYPAL-REQUEST-DATA-FORMAT", "NV");
                        map.put("X-PAYPAL-SERVICE-VERSION", "1.0.0");
                        map.put("Content-Type", "application/x-www-form-urlencoded");
                        h.e(context, map);
                    }
                    if (map != null) {
                        this.b = map;
                    }
                } else {
                    if (context != null) {
                        map = new HashMap();
                        map.put("Content-Type", "application/json");
                        h.e(context, map);
                    }
                    if (map != null) {
                        this.b = map;
                    }
                }
            } catch (Exception e) {
                lib.android.paypal.com.magnessdk.log.a.a(h.class, e);
            }
        }
        try {
            dx1.b bVar = this.d;
            c.h.b bVar2 = c.h.b.POST;
            bVar.getClass();
            dx1.a aVarA = dx1.b.a(bVar2);
            String strC = c();
            String strB = b();
            if (strC != null && strB != null) {
                aVarA.c(Uri.parse(strC));
                aVarA.b(this.b);
                gVar.sendMessage(Message.obtain(gVar, c.h.EnumC0121c.POST_REQUEST_STARTED.a(), strC));
                int iA = aVarA.a(strB.getBytes("UTF-8"));
                String str = new String(aVarA.d(), "UTF-8");
                boolean z = lib.android.paypal.com.magnessdk.log.a.a;
                gVar.sendMessage(iA == c.h.EnumC0121c.HTTP_STATUS_200.a() ? Message.obtain(gVar, c.h.EnumC0121c.POST_REQUEST_SUCCEEDED.a(), str) : Message.obtain(gVar, c.h.EnumC0121c.POST_REQUEST_ERROR.a(), Integer.valueOf(iA)));
            }
        } catch (Exception e2) {
            lib.android.paypal.com.magnessdk.log.a.a(b.class, e2);
            if (gVar != null) {
                gVar.sendMessage(Message.obtain(gVar, c.h.EnumC0121c.POST_REQUEST_ERROR.a(), e2));
            }
        }
    }
}
