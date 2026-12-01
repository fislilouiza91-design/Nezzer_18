package com.alibaba.wireless.security.open.initialize;

import android.content.Context;
import com.alibaba.wireless.security.framework.ApmMonitorAdapter;
import com.alibaba.wireless.security.framework.ISGPluginManager;
import com.alibaba.wireless.security.framework.SGApmMonitorManager;
import com.alibaba.wireless.security.framework.d;
import com.alibaba.wireless.security.framework.utils.FLOG;
import com.alibaba.wireless.security.open.SecException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Set<IInitializeComponent.IInitFinishListener> f15155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f15156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f15157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ISGPluginManager f15158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f15159e;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f15160a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f15161b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f15162c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f15163d;

        public a(Context context, String str, boolean z12, boolean z13) {
            this.f15160a = context;
            this.f15161b = str;
            this.f15162c = z12;
            this.f15163d = z13;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                b.this.b(this.f15160a, this.f15161b, this.f15162c, this.f15163d);
            } catch (SecException e12) {
                e12.printStackTrace();
                b.this.b();
            }
        }
    }

    public b() {
        this.f15155a = new HashSet();
        this.f15156b = new Object();
        this.f15157c = null;
        this.f15158d = null;
        this.f15159e = false;
    }

    private void c() {
        for (IInitializeComponent.IInitFinishListener iInitFinishListener : this.f15155a) {
            if (iInitFinishListener instanceof IInitializeComponent.IInitFinishListenerV2) {
                ((IInitializeComponent.IInitFinishListenerV2) iInitFinishListener).onStart();
            }
        }
    }

    public ISGPluginManager a() {
        return this.f15158d;
    }

    public int b(Context context, String str, boolean z12, boolean z13) throws SecException {
        int i12;
        synchronized (this.f15156b) {
            try {
                if (!this.f15159e) {
                    c();
                    if (context == null) {
                        throw new SecException(101);
                    }
                    SGApmMonitorManager.getInstance().init(context);
                    SGApmMonitorManager.getInstance().monitorStart("plugin");
                    SGApmMonitorManager.getInstance().monitorStart("getInstance");
                    long j12 = FLOG.get_currentTime();
                    ApmMonitorAdapter.jstageStart("main", "1");
                    d dVar = new d();
                    dVar.a(context, this.f15157c, str, z12, new Object[0]);
                    SGApmMonitorManager.getInstance().setSGPluginManager(dVar);
                    ApmMonitorAdapter.jstageEnd("main", "1");
                    FLOG.printTimeCost("main", "pluginMgr.init", "", j12);
                    dVar.getPluginInfo(dVar.getMainPluginName());
                    FLOG.printTimeCost("main", "getInstance", "", j12);
                    SGApmMonitorManager.getInstance().monitorEnd("getInstance");
                    this.f15158d = dVar;
                    this.f15159e = true;
                    a(true);
                }
                i12 = !this.f15159e ? 1 : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return i12;
    }

    public b(String str) {
        this.f15155a = new HashSet();
        this.f15156b = new Object();
        this.f15158d = null;
        this.f15159e = false;
        this.f15157c = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        synchronized (this.f15156b) {
            try {
                Iterator<IInitializeComponent.IInitFinishListener> it = this.f15155a.iterator();
                while (it.hasNext()) {
                    it.next().onError();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void a(Context context, String str, boolean z12, boolean z13) throws SecException {
        if (context == null) {
            throw new SecException(101);
        }
        new Thread(new a(context, str, z12, z13), "SGloadLibraryAsync").start();
    }

    public void a(IInitializeComponent.IInitFinishListener iInitFinishListener) throws SecException {
        if (iInitFinishListener != null) {
            synchronized (this.f15156b) {
                this.f15155a.add(iInitFinishListener);
            }
        }
    }

    private void a(boolean z12) {
        for (IInitializeComponent.IInitFinishListener iInitFinishListener : this.f15155a) {
            if (z12) {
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
