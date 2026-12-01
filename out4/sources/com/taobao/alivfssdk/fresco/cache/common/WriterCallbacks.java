package com.taobao.alivfssdk.fresco.cache.common;

import com.taobao.alivfssdk.fresco.common.internal.ByteStreams;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class WriterCallbacks {
    public static WriterCallback from(final InputStream inputStream) {
        return new WriterCallback() { // from class: com.taobao.alivfssdk.fresco.cache.common.WriterCallbacks.1
            @Override // com.taobao.alivfssdk.fresco.cache.common.WriterCallback
            public OutputStream write(OutputStream outputStream) throws IOException {
                ByteStreams.copy(inputStream, outputStream);
                return outputStream;
            }
        };
    }

    public static WriterCallback from(final byte[] bArr) {
        return new WriterCallback() { // from class: com.taobao.alivfssdk.fresco.cache.common.WriterCallbacks.2
            @Override // com.taobao.alivfssdk.fresco.cache.common.WriterCallback
            public OutputStream write(OutputStream outputStream) throws IOException {
                outputStream.write(bArr);
                return outputStream;
            }
        };
    }
}
