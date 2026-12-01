package r3;

import android.os.Build;
import android.text.TextUtils;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.k;
import anet.channel.util.ALog;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.SecException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;
import u3.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Code duplicated, block: B:107:0x026e  */
    /* JADX WARN: Code duplicated, block: B:109:0x027d  */
    /* JADX WARN: Code duplicated, block: B:112:0x028e  */
    /* JADX WARN: Code duplicated, block: B:115:0x029f  */
    /* JADX WARN: Code duplicated, block: B:118:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:122:0x032c  */
    /* JADX WARN: Code duplicated, block: B:124:0x0332  */
    /* JADX WARN: Code duplicated, block: B:126:0x0338  */
    /* JADX WARN: Code duplicated, block: B:130:0x0353  */
    /* JADX WARN: Code duplicated, block: B:133:0x0390 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:134:0x0391  */
    /* JADX WARN: Code duplicated, block: B:71:0x0185  */
    /* JADX WARN: Code duplicated, block: B:72:0x0195  */
    /* JADX WARN: Code duplicated, block: B:74:0x019e  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:85:0x01df A[LOOP:1: B:83:0x01d9->B:85:0x01df, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:88:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:92:0x020e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0219  */
    /* JADX WARN: Code duplicated, block: B:96:0x021d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0257  */
    /* JADX WARN: Instruction removed from duplicated block: B:115:0x029f, please report this as an issue */
    public static Map a(Map<String, Object> map) throws SecException {
        String str;
        String str2;
        h hVar;
        ISurgeon iSurgeon;
        Object obj;
        int iF;
        int iIntValue;
        ISurgeon iSurgeon2;
        StringBuilder sb2;
        Iterator it;
        String string;
        String str3;
        HashMap map2;
        h hVar2;
        String strB;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1052995667")) {
            return (Map) iSurgeon3.surgeon$dispatch("1052995667", new Object[]{map});
        }
        h hVarC = a.c();
        boolean zV = anet.channel.b.v();
        if (hVarC == null || TextUtils.isEmpty(hVarC.getAppkey())) {
            ALog.e("awcn.amdc.DispatchParamBuilder", "amdc sign is null or appkey is empty", null, new Object[0]);
            return null;
        }
        boolean z10 = NetworkStatusHelper.f3968a;
        NetworkStatusHelper.NetworkStatus networkStatus = anet.channel.status.b.f3974c;
        if (!NetworkStatusHelper.d()) {
            ALog.e("awcn.amdc.DispatchParamBuilder", "no network, don't send amdc request", null, new Object[0]);
            return null;
        }
        map.put("appkey", hVarC.getAppkey());
        if (!zV) {
            str = "6.1";
        } else if (anet.channel.b.k1()) {
            str = "6.0";
        } else if (anet.channel.b.I()) {
            str = "7.0";
        } else {
            str = anet.channel.b.G() ? "5.3" : "5.2";
        }
        if (!TextUtils.isEmpty(str)) {
            map.put("v", str);
        }
        map.put("platform", "android");
        if (zV) {
            map.put("platformVersion", Build.VERSION.RELEASE);
        }
        boolean zO = anet.channel.b.O();
        if (!TextUtils.isEmpty(anet.channel.g.k())) {
            map.put("sid", zO ? anet.channel.g.k() : CodeInputView.EMPTY_TEXT);
        }
        if (zV && !TextUtils.isEmpty(anet.channel.g.l())) {
            map.put("deviceId", anet.channel.g.l());
        }
        map.put("netType", networkStatus.toString());
        String str4 = "lng";
        if (zV) {
            if (networkStatus.isWifi()) {
                map.put("bssid", zO ? anet.channel.status.b.f3978g : CodeInputView.EMPTY_TEXT);
            }
            map.put("carrier", anet.channel.status.b.f3979h);
            map.put("mnc", anet.channel.status.b.f3980i);
            map.put("lat", String.valueOf(0.0d));
            map.put("lng", String.valueOf(0.0d));
        }
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, String> entry : a.b().entrySet()) {
                hVar = hVarC;
                try {
                    str2 = str4;
                    try {
                        jSONObject.put(entry.getKey(), entry.getValue());
                        str4 = str2;
                        hVarC = hVar;
                    } catch (Exception unused) {
                        ALog.e("awcn.amdc.DispatchParamBuilder", "other set error.", null, new Object[0]);
                        map.put("channel", a.f15574d);
                        map.put("appName", a.f15575e);
                        map.put("appVersion", a.f15576f);
                        iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "1600991501")) {
                            obj = "lat";
                            iIntValue = ((Integer) iSurgeon.surgeon$dispatch("1600991501", new Object[0])).intValue();
                        } else {
                            obj = "lat";
                            iF = j.f();
                            if (iF == 2) {
                                iIntValue = 2;
                            } else if (iF != 3) {
                                iIntValue = 4;
                            } else {
                                iIntValue = 1;
                            }
                        }
                        map.put("stackType", Integer.toString(iIntValue));
                        iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "775087559")) {
                            string = (String) iSurgeon2.surgeon$dispatch("775087559", new Object[]{map});
                        } else {
                            Set set = (Set) map.remove("hosts");
                            sb2 = new StringBuilder();
                            it = set.iterator();
                            while (it.hasNext()) {
                                sb2.append((String) it.next());
                                sb2.append(' ');
                            }
                            if (sb2.length() > 0) {
                                sb2.deleteCharAt(sb2.length() - 1);
                            }
                            string = sb2.toString();
                        }
                        map.put("domain", string);
                        if (!TextUtils.isEmpty(CodeInputView.EMPTY_TEXT)) {
                            map.put("abStrategy", CodeInputView.EMPTY_TEXT);
                        }
                        if (hVar.a()) {
                            str3 = "sec";
                        } else {
                            str3 = "noSec";
                        }
                        map.put("signType", str3);
                        map.put("t", String.valueOf(System.currentTimeMillis()));
                        map.put("netDetectKey", k.d().c());
                        map.put("netDetectSorted", String.valueOf(anet.channel.b.T0()));
                        map2 = new HashMap();
                        if (zV) {
                            map2.put("platformVersion", Build.VERSION.RELEASE);
                            if (!TextUtils.isEmpty(anet.channel.g.l())) {
                                map2.put("deviceId", anet.channel.g.l());
                            }
                            if (!TextUtils.isEmpty(anet.channel.g.k())) {
                                map2.put("sid", anet.channel.g.k());
                            }
                            if (!TextUtils.isEmpty(anet.channel.g.i())) {
                                map2.put("country", anet.channel.g.i());
                                ALog.f("awcn.amdc.DispatchParamBuilder", "setUserIdAndCountry amdc country: " + anet.channel.g.i(), null, new Object[0]);
                            }
                            if (networkStatus.isWifi()) {
                                map2.put("bssid", anet.channel.status.b.f3978g);
                            }
                            map2.put("carrier", anet.channel.status.b.f3979h);
                            map2.put("mnc", anet.channel.status.b.f3980i);
                            map2.put(obj, String.valueOf(0.0d));
                            map2.put(str2, String.valueOf(0.0d));
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            hVar2 = hVar;
                            String strB2 = hVar2.b(new JSONObject(map2).toString());
                            ALog.f("awcn.amdc.DispatchParamBuilder", "amdc [aesEncryptStr]", null, "secData", map2, "aesEncryptTime", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                            map.put("secData", strB2);
                        } else {
                            map2.put("platformVersion", Build.VERSION.RELEASE);
                            if (!TextUtils.isEmpty(anet.channel.g.l())) {
                                map2.put("deviceId", anet.channel.g.l());
                            }
                            if (!TextUtils.isEmpty(anet.channel.g.k())) {
                                map2.put("sid", anet.channel.g.k());
                            }
                            if (!TextUtils.isEmpty(anet.channel.g.i())) {
                                map2.put("country", anet.channel.g.i());
                                ALog.f("awcn.amdc.DispatchParamBuilder", "setUserIdAndCountry amdc country: " + anet.channel.g.i(), null, new Object[0]);
                            }
                            if (networkStatus.isWifi()) {
                                map2.put("bssid", anet.channel.status.b.f3978g);
                            }
                            map2.put("carrier", anet.channel.status.b.f3979h);
                            map2.put("mnc", anet.channel.status.b.f3980i);
                            map2.put(obj, String.valueOf(0.0d));
                            map2.put(str2, String.valueOf(0.0d));
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            hVar2 = hVar;
                            String strB3 = hVar2.b(new JSONObject(map2).toString());
                            ALog.f("awcn.amdc.DispatchParamBuilder", "amdc [aesEncryptStr]", null, "secData", map2, "aesEncryptTime", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2));
                            map.put("secData", strB3);
                        }
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        if (!zV) {
                            HashMap map3 = new HashMap();
                            map3.putAll(map);
                            map3.putAll(map2);
                            strB = b(hVar2, map3);
                        } else if (TextUtils.equals(str, "5.3")) {
                            HashMap map4 = new HashMap();
                            map4.putAll(map);
                            map4.putAll(map2);
                            strB = b(hVar2, map4);
                        } else {
                            HashMap map5 = new HashMap();
                            map5.putAll(map);
                            map5.putAll(map2);
                            strB = b(hVar2, map5);
                        }
                        ALog.f("awcn.amdc.DispatchParamBuilder", "amdc [buildParamMap]", null, "signTime", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis3), "map", map);
                        if (TextUtils.isEmpty(strB)) {
                            return null;
                        }
                        map.put("sign", strB);
                        map.put("networkId", NetworkStatusHelper.c(networkStatus));
                        return map;
                    }
                } catch (Exception unused2) {
                    str2 = str4;
                    ALog.e("awcn.amdc.DispatchParamBuilder", "other set error.", null, new Object[0]);
                    map.put("channel", a.f15574d);
                    map.put("appName", a.f15575e);
                    map.put("appVersion", a.f15576f);
                    iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "1600991501")) {
                        obj = "lat";
                        iIntValue = ((Integer) iSurgeon.surgeon$dispatch("1600991501", new Object[0])).intValue();
                    } else {
                        obj = "lat";
                        iF = j.f();
                        if (iF == 2) {
                            iIntValue = 2;
                        } else if (iF != 3) {
                            iIntValue = 4;
                        } else {
                            iIntValue = 1;
                        }
                    }
                    map.put("stackType", Integer.toString(iIntValue));
                    iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "775087559")) {
                        string = (String) iSurgeon2.surgeon$dispatch("775087559", new Object[]{map});
                    } else {
                        Set set2 = (Set) map.remove("hosts");
                        sb2 = new StringBuilder();
                        it = set2.iterator();
                        while (it.hasNext()) {
                            sb2.append((String) it.next());
                            sb2.append(' ');
                        }
                        if (sb2.length() > 0) {
                            sb2.deleteCharAt(sb2.length() - 1);
                        }
                        string = sb2.toString();
                    }
                    map.put("domain", string);
                    if (!TextUtils.isEmpty(CodeInputView.EMPTY_TEXT)) {
                        map.put("abStrategy", CodeInputView.EMPTY_TEXT);
                    }
                    if (hVar.a()) {
                        str3 = "sec";
                    } else {
                        str3 = "noSec";
                    }
                    map.put("signType", str3);
                    map.put("t", String.valueOf(System.currentTimeMillis()));
                    map.put("netDetectKey", k.d().c());
                    map.put("netDetectSorted", String.valueOf(anet.channel.b.T0()));
                    map2 = new HashMap();
                    if (zV) {
                        map2.put("platformVersion", Build.VERSION.RELEASE);
                        if (!TextUtils.isEmpty(anet.channel.g.l())) {
                            map2.put("deviceId", anet.channel.g.l());
                        }
                        if (!TextUtils.isEmpty(anet.channel.g.k())) {
                            map2.put("sid", anet.channel.g.k());
                        }
                        if (!TextUtils.isEmpty(anet.channel.g.i())) {
                            map2.put("country", anet.channel.g.i());
                            ALog.f("awcn.amdc.DispatchParamBuilder", "setUserIdAndCountry amdc country: " + anet.channel.g.i(), null, new Object[0]);
                        }
                        if (networkStatus.isWifi()) {
                            map2.put("bssid", anet.channel.status.b.f3978g);
                        }
                        map2.put("carrier", anet.channel.status.b.f3979h);
                        map2.put("mnc", anet.channel.status.b.f3980i);
                        map2.put(obj, String.valueOf(0.0d));
                        map2.put(str2, String.valueOf(0.0d));
                        long jCurrentTimeMillis4 = System.currentTimeMillis();
                        hVar2 = hVar;
                        String strB4 = hVar2.b(new JSONObject(map2).toString());
                        ALog.f("awcn.amdc.DispatchParamBuilder", "amdc [aesEncryptStr]", null, "secData", map2, "aesEncryptTime", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis4));
                        map.put("secData", strB4);
                    } else {
                        map2.put("platformVersion", Build.VERSION.RELEASE);
                        if (!TextUtils.isEmpty(anet.channel.g.l())) {
                            map2.put("deviceId", anet.channel.g.l());
                        }
                        if (!TextUtils.isEmpty(anet.channel.g.k())) {
                            map2.put("sid", anet.channel.g.k());
                        }
                        if (!TextUtils.isEmpty(anet.channel.g.i())) {
                            map2.put("country", anet.channel.g.i());
                            ALog.f("awcn.amdc.DispatchParamBuilder", "setUserIdAndCountry amdc country: " + anet.channel.g.i(), null, new Object[0]);
                        }
                        if (networkStatus.isWifi()) {
                            map2.put("bssid", anet.channel.status.b.f3978g);
                        }
                        map2.put("carrier", anet.channel.status.b.f3979h);
                        map2.put("mnc", anet.channel.status.b.f3980i);
                        map2.put(obj, String.valueOf(0.0d));
                        map2.put(str2, String.valueOf(0.0d));
                        long jCurrentTimeMillis5 = System.currentTimeMillis();
                        hVar2 = hVar;
                        String strB5 = hVar2.b(new JSONObject(map2).toString());
                        ALog.f("awcn.amdc.DispatchParamBuilder", "amdc [aesEncryptStr]", null, "secData", map2, "aesEncryptTime", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis5));
                        map.put("secData", strB5);
                    }
                    long jCurrentTimeMillis6 = System.currentTimeMillis();
                    if (!zV) {
                        HashMap map6 = new HashMap();
                        map6.putAll(map);
                        map6.putAll(map2);
                        strB = b(hVar2, map6);
                    } else if (TextUtils.equals(str, "5.3")) {
                        HashMap map7 = new HashMap();
                        map7.putAll(map);
                        map7.putAll(map2);
                        strB = b(hVar2, map7);
                    } else {
                        HashMap map8 = new HashMap();
                        map8.putAll(map);
                        map8.putAll(map2);
                        strB = b(hVar2, map8);
                    }
                    ALog.f("awcn.amdc.DispatchParamBuilder", "amdc [buildParamMap]", null, "signTime", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis6), "map", map);
                    if (TextUtils.isEmpty(strB)) {
                        return null;
                    }
                    map.put("sign", strB);
                    map.put("networkId", NetworkStatusHelper.c(networkStatus));
                    return map;
                }
            }
            str2 = str4;
            hVar = hVarC;
            if (jSONObject.length() > 0) {
                map.put("other", jSONObject.toString());
            }
        } catch (Exception unused3) {
            str2 = str4;
            hVar = hVarC;
        }
        map.put("channel", a.f15574d);
        map.put("appName", a.f15575e);
        map.put("appVersion", a.f15576f);
        iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1600991501")) {
            obj = "lat";
            iIntValue = ((Integer) iSurgeon.surgeon$dispatch("1600991501", new Object[0])).intValue();
        } else {
            obj = "lat";
            iF = j.f();
            if (iF == 2) {
                iIntValue = 2;
            } else if (iF != 3) {
                iIntValue = 4;
            } else {
                iIntValue = 1;
            }
        }
        map.put("stackType", Integer.toString(iIntValue));
        iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "775087559")) {
            string = (String) iSurgeon2.surgeon$dispatch("775087559", new Object[]{map});
        } else {
            Set set3 = (Set) map.remove("hosts");
            sb2 = new StringBuilder();
            it = set3.iterator();
            while (it.hasNext()) {
                sb2.append((String) it.next());
                sb2.append(' ');
            }
            if (sb2.length() > 0) {
                sb2.deleteCharAt(sb2.length() - 1);
            }
            string = sb2.toString();
        }
        map.put("domain", string);
        if (!TextUtils.isEmpty(CodeInputView.EMPTY_TEXT)) {
            map.put("abStrategy", CodeInputView.EMPTY_TEXT);
        }
        if (hVar.a()) {
            str3 = "sec";
        } else {
            str3 = "noSec";
        }
        map.put("signType", str3);
        map.put("t", String.valueOf(System.currentTimeMillis()));
        map.put("netDetectKey", k.d().c());
        map.put("netDetectSorted", String.valueOf(anet.channel.b.T0()));
        map2 = new HashMap();
        if (zV || ((TextUtils.equals(str, "5.3") || TextUtils.equals(str, "7.0")) && anet.channel.b.G())) {
            map2.put("platformVersion", Build.VERSION.RELEASE);
            if (!TextUtils.isEmpty(anet.channel.g.l())) {
                map2.put("deviceId", anet.channel.g.l());
            }
            if (!TextUtils.isEmpty(anet.channel.g.k())) {
                map2.put("sid", anet.channel.g.k());
            }
            if (!TextUtils.isEmpty(anet.channel.g.i())) {
                map2.put("country", anet.channel.g.i());
                ALog.f("awcn.amdc.DispatchParamBuilder", "setUserIdAndCountry amdc country: " + anet.channel.g.i(), null, new Object[0]);
            }
            if (networkStatus.isWifi()) {
                map2.put("bssid", anet.channel.status.b.f3978g);
            }
            map2.put("carrier", anet.channel.status.b.f3979h);
            map2.put("mnc", anet.channel.status.b.f3980i);
            map2.put(obj, String.valueOf(0.0d));
            map2.put(str2, String.valueOf(0.0d));
            long jCurrentTimeMillis7 = System.currentTimeMillis();
            hVar2 = hVar;
            String strB6 = hVar2.b(new JSONObject(map2).toString());
            ALog.f("awcn.amdc.DispatchParamBuilder", "amdc [aesEncryptStr]", null, "secData", map2, "aesEncryptTime", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis7));
            map.put("secData", strB6);
        } else {
            hVar2 = hVar;
        }
        long jCurrentTimeMillis8 = System.currentTimeMillis();
        if (!zV) {
            HashMap map9 = new HashMap();
            map9.putAll(map);
            map9.putAll(map2);
            strB = b(hVar2, map9);
        } else if ((TextUtils.equals(str, "5.3") || TextUtils.equals(str, "7.0")) && anet.channel.b.G()) {
            HashMap map10 = new HashMap();
            map10.putAll(map);
            map10.putAll(map2);
            strB = b(hVar2, map10);
        } else {
            strB = b(hVar2, map);
        }
        ALog.f("awcn.amdc.DispatchParamBuilder", "amdc [buildParamMap]", null, "signTime", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis8), "map", map);
        if (TextUtils.isEmpty(strB)) {
            return null;
        }
        map.put("sign", strB);
        map.put("networkId", NetworkStatusHelper.c(networkStatus));
        return map;
    }

    public static String b(h hVar, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-745643262")) {
            return (String) iSurgeon.surgeon$dispatch("-745643262", new Object[]{hVar, map});
        }
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append(s3.b.e((String) androidx.recyclerview.widget.d.c((String) androidx.recyclerview.widget.d.c((String) androidx.recyclerview.widget.d.c((String) androidx.recyclerview.widget.d.c((String) androidx.recyclerview.widget.d.c((String) androidx.recyclerview.widget.d.c((String) androidx.recyclerview.widget.d.c((String) androidx.recyclerview.widget.d.c((String) androidx.recyclerview.widget.d.c((String) androidx.recyclerview.widget.d.c((String) androidx.recyclerview.widget.d.c((String) androidx.recyclerview.widget.d.c((String) androidx.recyclerview.widget.d.c((String) androidx.recyclerview.widget.d.c((String) androidx.recyclerview.widget.d.c((String) androidx.recyclerview.widget.d.c((String) androidx.recyclerview.widget.d.c((String) androidx.recyclerview.widget.d.c((String) androidx.recyclerview.widget.d.c((String) androidx.recyclerview.widget.d.c((String) androidx.recyclerview.widget.d.c((String) androidx.recyclerview.widget.d.c((String) androidx.recyclerview.widget.d.c(map.get("appkey"), sb2, "&", map, "domain"), sb2, "&", map, "appName"), sb2, "&", map, "appVersion"), sb2, "&", map, "bssid"), sb2, "&", map, "channel"), sb2, "&", map, "deviceId"), sb2, "&", map, "lat"), sb2, "&", map, "lng"), sb2, "&", map, "machine"), sb2, "&", map, "netType"), sb2, "&", map, "other"), sb2, "&", map, "platform"), sb2, "&", map, "platformVersion"), sb2, "&", map, "preIp"), sb2, "&", map, "sid"), sb2, "&", map, "t"), sb2, "&", map, "v"), sb2, "&", map, "signType"), sb2, "&", map, "cv"), sb2, "&", map, "carrier"), sb2, "&", map, "mnc"), sb2, "&", map, "stackType"), sb2, "&", map, "abStrategy")));
        try {
            return hVar.sign(sb2.toString());
        } catch (Exception e10) {
            ALog.d("awcn.amdc.DispatchParamBuilder", "get sign failed", null, e10, new Object[0]);
            return null;
        }
    }
}
