package com.taobao.process.interaction.extension.invoke;

import com.taobao.process.interaction.extension.Extension;
import com.taobao.process.interaction.utils.ReflectUtils;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class ExtensionInvoker implements InvocationHandler {
    private static final String TAG = ":ExtensionInvoker";
    protected final InvokeCallback invokeCallback;
    private AtomicBoolean isOwner;
    protected final ExtensionInvoker nextInvoker;
    protected List<Extension> targetExtensions;

    public interface InvokeCallback<T> {
        void onComplete(T t);

        void onFail(Throwable th);
    }

    public static class InvokeResult<T> {
        private boolean isPending;
        private T result;

        private InvokeResult(boolean z, T t) {
            this.isPending = z;
            this.result = t;
        }

        public static InvokeResult decide(Object obj) {
            return new InvokeResult(false, obj);
        }

        public static InvokeResult pending() {
            return new InvokeResult(true, null);
        }

        public static InvokeResult proceed() {
            return null;
        }
    }

    public ExtensionInvoker(ExtensionInvoker extensionInvoker) {
        this.isOwner = new AtomicBoolean(false);
        this.nextInvoker = extensionInvoker;
        if (extensionInvoker != null) {
            this.invokeCallback = extensionInvoker.invokeCallback;
        } else {
            this.invokeCallback = null;
        }
    }

    public void attacheTargetExtensions(List<Extension> list) {
        this.targetExtensions = new ArrayList(list);
        this.isOwner.set(true);
    }

    public final boolean hasNext() {
        return this.nextInvoker != null;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        InvokeCallback invokeCallback;
        InvokeCallback invokeCallback2;
        try {
            InvokeResult invokeResultOnInvoke = onInvoke(obj, method, objArr);
            if (invokeResultOnInvoke == null) {
                return proceed(this.targetExtensions, obj, method, objArr);
            }
            if (invokeResultOnInvoke.isPending) {
                if (invokeResultOnInvoke.result == null) {
                    invokeResultOnInvoke.result = ReflectUtils.getDefaultValue(method.getReturnType());
                }
                return invokeResultOnInvoke.result;
            }
            if (this.isOwner.get() && (invokeCallback2 = this.invokeCallback) != null) {
                invokeCallback2.onComplete(invokeResultOnInvoke.result);
            }
            return invokeResultOnInvoke.result;
        } catch (Throwable th) {
            Objects.toString(this.targetExtensions.get(0));
            Objects.toString(method);
            if (this.isOwner.get() && (invokeCallback = this.invokeCallback) != null) {
                invokeCallback.onFail(th);
            }
            throw th;
        }
    }

    public abstract InvokeResult onInvoke(Object obj, Method method, Object[] objArr) throws Throwable;

    public final Object proceed(List<Extension> list, Object obj, Method method, Object[] objArr) throws InvokeException {
        if (!hasNext()) {
            if (list.size() != 1) {
                throw new IllegalStateException("only single extension is accepted in last invoker");
            }
            try {
                return method.invoke(list.get(0), objArr);
            } catch (InvocationTargetException e) {
                throw new InvokeException(e.getCause());
            } catch (Throwable th) {
                throw new InvokeException(th);
            }
        }
        if (this.isOwner.compareAndSet(true, false)) {
            this.nextInvoker.isOwner.set(true);
        }
        try {
            ExtensionInvoker extensionInvoker = this.nextInvoker;
            extensionInvoker.targetExtensions = list;
            return extensionInvoker.invoke(obj, method, objArr);
        } catch (InvokeException e2) {
            throw e2;
        } catch (Throwable th2) {
            throw new InvokeException(th2);
        }
    }

    public final Object proceedSafe(List<Extension> list, Object obj, Method method, Object[] objArr) {
        try {
            return proceed(list, obj, method, objArr);
        } catch (Throwable unused) {
            return ReflectUtils.getDefaultValue(method.getReturnType());
        }
    }

    public void attacheTargetExtensions(Extension extension) {
        ArrayList arrayList = new ArrayList();
        this.targetExtensions = arrayList;
        arrayList.add(extension);
        this.isOwner.set(true);
    }

    public ExtensionInvoker(InvokeCallback invokeCallback) {
        this.isOwner = new AtomicBoolean(false);
        this.invokeCallback = invokeCallback;
        this.nextInvoker = null;
    }
}
