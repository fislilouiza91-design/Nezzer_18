package anet.channel.session.okhttpsdk;

import androidx.annotation.Keep;
import anet.channel.util.ALog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okhttp3.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class OkHttpSDKCommonDns implements p {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f4495b;

    public OkHttpSDKCommonDns(ArrayList arrayList) {
        this.f4495b = arrayList;
    }

    public final void a(ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1655066885")) {
            iSurgeon.surgeon$dispatch("1655066885", new Object[]{this, arrayList});
        } else {
            this.f4495b = arrayList;
        }
    }

    @Override // okhttp3.p
    @Keep
    public List<InetAddress> lookup(String str) throws UnknownHostException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "233192392")) {
            return (List) iSurgeon.surgeon$dispatch("233192392", new Object[]{this, str});
        }
        ALog.f("awcn.CommonDnsResolver", "dns_lookup_start", null, "host", str);
        ArrayList arrayList = this.f4495b;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = this.f4495b.iterator();
        while (it.hasNext()) {
            arrayList2.add(InetAddress.getByName((String) it.next()));
        }
        ALog.f("awcn.CommonDnsResolver", "dns_lookup_end", null, "host", str, "address", arrayList2);
        return arrayList2;
    }
}
