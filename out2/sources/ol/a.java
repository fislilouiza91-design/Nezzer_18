package ol;

import androidx.core.app.q;
import com.alibaba.sdk.android.media.upload.Upload$UploadImpl;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements Cloneable {
    public final byte[] a;
    public final int b;
    public final C0174a c;
    public final int d;
    public String e;

    /* JADX INFO: renamed from: ol.a$a, reason: collision with other inner class name */
    public class C0174a {
        public final com.alibaba.sdk.android.media.upload.e a;
        public final l b;
        public final int c;
        public final boolean d;

        /* JADX WARN: Multi-variable type inference failed */
        public C0174a(l lVar, int i) {
            boolean z = false;
            this.d = false;
            this.b = lVar;
            this.c = i;
            com.alibaba.sdk.android.media.upload.e eVar = lVar instanceof com.alibaba.sdk.android.media.upload.e ? (com.alibaba.sdk.android.media.upload.e) lVar : null;
            this.a = eVar;
            if (i < 0) {
                this.d = false;
            }
            if (eVar != null) {
                ml.a[] aVarArr = eVar.h;
                if (aVarArr != null && aVarArr.length > 1) {
                    z = true;
                }
                this.d = z;
            }
        }
    }

    public a(byte[] bArr, l lVar, int i) {
        int length = bArr.length;
        if (bArr.length < 0 || length < 0 || length < 0 || length > bArr.length) {
            StringBuilder sbA = q.a(length, "off: 0 len: ", " b.length: ");
            sbA.append(bArr.length);
            throw new IndexOutOfBoundsException(sbA.toString());
        }
        this.a = bArr;
        this.b = length;
        this.c = new C0174a(lVar, i);
        this.d = Math.min(1024, Math.max((length / 1024) / 20, 2)) * 1024;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    public final void a(OutputStream outputStream) throws IOException {
        boolean z;
        if (this.c.b != null) {
            int i = 0;
            while (true) {
                int i2 = this.b;
                if (i >= i2) {
                    break;
                }
                int i3 = i2 - i;
                int i4 = this.d;
                if (i3 >= i4) {
                    i3 = i4;
                }
                if (this.c.a.j != Upload$UploadImpl.UploadState.UPLOADING) {
                    break;
                }
                outputStream.write(this.a, i, i3);
                i += i3;
                C0174a c0174a = this.c;
                long j = i;
                long j2 = 0;
                if (c0174a.d) {
                    com.alibaba.sdk.android.media.upload.e eVar = c0174a.a;
                    int i5 = c0174a.c;
                    ml.a[] aVarArr = eVar.h;
                    if (i5 < aVarArr.length) {
                        aVarArr[i5].g = j;
                    }
                    j = 0;
                }
                com.alibaba.sdk.android.media.upload.j jVar = (com.alibaba.sdk.android.media.upload.j) c0174a.b;
                synchronized (jVar) {
                    ml.a[] aVarArr2 = jVar.h;
                    if (aVarArr2 != null) {
                        z = true;
                        if (aVarArr2.length <= 1) {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    if (z) {
                        if (aVarArr2 != null && aVarArr2.length > 0) {
                            for (ml.a aVar : aVarArr2) {
                                if (aVar != null) {
                                    j2 += aVar.h == 2 ? aVar.c : aVar.g;
                                }
                            }
                        }
                        j = j2;
                    }
                    long jB = jVar.b();
                    long jMin = Math.min(j, jB);
                    if (jVar.j == Upload$UploadImpl.UploadState.UPLOADING) {
                        if (jMin == jB) {
                            jMin--;
                        }
                        e.a(new com.alibaba.sdk.android.media.upload.i(jVar, jB, jMin));
                    }
                }
            }
        } else {
            outputStream.write(this.a, 0, this.b);
            outputStream.flush();
        }
        outputStream.flush();
    }

    public final Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
