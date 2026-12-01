package anet.channel.session.okhttp;

import androidx.annotation.Keep;
import anet.channel.util.ALog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.android.okhttp.Dns;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
public class CommonDnsResolver implements Dns {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private List<String> mIps;

    public CommonDnsResolver(List<String> list) {
        this.mIps = list;
    }

    @Keep
    public List<InetAddress> lookup(String str) throws UnknownHostException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "132968194")) {
            return (List) iSurgeon.surgeon$dispatch("132968194", new Object[]{this, str});
        }
        ALog.f("awcn.CommonDnsResolver", "dns_lookup_start", null, "host", str);
        List<String> list = this.mIps;
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.mIps.iterator();
        while (it.hasNext()) {
            arrayList.add(InetAddress.getByName(it.next()));
        }
        ALog.f("awcn.CommonDnsResolver", "dns_lookup_end", null, "host", str, "address", arrayList);
        return arrayList;
    }

    public void setIps(List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2106144156")) {
            iSurgeon.surgeon$dispatch("2106144156", new Object[]{this, list});
        } else {
            this.mIps = list;
        }
    }
}
