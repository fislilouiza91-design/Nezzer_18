package a50;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.opengl.Matrix;
import android.view.Surface;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@TargetApi(16)
public final class f implements SurfaceTexture.OnFrameAvailableListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SurfaceTexture f136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Surface f137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f138c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g f140e;

    public f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1032270640")) {
            iSurgeon.surgeon$dispatch("1032270640", new Object[]{this});
            return;
        }
        g gVar = new g();
        gVar.f143b = new float[16];
        float[] fArr = new float[16];
        gVar.f144c = fArr;
        gVar.f146e = -12345;
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(80).order(ByteOrder.nativeOrder()).asFloatBuffer();
        gVar.f142a = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(g.f141j).position(0);
        Matrix.setIdentityM(fArr, 0);
        this.f140e = gVar;
        gVar.e();
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f140e.c());
        this.f136a = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
        this.f137b = new Surface(this.f136a);
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "543793692")) {
            iSurgeon.surgeon$dispatch("543793692", new Object[]{this});
            return;
        }
        synchronized (this.f138c) {
            while (!this.f139d) {
                try {
                    this.f138c.wait(5000L);
                    if (!this.f139d) {
                        throw new RuntimeException("Surface frame wait timed out");
                    }
                } catch (InterruptedException e12) {
                    throw new RuntimeException(e12);
                }
            }
            this.f139d = false;
        }
        this.f140e.a("before updateTexImage");
        this.f136a.updateTexImage();
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-601800546")) {
            iSurgeon.surgeon$dispatch("-601800546", new Object[]{this, Boolean.FALSE});
        } else {
            this.f140e.b(this.f136a);
        }
    }

    public final Surface c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1850909724") ? (Surface) iSurgeon.surgeon$dispatch("1850909724", new Object[]{this}) : this.f137b;
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1634954086")) {
            iSurgeon.surgeon$dispatch("1634954086", new Object[]{this});
            return;
        }
        this.f137b.release();
        this.f140e = null;
        this.f137b = null;
        this.f136a = null;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1574374675")) {
            iSurgeon.surgeon$dispatch("-1574374675", new Object[]{this, surfaceTexture});
            return;
        }
        synchronized (this.f138c) {
            try {
                if (this.f139d) {
                    throw new RuntimeException("mFrameAvailable already set, frame could be dropped");
                }
                this.f139d = true;
                this.f138c.notifyAll();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
