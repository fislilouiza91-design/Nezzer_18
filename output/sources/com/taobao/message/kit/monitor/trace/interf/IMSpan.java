package com.taobao.message.kit.monitor.trace.interf;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface IMSpan {
    @Nullable
    IMStage customStage(@NonNull String str);

    void finish();

    void finish(long j12);

    void finish(long j12, String str);

    long finishTime();

    List<IMStage> getCustomStages();

    boolean isFinished();

    boolean isSuccess();

    long startTime();
}
