package com.alibaba.wireless.security.open.initialize;

import android.content.Context;
import com.alibaba.wireless.security.framework.ApmMonitorAdapter;
import com.alibaba.wireless.security.framework.ISGPluginManager;
import com.alibaba.wireless.security.framework.SGApmMonitorManager;
import com.alibaba.wireless.security.framework.d;
import com.alibaba.wireless.security.framework.utils.FLOG;
import com.alibaba.wireless.security.open.SecException;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class b {
    private Set<IInitializeComponent.IInitFinishListener> a;
    private final Object b;
    private String c;
    private ISGPluginManager d;
    boolean e;

    public class a implements Runnable {
        final /* synthetic */ Context a;
        final /* synthetic */ String b;
        final /* synthetic */ boolean c;
        final /* synthetic */ boolean d;

        public a(Context context, String str, boolean z, boolean z2) {
            this.a = context;
            this.b = str;
            this.c = z;
            this.d = z2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                b.this.b(this.a, this.b, this.c, this.d);
            } catch (SecException e) {
                e.printStackTrace();
                b.this.b();
            }
        }
    }

    public b() {
        this.a = new HashSet();
        this.b = new Object();
        this.c = null;
        this.d = null;
        this.e = false;
    }

    private void c() {
        for (IInitializeComponent.IInitFinishListener iInitFinishListener : this.a) {
            if (iInitFinishListener instanceof IInitializeComponent.IInitFinishListenerV2) {
                ((IInitializeComponent.IInitFinishListenerV2) iInitFinishListener).onStart();
            }
        }
    }

    public ISGPluginManager a() {
        return this.d;
    }

    public int b(Context context, String str, boolean z, boolean z2) throws SecException {
        int i;
        synchronized (this.b) {
            try {
                if (!this.e) {
                    c();
                    if (context == null) {
                        throw new SecException(101);
                    }
                    SGApmMonitorManager.getInstance().init(context);
                    SGApmMonitorManager.getInstance().monitorStart("plugin");
                    SGApmMonitorManager.getInstance().monitorStart("getInstance");
                    long j = FLOG.get_currentTime();
                    ApmMonitorAdapter.jstageStart("main", "1");
                    d dVar = new d();
                    dVar.a(context, this.c, str, z, new Object[0]);
                    SGApmMonitorManager.getInstance().setSGPluginManager(dVar);
                    ApmMonitorAdapter.jstageEnd("main", "1");
                    FLOG.printTimeCost("main", "pluginMgr.init", InitSecurityBridge.BLANK_STRING, j);
                    dVar.getPluginInfo(dVar.getMainPluginName());
                    FLOG.printTimeCost("main", "getInstance", InitSecurityBridge.BLANK_STRING, j);
                    SGApmMonitorManager.getInstance().monitorEnd("getInstance");
                    this.d = dVar;
                    this.e = true;
                    a(true);
                }
                i = !this.e ? 1 : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return i;
    }

    public b(String str) {
        this.a = new HashSet();
        this.b = new Object();
        this.d = null;
        this.e = false;
        this.c = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        synchronized (this.b) {
            try {
                Iterator<IInitializeComponent.IInitFinishListener> it = this.a.iterator();
                while (it.hasNext()) {
                    it.next().onError();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(Context context, String str, boolean z, boolean z2) throws SecException {
        if (context == null) {
            throw new SecException(101);
        }
        new Thread(new a(context, str, z, z2), "SGloadLibraryAsync").start();
    }

    public void a(IInitializeComponent.IInitFinishListener iInitFinishListener) throws SecException {
        if (iInitFinishListener != null) {
            synchronized (this.b) {
                this.a.add(iInitFinishListener);
            }
        }
    }

    private void a(boolean z) {
        for (IInitializeComponent.IInitFinishListener iInitFinishListener : this.a) {
            if (z) {
                iInitFinishListener.onSuccess();
            } else {
                iInitFinishListener.onError();
            }
        }
    }

    public boolean a(Context context) throws SecException {
        return true;
    }
}
