package com.taobao.message.kit.service;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class MessageBaseAidlService<I extends IInterface, Stub extends Binder & IInterface> extends Service {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "AidlService";
    protected Binder mBinder;

    private Binder createBinder(Class<Stub> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1480957299")) {
            return (Binder) iSurgeon.surgeon$dispatch("1480957299", new Object[]{this, cls});
        }
        try {
            try {
                try {
                    return cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (NoSuchMethodException unused) {
                    if (!Env.isDebug()) {
                        return null;
                    }
                    throw new IllegalArgumentException(cls + " must be either standalone class or inner class of " + getClass() + ", and have a empty constructor.");
                }
            } catch (NoSuchMethodException unused2) {
                return cls.getDeclaredConstructor(getClass()).newInstance(this);
            }
        } catch (IllegalAccessException unused3) {
            if (!Env.isDebug()) {
                return null;
            }
            throw new IllegalArgumentException(cls + " and its empty constructor must be both public.");
        } catch (InvocationTargetException e12) {
            if (!Env.isDebug()) {
                return null;
            }
            Throwable targetException = e12.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            throw new RuntimeException(targetException);
        } catch (Exception e13) {
            if (!Env.isDebug()) {
                return null;
            }
            throw new IllegalArgumentException("Stub " + cls + " of service " + getClass() + " cannot be instantiated.", e13);
        }
    }

    @Nullable
    private static Type[] getActualTypeArguments(Class<?> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "758422749")) {
            return (Type[]) iSurgeon.surgeon$dispatch("758422749", new Object[]{cls});
        }
        while (cls != null) {
            Type genericSuperclass = cls.getGenericSuperclass();
            if (genericSuperclass instanceof ParameterizedType) {
                ParameterizedType parameterizedType = (ParameterizedType) genericSuperclass;
                if (MessageBaseAidlService.class.equals(parameterizedType.getRawType())) {
                    return parameterizedType.getActualTypeArguments();
                }
            }
            cls = cls.getSuperclass();
        }
        if (Env.isDebug()) {
            throw new IllegalArgumentException();
        }
        return null;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2147105520")) {
            return (IBinder) iSurgeon.surgeon$dispatch("2147105520", new Object[]{this, intent});
        }
        Binder binder = this.mBinder;
        if (binder != null) {
            return binder;
        }
        throw new IllegalStateException("AidlService is not initialized. Did you forget to call super.onCreate() in onCreate() method of AidlService derived class?");
    }

    @Override // android.app.Service
    public void onCreate() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1251150033")) {
            iSurgeon.surgeon$dispatch("1251150033", new Object[]{this});
            return;
        }
        super.onCreate();
        Type[] actualTypeArguments = getActualTypeArguments(getClass());
        if (actualTypeArguments == null) {
            return;
        }
        Type type = actualTypeArguments[0];
        if (!(type instanceof Class)) {
            if (Env.isDebug()) {
                throw new IllegalArgumentException(actualTypeArguments[0] + " is not an AIDL interface");
            }
            return;
        }
        Type type2 = actualTypeArguments[1];
        if (!(type2 instanceof Class)) {
            if (Env.isDebug()) {
                throw new IllegalArgumentException(actualTypeArguments[1] + " is not an AIDL Stub class");
            }
            return;
        }
        Class cls = (Class) type;
        Class<Stub> cls2 = (Class) type2;
        if (cls.isAssignableFrom(cls2)) {
            this.mBinder = createBinder(cls2);
        } else if (Env.isDebug()) {
            throw new IllegalArgumentException(cls2 + " is not paired with " + cls);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "223132771")) {
            iSurgeon.surgeon$dispatch("223132771", new Object[]{this});
        } else {
            this.mBinder = null;
            super.onDestroy();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-678557708")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-678557708", new Object[]{this, intent, Integer.valueOf(i12), Integer.valueOf(i13)})).intValue();
        }
        MessageLog.w(TAG, "Start operation is not allowed for AIDL service.");
        stopSelf(i13);
        return 2;
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1144922144")) {
            return (String) iSurgeon.surgeon$dispatch("1144922144", new Object[]{this});
        }
        if (this.mBinder == null) {
            return "AidlService[null]";
        }
        return "MessageBaseAidlService[" + this.mBinder.getInterfaceDescriptor() + "]";
    }
}
