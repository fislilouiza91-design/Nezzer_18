package com.taobao.process.interaction.utils.executor;

import com.taobao.process.interaction.annotation.DefaultImpl;
import com.taobao.process.interaction.common.Proxiable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@DefaultImpl("com.taobao.process.interaction.utils.executor.ExecutorImpl")
public interface RVExecutorService extends Proxiable {
    Executor getExecutor(ExecutorType executorType);
}
