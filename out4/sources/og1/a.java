package og1;

import com.facebook.internal.AttributionIdentifiers;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.o;
import com.facebook.p;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class a implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        if (dh1.a.b(b.class)) {
            return;
        }
        try {
            AttributionIdentifiers attributionIdentifiersA = AttributionIdentifiers.a.a(p.a());
            if (attributionIdentifiersA == null || !attributionIdentifiersA.e) {
                b bVar = b.a;
                bVar.getClass();
                if (!dh1.a.b(bVar)) {
                    try {
                        FetchedAppSettingsManager fetchedAppSettingsManager = FetchedAppSettingsManager.a;
                        o oVarH = FetchedAppSettingsManager.h(p.b(), false);
                        if (oVarH != null && (str = oVarH.m) != null) {
                            try {
                                d.a().clear();
                                d.a.a(new JSONObject(str));
                            } catch (JSONException unused) {
                            }
                        }
                    } catch (Throwable th) {
                        dh1.a.a(bVar, th);
                    }
                }
                b.b = true;
            }
        } catch (Throwable th2) {
            dh1.a.a(b.class, th2);
        }
    }
}
