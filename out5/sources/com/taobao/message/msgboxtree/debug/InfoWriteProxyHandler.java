package com.taobao.message.msgboxtree.debug;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.event.EventListener;
import com.taobao.message.common.inter.service.listener.GetResultCacheListener;
import com.taobao.message.common.inter.service.listener.GetResultListener;
import com.taobao.message.kit.util.MessageLog;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class InfoWriteProxyHandler implements InvocationHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    Object obj;

    public static class EventWrapper implements EventListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private EventListener eventListener;
        private String method;
        private String tag;

        public EventWrapper(String str, String str2, EventListener eventListener) {
            this.tag = str;
            this.method = str2;
            this.eventListener = eventListener;
        }

        public boolean equals(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-435160498")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-435160498", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                EventListener eventListener = this.eventListener;
                EventListener eventListener2 = ((EventWrapper) obj).eventListener;
                if (eventListener != null) {
                    return eventListener.equals(eventListener2);
                }
                if (eventListener2 == null) {
                    return true;
                }
            }
            return false;
        }

        public void onEvent(Event<?> event) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1841558448")) {
                iSurgeon.surgeon$dispatch("-1841558448", new Object[]{this, event});
            } else {
                MessageLog.d(this.tag, new Object[]{Thread.currentThread().getName(), " [callback] method: ", this.method, ", callbackMethod: onEvent, event: ", event == null ? "" : JSON.toJSONString(event)});
                this.eventListener.onEvent(event);
            }
        }
    }

    public static class GetResultCacheListenerWrapper implements GetResultCacheListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private GetResultCacheListener listener;
        private String method;
        private String tag;

        public GetResultCacheListenerWrapper(String str, String str2, GetResultCacheListener getResultCacheListener) {
            this.tag = str;
            this.method = str2;
            this.listener = getResultCacheListener;
        }

        public void onCache(Object obj, Object obj2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "184409677")) {
                iSurgeon.surgeon$dispatch("184409677", new Object[]{this, obj, obj2});
            } else {
                MessageLog.d(this.tag, new Object[]{Thread.currentThread().getName(), " [callback] method: ", this.method, ", callbackMethod: onCache, result: ", obj == null ? "" : JSON.toJSONString(obj)});
                this.listener.onCache(obj, obj2);
            }
        }

        public void onError(String str, String str2, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-233233793")) {
                iSurgeon.surgeon$dispatch("-233233793", new Object[]{this, str, str2, obj});
            } else {
                MessageLog.d(this.tag, new Object[]{Thread.currentThread().getName(), " [callback] method: ", this.method, ", callbackMethod: onChildError, errorCode: ", str, ", errorMsg: ", str2, ", result: ", obj == null ? "" : JSON.toJSONString(obj)});
                this.listener.onError(str, str2, obj);
            }
        }

        public void onSuccess(Object obj, Object obj2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-305553876")) {
                iSurgeon.surgeon$dispatch("-305553876", new Object[]{this, obj, obj2});
            } else {
                MessageLog.d(this.tag, new Object[]{Thread.currentThread().getName(), " [callback] method: ", this.method, ", callbackMethod: onSuccess, result: ", obj == null ? "" : JSON.toJSONString(obj)});
                this.listener.onSuccess(obj, obj2);
            }
        }
    }

    public static class GetResultListenerWrapper implements GetResultListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private GetResultListener listener;
        private String method;
        private String tag;

        public GetResultListenerWrapper(String str, String str2, GetResultListener getResultListener) {
            this.tag = str;
            this.method = str2;
            this.listener = getResultListener;
        }

        public void onError(String str, String str2, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1434657769")) {
                iSurgeon.surgeon$dispatch("-1434657769", new Object[]{this, str, str2, obj});
            } else {
                MessageLog.d(this.tag, new Object[]{Thread.currentThread().getName(), " [callback] method: ", this.method, ", callbackMethod: onChildError, errorCode: ", str, ", errorMsg: ", str2, ", result: ", obj == null ? "" : JSON.toJSONString(obj)});
                this.listener.onError(str, str2, obj);
            }
        }

        public void onSuccess(Object obj, Object obj2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "943949764")) {
                iSurgeon.surgeon$dispatch("943949764", new Object[]{this, obj, obj2});
            } else {
                MessageLog.d(this.tag, new Object[]{Thread.currentThread().getName(), " [callback] method: ", this.method, ", callbackMethod: onSuccess, result: ", obj == null ? "" : JSON.toJSONString(obj)});
                this.listener.onSuccess(obj, obj2);
            }
        }
    }

    public InfoWriteProxyHandler(Object obj) {
        this.obj = obj;
    }

    public static <T> T createProxy(T t) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1060753180") ? (T) iSurgeon.surgeon$dispatch("1060753180", new Object[]{t}) : (T) Proxy.newProxyInstance(InfoWriteProxyHandler.class.getClassLoader(), t.getClass().getInterfaces(), new InfoWriteProxyHandler(t));
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1330956885")) {
            return iSurgeon.surgeon$dispatch("-1330956885", new Object[]{this, obj, method, objArr});
        }
        String simpleName = this.obj.getClass().getSimpleName();
        String name = method.getName();
        MessageLog.d(simpleName, new Object[]{Thread.currentThread().getName(), " [call] method: ", name, ", param: ", objArr == null ? "/N" : Arrays.toString(objArr)});
        if (objArr != null) {
            for (int i = 0; i < objArr.length; i++) {
                Object obj2 = objArr[i];
                if (obj2 instanceof EventListener) {
                    objArr[i] = new EventWrapper(simpleName, name, (EventListener) obj2);
                } else if (obj2 instanceof GetResultCacheListener) {
                    objArr[i] = new GetResultCacheListenerWrapper(simpleName, name, (GetResultCacheListener) obj2);
                } else if (obj2 instanceof GetResultListener) {
                    objArr[i] = new GetResultListenerWrapper(simpleName, name, (GetResultListener) obj2);
                }
            }
        }
        Object objInvoke = method.invoke(this.obj, objArr);
        MessageLog.d(simpleName, new Object[]{Thread.currentThread().getName(), " [return] method: ", name, ", param: ", objArr == null ? "/N" : Arrays.toString(objArr), ", returnValue: ", objInvoke != null ? objInvoke : "/N"});
        return objInvoke;
    }
}
