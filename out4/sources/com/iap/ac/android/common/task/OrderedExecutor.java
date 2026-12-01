package com.iap.ac.android.common.task;

import com.iap.ac.android.common.log.ACLog;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class OrderedExecutor<K> {
    private final Executor executor;
    private final Map<K, OrderedExecutor<K>.Task> tasks = new HashMap();

    public class Task implements Runnable {
        private final Lock lock = new ReentrantLock();
        private final Queue<Runnable> queue = new LinkedList();

        public Task() {
        }

        public void add(Runnable runnable) {
            this.lock.lock();
            try {
                boolean zIsEmpty = this.queue.isEmpty();
                this.queue.offer(runnable);
                this.lock.unlock();
                if (zIsEmpty) {
                    OrderedExecutor.this.executor.execute(this);
                }
            } catch (Throwable th) {
                this.lock.unlock();
                throw th;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.lock.lock();
            try {
                Runnable runnablePeek = this.queue.peek();
                this.lock.unlock();
                if (runnablePeek == null) {
                    return;
                }
                try {
                    runnablePeek.run();
                    this.lock.lock();
                    try {
                        this.queue.poll();
                        if (!this.queue.isEmpty()) {
                            OrderedExecutor.this.executor.execute(this);
                        }
                        this.lock.unlock();
                    } catch (Throwable th) {
                        try {
                            ACLog.e("OrderedExecutor", "task run finally", th);
                        } finally {
                            this.lock.unlock();
                        }
                    }
                } catch (Throwable th2) {
                    this.lock.lock();
                    try {
                        this.queue.poll();
                        if (!this.queue.isEmpty()) {
                            OrderedExecutor.this.executor.execute(this);
                        }
                    } catch (Throwable th3) {
                        try {
                            ACLog.e("OrderedExecutor", "task run finally", th3);
                        } finally {
                            this.lock.unlock();
                        }
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                this.lock.unlock();
                throw th4;
            }
        }
    }

    public OrderedExecutor(Executor executor) {
        this.executor = executor;
    }

    public Executor getExecutor() {
        return this.executor;
    }

    public synchronized void submit(K k, Runnable runnable) {
        try {
            OrderedExecutor<K>.Task task = this.tasks.get(k);
            if (task == null) {
                task = new Task();
                this.tasks.put(k, task);
            }
            task.add(runnable);
        } catch (Throwable th) {
            throw th;
        }
    }
}
