package a50;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@TargetApi(16)
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float[] f141j = {-1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FloatBuffer f142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float[] f143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f145d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f146e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f147f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f148g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f149h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f150i;

    public final void a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "101705082")) {
            iSurgeon.surgeon$dispatch("101705082", new Object[]{this, str});
            return;
        }
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError == 0) {
            return;
        }
        throw new RuntimeException(str + ": glError " + iGlGetError);
    }

    public final void b(SurfaceTexture surfaceTexture) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1853365467")) {
            iSurgeon.surgeon$dispatch("1853365467", new Object[]{this, surfaceTexture, Boolean.FALSE});
            return;
        }
        a("onDrawFrame start");
        float[] fArr = this.f144c;
        surfaceTexture.getTransformMatrix(fArr);
        GLES20.glUseProgram(this.f145d);
        a("glUseProgram");
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.f146e);
        FloatBuffer floatBuffer = this.f142a;
        floatBuffer.position(0);
        GLES20.glVertexAttribPointer(this.f149h, 3, 5126, false, 20, (Buffer) this.f142a);
        a("glVertexAttribPointer maPosition");
        GLES20.glEnableVertexAttribArray(this.f149h);
        a("glEnableVertexAttribArray maPositionHandle");
        floatBuffer.position(3);
        GLES20.glVertexAttribPointer(this.f150i, 2, 5126, false, 20, (Buffer) this.f142a);
        a("glVertexAttribPointer maTextureHandle");
        GLES20.glEnableVertexAttribArray(this.f150i);
        a("glEnableVertexAttribArray maTextureHandle");
        GLES20.glUniformMatrix4fv(this.f148g, 1, false, fArr, 0);
        GLES20.glUniformMatrix4fv(this.f147f, 1, false, this.f143b, 0);
        GLES20.glDrawArrays(5, 0, 4);
        a("glDrawArrays");
        GLES20.glFinish();
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "715506334") ? ((Integer) iSurgeon.surgeon$dispatch("715506334", new Object[]{this})).intValue() : this.f146e;
    }

    public final int d(int i12, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "407836992")) {
            return ((Integer) iSurgeon.surgeon$dispatch("407836992", new Object[]{this, Integer.valueOf(i12), str})).intValue();
        }
        int iGlCreateShader = GLES20.glCreateShader(i12);
        a("glCreateShader type=" + i12);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        GLES20.glDeleteShader(iGlCreateShader);
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0041  */
    public final void e() {
        int iD;
        int iIntValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1882260144")) {
            iSurgeon.surgeon$dispatch("1882260144", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2140344510")) {
            iIntValue = ((Integer) iSurgeon2.surgeon$dispatch("2140344510", new Object[]{this, "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n", "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n"})).intValue();
        } else {
            int iD2 = d(35633, "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n");
            if (iD2 == 0 || (iD = d(35632, "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n")) == 0) {
                iIntValue = 0;
            } else {
                int iGlCreateProgram = GLES20.glCreateProgram();
                a("glCreateProgram");
                if (iGlCreateProgram == 0) {
                    iIntValue = 0;
                } else {
                    GLES20.glAttachShader(iGlCreateProgram, iD2);
                    a("glAttachShader");
                    GLES20.glAttachShader(iGlCreateProgram, iD);
                    a("glAttachShader");
                    GLES20.glLinkProgram(iGlCreateProgram);
                    int[] iArr = new int[1];
                    GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
                    if (iArr[0] != 1) {
                        GLES20.glDeleteProgram(iGlCreateProgram);
                        iIntValue = 0;
                    } else {
                        iIntValue = iGlCreateProgram;
                    }
                }
            }
        }
        this.f145d = iIntValue;
        if (iIntValue == 0) {
            throw new RuntimeException("failed creating program");
        }
        this.f149h = GLES20.glGetAttribLocation(iIntValue, "aPosition");
        a("glGetAttribLocation aPosition");
        if (this.f149h == -1) {
            throw new RuntimeException("Could not get attrib location for aPosition");
        }
        this.f150i = GLES20.glGetAttribLocation(this.f145d, "aTextureCoord");
        a("glGetAttribLocation aTextureCoord");
        if (this.f150i == -1) {
            throw new RuntimeException("Could not get attrib location for aTextureCoord");
        }
        this.f147f = GLES20.glGetUniformLocation(this.f145d, "uMVPMatrix");
        a("glGetUniformLocation uMVPMatrix");
        if (this.f147f == -1) {
            throw new RuntimeException("Could not get attrib location for uMVPMatrix");
        }
        this.f148g = GLES20.glGetUniformLocation(this.f145d, "uSTMatrix");
        a("glGetUniformLocation uSTMatrix");
        if (this.f148g == -1) {
            throw new RuntimeException("Could not get attrib location for uSTMatrix");
        }
        int[] iArr2 = new int[1];
        GLES20.glGenTextures(1, iArr2, 0);
        int i12 = iArr2[0];
        this.f146e = i12;
        GLES20.glBindTexture(36197, i12);
        a("glBindTexture mTextureID");
        GLES20.glTexParameterf(36197, 10241, 9728.0f);
        GLES20.glTexParameterf(36197, 10240, 9729.0f);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        a("glTexParameter");
        Matrix.setIdentityM(this.f143b, 0);
    }
}
