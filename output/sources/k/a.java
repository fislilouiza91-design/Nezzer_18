package k;

import ag0.i;
import android.content.Context;
import android.util.Log;
import java.io.PrintStream;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    public static synchronized l.a a(Context context) {
        l.a aVar;
        String strA = p.a.a(context, "vkeyid_profiles_v4", "key_deviceid_v4");
        try {
            if (d.d.y(strA)) {
                aVar = null;
            } else {
                JSONObject jSONObject = new JSONObject(strA);
                String strOptString = jSONObject.optString("apdid");
                String strOptString2 = jSONObject.optString("deviceInfoHash");
                String strOptString3 = jSONObject.optString("timestamp");
                String strOptString4 = jSONObject.optString("tid");
                String strOptString5 = jSONObject.optString("utdid");
                aVar = new l.a();
                aVar.f60406a = strOptString;
                aVar.f60407b = strOptString2;
                aVar.f60408c = strOptString3;
                aVar.f60409d = strOptString4;
                aVar.f60410e = strOptString5;
            }
        } catch (Exception e12) {
            o.b.e("SEC_SDK-apdid", e12);
        }
        return aVar;
    }

    public static void b(String str, String str2) {
        if (Log.isLoggable("TouchTraceLog", 2)) {
            System.out.println("TouchTraceLog," + str + ": " + str2);
        }
    }

    public static void c(String str, String str2, Throwable th2) {
        PrintStream printStream = System.err;
        StringBuilder sbC = i.c("TouchTraceLog,", str, " ERROR: ", str2, " -> ");
        sbC.append(th2);
        printStream.println(sbC.toString());
        th2.printStackTrace();
    }
}
