package db0;

import android.app.Activity;
import android.text.TextUtils;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmRequestException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmServerStatusException;
import com.alibaba.aliexpress.painter.util.i;
import com.alibaba.fastjson.JSON;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.android.globalhouyiadapter.service.LoginRefererHolder;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.api.pojo.FileServerUploadResult3;
import com.aliexpress.common.io.net.akita.exception.AkException;
import com.aliexpress.component.photopickerv2.bean.ImageSet;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.x;
import com.taobao.orange.util.MD5Util;
import dh0.u;
import ec.f;
import java.io.File;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends eb0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String A;
    public int B;
    public int C;
    public String D;
    public String E;
    public boolean F;
    public boolean x;
    public Activity y;
    public String z;

    public static void x(b bVar, i.a aVar, long j, File file, File file2, f fVar) {
        FileServerUploadResult3 fileServerUploadResult3;
        GdmServerStatusException gdmRequestException;
        bVar.getClass();
        if (fVar.c()) {
            try {
                String str = fVar.h;
                int i = ie.a.a;
                fileServerUploadResult3 = (FileServerUploadResult3) JSON.parseObject(str, FileServerUploadResult3.class);
            } catch (Exception e) {
                e.printStackTrace();
                fileServerUploadResult3 = null;
            }
            if (fileServerUploadResult3 == null || x.c(fileServerUploadResult3.code) || !fileServerUploadResult3.code.equals("0")) {
                AkException akException = new AkException(fileServerUploadResult3 != null ? fileServerUploadResult3.code : ImageSet.ID_ALL_MEDIA);
                hc.c cVar = new hc.c();
                cVar.e(akException);
                bVar.j(false, cVar);
                StringBuilder sb = new StringBuilder("upload photo failed bizCode: ");
                sb.append(bVar.D);
                sb.append(" uploadResultCode: ");
                String str2 = ImageSet.ID_ALL_VIDEO;
                sb.append(fileServerUploadResult3 != null ? fileServerUploadResult3.code : ImageSet.ID_ALL_VIDEO);
                l.c("UploadSinglePhotoTask3", sb.toString(), new Object[0]);
                StringBuilder sb2 = new StringBuilder("uploadResult_");
                if (fileServerUploadResult3 != null) {
                    str2 = fileServerUploadResult3.code;
                }
                sb2.append(str2);
                bVar.y(sb2.toString(), "upload photos failed");
            } else {
                hc.c cVar2 = new hc.c();
                cVar2.g(fileServerUploadResult3);
                bVar.m().put("localSourceFilePath", bVar.z);
                bVar.m().put("uploadScaleFactor", Integer.valueOf(aVar != null ? aVar.a : 1));
                bVar.j(true, cVar2);
                l.c("UploadSinglePhotoTask3", "upload photo success", new Object[0]);
                AppMonitor.Alarm.commitSuccess("AEMedia_Uploader", "uploadResult", bVar.D);
            }
        } else {
            if (!fVar.a() || fVar.b()) {
                gdmRequestException = new GdmRequestException(fVar.e, fVar.h, bVar.A);
                l.c("UploadSinglePhotoTask3", "upload photo failed bizCode: " + bVar.D + " code: " + fVar.e + " body: " + fVar.h, new Object[0]);
                StringBuilder sb3 = new StringBuilder("code_");
                sb3.append(fVar.e);
                bVar.y(sb3.toString(), gdmRequestException.getMessage());
            } else {
                gdmRequestException = new GdmServerStatusException(fVar.d, fVar.h, bVar.A);
                l.c("UploadSinglePhotoTask3", "upload photo failed bizCode: " + bVar.D + " statusCode: " + fVar.d + " body: " + fVar.h, new Object[0]);
                StringBuilder sb4 = new StringBuilder("statusCode_");
                sb4.append(fVar.d);
                bVar.y(sb4.toString(), gdmRequestException.getMessage());
            }
            hc.c cVar3 = new hc.c();
            cVar3.e(gdmRequestException);
            bVar.j(false, cVar3);
        }
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1458398081")) {
            iSurgeon.surgeon$dispatch("-1458398081", new Object[]{bVar, Long.valueOf(j), file});
        } else {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("biz", bVar.D);
            if (file.exists() && file.getName().contains(".")) {
                String[] strArrSplit = file.getName().split("\\.");
                dimensionValueSetCreate.setValue(LoginRefererHolder.EXT_PARAM, strArrSplit[strArrSplit.length - 1]);
            }
            dimensionValueSetCreate.setValue(ManifestProperty.FetchType.NETWORK, u.a(com.aidc.immortal.a.a));
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            if (file.exists()) {
                measureValueSetCreate.setValue("uploadSize", file.length());
            }
            measureValueSetCreate.setValue("uploadTime", System.currentTimeMillis() - j);
            AppMonitor.Stat.commit("AEMedia_Uploader", "uploadPerformance", dimensionValueSetCreate, measureValueSetCreate);
        }
        if (file2 == null || !file2.exists()) {
            return;
        }
        file2.delete();
    }

    public final b A(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1288749100")) {
            return (b) iSurgeon.surgeon$dispatch("-1288749100", new Object[]{this, str});
        }
        this.D = str;
        return this;
    }

    public final b B(@Nullable Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-846449189")) {
            return (b) iSurgeon.surgeon$dispatch("-846449189", new Object[]{this, activity});
        }
        this.y = activity;
        return this;
    }

    public final b C(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1019083798")) {
            return (b) iSurgeon.surgeon$dispatch("-1019083798", new Object[]{this, str});
        }
        this.E = str;
        return this;
    }

    public final b D(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1472433368")) {
            return (b) iSurgeon.surgeon$dispatch("1472433368", new Object[]{this, Integer.valueOf(i)});
        }
        this.C = i;
        return this;
    }

    public final b E(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1288326962")) {
            return (b) iSurgeon.surgeon$dispatch("-1288326962", new Object[]{this, Integer.valueOf(i)});
        }
        this.B = i;
        return this;
    }

    public final b F(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1234503090")) {
            return (b) iSurgeon.surgeon$dispatch("1234503090", new Object[]{this, Boolean.valueOf(z)});
        }
        this.x = z;
        return this;
    }

    public final b G() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2070361818") ? (b) iSurgeon.surgeon$dispatch("-2070361818", new Object[]{this, Boolean.FALSE}) : this;
    }

    public final b H(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "235553024")) {
            return (b) iSurgeon.surgeon$dispatch("235553024", new Object[]{this, str});
        }
        this.A = str;
        return this;
    }

    public final b I() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1131745225") ? (b) iSurgeon.surgeon$dispatch("1131745225", new Object[]{this, null}) : this;
    }

    public final b J(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1525878303")) {
            return (b) iSurgeon.surgeon$dispatch("1525878303", new Object[]{this, str});
        }
        this.z = str;
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException */
    /* JADX WARN: Code duplicated, block: B:11:0x0063 A[PHI: r5
      0x0063: PHI (r5v15 java.lang.String) = (r5v1 java.lang.String), (r5v2 java.lang.String), (r5v3 java.lang.String) binds: [B:10:0x0061, B:13:0x0070, B:16:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x00b6 A[Catch: Exception -> 0x018e, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x018e, blocks: (B:20:0x0089, B:33:0x00b6, B:41:0x00d7), top: B:102:0x0089 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00fc A[Catch: Exception -> 0x00f0, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x00f0, blocks: (B:44:0x00e8, B:51:0x00fc), top: B:95:0x00e8 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0111  */
    /* JADX WARN: Code duplicated, block: B:57:0x0113  */
    /* JADX WARN: Code duplicated, block: B:87:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:88:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:90:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:91:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:95:0x00e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void h(d61.f.e eVar) throws GdmBaseException {
        String strB;
        Exception exc;
        String message;
        GdmBaseException gdmBaseException;
        i.a aVarD;
        File file;
        i.a aVar;
        File file2;
        File file3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-397144883")) {
            iSurgeon.surgeon$dispatch("-397144883", new Object[]{this, eVar});
            return;
        }
        File file4 = new File(this.z);
        String strMd5 = MD5Util.md5((Math.random() + System.currentTimeMillis() + 95.0d) + file4.getName());
        if (TextUtils.isEmpty(strMd5)) {
            strMd5 = String.valueOf(System.currentTimeMillis());
        }
        String str = ".mp4";
        if (this.z.endsWith(".mp4")) {
            strB = android.taobao.windvane.jsbridge.api.d.b(strMd5, str);
        } else {
            str = ".aac";
            if (this.z.endsWith(".aac")) {
                strB = android.taobao.windvane.jsbridge.api.d.b(strMd5, str);
            } else {
                str = ".xml";
                if (this.z.endsWith(".xml")) {
                    strB = android.taobao.windvane.jsbridge.api.d.b(strMd5, str);
                } else {
                    strB = android.taobao.windvane.jsbridge.api.d.b(strMd5, ".jpg");
                }
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        File file5 = null;
        try {
            if (!this.x) {
                if (this.x) {
                }
                file3 = new File(com.aliexpress.service.utils.i.e(com.aidc.immortal.a.a), strB);
                if (file3.getParentFile() != null) {
                    file3.getParentFile().mkdirs();
                }
                if (file3.exists()) {
                    file3.delete();
                }
                com.aliexpress.service.utils.i.a(new File(this.z), file3);
                aVar = null;
                file = file3;
                if (file != null) {
                    file2 = file;
                } else {
                    file2 = file4;
                }
                HashMap map = new HashMap();
                map.put(file2.getName(), file2);
                l.c("UploadSinglePhotoTask3", "start upload photo file: " + file2.getName() + " fileSize: " + file2.length(), new Object[0]);
                this = this;
                new ta0.e.c().d(this.y).b(this.F).c(this.D).e(map).f(this.E).g().h(new a(this, aVar, jCurrentTimeMillis, file2, file)).a().request();
                return;
            }
            try {
                try {
                    try {
                        try {
                            try {
                                try {
                                    if (this.z.endsWith(".gif") || com.aliexpress.common.util.d.a(file4)) {
                                        aVarD = i.d(com.aidc.immortal.a.a, this.z, strB, this.C, this.B);
                                        if (aVarD != null) {
                                            file5 = aVarD.c;
                                        }
                                    } else if (this.x || !i.j(this.C, this.B, this.z)) {
                                        file3 = new File(com.aliexpress.service.utils.i.e(com.aidc.immortal.a.a), strB);
                                        try {
                                            if (file3.getParentFile() != null) {
                                                try {
                                                    file3.getParentFile().mkdirs();
                                                } catch (Exception e) {
                                                    exc = e;
                                                    file5 = file3;
                                                }
                                            }
                                            if (file3.exists()) {
                                                file3.delete();
                                            }
                                            try {
                                                com.aliexpress.service.utils.i.a(new File(this.z), file3);
                                                aVar = null;
                                                file = file3;
                                            } catch (Exception unused) {
                                                aVar = null;
                                                file = null;
                                            }
                                            if (file != null) {
                                                file2 = file;
                                            } else {
                                                file2 = file4;
                                            }
                                            HashMap map2 = new HashMap();
                                            map2.put(file2.getName(), file2);
                                            l.c("UploadSinglePhotoTask3", "start upload photo file: " + file2.getName() + " fileSize: " + file2.length(), new Object[0]);
                                            this = this;
                                            new ta0.e.c().d(this.y).b(this.F).c(this.D).e(map2).f(this.E).g().h(new a(this, aVar, jCurrentTimeMillis, file2, file)).a().request();
                                            return;
                                        } catch (Exception e2) {
                                            exc = e2;
                                        }
                                    } else {
                                        aVarD = i.b(com.aidc.immortal.a.a, this.z, strB, this.C, this.B);
                                        if (aVarD != null) {
                                            file5 = aVarD.c;
                                        }
                                    }
                                    new ta0.e.c().d(this.y).b(this.F).c(this.D).e(map2).f(this.E).g().h(new a(this, aVar, jCurrentTimeMillis, file2, file)).a().request();
                                    return;
                                } catch (Exception e3) {
                                    e = e3;
                                    exc = e;
                                    file5 = file;
                                    if (file5 != null) {
                                        file5.delete();
                                    }
                                    if (exc instanceof GdmBaseException) {
                                        gdmBaseException = (GdmBaseException) exc;
                                    } else {
                                        if (exc.getMessage() != null) {
                                            message = exc.getMessage();
                                        } else {
                                            message = InitSecurityBridge.BLANK_STRING;
                                        }
                                        gdmBaseException = new GdmBaseException(message);
                                    }
                                    hc.c cVar = new hc.c();
                                    cVar.e(gdmBaseException);
                                    j(false, cVar);
                                    l.c("UploadSinglePhotoTask3", "upload photo failed bizCode: " + this.D + " exception: " + gdmBaseException.getMessage(), new Object[0]);
                                    StringBuilder sb = new StringBuilder("upload total time ");
                                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                    l.c("UploadSinglePhotoTask3", sb.toString(), new Object[0]);
                                    y("exception_1", gdmBaseException.getMessage());
                                }
                            } catch (Exception e4) {
                                e = e4;
                            }
                            this = this;
                        } catch (Exception e5) {
                            e = e5;
                            this = this;
                        }
                    } catch (Exception e6) {
                        e = e6;
                        this = this;
                    }
                    HashMap map3 = new HashMap();
                    map3.put(file2.getName(), file2);
                    l.c("UploadSinglePhotoTask3", "start upload photo file: " + file2.getName() + " fileSize: " + file2.length(), new Object[0]);
                } catch (Exception e7) {
                    e = e7;
                    this = this;
                }
                aVar = aVarD;
                file = file5;
                if (file != null) {
                    file2 = file;
                } else {
                    file2 = file4;
                }
            } catch (Exception e8) {
                exc = e8;
                this = this;
            }
        } catch (Exception e9) {
            this = this;
            exc = e9;
        }
        if (file5 != null && file5.exists()) {
            file5.delete();
        }
        if (exc instanceof GdmBaseException) {
            gdmBaseException = (GdmBaseException) exc;
        } else {
            if (exc.getMessage() != null) {
                message = exc.getMessage();
            } else {
                message = InitSecurityBridge.BLANK_STRING;
            }
            gdmBaseException = new GdmBaseException(message);
        }
        hc.c cVar2 = new hc.c();
        cVar2.e(gdmBaseException);
        j(false, cVar2);
        l.c("UploadSinglePhotoTask3", "upload photo failed bizCode: " + this.D + " exception: " + gdmBaseException.getMessage(), new Object[0]);
        StringBuilder sb2 = new StringBuilder("upload total time ");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        l.c("UploadSinglePhotoTask3", sb2.toString(), new Object[0]);
        y("exception_1", gdmBaseException.getMessage());
    }

    public final void y(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1156521489")) {
            iSurgeon.surgeon$dispatch("-1156521489", new Object[]{this, str, str2});
        } else {
            AppMonitor.Alarm.commitFail("AEMedia_Uploader", "uploadResult", this.D, str, str2);
        }
    }

    public final b z(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1619897527")) {
            return (b) iSurgeon.surgeon$dispatch("-1619897527", new Object[]{this, Boolean.valueOf(z)});
        }
        this.F = z;
        return this;
    }
}
