package com.taobao.phenix.common;

import com.taobao.phenix.entity.EncodedData;
import com.taobao.phenix.loader.StreamResultHandler;
import com.taobao.tcommon.core.BytesPool;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class StreamUtil {
    public static long copy(InputStream inputStream, OutputStream outputStream, BytesPool bytesPool) throws IOException {
        long j12 = 0;
        byte[] bArrOffer = bytesPool != null ? bytesPool.offer(8192) : new byte[8192];
        while (true) {
            try {
                int i12 = inputStream.read(bArrOffer, 0, 8192);
                if (i12 == -1) {
                    break;
                }
                outputStream.write(bArrOffer, 0, i12);
                j12 += (long) i12;
            } catch (Throwable th2) {
                if (bytesPool != null) {
                    bytesPool.release(bArrOffer);
                }
                throw th2;
            }
        }
        if (bytesPool != null) {
            bytesPool.release(bArrOffer);
        }
        return j12;
    }

    public static EncodedData readBytes(InputStream inputStream, BytesPool bytesPool, int[] iArr) throws Exception {
        StreamResultHandler streamResultHandler = new StreamResultHandler(null, iArr[0], 0);
        try {
            readBytes(inputStream, bytesPool, streamResultHandler);
            return streamResultHandler.getEncodeData();
        } finally {
            iArr[0] = streamResultHandler.getReadLength();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.io.ByteArrayOutputStream] */
    public static void readBytes(InputStream inputStream, BytesPool bytesPool, StreamResultHandler streamResultHandler) throws Exception {
        byte[] bArrOffer;
        ?? byteArrayOutputStream;
        boolean z12 = false;
        if (bytesPool != null) {
            bArrOffer = bytesPool.offer(8192);
        } else {
            bArrOffer = new byte[8192];
        }
        int i12 = streamResultHandler.contentLength;
        byte[] bArrOffer2 = null;
        if (i12 > 0) {
            try {
                if (bytesPool != null) {
                    bArrOffer2 = bytesPool.offer(i12);
                    byteArrayOutputStream = 0;
                } else {
                    byteArrayOutputStream = new ByteArrayOutputStream(streamResultHandler.contentLength);
                }
            } catch (OutOfMemoryError unused) {
                UnitedLog.e("Stream", "allocate byte array OOM with content length=%d", Integer.valueOf(streamResultHandler.contentLength));
                byteArrayOutputStream = bArrOffer2;
            }
        } else {
            byteArrayOutputStream = bArrOffer2;
        }
        if (bArrOffer2 == null && byteArrayOutputStream == 0) {
            byteArrayOutputStream = new ByteArrayOutputStream(32768);
        }
        while (true) {
            try {
                int i13 = inputStream.read(bArrOffer);
                if (i13 != -1 && streamResultHandler.inLimit(i13)) {
                    if (byteArrayOutputStream != 0) {
                        byteArrayOutputStream.write(bArrOffer, 0, i13);
                    } else {
                        System.arraycopy(bArrOffer, 0, bArrOffer2, streamResultHandler.getReadLength(), i13);
                    }
                    if (!streamResultHandler.onProgressUpdate(i13)) {
                        z12 = true;
                        break;
                    }
                } else {
                    streamResultHandler.setupData(byteArrayOutputStream != 0 ? byteArrayOutputStream.toByteArray() : bArrOffer2);
                    if (i13 == -1) {
                        break;
                    }
                    try {
                        UnitedLog.w("Stream", "read bytes incorrect, exceed content-length=%d", Integer.valueOf(streamResultHandler.contentLength));
                        break;
                    } catch (Throwable th2) {
                        th = th2;
                        if (bytesPool != null) {
                            bytesPool.release(bArrOffer);
                            if (z12) {
                                bytesPool.release(bArrOffer2);
                            }
                        }
                        try {
                            inputStream.close();
                        } catch (Throwable unused2) {
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                z12 = true;
            }
        }
        if (bytesPool != null) {
            bytesPool.release(bArrOffer);
            if (z12) {
                bytesPool.release(bArrOffer2);
            }
        }
        try {
            inputStream.close();
        } catch (Throwable unused3) {
        }
    }
}
