package com.huawei.hms.hatool;

import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class d0 {
    public String a = b.i().getFilesDir().getPath();

    public static boolean d() {
        return b(new File(b.i().getFilesDir().getPath() + "/hms"));
    }

    public final String a(String str) {
        return this.a + "/hms/component/".replace("component", str);
    }

    public final String b(String str) throws Throwable {
        File file = new File(a(str), android.taobao.windvane.embed.a.c("hianalytics_", str));
        if (a(file)) {
            return u0.a(file);
        }
        String strB = am1.c.b(128);
        u0.a(file, strB);
        return strB;
    }

    public final String c() {
        return "f6040d0e807aaec325ecf44823765544e92905158169f694b282bf17388632cf95a83bae7d2d235c1f039b0df1dcca5fda619b6f7f459f2ff8d70ddb7b601592fe29fcae58c028f319b3b12495e67aa5390942a997a8cb572c8030b2df5c2b622608bea02b0c3e5d4dff3f72c9e3204049a45c0760cd3604af8d57f0e0c693cc";
    }

    public final void a(String str, String str2) throws Throwable {
        File file = new File(a(str));
        File file2 = new File(a(str), android.taobao.windvane.embed.a.c("hianalytics_", str));
        if (!file.exists() && file.mkdirs()) {
            z.c("hmsSdk", "file directory is mkdirs");
        }
        if (a(file2)) {
            u0.a(file2, str2);
        } else {
            z.f("hmsSdk", "refreshComponent():file is not found,and file is create failed");
        }
    }

    public final boolean b() {
        long jA = h0.a(b.i(), "Privacy_MY", "assemblyFlash", -1L);
        if (-1 != jA) {
            return System.currentTimeMillis() - jA > 31536000000L;
        }
        z.c("hmsSdk", "First init components");
        return true;
    }

    public static boolean b(File file) {
        File[] fileArrListFiles;
        if (file == null || !file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length == 0) {
            return false;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isFile()) {
                if (!file2.delete()) {
                    z.c("hmsSdk", "delete file failed : " + file2.getName());
                }
            } else if (file2.isDirectory()) {
                b(file2);
            }
        }
        return file.delete();
    }

    public final boolean a(File file) {
        if (file.exists()) {
            return true;
        }
        try {
            return file.createNewFile();
        } catch (IOException unused) {
            z.f("hmsSdk", "create new file error!");
            return false;
        }
    }

    public final char[] a(String str, String str2, String str3, String str4) {
        byte[] bArrD = am1.d.d(str);
        byte[] bArrD2 = am1.d.d(str2);
        byte[] bArrD3 = am1.d.d(str3);
        byte[] bArrD4 = am1.d.d(str4);
        int length = bArrD.length;
        if (length > bArrD2.length) {
            length = bArrD2.length;
        }
        if (length > bArrD3.length) {
            length = bArrD3.length;
        }
        if (length > bArrD4.length) {
            length = bArrD4.length;
        }
        char[] cArr = new char[length];
        for (int i = 0; i < length; i++) {
            cArr[i] = (char) (((bArrD[i] ^ bArrD2[i]) ^ bArrD3[i]) ^ bArrD4[i]);
        }
        return cArr;
    }

    public String a() throws Throwable {
        String strB;
        String strB2;
        String strB3;
        String strB4;
        String strC = c();
        if (b()) {
            z.c("hmsSdk", "refresh components");
            strB = am1.c.b(128);
            a("aprpap", strB);
            strB2 = am1.c.b(128);
            a("febdoc", strB2);
            strB3 = am1.c.b(128);
            a("marfil", strB3);
            strB4 = am1.c.b(128);
            a("maywnj", strB4);
            h0.b(b.i(), "Privacy_MY", "assemblyFlash", System.currentTimeMillis());
        } else {
            strB = b("aprpap");
            strB2 = b("febdoc");
            strB3 = b("marfil");
            strB4 = b("maywnj");
        }
        return am1.d.b(yl1.a.a(a(strB, strB2, strB3, strC), false, am1.d.d(strB4), 16));
    }
}
