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
        void onComplete(T t7);

        void onFail(Throwable th2);
    }

    public static class InvokeResult<T> {
        private boolean isPending;
        private T result;

        private InvokeResult(boolean z12, T t7) {
            this.isPending = z12;
            this.result = t7;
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
        } catch (Throwable th2) {
            Objects.toString(this.targetExtensions.get(0));
            Objects.toString(method);
            if (this.isOwner.get() && (invokeCallback = this.invokeCallback) != null) {
                invokeCallback.onFail(th2);
            }
            throw th2;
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
            } catch (InvocationTargetException e12) {
                throw new InvokeException(e12.getCause());
            } catch (Throwable th2) {
                throw new InvokeException(th2);
            }
        }
        if (this.isOwner.compareAndSet(true, false)) {
            this.nextInvoker.isOwner.set(true);
        }
        try {
            ExtensionInvoker extensionInvoker = this.nextInvoker;
            extensionInvoker.targetExtensions = list;
            return extensionInvoker.invoke(obj, method, objArr);
        } catch (InvokeException e13) {
            throw e13;
        } catch (Throwable th3) {
            throw new InvokeException(th3);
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
