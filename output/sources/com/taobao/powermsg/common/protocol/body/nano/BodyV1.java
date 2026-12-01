package com.taobao.powermsg.common.protocol.body.nano;

import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import com.google.protobuf.nano.a;
import com.google.protobuf.nano.b;
import com.google.protobuf.nano.c;
import com.google.protobuf.nano.e;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface BodyV1 {

    public static final class Command extends c {
        private static volatile Command[] _emptyArray;
        public Map<String, String> ext;
        public int periodTime;
        public int permission;
        public int subType;
        public int type;

        public Command() {
            clear();
        }

        public static Command[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (b.f46621b) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new Command[0];
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return _emptyArray;
        }

        public static Command parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (Command) c.mergeFrom(new Command(), bArr);
        }

        public Command clear() {
            this.permission = 0;
            this.periodTime = 0;
            this.type = 0;
            this.subType = 0;
            this.ext = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.c
        public int computeSerializedSize() {
            int iComputeSerializedSize = super.computeSerializedSize();
            int i12 = this.permission;
            if (i12 != 0) {
                iComputeSerializedSize += CodedOutputByteBufferNano.b(2, i12);
            }
            int i13 = this.periodTime;
            if (i13 != 0) {
                iComputeSerializedSize += CodedOutputByteBufferNano.b(3, i13);
            }
            int i14 = this.type;
            if (i14 != 0) {
                iComputeSerializedSize += CodedOutputByteBufferNano.b(4, i14);
            }
            int i15 = this.subType;
            if (i15 != 0) {
                iComputeSerializedSize += CodedOutputByteBufferNano.b(5, i15);
            }
            Map<String, String> map = this.ext;
            return map != null ? b.a(6, 9, map) + iComputeSerializedSize : iComputeSerializedSize;
        }

        @Override // com.google.protobuf.nano.c
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i12 = this.permission;
            if (i12 != 0) {
                codedOutputByteBufferNano.n(2, i12);
            }
            int i13 = this.periodTime;
            if (i13 != 0) {
                codedOutputByteBufferNano.n(3, i13);
            }
            int i14 = this.type;
            if (i14 != 0) {
                codedOutputByteBufferNano.n(4, i14);
            }
            int i15 = this.subType;
            if (i15 != 0) {
                codedOutputByteBufferNano.n(5, i15);
            }
            Map<String, String> map = this.ext;
            if (map != null) {
                b.d(codedOutputByteBufferNano, map, 6, 9);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        public static Command parseFrom(a aVar) throws IOException {
            return new Command().mergeFrom(aVar);
        }

        @Override // com.google.protobuf.nano.c
        public Command mergeFrom(a aVar) throws IOException {
            while (true) {
                int iK = aVar.k();
                if (iK == 0) {
                    break;
                }
                if (iK == 16) {
                    this.permission = aVar.h();
                } else if (iK == 24) {
                    this.periodTime = aVar.h();
                } else if (iK == 32) {
                    this.type = aVar.h();
                } else if (iK == 40) {
                    this.subType = aVar.h();
                } else if (iK == 50) {
                    this.ext = b.b(aVar, this.ext, 9, 18);
                } else if (!aVar.l(iK)) {
                    break;
                }
            }
            return this;
        }
    }

    public static final class Count extends c {
        private static volatile Count[] _emptyArray;
        public Map<String, Double> expression;

        public Count() {
            clear();
        }

        public static Count[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (b.f46621b) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new Count[0];
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return _emptyArray;
        }

        public static Count parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (Count) c.mergeFrom(new Count(), bArr);
        }

        public Count clear() {
            this.expression = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.c
        public int computeSerializedSize() {
            int iComputeSerializedSize = super.computeSerializedSize();
            Map<String, Double> map = this.expression;
            return map != null ? b.a(1, 1, map) + iComputeSerializedSize : iComputeSerializedSize;
        }

        @Override // com.google.protobuf.nano.c
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            Map<String, Double> map = this.expression;
            if (map != null) {
                b.d(codedOutputByteBufferNano, map, 1, 1);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        public static Count parseFrom(a aVar) throws IOException {
            return new Count().mergeFrom(aVar);
        }

        @Override // com.google.protobuf.nano.c
        public Count mergeFrom(a aVar) throws IOException {
            while (true) {
                int iK = aVar.k();
                if (iK == 0) {
                    break;
                }
                if (iK == 10) {
                    this.expression = b.b(aVar, this.expression, 1, 17);
                } else if (!aVar.l(iK)) {
                    break;
                }
            }
            return this;
        }
    }

    public static final class Monitor extends c {
        private static volatile Monitor[] _emptyArray;
        public String data;
        public String sdkVersion;

        public Monitor() {
            clear();
        }

        public static Monitor[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (b.f46621b) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new Monitor[0];
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return _emptyArray;
        }

        public static Monitor parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (Monitor) c.mergeFrom(new Monitor(), bArr);
        }

        public Monitor clear() {
            this.sdkVersion = "";
            this.data = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.c
        public int computeSerializedSize() {
            int iComputeSerializedSize = super.computeSerializedSize();
            if (!this.sdkVersion.equals("")) {
                iComputeSerializedSize += CodedOutputByteBufferNano.g(1, this.sdkVersion);
            }
            return !this.data.equals("") ? CodedOutputByteBufferNano.g(2, this.data) + iComputeSerializedSize : iComputeSerializedSize;
        }

        @Override // com.google.protobuf.nano.c
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            if (!this.sdkVersion.equals("")) {
                codedOutputByteBufferNano.v(1, this.sdkVersion);
            }
            if (!this.data.equals("")) {
                codedOutputByteBufferNano.v(2, this.data);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        public static Monitor parseFrom(a aVar) throws IOException {
            return new Monitor().mergeFrom(aVar);
        }

        @Override // com.google.protobuf.nano.c
        public Monitor mergeFrom(a aVar) throws IOException {
            while (true) {
                int iK = aVar.k();
                if (iK == 0) {
                    break;
                }
                if (iK == 10) {
                    this.sdkVersion = aVar.j();
                } else if (iK == 18) {
                    this.data = aVar.j();
                } else if (!aVar.l(iK)) {
                    break;
                }
            }
            return this;
        }
    }

    public static final class Msg extends c {
        private static volatile Msg[] _emptyArray;
        public String from;
        public boolean sendFullTags;
        public String[] sendTags;
        public long timestamp;
        public String to;

        public Msg() {
            clear();
        }

        public static Msg[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (b.f46621b) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new Msg[0];
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return _emptyArray;
        }

        public static Msg parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (Msg) c.mergeFrom(new Msg(), bArr);
        }

        public Msg clear() {
            this.from = "";
            this.to = "";
            this.timestamp = 0L;
            this.sendFullTags = false;
            this.sendTags = e.f46622a;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.c
        public int computeSerializedSize() {
            int iComputeSerializedSize = super.computeSerializedSize();
            if (!this.from.equals("")) {
                iComputeSerializedSize += CodedOutputByteBufferNano.g(2, this.from);
            }
            if (!this.to.equals("")) {
                iComputeSerializedSize += CodedOutputByteBufferNano.g(3, this.to);
            }
            long j12 = this.timestamp;
            if (j12 != 0) {
                iComputeSerializedSize += CodedOutputByteBufferNano.c(4, j12);
            }
            if (this.sendFullTags) {
                iComputeSerializedSize += CodedOutputByteBufferNano.h(5) + 1;
            }
            String[] strArr = this.sendTags;
            if (strArr == null || strArr.length <= 0) {
                return iComputeSerializedSize;
            }
            int i12 = 0;
            int iE = 0;
            int i13 = 0;
            while (true) {
                String[] strArr2 = this.sendTags;
                if (i12 >= strArr2.length) {
                    return iComputeSerializedSize + iE + i13;
                }
                String str = strArr2[i12];
                if (str != null) {
                    i13++;
                    int iK = CodedOutputByteBufferNano.k(str);
                    iE = CodedOutputByteBufferNano.e(iK) + iK + iE;
                }
                i12++;
            }
        }

        @Override // com.google.protobuf.nano.c
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            if (!this.from.equals("")) {
                codedOutputByteBufferNano.v(2, this.from);
            }
            if (!this.to.equals("")) {
                codedOutputByteBufferNano.v(3, this.to);
            }
            long j12 = this.timestamp;
            if (j12 != 0) {
                codedOutputByteBufferNano.o(4, j12);
            }
            boolean z12 = this.sendFullTags;
            int i12 = 0;
            if (z12) {
                codedOutputByteBufferNano.w(5, 0);
                codedOutputByteBufferNano.q(z12 ? 1 : 0);
            }
            String[] strArr = this.sendTags;
            if (strArr != null && strArr.length > 0) {
                while (true) {
                    String[] strArr2 = this.sendTags;
                    if (i12 >= strArr2.length) {
                        break;
                    }
                    String str = strArr2[i12];
                    if (str != null) {
                        codedOutputByteBufferNano.v(6, str);
                    }
                    i12++;
                }
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        public static Msg parseFrom(a aVar) throws IOException {
            return new Msg().mergeFrom(aVar);
        }

        @Override // com.google.protobuf.nano.c
        public Msg mergeFrom(a aVar) throws IOException {
            while (true) {
                int iK = aVar.k();
                if (iK == 0) {
                    break;
                }
                if (iK == 18) {
                    this.from = aVar.j();
                } else if (iK == 26) {
                    this.to = aVar.j();
                } else if (iK != 32) {
                    if (iK == 40) {
                        this.sendFullTags = aVar.h() != 0;
                    } else if (iK == 50) {
                        int iA = e.a(aVar, 50);
                        String[] strArr = this.sendTags;
                        int length = strArr == null ? 0 : strArr.length;
                        int i12 = iA + length;
                        String[] strArr2 = new String[i12];
                        if (length != 0) {
                            System.arraycopy(strArr, 0, strArr2, 0, length);
                        }
                        while (length < i12 - 1) {
                            strArr2[length] = aVar.j();
                            aVar.k();
                            length++;
                        }
                        strArr2[length] = aVar.j();
                        this.sendTags = strArr2;
                    } else if (!aVar.l(iK)) {
                        break;
                    }
                } else {
                    this.timestamp = aVar.i();
                }
            }
            return this;
        }
    }

    public static final class P2p extends c {
        private static volatile P2p[] _emptyArray;
        public String traceId;

        public P2p() {
            clear();
        }

        public static P2p[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (b.f46621b) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new P2p[0];
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return _emptyArray;
        }

        public static P2p parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (P2p) c.mergeFrom(new P2p(), bArr);
        }

        public P2p clear() {
            this.traceId = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.c
        public int computeSerializedSize() {
            int iComputeSerializedSize = super.computeSerializedSize();
            return !this.traceId.equals("") ? CodedOutputByteBufferNano.g(1, this.traceId) + iComputeSerializedSize : iComputeSerializedSize;
        }

        @Override // com.google.protobuf.nano.c
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            if (!this.traceId.equals("")) {
                codedOutputByteBufferNano.v(1, this.traceId);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        public static P2p parseFrom(a aVar) throws IOException {
            return new P2p().mergeFrom(aVar);
        }

        @Override // com.google.protobuf.nano.c
        public P2p mergeFrom(a aVar) throws IOException {
            while (true) {
                int iK = aVar.k();
                if (iK == 0) {
                    break;
                }
                if (iK == 10) {
                    this.traceId = aVar.j();
                } else if (!aVar.l(iK)) {
                    break;
                }
            }
            return this;
        }
    }

    public static final class Report extends c {
        private static volatile Report[] _emptyArray;
        public String bizTag;
        public String ext;
        public int preSubType;
        public int source;
        public long timestamp;

        public Report() {
            clear();
        }

        public static Report[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (b.f46621b) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new Report[0];
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return _emptyArray;
        }

        public static Report parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (Report) c.mergeFrom(new Report(), bArr);
        }

        public Report clear() {
            this.bizTag = "";
            this.preSubType = 0;
            this.source = 0;
            this.timestamp = 0L;
            this.ext = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.c
        public int computeSerializedSize() {
            int iComputeSerializedSize = super.computeSerializedSize();
            if (!this.bizTag.equals("")) {
                iComputeSerializedSize += CodedOutputByteBufferNano.g(1, this.bizTag);
            }
            int i12 = this.preSubType;
            if (i12 != 0) {
                iComputeSerializedSize += CodedOutputByteBufferNano.b(2, i12);
            }
            int i13 = this.source;
            if (i13 != 0) {
                iComputeSerializedSize += CodedOutputByteBufferNano.b(3, i13);
            }
            long j12 = this.timestamp;
            if (j12 != 0) {
                iComputeSerializedSize += CodedOutputByteBufferNano.c(4, j12);
            }
            return !this.ext.equals("") ? CodedOutputByteBufferNano.g(5, this.ext) + iComputeSerializedSize : iComputeSerializedSize;
        }

        @Override // com.google.protobuf.nano.c
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            if (!this.bizTag.equals("")) {
                codedOutputByteBufferNano.v(1, this.bizTag);
            }
            int i12 = this.preSubType;
            if (i12 != 0) {
                codedOutputByteBufferNano.n(2, i12);
            }
            int i13 = this.source;
            if (i13 != 0) {
                codedOutputByteBufferNano.n(3, i13);
            }
            long j12 = this.timestamp;
            if (j12 != 0) {
                codedOutputByteBufferNano.o(4, j12);
            }
            if (!this.ext.equals("")) {
                codedOutputByteBufferNano.v(5, this.ext);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        public static Report parseFrom(a aVar) throws IOException {
            return new Report().mergeFrom(aVar);
        }

        @Override // com.google.protobuf.nano.c
        public Report mergeFrom(a aVar) throws IOException {
            while (true) {
                int iK = aVar.k();
                if (iK == 0) {
                    break;
                }
                if (iK == 10) {
                    this.bizTag = aVar.j();
                } else if (iK == 16) {
                    this.preSubType = aVar.h();
                } else if (iK == 24) {
                    this.source = aVar.h();
                } else if (iK == 32) {
                    this.timestamp = aVar.i();
                } else if (iK == 42) {
                    this.ext = aVar.j();
                } else if (!aVar.l(iK)) {
                    break;
                }
            }
            return this;
        }
    }

    public static final class Request extends c {
        private static volatile Request[] _emptyArray;
        public String bizTag;
        public long index;
        public int pageSize;
        public int role;

        public Request() {
            clear();
        }

        public static Request[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (b.f46621b) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new Request[0];
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return _emptyArray;
        }

        public static Request parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (Request) c.mergeFrom(new Request(), bArr);
        }

        public Request clear() {
            this.index = 0L;
            this.pageSize = 0;
            this.role = 0;
            this.bizTag = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.c
        public int computeSerializedSize() {
            int iComputeSerializedSize = super.computeSerializedSize();
            long j12 = this.index;
            if (j12 != 0) {
                iComputeSerializedSize += CodedOutputByteBufferNano.c(1, j12);
            }
            int i12 = this.pageSize;
            if (i12 != 0) {
                iComputeSerializedSize += CodedOutputByteBufferNano.b(2, i12);
            }
            int i13 = this.role;
            if (i13 != 0) {
                iComputeSerializedSize += CodedOutputByteBufferNano.b(3, i13);
            }
            return !this.bizTag.equals("") ? CodedOutputByteBufferNano.g(4, this.bizTag) + iComputeSerializedSize : iComputeSerializedSize;
        }

        @Override // com.google.protobuf.nano.c
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            long j12 = this.index;
            if (j12 != 0) {
                codedOutputByteBufferNano.o(1, j12);
            }
            int i12 = this.pageSize;
            if (i12 != 0) {
                codedOutputByteBufferNano.n(2, i12);
            }
            int i13 = this.role;
            if (i13 != 0) {
                codedOutputByteBufferNano.n(3, i13);
            }
            if (!this.bizTag.equals("")) {
                codedOutputByteBufferNano.v(4, this.bizTag);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        public static Request parseFrom(a aVar) throws IOException {
            return new Request().mergeFrom(aVar);
        }

        @Override // com.google.protobuf.nano.c
        public Request mergeFrom(a aVar) throws IOException {
            while (true) {
                int iK = aVar.k();
                if (iK == 0) {
                    break;
                }
                if (iK == 8) {
                    this.index = aVar.i();
                } else if (iK == 16) {
                    this.pageSize = aVar.h();
                } else if (iK == 24) {
                    this.role = aVar.h();
                } else if (iK == 34) {
                    this.bizTag = aVar.j();
                } else if (!aVar.l(iK)) {
                    break;
                }
            }
            return this;
        }
    }

    public static final class Subscribe extends c {
        private static volatile Subscribe[] _emptyArray;
        public String bizTag;
        public String ext;
        public String from;
        public int period;
        public int role;
        public long timestamp;

        public Subscribe() {
            clear();
        }

        public static Subscribe[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (b.f46621b) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new Subscribe[0];
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return _emptyArray;
        }

        public static Subscribe parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (Subscribe) c.mergeFrom(new Subscribe(), bArr);
        }

        public Subscribe clear() {
            this.from = "";
            this.role = 0;
            this.bizTag = "";
            this.period = 0;
            this.ext = "";
            this.timestamp = 0L;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.c
        public int computeSerializedSize() {
            int iComputeSerializedSize = super.computeSerializedSize();
            if (!this.from.equals("")) {
                iComputeSerializedSize += CodedOutputByteBufferNano.g(1, this.from);
            }
            int i12 = this.role;
            if (i12 != 0) {
                iComputeSerializedSize += CodedOutputByteBufferNano.b(2, i12);
            }
            if (!this.bizTag.equals("")) {
                iComputeSerializedSize += CodedOutputByteBufferNano.g(3, this.bizTag);
            }
            int i13 = this.period;
            if (i13 != 0) {
                iComputeSerializedSize += CodedOutputByteBufferNano.b(4, i13);
            }
            if (!this.ext.equals("")) {
                iComputeSerializedSize += CodedOutputByteBufferNano.g(5, this.ext);
            }
            long j12 = this.timestamp;
            return j12 != 0 ? CodedOutputByteBufferNano.c(6, j12) + iComputeSerializedSize : iComputeSerializedSize;
        }

        @Override // com.google.protobuf.nano.c
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            if (!this.from.equals("")) {
                codedOutputByteBufferNano.v(1, this.from);
            }
            int i12 = this.role;
            if (i12 != 0) {
                codedOutputByteBufferNano.n(2, i12);
            }
            if (!this.bizTag.equals("")) {
                codedOutputByteBufferNano.v(3, this.bizTag);
            }
            int i13 = this.period;
            if (i13 != 0) {
                codedOutputByteBufferNano.n(4, i13);
            }
            if (!this.ext.equals("")) {
                codedOutputByteBufferNano.v(5, this.ext);
            }
            long j12 = this.timestamp;
            if (j12 != 0) {
                codedOutputByteBufferNano.o(6, j12);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        public static Subscribe parseFrom(a aVar) throws IOException {
            return new Subscribe().mergeFrom(aVar);
        }

        @Override // com.google.protobuf.nano.c
        public Subscribe mergeFrom(a aVar) throws IOException {
            while (true) {
                int iK = aVar.k();
                if (iK == 0) {
                    break;
                }
                if (iK == 10) {
                    this.from = aVar.j();
                } else if (iK == 16) {
                    this.role = aVar.h();
                } else if (iK == 26) {
                    this.bizTag = aVar.j();
                } else if (iK == 32) {
                    this.period = aVar.h();
                } else if (iK == 42) {
                    this.ext = aVar.j();
                } else if (iK == 48) {
                    this.timestamp = aVar.i();
                } else if (!aVar.l(iK)) {
                    break;
                }
            }
            return this;
        }
    }
}
