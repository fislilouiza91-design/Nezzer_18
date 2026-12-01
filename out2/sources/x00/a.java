package x00;

import ab0.b;
import android.content.Context;
import android.content.SharedPreferences;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final SharedPreferences a;

    public a(@NotNull Context context) {
        this.a = b.c(context, "UserFeedBackToast");
    }

    public final long a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-173488709") ? ((Long) iSurgeon.surgeon$dispatch("-173488709", new Object[]{this})).longValue() : this.a.getLong("lastSelectTime", 0L);
    }

    public final void b(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1917895324")) {
            iSurgeon.surgeon$dispatch("1917895324", new Object[]{this, Long.valueOf(j)});
        } else {
            this.a.edit().putLong("lastSelectTime", j).apply();
        }
    }
}
