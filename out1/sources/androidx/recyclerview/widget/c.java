package androidx.recyclerview.widget;

import android.os.Bundle;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.app.optimize.startup.tasks.InitWrappedAdID;
import com.google.firebase.components.q;
import com.google.firebase.datatransport.TransportRegistrar;
import d61.f;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class c implements f.a, zg0.c, com.google.firebase.components.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3267a;

    public static Bundle a(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(str, str2);
        return bundle;
    }

    public static String c(StringBuilder sb2, boolean z10, char c10) {
        sb2.append(z10);
        sb2.append(c10);
        return sb2.toString();
    }

    public Object create(com.google.firebase.components.b bVar) {
        return TransportRegistrar.a((q) bVar);
    }

    public void onConfigUpdate(String str, Map map) {
        AdcConfigManager.a(str, map);
    }

    public Object run(f.b bVar) {
        f.e eVar = (f.e) bVar;
        switch (this.f3267a) {
            case 1:
                return InitWrappedAdID.a(eVar);
            default:
                return h40.b.d(eVar);
        }
    }
}
