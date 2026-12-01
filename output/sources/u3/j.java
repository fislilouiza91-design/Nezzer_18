package u3;

import android.text.TextUtils;
import anet.channel.statist.NetTypeStat;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.ALog;
import com.aliexpress.module.navigation.service.pojo.WeexUrlConvertRule;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.security.InvalidParameterException;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import org.android.netutil.UdpConnectType;
import org.android.spdy.SpdyAgent;
import org.android.spdy.SpdySessionKind;
import org.android.spdy.SpdyVersion;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile String f70291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k f70292c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile int f70295f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile int f70296g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[][] f70290a = {new byte[]{-64, 0, 0, -86}, new byte[]{-64, 0, 0, -85}};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile String f70293d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile String f70294e = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ConcurrentHashMap<String, k> f70297h = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ConcurrentHashMap<String, Integer> f70298i = new ConcurrentHashMap<>();

    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f70299a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ NetTypeStat f70300b;

        /* JADX INFO: renamed from: u3.j$a$a, reason: collision with other inner class name */
        public class RunnableC0982a implements Runnable {
            public RunnableC0982a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                k kVarA;
                try {
                    boolean z12 = NetworkStatusHelper.f4507a;
                    if (a.this.f70299a.equals(j.d(anet.channel.status.b.f4513c))) {
                        ALog.e("awcn.Inet64Util", "startIpStackDetect double check", null, new Object[0]);
                        int iC = j.c();
                        a aVar = a.this;
                        if (aVar.f70300b.ipStackType != iC) {
                            j.f70298i.put(aVar.f70299a, Integer.valueOf(iC));
                            NetTypeStat netTypeStat = a.this.f70300b;
                            netTypeStat.lastIpStackType = netTypeStat.ipStackType;
                            netTypeStat.ipStackType = iC;
                        }
                        if ((iC == 2 || iC == 3) && (kVarA = j.a()) != null) {
                            j.f70297h.put(a.this.f70299a, kVarA);
                            a.this.f70300b.nat64Prefix = kVarA.toString();
                        }
                        if (anet.channel.g.o()) {
                            y2.a.f73674a.commitStat(a.this.f70300b);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }

        public a(String str, NetTypeStat netTypeStat) {
            this.f70299a = str;
            this.f70300b = netTypeStat;
        }

        @Override // java.lang.Runnable
        public final void run() {
            t3.b.f(9, new RunnableC0982a());
        }
    }

    static {
        f70291b = null;
        f70292c = null;
        try {
            f70292c = new k((Inet6Address) InetAddress.getAllByName("64:ff9b::")[0], 96);
            boolean z12 = NetworkStatusHelper.f4507a;
            f70291b = d(anet.channel.status.b.f4513c);
        } catch (Exception unused) {
        }
    }

    public static k a() throws UnknownHostException {
        InetAddress byName;
        int i12;
        byte b12;
        try {
            byName = InetAddress.getByName("ipv4only.arpa");
        } catch (Exception unused) {
            byName = null;
        }
        if (!(byName instanceof Inet6Address)) {
            if (!(byName instanceof Inet4Address)) {
                return null;
            }
            ALog.f("awcn.Inet64Util", "Resolved A: " + byName.toString(), null, new Object[0]);
            return null;
        }
        ALog.f("awcn.Inet64Util", "Resolved AAAA: " + byName.toString(), null, new Object[0]);
        byte[] address = byName.getAddress();
        if (address.length != 16) {
            return null;
        }
        for (int i13 = 12; i13 >= 0; i13--) {
            byte b13 = address[i13];
            byte[][] bArr = f70290a;
            byte[] bArr2 = bArr[0];
            if ((b13 & bArr2[0]) != 0) {
                int i14 = i13 + 1;
                if (address[i14] == 0) {
                    int i15 = i13 + 2;
                    if (address[i15] == 0 && ((b12 = address[(i12 = i13 + 3)]) == bArr2[3] || b12 == bArr[1][3])) {
                        address[i12] = 0;
                        address[i15] = 0;
                        address[i14] = 0;
                        address[i13] = 0;
                        return new k(Inet6Address.getByAddress("ipv4only.arpa", address, 0), i13 * 8);
                    }
                } else {
                    continue;
                }
            }
        }
        return null;
    }

    public static String b(String str) throws Exception {
        Inet4Address inet4Address = (Inet4Address) InetAddress.getByName(str);
        if (inet4Address == null) {
            throw new InvalidParameterException("address in null");
        }
        k kVar = f70297h.get(f70291b);
        if (kVar == null) {
            kVar = f70292c;
        }
        if (kVar == null) {
            throw new Exception("cannot get nat64 prefix");
        }
        byte[] address = inet4Address.getAddress();
        byte[] address2 = kVar.f70303b.getAddress();
        int i12 = kVar.f70302a / 8;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            int i15 = i13 + i12;
            if (i15 > 15 || i14 >= 4) {
                break;
            }
            if (i15 != 8) {
                address2[i15] = (byte) (address[i14] | address2[i15]);
                i14++;
            }
            i13++;
        }
        return InetAddress.getByAddress(address2).getHostAddress();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [int] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static int c() {
        Throwable th2;
        ?? r12;
        ?? r13;
        int iE;
        try {
            SpdyAgent.getInstance(anet.channel.g.d(), SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION);
            boolean zA = UdpConnectType.a();
            r12 = zA;
            if (UdpConnectType.b()) {
                r12 = (zA ? 1 : 0) | 2;
            }
            try {
                r13 = r12;
                r13 = r12;
                if (anet.channel.b.H0() && r12 == 3 && (iE = e()) == 1) {
                    r13 = r12;
                    ALog.e("awcn.Inet64Util", "startIpStackDetect", null, "ip stack", Integer.valueOf(r12 == true ? 1 : 0), "new stack", Integer.valueOf(iE));
                    r13 = iE;
                }
            } catch (Throwable th3) {
                th2 = th3;
                ALog.d("awcn.Inet64Util", "[detectIpStack]error.", null, th2, new Object[0]);
                r13 = r12;
            }
        } catch (Throwable th4) {
            th2 = th4;
            r12 = 0;
        }
        r13 = r12;
        ALog.e("awcn.Inet64Util", "startIpStackDetect", null, "ip stack", Integer.valueOf((int) r13), "detectType", "udp_connect");
        return r13;
    }

    public static String d(NetworkStatusHelper.NetworkStatus networkStatus) {
        if (networkStatus.isWifi()) {
            boolean z12 = NetworkStatusHelper.f4507a;
            String str = anet.channel.status.b.f4517g;
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            return android.taobao.windvane.embed.a.c("WIFI$", str);
        }
        if (!networkStatus.isMobile()) {
            return "UnknownNetwork";
        }
        StringBuilder sb2 = new StringBuilder(networkStatus.getType());
        sb2.append(WeexUrlConvertRule.KEY_QUERY_PATH_VALUE);
        boolean z13 = NetworkStatusHelper.f4507a;
        sb2.append(anet.channel.status.b.f4515e);
        return sb2.toString();
    }

    public static int e() throws SocketException {
        String str;
        int iIntValue;
        TreeMap treeMap = new TreeMap();
        Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
        while (true) {
            str = null;
            iIntValue = 0;
            if (!it.hasNext()) {
                break;
            }
            NetworkInterface networkInterface = (NetworkInterface) it.next();
            if (!networkInterface.getInterfaceAddresses().isEmpty()) {
                String displayName = networkInterface.getDisplayName();
                ALog.f("awcn.Inet64Util", android.taobao.windvane.embed.a.c("find NetworkInterface:", displayName), null, new Object[0]);
                Iterator<InterfaceAddress> it2 = networkInterface.getInterfaceAddresses().iterator();
                int i12 = 0;
                while (it2.hasNext()) {
                    InetAddress address = it2.next().getAddress();
                    if (address instanceof Inet6Address) {
                        Inet6Address inet6Address = (Inet6Address) address;
                        if (!inet6Address.isLoopbackAddress() && !inet6Address.isLinkLocalAddress() && !inet6Address.isAnyLocalAddress()) {
                            ALog.e("awcn.Inet64Util", "Found IPv6 address:" + inet6Address.toString(), null, new Object[0]);
                            i12 |= 2;
                        }
                    } else if (address instanceof Inet4Address) {
                        Inet4Address inet4Address = (Inet4Address) address;
                        if (!inet4Address.isLoopbackAddress() && !inet4Address.isLinkLocalAddress() && !inet4Address.isAnyLocalAddress() && !inet4Address.getHostAddress().startsWith("192.168.43.")) {
                            ALog.e("awcn.Inet64Util", "Found IPv4 address:" + inet4Address.toString(), null, new Object[0]);
                            i12 |= 1;
                        }
                    }
                }
                if (i12 != 0) {
                    treeMap.put(displayName.toLowerCase(), Integer.valueOf(i12));
                }
            }
        }
        if (treeMap.isEmpty()) {
            return 0;
        }
        if (treeMap.size() == 1) {
            return ((Integer) treeMap.firstEntry().getValue()).intValue();
        }
        boolean z12 = NetworkStatusHelper.f4507a;
        if (anet.channel.status.b.f4513c.isWifi()) {
            str = "wlan";
        } else if (anet.channel.status.b.f4513c.isMobile()) {
            str = "rmnet";
        }
        if (str != null) {
            for (Map.Entry entry : treeMap.entrySet()) {
                if (((String) entry.getKey()).startsWith(str)) {
                    iIntValue = ((Integer) entry.getValue()).intValue();
                    break;
                }
            }
        }
        return (iIntValue == 2 && treeMap.containsKey("v4-wlan0")) ? ((Integer) treeMap.remove("v4-wlan0")).intValue() | iIntValue : iIntValue;
    }

    public static int f() {
        Integer num = f70298i.get(f70291b);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static boolean g() {
        Integer num = f70298i.get(f70291b);
        return num != null && num.intValue() == 1;
    }

    public static boolean h() {
        Integer num;
        return anet.channel.b.F0() && (num = f70298i.get(f70291b)) != null && num.intValue() == 2;
    }

    public static void i() {
        boolean z12 = NetworkStatusHelper.f4507a;
        f70291b = d(anet.channel.status.b.f4513c);
        ConcurrentHashMap<String, Integer> concurrentHashMap = f70298i;
        if (concurrentHashMap.putIfAbsent(f70291b, 0) != null) {
            return;
        }
        int iC = c();
        concurrentHashMap.put(f70291b, Integer.valueOf(iC));
        NetTypeStat netTypeStat = new NetTypeStat();
        netTypeStat.ipStackType = iC;
        String str = f70291b;
        if (iC == 2 || iC == 3) {
            t3.b.h(new a(str, netTypeStat), 1500L, TimeUnit.MILLISECONDS);
        } else if (anet.channel.g.o()) {
            y2.a.f73674a.commitStat(netTypeStat);
        }
    }
}
