package q3;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import anet.channel.util.ALog;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g extends ConnectivityManager.NetworkCallback {
    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        super.onAvailable(network);
        ALog.f("awcn.NetworkStatusMonitor", "network onAvailable", null, new Object[0]);
        anet.channel.status.b.f4512b = true;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        super.onLinkPropertiesChanged(network, linkProperties);
        new ArrayList(linkProperties.getDnsServers());
        Context context = anet.channel.status.b.f4511a;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        super.onLost(network);
        ALog.f("awcn.NetworkStatusMonitor", "network onLost", null, new Object[0]);
        anet.channel.status.b.f4512b = false;
    }
}
