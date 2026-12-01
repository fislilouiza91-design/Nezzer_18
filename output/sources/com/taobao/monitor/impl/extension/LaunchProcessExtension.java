package com.taobao.monitor.impl.extension;

import com.taobao.monitor.impl.processor.custom.Page;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class LaunchProcessExtension {
    public boolean isValid() {
        return true;
    }

    public Map<String, String> onProcessLaunchPageError(Page page, int i12) {
        return null;
    }

    public Map<String, String> onProcessLaunchPageInteractive(Page page, long j12) {
        return null;
    }

    public Map<String, String> onProcessLaunchPageRenderStart(Page page, long j12) {
        return null;
    }

    public Map<String, String> onProcessLaunchPageVisible(Page page, long j12) {
        return null;
    }

    public Map<String, String> onStartProcessor(long j12, String str) {
        return null;
    }

    public Map<String, String> onStopProcessor(String str) {
        return null;
    }
}
