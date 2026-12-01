package com.taobao.rxm.request;

import com.taobao.rxm.produce.ProducerListener;
import java.lang.reflect.ParameterizedType;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class RequestContext {
    private static final AtomicInteger sAtomicId = new AtomicInteger(1);
    private Set<RequestCancelListener> mCancelListeners;
    private volatile boolean mCancelled;
    private volatile boolean mCancelledInMultiplex;
    private final boolean mEnableGenericTypeCheck;
    private final int mId;
    private MultiplexCancelListener mMultiplexCancelListener;
    private volatile int mMultiplexPipeline;
    private ProducerListener mProducerListener;
    private int mSchedulePriority;

    public RequestContext(boolean z12) {
        this.mSchedulePriority = 2;
        AtomicInteger atomicInteger = sAtomicId;
        synchronized (atomicInteger) {
            try {
                if (atomicInteger.get() < 0) {
                    atomicInteger.set(1);
                }
                this.mId = atomicInteger.getAndIncrement();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.mEnableGenericTypeCheck = z12;
    }

    private void callCancelListeners() {
        HashSet hashSet;
        int size;
        synchronized (this) {
            try {
                Set<RequestCancelListener> set = this.mCancelListeners;
                if (set == null || (size = set.size()) <= 0) {
                    hashSet = null;
                } else {
                    hashSet = new HashSet(size);
                    hashSet.addAll(this.mCancelListeners);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((RequestCancelListener) it.next()).onCancel(this);
            }
            hashSet.clear();
        }
    }

    public void cancel() {
        this.mCancelledInMultiplex = true;
        MultiplexCancelListener multiplexCancelListener = this.mMultiplexCancelListener;
        if (multiplexCancelListener != null) {
            multiplexCancelListener.onCancelRequest(this);
        }
        if (isMultiplexPipeline()) {
            return;
        }
        cancelInMultiplex(true);
    }

    public void cancelInMultiplex(boolean z12) {
        this.mCancelled = z12;
        if (z12) {
            callCancelListeners();
        }
    }

    public int getId() {
        return this.mId;
    }

    public abstract String getMultiplexKey();

    public int getMultiplexPipeline() {
        return this.mMultiplexPipeline;
    }

    public ProducerListener getProducerListener() {
        return this.mProducerListener;
    }

    public int getSchedulePriority() {
        return this.mSchedulePriority;
    }

    public boolean isCancelled() {
        return this.mCancelled;
    }

    public boolean isCancelledInMultiplex() {
        return this.mCancelledInMultiplex;
    }

    public boolean isMultiplexPipeline() {
        return this.mMultiplexPipeline == this.mId;
    }

    public boolean registerCancelListener(RequestCancelListener requestCancelListener) {
        boolean zAdd;
        if (this.mEnableGenericTypeCheck) {
            Class cls = (Class) ((ParameterizedType) requestCancelListener.getClass().getGenericInterfaces()[0]).getActualTypeArguments()[0];
            if (!cls.isInstance(this)) {
                throw new RuntimeException("this[" + getClass() + "] CANNOT be assigned to generic[" + cls + "] of RequestCancelListener");
            }
        }
        synchronized (this) {
            try {
                if (this.mCancelListeners == null) {
                    this.mCancelListeners = new HashSet();
                }
                zAdd = this.mCancelListeners.add(requestCancelListener);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zAdd;
    }

    public synchronized void reset() {
        this.mMultiplexPipeline = 0;
        Set<RequestCancelListener> set = this.mCancelListeners;
        if (set != null) {
            set.clear();
        }
    }

    public void setMultiplexCancelListener(MultiplexCancelListener multiplexCancelListener) {
        this.mMultiplexCancelListener = multiplexCancelListener;
    }

    public void setMultiplexPipeline(int i12) {
        this.mMultiplexPipeline = i12;
    }

    public void setProducerListener(ProducerListener producerListener) {
        this.mProducerListener = producerListener;
    }

    public void setSchedulePriority(int i12) {
        this.mSchedulePriority = i12;
    }

    public abstract void syncFrom(RequestContext requestContext);

    public synchronized boolean unregisterCancelListener(RequestCancelListener requestCancelListener) {
        Set<RequestCancelListener> set;
        set = this.mCancelListeners;
        return set != null && set.remove(requestCancelListener);
    }

    public RequestContext() {
        this(true);
    }
}
