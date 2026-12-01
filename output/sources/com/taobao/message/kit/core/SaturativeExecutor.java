package com.taobao.message.kit.core;

import a8.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.MessageLog;
import java.io.File;
import java.io.FileFilter;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class SaturativeExecutor extends ThreadPoolExecutor {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final boolean DEBUG = false;
    private static final int KEEP_ALIVE = 60;
    public static final int MAX_POOL_SIZE = 8;
    public static final int MIN_POOL_SIZE = 4;
    private static final int QUEUE_CAPACITY = 4096;
    static final String TAG = "SaturativeExecutor";
    private static final Pattern PATTERN_CPU_ENTRIES = Pattern.compile("cpu[0-9]+");
    private static ThreadFactory sThreadFactory = new ThreadFactory() { // from class: com.taobao.message.kit.core.SaturativeExecutor.2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private final AtomicInteger mCount = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "606708013")) {
                return (Thread) iSurgeon.surgeon$dispatch("606708013", new Object[]{this, runnable});
            }
            String strC = a.c(this.mCount, new StringBuilder("AmpSaturativeThread #"));
            Thread thread = new Thread(runnable, strC);
            MessageLog.d(SaturativeExecutor.TAG, "Spawning ", strC);
            return thread;
        }
    };

    public SaturativeExecutor() {
        this(determineBestMinPoolSize(), 8);
    }

    private static int countCpuCores() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "271073872")) {
            return ((Integer) iSurgeon.surgeon$dispatch("271073872", new Object[0])).intValue();
        }
        try {
            return new File("/sys/devices/system/cpu/").listFiles(new FileFilter() { // from class: com.taobao.message.kit.core.SaturativeExecutor.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // java.io.FileFilter
                public boolean accept(File file) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon2, "-1552719752") ? ((Boolean) iSurgeon2.surgeon$dispatch("-1552719752", new Object[]{this, file})).booleanValue() : SaturativeExecutor.PATTERN_CPU_ENTRIES.matcher(file.getName()).matches();
                }
            }).length;
        } catch (Exception unused) {
            return 0;
        }
    }

    private static int determineBestMinPoolSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1092194227")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1092194227", new Object[0])).intValue();
        }
        int iCountCpuCores = countCpuCores();
        MessageLog.d(TAG, "CPU has ", Integer.valueOf(iCountCpuCores), "cores.");
        return iCountCpuCores > 0 ? iCountCpuCores : Runtime.getRuntime().availableProcessors() * 2;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-613099519")) {
            iSurgeon.surgeon$dispatch("-613099519", new Object[]{this, runnable});
        } else {
            MessageLog.d(TAG, "add task");
            super.execute(runnable);
        }
    }

    public SaturativeExecutor(int i12, int i13) {
        super(i12, i13, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(4096), sThreadFactory, new ThreadPoolExecutor.DiscardOldestPolicy());
    }
}
