package kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;
import kotlin.reflect.jvm.internal.impl.protobuf.c;
import kotlin.reflect.jvm.internal.impl.protobuf.d;
import kotlin.reflect.jvm.internal.impl.protobuf.e;
import kotlin.reflect.jvm.internal.impl.protobuf.l;
import kotlin.reflect.jvm.internal.impl.protobuf.m;
import kotlin.reflect.jvm.internal.impl.protobuf.n;
import kotlin.reflect.jvm.internal.impl.protobuf.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class ProtoBuf$CompilerPluginData extends GeneratedMessageLite implements n {
    public static o<ProtoBuf$CompilerPluginData> PARSER = new a();
    private static final ProtoBuf$CompilerPluginData defaultInstance;
    private int bitField0_;
    private c data_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private int pluginId_;
    private final c unknownFields;

    public static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<ProtoBuf$CompilerPluginData> {
        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
        public final Object a(d dVar, e eVar) throws InvalidProtocolBufferException {
            return new ProtoBuf$CompilerPluginData(dVar, eVar);
        }
    }

    public static final class b extends GeneratedMessageLite.b<ProtoBuf$CompilerPluginData, b> implements n {
        public int b;
        public int c;
        public c d = c.a;

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0101a
        /* JADX INFO: renamed from: a */
        public final /* bridge */ /* synthetic */ kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0101a r(d dVar, e eVar) throws Throwable {
            f(dVar, eVar);
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.b
        /* JADX INFO: renamed from: b */
        public final GeneratedMessageLite.b clone() {
            b bVar = new b();
            bVar.e(d());
            return bVar;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.m.a
        public final m build() {
            ProtoBuf$CompilerPluginData protoBuf$CompilerPluginDataD = d();
            if (protoBuf$CompilerPluginDataD.isInitialized()) {
                return protoBuf$CompilerPluginDataD;
            }
            throw new UninitializedMessageException(protoBuf$CompilerPluginDataD);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.b
        public final /* bridge */ /* synthetic */ GeneratedMessageLite.b c(GeneratedMessageLite generatedMessageLite) {
            e((ProtoBuf$CompilerPluginData) generatedMessageLite);
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.b
        public final Object clone() throws CloneNotSupportedException {
            b bVar = new b();
            bVar.e(d());
            return bVar;
        }

        public final ProtoBuf$CompilerPluginData d() {
            ProtoBuf$CompilerPluginData protoBuf$CompilerPluginData = new ProtoBuf$CompilerPluginData(this);
            int i = this.b;
            int i2 = (i & 1) != 1 ? 0 : 1;
            protoBuf$CompilerPluginData.pluginId_ = this.c;
            if ((i & 2) == 2) {
                i2 |= 2;
            }
            protoBuf$CompilerPluginData.data_ = this.d;
            protoBuf$CompilerPluginData.bitField0_ = i2;
            return protoBuf$CompilerPluginData;
        }

        public final void e(ProtoBuf$CompilerPluginData protoBuf$CompilerPluginData) {
            if (protoBuf$CompilerPluginData == ProtoBuf$CompilerPluginData.getDefaultInstance()) {
                return;
            }
            if (protoBuf$CompilerPluginData.hasPluginId()) {
                int pluginId = protoBuf$CompilerPluginData.getPluginId();
                this.b |= 1;
                this.c = pluginId;
            }
            if (protoBuf$CompilerPluginData.hasData()) {
                c data = protoBuf$CompilerPluginData.getData();
                data.getClass();
                this.b |= 2;
                this.d = data;
            }
            this.a = this.a.b(protoBuf$CompilerPluginData.unknownFields);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        public final void f(d dVar, e eVar) throws Throwable {
            ProtoBuf$CompilerPluginData protoBuf$CompilerPluginData = null;
            try {
                try {
                    e(ProtoBuf$CompilerPluginData.PARSER.a(dVar, eVar));
                } catch (InvalidProtocolBufferException e) {
                    ProtoBuf$CompilerPluginData protoBuf$CompilerPluginData2 = (ProtoBuf$CompilerPluginData) e.getUnfinishedMessage();
                    try {
                        throw e;
                    } catch (Throwable th) {
                        th = th;
                        protoBuf$CompilerPluginData = protoBuf$CompilerPluginData2;
                        if (protoBuf$CompilerPluginData != null) {
                            e(protoBuf$CompilerPluginData);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (protoBuf$CompilerPluginData != null) {
                    e(protoBuf$CompilerPluginData);
                }
                throw th;
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0101a, kotlin.reflect.jvm.internal.impl.protobuf.m.a
        public final /* bridge */ /* synthetic */ m.a r(d dVar, e eVar) throws Throwable {
            f(dVar, eVar);
            return this;
        }
    }

    static {
        ProtoBuf$CompilerPluginData protoBuf$CompilerPluginData = new ProtoBuf$CompilerPluginData(true);
        defaultInstance = protoBuf$CompilerPluginData;
        protoBuf$CompilerPluginData.initFields();
    }

    public static ProtoBuf$CompilerPluginData getDefaultInstance() {
        return defaultInstance;
    }

    private void initFields() {
        this.pluginId_ = 0;
        this.data_ = c.a;
    }

    public static b newBuilder(ProtoBuf$CompilerPluginData protoBuf$CompilerPluginData) {
        b bVarNewBuilder = newBuilder();
        bVarNewBuilder.e(protoBuf$CompilerPluginData);
        return bVarNewBuilder;
    }

    public c getData() {
        return this.data_;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public o<ProtoBuf$CompilerPluginData> getParserForType() {
        return PARSER;
    }

    public int getPluginId() {
        return this.pluginId_;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.m
    public int getSerializedSize() {
        int i = this.memoizedSerializedSize;
        if (i != -1) {
            return i;
        }
        int iB = (this.bitField0_ & 1) == 1 ? CodedOutputStream.b(1, this.pluginId_) : 0;
        if ((this.bitField0_ & 2) == 2) {
            c cVar = this.data_;
            iB += cVar.size() + CodedOutputStream.e(cVar.size()) + CodedOutputStream.g(2);
        }
        int size = this.unknownFields.size() + iB;
        this.memoizedSerializedSize = size;
        return size;
    }

    public boolean hasData() {
        return (this.bitField0_ & 2) == 2;
    }

    public boolean hasPluginId() {
        return (this.bitField0_ & 1) == 1;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.n
    public final boolean isInitialized() {
        byte b2 = this.memoizedIsInitialized;
        if (b2 == 1) {
            return true;
        }
        if (b2 == 0) {
            return false;
        }
        if (!hasPluginId()) {
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }
        if (hasData()) {
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }
        this.memoizedIsInitialized = (byte) 0;
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.m
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        getSerializedSize();
        if ((this.bitField0_ & 1) == 1) {
            codedOutputStream.l(1, this.pluginId_);
        }
        if ((this.bitField0_ & 2) == 2) {
            c cVar = this.data_;
            codedOutputStream.v(2, 2);
            codedOutputStream.t(cVar.size());
            codedOutputStream.p(cVar);
        }
        codedOutputStream.p(this.unknownFields);
    }

    public static b newBuilder() {
        return new b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public ProtoBuf$CompilerPluginData getDefaultInstanceForType() {
        return defaultInstance;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.m
    public b newBuilderForType() {
        return newBuilder();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.m
    public b toBuilder() {
        return newBuilder(this);
    }

    private ProtoBuf$CompilerPluginData(GeneratedMessageLite.b bVar) {
        super(bVar);
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = bVar.a;
    }

    private ProtoBuf$CompilerPluginData(boolean z) {
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = c.a;
    }

    private ProtoBuf$CompilerPluginData(d dVar, e eVar) throws InvalidProtocolBufferException {
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        initFields();
        l lVar = c.a;
        c.b bVar = new c.b();
        CodedOutputStream codedOutputStreamI = CodedOutputStream.i(bVar, 1);
        boolean z = false;
        while (!z) {
            try {
                try {
                    try {
                        int iN = dVar.n();
                        if (iN != 0) {
                            if (iN == 8) {
                                this.bitField0_ |= 1;
                                this.pluginId_ = dVar.k();
                            } else if (iN != 18) {
                                if (!parseUnknownField(dVar, codedOutputStreamI, eVar, iN)) {
                                }
                            } else {
                                this.bitField0_ |= 2;
                                this.data_ = dVar.e();
                            }
                        }
                        z = true;
                    } catch (InvalidProtocolBufferException e) {
                        throw e.setUnfinishedMessage(this);
                    }
                } catch (IOException e2) {
                    throw new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(this);
                }
            } catch (Throwable th) {
                try {
                    codedOutputStreamI.h();
                } catch (IOException unused) {
                } finally {
                    this.unknownFields = bVar.i();
                }
                makeExtensionsImmutable();
                throw th;
            }
        }
        try {
            codedOutputStreamI.h();
        } catch (IOException unused2) {
        } finally {
            this.unknownFields = bVar.i();
        }
        makeExtensionsImmutable();
    }
}
