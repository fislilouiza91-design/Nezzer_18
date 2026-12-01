package android.taobao.windvane.extra.uc;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static o f396d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CopyOnWriteArrayList f398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CopyOnWriteArrayList f399c;

    public static o b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1071741075")) {
            return (o) iSurgeon.surgeon$dispatch("-1071741075", new Object[0]);
        }
        if (f396d == null) {
            synchronized (o.class) {
                try {
                    if (f396d == null) {
                        f396d = new o();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f396d;
    }

    public static void i(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1567408450")) {
            iSurgeon.surgeon$dispatch("-1567408450", new Object[]{Integer.valueOf(i10)});
        } else {
            y.f.f16985a.f17008v = i10;
        }
    }

    public static void j(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1231986922")) {
            iSurgeon.surgeon$dispatch("-1231986922", new Object[]{Integer.valueOf(i10)});
        } else {
            y.f.f16985a.f17007u = i10;
        }
    }

    public final void a(y41.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1731297860")) {
            iSurgeon.surgeon$dispatch("1731297860", new Object[]{this, bVar});
            return;
        }
        if (this.f399c == null) {
            this.f399c = new CopyOnWriteArrayList();
        }
        if (this.f399c.contains(bVar)) {
            return;
        }
        this.f399c.add(bVar);
    }

    public final void c(android.taobao.windvane.webview.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-441636941")) {
            iSurgeon.surgeon$dispatch("-441636941", new Object[]{this, dVar});
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.f398b;
        if (copyOnWriteArrayList != null) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((android.taobao.windvane.webview.a) it.next()).b(dVar);
            }
            this.f398b.clear();
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1919006334")) {
            iSurgeon.surgeon$dispatch("1919006334", new Object[]{this});
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.f398b;
        if (copyOnWriteArrayList != null) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((android.taobao.windvane.webview.a) it.next()).a();
            }
            this.f398b.clear();
        }
    }

    public final void e(File file) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1855414105")) {
            iSurgeon.surgeon$dispatch("1855414105", new Object[]{this, file});
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.f399c;
        if (copyOnWriteArrayList != null) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((android.taobao.windvane.webview.e) it.next()).a(file);
            }
            this.f399c.clear();
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1114001332")) {
            iSurgeon.surgeon$dispatch("-1114001332", new Object[]{this});
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.f398b;
        if (copyOnWriteArrayList != null) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((android.taobao.windvane.webview.a) it.next()).c();
            }
        }
    }

    public final void g(android.taobao.windvane.webview.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1590968267")) {
            iSurgeon.surgeon$dispatch("-1590968267", new Object[]{this, bVar});
            return;
        }
        if (this.f397a == null) {
            this.f397a = new ArrayList();
        }
        if (!this.f397a.contains(bVar)) {
            this.f397a.add(bVar);
        }
        try {
            String str = WVUCWebView.WINDVANE;
        } catch (Throwable unused) {
        }
    }

    public final void h(android.taobao.windvane.webview.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1678467371")) {
            iSurgeon.surgeon$dispatch("-1678467371", new Object[]{this, aVar});
            return;
        }
        if (aVar == null) {
            return;
        }
        if (b0.a.a().c()) {
            aVar.a();
            return;
        }
        if (this.f398b == null) {
            this.f398b = new CopyOnWriteArrayList();
        }
        if (this.f398b.contains(aVar)) {
            return;
        }
        this.f398b.add(aVar);
    }
}
