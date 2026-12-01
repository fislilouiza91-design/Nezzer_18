package cx1;

import android.content.Context;
import android.net.Uri;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import dx1.e;
import dx1.g;
import i20.f;
import java.util.HashMap;
import lib.android.paypal.com.magnessdk.c;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a extends e {
    public final c.h.d a;
    public final HashMap b = new HashMap();
    public final g c;
    public final dx1.b d;
    public final f e;
    public final JSONObject f;

    /* JADX INFO: renamed from: cx1.a$a, reason: collision with other inner class name */
    public static /* synthetic */ class C0065a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[c.h.d.values().length];
            a = iArr;
            try {
                iArr[c.h.d.RAMP_CONFIG_URL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[c.h.d.REMOTE_CONFIG_URL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public a(@NonNull c.h.d dVar, @NonNull f fVar, @NonNull g gVar, @Nullable JSONObject jSONObject) {
        this.a = dVar;
        this.e = fVar;
        this.c = gVar;
        fVar.getClass();
        this.d = new dx1.b();
        this.f = jSONObject;
    }

    public final void b(String str) throws JSONException {
        int i = C0065a.a[this.a.ordinal()];
        f fVar = this.e;
        if (i == 1) {
            c.b((Context) fVar.d, str, "RAMP_CONFIG");
            return;
        }
        if (i != 2) {
            return;
        }
        JSONObject jSONObject = new JSONObject(str);
        c.b((Context) fVar.d, jSONObject.toString(), "REMOTE_CONFIG");
        lib.android.paypal.com.magnessdk.f.g(jSONObject);
        if (jSONObject.optJSONArray(c.d.NOT_COLLECTIBLE_LIST.toString()) != null) {
            lib.android.paypal.com.magnessdk.f.c = true;
        }
    }

    public final String c() {
        c.h.d dVar = c.h.d.PRODUCTION_BEACON_URL;
        c.h.d dVar2 = this.a;
        if (dVar2 == dVar) {
            String str = null;
            JSONObject jSONObject = this.f;
            if (jSONObject == null) {
                return null;
            }
            if (jSONObject != null) {
                str = dVar.toString() + "?p=" + jSONObject.optString("pairing_id") + "&i=" + jSONObject.optString(c.e.IP_ADDRS.toString()) + "&t=" + String.valueOf(System.currentTimeMillis() / 1000) + "&a=" + this.e.a;
            }
            if (str != null && str.length() > 0) {
                return str;
            }
        }
        return dVar2.toString();
    }

    @Override // java.lang.Runnable
    public final void run() {
        Message messageObtain;
        JSONObject jSONObject;
        c.h.d dVar = this.a;
        g gVar = this.c;
        if (gVar == null) {
            return;
        }
        c.h.d dVar2 = c.h.d.PRODUCTION_BEACON_URL;
        HashMap map = this.b;
        if (dVar == dVar2 && (jSONObject = this.f) != null) {
            map.put("User-Agent", jSONObject.optString(c.d.APP_ID.toString()) + "/" + jSONObject.optString(c.d.APP_VERSION.toString()) + "/" + jSONObject.optString(c.d.APP_GUID.toString()) + "/Android");
            map.put("Accept-Language", "en-us");
        }
        try {
            dx1.b bVar = this.d;
            c.h.b bVar2 = c.h.b.GET;
            bVar.getClass();
            dx1.a aVarA = dx1.b.a(bVar2);
            String strC = c();
            if (strC == null) {
                return;
            }
            aVarA.c(Uri.parse(strC));
            if (map != null && !map.isEmpty()) {
                aVarA.b(map);
            }
            if (gVar != null) {
                gVar.sendMessage(Message.obtain(gVar, c.h.EnumC0121c.GET_REQUEST_STARTED.a(), "Magnes Request Started for URL: ".concat(strC)));
            }
            int iA = aVarA.a(null);
            String str = new String(aVarA.d(), "UTF-8");
            dVar.toString();
            boolean z = lib.android.paypal.com.magnessdk.log.a.a;
            if (iA == c.h.EnumC0121c.HTTP_STATUS_200.a()) {
                b(str);
                if (gVar == null) {
                    return;
                } else {
                    messageObtain = Message.obtain(gVar, c.h.EnumC0121c.GET_REQUEST_SUCCEEDED.a(), str);
                }
            } else {
                if (gVar == null) {
                    return;
                }
                messageObtain = Message.obtain(gVar, c.h.EnumC0121c.GET_REQUEST_ERROR.a(), iA + " : " + str);
            }
            gVar.sendMessage(messageObtain);
        } catch (Exception e) {
            if (gVar != null) {
                gVar.sendMessage(Message.obtain(gVar, c.h.EnumC0121c.GET_REQUEST_ERROR.a(), e));
            }
        }
    }
}
