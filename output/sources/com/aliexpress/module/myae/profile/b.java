package com.aliexpress.module.myae.profile;

import com.taobao.metrickit.processor.IEventFilter;
import com.taobao.metrickit.processor.cpu.CpuAbnormalProcessor;
import java.util.Map;
import uu1.m;
import uu1.n;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class b implements n, IEventFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f32645a;

    public /* synthetic */ b(Object obj) {
        this.f32645a = obj;
    }

    @Override // com.taobao.metrickit.processor.IEventFilter
    public boolean isFilter(int i12, Map map) {
        return ((CpuAbnormalProcessor) this.f32645a).lambda$getEventFilter$5(i12, map);
    }

    @Override // uu1.n
    public void subscribe(m mVar) {
        MyAEProfileRepository.b((MyAEProfileRepository) this.f32645a, mVar);
    }
}
