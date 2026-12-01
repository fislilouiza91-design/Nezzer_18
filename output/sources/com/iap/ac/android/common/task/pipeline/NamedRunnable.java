package com.iap.ac.android.common.task.pipeline;

import a8.a;
import android.taobao.windvane.extra.uc.v;
import android.text.TextUtils;
import com.iap.ac.android.common.log.ACLog;
import com.taobao.ju.track.param.BaseParamBuilder;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class NamedRunnable implements Runnable, Pool.Poolable {
    static final String TAG = "AsyncTaskExecutor";
    public static final NamedRunnablePool TASK_POOL = new NamedRunnablePool(8, 16);
    StandardPipeline.IScheduleNext mScheduleNext;
    Runnable mTask;
    String mThreadName;
    int mWeight;

    public static final class NamedRunnablePool extends Pool<NamedRunnable> {
        private final AtomicInteger mIndex;

        public NamedRunnablePool(int i12, int i13) {
            super(i12, i13);
            this.mIndex = new AtomicInteger(1);
        }

        @Override // com.iap.ac.android.common.task.pipeline.Pool
        public synchronized void clear() {
            super.clear();
        }

        @Override // com.iap.ac.android.common.task.pipeline.Pool
        public synchronized void freeAll(List<NamedRunnable> list) {
            super.freeAll(list);
        }

        @Override // com.iap.ac.android.common.task.pipeline.Pool
        public synchronized void free(NamedRunnable namedRunnable) {
            super.free(namedRunnable);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.iap.ac.android.common.task.pipeline.Pool
        @Deprecated
        public NamedRunnable newObject() {
            ACLog.w("AsyncTaskExecutor", "method is deprecated, call newObject(Runnable, String) method instead.");
            return null;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.iap.ac.android.common.task.pipeline.Pool
        @Deprecated
        public NamedRunnable obtain() {
            ACLog.w("AsyncTaskExecutor", "method is deprecated, call obtain(Runnable, String) method instead.");
            return null;
        }

        public NamedRunnable newObject(Runnable runnable, String str, int i12) {
            String strC;
            if (TextUtils.isEmpty(str)) {
                strC = a.c(this.mIndex, new StringBuilder("NamedRunable_"));
            } else {
                strC = "NamedRunable_" + this.mIndex.getAndIncrement() + BaseParamBuilder.DIVIDER + str;
            }
            return new NamedRunnable(runnable, strC, i12);
        }

        public synchronized NamedRunnable obtain(Runnable runnable, String str) {
            return obtain(runnable, str, 0);
        }

        public synchronized NamedRunnable obtain(Runnable runnable, String str, int i12) {
            NamedRunnable namedRunnableNewObject;
            try {
                if (this.freeObjects.size() == 0) {
                    ACLog.i("AsyncTaskExecutor", "NamedRunnablePool.obtain(): create a new NamedRunnable obj.");
                    namedRunnableNewObject = newObject(runnable, str, i12);
                } else {
                    ACLog.i("AsyncTaskExecutor", "NamedRunnablePool.obtain(): hit a cache NamedRunnable obj.");
                    NamedRunnable namedRunnable = (NamedRunnable) this.freeObjects.pop();
                    namedRunnable.setTask(runnable);
                    namedRunnable.setThreadName(str);
                    namedRunnable.setWeight(i12);
                    namedRunnableNewObject = namedRunnable;
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return namedRunnableNewObject;
        }
    }

    public NamedRunnable(Runnable runnable, String str, int i12) {
        this.mTask = runnable;
        this.mThreadName = str;
        this.mWeight = i12;
    }

    @Override // com.iap.ac.android.common.task.pipeline.Pool.Poolable
    public void reset() {
        this.mTask = null;
        this.mThreadName = null;
        this.mScheduleNext = null;
        this.mWeight = 0;
    }

    @Override // java.lang.Runnable
    public void run() {
        String name;
        if (TextUtils.isEmpty(this.mThreadName)) {
            name = null;
        } else {
            name = Thread.currentThread().getName();
            ACLog.i("AsyncTaskExecutor", "NamedRunable.run(set ThreadName to:" + this.mThreadName + ")");
            Thread threadCurrentThread = Thread.currentThread();
            StringBuilder sbB = v.b(name, BaseParamBuilder.DIVIDER);
            sbB.append(this.mThreadName);
            threadCurrentThread.setName(sbB.toString());
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ACLog.v("AsyncTaskExecutor", "start at " + jCurrentTimeMillis);
        try {
            this.mTask.run();
        } finally {
            ACLog.i("AsyncTaskExecutor", "cost " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
            if (!TextUtils.isEmpty(this.mThreadName)) {
                ACLog.i("AsyncTaskExecutor", "NamedRunable.run(set ThreadName back to:" + name + ")");
                if (name != null) {
                    Thread.currentThread().setName(name);
                }
            }
            if (this.mScheduleNext != null) {
                ACLog.v("AsyncTaskExecutor", "NamedRunnable.run()->finish(finally:mScheduleNext.scheduleNext())");
                this.mScheduleNext.scheduleNext();
            } else {
                ACLog.v("AsyncTaskExecutor", "NamedRunnable.run()->finish(finally:null == mScheduleNext)");
            }
            NamedRunnablePool namedRunnablePool = TASK_POOL;
            namedRunnablePool.free(this);
            ACLog.d("AsyncTaskExecutor", "NamedRunnable.run()->finish(TASK_POOL.free(this)): pool.size=" + namedRunnablePool.freeObjects.size());
        }
    }

    public NamedRunnable setScheduleNext(StandardPipeline.IScheduleNext iScheduleNext) {
        this.mScheduleNext = iScheduleNext;
        return this;
    }

    public void setTask(Runnable runnable) {
        this.mTask = runnable;
    }

    public void setThreadName(String str) {
        this.mThreadName = str;
    }

    public void setWeight(int i12) {
        this.mWeight = i12;
    }
}
