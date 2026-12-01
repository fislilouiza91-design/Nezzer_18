package anetwork.channel.unified;

import anetwork.channel.l;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements Future<l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f4375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4376b;

    public c(k kVar) {
        this.f4375a = kVar;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1052620218")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1052620218", new Object[]{this, Boolean.valueOf(z10)})).booleanValue();
        }
        if (!this.f4376b) {
            this.f4375a.c();
            this.f4376b = true;
        }
        return true;
    }

    @Override // java.util.concurrent.Future
    public final l get() throws ExecutionException, InterruptedException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-591380066")) {
            return (l) iSurgeon.surgeon$dispatch("-591380066", new Object[]{this});
        }
        throw new RuntimeException("NOT SUPPORT!");
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2130444657") ? ((Boolean) iSurgeon.surgeon$dispatch("-2130444657", new Object[]{this})).booleanValue() : this.f4376b;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "816180816")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("816180816", new Object[]{this})).booleanValue();
        }
        throw new RuntimeException("NOT SUPPORT!");
    }

    @Override // java.util.concurrent.Future
    public final l get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1157835374")) {
            return (l) iSurgeon.surgeon$dispatch("-1157835374", new Object[]{this, Long.valueOf(j10), timeUnit});
        }
        throw new RuntimeException("NOT SUPPORT!");
    }
}
