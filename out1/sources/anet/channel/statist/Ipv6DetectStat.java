package anet.channel.statist;

import anet.channel.status.NetworkStatusHelper;
import anet.channel.status.b;
import anet.channel.util.ALog;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.util.Collections;
import java.util.Iterator;
import u3.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "ipv6_detect")
public class Ipv6DetectStat extends StatObject {

    @Dimension
    public String cip;

    @Dimension
    public long detectTime;

    @Dimension
    public String detectUrl;

    @Dimension
    public String host;

    @Dimension
    public String ip;

    @Dimension
    public int ipStack;

    @Dimension
    public int ipv4MTU;

    @Dimension
    public int ipv6MTU;

    @Dimension
    public String localIpv4;

    @Dimension
    public String localIpv6;

    @Dimension
    public String netType;

    @Dimension
    public int ret;

    public Ipv6DetectStat(String str) {
        this.host = str;
        boolean z10 = NetworkStatusHelper.f3968a;
        this.netType = b.f3975d;
        this.ipStack = j.f();
        this.ret = -1;
        try {
            for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                if (!networkInterface.getInterfaceAddresses().isEmpty()) {
                    String displayName = networkInterface.getDisplayName();
                    ALog.f("awcn.Inet64Util", "find NetworkInterface:" + displayName, null, new Object[0]);
                    if (displayName.toLowerCase().startsWith("wlan0")) {
                        boolean z11 = NetworkStatusHelper.f3968a;
                        if (b.f3974c.isWifi()) {
                            Iterator<InterfaceAddress> it = networkInterface.getInterfaceAddresses().iterator();
                            while (it.hasNext()) {
                                InetAddress address = it.next().getAddress();
                                if (address instanceof Inet6Address) {
                                    j.f16367e = address.getHostAddress();
                                    j.f16369g = networkInterface.getMTU();
                                } else if (address instanceof Inet4Address) {
                                    j.f16366d = address.getHostAddress();
                                    j.f16368f = networkInterface.getMTU();
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        this.localIpv4 = j.f16366d;
        this.localIpv6 = j.f16367e;
        this.ipv4MTU = j.f16368f;
        this.ipv6MTU = j.f16369g;
    }
}
