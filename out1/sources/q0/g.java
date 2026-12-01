package q0;

import android.content.Context;
import com.alibaba.fastjson.JSON;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class g implements z0.b {
    public static final int APP_STATUS = 1;
    public static final int LOADURL_STATUS = 3;
    public static final int WEBVIEW_STATUS = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f15361c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static g f15362d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HashMap<String, Object> f15364b;
    public float cpu_app = 0.0f;
    public float mem_app = 0.0f;
    public float cpu_webview = 0.0f;
    public float mem_webview = 0.0f;
    public float cpu_loadurl = 0.0f;
    public float mem_loadurl = 0.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f15363a = false;

    public static g getInstance() {
        if (f15362d == null) {
            synchronized (j.class) {
                f15362d = new g();
            }
        }
        return f15362d;
    }

    public static boolean isOpenLocPerformanceMonitor() {
        return f15361c;
    }

    public static void setOpenLocPerformanceMonitor(boolean z10) {
        f15361c = z10;
    }

    public HashMap<String, Object> getMonitorData() {
        return this.f15364b;
    }

    @Override // z0.b
    public z0.c onEvent(int i10, z0.a aVar, Object... objArr) {
        if (3009 == i10) {
            setCpuAndMemery(y.a.f16949n, 1);
            return null;
        }
        if (3008 == i10) {
            System.currentTimeMillis();
            return null;
        }
        if (3010 == i10) {
            System.currentTimeMillis();
            setCpuAndMemery(y.a.f16949n, 2);
            return null;
        }
        if (1001 == i10) {
            System.currentTimeMillis();
            return null;
        }
        if (1002 != i10) {
            return null;
        }
        try {
            System.currentTimeMillis();
            setCpuAndMemery(y.a.f16949n, 3);
            android.taobao.windvane.webview.h hVar = aVar.f17364a;
            android.taobao.windvane.webview.h.U.clear();
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public void reset() {
        this.cpu_app = 0.0f;
        this.mem_app = 0.0f;
        this.cpu_webview = 0.0f;
        this.mem_webview = 0.0f;
        this.cpu_loadurl = 0.0f;
        this.mem_loadurl = 0.0f;
        this.f15363a = false;
    }

    public void setCpuAndMemery(Context context, int i10) {
        if (!isOpenLocPerformanceMonitor()) {
            c1.n.a();
            return;
        }
        if (i10 == 1) {
            this.cpu_app = 0.0f;
            this.mem_app = 0.0f;
        } else if (i10 == 2) {
            this.cpu_webview = 0.0f;
            this.mem_webview = 0.0f;
        } else if (i10 == 3) {
            this.cpu_loadurl = 0.0f;
            this.mem_loadurl = 0.0f;
        }
        this.f15363a = true;
    }

    public void setMonitorData(HashMap<String, Object> map) {
        this.f15364b = map;
        setCpuAndMemery(y.a.f16949n, 3);
    }

    public String toString() {
        if (!this.f15363a) {
            c1.n.a();
            return null;
        }
        try {
            String jSONString = JSON.toJSONString(getInstance());
            c1.n.a();
            return jSONString;
        } catch (Exception e10) {
            e10.printStackTrace();
            e10.getMessage();
            c1.n.a();
            return null;
        }
    }
}
