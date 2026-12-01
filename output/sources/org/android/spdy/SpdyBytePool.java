package org.android.spdy;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SpdyBytePool {
    private static final int POOL_SIZE = 16;
    private static volatile SpdyBytePool gInstance;
    private static final Object lock = new Object();
    private ArrayList<Deque<SpdyByteArray>> bucks;

    private SpdyBytePool() {
        this.bucks = null;
        this.bucks = new ArrayList<>(16);
        for (int i12 = 0; i12 < 16; i12++) {
            this.bucks.add(null);
        }
    }

    public static SpdyBytePool getInstance() {
        if (gInstance == null) {
            synchronized (lock) {
                try {
                    if (gInstance == null) {
                        gInstance = new SpdyBytePool();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return gInstance;
    }

    public SpdyByteArray getSpdyByteArray(int i12) {
        int i13 = (i12 + 4095) & (-4096);
        int i14 = i13 > 0 ? i13 >> 12 : 0;
        SpdyByteArray spdyByteArrayPop = null;
        if (i14 < 16) {
            synchronized (lock) {
                try {
                    Deque<SpdyByteArray> deque = this.bucks.get(i14);
                    if (deque != null && deque.size() > 0) {
                        spdyByteArrayPop = deque.pop();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return spdyByteArrayPop == null ? new SpdyByteArray(i13) : spdyByteArrayPop;
    }

    public void recycle(SpdyByteArray spdyByteArray) {
        int i12 = spdyByteArray.length;
        int i13 = i12 > 0 ? i12 >> 12 : 0;
        if (i13 < 16) {
            synchronized (lock) {
                try {
                    Deque<SpdyByteArray> arrayDeque = this.bucks.get(i13);
                    if (arrayDeque == null) {
                        arrayDeque = new ArrayDeque<>(16);
                        this.bucks.set(i13, arrayDeque);
                    }
                    arrayDeque.push(spdyByteArray);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
