package com.iap.ac.android.common.task.async;

import androidx.annotation.Nullable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class IAPFuture<T> implements Future<T>, IAPAsyncCallback<T> {
    private Exception mError;
    private final String mName;
    private T mResult;
    private boolean mResultReceived;

    public static final class IAPExecutionException extends ExecutionException {
        public final Exception error;
        public final String name;

        public IAPExecutionException(String str, Exception exc) {
            this.name = str;
            this.error = exc;
        }
    }

    private IAPFuture(String str) {
        this.mName = str;
    }

    @Nullable
    private synchronized T doGet(Long l12) throws InterruptedException, IAPExecutionException, TimeoutException {
        if (this.mError != null) {
            throw new IAPExecutionException(this.mName, this.mError);
        }
        if (this.mResultReceived) {
            if (isCancelled()) {
                throw new CancellationException();
            }
            return this.mResult;
        }
        if (l12 == null) {
            wait(0L);
        } else if (l12.longValue() > 0) {
            wait(l12.longValue());
        }
        if (this.mError != null) {
            throw new IAPExecutionException(this.mName, this.mError);
        }
        if (!this.mResultReceived) {
            throw new TimeoutException();
        }
        if (isCancelled()) {
            throw new CancellationException();
        }
        return this.mResult;
    }

    public static <T> IAPFuture<T> newFuture(String str) {
        return new IAPFuture<>(str);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z12) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public T get() throws InterruptedException, IAPExecutionException {
        try {
            return doGet(null);
        } catch (TimeoutException e12) {
            throw new AssertionError(e12);
        }
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isDone() {
        return this.mResultReceived || this.mError != null;
    }

    @Override // com.iap.ac.android.common.task.async.IAPAsyncCallback
    public synchronized void onFailure(Exception exc) {
        this.mError = exc;
        notifyAll();
    }

    @Override // com.iap.ac.android.common.task.async.IAPAsyncCallback
    public synchronized void onSuccess(@Nullable T t7) {
        this.mResultReceived = true;
        this.mResult = t7;
        notifyAll();
    }

    @Override // java.util.concurrent.Future
    @Nullable
    public T get(long j12, TimeUnit timeUnit) throws InterruptedException, IAPExecutionException, TimeoutException {
        return doGet(Long.valueOf(TimeUnit.MILLISECONDS.convert(j12, timeUnit)));
    }
}
