package com.alibaba.aliexpress.gundam.ocean.netscene;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap<String, String> f7838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map f7839b;

    public final synchronized String a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-854615118")) {
            return (String) iSurgeon.surgeon$dispatch("-854615118", new Object[]{this, str});
        }
        return this.f7838a.get(str);
    }

    public final synchronized Map<String, String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1460869367")) {
            return (Map) iSurgeon.surgeon$dispatch("-1460869367", new Object[]{this});
        }
        return (Map) this.f7838a.clone();
    }

    public final synchronized Object c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "121297645")) {
            return iSurgeon.surgeon$dispatch("121297645", new Object[]{this});
        }
        return this.f7839b;
    }

    public final synchronized Map<String, String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-981231282")) {
            return (Map) iSurgeon.surgeon$dispatch("-981231282", new Object[]{this});
        }
        return this.f7838a;
    }

    public final Map<String, String> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "83590980") ? (Map) iSurgeon.surgeon$dispatch("83590980", new Object[]{this}) : this.f7838a;
    }

    public final synchronized void f(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2043284705")) {
            iSurgeon.surgeon$dispatch("-2043284705", new Object[]{this, str, str2});
        } else {
            this.f7838a.put(str, str2);
        }
    }

    public final synchronized void g(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-837387370")) {
            iSurgeon.surgeon$dispatch("-837387370", new Object[]{this, str});
        } else {
            this.f7838a.remove(str);
        }
    }

    public final synchronized void h(Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1525633291")) {
            iSurgeon.surgeon$dispatch("-1525633291", new Object[]{this, map});
        } else {
            this.f7839b = map;
        }
    }
}
