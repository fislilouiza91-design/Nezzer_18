package com.taobao.android.launcher.statistics;

import android.content.Context;
import com.taobao.android.job.core.task.ExecutionSummary;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class Startup {

    public static final class Lazy {
        private static Startup instance;

        public static Startup getInstance() {
            if (instance == null) {
                setInstance(new StartupDefaultImpl());
            }
            return instance;
        }

        public static void setInstance(Startup startup) {
            if (instance != null) {
                return;
            }
            synchronized (Lazy.class) {
                try {
                    if (instance == null) {
                        instance = startup;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public abstract void addJank(int i, long j);

    public abstract void addStage(String str, ExecutionSummary executionSummary, Map<String, ExecutionSummary> map);

    public abstract void dump(Context context);

    public abstract void start();

    public abstract void submit(Context context);

    public abstract void teardown();
}
