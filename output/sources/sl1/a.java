package sl1;

import android.content.Context;
import java.util.HashMap;
import rl1.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Deprecated
public abstract class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f68348a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f68349b = new Object();

    public static a b(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return c(context, context.getPackageName());
    }

    public static a c(Context context, String str) {
        a eVar;
        synchronized (f68349b) {
            try {
                HashMap map = f68348a;
                eVar = (a) map.get(str);
                if (eVar == null) {
                    eVar = new tl1.e(context, str);
                    map.put(str, eVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return eVar;
    }
}
