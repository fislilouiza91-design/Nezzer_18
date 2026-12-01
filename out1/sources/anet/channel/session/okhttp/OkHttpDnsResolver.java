package anet.channel.session.okhttp;

import androidx.annotation.Keep;
import anet.channel.strategy.c;
import anet.channel.util.ALog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.android.okhttp.Dns;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import s3.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
public class OkHttpDnsResolver implements Dns {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "awcn.OkHttpDnsResolver";

    @Keep
    public List<InetAddress> lookup(String str) throws UnknownHostException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-605608887")) {
            return (List) iSurgeon.surgeon$dispatch("-605608887", new Object[]{this, str});
        }
        ALog.f(TAG, "dns_lookup_start", null, "host", str);
        ArrayList arrayList = new ArrayList();
        try {
            if (!b.a(str)) {
                arrayList.add(InetAddress.getByName(str));
                ALog.f(TAG, "dns_lookup_no_need", null, "host", str);
                return arrayList;
            }
            ArrayList<c.a> arrayListA = c.a(str);
            if (arrayListA != null && !arrayListA.isEmpty()) {
                Iterator<c.a> it = arrayListA.iterator();
                while (it.hasNext()) {
                    arrayList.add(InetAddress.getByName(it.next().a()));
                }
                ALog.f(TAG, "dns_lookup_success", null, "host", str, "address", arrayList);
                return arrayList;
            }
            List<InetAddress> listAsList = Arrays.asList(InetAddress.getAllByName(str));
            ALog.f(TAG, "dns_lookup_system", null, "host", str, "address", listAsList);
            return listAsList;
        } catch (Exception e10) {
            ALog.d(TAG, "dns_lookup_error.", null, e10, new Object[0]);
        }
    }
}
