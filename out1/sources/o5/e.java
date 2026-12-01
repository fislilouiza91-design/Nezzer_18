package o5;

import android.content.res.AssetManager;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String[] a(String str) {
        AssetManager assets;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-187470508")) {
            return (String[]) iSurgeon.surgeon$dispatch("-187470508", new Object[]{str});
        }
        if (TextUtils.isEmpty(str) || (assets = AHEngine.p().getAssets()) == null) {
            return null;
        }
        try {
            return assets.list(str);
        } catch (IOException unused) {
            return null;
        }
    }

    public static byte[] b(String str) throws Throwable {
        int i10;
        int i11 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-544743870")) {
            return (byte[]) iSurgeon.surgeon$dispatch("-544743870", new Object[]{str});
        }
        byte[] byteArray = null;
        byteArray = null;
        ByteArrayOutputStream byteArrayOutputStream = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.startsWith("aheTemplate/")) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1888909117")) {
                return (byte[]) iSurgeon2.surgeon$dispatch("-1888909117", new Object[]{str});
            }
            File file = new File(str);
            long length = file.length();
            if (length > 2147483639) {
                throw new OutOfMemoryError("Required array size too large");
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            int iMax = (int) length;
            byte[] bArrCopyOf = new byte[iMax];
            while (true) {
                int i12 = fileInputStream.read(bArrCopyOf, i11, iMax - i11);
                if (i12 > 0) {
                    i11 += i12;
                } else {
                    if (i12 < 0 || (i10 = fileInputStream.read()) < 0) {
                        break;
                    }
                    if (iMax <= 2147483639 - iMax) {
                        iMax = Math.max(iMax << 1, AHEWidgetNode.AHE_WIDGET_NODE_IS_PRE_RENDERED);
                    } else {
                        if (iMax == 2147483639) {
                            throw new OutOfMemoryError("Required array size too large");
                        }
                        iMax = 2147483639;
                    }
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, iMax);
                    bArrCopyOf[i11] = (byte) i10;
                    i11++;
                }
            }
            fileInputStream.close();
            return iMax == i11 ? bArrCopyOf : Arrays.copyOf(bArrCopyOf, i11);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1082379018")) {
            return (byte[]) iSurgeon3.surgeon$dispatch("1082379018", new Object[]{str});
        }
        InputStream inputStreamOpen = AHEngine.p().getAssets().open(str);
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-594275707")) {
            return (byte[]) iSurgeon4.surgeon$dispatch("-594275707", new Object[]{inputStreamOpen});
        }
        try {
            if (inputStreamOpen != null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(2048);
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i13 = inputStreamOpen.read(bArr);
                            if (i13 == -1) {
                                break;
                            }
                            byteArrayOutputStream2.write(bArr, 0, i13);
                        }
                        byteArray = byteArrayOutputStream2.toByteArray();
                        try {
                            byteArrayOutputStream2.close();
                        } catch (IOException unused) {
                        }
                        inputStreamOpen.close();
                    } catch (Throwable th2) {
                        th = th2;
                        byteArrayOutputStream = byteArrayOutputStream2;
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        try {
                            inputStreamOpen.close();
                            throw th;
                        } catch (IOException unused3) {
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } else if (inputStreamOpen != null) {
                inputStreamOpen.close();
                return null;
            }
        } catch (IOException unused4) {
        }
        return byteArray;
    }

    public static JSONObject c(String str) {
        byte[] bArrB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-868368322")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-868368322", new Object[]{str});
        }
        try {
            bArrB = b(android.taobao.windvane.extra.uc.i.b("aheTemplate/", str, "/presetTemplateInfos.json"));
        } catch (Throwable unused) {
            if (AHEngine.y()) {
                b5.a.r("AHETemplateInfoManager", android.taobao.windvane.embed.a.c(str, "未使用内置模板索引文件"));
            }
            bArrB = null;
        }
        if (bArrB != null && bArrB.length != 0) {
            try {
                return JSON.parseObject(new String(bArrB));
            } catch (Throwable th2) {
                if (AHEngine.y()) {
                    b5.a.e("AHETemplateInfoManager", th2, android.taobao.windvane.embed.a.c(str, "内置模板索引文件格式错误"));
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x011e  */
    public static boolean d(AHETemplateItem aHETemplateItem, byte[] bArr, String str, j jVar, @NonNull com.ahe.android.hybridengine.h hVar) {
        boolean z10;
        h hVar2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "454888068")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("454888068", new Object[]{aHETemplateItem, bArr, str, jVar, hVar})).booleanValue();
        }
        if (aHETemplateItem == null || TextUtils.isEmpty(str)) {
            hVar.f5156c.add(new com.ahe.android.hybridengine.h.a("Downloader", "Downloader_download", 60002));
            return false;
        }
        HashMap map = new HashMap();
        try {
            ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(new ByteArrayInputStream(bArr)));
            z10 = false;
            while (true) {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry == null) {
                    break;
                }
                try {
                    byte[] bArr2 = new byte[AHEWidgetNode.AHE_WIDGET_NODE_IS_PRE_RENDERED];
                    String name = nextEntry.getName();
                    if (!nextEntry.getName().contains("../") && !nextEntry.isDirectory()) {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        String str2 = str + name;
                        File file = new File(new File(str2).getParent());
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        while (true) {
                            int i10 = zipInputStream.read(bArr2, 0, AHEWidgetNode.AHE_WIDGET_NODE_IS_PRE_RENDERED);
                            if (i10 == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr2, 0, i10);
                        }
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        if (aHETemplateItem.packageInfo == null) {
                            aHETemplateItem.packageInfo = new h();
                        }
                        if ("main.ahe".equalsIgnoreCase(name)) {
                            aHETemplateItem.packageInfo.f15033a = str2;
                        } else {
                            h hVar3 = aHETemplateItem.packageInfo;
                            if (hVar3.f15034b == null) {
                                hVar3.f15034b = new HashMap();
                            }
                            aHETemplateItem.packageInfo.f15034b.put(name, str2);
                        }
                        map.put(str2, byteArray);
                        byteArrayOutputStream.flush();
                        z10 = true;
                    }
                } catch (Throwable th2) {
                    com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("Downloader", "Downloader_download", 60001);
                    aVar.f5163e = n4.a.a(th2);
                    hVar.f5156c.add(aVar);
                    z10 = false;
                }
                map.clear();
                com.ahe.android.hybridengine.h.a aVar2 = new com.ahe.android.hybridengine.h.a("Downloader", "Downloader_download", 60001);
                aVar2.f5163e = n4.a.a(th);
                hVar.f5156c.add(aVar2);
                z10 = false;
                if (z10) {
                    hVar2 = aHETemplateItem.packageInfo;
                    if (hVar2 != null || TextUtils.isEmpty(hVar2.f15033a)) {
                        com.ahe.android.hybridengine.h.a aVar3 = new com.ahe.android.hybridengine.h.a("Downloader", "Downloader_download", 60001);
                        aVar3.f5163e = "模板zip中缺少main.dx";
                        hVar.f5156c.add(aVar3);
                        return false;
                    }
                    jVar.a(aHETemplateItem, map);
                }
                return z10;
            }
            zipInputStream.close();
        } catch (Throwable th3) {
            map.clear();
            com.ahe.android.hybridengine.h.a aVar4 = new com.ahe.android.hybridengine.h.a("Downloader", "Downloader_download", 60001);
            aVar4.f5163e = n4.a.a(th3);
            hVar.f5156c.add(aVar4);
            z10 = false;
        }
        if (z10) {
            hVar2 = aHETemplateItem.packageInfo;
            if (hVar2 != null) {
            }
            com.ahe.android.hybridengine.h.a aVar5 = new com.ahe.android.hybridengine.h.a("Downloader", "Downloader_download", 60001);
            aVar5.f5163e = "模板zip中缺少main.dx";
            hVar.f5156c.add(aVar5);
            return false;
        }
        return z10;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0084 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static boolean e(String str, byte[] bArr) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        Throwable th2;
        Exception e10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1888441314")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1888441314", new Object[]{str, bArr})).booleanValue();
        }
        File file = new File(str);
        File file2 = new File(file.getParent());
        if (!file2.exists()) {
            file2.mkdir();
        }
        try {
            bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
            try {
                try {
                    bufferedOutputStream.write(bArr);
                    try {
                        bufferedOutputStream.close();
                    } catch (IOException unused) {
                    }
                    return true;
                } catch (Exception e11) {
                    e10 = e11;
                    if (file.exists()) {
                        file.delete();
                    }
                    com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h("AEHybridX_File");
                    com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("Template", "Template_Write", 60021);
                    aVar.f5163e = n4.a.a(e10);
                    hVar.f5156c.add(aVar);
                    AHEAppMonitor.h(hVar);
                    if (bufferedOutputStream != null) {
                        try {
                            bufferedOutputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    return false;
                }
            } catch (Throwable th3) {
                th2 = th3;
                if (bufferedOutputStream != null) {
                    try {
                        bufferedOutputStream.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th2;
            }
        } catch (Exception e12) {
            bufferedOutputStream = null;
            e10 = e12;
        } catch (Throwable th4) {
            bufferedOutputStream = null;
            th2 = th4;
            if (bufferedOutputStream != null) {
                bufferedOutputStream.close();
            }
            throw th2;
        }
    }
}
