package db0;

import android.text.TextUtils;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpress.painter.util.i;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.api.pojo.FileServerUploadResult;
import com.aliexpress.common.io.net.akita.exception.AkException;
import com.aliexpress.service.utils.x;
import d61.f;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d extends eb0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public int A;
    public int B;
    public String C;
    public boolean x;
    public String y;
    public String z;

    public final void A(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1416997003")) {
        } else {
            this.C = str;
        }
    }

    public final d B(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1994814620")) {
            return (d) iSurgeon.surgeon$dispatch("-1994814620", new Object[]{this, str});
        }
        this.z = str;
        return this;
    }

    public final void C(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-794657405")) {
        } else {
            this.y = str;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0077 A[PHI: r3
      0x0077: PHI (r3v22 com.alibaba.aliexpress.painter.util.i$a) = (r3v21 com.alibaba.aliexpress.painter.util.i$a), (r3v31 com.alibaba.aliexpress.painter.util.i$a) binds: [B:31:0x0095, B:23:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:8:0x0030 A[PHI: r4
      0x0030: PHI (r4v11 java.lang.String) = (r4v1 java.lang.String), (r4v2 java.lang.String), (r4v3 java.lang.String) binds: [B:7:0x002e, B:10:0x003d, B:13:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    public final void h(f.e eVar) {
        String strB;
        File file;
        i.a aVarB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1773136404")) {
            iSurgeon.surgeon$dispatch("-1773136404", new Object[]{this, eVar});
            return;
        }
        File file2 = new File(this.y);
        String strValueOf = String.valueOf(System.currentTimeMillis());
        String str = ".mp4";
        if (this.y.endsWith(".mp4")) {
            strB = android.taobao.windvane.jsbridge.api.d.b(strValueOf, str);
        } else {
            str = ".aac";
            if (this.y.endsWith(".aac")) {
                strB = android.taobao.windvane.jsbridge.api.d.b(strValueOf, str);
            } else {
                str = ".xml";
                if (this.y.endsWith(".xml")) {
                    strB = android.taobao.windvane.jsbridge.api.d.b(strValueOf, str);
                } else {
                    strB = android.taobao.windvane.jsbridge.api.d.b(strValueOf, ".jpg");
                }
            }
        }
        FileServerUploadResult fileServerUploadResult = null;
        if (this.x && (this.y.endsWith(".gif") || com.aliexpress.common.util.d.a(file2))) {
            aVarB = i.d(com.aidc.immortal.a.a, this.y, strB, this.B, this.A);
            if (aVarB != null) {
                file = aVarB.c;
            } else {
                file = null;
            }
        } else if (this.x && i.j(this.B, this.A, this.y)) {
            aVarB = i.b(com.aidc.immortal.a.a, this.y, strB, this.B, this.A);
            if (aVarB != null) {
                file = aVarB.c;
            } else {
                file = null;
            }
        } else {
            file = new File(com.aliexpress.service.utils.i.e(com.aidc.immortal.a.a), strB);
            if (file.getParentFile() != null) {
                file.getParentFile().mkdirs();
            }
            if (file.exists()) {
                file.delete();
            }
            try {
                com.aliexpress.service.utils.i.a(new File(this.y), file);
                aVarB = null;
            } catch (Exception unused) {
                aVarB = null;
                file = null;
            }
        }
        HashMap map = new HashMap();
        if (file != null) {
            map.put(file.getName(), file);
        } else {
            map.put(file2.getName(), file2);
        }
        ta0.f fVar = new ta0.f();
        fVar.c(strB);
        fVar.e(this.z);
        fVar.b(map);
        if (!TextUtils.isEmpty(this.C)) {
            fVar.d(this.C);
        }
        ((hc.e) this).w = fVar;
        try {
            FileServerUploadResult fileServerUploadResultRequest = fVar.request();
            if (file != null) {
                file.delete();
            }
            fileServerUploadResult = fileServerUploadResultRequest;
            e = null;
        } catch (GdmBaseException e) {
            e = e;
            if (file != null) {
                file.delete();
            }
        } catch (Throwable th) {
            if (file != null) {
                file.delete();
            }
            throw th;
        }
        if (fileServerUploadResult != null) {
            if (x.c(fileServerUploadResult.code) || !fileServerUploadResult.code.equals("0")) {
                e = new AkException(fileServerUploadResult.code);
            } else {
                hc.c cVar = new hc.c();
                cVar.g(fileServerUploadResult);
                cVar.h(((hc.e) this).w.getResponseHeader());
                m().put("localSourceFilePath", this.y);
                m().put("uploadScaleFactor", Integer.valueOf(aVarB != null ? aVarB.a : 1));
                j(true, cVar);
            }
        }
        if (e != null) {
            hc.c cVar2 = new hc.c();
            cVar2.e(e);
            cVar2.h(((hc.e) this).w.getResponseHeader());
            j(false, cVar2);
        }
    }

    public final d x(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1545820748")) {
            return (d) iSurgeon.surgeon$dispatch("1545820748", new Object[]{this, Integer.valueOf(i)});
        }
        this.B = i;
        return this;
    }

    public final d y(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1727442548")) {
            return (d) iSurgeon.surgeon$dispatch("1727442548", new Object[]{this, Integer.valueOf(i)});
        }
        this.A = i;
        return this;
    }

    public final d z(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1226680722")) {
            return (d) iSurgeon.surgeon$dispatch("1226680722", new Object[]{this, Boolean.valueOf(z)});
        }
        this.x = z;
        return this;
    }
}
