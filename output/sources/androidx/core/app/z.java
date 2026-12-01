package androidx.core.app;

import android.app.AppOpsManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.support.v4.app.INotificationSideChannel;
import android.util.Log;
import androidx.annotation.DoNotInline;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.taobao.analysis.v3.Constants;
import com.taobao.message.kit.util.AppOpsUtil;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @GuardedBy("sEnabledNotificationListenersLock")
    public static String f2301d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @GuardedBy("sLock")
    public static d f2304g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final NotificationManager f2306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f2300c = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @GuardedBy("sEnabledNotificationListenersLock")
    public static HashSet f2302e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f2303f = new Object();

    @RequiresApi(24)
    public static class a {
        @DoNotInline
        public static boolean a(NotificationManager notificationManager) {
            return notificationManager.areNotificationsEnabled();
        }

        @DoNotInline
        public static int b(NotificationManager notificationManager) {
            return notificationManager.getImportance();
        }
    }

    public static class b implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f2307a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f2308b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Notification f2309c;

        public b(String str, int i12, Notification notification) {
            this.f2307a = str;
            this.f2308b = i12;
            this.f2309c = notification;
        }

        @Override // androidx.core.app.z.e
        public final void a(INotificationSideChannel iNotificationSideChannel) throws RemoteException {
            iNotificationSideChannel.notify(this.f2307a, this.f2308b, null, this.f2309c);
        }

        @NonNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("NotifyTask[packageName:");
            sb2.append(this.f2307a);
            sb2.append(", id:");
            return com.alibaba.fastjson.serializer.b.c(this.f2308b, ", tag:null]", sb2);
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ComponentName f2310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final IBinder f2311b;

        public c(ComponentName componentName, IBinder iBinder) {
            this.f2310a = componentName;
            this.f2311b = iBinder;
        }
    }

    public static class d implements Handler.Callback, ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f2312a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final HashMap f2314c = new HashMap();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public HashSet f2315d = new HashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Handler f2313b = new Handler(a0.b("NotificationManagerCompat").getLooper(), this);

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final ComponentName f2316a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public INotificationSideChannel f2318c;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public boolean f2317b = false;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final ArrayDeque<e> f2319d = new ArrayDeque<>();

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f2320e = 0;

            public a(ComponentName componentName) {
                this.f2316a = componentName;
            }
        }

        public d(Context context) {
            this.f2312a = context;
        }

        public final void a(a aVar) {
            boolean z12;
            ArrayDeque<e> arrayDeque;
            boolean zIsLoggable = Log.isLoggable("NotifManCompat", 3);
            ComponentName componentName = aVar.f2316a;
            if (zIsLoggable) {
                Objects.toString(componentName);
                aVar.f2319d.size();
            }
            if (aVar.f2319d.isEmpty()) {
                return;
            }
            if (aVar.f2317b) {
                z12 = true;
            } else {
                Intent component = new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(componentName);
                Context context = this.f2312a;
                boolean zBindService = context.bindService(component, this, 33);
                aVar.f2317b = zBindService;
                if (zBindService) {
                    aVar.f2320e = 0;
                } else {
                    Objects.toString(componentName);
                    context.unbindService(this);
                }
                z12 = aVar.f2317b;
            }
            if (!z12 || aVar.f2318c == null) {
                b(aVar);
                return;
            }
            while (true) {
                arrayDeque = aVar.f2319d;
                e eVarPeek = arrayDeque.peek();
                if (eVarPeek == null) {
                    break;
                }
                try {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        eVarPeek.toString();
                    }
                    eVarPeek.a(aVar.f2318c);
                    arrayDeque.remove();
                } catch (DeadObjectException unused) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Objects.toString(componentName);
                    }
                } catch (RemoteException unused2) {
                    Objects.toString(componentName);
                }
            }
            if (arrayDeque.isEmpty()) {
                return;
            }
            b(aVar);
        }

        public final void b(a aVar) {
            Handler handler = this.f2313b;
            ComponentName componentName = aVar.f2316a;
            if (handler.hasMessages(3, componentName)) {
                return;
            }
            int i12 = aVar.f2320e;
            int i13 = i12 + 1;
            aVar.f2320e = i13;
            if (i13 <= 6) {
                handler.sendMessageDelayed(handler.obtainMessage(3, componentName), (1 << i12) * 1000);
                return;
            }
            ArrayDeque<e> arrayDeque = aVar.f2319d;
            arrayDeque.size();
            Objects.toString(componentName);
            arrayDeque.clear();
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            HashSet hashSet;
            int i12 = message.what;
            if (i12 == 0) {
                e eVar = (e) message.obj;
                String string = Settings.Secure.getString(this.f2312a.getContentResolver(), "enabled_notification_listeners");
                synchronized (z.f2300c) {
                    if (string != null) {
                        try {
                            if (!string.equals(z.f2301d)) {
                                String[] strArrSplit = string.split(Constants.Symbol.COLON, -1);
                                HashSet hashSet2 = new HashSet(strArrSplit.length);
                                for (String str : strArrSplit) {
                                    ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                                    if (componentNameUnflattenFromString != null) {
                                        hashSet2.add(componentNameUnflattenFromString.getPackageName());
                                    }
                                }
                                z.f2302e = hashSet2;
                                z.f2301d = string;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    hashSet = z.f2302e;
                }
                if (!hashSet.equals(this.f2315d)) {
                    this.f2315d = hashSet;
                    List<ResolveInfo> listQueryIntentServices = this.f2312a.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
                    HashSet<ComponentName> hashSet3 = new HashSet();
                    for (ResolveInfo resolveInfo : listQueryIntentServices) {
                        if (hashSet.contains(resolveInfo.serviceInfo.packageName)) {
                            ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                            ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                            if (resolveInfo.serviceInfo.permission != null) {
                                componentName.toString();
                            } else {
                                hashSet3.add(componentName);
                            }
                        }
                    }
                    for (ComponentName componentName2 : hashSet3) {
                        if (!this.f2314c.containsKey(componentName2)) {
                            if (Log.isLoggable("NotifManCompat", 3)) {
                                Objects.toString(componentName2);
                            }
                            this.f2314c.put(componentName2, new a(componentName2));
                        }
                    }
                    Iterator it = this.f2314c.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (!hashSet3.contains(entry.getKey())) {
                            if (Log.isLoggable("NotifManCompat", 3)) {
                                Objects.toString(entry.getKey());
                            }
                            a aVar = (a) entry.getValue();
                            if (aVar.f2317b) {
                                this.f2312a.unbindService(this);
                                aVar.f2317b = false;
                            }
                            aVar.f2318c = null;
                            it.remove();
                        }
                    }
                }
                for (a aVar2 : this.f2314c.values()) {
                    aVar2.f2319d.add(eVar);
                    a(aVar2);
                }
            } else if (i12 == 1) {
                c cVar = (c) message.obj;
                ComponentName componentName3 = cVar.f2310a;
                IBinder iBinder = cVar.f2311b;
                a aVar3 = (a) this.f2314c.get(componentName3);
                if (aVar3 != null) {
                    aVar3.f2318c = INotificationSideChannel.Stub.asInterface(iBinder);
                    aVar3.f2320e = 0;
                    a(aVar3);
                    return true;
                }
            } else if (i12 == 2) {
                a aVar4 = (a) this.f2314c.get((ComponentName) message.obj);
                if (aVar4 != null) {
                    if (aVar4.f2317b) {
                        this.f2312a.unbindService(this);
                        aVar4.f2317b = false;
                    }
                    aVar4.f2318c = null;
                    return true;
                }
            } else {
                if (i12 != 3) {
                    return false;
                }
                a aVar5 = (a) this.f2314c.get((ComponentName) message.obj);
                if (aVar5 != null) {
                    a(aVar5);
                    return true;
                }
            }
            return true;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Objects.toString(componentName);
            }
            this.f2313b.obtainMessage(1, new c(componentName, iBinder)).sendToTarget();
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Objects.toString(componentName);
            }
            this.f2313b.obtainMessage(2, componentName).sendToTarget();
        }
    }

    public interface e {
        void a(INotificationSideChannel iNotificationSideChannel) throws RemoteException;
    }

    public z(Context context) {
        this.f2305a = context;
        this.f2306b = (NotificationManager) context.getSystemService("notification");
    }

    public final boolean a() {
        if (Build.VERSION.SDK_INT >= 24) {
            return a.a(this.f2306b);
        }
        Context context = this.f2305a;
        AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String packageName = context.getApplicationContext().getPackageName();
        int i12 = applicationInfo.uid;
        try {
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            Class<?> cls2 = Integer.TYPE;
            Method method = cls.getMethod("checkOpNoThrow", cls2, cls2, String.class);
            Integer num = (Integer) cls.getDeclaredField(AppOpsUtil.OP_POST_NOTIFICATION_VAR).get(Integer.class);
            num.intValue();
            return ((Integer) method.invoke(appOpsManager, num, Integer.valueOf(i12), packageName)).intValue() == 0;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
            return true;
        }
    }

    public final void b(int i12) {
        this.f2306b.cancel(null, i12);
    }
}
