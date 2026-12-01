package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowablePublish$PublishSubscriber<T> extends AtomicInteger implements uu1.g<T>, io.reactivex.disposables.b {
    static final FlowablePublish$InnerSubscriber[] EMPTY = new FlowablePublish$InnerSubscriber[0];
    static final FlowablePublish$InnerSubscriber[] TERMINATED = new FlowablePublish$InnerSubscriber[0];
    private static final long serialVersionUID = -202316842419149694L;
    final int bufferSize;
    final AtomicReference<FlowablePublish$PublishSubscriber<T>> current;
    volatile av1.g<T> queue;
    int sourceMode;
    volatile Object terminalEvent;
    final AtomicReference<oz1.d> upstream = new AtomicReference<>();
    final AtomicReference<FlowablePublish$InnerSubscriber<T>[]> subscribers = new AtomicReference<>(EMPTY);
    final AtomicBoolean shouldConnect = new AtomicBoolean();

    public FlowablePublish$PublishSubscriber(AtomicReference<FlowablePublish$PublishSubscriber<T>> atomicReference, int i) {
        this.current = atomicReference;
        this.bufferSize = i;
    }

    public boolean add(FlowablePublish$InnerSubscriber<T> flowablePublish$InnerSubscriber) {
        while (true) {
            FlowablePublish$InnerSubscriber<T>[] flowablePublish$InnerSubscriberArr = this.subscribers.get();
            if (flowablePublish$InnerSubscriberArr == TERMINATED) {
                return false;
            }
            int length = flowablePublish$InnerSubscriberArr.length;
            FlowablePublish$InnerSubscriber<T>[] flowablePublish$InnerSubscriberArr2 = new FlowablePublish$InnerSubscriber[length + 1];
            System.arraycopy(flowablePublish$InnerSubscriberArr, 0, flowablePublish$InnerSubscriberArr2, 0, length);
            flowablePublish$InnerSubscriberArr2[length] = flowablePublish$InnerSubscriber;
            AtomicReference<FlowablePublish$InnerSubscriber<T>[]> atomicReference = this.subscribers;
            while (!atomicReference.compareAndSet(flowablePublish$InnerSubscriberArr, flowablePublish$InnerSubscriberArr2)) {
                if (atomicReference.get() != flowablePublish$InnerSubscriberArr) {
                }
            }
            return true;
        }
    }

    public boolean checkTerminated(Object obj, boolean z) {
        int i = 0;
        if (obj != null) {
            if (!NotificationLite.isComplete(obj)) {
                Throwable error = NotificationLite.getError(obj);
                AtomicReference<FlowablePublish$PublishSubscriber<T>> atomicReference = this.current;
                while (!atomicReference.compareAndSet(this, null) && atomicReference.get() == this) {
                }
                FlowablePublish$InnerSubscriber<T>[] andSet = this.subscribers.getAndSet(TERMINATED);
                if (andSet.length != 0) {
                    int length = andSet.length;
                    while (i < length) {
                        andSet[i].child.onError(error);
                        i++;
                    }
                } else {
                    bv1.a.b(error);
                }
                return true;
            }
            if (z) {
                AtomicReference<FlowablePublish$PublishSubscriber<T>> atomicReference2 = this.current;
                while (!atomicReference2.compareAndSet(this, null) && atomicReference2.get() == this) {
                }
                FlowablePublish$InnerSubscriber<T>[] andSet2 = this.subscribers.getAndSet(TERMINATED);
                int length2 = andSet2.length;
                while (i < length2) {
                    andSet2[i].child.onComplete();
                    i++;
                }
                return true;
            }
        }
        return false;
    }

    public void dispatch() {
        FlowablePublish$InnerSubscriber<T>[] flowablePublish$InnerSubscriberArr;
        T tPoll;
        T tPoll2;
        if (getAndIncrement() != 0) {
            return;
        }
        AtomicReference<FlowablePublish$InnerSubscriber<T>[]> atomicReference = this.subscribers;
        int i = 1;
        FlowablePublish$InnerSubscriber<T>[] flowablePublish$InnerSubscriberArr2 = atomicReference.get();
        int iAddAndGet = 1;
        while (true) {
            Object obj = this.terminalEvent;
            av1.g<T> gVar = this.queue;
            boolean z = gVar == null || gVar.isEmpty();
            if (checkTerminated(obj, z)) {
                return;
            }
            if (!z) {
                int length = flowablePublish$InnerSubscriberArr2.length;
                int i2 = 0;
                long jMin = Long.MAX_VALUE;
                for (FlowablePublish$InnerSubscriber<T> flowablePublish$InnerSubscriber : flowablePublish$InnerSubscriberArr2) {
                    long j = flowablePublish$InnerSubscriber.get();
                    if (j != Long.MIN_VALUE) {
                        jMin = Math.min(jMin, j - flowablePublish$InnerSubscriber.emitted);
                    } else {
                        i2++;
                    }
                }
                long j2 = 1;
                if (length == i2) {
                    Object objError = this.terminalEvent;
                    try {
                        tPoll2 = gVar.poll();
                    } catch (Throwable th) {
                        io.reactivex.exceptions.a.a(th);
                        this.upstream.get().cancel();
                        objError = NotificationLite.error(th);
                        this.terminalEvent = objError;
                        tPoll2 = null;
                    }
                    if (checkTerminated(objError, tPoll2 == null)) {
                        return;
                    }
                    if (this.sourceMode != i) {
                        this.upstream.get().request(1L);
                    }
                    flowablePublish$InnerSubscriberArr = flowablePublish$InnerSubscriberArr2;
                } else {
                    int i3 = 0;
                    while (true) {
                        long j3 = i3;
                        if (j3 < jMin) {
                            Object objError2 = this.terminalEvent;
                            try {
                                tPoll = gVar.poll();
                            } catch (Throwable th2) {
                                io.reactivex.exceptions.a.a(th2);
                                this.upstream.get().cancel();
                                objError2 = NotificationLite.error(th2);
                                this.terminalEvent = objError2;
                                tPoll = null;
                            }
                            boolean z2 = tPoll == null;
                            if (checkTerminated(objError2, z2)) {
                                return;
                            }
                            if (z2) {
                                z = z2;
                            } else {
                                Object value = NotificationLite.getValue(tPoll);
                                int length2 = flowablePublish$InnerSubscriberArr2.length;
                                int i4 = 0;
                                boolean z3 = false;
                                while (i4 < length2) {
                                    long j4 = j2;
                                    FlowablePublish$InnerSubscriber<T> flowablePublish$InnerSubscriber2 = flowablePublish$InnerSubscriberArr2[i4];
                                    long j5 = flowablePublish$InnerSubscriber2.get();
                                    if (j5 != Long.MIN_VALUE) {
                                        if (j5 != Long.MAX_VALUE) {
                                            flowablePublish$InnerSubscriber2.emitted += j4;
                                        }
                                        flowablePublish$InnerSubscriber2.child.onNext(value);
                                    } else {
                                        z3 = true;
                                    }
                                    i4++;
                                    flowablePublish$InnerSubscriberArr2 = flowablePublish$InnerSubscriberArr2;
                                    j2 = j4;
                                }
                                FlowablePublish$InnerSubscriber<T>[] flowablePublish$InnerSubscriberArr3 = flowablePublish$InnerSubscriberArr2;
                                long j6 = j2;
                                i3++;
                                FlowablePublish$InnerSubscriber<T>[] flowablePublish$InnerSubscriberArr4 = atomicReference.get();
                                if (z3 || flowablePublish$InnerSubscriberArr4 != flowablePublish$InnerSubscriberArr3) {
                                    if (i3 != 0 && this.sourceMode != 1) {
                                        this.upstream.get().request(i3);
                                    }
                                    flowablePublish$InnerSubscriberArr2 = flowablePublish$InnerSubscriberArr4;
                                } else {
                                    flowablePublish$InnerSubscriberArr2 = flowablePublish$InnerSubscriberArr3;
                                    z = z2;
                                    j2 = j6;
                                }
                            }
                            i = 1;
                        }
                        flowablePublish$InnerSubscriberArr = flowablePublish$InnerSubscriberArr2;
                        if (i3 != 0 && this.sourceMode != 1) {
                            this.upstream.get().request(j3);
                        }
                        if (jMin == 0 || z) {
                        }
                        i = 1;
                    }
                }
                flowablePublish$InnerSubscriberArr2 = flowablePublish$InnerSubscriberArr;
                i = 1;
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
            flowablePublish$InnerSubscriberArr2 = atomicReference.get();
            i = 1;
        }
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        FlowablePublish$InnerSubscriber<T>[] flowablePublish$InnerSubscriberArr = this.subscribers.get();
        FlowablePublish$InnerSubscriber<T>[] flowablePublish$InnerSubscriberArr2 = TERMINATED;
        if (flowablePublish$InnerSubscriberArr == flowablePublish$InnerSubscriberArr2 || this.subscribers.getAndSet(flowablePublish$InnerSubscriberArr2) == flowablePublish$InnerSubscriberArr2) {
            return;
        }
        AtomicReference<FlowablePublish$PublishSubscriber<T>> atomicReference = this.current;
        while (!atomicReference.compareAndSet(this, null) && atomicReference.get() == this) {
        }
        SubscriptionHelper.cancel(this.upstream);
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.subscribers.get() == TERMINATED;
    }

    @Override // oz1.c
    public void onComplete() {
        if (this.terminalEvent == null) {
            this.terminalEvent = NotificationLite.complete();
            dispatch();
        }
    }

    @Override // oz1.c
    public void onError(Throwable th) {
        if (this.terminalEvent != null) {
            bv1.a.b(th);
        } else {
            this.terminalEvent = NotificationLite.error(th);
            dispatch();
        }
    }

    @Override // oz1.c
    public void onNext(T t) {
        if (this.sourceMode != 0 || this.queue.offer(t)) {
            dispatch();
        } else {
            onError(new MissingBackpressureException("Prefetch queue is full?!"));
        }
    }

    @Override // oz1.c
    public void onSubscribe(oz1.d dVar) {
        if (SubscriptionHelper.setOnce(this.upstream, dVar)) {
            if (dVar instanceof av1.d) {
                av1.d dVar2 = (av1.d) dVar;
                int iRequestFusion = dVar2.requestFusion(7);
                if (iRequestFusion == 1) {
                    this.sourceMode = iRequestFusion;
                    this.queue = dVar2;
                    this.terminalEvent = NotificationLite.complete();
                    dispatch();
                    return;
                }
                if (iRequestFusion == 2) {
                    this.sourceMode = iRequestFusion;
                    this.queue = dVar2;
                    dVar.request(this.bufferSize);
                    return;
                }
            }
            this.queue = new SpscArrayQueue(this.bufferSize);
            dVar.request(this.bufferSize);
        }
    }

    public void remove(FlowablePublish$InnerSubscriber<T> flowablePublish$InnerSubscriber) {
        FlowablePublish$InnerSubscriber<T>[] flowablePublish$InnerSubscriberArr;
        while (true) {
            FlowablePublish$InnerSubscriber<T>[] flowablePublish$InnerSubscriberArr2 = this.subscribers.get();
            int length = flowablePublish$InnerSubscriberArr2.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (flowablePublish$InnerSubscriberArr2[i].equals(flowablePublish$InnerSubscriber)) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                flowablePublish$InnerSubscriberArr = EMPTY;
            } else {
                FlowablePublish$InnerSubscriber<T>[] flowablePublish$InnerSubscriberArr3 = new FlowablePublish$InnerSubscriber[length - 1];
                System.arraycopy(flowablePublish$InnerSubscriberArr2, 0, flowablePublish$InnerSubscriberArr3, 0, i);
                System.arraycopy(flowablePublish$InnerSubscriberArr2, i + 1, flowablePublish$InnerSubscriberArr3, i, (length - i) - 1);
                flowablePublish$InnerSubscriberArr = flowablePublish$InnerSubscriberArr3;
            }
            AtomicReference<FlowablePublish$InnerSubscriber<T>[]> atomicReference = this.subscribers;
            while (!atomicReference.compareAndSet(flowablePublish$InnerSubscriberArr2, flowablePublish$InnerSubscriberArr)) {
                if (atomicReference.get() != flowablePublish$InnerSubscriberArr2) {
                }
            }
            return;
        }
    }
}
