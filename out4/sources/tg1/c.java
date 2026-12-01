package tg1;

import android.content.SharedPreferences;
import com.facebook.appevents.ml.ModelManager;
import com.facebook.internal.FeatureManager;
import com.facebook.p;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class c implements Runnable {
    /* JADX WARN: Code duplicated, block: B:31:0x006c A[Catch: all -> 0x002d, Exception -> 0x0094, TryCatch #3 {Exception -> 0x0094, all -> 0x002d, blocks: (B:5:0x000e, B:7:0x0020, B:10:0x0027, B:14:0x0034, B:17:0x0046, B:19:0x004c, B:35:0x008a, B:30:0x0069, B:31:0x006c, B:34:0x0073, B:13:0x002f), top: B:42:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0072  */
    /* JADX WARN: Code duplicated, block: B:34:0x0073 A[Catch: all -> 0x002d, Exception -> 0x0094, TryCatch #3 {Exception -> 0x0094, all -> 0x002d, blocks: (B:5:0x000e, B:7:0x0020, B:10:0x0027, B:14:0x0034, B:17:0x0046, B:19:0x004c, B:35:0x008a, B:30:0x0069, B:31:0x006c, B:34:0x0073, B:13:0x002f), top: B:42:0x000e }] */
    @Override // java.lang.Runnable
    public final void run() {
        if (dh1.a.b(ModelManager.class)) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = p.a().getSharedPreferences("com.facebook.internal.MODEL_STORE", 0);
            String string = sharedPreferences.getString("models", null);
            JSONObject jSONObject = (string == null || string.length() == 0) ? new JSONObject() : new JSONObject(string);
            long j = sharedPreferences.getLong("model_request_timestamp", 0L);
            FeatureManager featureManager = FeatureManager.a;
            boolean zB = FeatureManager.b(FeatureManager.Feature.ModelRequest);
            ModelManager modelManager = ModelManager.a;
            if (!zB || jSONObject.length() == 0) {
                jSONObject = modelManager.c();
                if (jSONObject == null) {
                    return;
                } else {
                    sharedPreferences.edit().putString("models", jSONObject.toString()).putLong("model_request_timestamp", System.currentTimeMillis()).apply();
                }
            } else {
                modelManager.getClass();
                if (dh1.a.b(modelManager) || j == 0) {
                    jSONObject = modelManager.c();
                    if (jSONObject == null) {
                        return;
                    } else {
                        sharedPreferences.edit().putString("models", jSONObject.toString()).putLong("model_request_timestamp", System.currentTimeMillis()).apply();
                    }
                } else {
                    try {
                        if (System.currentTimeMillis() - j >= 259200000) {
                            jSONObject = modelManager.c();
                            if (jSONObject == null) {
                                return;
                            } else {
                                sharedPreferences.edit().putString("models", jSONObject.toString()).putLong("model_request_timestamp", System.currentTimeMillis()).apply();
                            }
                        }
                    } catch (Throwable th) {
                        dh1.a.a(modelManager, th);
                    }
                }
            }
            modelManager.a(jSONObject);
            modelManager.b();
        } catch (Exception unused) {
        } catch (Throwable th2) {
            dh1.a.a(ModelManager.class, th2);
        }
    }
}
