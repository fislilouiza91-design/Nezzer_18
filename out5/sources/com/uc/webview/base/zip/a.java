package com.uc.webview.base.zip;

import com.uc.webview.base.ErrorCode;
import com.uc.webview.base.Log;
import com.uc.webview.base.UCKnownException;
import com.uc.webview.base.io.h;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {
    public final File a;
    public final File b;

    public a(File file, File file2) {
        this.a = file;
        this.b = file2;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:45:0x00e2, please report this as an issue */
    public final void a() {
        BufferedOutputStream bufferedOutputStream;
        ZipInputStream zipInputStream = null;
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            try {
                ZipInputStream zipInputStream2 = new ZipInputStream(new BufferedInputStream(new FileInputStream(this.a)));
                int i = 0;
                int i2 = 0;
                while (true) {
                    try {
                        try {
                            ZipEntry nextEntry = zipInputStream2.getNextEntry();
                            if (nextEntry == null) {
                                break;
                            }
                            byte[] bArr = new byte[4096];
                            String name = nextEntry.getName();
                            if (name.contains("..")) {
                                Log.e("UnZipper", "Zip entry [" + name + "] not valid.");
                                ErrorCode.DECOMPRESS_UNTRUSTED_DIR_TRAVERSAL.report();
                            }
                            File file = new File(this.b.getAbsolutePath() + "/" + name);
                            if (name.endsWith("/") || name.endsWith("\\")) {
                                h.a(file);
                            } else {
                                h.a(new File(file.getParent()));
                                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file), 4096);
                                while (true) {
                                    try {
                                        int i3 = zipInputStream2.read(bArr, 0, 4096);
                                        if (i3 == -1) {
                                            break;
                                        }
                                        bufferedOutputStream.write(bArr, 0, i3);
                                        i2 += i3;
                                        if (i2 > 1073741824) {
                                            ErrorCode.DECOMPRESS_CONTENTS_TOO_BIG.report();
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        zipInputStream = zipInputStream2;
                                        new UCKnownException(th);
                                        h.a(zipInputStream);
                                        bufferedOutputStream2 = bufferedOutputStream;
                                        if (bufferedOutputStream2 == null) {
                                            Log.e("UnZipper", "No entry exists in zip file:" + this.a.getAbsolutePath());
                                            ErrorCode.DECOMPRESS_INVALID_ZIP_FILE.report();
                                        }
                                    }
                                }
                                bufferedOutputStream.flush();
                                bufferedOutputStream.close();
                                zipInputStream2.closeEntry();
                                i++;
                                if (i > 1024) {
                                    ErrorCode.DECOMPRESS_FILES_TOO_MANY.report();
                                }
                                bufferedOutputStream2 = bufferedOutputStream;
                            }
                        } catch (UCKnownException e) {
                            throw e;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedOutputStream = bufferedOutputStream2;
                    }
                }
                h.a(zipInputStream2);
            } catch (Throwable th3) {
                h.a((Closeable) null);
                throw th3;
            }
        } catch (UCKnownException e2) {
            throw e2;
        } catch (Throwable th4) {
            th = th4;
            bufferedOutputStream = null;
        }
        if (bufferedOutputStream2 == null) {
            Log.e("UnZipper", "No entry exists in zip file:" + this.a.getAbsolutePath());
            ErrorCode.DECOMPRESS_INVALID_ZIP_FILE.report();
        }
    }
}
