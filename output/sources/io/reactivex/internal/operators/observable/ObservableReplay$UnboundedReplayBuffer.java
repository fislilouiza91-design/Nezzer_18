package io.reactivex.internal.operators.observable;

import io.reactivex.internal.util.NotificationLite;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class ObservableReplay$UnboundedReplayBuffer<T> extends ArrayList<Object> implements v<T> {
    private static final long serialVersionUID = 7063189396499112664L;
    volatile int size;

    public ObservableReplay$UnboundedReplayBuffer(int i12) {
        super(i12);
    }

    @Override // io.reactivex.internal.operators.observable.v
    public void complete() {
        add(NotificationLite.complete());
        this.size++;
    }

    @Override // io.reactivex.internal.operators.observable.v
    public void error(Throwable th2) {
        add(NotificationLite.error(th2));
        this.size++;
    }

    @Override // io.reactivex.internal.operators.observable.v
    public void next(T t7) {
        add(NotificationLite.next(t7));
        this.size++;
    }

    @Override // io.reactivex.internal.operators.observable.v
    public void replay(ObservableReplay$InnerDisposable<T> observableReplay$InnerDisposable) {
        if (observableReplay$InnerDisposable.getAndIncrement() != 0) {
            return;
        }
        uu1.q<? super T> qVar = observableReplay$InnerDisposable.child;
        int iAddAndGet = 1;
        while (!observableReplay$InnerDisposable.isDisposed()) {
            int i12 = this.size;
            Integer num = (Integer) observableReplay$InnerDisposable.index();
            int iIntValue = num != null ? num.intValue() : 0;
            while (iIntValue < i12) {
                if (NotificationLite.accept(get(iIntValue), qVar) || observableReplay$InnerDisposable.isDisposed()) {
                    return;
                } else {
                    iIntValue++;
                }
            }
            observableReplay$InnerDisposable.index = Integer.valueOf(iIntValue);
            iAddAndGet = observableReplay$InnerDisposable.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }
}
