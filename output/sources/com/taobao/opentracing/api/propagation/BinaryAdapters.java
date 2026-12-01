package com.taobao.opentracing.api.propagation;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class BinaryAdapters {

    public static class BinaryExtractAdapter implements BinaryExtract {
        ByteBuffer buffer;

        public BinaryExtractAdapter(ByteBuffer byteBuffer) {
            this.buffer = byteBuffer;
        }

        @Override // com.taobao.opentracing.api.propagation.BinaryExtract
        public ByteBuffer extractionBuffer() {
            return this.buffer;
        }
    }

    public static class BinaryInjectAdapter implements BinaryInject {
        ByteBuffer buffer;

        public BinaryInjectAdapter(ByteBuffer byteBuffer) {
            this.buffer = byteBuffer;
        }

        @Override // com.taobao.opentracing.api.propagation.BinaryInject
        public ByteBuffer injectionBuffer(int i12) {
            if (i12 < 1) {
                throw new IllegalArgumentException("length needs to be larger than 0");
            }
            if (i12 > this.buffer.remaining()) {
                throw new AssertionError("length is larger than the backing ByteBuffer remaining length");
            }
            ByteBuffer byteBuffer = this.buffer;
            byteBuffer.limit(byteBuffer.position() + i12);
            return this.buffer;
        }
    }

    private BinaryAdapters() {
    }

    public static BinaryExtract extractionCarrier(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        return new BinaryExtractAdapter(byteBuffer);
    }

    public static BinaryInject injectionCarrier(ByteBuffer byteBuffer) {
        return new BinaryInjectAdapter(byteBuffer);
    }
}
