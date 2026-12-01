package com.taobao.tao.remotebusiness.login;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.alibaba.fastjson.JSON;
import com.taobao.process.interaction.utils.MonitorContants;
import com.taobao.tao.remotebusiness.InteractOption;
import fx1.a;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.common.util.c;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.intf.Mtop;
import zx1.b;
import zx1.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class AbsRemoteLogin implements IRemoteLogin {
    private static final String MTOP_API_REFERENCE = "apiReferer";
    private static final String STATS_MODULE_MTOPRB = "mtoprb";
    private static final String STATS_MONITOR_POINT_SESSION_INVALID = "SessionInvalid";
    private static final String TAG = "mtopsdk.AbsRemoteLogin";
    static Context mContext;
    private Method checkSessionValidMethod;
    private Method getNickMethod;
    private Method getSidMethod;
    private Method getUserIdMethod;
    private Method isLoginingMethod;
    private Class<?> loginBroadcastHelperCls;
    private Class<?> loginCls;
    private Method loginMethod;
    private Class<?> loginStatusCls;
    private Mtop mtopInstance;
    private Method registerReceiverMethod;
    private static ThreadLocal<SessionInvalidEvent> threadLocal = new ThreadLocal<>();
    private static volatile AtomicBoolean isRegistered = new AtomicBoolean(false);
    private LoginContext loginContext = new LoginContext();
    protected BroadcastReceiver receiver = null;

    public AbsRemoteLogin(Context context, Mtop mtop) throws NoSuchMethodException, ClassNotFoundException {
        try {
            this.loginCls = Class.forName("com.taobao.login4android.api.Login");
        } catch (ClassNotFoundException unused) {
            this.loginCls = Class.forName("com.taobao.login4android.Login");
        }
        this.loginMethod = this.loginCls.getDeclaredMethod(InteractOption.LOGIN, Boolean.TYPE, Bundle.class);
        this.checkSessionValidMethod = this.loginCls.getDeclaredMethod("checkSessionValid", new Class[0]);
        this.getSidMethod = this.loginCls.getDeclaredMethod("getSid", new Class[0]);
        this.getUserIdMethod = this.loginCls.getDeclaredMethod("getUserId", new Class[0]);
        this.getNickMethod = this.loginCls.getDeclaredMethod("getNick", new Class[0]);
        Class<?> cls = Class.forName("com.taobao.login4android.constants.LoginStatus");
        this.loginStatusCls = cls;
        this.isLoginingMethod = cls.getDeclaredMethod("isLogining", new Class[0]);
        Class<?> cls2 = Class.forName("com.taobao.login4android.broadcast.LoginBroadcastHelper");
        this.loginBroadcastHelperCls = cls2;
        this.registerReceiverMethod = cls2.getMethod("registerLoginReceiver", Context.class, BroadcastReceiver.class);
        if (mtop != null && this.mtopInstance == null) {
            this.mtopInstance = mtop;
        }
        if (context != null && mContext == null) {
            mContext = context;
        }
        registerReceiver();
        TBSdkLog.d(TAG, null, "register login event receiver");
    }

    private <T> T invokeMethod(Method method, Object... objArr) {
        if (method != null) {
            try {
                return (T) method.invoke(this.loginCls, objArr);
            } catch (Exception e) {
                TBSdkLog.e(TAG, null, "[invokeMethod]invokeMethod error,method:" + method + ",args:" + objArr, e);
            }
        }
        return null;
    }

    private void registerReceiver() {
        if (this.receiver == null) {
            if (mContext == null) {
                TBSdkLog.d(TAG, null, "[registerReceiver]Context is null, register receiver fail.");
                return;
            }
            synchronized (DefaultLoginImpl.class) {
                try {
                    if (this.receiver == null) {
                        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.taobao.tao.remotebusiness.login.AbsRemoteLogin.1
                            @Override // android.content.BroadcastReceiver
                            public void onReceive(Context context, Intent intent) {
                                if (intent == null) {
                                    return;
                                }
                                String action = intent.getAction();
                                if (TBSdkLog.h(TBSdkLog.LogEnable.ErrorEnable)) {
                                    TBSdkLog.d(AbsRemoteLogin.TAG, null, "[onReceive]Login Broadcast Received. action=" + action);
                                }
                                action.getClass();
                                switch (action) {
                                    case "NOTIFY_LOGIN_CANCEL":
                                        LoginHandler.instance(AbsRemoteLogin.this.mtopInstance == null ? Mtop.instance(null) : AbsRemoteLogin.this.mtopInstance, null).onLoginCancel();
                                        break;
                                    case "NOTIFY_LOGIN_FAILED":
                                        LoginHandler.instance(AbsRemoteLogin.this.mtopInstance == null ? Mtop.instance(null) : AbsRemoteLogin.this.mtopInstance, null).onLoginFail();
                                        break;
                                    case "NOTIFY_LOGIN_SUCCESS":
                                        LoginHandler.instance(AbsRemoteLogin.this.mtopInstance == null ? Mtop.instance(null) : AbsRemoteLogin.this.mtopInstance, null).onLoginSuccess();
                                        break;
                                }
                            }
                        };
                        this.receiver = broadcastReceiver;
                        invokeMethod(this.registerReceiverMethod, mContext, broadcastReceiver);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.taobao.tao.remotebusiness.login.IRemoteLogin
    public LoginContext getLoginContext() {
        this.loginContext.sid = (String) invokeMethod(this.getSidMethod, new Object[0]);
        this.loginContext.userId = (String) invokeMethod(this.getUserIdMethod, new Object[0]);
        this.loginContext.nickname = (String) invokeMethod(this.getNickMethod, new Object[0]);
        return this.loginContext;
    }

    @Override // com.taobao.tao.remotebusiness.login.IRemoteLogin
    public boolean isLogining() {
        Boolean bool = (Boolean) invokeMethod(this.isLoginingMethod, new Object[0]);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // com.taobao.tao.remotebusiness.login.IRemoteLogin
    public boolean isSessionValid() {
        Boolean bool = (Boolean) invokeMethod(this.checkSessionValidMethod, new Object[0]);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // com.taobao.tao.remotebusiness.login.IRemoteLogin
    public void login(onLoginListener onloginlistener, boolean z) {
        Bundle bundle;
        TBSdkLog.LogEnable logEnable = TBSdkLog.LogEnable.ErrorEnable;
        Object obj = null;
        if (TBSdkLog.h(logEnable)) {
            TBSdkLog.d(TAG, null, "[login]call login,showLoginUI:" + z + " , listener:" + onloginlistener);
        }
        final SessionInvalidEvent sessionInvalidEvent = threadLocal.get();
        if (sessionInvalidEvent != null) {
            try {
                try {
                    bundle = new Bundle();
                    try {
                        String jSONString = sessionInvalidEvent.toJSONString();
                        if (TBSdkLog.h(logEnable)) {
                            TBSdkLog.d(TAG, null, "[login]apiRefer=" + jSONString);
                        }
                        bundle.putString(MTOP_API_REFERENCE, jSONString);
                        final e eVar = Mtop.instance(mContext).d.r;
                        if (eVar == null) {
                            threadLocal.remove();
                            return;
                        }
                        mtopsdk.mtop.util.e.h(new Runnable() { // from class: com.taobao.tao.remotebusiness.login.AbsRemoteLogin.2
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    if (AbsRemoteLogin.isRegistered.compareAndSet(false, true)) {
                                        HashSet hashSet = new HashSet();
                                        hashSet.add("long_nick");
                                        hashSet.add(MonitorContants.MonitorConstantsCallName);
                                        hashSet.add("apiV");
                                        hashSet.add("msgCode");
                                        hashSet.add("S_STATUS");
                                        hashSet.add("processName");
                                        hashSet.add("appBackGround");
                                        b bVar = eVar;
                                        if (bVar != null) {
                                            ((e) bVar).b(AbsRemoteLogin.STATS_MODULE_MTOPRB, AbsRemoteLogin.STATS_MONITOR_POINT_SESSION_INVALID, hashSet, null);
                                        }
                                        if (TBSdkLog.h(TBSdkLog.LogEnable.ErrorEnable)) {
                                            TBSdkLog.d(AbsRemoteLogin.TAG, null, "onRegister called. module=mtoprb,monitorPoint=SessionInvalid");
                                        }
                                    }
                                    HashMap map = new HashMap();
                                    map.put("long_nick", sessionInvalidEvent.long_nick);
                                    map.put(MonitorContants.MonitorConstantsCallName, sessionInvalidEvent.apiName);
                                    map.put("apiV", sessionInvalidEvent.v);
                                    map.put("msgCode", sessionInvalidEvent.msgCode);
                                    map.put("S_STATUS", sessionInvalidEvent.S_STATUS);
                                    map.put("processName", sessionInvalidEvent.processName);
                                    map.put("appBackGround", sessionInvalidEvent.appBackGround ? "1" : "0");
                                    b bVar2 = eVar;
                                    if (bVar2 != null) {
                                        ((e) bVar2).a(AbsRemoteLogin.STATS_MODULE_MTOPRB, AbsRemoteLogin.STATS_MONITOR_POINT_SESSION_INVALID, map, null);
                                    }
                                } catch (Exception e) {
                                    TBSdkLog.e(AbsRemoteLogin.TAG, null, "upload  SessionInvalid Stats error.", e);
                                }
                            }
                        });
                    } catch (Exception e) {
                        e = e;
                        TBSdkLog.e(TAG, null, "[login]  login extra bundle error.", e);
                    }
                } catch (Exception e2) {
                    e = e2;
                    bundle = null;
                }
                threadLocal.remove();
                obj = bundle;
            } catch (Throwable th) {
                threadLocal.remove();
                throw th;
            }
        }
        registerReceiver();
        invokeMethod(this.loginMethod, Boolean.valueOf(z), obj);
    }

    public void setSessionInvalid(Object obj) {
        if (obj instanceof MtopResponse) {
            threadLocal.set(new SessionInvalidEvent((MtopResponse) obj, (String) invokeMethod(this.getNickMethod, new Object[0])));
        } else if (obj instanceof MtopRequest) {
            threadLocal.set(new SessionInvalidEvent((MtopRequest) obj));
        }
    }

    public static class SessionInvalidEvent {
        private static final String HEADER_KEY = "S";
        public String S_STATUS;
        public String apiName;
        public boolean appBackGround;
        public String eventName;
        public String long_nick;
        public String msgCode;
        public String processName;
        public String v;

        public SessionInvalidEvent(MtopResponse mtopResponse, String str) {
            this.eventName = "SESSION_INVALID";
            this.long_nick = str;
            this.apiName = mtopResponse.getApi();
            this.v = mtopResponse.getV();
            this.msgCode = mtopResponse.getRetCode();
            this.S_STATUS = a.a(HEADER_KEY, mtopResponse.getHeaderFields());
            this.processName = c.c(AbsRemoteLogin.mContext);
            this.appBackGround = mtopsdk.xstate.b.d();
        }

        public String toJSONString() {
            return JSON.toJSONString(this);
        }

        public SessionInvalidEvent(MtopRequest mtopRequest) {
            this.apiName = mtopRequest.getApiName();
            this.v = mtopRequest.getVersion();
            this.processName = c.c(AbsRemoteLogin.mContext);
            this.appBackGround = mtopsdk.xstate.b.d();
        }
    }
}
