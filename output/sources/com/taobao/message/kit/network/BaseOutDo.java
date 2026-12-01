package com.taobao.message.kit.network;

import androidx.fragment.app.a;
import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class BaseOutDo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String api;
    private String[] ret;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f48937v;

    public String getApi() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2125374410") ? (String) iSurgeon.surgeon$dispatch("-2125374410", new Object[]{this}) : this.api;
    }

    public abstract Object getData();

    public String[] getRet() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1964853970") ? (String[]) iSurgeon.surgeon$dispatch("1964853970", new Object[]{this}) : this.ret;
    }

    public String getV() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1854094546") ? (String) iSurgeon.surgeon$dispatch("1854094546", new Object[]{this}) : this.f48937v;
    }

    public void setApi(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-43549184")) {
            iSurgeon.surgeon$dispatch("-43549184", new Object[]{this, str});
        } else {
            this.api = str;
        }
    }

    public void setRet(String[] strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1432159984")) {
            iSurgeon.surgeon$dispatch("1432159984", new Object[]{this, strArr});
        } else {
            this.ret = strArr;
        }
    }

    public void setV(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "954762212")) {
            iSurgeon.surgeon$dispatch("954762212", new Object[]{this, str});
        } else {
            this.f48937v = str;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1857017346")) {
            return (String) iSurgeon.surgeon$dispatch("-1857017346", new Object[]{this});
        }
        StringBuilder sbA = a.a(64, "BaseOutDo [api=");
        sbA.append(this.api);
        sbA.append(", v=");
        sbA.append(this.f48937v);
        sbA.append(", ret=");
        return a0.b(sbA, Arrays.toString(this.ret), "]");
    }
}
