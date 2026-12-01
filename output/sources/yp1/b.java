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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MediaExtractor f74785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MediaCodec f74786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AtomicBoolean f74787c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Exception f74788d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f74789e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f74790f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public zp1.c f74791g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public zp1.d f74792h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Integer f74793i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Integer f74794j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f74795k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public zp1.b f74796l;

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
        boolean z12;
        int iDequeueOutputBuffer;
        zp1.b bVar;
        boolean z13;
        boolean z14;
        float f12;
        int i12;
        int i13;
        boolean z15;
        boolean z16;
        int iDequeueInputBuffer;
        Integer num;
        int i14 = 4;
        try {
            if (!this.f74790f.f74809m.await(5L, TimeUnit.SECONDS)) {
                this.f74788d = new TimeoutException("wait eglContext timeout!");
                return;
            }
            Surface surface = this.f74790f.f74810n;
            zp1.c cVar = new zp1.c();
            surface.getClass();
            cVar.f75617d = surface;
            EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
            cVar.f75614a = eGLDisplayEglGetDisplay;
            if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
                throw new RuntimeException("unable to get EGL14 display");
            }
            int[] iArr = new int[2];
            if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
                cVar.f75614a = null;
                throw new RuntimeException("unable to initialize EGL14");
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            if (!EGL14.eglChooseConfig(cVar.f75614a, new int[]{12324, 8, 12323, 8, 12322, 8, 12352, 4, 12610, 1, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
                throw new RuntimeException("unable to find RGB888+recordable ES2 EGL config");
            }
            cVar.f75615b = EGL14.eglCreateContext(cVar.f75614a, eGLConfigArr[0], EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
            boolean z17 = false;
            while (EGL14.eglGetError() != 12288) {
                z17 = true;
            }
            if (z17) {
                throw new RuntimeException("EGL error encountered (see log)");
            }
            if (cVar.f75615b == null) {
                throw new RuntimeException("null context");
            }
            cVar.f75616c = EGL14.eglCreateWindowSurface(cVar.f75614a, eGLConfigArr[0], cVar.f75617d, new int[]{12344}, 0);
            boolean z18 = false;
            while (EGL14.eglGetError() != 12288) {
                z18 = true;
            }
            if (z18) {
                throw new RuntimeException("EGL error encountered (see log)");
            }
            EGLSurface eGLSurface = cVar.f75616c;
            if (eGLSurface == null) {
                throw new RuntimeException("surface was null");
            }
            this.f74791g = cVar;
            if (!EGL14.eglMakeCurrent(cVar.f75614a, eGLSurface, eGLSurface, cVar.f75615b)) {
                throw new RuntimeException("eglMakeCurrent failed");
            }
            MediaFormat trackFormat = this.f74785a.getTrackFormat(this.f74789e);
            this.f74786b = MediaCodec.createDecoderByType(trackFormat.getString("mime"));
            zp1.d dVar = new zp1.d();
            this.f74792h = dVar;
            this.f74786b.configure(trackFormat, dVar.f75619b, (MediaCrypto) null, 0);
            this.f74786b.start();
            if (this.f74795k && (num = this.f74794j) != null && this.f74793i != null && num.intValue() > this.f74793i.intValue()) {
                int iIntValue = this.f74794j.intValue();
                int iIntValue2 = this.f74793i.intValue();
                zp1.b bVar2 = new zp1.b();
                bVar2.f75609a = iIntValue;
                bVar2.f75610b = iIntValue2;
                if (iIntValue <= iIntValue2) {
                    bVar2.f75611c = true;
                }
                this.f74796l = bVar2;
            }
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            boolean z19 = false;
            boolean z22 = false;
            int i15 = 0;
            int i16 = 0;
            long j12 = -1;
            while (!z19) {
                int i17 = -1;
                long j13 = 2500;
                if (!z22) {
                    int sampleTrackIndex = this.f74785a.getSampleTrackIndex();
                    if (sampleTrackIndex == this.f74789e) {
                        int iDequeueInputBuffer2 = this.f74786b.dequeueInputBuffer(2500L);
                        if (iDequeueInputBuffer2 >= 0) {
                            int sampleData = this.f74785a.readSampleData(this.f74786b.getInputBuffer(iDequeueInputBuffer2), 0);
                            if (sampleData < 0) {
                                this.f74786b.queueInputBuffer(iDequeueInputBuffer2, 0, 0, 0L, 4);
                                z19 = true;
                            } else {
                                this.f74786b.queueInputBuffer(iDequeueInputBuffer2, 0, sampleData, this.f74785a.getSampleTime(), 0);
                                this.f74785a.advance();
                            }
                        }
                    } else {
                        z16 = sampleTrackIndex == -1;
                        if (!z16 && (iDequeueInputBuffer = this.f74786b.dequeueInputBuffer(2500L)) >= 0) {
                            this.f74786b.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                            z12 = z19;
                            z22 = true;
                        }
                        while (true) {
                            if (!z12) {
                                iDequeueOutputBuffer = this.f74786b.dequeueOutputBuffer(bufferInfo, j13);
                                if (z22 || iDequeueOutputBuffer != i17) {
                                    i15 = 0;
                                } else {
                                    i15++;
                                    if (i15 > 10) {
                                    }
                                    z19 = true;
                                }
                                if (iDequeueOutputBuffer != i17) {
                                    if (iDequeueOutputBuffer == -2) {
                                        Objects.toString(this.f74786b.getOutputFormat());
                                    } else if (iDequeueOutputBuffer >= 0) {
                                        continue;
                                    } else if (bufferInfo.flags == i14) {
                                        this.f74786b.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                        z19 = true;
                                    } else {
                                        bVar = this.f74796l;
                                        if (bVar == null) {
                                            z13 = true;
                                        } else {
                                            if (bVar.f75611c) {
                                                z15 = false;
                                            } else if (i16 == 0) {
                                                bVar.f75613e++;
                                                z15 = false;
                                            } else {
                                                int i18 = bVar.f75610b;
                                                int i19 = bVar.f75609a;
                                                f12 = (i19 - i18) / i19;
                                                i12 = bVar.f75612d;
                                                i13 = bVar.f75613e + i12;
                                                if (Math.abs(((i12 + 1) / i13) - f12) < Math.abs((i12 / (i13 + 1)) - f12)) {
                                                    z15 = true;
                                                } else {
                                                    z15 = false;
                                                }
                                                if (z15) {
                                                    bVar.f75612d++;
                                                } else {
                                                    bVar.f75613e++;
                                                }
                                            }
                                            if (z15) {
                                                z13 = false;
                                            } else {
                                                z13 = true;
                                            }
                                        }
                                        i16++;
                                        this.f74786b.releaseOutputBuffer(iDequeueOutputBuffer, z13);
                                        if (z13) {
                                            try {
                                                this.f74792h.a();
                                                z14 = false;
                                            } catch (Exception e12) {
                                                e12.getMessage();
                                                z14 = true;
                                            }
                                            if (!z14) {
                                                if (j12 == -1) {
                                                    j12 = bufferInfo.presentationTimeUs;
                                                }
                                                zp1.d dVar2 = this.f74792h;
                                                e eVar = dVar2.f75622e;
                                                SurfaceTexture surfaceTexture = dVar2.f75618a;
                                                eVar.getClass();
                                                e.a("onDrawFrame start");
                                                float[] fArr = eVar.f75626c;
                                                surfaceTexture.getTransformMatrix(fArr);
                                                GLES20.glUseProgram(eVar.f75627d);
                                                e.a("glUseProgram");
                                                GLES20.glActiveTexture(33984);
                                                GLES20.glBindTexture(36197, eVar.f75628e);
                                                FloatBuffer floatBuffer = eVar.f75624a;
                                                floatBuffer.position(0);
                                                GLES20.glVertexAttribPointer(eVar.f75631h, 3, 5126, false, 20, (Buffer) eVar.f75624a);
                                                e.a("glVertexAttribPointer maPosition");
                                                GLES20.glEnableVertexAttribArray(eVar.f75631h);
                                                e.a("glEnableVertexAttribArray maPositionHandle");
                                                floatBuffer.position(3);
                                                GLES20.glVertexAttribPointer(eVar.f75632i, 2, 5126, false, 20, (Buffer) eVar.f75624a);
                                                e.a("glVertexAttribPointer maTextureHandle");
                                                GLES20.glEnableVertexAttribArray(eVar.f75632i);
                                                e.a("glEnableVertexAttribArray maTextureHandle");
                                                GLES20.glUniformMatrix4fv(eVar.f75630g, 1, false, fArr, 0);
                                                GLES20.glUniformMatrix4fv(eVar.f75629f, 1, false, eVar.f75625b, 0);
                                                i14 = 4;
                                                GLES20.glDrawArrays(5, 0, 4);
                                                e.a("glDrawArrays");
                                                GLES20.glFinish();
                                                long j14 = (bufferInfo.presentationTimeUs - j12) * 1000;
                                                zp1.c cVar2 = this.f74791g;
                                                EGLExt.eglPresentationTimeANDROID(cVar2.f75614a, cVar2.f75616c, j14);
                                                zp1.c cVar3 = this.f74791g;
                                                EGL14.eglSwapBuffers(cVar3.f75614a, cVar3.f75616c);
                                            }
                                        }
                                        i14 = 4;
                                    }
                                    i17 = -1;
                                    j13 = 2500;
                                }
                            }
                            z19 = z12;
                        }
                    }
                    if (!z16) {
                    }
                    while (true) {
                        if (!z12) {
                            iDequeueOutputBuffer = this.f74786b.dequeueOutputBuffer(bufferInfo, j13);
                            if (z22) {
                                i15 = 0;
                                if (iDequeueOutputBuffer != i17) {
                                    if (iDequeueOutputBuffer == -2) {
                                        Objects.toString(this.f74786b.getOutputFormat());
                                    } else if (iDequeueOutputBuffer >= 0) {
                                        continue;
                                    } else if (bufferInfo.flags == i14) {
                                        this.f74786b.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                    } else {
                                        bVar = this.f74796l;
                                        if (bVar == null) {
                                            z13 = true;
                                        } else {
                                            if (bVar.f75611c) {
                                                z15 = false;
                                            } else if (i16 == 0) {
                                                bVar.f75613e++;
                                                z15 = false;
                                            } else {
                                                int i110 = bVar.f75610b;
                                                int i111 = bVar.f75609a;
                                                f12 = (i111 - i110) / i111;
                                                i12 = bVar.f75612d;
                                                i13 = bVar.f75613e + i12;
                                                if (Math.abs(((i12 + 1) / i13) - f12) < Math.abs((i12 / (i13 + 1)) - f12)) {
                                                    z15 = true;
                                                } else {
                                                    z15 = false;
                                                }
                                                if (z15) {
                                                    bVar.f75612d++;
                                                } else {
                                                    bVar.f75613e++;
                                                }
                                            }
                                            if (z15) {
                                                z13 = false;
                                            } else {
                                                z13 = true;
                                            }
                                        }
                                        i16++;
                                        this.f74786b.releaseOutputBuffer(iDequeueOutputBuffer, z13);
                                        if (z13) {
                                            this.f74792h.a();
                                            z14 = false;
                                            if (!z14) {
                                                if (j12 == -1) {
                                                    j12 = bufferInfo.presentationTimeUs;
                                                }
                                                zp1.d dVar3 = this.f74792h;
                                                e eVar2 = dVar3.f75622e;
                                                SurfaceTexture surfaceTexture2 = dVar3.f75618a;
                                                eVar2.getClass();
                                                e.a("onDrawFrame start");
                                                float[] fArr2 = eVar2.f75626c;
                                                surfaceTexture2.getTransformMatrix(fArr2);
                                                GLES20.glUseProgram(eVar2.f75627d);
                                                e.a("glUseProgram");
                                                GLES20.glActiveTexture(33984);
                                                GLES20.glBindTexture(36197, eVar2.f75628e);
                                                FloatBuffer floatBuffer2 = eVar2.f75624a;
                                                floatBuffer2.position(0);
                                                GLES20.glVertexAttribPointer(eVar2.f75631h, 3, 5126, false, 20, (Buffer) eVar2.f75624a);
                                                e.a("glVertexAttribPointer maPosition");
                                                GLES20.glEnableVertexAttribArray(eVar2.f75631h);
                                                e.a("glEnableVertexAttribArray maPositionHandle");
                                                floatBuffer2.position(3);
                                                GLES20.glVertexAttribPointer(eVar2.f75632i, 2, 5126, false, 20, (Buffer) eVar2.f75624a);
                                                e.a("glVertexAttribPointer maTextureHandle");
                                                GLES20.glEnableVertexAttribArray(eVar2.f75632i);
                                                e.a("glEnableVertexAttribArray maTextureHandle");
                                                GLES20.glUniformMatrix4fv(eVar2.f75630g, 1, false, fArr2, 0);
                                                GLES20.glUniformMatrix4fv(eVar2.f75629f, 1, false, eVar2.f75625b, 0);
                                                i14 = 4;
                                                GLES20.glDrawArrays(5, 0, 4);
                                                e.a("glDrawArrays");
                                                GLES20.glFinish();
                                                long j15 = (bufferInfo.presentationTimeUs - j12) * 1000;
                                                zp1.c cVar4 = this.f74791g;
                                                EGLExt.eglPresentationTimeANDROID(cVar4.f75614a, cVar4.f75616c, j15);
                                                zp1.c cVar5 = this.f74791g;
                                                EGL14.eglSwapBuffers(cVar5.f75614a, cVar5.f75616c);
                                            }
                                        }
                                        i14 = 4;
                                    }
                                    i17 = -1;
                                    j13 = 2500;
                                }
                            } else {
                                i15 = 0;
                                if (iDequeueOutputBuffer != i17) {
                                    if (iDequeueOutputBuffer == -2) {
                                        Objects.toString(this.f74786b.getOutputFormat());
                                    } else if (iDequeueOutputBuffer >= 0) {
                                        continue;
                                    } else if (bufferInfo.flags == i14) {
                                        this.f74786b.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                    } else {
                                        bVar = this.f74796l;
                                        if (bVar == null) {
                                            z13 = true;
                                        } else {
                                            if (bVar.f75611c) {
                                                z15 = false;
                                            } else if (i16 == 0) {
                                                bVar.f75613e++;
                                                z15 = false;
                                            } else {
                                                int i112 = bVar.f75610b;
                                                int i113 = bVar.f75609a;
                                                f12 = (i113 - i112) / i113;
                                                i12 = bVar.f75612d;
                                                i13 = bVar.f75613e + i12;
                                                if (Math.abs(((i12 + 1) / i13) - f12) < Math.abs((i12 / (i13 + 1)) - f12)) {
                                                    z15 = true;
                                                } else {
                                                    z15 = false;
                                                }
                                                if (z15) {
                                                    bVar.f75612d++;
                                                } else {
                                                    bVar.f75613e++;
                                                }
                                            }
                                            if (z15) {
                                                z13 = false;
                                            } else {
                                                z13 = true;
                                            }
                                        }
                                        i16++;
                                        this.f74786b.releaseOutputBuffer(iDequeueOutputBuffer, z13);
                                        if (z13) {
                                            this.f74792h.a();
                                            z14 = false;
                                            if (!z14) {
                                                if (j12 == -1) {
                                                    j12 = bufferInfo.presentationTimeUs;
                                                }
                                                zp1.d dVar4 = this.f74792h;
                                                e eVar3 = dVar4.f75622e;
                                                SurfaceTexture surfaceTexture3 = dVar4.f75618a;
                                                eVar3.getClass();
                                                e.a("onDrawFrame start");
                                                float[] fArr3 = eVar3.f75626c;
                                                surfaceTexture3.getTransformMatrix(fArr3);
                                                GLES20.glUseProgram(eVar3.f75627d);
                                                e.a("glUseProgram");
                                                GLES20.glActiveTexture(33984);
                                                GLES20.glBindTexture(36197, eVar3.f75628e);
                                                FloatBuffer floatBuffer3 = eVar3.f75624a;
                                                floatBuffer3.position(0);
                                                GLES20.glVertexAttribPointer(eVar3.f75631h, 3, 5126, false, 20, (Buffer) eVar3.f75624a);
                                                e.a("glVertexAttribPointer maPosition");
                                                GLES20.glEnableVertexAttribArray(eVar3.f75631h);
                                                e.a("glEnableVertexAttribArray maPositionHandle");
                                                floatBuffer3.position(3);
                                                GLES20.glVertexAttribPointer(eVar3.f75632i, 2, 5126, false, 20, (Buffer) eVar3.f75624a);
                                                e.a("glVertexAttribPointer maTextureHandle");
                                                GLES20.glEnableVertexAttribArray(eVar3.f75632i);
                                                e.a("glEnableVertexAttribArray maTextureHandle");
                                                GLES20.glUniformMatrix4fv(eVar3.f75630g, 1, false, fArr3, 0);
                                                GLES20.glUniformMatrix4fv(eVar3.f75629f, 1, false, eVar3.f75625b, 0);
                                                i14 = 4;
                                                GLES20.glDrawArrays(5, 0, 4);
                                                e.a("glDrawArrays");
                                                GLES20.glFinish();
                                                long j16 = (bufferInfo.presentationTimeUs - j12) * 1000;
                                                zp1.c cVar6 = this.f74791g;
                                                EGLExt.eglPresentationTimeANDROID(cVar6.f75614a, cVar6.f75616c, j16);
                                                zp1.c cVar7 = this.f74791g;
                                                EGL14.eglSwapBuffers(cVar7.f75614a, cVar7.f75616c);
                                            }
                                        }
                                        i14 = 4;
                                    }
                                    i17 = -1;
                                    j13 = 2500;
                                }
                            }
                            z19 = true;
                        }
                        z19 = z12;
                    }
                }
                z12 = z19;
                while (true) {
                    if (!z12) {
                        iDequeueOutputBuffer = this.f74786b.dequeueOutputBuffer(bufferInfo, j13);
                        if (z22) {
                            i15 = 0;
                            if (iDequeueOutputBuffer != i17) {
                                if (iDequeueOutputBuffer == -2) {
                                    Objects.toString(this.f74786b.getOutputFormat());
                                } else if (iDequeueOutputBuffer >= 0) {
                                    continue;
                                } else if (bufferInfo.flags == i14) {
                                    this.f74786b.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                } else {
                                    bVar = this.f74796l;
                                    if (bVar == null) {
                                        z13 = true;
                                    } else {
                                        if (bVar.f75611c) {
                                            z15 = false;
                                        } else if (i16 == 0) {
                                            bVar.f75613e++;
                                            z15 = false;
                                        } else {
                                            int i114 = bVar.f75610b;
                                            int i115 = bVar.f75609a;
                                            f12 = (i115 - i114) / i115;
                                            i12 = bVar.f75612d;
                                            i13 = bVar.f75613e + i12;
                                            if (Math.abs(((i12 + 1) / i13) - f12) < Math.abs((i12 / (i13 + 1)) - f12)) {
                                                z15 = true;
                                            } else {
                                                z15 = false;
                                            }
                                            if (z15) {
                                                bVar.f75612d++;
                                            } else {
                                                bVar.f75613e++;
                                            }
                                        }
                                        if (z15) {
                                            z13 = false;
                                        } else {
                                            z13 = true;
                                        }
                                    }
                                    i16++;
                                    this.f74786b.releaseOutputBuffer(iDequeueOutputBuffer, z13);
                                    if (z13) {
                                        this.f74792h.a();
                                        z14 = false;
                                        if (!z14) {
                                            if (j12 == -1) {
                                                j12 = bufferInfo.presentationTimeUs;
                                            }
                                            zp1.d dVar5 = this.f74792h;
                                            e eVar4 = dVar5.f75622e;
                                            SurfaceTexture surfaceTexture4 = dVar5.f75618a;
                                            eVar4.getClass();
                                            e.a("onDrawFrame start");
                                            float[] fArr4 = eVar4.f75626c;
                                            surfaceTexture4.getTransformMatrix(fArr4);
                                            GLES20.glUseProgram(eVar4.f75627d);
                                            e.a("glUseProgram");
                                            GLES20.glActiveTexture(33984);
                                            GLES20.glBindTexture(36197, eVar4.f75628e);
                                            FloatBuffer floatBuffer4 = eVar4.f75624a;
                                            floatBuffer4.position(0);
                                            GLES20.glVertexAttribPointer(eVar4.f75631h, 3, 5126, false, 20, (Buffer) eVar4.f75624a);
                                            e.a("glVertexAttribPointer maPosition");
                                            GLES20.glEnableVertexAttribArray(eVar4.f75631h);
                                            e.a("glEnableVertexAttribArray maPositionHandle");
                                            floatBuffer4.position(3);
                                            GLES20.glVertexAttribPointer(eVar4.f75632i, 2, 5126, false, 20, (Buffer) eVar4.f75624a);
                                            e.a("glVertexAttribPointer maTextureHandle");
                                            GLES20.glEnableVertexAttribArray(eVar4.f75632i);
                                            e.a("glEnableVertexAttribArray maTextureHandle");
                                            GLES20.glUniformMatrix4fv(eVar4.f75630g, 1, false, fArr4, 0);
                                            GLES20.glUniformMatrix4fv(eVar4.f75629f, 1, false, eVar4.f75625b, 0);
                                            i14 = 4;
                                            GLES20.glDrawArrays(5, 0, 4);
                                            e.a("glDrawArrays");
                                            GLES20.glFinish();
                                            long j17 = (bufferInfo.presentationTimeUs - j12) * 1000;
                                            zp1.c cVar8 = this.f74791g;
                                            EGLExt.eglPresentationTimeANDROID(cVar8.f75614a, cVar8.f75616c, j17);
                                            zp1.c cVar9 = this.f74791g;
                                            EGL14.eglSwapBuffers(cVar9.f75614a, cVar9.f75616c);
                                        }
                                    }
                                    i14 = 4;
                                }
                                i17 = -1;
                                j13 = 2500;
                            }
                        } else {
                            i15 = 0;
                            if (iDequeueOutputBuffer != i17) {
                                if (iDequeueOutputBuffer == -2) {
                                    Objects.toString(this.f74786b.getOutputFormat());
                                } else if (iDequeueOutputBuffer >= 0) {
                                    continue;
                                } else if (bufferInfo.flags == i14) {
                                    this.f74786b.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                } else {
                                    bVar = this.f74796l;
                                    if (bVar == null) {
                                        z13 = true;
                                    } else {
                                        if (bVar.f75611c) {
                                            z15 = false;
                                        } else if (i16 == 0) {
                                            bVar.f75613e++;
                                            z15 = false;
                                        } else {
                                            int i116 = bVar.f75610b;
                                            int i117 = bVar.f75609a;
                                            f12 = (i117 - i116) / i117;
                                            i12 = bVar.f75612d;
                                            i13 = bVar.f75613e + i12;
                                            if (Math.abs(((i12 + 1) / i13) - f12) < Math.abs((i12 / (i13 + 1)) - f12)) {
                                                z15 = true;
                                            } else {
                                                z15 = false;
                                            }
                                            if (z15) {
                                                bVar.f75612d++;
                                            } else {
                                                bVar.f75613e++;
                                            }
                                        }
                                        if (z15) {
                                            z13 = false;
                                        } else {
                                            z13 = true;
                                        }
                                    }
                                    i16++;
                                    this.f74786b.releaseOutputBuffer(iDequeueOutputBuffer, z13);
                                    if (z13) {
                                        this.f74792h.a();
                                        z14 = false;
                                        if (!z14) {
                                            if (j12 == -1) {
                                                j12 = bufferInfo.presentationTimeUs;
                                            }
                                            zp1.d dVar6 = this.f74792h;
                                            e eVar5 = dVar6.f75622e;
                                            SurfaceTexture surfaceTexture5 = dVar6.f75618a;
                                            eVar5.getClass();
                                            e.a("onDrawFrame start");
                                            float[] fArr5 = eVar5.f75626c;
                                            surfaceTexture5.getTransformMatrix(fArr5);
                                            GLES20.glUseProgram(eVar5.f75627d);
                                            e.a("glUseProgram");
                                            GLES20.glActiveTexture(33984);
                                            GLES20.glBindTexture(36197, eVar5.f75628e);
                                            FloatBuffer floatBuffer5 = eVar5.f75624a;
                                            floatBuffer5.position(0);
                                            GLES20.glVertexAttribPointer(eVar5.f75631h, 3, 5126, false, 20, (Buffer) eVar5.f75624a);
                                            e.a("glVertexAttribPointer maPosition");
                                            GLES20.glEnableVertexAttribArray(eVar5.f75631h);
                                            e.a("glEnableVertexAttribArray maPositionHandle");
                                            floatBuffer5.position(3);
                                            GLES20.glVertexAttribPointer(eVar5.f75632i, 2, 5126, false, 20, (Buffer) eVar5.f75624a);
                                            e.a("glVertexAttribPointer maTextureHandle");
                                            GLES20.glEnableVertexAttribArray(eVar5.f75632i);
                                            e.a("glEnableVertexAttribArray maTextureHandle");
                                            GLES20.glUniformMatrix4fv(eVar5.f75630g, 1, false, fArr5, 0);
                                            GLES20.glUniformMatrix4fv(eVar5.f75629f, 1, false, eVar5.f75625b, 0);
                                            i14 = 4;
                                            GLES20.glDrawArrays(5, 0, 4);
                                            e.a("glDrawArrays");
                                            GLES20.glFinish();
                                            long j18 = (bufferInfo.presentationTimeUs - j12) * 1000;
                                            zp1.c cVar10 = this.f74791g;
                                            EGLExt.eglPresentationTimeANDROID(cVar10.f75614a, cVar10.f75616c, j18);
                                            zp1.c cVar11 = this.f74791g;
                                            EGL14.eglSwapBuffers(cVar11.f75614a, cVar11.f75616c);
                                        }
                                    }
                                    i14 = 4;
                                }
                                i17 = -1;
                                j13 = 2500;
                            }
                        }
                        z19 = true;
                    }
                    z19 = z12;
                }
            }
            this.f74787c.set(true);
        } catch (InterruptedException e13) {
            this.f74788d = e13;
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
            zp1.c cVar = this.f74791g;
            if (cVar != null) {
                cVar.a();
            }
            zp1.d dVar = this.f74792h;
            if (dVar != null) {
                dVar.b();
            }
            try {
                if (this.f74786b != null) {
                }
            } catch (Exception e12) {
                e = e12;
                exc = this.f74788d;
                if (exc != null) {
                    e = exc;
                }
                this.f74788d = e;
            }
        } catch (Exception e13) {
            this.f74788d = e13;
            if (this.f74791g != null) {
                this.f74791g.a();
            }
            zp1.d dVar2 = this.f74792h;
            if (dVar2 != null) {
                dVar2.b();
            }
            try {
                if (this.f74786b != null) {
                }
            } catch (Exception e14) {
                e = e14;
                exc = this.f74788d;
                if (exc != null) {
                    e = exc;
                }
                this.f74788d = e;
            }
        } finally {
            zp1.c cVar2 = this.f74791g;
            if (cVar2 != null) {
                cVar2.a();
            }
            zp1.d dVar3 = this.f74792h;
            if (dVar3 != null) {
                dVar3.b();
            }
            try {
                MediaCodec mediaCodec = this.f74786b;
                if (mediaCodec != null) {
                    mediaCodec.stop();
                    this.f74786b.release();
                }
            } catch (Exception e15) {
                e = e15;
                Exception exc2 = this.f74788d;
                if (exc2 != null) {
                    e = exc2;
                }
                this.f74788d = e;
            }
        }
    }
}
