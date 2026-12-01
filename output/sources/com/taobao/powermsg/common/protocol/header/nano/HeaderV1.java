package com.taobao.powermsg.common.protocol.header.nano;

import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import com.google.protobuf.nano.a;
import com.google.protobuf.nano.b;
import com.google.protobuf.nano.c;
import com.taobao.metrickit.event.EventCenter;
import com.uc.crashsdk.export.CrashStatKey;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface HeaderV1 {

    public static final class Header extends c {
        private static volatile Header[] _emptyArray;
        public String appVersion;
        public Config config;
        public String messageId;
        public int monitorTag;
        public int platform;
        public int priority;
        public String sdkVersion;
        public int statusCode;
        public int subType;
        public String token;
        public String topic;
        public String userId;

        public static final class Config extends c {
            private static volatile Config[] _emptyArray;
            public int configVersion;
            public int delayRate;

            public Config() {
                clear();
            }

            public static Config[] emptyArray() {
                if (_emptyArray == null) {
                    synchronized (b.f46621b) {
                        try {
                            if (_emptyArray == null) {
                                _emptyArray = new Config[0];
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                return _emptyArray;
            }

            public static Config parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
                return (Config) c.mergeFrom(new Config(), bArr);
            }

            public Config clear() {
                this.configVersion = 0;
                this.delayRate = 0;
                this.cachedSize = -1;
                return this;
            }

            @Override // com.google.protobuf.nano.c
            public int computeSerializedSize() {
                int iComputeSerializedSize = super.computeSerializedSize();
                int i12 = this.configVersion;
                if (i12 != 0) {
                    iComputeSerializedSize += CodedOutputByteBufferNano.b(1, i12);
                }
                int i13 = this.delayRate;
                return i13 != 0 ? CodedOutputByteBufferNano.b(2, i13) + iComputeSerializedSize : iComputeSerializedSize;
            }

            @Override // com.google.protobuf.nano.c
            public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
                int i12 = this.configVersion;
                if (i12 != 0) {
                    codedOutputByteBufferNano.n(1, i12);
                }
                int i13 = this.delayRate;
                if (i13 != 0) {
                    codedOutputByteBufferNano.n(2, i13);
                }
                super.writeTo(codedOutputByteBufferNano);
            }

            public static Config parseFrom(a aVar) throws IOException {
                return new Config().mergeFrom(aVar);
            }

            @Override // com.google.protobuf.nano.c
            public Config mergeFrom(a aVar) throws IOException {
                while (true) {
                    int iK = aVar.k();
                    if (iK == 0) {
                        break;
                    }
                    if (iK == 8) {
                        this.configVersion = aVar.h();
                    } else if (iK == 16) {
                        this.delayRate = aVar.h();
                    } else if (!aVar.l(iK)) {
                        break;
                    }
                }
                return this;
            }
        }

        public Header() {
            clear();
        }

        public static Header[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (b.f46621b) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new Header[0];
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return _emptyArray;
        }

        public static Header parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (Header) c.mergeFrom(new Header(), bArr);
        }

        public Header clear() {
            this.topic = "";
            this.priority = 0;
            this.statusCode = 0;
            this.sdkVersion = "";
            this.appVersion = "";
            this.messageId = "";
            this.subType = 0;
            this.userId = "";
            this.token = "";
            this.monitorTag = 0;
            this.config = null;
            this.platform = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.c
        public int computeSerializedSize() {
            int iComputeSerializedSize = super.computeSerializedSize();
            if (!this.topic.equals("")) {
                iComputeSerializedSize += CodedOutputByteBufferNano.g(1, this.topic);
            }
            int i12 = this.priority;
            if (i12 != 0) {
                iComputeSerializedSize += CodedOutputByteBufferNano.b(2, i12);
            }
            int i13 = this.statusCode;
            if (i13 != 0) {
                iComputeSerializedSize += CodedOutputByteBufferNano.b(3, i13);
            }
            if (!this.sdkVersion.equals("")) {
                iComputeSerializedSize += CodedOutputByteBufferNano.g(4, this.sdkVersion);
            }
            if (!this.appVersion.equals("")) {
                iComputeSerializedSize += CodedOutputByteBufferNano.g(5, this.appVersion);
            }
            if (!this.messageId.equals("")) {
                iComputeSerializedSize += CodedOutputByteBufferNano.g(6, this.messageId);
            }
            int i14 = this.subType;
            if (i14 != 0) {
                iComputeSerializedSize += CodedOutputByteBufferNano.b(7, i14);
            }
            if (!this.userId.equals("")) {
                iComputeSerializedSize += CodedOutputByteBufferNano.g(8, this.userId);
            }
            if (!this.token.equals("")) {
                iComputeSerializedSize += CodedOutputByteBufferNano.g(9, this.token);
            }
            int i15 = this.monitorTag;
            if (i15 != 0) {
                iComputeSerializedSize += CodedOutputByteBufferNano.b(10, i15);
            }
            Config config = this.config;
            if (config != null) {
                iComputeSerializedSize += CodedOutputByteBufferNano.d(11, config);
            }
            int i16 = this.platform;
            return i16 != 0 ? CodedOutputByteBufferNano.b(12, i16) + iComputeSerializedSize : iComputeSerializedSize;
        }

        @Override // com.google.protobuf.nano.c
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            if (!this.topic.equals("")) {
                codedOutputByteBufferNano.v(1, this.topic);
            }
            int i12 = this.priority;
            if (i12 != 0) {
                codedOutputByteBufferNano.n(2, i12);
            }
            int i13 = this.statusCode;
            if (i13 != 0) {
                codedOutputByteBufferNano.n(3, i13);
            }
            if (!this.sdkVersion.equals("")) {
                codedOutputByteBufferNano.v(4, this.sdkVersion);
            }
            if (!this.appVersion.equals("")) {
                codedOutputByteBufferNano.v(5, this.appVersion);
            }
            if (!this.messageId.equals("")) {
                codedOutputByteBufferNano.v(6, this.messageId);
            }
            int i14 = this.subType;
            if (i14 != 0) {
                codedOutputByteBufferNano.n(7, i14);
            }
            if (!this.userId.equals("")) {
                codedOutputByteBufferNano.v(8, this.userId);
            }
            if (!this.token.equals("")) {
                codedOutputByteBufferNano.v(9, this.token);
            }
            int i15 = this.monitorTag;
            if (i15 != 0) {
                codedOutputByteBufferNano.n(10, i15);
            }
            Config config = this.config;
            if (config != null) {
                codedOutputByteBufferNano.p(11, config);
            }
            int i16 = this.platform;
            if (i16 != 0) {
                codedOutputByteBufferNano.n(12, i16);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        public static Header parseFrom(a aVar) throws IOException {
            return new Header().mergeFrom(aVar);
        }

        @Override // com.google.protobuf.nano.c
        public Header mergeFrom(a aVar) throws IOException {
            while (true) {
                int iK = aVar.k();
                switch (iK) {
                    case 0:
                        break;
                    case 10:
                        this.topic = aVar.j();
                        break;
                    case 16:
                        this.priority = aVar.h();
                        break;
                    case 24:
                        this.statusCode = aVar.h();
                        break;
                    case 34:
                        this.sdkVersion = aVar.j();
                        break;
                    case 42:
                        this.appVersion = aVar.j();
                        break;
                    case 50:
                        this.messageId = aVar.j();
                        break;
                    case CrashStatKey.UNEXP_USER_REQUESTED_TIMES /* 56 */:
                        this.subType = aVar.h();
                        break;
                    case 66:
                        this.userId = aVar.j();
                        break;
                    case 74:
                        this.token = aVar.j();
                        break;
                    case 80:
                        this.monitorTag = aVar.h();
                        break;
                    case EventCenter.EVENT_POWER_CONNECTED /* 90 */:
                        if (this.config == null) {
                            this.config = new Config();
                        }
                        aVar.b(this.config);
                        break;
                    case 96:
                        this.platform = aVar.h();
                        break;
                    default:
                        if (!aVar.l(iK)) {
                        }
                        break;
                }
            }
            return this;
        }
    }
}
