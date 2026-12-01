package com.aliexpress.framework.pojo;

import androidx.annotation.NonNull;
import aq0.a0;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import d20.c;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class DnsList {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final boolean parseJsonMapper = false;
    public List<Dns> ruleList;

    public static class Dns implements Comparable<Dns> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: ip, reason: collision with root package name */
        public String f27615ip;
        public String netType;
        public String pattern;
        public int priority;

        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1768488969")) {
                return (String) iSurgeon.surgeon$dispatch("1768488969", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("Dns{ip='");
            sb2.append(this.f27615ip);
            sb2.append("', pattern='");
            sb2.append(this.pattern);
            sb2.append("', priority=");
            sb2.append(this.priority);
            sb2.append(", netType='");
            return a0.b(sb2, this.netType, "'}");
        }

        @Override // java.lang.Comparable
        public int compareTo(@NonNull Dns dns) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-401817780")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-401817780", new Object[]{this, dns})).intValue();
            }
            if (dns == null) {
                return 1;
            }
            return dns.priority - this.priority;
        }
    }

    private static DnsList parsJsonMapper(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2084568940")) {
            return (DnsList) iSurgeon.surgeon$dispatch("2084568940", new Object[]{str});
        }
        int i12 = ie.a.f55925a;
        return (DnsList) JSON.parseObject(str, DnsList.class);
    }

    public static DnsList parse(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-576478898") ? (DnsList) iSurgeon.surgeon$dispatch("-576478898", new Object[]{str}) : parseDirect(str);
    }

    private static DnsList parseDirect(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "717095973")) {
            return (DnsList) iSurgeon.surgeon$dispatch("717095973", new Object[]{str});
        }
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONArray("ruleList");
            DnsList dnsList = new DnsList();
            dnsList.ruleList = new ArrayList();
            for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                JSONObject jSONObject = (JSONObject) jSONArray.get(i12);
                Dns dns = new Dns();
                dns.f27615ip = jSONObject.getString("ip");
                dns.pattern = jSONObject.getString("pattern");
                dns.priority = jSONObject.getInt("priority");
                dns.netType = jSONObject.getString("netType");
                dnsList.ruleList.add(dns);
            }
            return dnsList;
        } catch (JSONException e12) {
            l.d("", e12, new Object[0]);
            return null;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "991654500") ? (String) iSurgeon.surgeon$dispatch("991654500", new Object[]{this}) : c.a(new StringBuilder("DnsList{ruleList="), this.ruleList, '}');
    }
}
