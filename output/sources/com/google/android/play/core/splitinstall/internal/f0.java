package com.google.android.play.core.splitinstall.internal;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.HashSet;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f0 implements m {
    public static byte[] c(byte[] bArr) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream;
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        byte[] byteArray = null;
        byteArray = null;
        byteArray = null;
        gZIPOutputStream = null;
        GZIPOutputStream gZIPOutputStream2 = null;
        try {
            try {
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream, bArr.length);
                        try {
                            gZIPOutputStream.write(bArr);
                            gZIPOutputStream.finish();
                            byteArray = byteArrayOutputStream.toByteArray();
                            try {
                                gZIPOutputStream.close();
                            } catch (IOException e12) {
                                e12.printStackTrace();
                            }
                            byteArrayOutputStream.close();
                        } catch (Exception e13) {
                            e = e13;
                            e.printStackTrace();
                            if (gZIPOutputStream != null) {
                                try {
                                    gZIPOutputStream.close();
                                } catch (IOException e14) {
                                    e14.printStackTrace();
                                }
                            }
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                            return byteArray;
                        }
                    } catch (Exception e15) {
                        e = e15;
                        gZIPOutputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        if (gZIPOutputStream2 != null) {
                            try {
                                gZIPOutputStream2.close();
                            } catch (IOException e16) {
                                e16.printStackTrace();
                            }
                        }
                        if (byteArrayOutputStream == null) {
                            throw th;
                        }
                        try {
                            byteArrayOutputStream.close();
                            throw th;
                        } catch (IOException e17) {
                            e17.printStackTrace();
                            throw th;
                        }
                    }
                } catch (IOException e18) {
                    e18.printStackTrace();
                }
            } catch (Exception e19) {
                e = e19;
                byteArrayOutputStream = null;
                gZIPOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                byteArrayOutputStream = null;
            }
            return byteArray;
        } catch (Throwable th4) {
            th = th4;
            gZIPOutputStream2 = gZIPOutputStream;
        }
    }

    @Override // com.google.android.play.core.splitinstall.internal.m
    public boolean a(ClassLoader classLoader, File file, File file2, boolean z12) {
        return t.d(classLoader, file, file2, z12, new u(), "path", new e0());
    }

    @Override // com.google.android.play.core.splitinstall.internal.m
    public void b(ClassLoader classLoader, HashSet hashSet) {
        x.d(classLoader, hashSet, new b0());
    }
}
