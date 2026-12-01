package com.taobao.message.sync.executor.inter;

import androidx.annotation.NonNull;
import com.taobao.message.sync.executor.BizModel;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface BaseTaskFactory {
    List<BaseTask> createTasks(@NonNull List<BizModel> list);

    boolean isSupportType(int i, int i2, String str, @NonNull BizModel bizModel);
}
