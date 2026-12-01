package com.alibaba.aliexpress.android.search.image.presenter;

import android.util.Log;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import java.util.List;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nImageSearchSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageSearchSource.kt\ncom/alibaba/aliexpress/android/search/image/presenter/ImageSearchSource\n+ 2 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n*L\n1#1,42:1\n23#2,5:43\n23#2,5:48\n*S KotlinDebug\n*F\n+ 1 ImageSearchSource.kt\ncom/alibaba/aliexpress/android/search/image/presenter/ImageSearchSource\n*L\n24#1:43,5\n32#1:48,5\n*E\n"})
public final class d extends pt.e<List<? extends IAncItemModel>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    public final ImageSearchV3Presenter$searchSource$1 f7249t;

    public d(@NotNull ImageSearchV3Presenter$searchSource$1 imageSearchV3Presenter$searchSource$1) {
        this.f7249t = imageSearchV3Presenter$searchSource$1;
        A(true);
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1036429870")) {
            iSurgeon.surgeon$dispatch("1036429870", new Object[]{this});
            return;
        }
        if (!tb.a.f16105a.a()) {
            Log.isLoggable("SearchFlowLog", 2);
        }
        super.a();
        invoke();
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1350657606")) {
            iSurgeon.surgeon$dispatch("1350657606", new Object[]{this});
            return;
        }
        if (!tb.a.f16105a.a()) {
            Log.isLoggable("SearchFlowLog", 2);
        }
        super.e();
    }
}
