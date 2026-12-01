package com.alibaba.sdk.android.media.upload;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class e {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public long f;
    public String g;
    public ml.a[] h;
    public File i;
    public Upload$UploadImpl.UploadState j;
    public f k;
    public h.a l;
    public boolean m = true;

    /* JADX WARN: Code duplicated, block: B:34:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0022: MOVE (r1 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:35), block:B:12:0x0022 */
    public final String a() throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        if (this.g == null) {
            File file = this.i;
            FileInputStream fileInputStream3 = null;
            strA = null;
            String strA = null;
            try {
                try {
                    MessageDigest messageDigestB = ol.f.b();
                    fileInputStream = new FileInputStream(file);
                    try {
                        byte[] bArr = new byte[51200];
                        while (true) {
                            int i = fileInputStream.read(bArr);
                            if (i == -1) {
                                break;
                            }
                            messageDigestB.update(bArr, 0, i);
                        }
                        strA = ol.f.a(messageDigestB.digest());
                    } catch (Exception e) {
                        e = e;
                        ol.g.b(e);
                        if (fileInputStream != null) {
                        }
                        this.g = strA;
                        return this.g;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream3 = fileInputStream2;
                    if (fileInputStream3 != null) {
                        try {
                            fileInputStream3.close();
                        } catch (IOException unused) {
                        }
                    }
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                if (fileInputStream3 != null) {
                    fileInputStream3.close();
                }
                throw th;
            }
            try {
                fileInputStream.close();
            } catch (IOException unused2) {
            }
            this.g = strA;
        }
        return this.g;
    }

    public final long b() {
        File file;
        if (this.f == 0 && (file = this.i) != null) {
            this.f = file.length();
        }
        return this.f;
    }

    public final h.a getResult() {
        return this.l;
    }
}
