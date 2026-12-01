package com.alibaba.aliexpresshd.home.splash;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f10431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<String, Integer> f10433c;

    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1014660555") ? (String) iSurgeon.surgeon$dispatch("1014660555", new Object[]{this}) : this.f10431a;
    }

    public final Map<String, Integer> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-870222367") ? (Map) iSurgeon.surgeon$dispatch("-870222367", new Object[]{this}) : this.f10433c;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1586619573") ? ((Integer) iSurgeon.surgeon$dispatch("-1586619573", new Object[]{this})).intValue() : this.f10432b;
    }

    public final void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1787587187")) {
            iSurgeon.surgeon$dispatch("1787587187", new Object[]{this, str});
        } else {
            this.f10431a = str;
        }
    }

    public final void e(Map<String, Integer> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1683171483")) {
            iSurgeon.surgeon$dispatch("-1683171483", new Object[]{this, map});
        } else {
            this.f10433c = map;
        }
    }

    public final void f(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1568298977")) {
            iSurgeon.surgeon$dispatch("-1568298977", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f10432b = i12;
        }
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "191921230")) {
            return (String) iSurgeon.surgeon$dispatch("191921230", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("FrequencyEntity{lastShowDate='");
        sb2.append(this.f10431a);
        sb2.append("', totalShowTimesToday=");
        sb2.append(this.f10432b);
        sb2.append(", showHistoryToday=");
        return android.taobao.windvane.extra.uc.m.b(sb2, this.f10433c, '}');
    }
}
