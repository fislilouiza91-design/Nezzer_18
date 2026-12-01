package sl1;

import android.content.Context;
import java.util.HashMap;
import rl1.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Deprecated
public abstract class a implements e {
    public static final HashMap a = new HashMap();
    public static final Object b = new Object();

    public static a b(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return c(context, context.getPackageName());
    }

    public static a c(Context context, String str) {
        a eVar;
        synchronized (b) {
            try {
                HashMap map = a;
                eVar = (a) map.get(str);
                if (eVar == null) {
                    eVar = new tl1.e(context, str);
                    map.put(str, eVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }
}
