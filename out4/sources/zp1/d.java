package zp1;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@TargetApi(16)
public final class d implements SurfaceTexture.OnFrameAvailableListener {
    public SurfaceTexture a;
    public Surface b;
    public final Object c = new Object();
    public boolean d;
    public e e;

    /* JADX WARN: Code duplicated, block: B:4:0x004d  */
    public d() {
        int iB;
        int iGlCreateProgram;
        e eVar = new e();
        float[] fArr = new float[16];
        eVar.b = fArr;
        float[] fArr2 = new float[16];
        eVar.c = fArr2;
        eVar.e = -12345;
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(80).order(ByteOrder.nativeOrder()).asFloatBuffer();
        eVar.a = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(e.j).position(0);
        Matrix.setIdentityM(fArr2, 0);
        this.e = eVar;
        int iB2 = e.b(35633, "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n");
        if (iB2 == 0 || (iB = e.b(35632, "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n")) == 0) {
            iGlCreateProgram = 0;
        } else {
            iGlCreateProgram = GLES20.glCreateProgram();
            e.a("glCreateProgram");
            if (iGlCreateProgram == 0) {
                iGlCreateProgram = 0;
            } else {
                GLES20.glAttachShader(iGlCreateProgram, iB2);
                e.a("glAttachShader");
                GLES20.glAttachShader(iGlCreateProgram, iB);
                e.a("glAttachShader");
                GLES20.glLinkProgram(iGlCreateProgram);
                int[] iArr = new int[1];
                GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
                if (iArr[0] != 1) {
                    GLES20.glDeleteProgram(iGlCreateProgram);
                    iGlCreateProgram = 0;
                }
            }
        }
        eVar.d = iGlCreateProgram;
        if (iGlCreateProgram == 0) {
            throw new RuntimeException("failed creating program");
        }
        eVar.h = GLES20.glGetAttribLocation(iGlCreateProgram, "aPosition");
        e.a("glGetAttribLocation aPosition");
        if (eVar.h == -1) {
            throw new RuntimeException("Could not get attrib location for aPosition");
        }
        eVar.i = GLES20.glGetAttribLocation(eVar.d, "aTextureCoord");
        e.a("glGetAttribLocation aTextureCoord");
        if (eVar.i == -1) {
            throw new RuntimeException("Could not get attrib location for aTextureCoord");
        }
        eVar.f = GLES20.glGetUniformLocation(eVar.d, "uMVPMatrix");
        e.a("glGetUniformLocation uMVPMatrix");
        if (eVar.f == -1) {
            throw new RuntimeException("Could not get attrib location for uMVPMatrix");
        }
        eVar.g = GLES20.glGetUniformLocation(eVar.d, "uSTMatrix");
        e.a("glGetUniformLocation uSTMatrix");
        if (eVar.g == -1) {
            throw new RuntimeException("Could not get attrib location for uSTMatrix");
        }
        int[] iArr2 = new int[1];
        GLES20.glGenTextures(1, iArr2, 0);
        int i = iArr2[0];
        eVar.e = i;
        GLES20.glBindTexture(36197, i);
        e.a("glBindTexture mTextureID");
        GLES20.glTexParameterf(36197, 10241, 9728.0f);
        GLES20.glTexParameterf(36197, 10240, 9729.0f);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        e.a("glTexParameter");
        Matrix.setIdentityM(fArr, 0);
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.e.e);
        this.a = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
        this.b = new Surface(this.a);
    }

    public final void a() {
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
        this.e.getClass();
        e.a("before updateTexImage");
        this.a.updateTexImage();
    }

    public final void b() {
        this.b.release();
        this.e = null;
        this.b = null;
        this.a = null;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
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
