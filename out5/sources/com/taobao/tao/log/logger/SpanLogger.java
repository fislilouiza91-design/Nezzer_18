package com.taobao.tao.log.logger;

import androidx.annotation.Keep;
import com.alibaba.aliexpress.android.search.core.ahe.common.a;
import com.aliexpress.module.imagesearch.biz.realtimesearh.pipeline.nodes.g;
import com.taobao.opentracing.api.Logger;
import com.taobao.opentracing.api.Span;
import com.taobao.tao.log.LogCategory;
import com.taobao.tao.log.LogLevel;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.TLogNative;
import com.taobao.tao.log.interceptor.TLogInterceptorManager;
import com.taobao.tao.log.utils.Log;
import com.taobao.tao.log.utils.TLogThreadPool;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Keep
public class SpanLogger implements Logger {
    private static final String FIELD_BAGGAGE = "bags";
    private static final String FIELD_FINISH_TIME = "finish";
    private static final String FIELD_LOG_EVENT = "event";
    private static final String FIELD_NAME = "name";
    private static final String FIELD_SPAN_ID = "sid";
    private static final String FIELD_START_TIME = "start";
    private static final String FIELD_TAGS = "tags";
    private static final String FIELD_TRACE_ID = "tid";
    private static final String FIELD_TYPE = "type";
    private static final String MODULE = "SpanLog";
    private static final int TYPE_FINISH = 3;
    private static final int TYPE_LOG = 2;
    private static final int TYPE_START = 1;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$writeLog$1(Span span, String str, LogLevel logLevel) {
        try {
            write(span, str, logLevel, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$writeStart$0(Span span) {
        try {
            write(span, span.toString(), LogLevel.I, 1);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$writerFinish$2(Span span) {
        try {
            write(span, span.toString(), LogLevel.I, 3);
            TLogInterceptorManager.onWriteSpanFinish(span);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void write(Span span, String str, LogLevel logLevel, int i) {
        TLogNative.writeLog(LogCategory.SpanLog, logLevel, MODULE, String.valueOf(i), str);
    }

    private static void writeLog(Span span, String str, LogLevel logLevel) {
        if (logLevel != LogLevel.D || TLogInitializer.getInstance().isDebugable()) {
            TLogThreadPool.getInstance().logExecute(new g(1, span, str, logLevel));
            return;
        }
        String strValueOf = String.valueOf(2);
        TLogInterceptorManager.onWriteRawLog(logLevel, LogCategory.SpanLog, MODULE, strValueOf, str);
        Log.toLogcat(logLevel, MODULE, strValueOf, str);
    }

    private static void writeStart(Span span) {
        TLogThreadPool.getInstance().logExecute(new a(span, 7));
    }

    private static void writerFinish(Span span) {
        TLogThreadPool.getInstance().logExecute(new com.alibaba.aliexpress.android.search.core.ahe.holder.a(span, 3));
    }

    @Override // com.taobao.opentracing.api.Logger
    public void debugLog(Span span, String str) {
        writeLog(span, str, LogLevel.D);
    }

    @Override // com.taobao.opentracing.api.Logger
    public void finishSpan(Span span) {
        writerFinish(span);
    }

    @Override // com.taobao.opentracing.api.Logger
    public void releaseLog(Span span, String str) {
        writeLog(span, str, LogLevel.I);
    }

    @Override // com.taobao.opentracing.api.Logger
    public void startSpan(Span span) {
        writeStart(span);
    }
}
