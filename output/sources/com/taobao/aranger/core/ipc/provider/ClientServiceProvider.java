package com.taobao.aranger.core.ipc.provider;

import android.os.Binder;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.taobao.aranger.annotation.method.UIThread;
import com.taobao.aranger.constant.Constants;
import com.taobao.aranger.core.entity.Callback;
import com.taobao.aranger.core.entity.Reply;
import com.taobao.aranger.core.wrapper.ParameterWrapper;
import com.taobao.aranger.exception.IPCException;
import com.taobao.aranger.intf.IClientService;
import com.taobao.aranger.logs.IPCLog;
import com.taobao.aranger.utils.CallbackManager;
import com.taobao.aranger.utils.IPCThreadCaller;
import com.taobao.aranger.utils.ParameterTransformer;
import com.taobao.aranger.utils.TypeCenter;
import com.taobao.aranger.utils.TypeUtils;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ClientServiceProvider extends Binder implements IClientService {
    private static final String TAG = "ClientServiceProvider";
    private static volatile ClientServiceProvider sInstance;

    public static class CallbackRunnable implements Runnable {
        private final Object mCallback;
        private CountDownLatch mCountDownLatch;
        private Exception mException;
        private final Method mMethod;
        private final Object[] mParameters;
        private Object mResult;

        public CallbackRunnable(Method method, Object obj, Object[] objArr) {
            this.mMethod = method;
            this.mCallback = obj;
            this.mParameters = objArr;
        }

        public Exception getException() {
            return this.mException;
        }

        public Object getResult() {
            return this.mResult;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.mResult = this.mMethod.invoke(this.mCallback, this.mParameters);
            } catch (Exception e12) {
                IPCLog.e(ClientServiceProvider.TAG, "[CallbackRunnable][run]", e12, new Object[0]);
                this.mException = e12;
            } finally {
                CountDownLatch countDownLatch = this.mCountDownLatch;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                }
            }
        }

        public void setCountDownLatch(CountDownLatch countDownLatch) {
            this.mCountDownLatch = countDownLatch;
        }
    }

    private ClientServiceProvider() {
        attachInterface(this, Constants.CLIENT_SERVICE_DESCRIPTOR);
    }

    public static ClientServiceProvider getClientService() {
        if (sInstance == null) {
            synchronized (ClientServiceProvider.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new ClientServiceProvider();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return sInstance;
    }

    @Override // android.os.IInterface
    @Keep
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    @Keep
    public boolean onTransact(int i12, @NonNull Parcel parcel, Parcel parcel2, int i13) {
        if (i12 != 3) {
            if (i12 == 4) {
                final ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                IPCThreadCaller.post(false, false, new Runnable() { // from class: com.taobao.aranger.core.ipc.provider.ClientServiceProvider.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            List<String> list = arrayListCreateStringArrayList;
                            if (list != null) {
                                ClientServiceProvider.this.recycle(list);
                            }
                        } catch (Exception e12) {
                            IPCLog.e(ClientServiceProvider.TAG, "[onTransact][recycle]", e12, new Object[0]);
                        }
                    }
                });
            }
            return true;
        }
        final Callback callbackCreateFromParcel = Callback.CREATOR.createFromParcel(parcel);
        if (i13 == 17 || i13 == 1) {
            IPCThreadCaller.post(false, false, new Runnable() { // from class: com.taobao.aranger.core.ipc.provider.ClientServiceProvider.1
                @Override // java.lang.Runnable
                public void run() {
                    ClientServiceProvider.this.sendCallback(callbackCreateFromParcel);
                }
            });
        } else {
            try {
                Reply replySendCallback = sendCallback(callbackCreateFromParcel);
                if (!callbackCreateFromParcel.getMethodWrapper().isVoid() || replySendCallback.isError() || replySendCallback.getFlowParameterWrappers() != null) {
                    replySendCallback.writeToParcel(parcel2, 0);
                }
            } catch (Exception e12) {
                Reply.obtain().setErrorCode(8).setErrorMessage(e12.getMessage()).writeToParcel(parcel2, i13);
            }
        }
        return true;
    }

    @Override // com.taobao.aranger.intf.IService
    public void recycle(List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            CallbackManager.getInstance().removeCallback(it.next());
        }
    }

    @Override // com.taobao.aranger.intf.IClientService
    public Reply sendCallback(Callback callback) {
        Exception e12;
        Object result;
        Object callback2 = CallbackManager.getInstance().getCallback(callback.getTimeStamp());
        if (callback2 == null) {
            return Reply.obtain().setErrorCode(6).setErrorMessage("can't find callback in current process");
        }
        try {
            ArrayList arrayList = new ArrayList();
            Method method = TypeCenter.getInstance().getMethod(callback2.getClass(), callback.getMethodWrapper(), callback.getParameterWrappers());
            Object[] objArrUnWrapperParameters = ParameterTransformer.unWrapperParameters(callback.getParameterWrappers(), arrayList);
            boolean zArrayContainsAnnotation = false;
            for (Class<?> cls : callback2.getClass().getInterfaces()) {
                if (TypeUtils.arrayContainsAnnotation(cls.getAnnotations(), com.taobao.aranger.annotation.type.Callback.class)) {
                    zArrayContainsAnnotation = TypeUtils.arrayContainsAnnotation(TypeCenter.getInstance().getMethod(cls, callback.getMethodWrapper(), callback.getParameterWrappers()).getAnnotations(), UIThread.class);
                }
            }
            boolean z12 = Looper.getMainLooper() == Looper.myLooper();
            Reply replyObtain = Reply.obtain();
            boolean z13 = z12 ^ zArrayContainsAnnotation;
            ParameterWrapper[] parameterWrapperArr = null;
            if (z13) {
                try {
                    CallbackRunnable callbackRunnable = new CallbackRunnable(method, callback2, objArrUnWrapperParameters);
                    if (TypeUtils.isVoid(method.getReturnType()) && arrayList.isEmpty()) {
                        IPCThreadCaller.post(!z12, false, callbackRunnable);
                        return replyObtain.setResult(null);
                    }
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    callbackRunnable.setCountDownLatch(countDownLatch);
                    IPCThreadCaller.post(!z12, false, callbackRunnable);
                    countDownLatch.await(z12 ? 1000L : 10000L, TimeUnit.MILLISECONDS);
                    e12 = callbackRunnable.getException();
                    result = callbackRunnable.getResult();
                } catch (Exception e13) {
                    return replyObtain.setErrorCode(7).setErrorMessage("callback invoke error: " + e13.getMessage());
                }
            } else {
                try {
                    result = method.invoke(callback2, objArrUnWrapperParameters);
                    e12 = null;
                } catch (Exception e14) {
                    e12 = e14;
                    result = null;
                }
            }
            if (e12 != null) {
                throw new IPCException(4, e12);
            }
            if (!arrayList.isEmpty()) {
                parameterWrapperArr = new ParameterWrapper[arrayList.size()];
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Integer) it.next()).intValue();
                    parameterWrapperArr[iIntValue] = ParameterWrapper.obtain().setData(objArrUnWrapperParameters[((Integer) arrayList.get(iIntValue)).intValue()]);
                }
            }
            return replyObtain.setFlowParameterWrappers(parameterWrapperArr).setResult(result);
        } catch (IPCException e15) {
            IPCLog.e(TAG, "[sendCallback]", e15, new Object[0]);
            return Reply.obtain().setErrorCode(e15.getErrorCode()).setErrorMessage(e15.getMessage());
        }
    }
}
