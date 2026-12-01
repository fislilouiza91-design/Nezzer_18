package jh;

import android.content.Context;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f14241a = -1;

    /* JADX WARN: Code duplicated, block: B:49:0x0107 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x013d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0109 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static int a() throws SocketException {
        String str;
        String str2;
        int iIntValue = 0;
        TreeMap treeMap = new TreeMap();
        for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
            if (!networkInterface.getInterfaceAddresses().isEmpty()) {
                String displayName = networkInterface.getDisplayName();
                ph.e.f("Inet64Util", "find NetworkInterface", displayName);
                Iterator<InterfaceAddress> it = networkInterface.getInterfaceAddresses().iterator();
                int i10 = 0;
                while (it.hasNext()) {
                    InetAddress address = it.next().getAddress();
                    if (address instanceof Inet6Address) {
                        Inet6Address inet6Address = (Inet6Address) address;
                        if (!inet6Address.isLoopbackAddress() && !inet6Address.isLinkLocalAddress() && !inet6Address.isAnyLocalAddress()) {
                            ph.e.j("Inet64Util", "Found IPv6 address", inet6Address.toString());
                            i10 |= 2;
                        }
                    } else if (address instanceof Inet4Address) {
                        Inet4Address inet4Address = (Inet4Address) address;
                        if (!inet4Address.isLoopbackAddress() && !inet4Address.isLinkLocalAddress() && !inet4Address.isAnyLocalAddress() && !inet4Address.getHostAddress().startsWith("192.168.43.")) {
                            ph.e.f("Inet64Util", "Found IPv4 address", inet4Address.toString());
                            i10 |= 1;
                        }
                    }
                }
                if (i10 != 0) {
                    treeMap.put(displayName.toLowerCase(), Integer.valueOf(i10));
                }
            }
        }
        if (treeMap.isEmpty()) {
            return 0;
        }
        if (treeMap.size() == 1) {
            return ((Integer) treeMap.firstEntry().getValue()).intValue();
        }
        Context context = fh.c.E.f13359b;
        String[] strArr = kh.e.f14457a;
        if (context != null) {
            try {
                kh.e.c(context);
                if (kh.e.f14457a[0].equals("Wi-Fi")) {
                    ph.e.f("NetworkUtil", "isWifi");
                    str = "wlan";
                } else if (context != null) {
                    try {
                        kh.e.c(context);
                        str2 = kh.e.f14457a[0];
                        if (!str2.equals("2G") || str2.equals("3G") || str2.equals("4G") || str2.equals("2G/3G")) {
                            ph.e.f("NetworkUtil", "isMobile");
                            str = "rmnet";
                        } else {
                            str = null;
                        }
                    } catch (Exception unused) {
                    }
                } else {
                    str = null;
                }
            } catch (Exception unused2) {
            }
        } else if (context != null) {
            kh.e.c(context);
            str2 = kh.e.f14457a[0];
            if (str2.equals("2G")) {
            }
            ph.e.f("NetworkUtil", "isMobile");
            str = "rmnet";
        } else {
            str = null;
        }
        if (str != null) {
            for (Map.Entry entry : treeMap.entrySet()) {
                if (((String) entry.getKey()).startsWith(str)) {
                    iIntValue = ((Integer) entry.getValue()).intValue();
                    break;
                }
            }
        }
        if (iIntValue == 2 && treeMap.containsKey("v4-wlan0")) {
            return 3;
        }
        return iIntValue;
    }
}
