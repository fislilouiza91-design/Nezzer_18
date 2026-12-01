package com.taobao.monitor.impl.trace;

import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.logger.Logger;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AbsDispatcher<LISTENER> implements IDispatcher<LISTENER> {
    private static final String TAG = "AbsDispatcher";
    private final Class tClass = getTClass();
    protected final List<LISTENER> listeners = new ArrayList();

    public interface ListenerCaller<LISTENER> {
        void callListener(LISTENER listener);
    }

    public AbsDispatcher() {
        Logger.i(TAG, getClass().getSimpleName(), " init");
    }

    private void async(Runnable runnable) {
        Global.instance().handler().post(runnable);
    }

    private boolean checkValid(LISTENER listener) {
        return isValidListener(listener, this.tClass);
    }

    private Class getTClass() {
        Type[] actualTypeArguments;
        if (DynamicConstants.initPerformanceOpt) {
            return Object.class;
        }
        try {
            Type genericSuperclass = getClass().getGenericSuperclass();
            if ((genericSuperclass instanceof ParameterizedType) && (actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments()) != null && actualTypeArguments.length != 0) {
                return (Class) actualTypeArguments[0];
            }
        } catch (Throwable unused) {
        }
        return Object.class;
    }

    private boolean isValidListener(LISTENER listener, Class cls) {
        if (cls == null) {
            return false;
        }
        return cls.isInstance(listener);
    }

    @Override // com.taobao.monitor.impl.trace.IDispatcher
    public final void addListener(final LISTENER listener) {
        if ((this instanceof EmptyDispatcher) || listener == null || !checkValid(listener)) {
            return;
        }
        async(new Runnable() { // from class: com.taobao.monitor.impl.trace.AbsDispatcher.1
            @Override // java.lang.Runnable
            public void run() {
                if (AbsDispatcher.this.listeners.contains(listener)) {
                    return;
                }
                AbsDispatcher.this.listeners.add((LISTENER) listener);
            }
        });
    }

    public final void foreach(final ListenerCaller<LISTENER> listenerCaller) {
        async(new Runnable() { // from class: com.taobao.monitor.impl.trace.AbsDispatcher.3
            @Override // java.lang.Runnable
            public void run() {
                Iterator<LISTENER> it = AbsDispatcher.this.listeners.iterator();
                while (it.hasNext()) {
                    listenerCaller.callListener(it.next());
                }
            }
        });
    }

    @Override // com.taobao.monitor.impl.trace.IDispatcher
    public final void removeListener(final LISTENER listener) {
        if ((this instanceof EmptyDispatcher) || listener == null) {
            return;
        }
        async(new Runnable() { // from class: com.taobao.monitor.impl.trace.AbsDispatcher.2
            @Override // java.lang.Runnable
            public void run() {
                AbsDispatcher.this.listeners.remove(listener);
            }
        });
    }
}
