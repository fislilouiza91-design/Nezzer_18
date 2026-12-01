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
    public static String f1773d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @GuardedBy("sLock")
    public static d f1776g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final NotificationManager f1778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f1772c = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @GuardedBy("sEnabledNotificationListenersLock")
    public static HashSet f1774e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f1775f = new Object();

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
        public final String f1779a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1780b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Notification f1781c;

        public b(String str, int i10, Notification notification) {
            this.f1779a = str;
            this.f1780b = i10;
            this.f1781c = notification;
        }

        @Override // androidx.core.app.z.e
        public final void a(INotificationSideChannel iNotificationSideChannel) throws RemoteException {
            iNotificationSideChannel.notify(this.f1779a, this.f1780b, null, this.f1781c);
        }

        @NonNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("NotifyTask[packageName:");
            sb2.append(this.f1779a);
            sb2.append(", id:");
            return com.alibaba.fastjson.serializer.b.c(this.f1780b, ", tag:null]", sb2);
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ComponentName f1782a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final IBinder f1783b;

        public c(ComponentName componentName, IBinder iBinder) {
            this.f1782a = componentName;
            this.f1783b = iBinder;
        }
    }

    public static class d implements Handler.Callback, ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f1784a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final HashMap f1786c = new HashMap();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public HashSet f1787d = new HashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Handler f1785b = new Handler(a0.b("NotificationManagerCompat").getLooper(), this);

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final ComponentName f1788a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public INotificationSideChannel f1790c;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public boolean f1789b = false;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final ArrayDeque<e> f1791d = new ArrayDeque<>();

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f1792e = 0;

            public a(ComponentName componentName) {
                this.f1788a = componentName;
            }
        }

        public d(Context context) {
            this.f1784a = context;
        }

        public final void a(a aVar) {
            boolean z10;
            ArrayDeque<e> arrayDeque;
            boolean zIsLoggable = Log.isLoggable("NotifManCompat", 3);
            ComponentName componentName = aVar.f1788a;
            if (zIsLoggable) {
                Objects.toString(componentName);
                aVar.f1791d.size();
            }
            if (aVar.f1791d.isEmpty()) {
                return;
            }
            if (aVar.f1789b) {
                z10 = true;
            } else {
                Intent component = new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(componentName);
                Context context = this.f1784a;
                boolean zBindService = context.bindService(component, this, 33);
                aVar.f1789b = zBindService;
                if (zBindService) {
                    aVar.f1792e = 0;
                } else {
                    Objects.toString(componentName);
                    context.unbindService(this);
                }
                z10 = aVar.f1789b;
            }
            if (!z10 || aVar.f1790c == null) {
                b(aVar);
                return;
            }
            while (true) {
                arrayDeque = aVar.f1791d;
                e eVarPeek = arrayDeque.peek();
                if (eVarPeek == null) {
                    break;
                }
                try {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        eVarPeek.toString();
                    }
                    eVarPeek.a(aVar.f1790c);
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
            Handler handler = this.f1785b;
            ComponentName componentName = aVar.f1788a;
            if (handler.hasMessages(3, componentName)) {
                return;
            }
            int i10 = aVar.f1792e;
            int i11 = i10 + 1;
            aVar.f1792e = i11;
            if (i11 <= 6) {
                handler.sendMessageDelayed(handler.obtainMessage(3, componentName), (1 << i10) * 1000);
                return;
            }
            ArrayDeque<e> arrayDeque = aVar.f1791d;
            arrayDeque.size();
            Objects.toString(componentName);
            arrayDeque.clear();
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            HashSet hashSet;
            int i10 = message.what;
            if (i10 == 0) {
                e eVar = (e) message.obj;
                String string = Settings.Secure.getString(this.f1784a.getContentResolver(), "enabled_notification_listeners");
                synchronized (z.f1772c) {
                    if (string != null) {
                        try {
                            if (!string.equals(z.f1773d)) {
                                String[] strArrSplit = string.split(":", -1);
                                HashSet hashSet2 = new HashSet(strArrSplit.length);
                                for (String str : strArrSplit) {
                                    ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                                    if (componentNameUnflattenFromString != null) {
                                        hashSet2.add(componentNameUnflattenFromString.getPackageName());
                                    }
                                }
                                z.f1774e = hashSet2;
                                z.f1773d = string;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    hashSet = z.f1774e;
                }
                if (!hashSet.equals(this.f1787d)) {
                    this.f1787d = hashSet;
                    List<ResolveInfo> listQueryIntentServices = this.f1784a.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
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
                        if (!this.f1786c.containsKey(componentName2)) {
                            if (Log.isLoggable("NotifManCompat", 3)) {
                                Objects.toString(componentName2);
                            }
                            this.f1786c.put(componentName2, new a(componentName2));
                        }
                    }
                    Iterator it = this.f1786c.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (!hashSet3.contains(entry.getKey())) {
                            if (Log.isLoggable("NotifManCompat", 3)) {
                                Objects.toString(entry.getKey());
                            }
                            a aVar = (a) entry.getValue();
                            if (aVar.f1789b) {
                                this.f1784a.unbindService(this);
                                aVar.f1789b = false;
                            }
                            aVar.f1790c = null;
                            it.remove();
                        }
                    }
                }
                for (a aVar2 : this.f1786c.values()) {
                    aVar2.f1791d.add(eVar);
                    a(aVar2);
                }
            } else if (i10 == 1) {
                c cVar = (c) message.obj;
                ComponentName componentName3 = cVar.f1782a;
                IBinder iBinder = cVar.f1783b;
                a aVar3 = (a) this.f1786c.get(componentName3);
                if (aVar3 != null) {
                    aVar3.f1790c = INotificationSideChannel.Stub.asInterface(iBinder);
                    aVar3.f1792e = 0;
                    a(aVar3);
                    return true;
                }
            } else if (i10 == 2) {
                a aVar4 = (a) this.f1786c.get((ComponentName) message.obj);
                if (aVar4 != null) {
                    if (aVar4.f1789b) {
                        this.f1784a.unbindService(this);
                        aVar4.f1789b = false;
                    }
                    aVar4.f1790c = null;
                    return true;
                }
            } else {
                if (i10 != 3) {
                    return false;
                }
                a aVar5 = (a) this.f1786c.get((ComponentName) message.obj);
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
            this.f1785b.obtainMessage(1, new c(componentName, iBinder)).sendToTarget();
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Objects.toString(componentName);
            }
            this.f1785b.obtainMessage(2, componentName).sendToTarget();
        }
    }

    public interface e {
        void a(INotificationSideChannel iNotificationSideChannel) throws RemoteException;
    }

    public z(Context context) {
        this.f1777a = context;
        this.f1778b = (NotificationManager) context.getSystemService("notification");
    }

    public final boolean a() {
        if (Build.VERSION.SDK_INT >= 24) {
            return a.a(this.f1778b);
        }
        Context context = this.f1777a;
        AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String packageName = context.getApplicationContext().getPackageName();
        int i10 = applicationInfo.uid;
        try {
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            Class<?> cls2 = Integer.TYPE;
            Method method = cls.getMethod("checkOpNoThrow", cls2, cls2, String.class);
            Integer num = (Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class);
            num.intValue();
            return ((Integer) method.invoke(appOpsManager, num, Integer.valueOf(i10), packageName)).intValue() == 0;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
            return true;
        }
    }

    public final void b(int i10) {
        this.f1778b.cancel(null, i10);
    }
}
