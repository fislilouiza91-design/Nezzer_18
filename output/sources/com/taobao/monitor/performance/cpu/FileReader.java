package com.taobao.monitor.performance.cpu;

import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class FileReader {
    private final byte[] mBuffer;
    private RandomAccessFile mFile;
    private final String mPath;

    public FileReader(String str, byte[] bArr) throws ParseException {
        this.mPath = str;
        this.mBuffer = bArr;
    }

    public void close() {
        RandomAccessFile randomAccessFile = this.mFile;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (IOException unused) {
            } finally {
                this.mFile = null;
            }
        }
    }

    public void finalize() throws Throwable {
        close();
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x002d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int read() {
        /*
            r4 = this;
            java.lang.String r0 = "RAF err: "
            java.io.RandomAccessFile r1 = r4.mFile
            if (r1 == 0) goto L14
            r2 = 0
            r1.seek(r2)     // Catch: java.io.IOException -> Lb java.lang.Throwable -> Lf
        Lb:
            r4.close()
            goto L14
        Lf:
            r0 = move-exception
            r4.close()
            throw r0
        L14:
            java.io.RandomAccessFile r1 = r4.mFile
            if (r1 != 0) goto L4a
            java.io.RandomAccessFile r1 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L2d java.io.IOException -> L2f
            java.lang.String r2 = r4.mPath     // Catch: java.lang.Throwable -> L2d java.io.IOException -> L2f
            java.lang.String r3 = "r"
            r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> L2d java.io.IOException -> L2f
            r4.mFile = r1     // Catch: java.lang.Throwable -> L2d java.io.IOException -> L2f
            byte[] r2 = r4.mBuffer     // Catch: java.lang.Throwable -> L2d java.io.IOException -> L2f
            int r0 = r1.read(r2)     // Catch: java.lang.Throwable -> L2d java.io.IOException -> L2f
            r4.close()
            goto L4b
        L2d:
            r0 = move-exception
            goto L46
        L2f:
            r1 = move-exception
            com.taobao.monitor.performance.cpu.ParseException r2 = new com.taobao.monitor.performance.cpu.ParseException     // Catch: java.lang.Throwable -> L2d
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2d
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L2d
            java.lang.String r0 = r1.getMessage()     // Catch: java.lang.Throwable -> L2d
            r3.append(r0)     // Catch: java.lang.Throwable -> L2d
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> L2d
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L2d
            throw r2     // Catch: java.lang.Throwable -> L2d
        L46:
            r4.close()
            throw r0
        L4a:
            r0 = -1
        L4b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.taobao.monitor.performance.cpu.FileReader.read():int");
    }
}
