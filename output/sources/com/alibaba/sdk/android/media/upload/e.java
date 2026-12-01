package com.alibaba.sdk.android.media.upload;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f14815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f14816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f14817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f14818d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f14819e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f14820f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f14821g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ml.a[] f14822h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public File f14823i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Upload$UploadImpl.UploadState f14824j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f f14825k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public h.a f14826l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f14827m = true;

    /* JADX WARN: Code duplicated, block: B:34:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0022: MOVE (r1 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:35), block:B:12:0x0022 */
    public final String a() throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        if (this.f14821g == null) {
            File file = this.f14823i;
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
                            int i12 = fileInputStream.read(bArr);
                            if (i12 == -1) {
                                break;
                            }
                            messageDigestB.update(bArr, 0, i12);
                        }
                        strA = ol.f.a(messageDigestB.digest());
                    } catch (Exception e12) {
                        e = e12;
                        ol.g.b(e);
                        if (fileInputStream != null) {
                        }
                        this.f14821g = strA;
                        return this.f14821g;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream3 = fileInputStream2;
                    if (fileInputStream3 != null) {
                        try {
                            fileInputStream3.close();
                        } catch (IOException unused) {
                        }
                    }
                    throw th;
                }
            } catch (Exception e13) {
                e = e13;
                fileInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                if (fileInputStream3 != null) {
                    fileInputStream3.close();
                }
                throw th;
            }
            try {
                fileInputStream.close();
            } catch (IOException unused2) {
            }
            this.f14821g = strA;
        }
        return this.f14821g;
    }

    public final long b() {
        File file;
        if (this.f14820f == 0 && (file = this.f14823i) != null) {
            this.f14820f = file.length();
        }
        return this.f14820f;
    }

    public final h.a getResult() {
        return this.f14826l;
    }
}
