package oh1;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import com.taobao.analysis.v3.Constants;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Singleton
public final class j implements d {
    public final a a;
    public final h b;
    public final HashMap c;

    public static class a {
        public final Context a;
        public Map<String, String> b = null;

        public a(Context context) {
            this.a = context;
        }

        @Nullable
        public final c a(String str) {
            Bundle bundle;
            Map<String, String> map;
            ServiceInfo serviceInfo;
            if (this.b == null) {
                Context context = this.a;
                try {
                    PackageManager packageManager = context.getPackageManager();
                    bundle = (packageManager == null || (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128)) == null) ? null : serviceInfo.metaData;
                } catch (PackageManager.NameNotFoundException unused) {
                }
                if (bundle == null) {
                    map = Collections.EMPTY_MAP;
                } else {
                    HashMap map2 = new HashMap();
                    for (String str2 : bundle.keySet()) {
                        Object obj = bundle.get(str2);
                        if ((obj instanceof String) && str2.startsWith("backend:")) {
                            for (String str3 : ((String) obj).split(Constants.Symbol.COMMA, -1)) {
                                String strTrim = str3.trim();
                                if (!strTrim.isEmpty()) {
                                    map2.put(strTrim, str2.substring(8));
                                }
                            }
                        }
                    }
                    map = map2;
                }
                this.b = map;
            }
            String str4 = this.b.get(str);
            if (str4 == null) {
                return null;
            }
            try {
                return (c) Class.forName(str4).asSubclass(c.class).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (ClassNotFoundException unused2) {
                StringBuilder sb = new StringBuilder("Class ");
                sb.append(str4);
                sb.append(" is not found.");
                return null;
            } catch (IllegalAccessException unused3) {
                StringBuilder sb2 = new StringBuilder("Could not instantiate ");
                sb2.append(str4);
                sb2.append(".");
                return null;
            } catch (InstantiationException unused4) {
                StringBuilder sb3 = new StringBuilder("Could not instantiate ");
                sb3.append(str4);
                sb3.append(".");
                return null;
            } catch (NoSuchMethodException unused5) {
                "Could not instantiate ".concat(str4);
                return null;
            } catch (InvocationTargetException unused6) {
                "Could not instantiate ".concat(str4);
                return null;
            }
        }
    }

    @Inject
    public j(Context context, h hVar) {
        a aVar = new a(context);
        this.c = new HashMap();
        this.a = aVar;
        this.b = hVar;
    }

    @Override // oh1.d
    @Nullable
    public final synchronized k get(String str) {
        if (this.c.containsKey(str)) {
            return (k) this.c.get(str);
        }
        c cVarA = this.a.a(str);
        if (cVarA == null) {
            return null;
        }
        h hVar = this.b;
        k kVarCreate = cVarA.create(new b(hVar.a, hVar.b, hVar.c, str));
        this.c.put(str, kVarCreate);
        return kVarCreate;
    }
}
