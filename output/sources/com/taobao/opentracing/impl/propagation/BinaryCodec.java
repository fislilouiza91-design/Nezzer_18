package com.taobao.opentracing.impl.propagation;

import android.text.TextUtils;
import com.taobao.opentracing.api.propagation.Binary;
import com.taobao.opentracing.impl.OTSpanContext;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class BinaryCodec implements Codec<Binary> {
    private static final Charset DEFAULT_CHARSET = Charset.forName("UTF-8");

    private byte[] checkBuf(int i12, byte[] bArr) {
        return i12 <= bArr.length ? bArr : new byte[i12];
    }

    private void writeInt(ByteArrayOutputStream byteArrayOutputStream, int i12) {
        byteArrayOutputStream.write((byte) (i12 >> 24));
        byteArrayOutputStream.write((byte) (i12 >> 16));
        byteArrayOutputStream.write((byte) (i12 >> 8));
        byteArrayOutputStream.write((byte) i12);
    }

    private void writeKvPair(ByteArrayOutputStream byteArrayOutputStream, String str, String str2) {
        Charset charset = DEFAULT_CHARSET;
        byte[] bytes = str.getBytes(charset);
        int length = bytes.length;
        writeInt(byteArrayOutputStream, length);
        byteArrayOutputStream.write(bytes, 0, length);
        byte[] bytes2 = str2.getBytes(charset);
        int length2 = str2.length();
        writeInt(byteArrayOutputStream, length2);
        byteArrayOutputStream.write(bytes2, 0, length2);
    }

    private void writeString(ByteArrayOutputStream byteArrayOutputStream, String str) {
        byte[] bytes = str.getBytes(DEFAULT_CHARSET);
        int length = bytes.length;
        writeInt(byteArrayOutputStream, length);
        byteArrayOutputStream.write(bytes, 0, length);
    }

    @Override // com.taobao.opentracing.impl.propagation.Codec
    public OTSpanContext extract(Binary binary) {
        HashMap map;
        ByteBuffer byteBufferExtractionBuffer = binary.extractionBuffer();
        byteBufferExtractionBuffer.rewind();
        if (byteBufferExtractionBuffer.order() != ByteOrder.BIG_ENDIAN) {
            throw new IllegalStateException("Carrier byte order must be big endian.");
        }
        int i12 = byteBufferExtractionBuffer.getInt();
        byte[] bArr = new byte[i12];
        byteBufferExtractionBuffer.get(bArr, 0, i12);
        Charset charset = DEFAULT_CHARSET;
        String str = new String(bArr, 0, i12, charset);
        int i13 = byteBufferExtractionBuffer.getInt();
        byte[] bArr2 = new byte[i13];
        byteBufferExtractionBuffer.get(bArr2, 0, i13);
        String str2 = new String(bArr2, 0, i13, charset);
        int i14 = byteBufferExtractionBuffer.getInt();
        if (i14 > 0) {
            map = new HashMap(i14);
            byte[] bArrCheckBuf = new byte[32];
            for (int i15 = 0; i15 < i14; i15++) {
                int i16 = byteBufferExtractionBuffer.getInt();
                byte[] bArrCheckBuf2 = checkBuf(i16, bArrCheckBuf);
                byteBufferExtractionBuffer.get(bArrCheckBuf2, 0, i16);
                Charset charset2 = DEFAULT_CHARSET;
                String str3 = new String(bArrCheckBuf2, 0, i16, charset2);
                int i17 = byteBufferExtractionBuffer.getInt();
                bArrCheckBuf = checkBuf(i17, bArrCheckBuf2);
                byteBufferExtractionBuffer.get(bArrCheckBuf, 0, i17);
                map.put(str3, new String(bArrCheckBuf, 0, i17, charset2));
            }
        } else {
            map = null;
        }
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return null;
        }
        return new OTSpanContext(str, str2, map);
    }

    @Override // com.taobao.opentracing.impl.propagation.Codec
    public void inject(OTSpanContext oTSpanContext, Binary binary) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(64);
        writeString(byteArrayOutputStream, oTSpanContext.toTraceId());
        writeString(byteArrayOutputStream, oTSpanContext.toSpanId());
        writeInt(byteArrayOutputStream, oTSpanContext.baggageCount());
        for (Map.Entry<String, String> entry : oTSpanContext.baggageItems()) {
            writeKvPair(byteArrayOutputStream, entry.getKey(), entry.getValue());
        }
        int size = byteArrayOutputStream.size();
        ByteBuffer byteBufferInjectionBuffer = binary.injectionBuffer(size);
        if (byteBufferInjectionBuffer.order() != ByteOrder.BIG_ENDIAN) {
            throw new IllegalStateException("Carrier byte order must be big endian.");
        }
        byteBufferInjectionBuffer.put(byteArrayOutputStream.toByteArray(), 0, size);
    }
}
