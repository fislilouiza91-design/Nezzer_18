package com.taobao.monitor.impl.data.windowevent;

import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Window;
import com.taobao.monitor.impl.util.TimeUtils;
import com.taobao.monitor.logger.DataLoggerUtils;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class WindowCallbackProxy implements InvocationHandler {
    private static final String TAG = "WindowCallbackProxy";
    private final Window.Callback real;
    final List<DispatchEventListener> listeners = new ArrayList(2);
    final List<WindowFocusChangedListener> windowFocusListeners = new ArrayList(2);

    public interface DispatchEventListener {
        void dispatchKeyEvent(KeyEvent keyEvent);

        void dispatchTouchEvent(int i12, float f12, float f13, long j12);
    }

    public interface WindowFocusChangedListener {
        void onWindowFocusChanged(boolean z12);
    }

    public WindowCallbackProxy(Window.Callback callback) {
        this.real = callback;
    }

    private float safeGetX(MotionEvent motionEvent) {
        try {
            return motionEvent.getX();
        } catch (IllegalArgumentException e12) {
            DataLoggerUtils.log(TAG, e12);
            return -1.0f;
        }
    }

    private float safeGetY(MotionEvent motionEvent) {
        try {
            return motionEvent.getY();
        } catch (IllegalArgumentException e12) {
            DataLoggerUtils.log(TAG, e12);
            return -1.0f;
        }
    }

    public void addEventListenerIfAbsent(DispatchEventListener dispatchEventListener) {
        if (this.listeners.contains(dispatchEventListener)) {
            return;
        }
        this.listeners.add(dispatchEventListener);
    }

    public void addFocusListenerIfAbsent(WindowFocusChangedListener windowFocusChangedListener) {
        if (this.windowFocusListeners.contains(windowFocusChangedListener)) {
            return;
        }
        this.windowFocusListeners.add(windowFocusChangedListener);
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        Class cls = Boolean.TYPE;
        String name = method.getName();
        if ("dispatchTouchEvent".equals(name)) {
            if (objArr != null && objArr.length >= 1) {
                Object obj2 = objArr[0];
                if (obj2 instanceof MotionEvent) {
                    MotionEvent motionEvent = (MotionEvent) obj2;
                    int action = motionEvent.getAction();
                    float fSafeGetX = safeGetX(motionEvent);
                    float fSafeGetY = safeGetY(motionEvent);
                    long jCurrentTimeMillis = TimeUtils.currentTimeMillis();
                    for (DispatchEventListener dispatchEventListener : this.listeners) {
                        if (fSafeGetX > 0.0f && fSafeGetY > 0.0f) {
                            dispatchEventListener.dispatchTouchEvent(action, fSafeGetX, fSafeGetY, jCurrentTimeMillis);
                        }
                    }
                }
            }
        } else if ("dispatchKeyEvent".equals(name)) {
            if (objArr != null && objArr.length >= 1) {
                Object obj3 = objArr[0];
                if (obj3 instanceof KeyEvent) {
                    Iterator<DispatchEventListener> it = this.listeners.iterator();
                    while (it.hasNext()) {
                        it.next().dispatchKeyEvent((KeyEvent) obj3);
                    }
                }
            }
        } else if ("onWindowFocusChanged".equals(name) && objArr != null && objArr.length >= 1) {
            Object obj4 = objArr[0];
            if (obj4 instanceof Boolean) {
                Iterator<WindowFocusChangedListener> it2 = this.windowFocusListeners.iterator();
                while (it2.hasNext()) {
                    it2.next().onWindowFocusChanged(((Boolean) obj4).booleanValue());
                }
            }
        }
        try {
            return method.invoke(this.real, objArr);
        } catch (InvocationTargetException e12) {
            if ("dispatchTouchEvent".equals(name) && (method.getReturnType().equals(cls) || method.getReturnType().equals(Boolean.class))) {
                return Boolean.FALSE;
            }
            throw e12.getTargetException();
        } catch (Throwable th2) {
            if (!"dispatchGenericMotionEvent".equals(name)) {
                throw th2;
            }
            if (method.getReturnType().equals(cls) || method.getReturnType().equals(Boolean.class)) {
                return Boolean.FALSE;
            }
            throw th2;
        }
    }

    public void removeEventListener(DispatchEventListener dispatchEventListener) {
        this.listeners.remove(dispatchEventListener);
    }

    public void removeFocusListenerIfAbsent(WindowFocusChangedListener windowFocusChangedListener) {
        this.windowFocusListeners.remove(windowFocusChangedListener);
    }
}
