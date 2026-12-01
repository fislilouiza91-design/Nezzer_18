package yg1;

import android.annotation.TargetApi;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.SmartLoginOption;
import com.facebook.internal.o;
import com.facebook.internal.p0;
import com.facebook.p;
import com.iap.ac.android.common.utils.NetworkUtils;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {

    @NotNull
    public static final a a = new a();

    @NotNull
    public static final HashMap<String, NsdManager.RegistrationListener> b = new HashMap<>();

    /* JADX INFO: renamed from: yg1.a$a, reason: collision with other inner class name */
    public static final class C0144a implements NsdManager.RegistrationListener {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public C0144a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public final void onRegistrationFailed(@NotNull NsdServiceInfo nsdServiceInfo, int i) {
            i.f(nsdServiceInfo, "serviceInfo");
            a aVar = a.a;
            a.a(this.b);
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public final void onServiceRegistered(@NotNull NsdServiceInfo nsdServiceInfo) {
            i.f(nsdServiceInfo, "NsdServiceInfo");
            if (i.a(this.a, nsdServiceInfo.getServiceName())) {
                return;
            }
            a aVar = a.a;
            a.a(this.b);
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public final void onServiceUnregistered(@NotNull NsdServiceInfo nsdServiceInfo) {
            i.f(nsdServiceInfo, "serviceInfo");
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public final void onUnregistrationFailed(@NotNull NsdServiceInfo nsdServiceInfo, int i) {
            i.f(nsdServiceInfo, "serviceInfo");
        }
    }

    @JvmStatic
    public static final void a(@Nullable String str) {
        if (dh1.a.b(a.class)) {
            return;
        }
        try {
            a.b(str);
        } catch (Throwable th) {
            dh1.a.a(a.class, th);
        }
    }

    @JvmStatic
    public static final boolean c() {
        if (dh1.a.b(a.class)) {
            return false;
        }
        try {
            FetchedAppSettingsManager fetchedAppSettingsManager = FetchedAppSettingsManager.a;
            o oVarB = FetchedAppSettingsManager.b(p.b());
            return oVarB != null && oVarB.e.contains(SmartLoginOption.Enabled);
        } catch (Throwable th) {
            dh1.a.a(a.class, th);
            return false;
        }
    }

    @TargetApi(16)
    public final void b(String str) {
        if (dh1.a.b(this)) {
            return;
        }
        HashMap<String, NsdManager.RegistrationListener> map = b;
        try {
            NsdManager.RegistrationListener registrationListener = map.get(str);
            if (registrationListener != null) {
                Object systemService = p.a().getSystemService("servicediscovery");
                if (systemService == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.net.nsd.NsdManager");
                }
                try {
                    ((NsdManager) systemService).unregisterService(registrationListener);
                } catch (IllegalArgumentException unused) {
                    p0 p0Var = p0.a;
                    p pVar = p.a;
                }
                map.remove(str);
            }
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }

    @TargetApi(16)
    public final boolean d(String str) {
        if (dh1.a.b(this)) {
            return false;
        }
        try {
            HashMap<String, NsdManager.RegistrationListener> map = b;
            if (map.containsKey(str)) {
                return true;
            }
            p pVar = p.a;
            String str2 = "fbsdk_" + i.l(t.q("17.0.2", '.', '|'), NetworkUtils.NETWORK_TYPE_UNKOWN_PREFIX_STR) + '_' + ((Object) str);
            NsdServiceInfo nsdServiceInfo = new NsdServiceInfo();
            nsdServiceInfo.setServiceType("_fb._tcp.");
            nsdServiceInfo.setServiceName(str2);
            nsdServiceInfo.setPort(80);
            Object systemService = p.a().getSystemService("servicediscovery");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.net.nsd.NsdManager");
            }
            C0144a c0144a = new C0144a(str2, str);
            map.put(str, c0144a);
            ((NsdManager) systemService).registerService(nsdServiceInfo, 1, c0144a);
            return true;
        } catch (Throwable th) {
            dh1.a.a(this, th);
            return false;
        }
    }
}
