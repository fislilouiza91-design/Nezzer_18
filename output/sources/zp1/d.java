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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SurfaceTexture f75618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Surface f75619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f75620c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f75621d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e f75622e;

    /* JADX WARN: Code duplicated, block: B:4:0x004d  */
    public d() {
        int iB;
        int iGlCreateProgram;
        e eVar = new e();
        float[] fArr = new float[16];
        eVar.f75625b = fArr;
        float[] fArr2 = new float[16];
        eVar.f75626c = fArr2;
        eVar.f75628e = -12345;
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(80).order(ByteOrder.nativeOrder()).asFloatBuffer();
        eVar.f75624a = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(e.f75623j).position(0);
        Matrix.setIdentityM(fArr2, 0);
        this.f75622e = eVar;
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
        eVar.f75627d = iGlCreateProgram;
        if (iGlCreateProgram == 0) {
            throw new RuntimeException("failed creating program");
        }
        eVar.f75631h = GLES20.glGetAttribLocation(iGlCreateProgram, "aPosition");
        e.a("glGetAttribLocation aPosition");
        if (eVar.f75631h == -1) {
            throw new RuntimeException("Could not get attrib location for aPosition");
        }
        eVar.f75632i = GLES20.glGetAttribLocation(eVar.f75627d, "aTextureCoord");
        e.a("glGetAttribLocation aTextureCoord");
        if (eVar.f75632i == -1) {
            throw new RuntimeException("Could not get attrib location for aTextureCoord");
        }
        eVar.f75629f = GLES20.glGetUniformLocation(eVar.f75627d, "uMVPMatrix");
        e.a("glGetUniformLocation uMVPMatrix");
        if (eVar.f75629f == -1) {
            throw new RuntimeException("Could not get attrib location for uMVPMatrix");
        }
        eVar.f75630g = GLES20.glGetUniformLocation(eVar.f75627d, "uSTMatrix");
        e.a("glGetUniformLocation uSTMatrix");
        if (eVar.f75630g == -1) {
            throw new RuntimeException("Could not get attrib location for uSTMatrix");
        }
        int[] iArr2 = new int[1];
        GLES20.glGenTextures(1, iArr2, 0);
        int i12 = iArr2[0];
        eVar.f75628e = i12;
        GLES20.glBindTexture(36197, i12);
        e.a("glBindTexture mTextureID");
        GLES20.glTexParameterf(36197, 10241, 9728.0f);
        GLES20.glTexParameterf(36197, 10240, 9729.0f);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        e.a("glTexParameter");
        Matrix.setIdentityM(fArr, 0);
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f75622e.f75628e);
        this.f75618a = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
        this.f75619b = new Surface(this.f75618a);
    }

    public final void a() {
        synchronized (this.f75620c) {
            while (!this.f75621d) {
                try {
                    this.f75620c.wait(5000L);
                    if (!this.f75621d) {
                        throw new RuntimeException("Surface frame wait timed out");
                    }
                } catch (InterruptedException e12) {
                    throw new RuntimeException(e12);
                }
            }
            this.f75621d = false;
        }
        this.f75622e.getClass();
        e.a("before updateTexImage");
        this.f75618a.updateTexImage();
    }

    public final void b() {
        this.f75619b.release();
        this.f75622e = null;
        this.f75619b = null;
        this.f75618a = null;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        synchronized (this.f75620c) {
            try {
                if (this.f75621d) {
                    throw new RuntimeException("mFrameAvailable already set, frame could be dropped");
                }
                this.f75621d = true;
                this.f75620c.notifyAll();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
