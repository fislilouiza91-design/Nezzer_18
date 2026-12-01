package hs0;

import com.aliexpress.module.memory.monitor.MemOrangeCenter$threadExecutor$2;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class c implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return MemOrangeCenter$threadExecutor$2.m119invoke$lambda0(runnable);
    }
}
