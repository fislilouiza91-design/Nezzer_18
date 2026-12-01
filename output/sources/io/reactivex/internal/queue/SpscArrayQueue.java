package io.reactivex.internal.queue;

import av1.f;
import io.reactivex.annotations.Nullable;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class SpscArrayQueue<E> extends AtomicReferenceArray<E> implements f<E> {
    private static final Integer MAX_LOOK_AHEAD_STEP = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);
    private static final long serialVersionUID = -1296597691183856449L;
    final AtomicLong consumerIndex;
    final int lookAheadStep;
    final int mask;
    final AtomicLong producerIndex;
    long producerLookAhead;

    public SpscArrayQueue(int i12) {
        super(1 << (32 - Integer.numberOfLeadingZeros(i12 - 1)));
        this.mask = length() - 1;
        this.producerIndex = new AtomicLong();
        this.consumerIndex = new AtomicLong();
        this.lookAheadStep = Math.min(i12 / 4, MAX_LOOK_AHEAD_STEP.intValue());
    }

    public int calcElementOffset(long j12, int i12) {
        return ((int) j12) & i12;
    }

    @Override // av1.g
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // av1.g
    public boolean isEmpty() {
        return this.producerIndex.get() == this.consumerIndex.get();
    }

    public E lvElement(int i12) {
        return get(i12);
    }

    @Override // av1.g
    public boolean offer(E e12) {
        if (e12 == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        int i12 = this.mask;
        long j12 = this.producerIndex.get();
        int iCalcElementOffset = calcElementOffset(j12, i12);
        if (j12 >= this.producerLookAhead) {
            long j13 = ((long) this.lookAheadStep) + j12;
            if (lvElement(calcElementOffset(j13, i12)) == null) {
                this.producerLookAhead = j13;
            } else if (lvElement(iCalcElementOffset) != null) {
                return false;
            }
        }
        soElement(iCalcElementOffset, e12);
        soProducerIndex(j12 + 1);
        return true;
    }

    @Override // av1.g
    @Nullable
    public E poll() {
        long j12 = this.consumerIndex.get();
        int iCalcElementOffset = calcElementOffset(j12);
        E eLvElement = lvElement(iCalcElementOffset);
        if (eLvElement == null) {
            return null;
        }
        soConsumerIndex(j12 + 1);
        soElement(iCalcElementOffset, null);
        return eLvElement;
    }

    public void soConsumerIndex(long j12) {
        this.consumerIndex.lazySet(j12);
    }

    public void soElement(int i12, E e12) {
        lazySet(i12, e12);
    }

    public void soProducerIndex(long j12) {
        this.producerIndex.lazySet(j12);
    }

    public int calcElementOffset(long j12) {
        return this.mask & ((int) j12);
    }

    public boolean offer(E e12, E e13) {
        return offer(e12) && offer(e13);
    }
}
