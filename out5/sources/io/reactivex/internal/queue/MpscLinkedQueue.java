package io.reactivex.internal.queue;

import av1.f;
import io.reactivex.annotations.Nullable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class MpscLinkedQueue<T> implements f<T> {
    public final AtomicReference<LinkedQueueNode<T>> a;
    public final AtomicReference<LinkedQueueNode<T>> b;

    public static final class LinkedQueueNode<E> extends AtomicReference<LinkedQueueNode<E>> {
        private static final long serialVersionUID = 2404266111789071508L;
        private E value;

        public LinkedQueueNode() {
        }

        public E getAndNullValue() {
            E eLpValue = lpValue();
            spValue(null);
            return eLpValue;
        }

        public E lpValue() {
            return this.value;
        }

        public LinkedQueueNode<E> lvNext() {
            return get();
        }

        public void soNext(LinkedQueueNode<E> linkedQueueNode) {
            lazySet(linkedQueueNode);
        }

        public void spValue(E e) {
            this.value = e;
        }

        public LinkedQueueNode(E e) {
            spValue(e);
        }
    }

    public MpscLinkedQueue() {
        AtomicReference<LinkedQueueNode<T>> atomicReference = new AtomicReference<>();
        this.a = atomicReference;
        AtomicReference<LinkedQueueNode<T>> atomicReference2 = new AtomicReference<>();
        this.b = atomicReference2;
        LinkedQueueNode<T> linkedQueueNode = new LinkedQueueNode<>();
        atomicReference2.lazySet(linkedQueueNode);
        atomicReference.getAndSet(linkedQueueNode);
    }

    @Override // av1.g
    public final void clear() {
        while (poll() != null && !isEmpty()) {
        }
    }

    @Override // av1.g
    public final boolean isEmpty() {
        return this.b.get() == this.a.get();
    }

    @Override // av1.g
    public final boolean offer(T t) {
        if (t == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        LinkedQueueNode<T> linkedQueueNode = new LinkedQueueNode<>(t);
        this.a.getAndSet(linkedQueueNode).soNext(linkedQueueNode);
        return true;
    }

    @Override // av1.g
    @Nullable
    public final T poll() {
        LinkedQueueNode<T> linkedQueueNodeLvNext;
        AtomicReference<LinkedQueueNode<T>> atomicReference = this.b;
        LinkedQueueNode<T> linkedQueueNode = atomicReference.get();
        LinkedQueueNode<T> linkedQueueNodeLvNext2 = linkedQueueNode.lvNext();
        if (linkedQueueNodeLvNext2 != null) {
            T andNullValue = linkedQueueNodeLvNext2.getAndNullValue();
            atomicReference.lazySet(linkedQueueNodeLvNext2);
            return andNullValue;
        }
        if (linkedQueueNode == this.a.get()) {
            return null;
        }
        do {
            linkedQueueNodeLvNext = linkedQueueNode.lvNext();
        } while (linkedQueueNodeLvNext == null);
        T andNullValue2 = linkedQueueNodeLvNext.getAndNullValue();
        atomicReference.lazySet(linkedQueueNodeLvNext);
        return andNullValue2;
    }
}
