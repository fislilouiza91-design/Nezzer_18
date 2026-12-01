package anet.channel.strategy;

import android.text.TextUtils;
import anet.channel.util.ALog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o f4058b = new o();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f4059a = new HashSet();

    public final void a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1482822204")) {
            iSurgeon.surgeon$dispatch("1482822204", new Object[]{this, str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.f4059a) {
            try {
                if (this.f4059a.contains(str)) {
                    return;
                }
                ALog.c("anet.StrategyFileExpireRecord", "addExpireRecord", null, "host", str);
                this.f4059a.add(str);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1520644827")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1520644827", new Object[]{this, str})).booleanValue();
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return this.f4059a.contains(str);
    }

    public final void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-713670243")) {
            iSurgeon.surgeon$dispatch("-713670243", new Object[]{this, str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.f4059a) {
            try {
                if (this.f4059a.contains(str)) {
                    ALog.c("anet.StrategyFileExpireRecord", "removeExpireRecord", null, "host", str);
                    this.f4059a.remove(str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
