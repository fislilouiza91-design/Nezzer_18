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
    public SurfaceTexture a;
    public Surface b;
    public final Object c = new Object();
    public boolean d;
    public g e;

    public f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1032270640")) {
            iSurgeon.surgeon$dispatch("1032270640", new Object[]{this});
            return;
        }
        g gVar = new g();
        gVar.b = new float[16];
        float[] fArr = new float[16];
        gVar.c = fArr;
        gVar.e = -12345;
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(80).order(ByteOrder.nativeOrder()).asFloatBuffer();
        gVar.a = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(g.j).position(0);
        Matrix.setIdentityM(fArr, 0);
        this.e = gVar;
        gVar.e();
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.e.c());
        this.a = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
        this.b = new Surface(this.a);
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "543793692")) {
            iSurgeon.surgeon$dispatch("543793692", new Object[]{this});
            return;
        }
        synchronized (this.c) {
            while (!this.d) {
                try {
                    this.c.wait(5000L);
                    if (!this.d) {
                        throw new RuntimeException("Surface frame wait timed out");
                    }
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            this.d = false;
        }
        this.e.a("before updateTexImage");
        this.a.updateTexImage();
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-601800546")) {
            iSurgeon.surgeon$dispatch("-601800546", new Object[]{this, Boolean.FALSE});
        } else {
            this.e.b(this.a);
        }
    }

    public final Surface c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1850909724") ? (Surface) iSurgeon.surgeon$dispatch("1850909724", new Object[]{this}) : this.b;
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1634954086")) {
            iSurgeon.surgeon$dispatch("1634954086", new Object[]{this});
            return;
        }
        this.b.release();
        this.e = null;
        this.b = null;
        this.a = null;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1574374675")) {
            iSurgeon.surgeon$dispatch("-1574374675", new Object[]{this, surfaceTexture});
            return;
        }
        synchronized (this.c) {
            try {
                if (this.d) {
                    throw new RuntimeException("mFrameAvailable already set, frame could be dropped");
                }
                this.d = true;
                this.c.notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
