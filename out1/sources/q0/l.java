package q0;

import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class l {
    public String url;
    public boolean isInit = false;
    public long startTime = 0;
    public long init = 0;
    public String performanceInfo = CodeInputView.EMPTY_TEXT;
    public int wvAppMonitor = 1;
    public c stat = new c(this);
    public a args = new a(this);
    public String protocolType = CodeInputView.EMPTY_TEXT;

    public class a {
        public int statusCode;
        public String via;
        public r.a netStat = null;
        public Map<String, Long> selfDefine = new ConcurrentHashMap();
        public Map<String, b> resStat = new ConcurrentHashMap();

        public a(l lVar) {
        }
    }

    public static class b {
        public long end;
        public int fromType;
        public r.a netStat;
        public long start;
        public int statusCode;
        public String via;
        public int verifyError = 0;
        public long verifyResTime = 0;
        public long verifyTime = 0;
        public long tcpTime = 0;
        public String protocolType = CodeInputView.EMPTY_TEXT;

        public Map<String, String> toUtMap() {
            r.a aVar = this.netStat;
            Map<String, String> map = aVar == null ? new HashMap<>() : l.toUtMap(aVar);
            int i10 = this.statusCode;
            if (i10 > 0) {
                map.put("statusCode", String.valueOf(i10));
            }
            String str = this.via;
            if (str != null) {
                map.put("via", str);
            }
            long j10 = this.start;
            if (j10 > 0) {
                map.put("start", String.valueOf(j10));
            }
            long j11 = this.end;
            if (j11 > 0) {
                map.put("end", String.valueOf(j11));
            }
            map.put("fromType", String.valueOf(this.fromType));
            map.put("protocolType", this.protocolType);
            map.put("tcpTime", String.valueOf(this.tcpTime));
            map.put("verifyError", String.valueOf(this.verifyError));
            map.put("verifyResTime", String.valueOf(this.verifyResTime));
            map.put("verifyTime", String.valueOf(this.verifyTime));
            return map;
        }
    }

    public class c {
        public long onLoad = 0;
        public long onDomLoad = 0;
        public int finish = 0;
        public int fromType = 1;
        public long firstByteTime = 0;
        public String packageAppVersion = CodeInputView.EMPTY_TEXT;
        public String packageAppName = CodeInputView.EMPTY_TEXT;
        public String appSeq = CodeInputView.EMPTY_TEXT;
        public long matchCost = -1;
        public int verifyError = 0;
        public long verifyResTime = 0;
        public long verifyTime = 0;
        public long allVerifyTime = 0;
        public int verifyCacheSize = 0;

        public c(l lVar) {
        }
    }

    public static b createNewResStatInstance() {
        return new b();
    }

    public static ArrayList<String> toUtArray(r.a aVar) {
        ArrayList<String> arrayList = new ArrayList<>();
        for (Map.Entry<String, String> entry : toUtMap(aVar).entrySet()) {
            arrayList.add(entry.getKey() + "=" + entry.getValue());
        }
        return arrayList;
    }

    public static Map<String, String> toUtMap(r.a aVar) {
        HashMap map = new HashMap();
        map.put("net_dnsTime", String.valueOf(aVar.dnsTime));
        map.put("net_isDNSTimeout", String.valueOf((int) aVar.isDNSTimeout));
        map.put("net_oneWayTime", String.valueOf(aVar.oneWayTime));
        map.put("net_tcpLinkDate", String.valueOf(aVar.tcpLinkDate));
        map.put("net_waitTime", String.valueOf(aVar.waitTime));
        map.put("net_postBodyTime", String.valueOf(aVar.postBodyTime));
        map.put("net_firstDataTime", String.valueOf(aVar.firstDataTime));
        map.put("net_serverRT", String.valueOf(aVar.serverRT));
        map.put("net_totalSize", String.valueOf(aVar.totalSize));
        map.put("net_recDataTime", String.valueOf(aVar.recDataTime));
        map.put("net_isSSL", String.valueOf(aVar.isSSL));
        map.put("net_dataSpeed", String.valueOf(aVar.dataSpeed));
        map.put("net_spdy", String.valueOf(aVar.spdy));
        return map;
    }

    public String[] toJsonStringDict() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("fromType=" + this.stat.fromType);
        if (!TextUtils.isEmpty(this.stat.appSeq)) {
            arrayList.add("PackageApp-Seq=" + this.stat.appSeq);
            arrayList.add("PackageApp-Version=" + this.stat.packageAppVersion);
            arrayList.add("PackageApp-Name=" + this.stat.packageAppName);
        }
        if (this.stat.onDomLoad > 0) {
            arrayList.add("domLoad=" + this.stat.onDomLoad);
        }
        if (((int) Math.ceil((Math.random() * 100.0d) + 0.5d)) <= j.getInstance().config.stat.resSample && !this.args.resStat.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            for (Map.Entry<String, b> entry : this.args.resStat.entrySet()) {
                if (entry.getValue().end - entry.getValue().start >= j.getInstance().config.stat.resTime) {
                    Map<String, String> utMap = entry.getValue().toUtMap();
                    utMap.put("url", entry.getKey());
                    jSONArray.put(new JSONObject(utMap));
                }
            }
            arrayList.add("resStat=" + jSONArray.toString());
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public HashMap<String, Object> toJsonStringMap() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("url", this.url);
        map.put("loadTime", Long.valueOf(this.stat.onLoad));
        map.put("isFinish", Integer.valueOf(this.stat.finish));
        map.put("firstByte", Long.valueOf(this.stat.firstByteTime));
        map.put("domLoad", Long.valueOf(this.stat.onDomLoad));
        map.put("fromType", Integer.valueOf(this.stat.fromType));
        map.put("matchCost", Long.valueOf(this.stat.matchCost));
        map.put("statusCode", Integer.valueOf(this.args.statusCode));
        map.put("packageappversion", this.stat.packageAppVersion);
        map.put("packageAppName", this.stat.packageAppName);
        map.put("verifyCacheSize", Integer.valueOf(this.stat.verifyCacheSize));
        map.put("via", this.args.via);
        map.put("verifyError", Integer.valueOf(this.stat.verifyError));
        map.put("verifyResTime", Long.valueOf(this.stat.verifyResTime));
        map.put("verifyTime", Long.valueOf(this.stat.verifyTime));
        map.put("allVerifyTime", Long.valueOf(this.stat.allVerifyTime));
        r.a aVar = this.args.netStat;
        if (aVar != null) {
            map.put("netStat", toUtArray(aVar));
        }
        if (!this.args.resStat.isEmpty() && ((int) Math.ceil((Math.random() * 100.0d) + 0.5d)) <= j.getInstance().config.stat.resSample) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, b> entry : this.args.resStat.entrySet()) {
                if (entry.getValue().end - entry.getValue().start > j.getInstance().config.stat.resTime) {
                    Map<String, String> utMap = entry.getValue().toUtMap();
                    String key = entry.getKey();
                    Uri uri = Uri.parse(key);
                    if (uri != null && uri.isHierarchical()) {
                        utMap.put("url", key);
                        arrayList.add(utMap);
                    }
                }
            }
            map.put("resStat", arrayList);
        }
        return map;
    }
}
