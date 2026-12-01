package com.aliexpress.android.aesearch.common.ahe.widget.player;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String a;
    public boolean b;
    public boolean c;
    public long d;
    public long e;

    public final Map<String, String> a(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-435305144")) {
            return (Map) iSurgeon.surgeon$dispatch("-435305144", new Object[]{this, Long.valueOf(j), str});
        }
        if (!this.b) {
            return null;
        }
        b(j);
        HashMap map = new HashMap();
        String str2 = this.a;
        if (str2 == null) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        map.put(DialogData.ActionBtn.ACTION_URL, str2);
        map.put("play_success", this.e > 0 ? "1" : "0");
        map.put("play_duration_ms", String.valueOf(this.e));
        map.put("exit_reason", str);
        this.b = false;
        this.c = false;
        this.a = null;
        return map;
    }

    public final void b(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2079927870")) {
            iSurgeon.surgeon$dispatch("2079927870", new Object[]{this, Long.valueOf(j)});
        } else if (this.c) {
            this.e = Math.max(0L, j - this.d) + this.e;
            this.c = false;
        }
    }

    public final void c(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "275919280")) {
            iSurgeon.surgeon$dispatch("275919280", new Object[]{this, str, Long.valueOf(j)});
            return;
        }
        if (!this.b) {
            this.a = str;
            this.b = true;
            this.e = 0L;
        }
        if (this.c) {
            return;
        }
        this.d = j;
        this.c = true;
    }
}
