package com.facebook.appevents.integrity;

import com.facebook.appevents.ml.ModelManager;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {

    @NotNull
    public static final b a = new b();
    public static boolean b;
    public static boolean c;

    public final boolean a(String str) {
        if (dh1.a.b(this)) {
            return false;
        }
        try {
            String str2 = null;
            if (!dh1.a.b(this)) {
                try {
                    float[] fArr = new float[30];
                    for (int i = 0; i < 30; i++) {
                        fArr[i] = 0.0f;
                    }
                    ModelManager modelManager = ModelManager.a;
                    String[] strArrF = ModelManager.f(ModelManager.Task.MTML_INTEGRITY_DETECT, new float[][]{fArr}, new String[]{str});
                    if (strArrF == null || (str2 = strArrF[0]) == null) {
                        str2 = DevicePublicKeyStringDef.NONE;
                    }
                } catch (Throwable th) {
                    dh1.a.a(this, th);
                }
            }
            return !DevicePublicKeyStringDef.NONE.equals(str2);
        } catch (Throwable th2) {
            dh1.a.a(this, th2);
            return false;
        }
    }
}
