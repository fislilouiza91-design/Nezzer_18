package com.uc.webview.base.cyclone;

import com.uc.webview.base.cyclone.annotations.Api;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Zip {
    @Api
    public static boolean unzip(String str, String str2) {
        try {
            unzipImpl(str, str2);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0078 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private static void unzipImpl(String str, String str2) throws Throwable {
        ZipFile zipFile = new ZipFile(str);
        try {
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            while (enumerationEntries.hasMoreElements()) {
                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                File file = new File(str2 + File.separator + zipEntryNextElement.getName());
                if (zipEntryNextElement.isDirectory()) {
                    file.mkdirs();
                } else {
                    try {
                        new File(file.getParent()).mkdirs();
                    } catch (Throwable unused) {
                    }
                    InputStream inputStream = zipFile.getInputStream(zipEntryNextElement);
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int i12 = inputStream.read(bArr);
                                if (i12 <= 0) {
                                    break;
                                } else {
                                    fileOutputStream.write(bArr, 0, i12);
                                }
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                }
                                throw th;
                            }
                            fileOutputStream.close();
                            inputStream.close();
                        } catch (Throwable th3) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                            throw th3;
                        }
                    } catch (Throwable th5) {
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        throw th5;
                    }
                }
            }
            zipFile.close();
        } catch (Throwable th6) {
            try {
                zipFile.close();
            } catch (Throwable th7) {
                th6.addSuppressed(th7);
            }
            throw th6;
        }
    }
}
