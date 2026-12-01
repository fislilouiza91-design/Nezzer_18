package anet.channel.status;

import android.content.Context;
import android.net.NetworkInfo;
import android.os.Build;
import android.taobao.windvane.extra.uc.i;
import android.text.TextUtils;
import android.util.Pair;
import anet.channel.util.ALog;
import aq0.a0;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeUnit;
import q3.g;
import q3.h;
import u3.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class NetworkStatusHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f3968a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final CopyOnWriteArraySet<b> f3969b = new CopyOnWriteArraySet<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final CopyOnWriteArraySet<b> f3970c = new CopyOnWriteArraySet<>();

    public enum NetworkStatus {
        NONE,
        NO,
        G2,
        G3,
        G4,
        WIFI,
        G5;

        public String getType() {
            if (this == G2) {
                return "2G";
            }
            if (this == G3) {
                return "3G";
            }
            if (this == G4) {
                return "4G";
            }
            return this == G5 ? "5G" : toString();
        }

        public boolean isMobile() {
            return this == G2 || this == G3 || this == G4 || this == G5;
        }

        public boolean isWifi() {
            return this == WIFI;
        }
    }

    public static class a implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            if (anet.channel.status.b.f3974c != NetworkStatus.NO) {
                return;
            }
            anet.channel.status.b.b();
        }
    }

    public interface b {
        void onNetworkStatusChanged(NetworkStatus networkStatus);
    }

    public static void a(b bVar) {
        f3969b.add(bVar);
    }

    public static String b() {
        NetworkStatus networkStatus = anet.channel.status.b.f3974c;
        NetworkStatus networkStatus2 = NetworkStatus.WIFI;
        if (networkStatus == networkStatus2) {
            if ((anet.channel.status.b.f3974c != networkStatus2 ? null : anet.channel.status.b.f3982k) != null) {
                return "proxy";
            }
        }
        if (networkStatus.isMobile() && anet.channel.status.b.f3976e.contains("wap")) {
            return "wap";
        }
        networkStatus.isMobile();
        return CodeInputView.EMPTY_TEXT;
    }

    public static String c(NetworkStatus networkStatus) {
        boolean z10 = anet.channel.status.b.f3981j;
        String str = CodeInputView.EMPTY_TEXT;
        String str2 = z10 ? "_vpn" : CodeInputView.EMPTY_TEXT;
        if (networkStatus.isWifi()) {
            String strD = q.d(anet.channel.status.b.f3978g);
            if (!TextUtils.isEmpty(strD)) {
                str = strD;
            }
            return i.b("WIFI$", str, str2);
        }
        if (!networkStatus.isMobile()) {
            return CodeInputView.EMPTY_TEXT;
        }
        StringBuilder sb2 = new StringBuilder(networkStatus.getType());
        sb2.append("$");
        return a0.b(sb2, anet.channel.status.b.f3976e, str2);
    }

    public static boolean d() {
        boolean z10 = true;
        boolean z11 = Build.VERSION.SDK_INT < 24 ? !(anet.channel.status.b.f3974c == NetworkStatus.NO || anet.channel.status.b.f3974c == NetworkStatus.NONE) : anet.channel.status.b.f3973b;
        if (z11) {
            z10 = z11;
        } else {
            try {
                NetworkInfo networkInfoD = anet.channel.status.b.d();
                if (networkInfoD == null || !networkInfoD.isConnected()) {
                    z10 = false;
                }
            } catch (Exception unused) {
            }
        }
        if (z10 && anet.channel.status.b.f3974c == NetworkStatus.NO) {
            t3.b.g(new a());
        }
        return z10;
    }

    public static boolean e() {
        NetworkStatus networkStatus = anet.channel.status.b.f3974c;
        String str = anet.channel.status.b.f3976e;
        NetworkStatus networkStatus2 = NetworkStatus.WIFI;
        if (networkStatus == networkStatus2) {
            if ((anet.channel.status.b.f3974c != networkStatus2 ? null : anet.channel.status.b.f3982k) != null) {
                return true;
            }
        }
        return networkStatus.isMobile() && str.contains("wap");
    }

    public static void f() {
        try {
            NetworkStatus networkStatus = anet.channel.status.b.f3974c;
            StringBuilder sb2 = new StringBuilder(128);
            sb2.append("\nNetwork detail*******************************\nStatus: ");
            sb2.append(networkStatus.getType());
            sb2.append("\nSubtype: ");
            sb2.append(anet.channel.status.b.f3975d);
            sb2.append("\nUseVpn: ");
            sb2.append(anet.channel.status.b.f3981j);
            sb2.append('\n');
            if (networkStatus != NetworkStatus.NO) {
                if (networkStatus.isMobile()) {
                    sb2.append("Apn: ");
                    sb2.append(anet.channel.status.b.f3976e);
                    sb2.append("\nCarrier: ");
                    sb2.append(anet.channel.status.b.f3979h);
                    sb2.append('\n');
                } else {
                    sb2.append("BSSID: ");
                    sb2.append(anet.channel.status.b.f3978g);
                    sb2.append("\nSSID: ");
                    sb2.append(anet.channel.status.b.f3977f);
                    sb2.append('\n');
                }
            }
            if (e()) {
                sb2.append("Proxy: ");
                sb2.append(b());
                sb2.append('\n');
                Pair<String, Integer> pair = anet.channel.status.b.f3974c != NetworkStatus.WIFI ? null : anet.channel.status.b.f3982k;
                if (pair != null) {
                    sb2.append("ProxyHost: ");
                    sb2.append((String) pair.first);
                    sb2.append("\nProxyPort: ");
                    sb2.append(pair.second);
                    sb2.append('\n');
                }
            }
            sb2.append("*********************************************");
            ALog.f("awcn.NetworkStatusHelper", sb2.toString(), null, new Object[0]);
        } catch (Exception unused) {
        }
    }

    public static void g(b bVar) {
        f3969b.remove(bVar);
        CopyOnWriteArraySet<b> copyOnWriteArraySet = f3970c;
        if (copyOnWriteArraySet.contains(bVar)) {
            copyOnWriteArraySet.remove(bVar);
        }
    }

    public static synchronized void h(Context context) {
        if (context == null) {
            throw new NullPointerException("context is null");
        }
        if (f3968a) {
            return;
        }
        anet.channel.status.b.f3972a = context;
        anet.channel.status.b.j();
        try {
            if (Build.VERSION.SDK_INT >= 24 && !anet.channel.status.b.f3986o) {
                NetworkInfo networkInfoD = anet.channel.status.b.d();
                anet.channel.status.b.f3973b = networkInfoD != null && networkInfoD.isConnected();
                anet.channel.status.b.f3987p.registerDefaultNetworkCallback(new g());
                t3.b.h(new h(), 3L, TimeUnit.SECONDS);
                anet.channel.status.b.f3986o = true;
            }
        } catch (Throwable unused) {
            ALog.e("awcn.NetworkStatusHelper", "[registerNetworkCallback]error.", null, new Object[0]);
        }
        f3968a = true;
    }
}
