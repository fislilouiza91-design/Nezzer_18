package anetwork.channel;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import anet.channel.statist.AmdcStatistic;
import anet.channel.strategy.ConnProtocol;
import anet.channel.strategy.IPConnStrategy;
import anet.channel.util.ALog;
import anet.channel.v;
import anetwork.channel.aidl.NetworkResponse;
import anetwork.channel.statist.StatisticData;
import com.alibaba.analytics.core.model.Log;
import java.io.Serializable;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AMDCNetworkRequester implements r3.d.c, Serializable {
    static final String TAG = "awcn.AMDCNetworkRequester";

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final AMDCNetworkRequester f4238a = new AMDCNetworkRequester();
    }

    public static AMDCNetworkRequester getInstance() {
        return a.f4238a;
    }

    @Override // r3.d.c
    public r3.d.b onRequest(String str, Map<String, String> map, AmdcStatistic amdcStatistic, String str2) {
        String string;
        String strA = r3.c.a();
        if (TextUtils.isEmpty(strA)) {
            throw new IllegalStateException("amdc server domain is null");
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Uri uri = Uri.parse(str);
        String host = uri.getHost();
        int port = uri.getPort();
        if (s3.b.a(host)) {
            string = str;
        } else {
            IPConnStrategy iPConnStrategyCreate = IPConnStrategy.create(host, port, ConnProtocol.HTTPS, 10000, 10000, 0, 45000);
            try {
                string = new URI(uri.getScheme(), uri.getUserInfo(), strA, uri.getPort(), uri.getPath(), uri.getQuery(), uri.getFragment()).toString();
            } catch (URISyntaxException unused) {
                string = str;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(iPConnStrategyCreate);
            v.f4170t.put(strA, arrayList);
        }
        r3.d.b bVar = new r3.d.b();
        y3.a aVar = new y3.a(anet.channel.g.d(), 1);
        anetwork.channel.entity.j jVar = new anetwork.channel.entity.j(string);
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList2.add(new anetwork.channel.entity.k(entry.getKey(), entry.getValue()));
        }
        jVar.f4350e = arrayList2;
        jVar.f4349d = "POST";
        jVar.f4352g = "UTF-8";
        jVar.f4347b = false;
        jVar.f4357l = str2;
        NetworkResponse networkResponseF = aVar.f(jVar);
        v.f4170t.remove(strA);
        int statusCode = networkResponseF.getStatusCode();
        Map<String, List<String>> connHeadFields = networkResponseF.getConnHeadFields();
        byte[] bytedata = networkResponseF.getBytedata();
        StatisticData statisticData = networkResponseF.getStatisticData();
        bVar.f15597a = statusCode;
        bVar.f15598b = networkResponseF.getDesc();
        if (statusCode == 200) {
            bVar.f15599c = new String(Base64.decode(bytedata, 0));
        }
        bVar.f15600d = connHeadFields;
        int i10 = statisticData != null ? statisticData.useOkHttp : 0;
        amdcStatistic.useOkHttp = i10;
        ALog.f(TAG, "send amdc network finish", null, "useOkHttp", Integer.valueOf(i10), Log.FIELD_NAME_TIME, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        return bVar;
    }
}
