package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.util.NotificationLite;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableReplay$UnboundedReplayBuffer<T> extends ArrayList<Object> implements l<T> {
    private static final long serialVersionUID = 7063189396499112664L;
    volatile int size;

    public FlowableReplay$UnboundedReplayBuffer(int i12) {
        super(i12);
    }

    @Override // io.reactivex.internal.operators.flowable.l
    public void complete() {
        add(NotificationLite.complete());
        this.size++;
    }

    @Override // io.reactivex.internal.operators.flowable.l
    public void error(Throwable th2) {
        add(NotificationLite.error(th2));
        this.size++;
    }

    @Override // io.reactivex.internal.operators.flowable.l
    public void next(T t7) {
        add(NotificationLite.next(t7));
        this.size++;
    }

    @Override // io.reactivex.internal.operators.flowable.l
    public void replay(FlowableReplay$InnerSubscription<T> flowableReplay$InnerSubscription) {
        synchronized (flowableReplay$InnerSubscription) {
            try {
                if (flowableReplay$InnerSubscription.emitting) {
                    flowableReplay$InnerSubscription.missed = true;
                    return;
                }
                flowableReplay$InnerSubscription.emitting = true;
                oz1.c<? super T> cVar = flowableReplay$InnerSubscription.child;
                while (!flowableReplay$InnerSubscription.isDisposed()) {
                    int i12 = this.size;
                    Integer num = (Integer) flowableReplay$InnerSubscription.index();
                    int iIntValue = num != null ? num.intValue() : 0;
                    long j12 = flowableReplay$InnerSubscription.get();
                    long j13 = j12;
                    long j14 = 0;
                    while (j13 != 0 && iIntValue < i12) {
                        Object obj = get(iIntValue);
                        try {
                            if (NotificationLite.accept(obj, cVar) || flowableReplay$InnerSubscription.isDisposed()) {
                                return;
                            }
                            iIntValue++;
                            j13--;
                            j14++;
                        } catch (Throwable th2) {
                            io.reactivex.exceptions.a.a(th2);
                            flowableReplay$InnerSubscription.dispose();
                            if (NotificationLite.isError(obj) || NotificationLite.isComplete(obj)) {
                                return;
                            }
                            cVar.onError(th2);
                            return;
                        }
                    }
                    if (j14 != 0) {
                        flowableReplay$InnerSubscription.index = Integer.valueOf(iIntValue);
                        if (j12 != Long.MAX_VALUE) {
                            flowableReplay$InnerSubscription.produced(j14);
                        }
                    }
                    synchronized (flowableReplay$InnerSubscription) {
                        try {
                            if (!flowableReplay$InnerSubscription.missed) {
                                flowableReplay$InnerSubscription.emitting = false;
                                return;
                            }
                            flowableReplay$InnerSubscription.missed = false;
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
