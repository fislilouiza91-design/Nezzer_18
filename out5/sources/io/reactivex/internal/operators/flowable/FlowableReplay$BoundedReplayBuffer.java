package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.util.NotificationLite;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class FlowableReplay$BoundedReplayBuffer<T> extends AtomicReference<FlowableReplay$Node> implements l<T> {
    private static final long serialVersionUID = 2346567790059478686L;
    long index;
    int size;
    FlowableReplay$Node tail;

    public FlowableReplay$BoundedReplayBuffer() {
        FlowableReplay$Node flowableReplay$Node = new FlowableReplay$Node(null, 0L);
        this.tail = flowableReplay$Node;
        set(flowableReplay$Node);
    }

    public final void addLast(FlowableReplay$Node flowableReplay$Node) {
        this.tail.set(flowableReplay$Node);
        this.tail = flowableReplay$Node;
        this.size++;
    }

    public final void collect(Collection<? super T> collection) {
        FlowableReplay$Node head = getHead();
        while (true) {
            head = head.get();
            if (head == null) {
                return;
            }
            Object objLeaveTransform = leaveTransform(head.value);
            if (NotificationLite.isComplete(objLeaveTransform) || NotificationLite.isError(objLeaveTransform)) {
                return;
            } else {
                collection.add((Object) NotificationLite.getValue(objLeaveTransform));
            }
        }
    }

    @Override // io.reactivex.internal.operators.flowable.l
    public final void complete() {
        Object objEnterTransform = enterTransform(NotificationLite.complete());
        long j = this.index + 1;
        this.index = j;
        addLast(new FlowableReplay$Node(objEnterTransform, j));
        truncateFinal();
    }

    public Object enterTransform(Object obj) {
        return obj;
    }

    @Override // io.reactivex.internal.operators.flowable.l
    public final void error(Throwable th) {
        Object objEnterTransform = enterTransform(NotificationLite.error(th));
        long j = this.index + 1;
        this.index = j;
        addLast(new FlowableReplay$Node(objEnterTransform, j));
        truncateFinal();
    }

    public FlowableReplay$Node getHead() {
        return get();
    }

    public boolean hasCompleted() {
        Object obj = this.tail.value;
        return obj != null && NotificationLite.isComplete(leaveTransform(obj));
    }

    public boolean hasError() {
        Object obj = this.tail.value;
        return obj != null && NotificationLite.isError(leaveTransform(obj));
    }

    public Object leaveTransform(Object obj) {
        return obj;
    }

    @Override // io.reactivex.internal.operators.flowable.l
    public final void next(T t) {
        Object objEnterTransform = enterTransform(NotificationLite.next(t));
        long j = this.index + 1;
        this.index = j;
        addLast(new FlowableReplay$Node(objEnterTransform, j));
        truncate();
    }

    public final void removeFirst() {
        FlowableReplay$Node flowableReplay$Node = get().get();
        if (flowableReplay$Node == null) {
            throw new IllegalStateException("Empty list!");
        }
        this.size--;
        setFirst(flowableReplay$Node);
    }

    public final void removeSome(int i) {
        FlowableReplay$Node flowableReplay$Node = get();
        while (i > 0) {
            flowableReplay$Node = flowableReplay$Node.get();
            i--;
            this.size--;
        }
        setFirst(flowableReplay$Node);
    }

    @Override // io.reactivex.internal.operators.flowable.l
    public final void replay(FlowableReplay$InnerSubscription<T> flowableReplay$InnerSubscription) {
        FlowableReplay$Node flowableReplay$Node;
        synchronized (flowableReplay$InnerSubscription) {
            try {
                if (flowableReplay$InnerSubscription.emitting) {
                    flowableReplay$InnerSubscription.missed = true;
                    return;
                }
                flowableReplay$InnerSubscription.emitting = true;
                while (!flowableReplay$InnerSubscription.isDisposed()) {
                    long j = flowableReplay$InnerSubscription.get();
                    boolean z = j == Long.MAX_VALUE;
                    FlowableReplay$Node head = (FlowableReplay$Node) flowableReplay$InnerSubscription.index();
                    if (head == null) {
                        head = getHead();
                        flowableReplay$InnerSubscription.index = head;
                        io.reactivex.internal.util.b.a(flowableReplay$InnerSubscription.totalRequested, head.index);
                    }
                    long j2 = 0;
                    while (j != 0 && (flowableReplay$Node = head.get()) != null) {
                        Object objLeaveTransform = leaveTransform(flowableReplay$Node.value);
                        try {
                            if (NotificationLite.accept(objLeaveTransform, flowableReplay$InnerSubscription.child)) {
                                flowableReplay$InnerSubscription.index = null;
                                return;
                            }
                            j2++;
                            j--;
                            if (flowableReplay$InnerSubscription.isDisposed()) {
                                flowableReplay$InnerSubscription.index = null;
                                return;
                            }
                            head = flowableReplay$Node;
                        } catch (Throwable th) {
                            io.reactivex.exceptions.a.a(th);
                            flowableReplay$InnerSubscription.index = null;
                            flowableReplay$InnerSubscription.dispose();
                            if (NotificationLite.isError(objLeaveTransform) || NotificationLite.isComplete(objLeaveTransform)) {
                                return;
                            }
                            flowableReplay$InnerSubscription.child.onError(th);
                            return;
                        }
                    }
                    if (j2 != 0) {
                        flowableReplay$InnerSubscription.index = head;
                        if (!z) {
                            flowableReplay$InnerSubscription.produced(j2);
                        }
                    }
                    synchronized (flowableReplay$InnerSubscription) {
                        try {
                            if (!flowableReplay$InnerSubscription.missed) {
                                flowableReplay$InnerSubscription.emitting = false;
                                return;
                            }
                            flowableReplay$InnerSubscription.missed = false;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                flowableReplay$InnerSubscription.index = null;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final void setFirst(FlowableReplay$Node flowableReplay$Node) {
        set(flowableReplay$Node);
    }

    public final void trimHead() {
        FlowableReplay$Node flowableReplay$Node = get();
        if (flowableReplay$Node.value != null) {
            FlowableReplay$Node flowableReplay$Node2 = new FlowableReplay$Node(null, 0L);
            flowableReplay$Node2.lazySet(flowableReplay$Node.get());
            set(flowableReplay$Node2);
        }
    }

    public void truncate() {
    }

    public void truncateFinal() {
        trimHead();
    }
}
