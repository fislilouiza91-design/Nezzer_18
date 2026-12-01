package com.taobao.android.launcher.idle;

import android.view.Choreographer;
import androidx.annotation.NonNull;
import com.taobao.android.launcher.common.api.runtime.LaunchRuntimeProvider;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class IdleChecker {
    private static final AtomicBoolean sSetup = new AtomicBoolean(false);

    public static void setup(@NonNull final Runnable runnable) {
        final boolean z12 = false;
        if (sSetup.compareAndSet(false, true)) {
            LaunchRuntimeProvider.getInstance().getLaunchRuntime().postUITask(new Runnable() { // from class: com.taobao.android.launcher.idle.IdleChecker.1
                @Override // java.lang.Runnable
                public void run() {
                    IdleFrameCallback idleFrameCallback = new IdleFrameCallback(System.nanoTime(), runnable);
                    if (z12) {
                        Choreographer.getInstance().postFrameCallback(idleFrameCallback);
                    }
                }
            });
        }
    }
}
