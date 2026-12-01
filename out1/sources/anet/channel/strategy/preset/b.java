package anet.channel.strategy.preset;

import android.text.TextUtils;
import anet.channel.g;
import anet.channel.strategy.ConnProtocol;
import anet.channel.strategy.IPConnStrategy;
import anet.channel.util.ALog;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.VerifyEntryActivity;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f4073g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f4074a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f4075b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap<String, List<IPConnStrategy>> f4076c = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashSet f4077d = new HashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f4078e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f4079f = new HashMap();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f4080a = new b();
    }

    public static void a(b bVar, AEStrategyPresetIp aEStrategyPresetIp) {
        bVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1526692236")) {
            iSurgeon.surgeon$dispatch("1526692236", new Object[]{bVar, aEStrategyPresetIp});
            return;
        }
        bVar.f4077d.addAll(aEStrategyPresetIp.c());
        JSONArray jSONArray = (JSONArray) JSON.parse(aEStrategyPresetIp.a());
        for (int i10 = 0; i10 < jSONArray.size(); i10++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i10);
            String string = jSONObject.getString("regionDomain");
            Iterator<Object> it = jSONObject.getJSONArray("coutryList").iterator();
            while (it.hasNext()) {
                String strValueOf = String.valueOf(it.next());
                if (!TextUtils.isEmpty(strValueOf)) {
                    bVar.f4078e.put(strValueOf, string);
                }
            }
        }
        JSONArray jSONArray2 = (JSONArray) JSON.parse(aEStrategyPresetIp.b());
        for (int i11 = 0; i11 < jSONArray2.size(); i11++) {
            JSONObject jSONObject2 = jSONArray2.getJSONObject(i11);
            String string2 = jSONObject2.getString("regionDomain");
            JSONArray jSONArray3 = jSONObject2.getJSONArray("ips");
            bVar.f4079f.put(string2, String.valueOf(jSONArray3.get(new Random().nextInt(jSONArray3.size()))));
        }
        bVar.f4075b = true;
    }

    public static b c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-668076854") ? (b) iSurgeon.surgeon$dispatch("-668076854", new Object[0]) : a.f4080a;
    }

    public final void b(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-100406387")) {
            iSurgeon.surgeon$dispatch("-100406387", new Object[]{this, str, str2});
            return;
        }
        String str3 = (String) this.f4078e.get(str2);
        if (str3 == null) {
            ALog.h("awcn.PresetIpInstance", "fillMap coutry2RegionMap get country empty", null, "country", str2, "host", str);
            return;
        }
        String str4 = (String) this.f4079f.get(str3);
        if (str4 == null) {
            ALog.h("awcn.PresetIpInstance", "fillMap get country ip empty", null, "country", str2, "regionDomain", str3, "host", str);
            return;
        }
        ConcurrentHashMap<String, List<IPConnStrategy>> concurrentHashMap = this.f4076c;
        concurrentHashMap.remove(str);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "144743230")) {
            iSurgeon2.surgeon$dispatch("144743230", new Object[]{this, str, str4});
            return;
        }
        List<IPConnStrategy> linkedList = concurrentHashMap.get(str);
        if (linkedList == null || linkedList.isEmpty()) {
            linkedList = new LinkedList<>();
        }
        IPConnStrategy iPConnStrategyCreate = IPConnStrategy.create(str4, 443, ConnProtocol.valueOf("http3", CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT), 10000, 10000, 1, 45000);
        iPConnStrategyCreate.setIpSource(3);
        linkedList.add(iPConnStrategyCreate);
        IPConnStrategy iPConnStrategyCreate2 = IPConnStrategy.create(str4, 443, ConnProtocol.HTTPS, 10000, 10000, 1, 0);
        iPConnStrategyCreate2.setIpSource(3);
        linkedList.add(iPConnStrategyCreate2);
        IPConnStrategy iPConnStrategyCreate3 = IPConnStrategy.create(str4, 80, ConnProtocol.HTTP, 10000, 10000, 1, 0);
        iPConnStrategyCreate3.setIpSource(3);
        linkedList.add(iPConnStrategyCreate3);
        concurrentHashMap.put(str, linkedList);
        ALog.f("awcn.PresetIpInstance", "addToPresetStrategyMap ", null, "currUserCountry", f4073g, "host", str, VerifyEntryActivity.SCENE_LIST, linkedList);
    }

    public final synchronized void d(AEStrategyPresetIp aEStrategyPresetIp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-401299384")) {
            iSurgeon.surgeon$dispatch("-401299384", new Object[]{this, aEStrategyPresetIp});
        } else {
            if (this.f4074a) {
                return;
            }
            this.f4074a = true;
            t3.b.g(new anet.channel.strategy.preset.a(this, aEStrategyPresetIp));
        }
    }

    public final List<IPConnStrategy> e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1685851246")) {
            return (List) iSurgeon.surgeon$dispatch("-1685851246", new Object[]{this, str});
        }
        if (!this.f4074a || !this.f4075b) {
            return Collections.EMPTY_LIST;
        }
        String str2 = f4073g;
        if (str2 == null || !str2.equals(g.e())) {
            String strE = g.e();
            f4073g = strE;
            b(str, strE);
        } else if (!this.f4076c.containsKey(str)) {
            b(str, f4073g);
        }
        return this.f4076c.get(str);
    }

    public final boolean f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "524811564")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("524811564", new Object[]{this, str})).booleanValue();
        }
        if (this.f4074a && this.f4075b) {
            return this.f4077d.contains(str);
        }
        return false;
    }
}
