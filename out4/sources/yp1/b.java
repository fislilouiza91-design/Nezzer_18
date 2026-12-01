package yp1;

import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.view.Surface;
import java.io.IOException;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import zp1.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends Thread {
    public MediaExtractor a;
    public MediaCodec b;
    public AtomicBoolean c;
    public Exception d;
    public int e;
    public c f;
    public zp1.c g;
    public zp1.d h;
    public Integer i;
    public Integer j;
    public boolean k;
    public zp1.b l;

    /* JADX WARN: Code duplicated, block: B:100:0x0217  */
    /* JADX WARN: Code duplicated, block: B:101:0x0219  */
    /* JADX WARN: Code duplicated, block: B:111:0x0235  */
    /* JADX WARN: Code duplicated, block: B:136:0x0223 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x01ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:0x01ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x01c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:149:0x0231 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:0x02df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x0195  */
    /* JADX WARN: Code duplicated, block: B:70:0x019d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:74:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:80:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:89:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:90:0x01d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:92:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:94:0x0203  */
    /* JADX WARN: Code duplicated, block: B:95:0x0205  */
    /* JADX WARN: Code duplicated, block: B:97:0x0208  */
    /* JADX WARN: Code duplicated, block: B:98:0x020f  */
    public final void a() throws IOException {
        boolean z;
        int iDequeueOutputBuffer;
        zp1.b bVar;
        boolean z2;
        boolean z3;
        float f;
        int i;
        int i2;
        boolean z4;
        boolean z5;
        int iDequeueInputBuffer;
        Integer num;
        int i3 = 4;
        try {
            if (!this.f.m.await(5L, TimeUnit.SECONDS)) {
                this.d = new TimeoutException("wait eglContext timeout!");
                return;
            }
            Surface surface = this.f.n;
            zp1.c cVar = new zp1.c();
            surface.getClass();
            cVar.d = surface;
            EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
            cVar.a = eGLDisplayEglGetDisplay;
            if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
                throw new RuntimeException("unable to get EGL14 display");
            }
            int[] iArr = new int[2];
            if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
                cVar.a = null;
                throw new RuntimeException("unable to initialize EGL14");
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            if (!EGL14.eglChooseConfig(cVar.a, new int[]{12324, 8, 12323, 8, 12322, 8, 12352, 4, 12610, 1, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
                throw new RuntimeException("unable to find RGB888+recordable ES2 EGL config");
            }
            cVar.b = EGL14.eglCreateContext(cVar.a, eGLConfigArr[0], EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
            boolean z6 = false;
            while (EGL14.eglGetError() != 12288) {
                z6 = true;
            }
            if (z6) {
                throw new RuntimeException("EGL error encountered (see log)");
            }
            if (cVar.b == null) {
                throw new RuntimeException("null context");
            }
            cVar.c = EGL14.eglCreateWindowSurface(cVar.a, eGLConfigArr[0], cVar.d, new int[]{12344}, 0);
            boolean z7 = false;
            while (EGL14.eglGetError() != 12288) {
                z7 = true;
            }
            if (z7) {
                throw new RuntimeException("EGL error encountered (see log)");
            }
            EGLSurface eGLSurface = cVar.c;
            if (eGLSurface == null) {
                throw new RuntimeException("surface was null");
            }
            this.g = cVar;
            if (!EGL14.eglMakeCurrent(cVar.a, eGLSurface, eGLSurface, cVar.b)) {
                throw new RuntimeException("eglMakeCurrent failed");
            }
            MediaFormat trackFormat = this.a.getTrackFormat(this.e);
            this.b = MediaCodec.createDecoderByType(trackFormat.getString("mime"));
            zp1.d dVar = new zp1.d();
            this.h = dVar;
            this.b.configure(trackFormat, dVar.b, (MediaCrypto) null, 0);
            this.b.start();
            if (this.k && (num = this.j) != null && this.i != null && num.intValue() > this.i.intValue()) {
                int iIntValue = this.j.intValue();
                int iIntValue2 = this.i.intValue();
                zp1.b bVar2 = new zp1.b();
                bVar2.a = iIntValue;
                bVar2.b = iIntValue2;
                if (iIntValue <= iIntValue2) {
                    bVar2.c = true;
                }
                this.l = bVar2;
            }
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            boolean z8 = false;
            boolean z9 = false;
            int i4 = 0;
            int i5 = 0;
            long j = -1;
            while (!z8) {
                int i6 = -1;
                long j2 = 2500;
                if (!z9) {
                    int sampleTrackIndex = this.a.getSampleTrackIndex();
                    if (sampleTrackIndex == this.e) {
                        int iDequeueInputBuffer2 = this.b.dequeueInputBuffer(2500L);
                        if (iDequeueInputBuffer2 >= 0) {
                            int sampleData = this.a.readSampleData(this.b.getInputBuffer(iDequeueInputBuffer2), 0);
                            if (sampleData < 0) {
                                this.b.queueInputBuffer(iDequeueInputBuffer2, 0, 0, 0L, 4);
                                z8 = true;
                            } else {
                                this.b.queueInputBuffer(iDequeueInputBuffer2, 0, sampleData, this.a.getSampleTime(), 0);
                                this.a.advance();
                            }
                        }
                    } else {
                        z5 = sampleTrackIndex == -1;
                        if (!z5 && (iDequeueInputBuffer = this.b.dequeueInputBuffer(2500L)) >= 0) {
                            this.b.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                            z = z8;
                            z9 = true;
                        }
                        while (true) {
                            if (!z) {
                                iDequeueOutputBuffer = this.b.dequeueOutputBuffer(bufferInfo, j2);
                                if (z9 || iDequeueOutputBuffer != i6) {
                                    i4 = 0;
                                } else {
                                    i4++;
                                    if (i4 > 10) {
                                    }
                                    z8 = true;
                                }
                                if (iDequeueOutputBuffer != i6) {
                                    if (iDequeueOutputBuffer == -2) {
                                        Objects.toString(this.b.getOutputFormat());
                                    } else if (iDequeueOutputBuffer >= 0) {
                                        continue;
                                    } else if (bufferInfo.flags == i3) {
                                        this.b.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                        z8 = true;
                                    } else {
                                        bVar = this.l;
                                        if (bVar == null) {
                                            z2 = true;
                                        } else {
                                            if (bVar.c) {
                                                z4 = false;
                                            } else if (i5 == 0) {
                                                bVar.e++;
                                                z4 = false;
                                            } else {
                                                int i7 = bVar.b;
                                                int i8 = bVar.a;
                                                f = (i8 - i7) / i8;
                                                i = bVar.d;
                                                i2 = bVar.e + i;
                                                if (Math.abs(((i + 1) / i2) - f) < Math.abs((i / (i2 + 1)) - f)) {
                                                    z4 = true;
                                                } else {
                                                    z4 = false;
                                                }
                                                if (z4) {
                                                    bVar.d++;
                                                } else {
                                                    bVar.e++;
                                                }
                                            }
                                            if (z4) {
                                                z2 = false;
                                            } else {
                                                z2 = true;
                                            }
                                        }
                                        i5++;
                                        this.b.releaseOutputBuffer(iDequeueOutputBuffer, z2);
                                        if (z2) {
                                            try {
                                                this.h.a();
                                                z3 = false;
                                            } catch (Exception e) {
                                                e.getMessage();
                                                z3 = true;
                                            }
                                            if (!z3) {
                                                if (j == -1) {
                                                    j = bufferInfo.presentationTimeUs;
                                                }
                                                zp1.d dVar2 = this.h;
                                                e eVar = dVar2.e;
                                                SurfaceTexture surfaceTexture = dVar2.a;
                                                eVar.getClass();
                                                e.a("onDrawFrame start");
                                                float[] fArr = eVar.c;
                                                surfaceTexture.getTransformMatrix(fArr);
                                                GLES20.glUseProgram(eVar.d);
                                                e.a("glUseProgram");
                                                GLES20.glActiveTexture(33984);
                                                GLES20.glBindTexture(36197, eVar.e);
                                                FloatBuffer floatBuffer = eVar.a;
                                                floatBuffer.position(0);
                                                GLES20.glVertexAttribPointer(eVar.h, 3, 5126, false, 20, (Buffer) eVar.a);
                                                e.a("glVertexAttribPointer maPosition");
                                                GLES20.glEnableVertexAttribArray(eVar.h);
                                                e.a("glEnableVertexAttribArray maPositionHandle");
                                                floatBuffer.position(3);
                                                GLES20.glVertexAttribPointer(eVar.i, 2, 5126, false, 20, (Buffer) eVar.a);
                                                e.a("glVertexAttribPointer maTextureHandle");
                                                GLES20.glEnableVertexAttribArray(eVar.i);
                                                e.a("glEnableVertexAttribArray maTextureHandle");
                                                GLES20.glUniformMatrix4fv(eVar.g, 1, false, fArr, 0);
                                                GLES20.glUniformMatrix4fv(eVar.f, 1, false, eVar.b, 0);
                                                i3 = 4;
                                                GLES20.glDrawArrays(5, 0, 4);
                                                e.a("glDrawArrays");
                                                GLES20.glFinish();
                                                long j3 = (bufferInfo.presentationTimeUs - j) * 1000;
                                                zp1.c cVar2 = this.g;
                                                EGLExt.eglPresentationTimeANDROID(cVar2.a, cVar2.c, j3);
                                                zp1.c cVar3 = this.g;
                                                EGL14.eglSwapBuffers(cVar3.a, cVar3.c);
                                            }
                                        }
                                        i3 = 4;
                                    }
                                    i6 = -1;
                                    j2 = 2500;
                                }
                            }
                            z8 = z;
                        }
                    }
                    if (!z5) {
                    }
                    while (true) {
                        if (!z) {
                            iDequeueOutputBuffer = this.b.dequeueOutputBuffer(bufferInfo, j2);
                            if (z9) {
                                i4 = 0;
                                if (iDequeueOutputBuffer != i6) {
                                    if (iDequeueOutputBuffer == -2) {
                                        Objects.toString(this.b.getOutputFormat());
                                    } else if (iDequeueOutputBuffer >= 0) {
                                        continue;
                                    } else if (bufferInfo.flags == i3) {
                                        this.b.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                    } else {
                                        bVar = this.l;
                                        if (bVar == null) {
                                            z2 = true;
                                        } else {
                                            if (bVar.c) {
                                                z4 = false;
                                            } else if (i5 == 0) {
                                                bVar.e++;
                                                z4 = false;
                                            } else {
                                                int i9 = bVar.b;
                                                int i10 = bVar.a;
                                                f = (i10 - i9) / i10;
                                                i = bVar.d;
                                                i2 = bVar.e + i;
                                                if (Math.abs(((i + 1) / i2) - f) < Math.abs((i / (i2 + 1)) - f)) {
                                                    z4 = true;
                                                } else {
                                                    z4 = false;
                                                }
                                                if (z4) {
                                                    bVar.d++;
                                                } else {
                                                    bVar.e++;
                                                }
                                            }
                                            if (z4) {
                                                z2 = false;
                                            } else {
                                                z2 = true;
                                            }
                                        }
                                        i5++;
                                        this.b.releaseOutputBuffer(iDequeueOutputBuffer, z2);
                                        if (z2) {
                                            this.h.a();
                                            z3 = false;
                                            if (!z3) {
                                                if (j == -1) {
                                                    j = bufferInfo.presentationTimeUs;
                                                }
                                                zp1.d dVar3 = this.h;
                                                e eVar2 = dVar3.e;
                                                SurfaceTexture surfaceTexture2 = dVar3.a;
                                                eVar2.getClass();
                                                e.a("onDrawFrame start");
                                                float[] fArr2 = eVar2.c;
                                                surfaceTexture2.getTransformMatrix(fArr2);
                                                GLES20.glUseProgram(eVar2.d);
                                                e.a("glUseProgram");
                                                GLES20.glActiveTexture(33984);
                                                GLES20.glBindTexture(36197, eVar2.e);
                                                FloatBuffer floatBuffer2 = eVar2.a;
                                                floatBuffer2.position(0);
                                                GLES20.glVertexAttribPointer(eVar2.h, 3, 5126, false, 20, (Buffer) eVar2.a);
                                                e.a("glVertexAttribPointer maPosition");
                                                GLES20.glEnableVertexAttribArray(eVar2.h);
                                                e.a("glEnableVertexAttribArray maPositionHandle");
                                                floatBuffer2.position(3);
                                                GLES20.glVertexAttribPointer(eVar2.i, 2, 5126, false, 20, (Buffer) eVar2.a);
                                                e.a("glVertexAttribPointer maTextureHandle");
                                                GLES20.glEnableVertexAttribArray(eVar2.i);
                                                e.a("glEnableVertexAttribArray maTextureHandle");
                                                GLES20.glUniformMatrix4fv(eVar2.g, 1, false, fArr2, 0);
                                                GLES20.glUniformMatrix4fv(eVar2.f, 1, false, eVar2.b, 0);
                                                i3 = 4;
                                                GLES20.glDrawArrays(5, 0, 4);
                                                e.a("glDrawArrays");
                                                GLES20.glFinish();
                                                long j4 = (bufferInfo.presentationTimeUs - j) * 1000;
                                                zp1.c cVar4 = this.g;
                                                EGLExt.eglPresentationTimeANDROID(cVar4.a, cVar4.c, j4);
                                                zp1.c cVar5 = this.g;
                                                EGL14.eglSwapBuffers(cVar5.a, cVar5.c);
                                            }
                                        }
                                        i3 = 4;
                                    }
                                    i6 = -1;
                                    j2 = 2500;
                                }
                            } else {
                                i4 = 0;
                                if (iDequeueOutputBuffer != i6) {
                                    if (iDequeueOutputBuffer == -2) {
                                        Objects.toString(this.b.getOutputFormat());
                                    } else if (iDequeueOutputBuffer >= 0) {
                                        continue;
                                    } else if (bufferInfo.flags == i3) {
                                        this.b.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                    } else {
                                        bVar = this.l;
                                        if (bVar == null) {
                                            z2 = true;
                                        } else {
                                            if (bVar.c) {
                                                z4 = false;
                                            } else if (i5 == 0) {
                                                bVar.e++;
                                                z4 = false;
                                            } else {
                                                int i11 = bVar.b;
                                                int i12 = bVar.a;
                                                f = (i12 - i11) / i12;
                                                i = bVar.d;
                                                i2 = bVar.e + i;
                                                if (Math.abs(((i + 1) / i2) - f) < Math.abs((i / (i2 + 1)) - f)) {
                                                    z4 = true;
                                                } else {
                                                    z4 = false;
                                                }
                                                if (z4) {
                                                    bVar.d++;
                                                } else {
                                                    bVar.e++;
                                                }
                                            }
                                            if (z4) {
                                                z2 = false;
                                            } else {
                                                z2 = true;
                                            }
                                        }
                                        i5++;
                                        this.b.releaseOutputBuffer(iDequeueOutputBuffer, z2);
                                        if (z2) {
                                            this.h.a();
                                            z3 = false;
                                            if (!z3) {
                                                if (j == -1) {
                                                    j = bufferInfo.presentationTimeUs;
                                                }
                                                zp1.d dVar4 = this.h;
                                                e eVar3 = dVar4.e;
                                                SurfaceTexture surfaceTexture3 = dVar4.a;
                                                eVar3.getClass();
                                                e.a("onDrawFrame start");
                                                float[] fArr3 = eVar3.c;
                                                surfaceTexture3.getTransformMatrix(fArr3);
                                                GLES20.glUseProgram(eVar3.d);
                                                e.a("glUseProgram");
                                                GLES20.glActiveTexture(33984);
                                                GLES20.glBindTexture(36197, eVar3.e);
                                                FloatBuffer floatBuffer3 = eVar3.a;
                                                floatBuffer3.position(0);
                                                GLES20.glVertexAttribPointer(eVar3.h, 3, 5126, false, 20, (Buffer) eVar3.a);
                                                e.a("glVertexAttribPointer maPosition");
                                                GLES20.glEnableVertexAttribArray(eVar3.h);
                                                e.a("glEnableVertexAttribArray maPositionHandle");
                                                floatBuffer3.position(3);
                                                GLES20.glVertexAttribPointer(eVar3.i, 2, 5126, false, 20, (Buffer) eVar3.a);
                                                e.a("glVertexAttribPointer maTextureHandle");
                                                GLES20.glEnableVertexAttribArray(eVar3.i);
                                                e.a("glEnableVertexAttribArray maTextureHandle");
                                                GLES20.glUniformMatrix4fv(eVar3.g, 1, false, fArr3, 0);
                                                GLES20.glUniformMatrix4fv(eVar3.f, 1, false, eVar3.b, 0);
                                                i3 = 4;
                                                GLES20.glDrawArrays(5, 0, 4);
                                                e.a("glDrawArrays");
                                                GLES20.glFinish();
                                                long j5 = (bufferInfo.presentationTimeUs - j) * 1000;
                                                zp1.c cVar6 = this.g;
                                                EGLExt.eglPresentationTimeANDROID(cVar6.a, cVar6.c, j5);
                                                zp1.c cVar7 = this.g;
                                                EGL14.eglSwapBuffers(cVar7.a, cVar7.c);
                                            }
                                        }
                                        i3 = 4;
                                    }
                                    i6 = -1;
                                    j2 = 2500;
                                }
                            }
                            z8 = true;
                        }
                        z8 = z;
                    }
                }
                z = z8;
                while (true) {
                    if (!z) {
                        iDequeueOutputBuffer = this.b.dequeueOutputBuffer(bufferInfo, j2);
                        if (z9) {
                            i4 = 0;
                            if (iDequeueOutputBuffer != i6) {
                                if (iDequeueOutputBuffer == -2) {
                                    Objects.toString(this.b.getOutputFormat());
                                } else if (iDequeueOutputBuffer >= 0) {
                                    continue;
                                } else if (bufferInfo.flags == i3) {
                                    this.b.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                } else {
                                    bVar = this.l;
                                    if (bVar == null) {
                                        z2 = true;
                                    } else {
                                        if (bVar.c) {
                                            z4 = false;
                                        } else if (i5 == 0) {
                                            bVar.e++;
                                            z4 = false;
                                        } else {
                                            int i13 = bVar.b;
                                            int i14 = bVar.a;
                                            f = (i14 - i13) / i14;
                                            i = bVar.d;
                                            i2 = bVar.e + i;
                                            if (Math.abs(((i + 1) / i2) - f) < Math.abs((i / (i2 + 1)) - f)) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            if (z4) {
                                                bVar.d++;
                                            } else {
                                                bVar.e++;
                                            }
                                        }
                                        if (z4) {
                                            z2 = false;
                                        } else {
                                            z2 = true;
                                        }
                                    }
                                    i5++;
                                    this.b.releaseOutputBuffer(iDequeueOutputBuffer, z2);
                                    if (z2) {
                                        this.h.a();
                                        z3 = false;
                                        if (!z3) {
                                            if (j == -1) {
                                                j = bufferInfo.presentationTimeUs;
                                            }
                                            zp1.d dVar5 = this.h;
                                            e eVar4 = dVar5.e;
                                            SurfaceTexture surfaceTexture4 = dVar5.a;
                                            eVar4.getClass();
                                            e.a("onDrawFrame start");
                                            float[] fArr4 = eVar4.c;
                                            surfaceTexture4.getTransformMatrix(fArr4);
                                            GLES20.glUseProgram(eVar4.d);
                                            e.a("glUseProgram");
                                            GLES20.glActiveTexture(33984);
                                            GLES20.glBindTexture(36197, eVar4.e);
                                            FloatBuffer floatBuffer4 = eVar4.a;
                                            floatBuffer4.position(0);
                                            GLES20.glVertexAttribPointer(eVar4.h, 3, 5126, false, 20, (Buffer) eVar4.a);
                                            e.a("glVertexAttribPointer maPosition");
                                            GLES20.glEnableVertexAttribArray(eVar4.h);
                                            e.a("glEnableVertexAttribArray maPositionHandle");
                                            floatBuffer4.position(3);
                                            GLES20.glVertexAttribPointer(eVar4.i, 2, 5126, false, 20, (Buffer) eVar4.a);
                                            e.a("glVertexAttribPointer maTextureHandle");
                                            GLES20.glEnableVertexAttribArray(eVar4.i);
                                            e.a("glEnableVertexAttribArray maTextureHandle");
                                            GLES20.glUniformMatrix4fv(eVar4.g, 1, false, fArr4, 0);
                                            GLES20.glUniformMatrix4fv(eVar4.f, 1, false, eVar4.b, 0);
                                            i3 = 4;
                                            GLES20.glDrawArrays(5, 0, 4);
                                            e.a("glDrawArrays");
                                            GLES20.glFinish();
                                            long j6 = (bufferInfo.presentationTimeUs - j) * 1000;
                                            zp1.c cVar8 = this.g;
                                            EGLExt.eglPresentationTimeANDROID(cVar8.a, cVar8.c, j6);
                                            zp1.c cVar9 = this.g;
                                            EGL14.eglSwapBuffers(cVar9.a, cVar9.c);
                                        }
                                    }
                                    i3 = 4;
                                }
                                i6 = -1;
                                j2 = 2500;
                            }
                        } else {
                            i4 = 0;
                            if (iDequeueOutputBuffer != i6) {
                                if (iDequeueOutputBuffer == -2) {
                                    Objects.toString(this.b.getOutputFormat());
                                } else if (iDequeueOutputBuffer >= 0) {
                                    continue;
                                } else if (bufferInfo.flags == i3) {
                                    this.b.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                } else {
                                    bVar = this.l;
                                    if (bVar == null) {
                                        z2 = true;
                                    } else {
                                        if (bVar.c) {
                                            z4 = false;
                                        } else if (i5 == 0) {
                                            bVar.e++;
                                            z4 = false;
                                        } else {
                                            int i15 = bVar.b;
                                            int i16 = bVar.a;
                                            f = (i16 - i15) / i16;
                                            i = bVar.d;
                                            i2 = bVar.e + i;
                                            if (Math.abs(((i + 1) / i2) - f) < Math.abs((i / (i2 + 1)) - f)) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            if (z4) {
                                                bVar.d++;
                                            } else {
                                                bVar.e++;
                                            }
                                        }
                                        if (z4) {
                                            z2 = false;
                                        } else {
                                            z2 = true;
                                        }
                                    }
                                    i5++;
                                    this.b.releaseOutputBuffer(iDequeueOutputBuffer, z2);
                                    if (z2) {
                                        this.h.a();
                                        z3 = false;
                                        if (!z3) {
                                            if (j == -1) {
                                                j = bufferInfo.presentationTimeUs;
                                            }
                                            zp1.d dVar6 = this.h;
                                            e eVar5 = dVar6.e;
                                            SurfaceTexture surfaceTexture5 = dVar6.a;
                                            eVar5.getClass();
                                            e.a("onDrawFrame start");
                                            float[] fArr5 = eVar5.c;
                                            surfaceTexture5.getTransformMatrix(fArr5);
                                            GLES20.glUseProgram(eVar5.d);
                                            e.a("glUseProgram");
                                            GLES20.glActiveTexture(33984);
                                            GLES20.glBindTexture(36197, eVar5.e);
                                            FloatBuffer floatBuffer5 = eVar5.a;
                                            floatBuffer5.position(0);
                                            GLES20.glVertexAttribPointer(eVar5.h, 3, 5126, false, 20, (Buffer) eVar5.a);
                                            e.a("glVertexAttribPointer maPosition");
                                            GLES20.glEnableVertexAttribArray(eVar5.h);
                                            e.a("glEnableVertexAttribArray maPositionHandle");
                                            floatBuffer5.position(3);
                                            GLES20.glVertexAttribPointer(eVar5.i, 2, 5126, false, 20, (Buffer) eVar5.a);
                                            e.a("glVertexAttribPointer maTextureHandle");
                                            GLES20.glEnableVertexAttribArray(eVar5.i);
                                            e.a("glEnableVertexAttribArray maTextureHandle");
                                            GLES20.glUniformMatrix4fv(eVar5.g, 1, false, fArr5, 0);
                                            GLES20.glUniformMatrix4fv(eVar5.f, 1, false, eVar5.b, 0);
                                            i3 = 4;
                                            GLES20.glDrawArrays(5, 0, 4);
                                            e.a("glDrawArrays");
                                            GLES20.glFinish();
                                            long j7 = (bufferInfo.presentationTimeUs - j) * 1000;
                                            zp1.c cVar10 = this.g;
                                            EGLExt.eglPresentationTimeANDROID(cVar10.a, cVar10.c, j7);
                                            zp1.c cVar11 = this.g;
                                            EGL14.eglSwapBuffers(cVar11.a, cVar11.c);
                                        }
                                    }
                                    i3 = 4;
                                }
                                i6 = -1;
                                j2 = 2500;
                            }
                        }
                        z8 = true;
                    }
                    z8 = z;
                }
            }
            this.c.set(true);
        } catch (InterruptedException e2) {
            this.d = e2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0027 A[PHI: r1
      0x0027: PHI (r1v8 java.lang.Exception) = (r1v7 java.lang.Exception), (r1v9 java.lang.Exception) binds: [B:36:0x0050, B:16:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Exception exc;
        super.run();
        try {
            a();
            zp1.c cVar = this.g;
            if (cVar != null) {
                cVar.a();
            }
            zp1.d dVar = this.h;
            if (dVar != null) {
                dVar.b();
            }
            try {
                if (this.b != null) {
                }
            } catch (Exception e) {
                e = e;
                exc = this.d;
                if (exc != null) {
                    e = exc;
                }
                this.d = e;
            }
        } catch (Exception e2) {
            this.d = e2;
            if (this.g != null) {
                this.g.a();
            }
            zp1.d dVar2 = this.h;
            if (dVar2 != null) {
                dVar2.b();
            }
            try {
                if (this.b != null) {
                }
            } catch (Exception e3) {
                e = e3;
                exc = this.d;
                if (exc != null) {
                    e = exc;
                }
                this.d = e;
            }
        } finally {
            zp1.c cVar2 = this.g;
            if (cVar2 != null) {
                cVar2.a();
            }
            zp1.d dVar3 = this.h;
            if (dVar3 != null) {
                dVar3.b();
            }
            try {
                MediaCodec mediaCodec = this.b;
                if (mediaCodec != null) {
                    mediaCodec.stop();
                    this.b.release();
                }
            } catch (Exception e4) {
                e = e4;
                Exception exc2 = this.d;
                if (exc2 != null) {
                    e = exc2;
                }
                this.d = e;
            }
        }
    }
}
