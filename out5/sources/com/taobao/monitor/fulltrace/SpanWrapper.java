package com.taobao.monitor.fulltrace;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.taobao.analysis.v3.FalcoGlobalTracer;
import com.taobao.analysis.v3.FalcoSpan;
import com.taobao.analysis.v3.FalcoTracer;
import com.taobao.opentracing.api.tag.StringTag;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SpanWrapper {
    private static final String APM_SCENE = "Apm";
    public static final SpanWrapper DEFAULT = new SpanWrapper();
    private static boolean sNeedFullTrace;
    private FalcoSpan mFalcoSpan;
    private long startTime;

    static {
        try {
            StringTag stringTag = FalcoSpan.ERROR_CODE;
            sNeedFullTrace = true;
        } catch (Throwable unused) {
            sNeedFullTrace = false;
        }
    }

    private SpanWrapper() {
    }

    @NonNull
    public static SpanWrapper makeRootSpan(String str, long j) {
        if (!sNeedFullTrace || TextUtils.isEmpty(str)) {
            return DEFAULT;
        }
        FalcoTracer falcoTracer = FalcoGlobalTracer.get();
        if (falcoTracer == null) {
            return DEFAULT;
        }
        FalcoTracer.FalcoSpanBuilder falcoSpanBuilderBuildSpan = falcoTracer.buildSpan(str, APM_SCENE);
        falcoSpanBuilderBuildSpan.withStartTimestamp(j);
        FalcoSpan falcoSpanStartContainerSpan = falcoSpanBuilderBuildSpan.startContainerSpan();
        SpanWrapper spanWrapper = new SpanWrapper();
        spanWrapper.setFalcoSpan(falcoSpanStartContainerSpan);
        return spanWrapper;
    }

    public static void setEnable(boolean z) {
        sNeedFullTrace = z;
    }

    private void setFalcoSpan(FalcoSpan falcoSpan) {
        this.mFalcoSpan = falcoSpan;
    }

    public SpanWrapper finish() {
        finish(System.currentTimeMillis());
        return this;
    }

    public long getStartTime() {
        return this.startTime;
    }

    @NonNull
    public SpanWrapper makeChild(String str) {
        return makeChild(str, System.currentTimeMillis());
    }

    public SpanWrapper finish(long j) {
        FalcoSpan falcoSpan;
        if (sNeedFullTrace && (falcoSpan = this.mFalcoSpan) != null) {
            falcoSpan.finish(j);
        }
        return this;
    }

    @NonNull
    public SpanWrapper makeChild(String str, long j) {
        if (!sNeedFullTrace || this.mFalcoSpan == null || TextUtils.isEmpty(str)) {
            return DEFAULT;
        }
        FalcoTracer falcoTracer = FalcoGlobalTracer.get();
        if (falcoTracer == null) {
            return DEFAULT;
        }
        FalcoTracer.FalcoSpanBuilder falcoSpanBuilderBuildSpan = falcoTracer.buildSpan(str, APM_SCENE);
        falcoSpanBuilderBuildSpan.withStartTimestamp(j);
        falcoSpanBuilderBuildSpan.asChildOf(this.mFalcoSpan);
        FalcoSpan falcoSpanStartContainerSpan = falcoSpanBuilderBuildSpan.startContainerSpan();
        SpanWrapper spanWrapper = new SpanWrapper();
        spanWrapper.setFalcoSpan(falcoSpanStartContainerSpan);
        spanWrapper.startTime = j;
        return spanWrapper;
    }
}
