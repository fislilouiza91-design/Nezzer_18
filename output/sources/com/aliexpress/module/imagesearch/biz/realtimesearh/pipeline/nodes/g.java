package com.aliexpress.module.imagesearch.biz.realtimesearh.pipeline.nodes;

import com.aliexpress.module.imagesearch.biz.realtimesearh.pojo.RealtimeImageParams;
import com.aliexpress.module.imagesearch.biz.realtimesearh.pojo.RealtimeObject;
import com.taobao.opentracing.api.Span;
import com.taobao.tao.log.LogLevel;
import com.taobao.tao.log.logger.SpanLogger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f32032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f32033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f32034d;

    public /* synthetic */ g(int i12, Object obj, Object obj2, Object obj3) {
        this.f32031a = i12;
        this.f32032b = obj;
        this.f32033c = obj2;
        this.f32034d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f32031a) {
            case 0:
                ResultRenderNode.i((ResultRenderNode) this.f32032b, (RealtimeObject) this.f32033c, (RealtimeImageParams) this.f32034d);
                break;
            default:
                SpanLogger.lambda$writeLog$1((Span) this.f32032b, (String) this.f32033c, (LogLevel) this.f32034d);
                break;
        }
    }
}
