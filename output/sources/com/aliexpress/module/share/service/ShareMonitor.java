package com.aliexpress.module.share.service;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.util.TimeTracer;
import com.aliexpress.service.utils.l;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0003R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0018\u0010\f\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/module/share/service/ShareMonitor;", "", "<init>", "()V", "Lkotlin/l;", "traceShareStart", "traceShareFragmentOnCreate", "traceShareFragmentOnResume", "Lcom/aliexpress/common/util/TimeTracer$TimeRecord;", "shareTotalCostRecord", "Lcom/aliexpress/common/util/TimeTracer$TimeRecord;", "shareFragmentCreateRecord", "homeFragmentResumeRecord", "", "isTrackEnd", "Z", "module-share-service_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ShareMonitor {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final ShareMonitor INSTANCE = new ShareMonitor();

    @Nullable
    private static TimeTracer.TimeRecord homeFragmentResumeRecord;
    private static boolean isTrackEnd;

    @Nullable
    private static TimeTracer.TimeRecord shareFragmentCreateRecord;

    @Nullable
    private static TimeTracer.TimeRecord shareTotalCostRecord;

    private ShareMonitor() {
    }

    public final void traceShareFragmentOnCreate() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-355009655")) {
            iSurgeon.surgeon$dispatch("-355009655", new Object[]{this});
            return;
        }
        homeFragmentResumeRecord = TimeTracer.a("shareFragment onCreate...");
        TimeTracer.b(shareFragmentCreateRecord);
        StringBuilder sb2 = new StringBuilder("shareFragment start to onCreate cost: ");
        TimeTracer.TimeRecord timeRecord = shareFragmentCreateRecord;
        sb2.append(timeRecord == null ? null : Long.valueOf(timeRecord.getTime()));
        sb2.append("ms");
        l.a("shareFlow", sb2.toString(), new Object[0]);
    }

    public final void traceShareFragmentOnResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1522514616")) {
            iSurgeon.surgeon$dispatch("1522514616", new Object[]{this});
            return;
        }
        TimeTracer.b(homeFragmentResumeRecord);
        TimeTracer.b(shareTotalCostRecord);
        StringBuilder sb2 = new StringBuilder("ShareFragment create to Resume cost  ");
        TimeTracer.TimeRecord timeRecord = homeFragmentResumeRecord;
        sb2.append(timeRecord == null ? null : Long.valueOf(timeRecord.getTime()));
        sb2.append("ms");
        l.a("shareFlow", sb2.toString(), new Object[0]);
        StringBuilder sb3 = new StringBuilder("share flow total cost: ");
        TimeTracer.TimeRecord timeRecord2 = shareTotalCostRecord;
        sb3.append(timeRecord2 != null ? Long.valueOf(timeRecord2.getTime()) : null);
        sb3.append("ms");
        l.a("shareFlow", sb3.toString(), new Object[0]);
    }

    public final void traceShareStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1228013804")) {
            iSurgeon.surgeon$dispatch("-1228013804", new Object[]{this});
            return;
        }
        l.a("shareFlow", "", new Object[0]);
        l.a("shareFlow", "share start.....", new Object[0]);
        shareFragmentCreateRecord = TimeTracer.a("onCreateCost");
        shareTotalCostRecord = TimeTracer.a("shareTotalCostRecord");
    }
}
