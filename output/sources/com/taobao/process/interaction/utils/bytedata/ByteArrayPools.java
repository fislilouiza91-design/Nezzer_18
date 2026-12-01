package com.taobao.process.interaction.utils.bytedata;

import com.alibaba.wireless.security.SecExceptionCode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class ByteArrayPools {

    public static class ByteArray127Pool extends ByteArrayPool {
        public ByteArray127Pool() {
            super();
        }

        @Override // com.taobao.process.interaction.utils.bytedata.Pool
        public byte[] newObject() {
            return new byte[SecExceptionCode.SEC_ERROR_INIT_PLUGIN_UPDATED_ERROR];
        }
    }

    public static class ByteArray2Pool extends ByteArrayPool {
        public ByteArray2Pool() {
            super();
        }

        @Override // com.taobao.process.interaction.utils.bytedata.Pool
        public byte[] newObject() {
            return new byte[2];
        }
    }

    public static class ByteArray4Pool extends ByteArrayPool {
        public ByteArray4Pool() {
            super();
        }

        @Override // com.taobao.process.interaction.utils.bytedata.Pool
        public byte[] newObject() {
            return new byte[4];
        }
    }

    public static class ByteArray8Pool extends ByteArrayPool {
        public ByteArray8Pool() {
            super();
        }

        @Override // com.taobao.process.interaction.utils.bytedata.Pool
        public byte[] newObject() {
            return new byte[8];
        }
    }

    public static abstract class ByteArrayPool extends Pool<byte[]> {
        private ByteArrayPool() {
            super(1, 8);
        }

        @Override // com.taobao.process.interaction.utils.bytedata.Pool
        public synchronized void free(byte[] bArr) {
            super.free(bArr);
        }

        @Override // com.taobao.process.interaction.utils.bytedata.Pool
        public synchronized byte[] obtain() {
            return (byte[]) super.obtain();
        }
    }
}
