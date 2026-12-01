package com.taobao.aranger;

import android.app.ActivityThread;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.aranger.constant.Constants;
import com.taobao.aranger.core.entity.Call;
import com.taobao.aranger.core.handler.invoc.MethodInvocationHandler;
import com.taobao.aranger.core.ipc.ChannelManager;
import com.taobao.aranger.core.wrapper.MethodWrapper;
import com.taobao.aranger.core.wrapper.ServiceWrapper;
import com.taobao.aranger.exception.IPCException;
import com.taobao.aranger.intf.IReflect;
import com.taobao.aranger.intf.ProcessStateListener;
import com.taobao.aranger.logs.IPCLog;
import com.taobao.aranger.utils.CallbackManager;
import com.taobao.aranger.utils.IPCRecycle;
import com.taobao.aranger.utils.IPCUtils;
import com.taobao.aranger.utils.ParameterTransformer;
import com.taobao.aranger.utils.ReflectUtils;
import com.taobao.aranger.utils.TimeStampGenerator;
import com.taobao.aranger.utils.TypeUtils;
import com.taobao.aranger.utils.adapter.OrangeAdapter;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ARanger {
    private static final String TAG = "ARanger";
    private static volatile Application sApplication;

    public static void addComponentAuthority(@NonNull ComponentName componentName, @NonNull String str) {
        IPCUtils.addProviderAuthority(componentName, str);
    }

    public static void connect(ComponentName componentName) throws IPCException {
        TypeUtils.validateComponentName(componentName);
        ChannelManager.getRemoteChannel(IPCUtils.queryContentAuthorityFromProvider(componentName)).connect();
    }

    @SafeVarargs
    public static <T> T create(@NonNull ComponentName componentName, @NonNull Class<T> cls, Pair<Class<?>, Object>... pairArr) throws IPCException {
        return (T) create(componentName, "", cls, pairArr);
    }

    @SafeVarargs
    private static <T> T createProxy(ComponentName componentName, String str, Class<T> cls, String str2, Pair<Class<?>, Object>... pairArr) throws IPCException {
        Uri uriQueryContentAuthorityFromProvider = IPCUtils.queryContentAuthorityFromProvider(componentName);
        boolean zEquals = sApplication.getPackageName().equals(componentName.getPackageName());
        Call remoteProviderUri = Call.obtain().setSameApp(zEquals).setServiceWrapper(ServiceWrapper.obtain().setTimeStamp(zEquals ? TimeStampGenerator.getTimeStamp() : TimeStampGenerator.getTimeStamp(IPCUtils.getCurrentProcessName())).setServiceInterfaceClass(cls).setServiceName(str).setType(str2 == null ? 0 : 1)).setMethodWrapper(MethodWrapper.obtain().setMethodName(str2).setVoid(true)).setParameterWrappers(ParameterTransformer.wrapperParameters(pairArr)).setRemoteProviderUri(uriQueryContentAuthorityFromProvider);
        ChannelManager.getRemoteChannel(uriQueryContentAuthorityFromProvider).sendCall(remoteProviderUri);
        return (T) getProxy(remoteProviderUri);
    }

    @SafeVarargs
    private static <T> T createProxyByMethodName(ComponentName componentName, String str, Class<T> cls, String str2, Pair<Class<?>, Object>... pairArr) throws IPCException {
        TypeUtils.validateComponentName(componentName);
        return (T) createProxy(componentName, TypeUtils.getValidateServiceName(str, cls), cls, str2, pairArr);
    }

    @SafeVarargs
    public static <T> T createSingleton(@NonNull ComponentName componentName, @NonNull Class<T> cls, Pair<Class<?>, Object>... pairArr) throws IPCException {
        return (T) createProxyByMethodName(componentName, "", cls, "getInstance", pairArr);
    }

    public static void debug(boolean z12) {
        IPCLog.setUseTlog(!z12);
    }

    public static Context getContext() {
        if (sApplication == null) {
            synchronized (ARanger.class) {
                if (sApplication == null) {
                    try {
                        sApplication = ActivityThread.currentApplication();
                    } catch (Exception e12) {
                        IPCLog.e(TAG, "[getContext][currentActivityThread]", e12, new Object[0]);
                    }
                    if (sApplication == null) {
                        try {
                            ActivityThread activityThreadCurrentActivityThread = ActivityThread.currentActivityThread();
                            if (activityThreadCurrentActivityThread != null) {
                                sApplication = activityThreadCurrentActivityThread.getApplication();
                            }
                        } catch (Exception e13) {
                            IPCLog.e(TAG, "[getContext][currentActivityThread]", e13, new Object[0]);
                        }
                    }
                    if (sApplication == null) {
                        try {
                            sApplication = (Application) ReflectUtils.getHideMethod(ActivityThread.class, "getApplication", new Class[0]).invoke(ReflectUtils.getHideMethod(ActivityThread.class, "currentActivityThread", new Class[0]).invoke(ActivityThread.class, new Object[0]), new Object[0]);
                        } catch (Exception e14) {
                            IPCLog.e(TAG, "[getContext][invoke]", e14, new Object[0]);
                        }
                    }
                    debug((sApplication.getApplicationInfo().flags & 2) != 0);
                }
            }
        }
        return sApplication;
    }

    private static <T> T getProxy(Call call) {
        T t7 = (T) Proxy.newProxyInstance(call.getServiceWrapper().getServiceInterfaceClass().getClassLoader(), new Class[]{call.getServiceWrapper().getServiceInterfaceClass()}, new MethodInvocationHandler(call));
        IPCRecycle.getInstance().register(call.getRemoteProviderUri(), call.getServiceWrapper().getTimeStamp(), t7);
        return t7;
    }

    public static void init(@NonNull Application application) {
        IPCLog.e(TAG, "aranger init", new Object[0]);
        if (sApplication != null) {
            orangeSwitch();
            return;
        }
        sApplication = application;
        debug((sApplication.getApplicationInfo().flags & 2) != 0);
        orangeSwitch();
    }

    public static boolean isConnect(ComponentName componentName) {
        try {
            TypeUtils.validateComponentName(componentName);
            return IPCUtils.isProcessAlive(componentName);
        } catch (IPCException unused) {
            return false;
        }
    }

    private static void orangeSwitch() {
        if (OrangeAdapter.normalChangesEnabled()) {
            if (IPCUtils.getMainAndChannelAvailableByCalc(sApplication, 3)) {
                OrangeAdapter.syncConfigFromOriSP();
            }
        } else if (IPCUtils.isMainProcessAlive(sApplication) ^ IPCUtils.isChannelProcessAlive(sApplication)) {
            OrangeAdapter.syncConfigFromOriSP();
        }
    }

    public static void registerLocalProcessStateListener(@NonNull ProcessStateListener processStateListener) {
        CallbackManager.getInstance().registerLocalProcessStateListener(processStateListener);
    }

    public static void registerProcessStateListener(@NonNull ProcessStateListener processStateListener) {
        CallbackManager.getInstance().registerProcessStateListener(processStateListener);
    }

    public static void removeComponentAuthority(@NonNull ComponentName componentName) {
        IPCUtils.removeProviderAuthority(componentName);
    }

    public static void setMaxThread(@Nullable IReflect iReflect, int i12) {
        try {
            Class<?> cls = Class.forName(Constants.BINDER_INTERNAL_CLASS);
            Class<?> cls2 = Integer.TYPE;
            Method hideMethod = iReflect == null ? ReflectUtils.getHideMethod(cls, Constants.SET_MAX_THREADS_METHOD_NAME, cls2) : iReflect.getHideMethod(cls, Constants.SET_MAX_THREADS_METHOD_NAME, cls2);
            if (hideMethod != null) {
                hideMethod.setAccessible(true);
                hideMethod.invoke(null, Integer.valueOf(i12));
            }
        } catch (Exception e12) {
            IPCLog.e(TAG, "[setMaxThread]", e12, new Object[0]);
        }
    }

    public static void unRegisterLocalProcessStateListener(@NonNull ProcessStateListener processStateListener) {
        CallbackManager.getInstance().unRegisterLocalProcessStateListener(processStateListener);
    }

    public static void unRegisterProcessStateListener(@NonNull ProcessStateListener processStateListener) {
        CallbackManager.getInstance().unRegisterProcessStateListener(processStateListener);
    }

    @SafeVarargs
    public static <T> T create(@NonNull ComponentName componentName, @NonNull String str, @NonNull Class<T> cls, Pair<Class<?>, Object>... pairArr) throws IPCException {
        TypeUtils.validateComponentName(componentName);
        return (T) createProxy(componentName, TypeUtils.getValidateServiceName(str, cls), cls, null, pairArr);
    }

    @SafeVarargs
    public static <T> T createSingleton(@NonNull ComponentName componentName, @NonNull String str, @NonNull Class<T> cls, Pair<Class<?>, Object>... pairArr) throws IPCException {
        return (T) createProxyByMethodName(componentName, str, cls, "getInstance", pairArr);
    }

    @SafeVarargs
    public static <T> T createSingleton(@NonNull ComponentName componentName, @NonNull Class<T> cls, @NonNull String str, Pair<Class<?>, Object>... pairArr) throws IPCException {
        return (T) createProxyByMethodName(componentName, "", cls, str, pairArr);
    }

    @SafeVarargs
    public static <T> T createSingleton(@NonNull ComponentName componentName, @NonNull String str, @NonNull Class<T> cls, @NonNull String str2, Pair<Class<?>, Object>... pairArr) throws IPCException {
        return (T) createProxyByMethodName(componentName, str, cls, str2, pairArr);
    }
}
