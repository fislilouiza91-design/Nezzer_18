package com.uc.webview.internal.stats;

import android.webkit.ValueCallback;
import com.uc.webview.base.Log;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c implements e {
    public final /* synthetic */ ValueCallback a;
    public final /* synthetic */ boolean b;

    public c(ValueCallback valueCallback, boolean z) {
        this.a = valueCallback;
        this.b = z;
    }

    @Override // com.uc.webview.internal.stats.e
    public final void a(f fVar) {
        HashMap map;
        String string = null;
        if (fVar == null) {
            j.a(this.a, null);
            return;
        }
        ValueCallback valueCallback = this.a;
        if (this.b) {
            string = fVar.toString();
        } else {
            try {
                JSONObject jSONObject = new JSONObject();
                g gVarA = fVar.a();
                if (gVarA != null) {
                    synchronized (gVarA) {
                        try {
                            if (gVarA.y1 == null) {
                                gVarA.y1 = gVarA.g();
                            }
                            map = gVarA.y1;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } else {
                    map = null;
                }
                f.a(jSONObject, map);
                f.a(jSONObject, fVar.a);
                string = jSONObject.toString();
            } catch (Throwable th2) {
                Log.w("u4perf", "toJson failed", th2);
            }
        }
        j.a(valueCallback, string);
    }
}
