package com.aliexpress.anc.core.container.cache;

import android.os.Looper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kv1.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lft/a;", "<anonymous>", "()Lft/a;"}, k = 3, mv = {1, 5, 1})
public final class LeakDetectorHelper$mainHandler$2 extends Lambda implements a<ft.a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final LeakDetectorHelper$mainHandler$2 INSTANCE = new LeakDetectorHelper$mainHandler$2();

    public LeakDetectorHelper$mainHandler$2() {
        super(0);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final ft.a m74invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2133626549")) {
            return (ft.a) iSurgeon.surgeon$dispatch("2133626549", new Object[]{this});
        }
        Looper mainLooper = Looper.getMainLooper();
        i.e(mainLooper, "getMainLooper()");
        return new ft.a(mainLooper);
    }
}
