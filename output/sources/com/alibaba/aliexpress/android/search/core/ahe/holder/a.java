package com.alibaba.aliexpress.android.search.core.ahe.holder;

import com.aliexpress.android.aeaicart.ui.CartPageFragment;
import com.aliexpress.module.imagesearch.biz.realtimesearh.pipeline.nodes.ResultRenderNode;
import com.taobao.opentracing.api.Span;
import com.taobao.tao.log.logger.SpanLogger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8952b;

    public /* synthetic */ a(Object obj, int i12) {
        this.f8951a = i12;
        this.f8952b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8951a) {
            case 0:
                BaseAHEViewHolder.S((BaseAHEViewHolder) this.f8952b);
                break;
            case 1:
                CartPageFragment.I2((CartPageFragment) this.f8952b);
                break;
            case 2:
                ResultRenderNode.h((ResultRenderNode) this.f8952b);
                break;
            case 3:
                SpanLogger.lambda$writerFinish$2((Span) this.f8952b);
                break;
            default:
                t90.h.b((kv1.a) this.f8952b);
                break;
        }
    }
}
