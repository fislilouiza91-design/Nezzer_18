package io.reactivex.internal.operators.observable;

import com.taobao.android.abilitykit.ability.storage.LocalStorageAbility;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class BlockingObservableIterable$BlockingObservableIterator<T> extends AtomicReference<io.reactivex.disposables.b> implements uu1.q<T>, Iterator<T>, io.reactivex.disposables.b {
    private static final long serialVersionUID = 6695226475494099826L;
    final Condition condition;
    volatile boolean done;
    Throwable error;
    final Lock lock;
    final io.reactivex.internal.queue.a<T> queue;

    public BlockingObservableIterable$BlockingObservableIterator(int i12) {
        this.queue = new io.reactivex.internal.queue.a<>(i12);
        ReentrantLock reentrantLock = new ReentrantLock();
        this.lock = reentrantLock;
        this.condition = reentrantLock.newCondition();
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        while (true) {
            boolean z12 = this.done;
            boolean zIsEmpty = this.queue.isEmpty();
            if (z12) {
                Throwable th2 = this.error;
                if (th2 != null) {
                    throw ExceptionHelper.d(th2);
                }
                if (zIsEmpty) {
                    return false;
                }
            }
            if (!zIsEmpty) {
                return true;
            }
            try {
                this.lock.lock();
                while (!this.done && this.queue.isEmpty()) {
                    try {
                        this.condition.await();
                    } catch (Throwable th3) {
                        this.lock.unlock();
                        throw th3;
                    }
                }
                this.lock.unlock();
            } catch (InterruptedException e12) {
                DisposableHelper.dispose(this);
                signalConsumer();
                throw ExceptionHelper.d(e12);
            }
        }
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    @Override // java.util.Iterator
    public T next() {
        if (hasNext()) {
            return this.queue.poll();
        }
        throw new NoSuchElementException();
    }

    @Override // uu1.q
    public void onComplete() {
        this.done = true;
        signalConsumer();
    }

    @Override // uu1.q
    public void onError(Throwable th2) {
        this.error = th2;
        this.done = true;
        signalConsumer();
    }

    @Override // uu1.q
    public void onNext(T t7) {
        this.queue.offer(t7);
        signalConsumer();
    }

    @Override // uu1.q
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        DisposableHelper.setOnce(this, bVar);
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException(LocalStorageAbility.API_REMOVE);
    }

    public void signalConsumer() {
        this.lock.lock();
        try {
            this.condition.signalAll();
        } finally {
            this.lock.unlock();
        }
    }
}
