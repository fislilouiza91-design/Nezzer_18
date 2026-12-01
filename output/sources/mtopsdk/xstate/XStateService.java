package mtopsdk.xstate;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.IBinder;
import android.os.RemoteException;
import anet.channel.session.h;
import com.facebook.m;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.xstate.aidl.IXState;
import mtopsdk.xstate.network.NetworkStateReceiver;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class XStateService extends Service {
    IXState.Stub stub = null;
    Object lock = new Object();

    public class XStateStub extends IXState.Stub {
        public XStateStub() {
        }

        @Override // mtopsdk.xstate.aidl.IXState
        public String getValue(String str) throws RemoteException {
            ConcurrentHashMap<String, String> concurrentHashMap = c.f62428a;
            if (concurrentHashMap == null || str == null) {
                return null;
            }
            return concurrentHashMap.get(str);
        }

        @Override // mtopsdk.xstate.aidl.IXState
        public void init() throws RemoteException {
            Context baseContext = XStateService.this.getBaseContext();
            if (c.f62431d) {
                return;
            }
            try {
                if (c.f62431d) {
                    return;
                }
                if (baseContext == null) {
                    TBSdkLog.d("mtopsdk.XStateDelegate", null, "[checkInit]parameter context for init(Context context) is null.");
                    return;
                }
                if (c.f62428a == null) {
                    c.f62428a = new ConcurrentHashMap<>();
                }
                c.f62430c = baseContext;
                if (c.f62429b == null) {
                    c.f62429b = new NetworkStateReceiver();
                    try {
                        IntentFilter intentFilter = new IntentFilter();
                        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                        baseContext.registerReceiver(c.f62429b, intentFilter);
                    } catch (Throwable th2) {
                        TBSdkLog.e("mtopsdk.XStateDelegate", null, "[registerReceive]registerReceive failed", th2);
                    }
                }
                c.f62431d = true;
                if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.g("mtopsdk.XStateDelegate", null, "[checkInit] init XState OK,isInit=" + c.f62431d);
                }
            } catch (Throwable th3) {
                h.e(th3, new StringBuilder("[checkInit] checkInit error --"), "mtopsdk.XStateDelegate", null);
            }
        }

        @Override // mtopsdk.xstate.aidl.IXState
        public String removeKey(String str) throws RemoteException {
            if (c.f62428a == null || str == null) {
                return null;
            }
            if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
                TBSdkLog.b("mtopsdk.XStateDelegate", null, "remove XState key=".concat(str));
            }
            return c.f62428a.remove(str);
        }

        @Override // mtopsdk.xstate.aidl.IXState
        public void setValue(String str, String str2) throws RemoteException {
            ConcurrentHashMap<String, String> concurrentHashMap = c.f62428a;
            if (concurrentHashMap == null || str == null || str2 == null) {
                if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
                    TBSdkLog.b("mtopsdk.XStateDelegate", null, m.c("[setValue]set  XStateID failed,key=", str, ",value=", str2));
                }
            } else {
                concurrentHashMap.put(str, str2);
                if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
                    TBSdkLog.b("mtopsdk.XStateDelegate", null, m.c("[setValue]set  XStateID succeed,", str, "=", str2));
                }
            }
        }

        @Override // mtopsdk.xstate.aidl.IXState
        public void unInit() throws RemoteException {
            if (c.f62431d) {
                try {
                    if (c.f62431d) {
                        ConcurrentHashMap<String, String> concurrentHashMap = c.f62428a;
                        if (concurrentHashMap != null) {
                            concurrentHashMap.clear();
                            c.f62428a = null;
                        }
                        Context context = c.f62430c;
                        if (context == null) {
                            TBSdkLog.d("mtopsdk.XStateDelegate", null, "[unInit] context in Class XState is null.");
                            return;
                        }
                        try {
                            NetworkStateReceiver networkStateReceiver = c.f62429b;
                            if (networkStateReceiver != null) {
                                context.unregisterReceiver(networkStateReceiver);
                                c.f62429b = null;
                            }
                        } catch (Throwable th2) {
                            TBSdkLog.e("mtopsdk.XStateDelegate", null, "[unRegisterReceive]unRegisterReceive failed", th2);
                        }
                        c.f62431d = false;
                        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                            TBSdkLog.g("mtopsdk.XStateDelegate", null, "[unInit] unInit XState OK,isInit=" + c.f62431d);
                        }
                    }
                } catch (Exception e12) {
                    TBSdkLog.d("mtopsdk.XStateDelegate", null, "[unInit] unInit error --" + e12.toString());
                }
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        synchronized (this.lock) {
            try {
                if (this.stub == null) {
                    XStateStub xStateStub = new XStateStub();
                    this.stub = xStateStub;
                    try {
                        xStateStub.init();
                    } catch (RemoteException e12) {
                        TBSdkLog.e("mtopsdk.XStateService", null, "[onBind]init() exception", e12);
                    } catch (Throwable th2) {
                        TBSdkLog.e("mtopsdk.XStateService", null, "[onBind]init() error", th2);
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g("mtopsdk.XStateService", null, "[onBind] XStateService  stub= " + this.stub.hashCode());
        }
        return this.stub;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        synchronized (this.lock) {
            try {
                IXState.Stub stub = this.stub;
                if (stub != null) {
                    try {
                        try {
                            stub.unInit();
                        } catch (RemoteException e12) {
                            TBSdkLog.e("mtopsdk.XStateService", null, "[onDestroy]unInit() exception", e12);
                        }
                    } catch (Throwable th2) {
                        TBSdkLog.e("mtopsdk.XStateService", null, "[onDestroy]unInit() error", th2);
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i12, int i13) {
        return 2;
    }
}
