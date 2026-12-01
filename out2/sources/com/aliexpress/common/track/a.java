package com.aliexpress.common.track;

import android.app.Activity;
import android.os.Bundle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kb0.j;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // kb0.j, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-384838980")) {
            iSurgeon.surgeon$dispatch("-384838980", new Object[]{this, activity, bundle});
            return;
        }
        i.f(activity, "activity");
        super.onActivityCreated(activity, bundle);
        PageSpmTrackerManager.Companion.a(activity);
    }
}
