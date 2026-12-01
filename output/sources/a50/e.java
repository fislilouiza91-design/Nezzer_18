package a50;

import android.annotation.TargetApi;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.view.Surface;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@TargetApi(18)
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public EGLDisplay f132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public EGLContext f133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public EGLSurface f134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Surface f135d;

    public e(Surface surface) {
        surface.getClass();
        this.f135d = surface;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-847891063")) {
            iSurgeon.surgeon$dispatch("-847891063", new Object[]{this});
            return;
        }
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.f132a = eGLDisplayEglGetDisplay;
        if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            throw new RuntimeException("unable to get EGL14 display");
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            this.f132a = null;
            throw new RuntimeException("unable to initialize EGL14");
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig(this.f132a, new int[]{12324, 8, 12323, 8, 12322, 8, 12352, 4, 12610, 1, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            throw new RuntimeException("unable to find RGB888+recordable ES2 EGL config");
        }
        this.f133b = EGL14.eglCreateContext(this.f132a, eGLConfigArr[0], EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
        a("eglCreateContext");
        if (this.f133b == null) {
            throw new RuntimeException("null context");
        }
        this.f134c = EGL14.eglCreateWindowSurface(this.f132a, eGLConfigArr[0], this.f135d, new int[]{12344}, 0);
        a("eglCreateWindowSurface");
        if (this.f134c == null) {
            throw new RuntimeException("surface was null");
        }
    }

    public final void a(String str) {
        boolean z12 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-920174318")) {
            iSurgeon.surgeon$dispatch("-920174318", new Object[]{this, str});
            return;
        }
        while (EGL14.eglGetError() != 12288) {
            z12 = true;
        }
        if (z12) {
            throw new RuntimeException("EGL error encountered (see log)");
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2013105923")) {
            iSurgeon.surgeon$dispatch("2013105923", new Object[]{this});
            return;
        }
        EGLDisplay eGLDisplay = this.f132a;
        EGLSurface eGLSurface = this.f134c;
        if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.f133b)) {
            throw new RuntimeException("eglMakeCurrent failed");
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "127735207")) {
            iSurgeon.surgeon$dispatch("127735207", new Object[]{this});
            return;
        }
        if (EGL14.eglGetCurrentContext().equals(this.f133b)) {
            EGLDisplay eGLDisplay = this.f132a;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
        }
        EGL14.eglDestroySurface(this.f132a, this.f134c);
        EGL14.eglDestroyContext(this.f132a, this.f133b);
        this.f135d.release();
        this.f132a = null;
        this.f133b = null;
        this.f134c = null;
        this.f135d = null;
    }

    public final void d(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "269938687")) {
            iSurgeon.surgeon$dispatch("269938687", new Object[]{this, Long.valueOf(j12)});
        } else {
            EGLExt.eglPresentationTimeANDROID(this.f132a, this.f134c, j12);
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "233547634")) {
            ((Boolean) iSurgeon.surgeon$dispatch("233547634", new Object[]{this})).getClass();
        } else {
            EGL14.eglSwapBuffers(this.f132a, this.f134c);
        }
    }
}
