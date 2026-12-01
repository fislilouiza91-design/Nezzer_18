package ol;

import androidx.core.app.q;
import com.alibaba.sdk.android.media.upload.Upload$UploadImpl;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f64852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f64853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0823a f64854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f64855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f64856e;

    /* JADX INFO: renamed from: ol.a$a, reason: collision with other inner class name */
    public class C0823a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.alibaba.sdk.android.media.upload.e f64857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final l f64858b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f64859c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f64860d;

        /* JADX WARN: Multi-variable type inference failed */
        public C0823a(l lVar, int i12) {
            boolean z12 = false;
            this.f64860d = false;
            this.f64858b = lVar;
            this.f64859c = i12;
            com.alibaba.sdk.android.media.upload.e eVar = lVar instanceof com.alibaba.sdk.android.media.upload.e ? (com.alibaba.sdk.android.media.upload.e) lVar : null;
            this.f64857a = eVar;
            if (i12 < 0) {
                this.f64860d = false;
            }
            if (eVar != null) {
                ml.a[] aVarArr = eVar.f14822h;
                if (aVarArr != null && aVarArr.length > 1) {
                    z12 = true;
                }
                this.f64860d = z12;
            }
        }
    }

    public a(byte[] bArr, l lVar, int i12) {
        int length = bArr.length;
        if (bArr.length < 0 || length < 0 || length < 0 || length > bArr.length) {
            StringBuilder sbA = q.a(length, "off: 0 len: ", " b.length: ");
            sbA.append(bArr.length);
            throw new IndexOutOfBoundsException(sbA.toString());
        }
        this.f64852a = bArr;
        this.f64853b = length;
        this.f64854c = new C0823a(lVar, i12);
        this.f64855d = Math.min(1024, Math.max((length / 1024) / 20, 2)) * 1024;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    public final void a(OutputStream outputStream) throws IOException {
        boolean z12;
        if (this.f64854c.f64858b != null) {
            int i12 = 0;
            while (true) {
                int i13 = this.f64853b;
                if (i12 >= i13) {
                    break;
                }
                int i14 = i13 - i12;
                int i15 = this.f64855d;
                if (i14 >= i15) {
                    i14 = i15;
                }
                if (this.f64854c.f64857a.f14824j != Upload$UploadImpl.UploadState.UPLOADING) {
                    break;
                }
                outputStream.write(this.f64852a, i12, i14);
                i12 += i14;
                C0823a c0823a = this.f64854c;
                long j12 = i12;
                long j13 = 0;
                if (c0823a.f64860d) {
                    com.alibaba.sdk.android.media.upload.e eVar = c0823a.f64857a;
                    int i16 = c0823a.f64859c;
                    ml.a[] aVarArr = eVar.f14822h;
                    if (i16 < aVarArr.length) {
                        aVarArr[i16].f61972g = j12;
                    }
                    j12 = 0;
                }
                com.alibaba.sdk.android.media.upload.j jVar = (com.alibaba.sdk.android.media.upload.j) c0823a.f64858b;
                synchronized (jVar) {
                    ml.a[] aVarArr2 = jVar.f14822h;
                    if (aVarArr2 != null) {
                        z12 = true;
                        if (aVarArr2.length <= 1) {
                            z12 = false;
                        }
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        if (aVarArr2 != null && aVarArr2.length > 0) {
                            for (ml.a aVar : aVarArr2) {
                                if (aVar != null) {
                                    j13 += aVar.f61973h == 2 ? aVar.f61968c : aVar.f61972g;
                                }
                            }
                        }
                        j12 = j13;
                    }
                    long jB = jVar.b();
                    long jMin = Math.min(j12, jB);
                    if (jVar.f14824j == Upload$UploadImpl.UploadState.UPLOADING) {
                        if (jMin == jB) {
                            jMin--;
                        }
                        e.a(new com.alibaba.sdk.android.media.upload.i(jVar, jB, jMin));
                    }
                }
            }
        } else {
            outputStream.write(this.f64852a, 0, this.f64853b);
            outputStream.flush();
        }
        outputStream.flush();
    }

    public final Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
