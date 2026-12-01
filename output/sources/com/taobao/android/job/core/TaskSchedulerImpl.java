package com.taobao.android.job.core;

import com.taobao.android.job.core.base.Log;
import com.taobao.android.job.core.task.ExecutionResult;
import com.taobao.android.job.core.task.Task;
import com.taobao.android.job.core.task.TaskExecutionException;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletionService;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorCompletionService;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class TaskSchedulerImpl<T, R> implements TaskScheduler<T, R> {
    private static final String TAG = "TaskSchedulerImpl";
    private final CompletionService<ExecutionResult<T, R>> completionService;
    private final Collection<ExecutionListener<T, R>> executionListeners = new CopyOnWriteArrayList();
    private final ExecutorService executorService;

    public TaskSchedulerImpl(ExecutorService executorService) {
        this.executorService = executorService;
        this.completionService = new ExecutorCompletionService(executorService);
    }

    private Callable<ExecutionResult<T, R>> newCallable(final Task<T, R> task) {
        return new Callable<ExecutionResult<T, R>>() { // from class: com.taobao.android.job.core.TaskSchedulerImpl.1
            @Override // java.util.concurrent.Callable
            public ExecutionResult<T, R> call() {
                Object obj = null;
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Object objExecute = task.execute();
                    try {
                        ExecutionResult<T, R> executionResultSuccess = ExecutionResult.success(task.getId(), objExecute, jCurrentTimeMillis, System.currentTimeMillis());
                        executionResultSuccess.getSummary().isMainThread = task.shouldRunImmediately();
                        Iterator it = TaskSchedulerImpl.this.executionListeners.iterator();
                        while (it.hasNext()) {
                            ((ExecutionListener) it.next()).onSuccess(task, executionResultSuccess);
                        }
                        return executionResultSuccess;
                    } catch (Throwable th2) {
                        th = th2;
                        obj = objExecute;
                        ExecutionResult<T, R> executionResultFailed = ExecutionResult.failed(task.getId(), obj, th.getMessage());
                        Iterator it2 = TaskSchedulerImpl.this.executionListeners.iterator();
                        while (it2.hasNext()) {
                            ((ExecutionListener) it2.next()).onError(task, executionResultFailed, th);
                        }
                        Log.e(TaskSchedulerImpl.TAG, "Error Execution Task # %s", task.getId(), th);
                        return executionResultFailed;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        };
    }

    @Override // com.taobao.android.job.core.TaskScheduler
    public boolean addExecutionListener(ExecutionListener<T, R> executionListener) {
        if (executionListener != null) {
            return this.executionListeners.add(executionListener);
        }
        return false;
    }

    @Override // com.taobao.android.job.core.TaskScheduler
    public ExecutionResult<T, R> processResult() {
        try {
            return this.completionService.take().get();
        } catch (Exception e12) {
            throw new TaskExecutionException("Task executed failed", e12);
        }
    }

    @Override // com.taobao.android.job.core.TaskScheduler
    public boolean removeExecutionListener(ExecutionListener<T, R> executionListener) {
        if (executionListener != null) {
            return this.executionListeners.remove(executionListener);
        }
        return false;
    }

    @Override // com.taobao.android.job.core.TaskScheduler
    public ExecutionResult<T, R> submit(Task<T, R> task) {
        Log.v(TAG, "Received Task %s", task.getId());
        Callable<ExecutionResult<T, R>> callableNewCallable = newCallable(task);
        if (!task.shouldRunImmediately()) {
            this.completionService.submit(callableNewCallable);
            return null;
        }
        try {
            return callableNewCallable.call();
        } catch (Exception e12) {
            return ExecutionResult.failed(task.getId(), null, e12.getMessage());
        }
    }

    public String toString() {
        return this.executorService.toString();
    }
}
