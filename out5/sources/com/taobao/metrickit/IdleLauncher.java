package com.taobao.metrickit;

import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Handler;
import com.aliexpress.anc.core.container.d;
import com.taobao.metrickit.context.MetricThreadContext;
import com.taobao.metrickit.context.Switcher;
import com.taobao.metrickit.event.EventCenter;
import com.taobao.metrickit.processor.stack.BlockStackUTReportRunnable;
import com.taobao.metrickit.upload.Uploader;
import com.taobao.metrickit.utils.CpuArchUtils;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class IdleLauncher {
    private IdleLauncher() {
    }

    private static void dispatchIdle() {
        EventCenter.getInstance().of(new IdleLauncher()).dispatchEvent(16, Collections.EMPTY_MAP);
    }

    @SuppressLint({"ApplySharedPref"})
    public static void init(Application application, HashMap<String, Object> map) {
        Handler handler = new Handler(MetricThreadContext.getInstance().getInnerThread().getLooper());
        Switcher.init(application);
        CpuArchUtils.init(application);
        dispatchIdle();
        handler.post(new d(application, 2));
        if (Switcher.isSwitchOn(Switcher.SWITCH_BLOCK_STACK_METRIC)) {
            handler.post(new BlockStackUTReportRunnable("launchIdle-blockStack", null));
        }
        FlexaMetricLauncher.download(application);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$init$12(Application application) {
        if (Switcher.isSwitchOn(Switcher.SWITCH_UPLOAD)) {
            Uploader.uploadFiles(application);
        }
    }
}
