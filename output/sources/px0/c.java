package px0;

import android.app.Application;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.Camera;
import android.os.Handler;
import android.view.SurfaceHolder;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.qrcode.view.m;
import com.aliexpress.service.utils.l;
import com.google.zxing.e;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f66029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public qx0.a f66030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Rect f66031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Rect f66032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f66033e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f66034f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f66036h;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f66035g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f66037i = true;

    public c(Application application) {
        a aVar = new a(application);
        this.f66029a = aVar;
        this.f66036h = new d(aVar);
    }

    public final e a(int i12, int i13, byte[] bArr) {
        Rect rect;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-488938843")) {
            return (e) iSurgeon.surgeon$dispatch("-488938843", new Object[]{this, bArr, Integer.valueOf(i12), Integer.valueOf(i13)});
        }
        synchronized (this) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1574133808")) {
                rect = (Rect) iSurgeon2.surgeon$dispatch("1574133808", new Object[]{this});
            } else if (this.f66032d != null) {
                rect = this.f66032d;
            } else {
                Rect rectC = c();
                if (rectC != null) {
                    Rect rect2 = new Rect(rectC);
                    Point pointA = this.f66029a.a();
                    Point pointB = this.f66029a.b();
                    if (pointA != null && pointB != null) {
                        int i14 = pointB.y;
                        int i15 = pointB.x;
                        if (i14 > i15) {
                            int i16 = rectC.top;
                            int i17 = pointA.x;
                            rect2.left = (i16 * i17) / i14;
                            int i18 = i15 - rectC.right;
                            int i19 = pointA.y;
                            rect2.top = (i18 * i19) / i15;
                            rect2.right = (rectC.bottom * i17) / i14;
                            rect2.bottom = ((i15 - rectC.left) * i19) / i15;
                        } else {
                            int i22 = rect2.left;
                            int i23 = pointA.x;
                            rect2.left = (i22 * i23) / i15;
                            rect2.right = (rect2.right * i23) / i15;
                            int i24 = rect2.top;
                            int i25 = pointA.y;
                            rect2.top = (i24 * i25) / i14;
                            rect2.bottom = (rect2.bottom * i25) / i14;
                        }
                        this.f66032d = rect2;
                        rect = this.f66032d;
                    }
                }
                rect = null;
            }
        }
        if (rect == null) {
            return null;
        }
        try {
            return new e(bArr, i12, i13, rect.left, rect.top, rect.width(), rect.height());
        } catch (Exception e12) {
            l.d("", e12, new Object[0]);
            return null;
        }
    }

    public final synchronized void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-645778350")) {
            iSurgeon.surgeon$dispatch("-645778350", new Object[]{this});
            return;
        }
        if (this.f66030b != null) {
            m();
            this.f66030b.a().release();
            this.f66030b = null;
            this.f66031c = null;
            this.f66032d = null;
        }
    }

    public final synchronized Rect c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-4454199")) {
            return (Rect) iSurgeon.surgeon$dispatch("-4454199", new Object[]{this});
        }
        if (this.f66031c == null) {
            if (this.f66030b == null) {
                return null;
            }
            Point pointB = this.f66029a.b();
            if (pointB == null) {
                return null;
            }
            this.f66031c = new Rect(0, 0, pointB.x, pointB.y);
        }
        return this.f66031c;
    }

    public final synchronized qx0.a d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "853818887")) {
            return (qx0.a) iSurgeon.surgeon$dispatch("853818887", new Object[]{this});
        }
        return this.f66030b;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-515741050") ? ((Boolean) iSurgeon.surgeon$dispatch("-515741050", new Object[]{this})).booleanValue() : this.f66037i;
    }

    public final synchronized boolean f() {
        synchronized (this) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-761718488")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-761718488", new Object[]{this})).booleanValue();
            }
            return this.f66030b != null;
        }
    }

    public final synchronized void g(SurfaceHolder surfaceHolder) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1185693414")) {
            iSurgeon.surgeon$dispatch("1185693414", new Object[]{this, surfaceHolder});
            return;
        }
        qx0.a aVarA = this.f66030b;
        if (aVarA == null) {
            aVarA = qx0.b.a(!this.f66037i);
            if (aVarA == null) {
                throw new IOException();
            }
            this.f66030b = aVarA;
        }
        if (!this.f66033e) {
            this.f66033e = true;
            this.f66029a.d(aVarA.a());
        }
        Camera.Parameters parameters = aVarA.a().getParameters();
        String strFlatten = parameters == null ? null : parameters.flatten();
        try {
            this.f66029a.e(aVarA, false);
        } catch (RuntimeException unused) {
            if (strFlatten != null) {
                Camera.Parameters parameters2 = aVarA.a().getParameters();
                parameters2.unflatten(strFlatten);
                try {
                    aVarA.a().setParameters(parameters2);
                    this.f66029a.e(aVarA, true);
                } catch (RuntimeException unused2) {
                }
            }
        }
        this.f66030b.a().setPreviewDisplay(surfaceHolder);
    }

    public final synchronized void h(Handler handler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "112590901")) {
            iSurgeon.surgeon$dispatch("112590901", new Object[]{this, handler, 101});
            return;
        }
        if (this.f66030b != null && this.f66034f && this.f66035g) {
            i(101, handler);
            if (!this.f66036h.a()) {
                this.f66030b.a().setOneShotPreviewCallback(this.f66036h);
            }
        }
    }

    public final synchronized void i(int i12, Handler handler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "108076934")) {
            iSurgeon.surgeon$dispatch("108076934", new Object[]{this, handler, Integer.valueOf(i12)});
        } else {
            this.f66036h.b(i12, handler);
        }
    }

    public final synchronized void j(Camera.PreviewCallback previewCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "924313155")) {
            iSurgeon.surgeon$dispatch("924313155", new Object[]{this, previewCallback});
            return;
        }
        this.f66036h.c(previewCallback);
        qx0.a aVar = this.f66030b;
        if (aVar != null && this.f66034f) {
            Camera cameraA = aVar.a();
            if (previewCallback != null) {
                cameraA.setPreviewCallback(this.f66036h);
            } else {
                cameraA.setPreviewCallback(null);
            }
        }
    }

    public final synchronized void k(boolean z12) {
        qx0.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "272325142")) {
            iSurgeon.surgeon$dispatch("272325142", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        if (z12 != this.f66029a.c(this.f66030b.a()) && (aVar = this.f66030b) != null) {
            this.f66029a.f(z12, aVar.a());
        }
    }

    public final synchronized void l() {
        Camera cameraA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2078250190")) {
            iSurgeon.surgeon$dispatch("-2078250190", new Object[]{this});
            return;
        }
        qx0.a aVar = this.f66030b;
        if (aVar != null && (cameraA = aVar.a()) != null && !this.f66034f) {
            cameraA.startPreview();
            this.f66034f = true;
            if (this.f66036h.a()) {
                cameraA.setPreviewCallback(this.f66036h);
            }
        }
    }

    public final synchronized void m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1708944020")) {
            iSurgeon.surgeon$dispatch("-1708944020", new Object[]{this});
            return;
        }
        qx0.a aVar = this.f66030b;
        if (aVar != null && this.f66034f) {
            aVar.a().stopPreview();
            i(0, null);
            this.f66034f = false;
        }
    }

    public final void n(SurfaceHolder surfaceHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1479120673")) {
            iSurgeon.surgeon$dispatch("-1479120673", new Object[]{this, surfaceHolder});
            return;
        }
        b();
        this.f66033e = false;
        this.f66037i = true ^ this.f66037i;
        try {
            g(surfaceHolder);
            l();
        } catch (Exception unused) {
        }
    }

    public final synchronized void o(m mVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1879227845")) {
            iSurgeon.surgeon$dispatch("-1879227845", new Object[]{this, mVar});
            return;
        }
        qx0.a aVar = this.f66030b;
        if (aVar != null) {
            aVar.a().takePicture(null, null, mVar);
        }
    }
}
