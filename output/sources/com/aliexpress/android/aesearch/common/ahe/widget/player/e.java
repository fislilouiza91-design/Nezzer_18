package com.aliexpress.android.aesearch.common.ahe.widget.player;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f18727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f18728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f18729c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f18730d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f18731e;

    public final Map<String, String> a(long j12, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-435305144")) {
            return (Map) iSurgeon.surgeon$dispatch("-435305144", new Object[]{this, Long.valueOf(j12), str});
        }
        if (!this.f18728b) {
            return null;
        }
        b(j12);
        HashMap map = new HashMap();
        String str2 = this.f18727a;
        if (str2 == null) {
            str2 = "";
        }
        map.put("url", str2);
        map.put("play_success", this.f18731e > 0 ? "1" : "0");
        map.put("play_duration_ms", String.valueOf(this.f18731e));
        map.put("exit_reason", str);
        this.f18728b = false;
        this.f18729c = false;
        this.f18727a = null;
        return map;
    }

    public final void b(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2079927870")) {
            iSurgeon.surgeon$dispatch("2079927870", new Object[]{this, Long.valueOf(j12)});
        } else if (this.f18729c) {
            this.f18731e = Math.max(0L, j12 - this.f18730d) + this.f18731e;
            this.f18729c = false;
        }
    }

    public final void c(long j12, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "275919280")) {
            iSurgeon.surgeon$dispatch("275919280", new Object[]{this, str, Long.valueOf(j12)});
            return;
        }
        if (!this.f18728b) {
            this.f18727a = str;
            this.f18728b = true;
            this.f18731e = 0L;
        }
        if (this.f18729c) {
            return;
        }
        this.f18730d = j12;
        this.f18729c = true;
    }
}
