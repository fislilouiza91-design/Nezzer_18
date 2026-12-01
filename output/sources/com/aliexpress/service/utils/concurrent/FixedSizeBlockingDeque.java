package com.aliexpress.service.utils.concurrent;

import com.aliexpress.service.utils.x;
import java.util.concurrent.LinkedBlockingDeque;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class FixedSizeBlockingDeque<E> extends LinkedBlockingDeque<E> {
    public static final String SEPERATOR_1 = ";";
    public static final String SEPERATOR_2 = ",";
    private final int capacity;
    private String seperator;

    public FixedSizeBlockingDeque(int i12) {
        this(i12, SEPERATOR_1);
    }

    @Override // java.util.concurrent.LinkedBlockingDeque, java.util.Queue, java.util.concurrent.BlockingDeque, java.util.concurrent.BlockingQueue, java.util.Deque
    public boolean offer(E e12) {
        if (size() >= this.capacity) {
            poll();
        }
        return super.offer(e12);
    }

    @Override // java.util.concurrent.LinkedBlockingDeque, java.util.AbstractCollection
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        LinkedBlockingDeque linkedBlockingDeque = new LinkedBlockingDeque(this);
        while (true) {
            Object objPollLast = linkedBlockingDeque.pollLast();
            if (objPollLast == null) {
                break;
            }
            sb2.append(this.seperator + objPollLast.toString());
        }
        String string = sb2.toString();
        return (x.f(string) && string.startsWith(this.seperator)) ? string.substring(1) : string;
    }

    public FixedSizeBlockingDeque(int i12, String str) {
        super(i12);
        this.capacity = i12;
        this.seperator = str;
    }
}
