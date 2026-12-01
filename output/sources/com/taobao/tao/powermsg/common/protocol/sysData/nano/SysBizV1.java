package com.taobao.tao.powermsg.common.protocol.sysData.nano;

import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import com.google.protobuf.nano.a;
import com.google.protobuf.nano.b;
import com.google.protobuf.nano.c;
import com.google.protobuf.nano.e;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface SysBizV1 {

    public static final class CountInfo extends c {
        private static volatile CountInfo[] _emptyArray;
        public Map<String, Long> value;

        public CountInfo() {
            clear();
        }

        public static CountInfo[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (b.f46621b) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new CountInfo[0];
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return _emptyArray;
        }

        public static CountInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (CountInfo) c.mergeFrom(new CountInfo(), bArr);
        }

        public CountInfo clear() {
            this.value = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.c
        public int computeSerializedSize() {
            int iComputeSerializedSize = super.computeSerializedSize();
            Map<String, Long> map = this.value;
            return map != null ? b.a(1, 3, map) + iComputeSerializedSize : iComputeSerializedSize;
        }

        @Override // com.google.protobuf.nano.c
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            Map<String, Long> map = this.value;
            if (map != null) {
                b.d(codedOutputByteBufferNano, map, 1, 3);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        public static CountInfo parseFrom(a aVar) throws IOException {
            return new CountInfo().mergeFrom(aVar);
        }

        @Override // com.google.protobuf.nano.c
        public CountInfo mergeFrom(a aVar) throws IOException {
            while (true) {
                int iK = aVar.k();
                if (iK == 0) {
                    break;
                }
                if (iK == 10) {
                    this.value = b.b(aVar, this.value, 3, 16);
                } else if (!aVar.l(iK)) {
                    break;
                }
            }
            return this;
        }
    }

    public static final class JoinNotify extends c {
        private static volatile JoinNotify[] _emptyArray;
        public Map<String, String> addUsers;
        public int onlineCount;
        public long pageViewCount;
        public int totalCount;

        public JoinNotify() {
            clear();
        }

        public static JoinNotify[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (b.f46621b) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new JoinNotify[0];
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return _emptyArray;
        }

        public static JoinNotify parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (JoinNotify) c.mergeFrom(new JoinNotify(), bArr);
        }

        public JoinNotify clear() {
            this.totalCount = 0;
            this.onlineCount = 0;
            this.addUsers = null;
            this.pageViewCount = 0L;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.c
        public int computeSerializedSize() {
            int iComputeSerializedSize = super.computeSerializedSize();
            int i12 = this.totalCount;
            if (i12 != 0) {
                iComputeSerializedSize += CodedOutputByteBufferNano.b(1, i12);
            }
            int i13 = this.onlineCount;
            if (i13 != 0) {
                iComputeSerializedSize += CodedOutputByteBufferNano.b(2, i13);
            }
            Map<String, String> map = this.addUsers;
            if (map != null) {
                iComputeSerializedSize += b.a(3, 9, map);
            }
            long j12 = this.pageViewCount;
            return j12 != 0 ? CodedOutputByteBufferNano.c(4, j12) + iComputeSerializedSize : iComputeSerializedSize;
        }

        @Override // com.google.protobuf.nano.c
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i12 = this.totalCount;
            if (i12 != 0) {
                codedOutputByteBufferNano.n(1, i12);
            }
            int i13 = this.onlineCount;
            if (i13 != 0) {
                codedOutputByteBufferNano.n(2, i13);
            }
            Map<String, String> map = this.addUsers;
            if (map != null) {
                b.d(codedOutputByteBufferNano, map, 3, 9);
            }
            long j12 = this.pageViewCount;
            if (j12 != 0) {
                codedOutputByteBufferNano.o(4, j12);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        public static JoinNotify parseFrom(a aVar) throws IOException {
            return new JoinNotify().mergeFrom(aVar);
        }

        @Override // com.google.protobuf.nano.c
        public JoinNotify mergeFrom(a aVar) throws IOException {
            while (true) {
                int iK = aVar.k();
                if (iK == 0) {
                    break;
                }
                if (iK == 8) {
                    this.totalCount = aVar.h();
                } else if (iK == 16) {
                    this.onlineCount = aVar.h();
                } else if (iK == 26) {
                    this.addUsers = b.b(aVar, this.addUsers, 9, 18);
                } else if (iK == 32) {
                    this.pageViewCount = aVar.i();
                } else if (!aVar.l(iK)) {
                    break;
                }
            }
            return this;
        }
    }

    public static final class PullMsgInfo extends c {
        private static volatile PullMsgInfo[] _emptyArray;
        public long offset;
        public int period;
        public PullMsg[] pullMsg;
        public int role;

        public static final class PullMsg extends c {
            private static volatile PullMsg[] _emptyArray;
            public byte[] messages;
            public long offset;

            public PullMsg() {
                clear();
            }

            public static PullMsg[] emptyArray() {
                if (_emptyArray == null) {
                    synchronized (b.f46621b) {
                        try {
                            if (_emptyArray == null) {
                                _emptyArray = new PullMsg[0];
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                return _emptyArray;
            }

            public static PullMsg parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
                return (PullMsg) c.mergeFrom(new PullMsg(), bArr);
            }

            public PullMsg clear() {
                this.offset = 0L;
                this.messages = e.f46623b;
                this.cachedSize = -1;
                return this;
            }

            @Override // com.google.protobuf.nano.c
            public int computeSerializedSize() {
                int iComputeSerializedSize = super.computeSerializedSize();
                long j12 = this.offset;
                if (j12 != 0) {
                    iComputeSerializedSize += CodedOutputByteBufferNano.c(1, j12);
                }
                if (Arrays.equals(this.messages, e.f46623b)) {
                    return iComputeSerializedSize;
                }
                byte[] bArr = this.messages;
                return CodedOutputByteBufferNano.e(bArr.length) + bArr.length + CodedOutputByteBufferNano.h(2) + iComputeSerializedSize;
            }

            @Override // com.google.protobuf.nano.c
            public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
                long j12 = this.offset;
                if (j12 != 0) {
                    codedOutputByteBufferNano.o(1, j12);
                }
                if (!Arrays.equals(this.messages, e.f46623b)) {
                    codedOutputByteBufferNano.l(2, this.messages);
                }
                super.writeTo(codedOutputByteBufferNano);
            }

            public static PullMsg parseFrom(a aVar) throws IOException {
                return new PullMsg().mergeFrom(aVar);
            }

            @Override // com.google.protobuf.nano.c
            public PullMsg mergeFrom(a aVar) throws IOException {
                while (true) {
                    int iK = aVar.k();
                    if (iK == 0) {
                        break;
                    }
                    if (iK == 8) {
                        this.offset = aVar.i();
                    } else if (iK == 18) {
                        this.messages = aVar.a();
                    } else if (!aVar.l(iK)) {
                        break;
                    }
                }
                return this;
            }
        }

        public PullMsgInfo() {
            clear();
        }

        public static PullMsgInfo[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (b.f46621b) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new PullMsgInfo[0];
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return _emptyArray;
        }

        public static PullMsgInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (PullMsgInfo) c.mergeFrom(new PullMsgInfo(), bArr);
        }

        public PullMsgInfo clear() {
            this.offset = 0L;
            this.role = 0;
            this.period = 0;
            this.pullMsg = PullMsg.emptyArray();
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.c
        public int computeSerializedSize() {
            int iComputeSerializedSize = super.computeSerializedSize();
            long j12 = this.offset;
            if (j12 != 0) {
                iComputeSerializedSize += CodedOutputByteBufferNano.c(1, j12);
            }
            int i12 = this.role;
            if (i12 != 0) {
                iComputeSerializedSize += CodedOutputByteBufferNano.b(2, i12);
            }
            int i13 = this.period;
            if (i13 != 0) {
                iComputeSerializedSize += CodedOutputByteBufferNano.b(3, i13);
            }
            PullMsg[] pullMsgArr = this.pullMsg;
            if (pullMsgArr != null && pullMsgArr.length > 0) {
                int i14 = 0;
                while (true) {
                    PullMsg[] pullMsgArr2 = this.pullMsg;
                    if (i14 >= pullMsgArr2.length) {
                        break;
                    }
                    PullMsg pullMsg = pullMsgArr2[i14];
                    if (pullMsg != null) {
                        iComputeSerializedSize = CodedOutputByteBufferNano.d(4, pullMsg) + iComputeSerializedSize;
                    }
                    i14++;
                }
            }
            return iComputeSerializedSize;
        }

        @Override // com.google.protobuf.nano.c
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            long j12 = this.offset;
            if (j12 != 0) {
                codedOutputByteBufferNano.o(1, j12);
            }
            int i12 = this.role;
            if (i12 != 0) {
                codedOutputByteBufferNano.n(2, i12);
            }
            int i13 = this.period;
            if (i13 != 0) {
                codedOutputByteBufferNano.n(3, i13);
            }
            PullMsg[] pullMsgArr = this.pullMsg;
            if (pullMsgArr != null && pullMsgArr.length > 0) {
                int i14 = 0;
                while (true) {
                    PullMsg[] pullMsgArr2 = this.pullMsg;
                    if (i14 >= pullMsgArr2.length) {
                        break;
                    }
                    PullMsg pullMsg = pullMsgArr2[i14];
                    if (pullMsg != null) {
                        codedOutputByteBufferNano.p(4, pullMsg);
                    }
                    i14++;
                }
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        public static PullMsgInfo parseFrom(a aVar) throws IOException {
            return new PullMsgInfo().mergeFrom(aVar);
        }

        @Override // com.google.protobuf.nano.c
        public PullMsgInfo mergeFrom(a aVar) throws IOException {
            while (true) {
                int iK = aVar.k();
                if (iK == 0) {
                    break;
                }
                if (iK == 8) {
                    this.offset = aVar.i();
                } else if (iK == 16) {
                    this.role = aVar.h();
                } else if (iK == 24) {
                    this.period = aVar.h();
                } else if (iK == 34) {
                    int iA = e.a(aVar, 34);
                    PullMsg[] pullMsgArr = this.pullMsg;
                    int length = pullMsgArr == null ? 0 : pullMsgArr.length;
                    int i12 = iA + length;
                    PullMsg[] pullMsgArr2 = new PullMsg[i12];
                    if (length != 0) {
                        System.arraycopy(pullMsgArr, 0, pullMsgArr2, 0, length);
                    }
                    while (length < i12 - 1) {
                        PullMsg pullMsg = new PullMsg();
                        pullMsgArr2[length] = pullMsg;
                        aVar.b(pullMsg);
                        aVar.k();
                        length++;
                    }
                    PullMsg pullMsg2 = new PullMsg();
                    pullMsgArr2[length] = pullMsg2;
                    aVar.b(pullMsg2);
                    this.pullMsg = pullMsgArr2;
                } else if (!aVar.l(iK)) {
                    break;
                }
            }
            return this;
        }
    }

    public static final class TextMessage extends c {
        private static volatile TextMessage[] _emptyArray;
        public String message;
        public Map<String, String> params;

        public TextMessage() {
            clear();
        }

        public static TextMessage[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (b.f46621b) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new TextMessage[0];
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return _emptyArray;
        }

        public static TextMessage parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (TextMessage) c.mergeFrom(new TextMessage(), bArr);
        }

        public TextMessage clear() {
            this.message = "";
            this.params = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.c
        public int computeSerializedSize() {
            int iComputeSerializedSize = super.computeSerializedSize();
            if (!this.message.equals("")) {
                iComputeSerializedSize += CodedOutputByteBufferNano.g(1, this.message);
            }
            Map<String, String> map = this.params;
            return map != null ? b.a(2, 9, map) + iComputeSerializedSize : iComputeSerializedSize;
        }

        @Override // com.google.protobuf.nano.c
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            if (!this.message.equals("")) {
                codedOutputByteBufferNano.v(1, this.message);
            }
            Map<String, String> map = this.params;
            if (map != null) {
                b.d(codedOutputByteBufferNano, map, 2, 9);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        public static TextMessage parseFrom(a aVar) throws IOException {
            return new TextMessage().mergeFrom(aVar);
        }

        @Override // com.google.protobuf.nano.c
        public TextMessage mergeFrom(a aVar) throws IOException {
            while (true) {
                int iK = aVar.k();
                if (iK == 0) {
                    break;
                }
                if (iK == 10) {
                    this.message = aVar.j();
                } else if (iK == 18) {
                    this.params = b.b(aVar, this.params, 9, 18);
                } else if (!aVar.l(iK)) {
                    break;
                }
            }
            return this;
        }
    }

    public static final class TopicStat extends c {
        private static volatile TopicStat[] _emptyArray;
        public int digNum;
        public int msgNum;
        public int onlineNum;
        public int totalNum;
        public int visitNum;

        public TopicStat() {
            clear();
        }

        public static TopicStat[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (b.f46621b) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new TopicStat[0];
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return _emptyArray;
        }

        public static TopicStat parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (TopicStat) c.mergeFrom(new TopicStat(), bArr);
        }

        public TopicStat clear() {
            this.visitNum = 0;
            this.onlineNum = 0;
            this.totalNum = 0;
            this.msgNum = 0;
            this.digNum = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.c
        public int computeSerializedSize() {
            int iComputeSerializedSize = super.computeSerializedSize();
            int i12 = this.visitNum;
            if (i12 != 0) {
                iComputeSerializedSize += CodedOutputByteBufferNano.b(1, i12);
            }
            int i13 = this.onlineNum;
            if (i13 != 0) {
                iComputeSerializedSize += CodedOutputByteBufferNano.b(2, i13);
            }
            int i14 = this.totalNum;
            if (i14 != 0) {
                iComputeSerializedSize += CodedOutputByteBufferNano.b(3, i14);
            }
            int i15 = this.msgNum;
            if (i15 != 0) {
                iComputeSerializedSize += CodedOutputByteBufferNano.b(4, i15);
            }
            int i16 = this.digNum;
            return i16 != 0 ? CodedOutputByteBufferNano.b(5, i16) + iComputeSerializedSize : iComputeSerializedSize;
        }

        @Override // com.google.protobuf.nano.c
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i12 = this.visitNum;
            if (i12 != 0) {
                codedOutputByteBufferNano.n(1, i12);
            }
            int i13 = this.onlineNum;
            if (i13 != 0) {
                codedOutputByteBufferNano.n(2, i13);
            }
            int i14 = this.totalNum;
            if (i14 != 0) {
                codedOutputByteBufferNano.n(3, i14);
            }
            int i15 = this.msgNum;
            if (i15 != 0) {
                codedOutputByteBufferNano.n(4, i15);
            }
            int i16 = this.digNum;
            if (i16 != 0) {
                codedOutputByteBufferNano.n(5, i16);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        public static TopicStat parseFrom(a aVar) throws IOException {
            return new TopicStat().mergeFrom(aVar);
        }

        @Override // com.google.protobuf.nano.c
        public TopicStat mergeFrom(a aVar) throws IOException {
            while (true) {
                int iK = aVar.k();
                if (iK == 0) {
                    break;
                }
                if (iK == 8) {
                    this.visitNum = aVar.h();
                } else if (iK == 16) {
                    this.onlineNum = aVar.h();
                } else if (iK == 24) {
                    this.totalNum = aVar.h();
                } else if (iK == 32) {
                    this.msgNum = aVar.h();
                } else if (iK == 40) {
                    this.digNum = aVar.h();
                } else if (!aVar.l(iK)) {
                    break;
                }
            }
            return this;
        }
    }

    public static final class TopicUser extends c {
        private static volatile TopicUser[] _emptyArray;
        public User[] user;

        public static final class User extends c {
            private static volatile User[] _emptyArray;
            public long addTime;
            public String nick;
            public String userId;

            public User() {
                clear();
            }

            public static User[] emptyArray() {
                if (_emptyArray == null) {
                    synchronized (b.f46621b) {
                        try {
                            if (_emptyArray == null) {
                                _emptyArray = new User[0];
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                return _emptyArray;
            }

            public static User parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
                return (User) c.mergeFrom(new User(), bArr);
            }

            public User clear() {
                this.userId = "";
                this.nick = "";
                this.addTime = 0L;
                this.cachedSize = -1;
                return this;
            }

            @Override // com.google.protobuf.nano.c
            public int computeSerializedSize() {
                int iComputeSerializedSize = super.computeSerializedSize();
                if (!this.userId.equals("")) {
                    iComputeSerializedSize += CodedOutputByteBufferNano.g(1, this.userId);
                }
                if (!this.nick.equals("")) {
                    iComputeSerializedSize += CodedOutputByteBufferNano.g(2, this.nick);
                }
                long j12 = this.addTime;
                return j12 != 0 ? CodedOutputByteBufferNano.c(3, j12) + iComputeSerializedSize : iComputeSerializedSize;
            }

            @Override // com.google.protobuf.nano.c
            public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
                if (!this.userId.equals("")) {
                    codedOutputByteBufferNano.v(1, this.userId);
                }
                if (!this.nick.equals("")) {
                    codedOutputByteBufferNano.v(2, this.nick);
                }
                long j12 = this.addTime;
                if (j12 != 0) {
                    codedOutputByteBufferNano.o(3, j12);
                }
                super.writeTo(codedOutputByteBufferNano);
            }

            public static User parseFrom(a aVar) throws IOException {
                return new User().mergeFrom(aVar);
            }

            @Override // com.google.protobuf.nano.c
            public User mergeFrom(a aVar) throws IOException {
                while (true) {
                    int iK = aVar.k();
                    if (iK == 0) {
                        break;
                    }
                    if (iK == 10) {
                        this.userId = aVar.j();
                    } else if (iK == 18) {
                        this.nick = aVar.j();
                    } else if (iK == 24) {
                        this.addTime = aVar.i();
                    } else if (!aVar.l(iK)) {
                        break;
                    }
                }
                return this;
            }
        }

        public TopicUser() {
            clear();
        }

        public static TopicUser[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (b.f46621b) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new TopicUser[0];
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return _emptyArray;
        }

        public static TopicUser parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (TopicUser) c.mergeFrom(new TopicUser(), bArr);
        }

        public TopicUser clear() {
            this.user = User.emptyArray();
            this.cachedSize = -1;
            return this;
        }

        @Override // com.google.protobuf.nano.c
        public int computeSerializedSize() {
            int iComputeSerializedSize = super.computeSerializedSize();
            User[] userArr = this.user;
            if (userArr != null && userArr.length > 0) {
                int i12 = 0;
                while (true) {
                    User[] userArr2 = this.user;
                    if (i12 >= userArr2.length) {
                        break;
                    }
                    User user = userArr2[i12];
                    if (user != null) {
                        iComputeSerializedSize = CodedOutputByteBufferNano.d(1, user) + iComputeSerializedSize;
                    }
                    i12++;
                }
            }
            return iComputeSerializedSize;
        }

        @Override // com.google.protobuf.nano.c
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            User[] userArr = this.user;
            if (userArr != null && userArr.length > 0) {
                int i12 = 0;
                while (true) {
                    User[] userArr2 = this.user;
                    if (i12 >= userArr2.length) {
                        break;
                    }
                    User user = userArr2[i12];
                    if (user != null) {
                        codedOutputByteBufferNano.p(1, user);
                    }
                    i12++;
                }
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        public static TopicUser parseFrom(a aVar) throws IOException {
            return new TopicUser().mergeFrom(aVar);
        }

        @Override // com.google.protobuf.nano.c
        public TopicUser mergeFrom(a aVar) throws IOException {
            while (true) {
                int iK = aVar.k();
                if (iK == 0) {
                    break;
                }
                if (iK == 10) {
                    int iA = e.a(aVar, 10);
                    User[] userArr = this.user;
                    int length = userArr == null ? 0 : userArr.length;
                    int i12 = iA + length;
                    User[] userArr2 = new User[i12];
                    if (length != 0) {
                        System.arraycopy(userArr, 0, userArr2, 0, length);
                    }
                    while (length < i12 - 1) {
                        User user = new User();
                        userArr2[length] = user;
                        aVar.b(user);
                        aVar.k();
                        length++;
                    }
                    User user2 = new User();
                    userArr2[length] = user2;
                    aVar.b(user2);
                    this.user = userArr2;
                } else if (!aVar.l(iK)) {
                    break;
                }
            }
            return this;
        }
    }
}
