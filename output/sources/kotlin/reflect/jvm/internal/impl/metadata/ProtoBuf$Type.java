package kotlin.reflect.jvm.internal.impl.metadata;

import com.uc.crashsdk.export.CrashStatKey;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;
import kotlin.reflect.jvm.internal.impl.protobuf.c;
import kotlin.reflect.jvm.internal.impl.protobuf.d;
import kotlin.reflect.jvm.internal.impl.protobuf.e;
import kotlin.reflect.jvm.internal.impl.protobuf.g;
import kotlin.reflect.jvm.internal.impl.protobuf.l;
import kotlin.reflect.jvm.internal.impl.protobuf.m;
import kotlin.reflect.jvm.internal.impl.protobuf.n;
import kotlin.reflect.jvm.internal.impl.protobuf.o;
import q0.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class ProtoBuf$Type extends GeneratedMessageLite.ExtendableMessage<ProtoBuf$Type> {
    public static o<ProtoBuf$Type> PARSER = new a();
    private static final ProtoBuf$Type defaultInstance;
    private int abbreviatedTypeId_;
    private ProtoBuf$Type abbreviatedType_;
    private List<Argument> argument_;
    private int bitField0_;
    private int className_;
    private int flags_;
    private int flexibleTypeCapabilitiesId_;
    private int flexibleUpperBoundId_;
    private ProtoBuf$Type flexibleUpperBound_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private boolean nullable_;
    private int outerTypeId_;
    private ProtoBuf$Type outerType_;
    private int typeAliasName_;
    private int typeParameterName_;
    private int typeParameter_;
    private final c unknownFields;

    public static final class Argument extends GeneratedMessageLite implements n {
        public static o<Argument> PARSER = new a();
        private static final Argument defaultInstance;
        private int bitField0_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private Projection projection_;
        private int typeId_;
        private ProtoBuf$Type type_;
        private final c unknownFields;

        public enum Projection implements g.a {
            IN(0, 0),
            OUT(1, 1),
            INV(2, 2),
            STAR(3, 3);

            private static g.b<Projection> internalValueMap = new a();
            private final int value;

            public static class a implements g.b<Projection> {
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.g.b
                public final g.a a(int i12) {
                    return Projection.valueOf(i12);
                }
            }

            Projection(int i12, int i13) {
                this.value = i13;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.g.a
            public final int getNumber() {
                return this.value;
            }

            public static Projection valueOf(int i12) {
                if (i12 == 0) {
                    return IN;
                }
                if (i12 == 1) {
                    return OUT;
                }
                if (i12 == 2) {
                    return INV;
                }
                if (i12 != 3) {
                    return null;
                }
                return STAR;
            }
        }

        public static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<Argument> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
            public final Object a(d dVar, e eVar) throws InvalidProtocolBufferException {
                return new Argument(dVar, eVar);
            }
        }

        public static final class b extends GeneratedMessageLite.b<Argument, b> implements n {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f58873b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public Projection f58874c = Projection.INV;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public ProtoBuf$Type f58875d = ProtoBuf$Type.getDefaultInstance();

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f58876e;

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0706a
            /* JADX INFO: renamed from: a */
            public final /* bridge */ /* synthetic */ kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0706a r(d dVar, e eVar) throws Throwable {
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
                Argument argumentD = d();
                if (argumentD.isInitialized()) {
                    return argumentD;
                }
                throw new UninitializedMessageException(argumentD);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.b
            public final /* bridge */ /* synthetic */ GeneratedMessageLite.b c(GeneratedMessageLite generatedMessageLite) {
                e((Argument) generatedMessageLite);
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.b
            public final Object clone() throws CloneNotSupportedException {
                b bVar = new b();
                bVar.e(d());
                return bVar;
            }

            public final Argument d() {
                Argument argument = new Argument(this);
                int i12 = this.f58873b;
                int i13 = (i12 & 1) != 1 ? 0 : 1;
                argument.projection_ = this.f58874c;
                if ((i12 & 2) == 2) {
                    i13 |= 2;
                }
                argument.type_ = this.f58875d;
                if ((i12 & 4) == 4) {
                    i13 |= 4;
                }
                argument.typeId_ = this.f58876e;
                argument.bitField0_ = i13;
                return argument;
            }

            public final void e(Argument argument) {
                if (argument == Argument.getDefaultInstance()) {
                    return;
                }
                if (argument.hasProjection()) {
                    Projection projection = argument.getProjection();
                    projection.getClass();
                    this.f58873b |= 1;
                    this.f58874c = projection;
                }
                if (argument.hasType()) {
                    ProtoBuf$Type type = argument.getType();
                    if ((this.f58873b & 2) != 2 || this.f58875d == ProtoBuf$Type.getDefaultInstance()) {
                        this.f58875d = type;
                    } else {
                        b bVarNewBuilder = ProtoBuf$Type.newBuilder(this.f58875d);
                        bVarNewBuilder.f(type);
                        this.f58875d = bVarNewBuilder.e();
                    }
                    this.f58873b |= 2;
                }
                if (argument.hasTypeId()) {
                    int typeId = argument.getTypeId();
                    this.f58873b |= 4;
                    this.f58876e = typeId;
                }
                this.f59020a = this.f59020a.b(argument.unknownFields);
            }

            /* JADX WARN: Code duplicated, block: B:14:0x001b  */
            public final void f(d dVar, e eVar) throws Throwable {
                Argument argument = null;
                try {
                    try {
                        e(Argument.PARSER.a(dVar, eVar));
                    } catch (InvalidProtocolBufferException e12) {
                        Argument argument2 = (Argument) e12.getUnfinishedMessage();
                        try {
                            throw e12;
                        } catch (Throwable th2) {
                            th = th2;
                            argument = argument2;
                            if (argument != null) {
                                e(argument);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (argument != null) {
                        e(argument);
                    }
                    throw th;
                }
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0706a, kotlin.reflect.jvm.internal.impl.protobuf.m.a
            public final /* bridge */ /* synthetic */ m.a r(d dVar, e eVar) throws Throwable {
                f(dVar, eVar);
                return this;
            }
        }

        static {
            Argument argument = new Argument(true);
            defaultInstance = argument;
            argument.initFields();
        }

        public static Argument getDefaultInstance() {
            return defaultInstance;
        }

        private void initFields() {
            this.projection_ = Projection.INV;
            this.type_ = ProtoBuf$Type.getDefaultInstance();
            this.typeId_ = 0;
        }

        public static b newBuilder(Argument argument) {
            b bVarNewBuilder = newBuilder();
            bVarNewBuilder.e(argument);
            return bVarNewBuilder;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public o<Argument> getParserForType() {
            return PARSER;
        }

        public Projection getProjection() {
            return this.projection_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.m
        public int getSerializedSize() {
            int i12 = this.memoizedSerializedSize;
            if (i12 != -1) {
                return i12;
            }
            int iA = (this.bitField0_ & 1) == 1 ? CodedOutputStream.a(1, this.projection_.getNumber()) : 0;
            if ((this.bitField0_ & 2) == 2) {
                iA += CodedOutputStream.d(2, this.type_);
            }
            if ((this.bitField0_ & 4) == 4) {
                iA += CodedOutputStream.b(3, this.typeId_);
            }
            int size = this.unknownFields.size() + iA;
            this.memoizedSerializedSize = size;
            return size;
        }

        public ProtoBuf$Type getType() {
            return this.type_;
        }

        public int getTypeId() {
            return this.typeId_;
        }

        public boolean hasProjection() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasType() {
            return (this.bitField0_ & 2) == 2;
        }

        public boolean hasTypeId() {
            return (this.bitField0_ & 4) == 4;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.n
        public final boolean isInitialized() {
            byte b12 = this.memoizedIsInitialized;
            if (b12 == 1) {
                return true;
            }
            if (b12 == 0) {
                return false;
            }
            if (!hasType() || getType().isInitialized()) {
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
                codedOutputStream.k(1, this.projection_.getNumber());
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.n(2, this.type_);
            }
            if ((this.bitField0_ & 4) == 4) {
                codedOutputStream.l(3, this.typeId_);
            }
            codedOutputStream.p(this.unknownFields);
        }

        public static b newBuilder() {
            return new b();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public Argument getDefaultInstanceForType() {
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

        private Argument(GeneratedMessageLite.b bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = bVar.f59020a;
        }

        private Argument(boolean z12) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = c.f59034a;
        }

        private Argument(d dVar, e eVar) throws InvalidProtocolBufferException {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            l lVar = c.f59034a;
            c.b bVar = new c.b();
            CodedOutputStream codedOutputStreamI = CodedOutputStream.i(bVar, 1);
            boolean z12 = false;
            while (!z12) {
                try {
                    try {
                        int iN = dVar.n();
                        if (iN != 0) {
                            if (iN == 8) {
                                int iK = dVar.k();
                                Projection projectionValueOf = Projection.valueOf(iK);
                                if (projectionValueOf == null) {
                                    codedOutputStreamI.t(iN);
                                    codedOutputStreamI.t(iK);
                                } else {
                                    this.bitField0_ |= 1;
                                    this.projection_ = projectionValueOf;
                                }
                            } else if (iN == 18) {
                                b builder = (this.bitField0_ & 2) == 2 ? this.type_.toBuilder() : null;
                                ProtoBuf$Type protoBuf$Type = (ProtoBuf$Type) dVar.g(ProtoBuf$Type.PARSER, eVar);
                                this.type_ = protoBuf$Type;
                                if (builder != null) {
                                    builder.f(protoBuf$Type);
                                    this.type_ = builder.e();
                                }
                                this.bitField0_ |= 2;
                            } else if (iN != 24) {
                                if (!parseUnknownField(dVar, codedOutputStreamI, eVar, iN)) {
                                }
                            } else {
                                this.bitField0_ |= 4;
                                this.typeId_ = dVar.k();
                            }
                        }
                        z12 = true;
                    } catch (InvalidProtocolBufferException e12) {
                        throw e12.setUnfinishedMessage(this);
                    } catch (IOException e13) {
                        throw new InvalidProtocolBufferException(e13.getMessage()).setUnfinishedMessage(this);
                    }
                } catch (Throwable th2) {
                    try {
                        codedOutputStreamI.h();
                    } catch (IOException unused) {
                    } finally {
                        this.unknownFields = bVar.i();
                    }
                    makeExtensionsImmutable();
                    throw th2;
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

    public static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<ProtoBuf$Type> {
        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
        public final Object a(d dVar, e eVar) throws InvalidProtocolBufferException {
            return new ProtoBuf$Type(dVar, eVar);
        }
    }

    public static final class b extends GeneratedMessageLite.c<ProtoBuf$Type, b> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f58877d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f58879f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f58880g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f58882i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f58883j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f58884k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f58885l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f58886m;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f58888o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f58890q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f58891r;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public List<Argument> f58878e = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public ProtoBuf$Type f58881h = ProtoBuf$Type.getDefaultInstance();

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public ProtoBuf$Type f58887n = ProtoBuf$Type.getDefaultInstance();

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public ProtoBuf$Type f58889p = ProtoBuf$Type.getDefaultInstance();

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0706a
        /* JADX INFO: renamed from: a */
        public final /* bridge */ /* synthetic */ kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0706a r(d dVar, e eVar) throws Throwable {
            g(dVar, eVar);
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.b
        /* JADX INFO: renamed from: b */
        public final GeneratedMessageLite.b clone() {
            b bVar = new b();
            bVar.f(e());
            return bVar;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.m.a
        public final m build() {
            ProtoBuf$Type protoBuf$TypeE = e();
            if (protoBuf$TypeE.isInitialized()) {
                return protoBuf$TypeE;
            }
            throw new UninitializedMessageException(protoBuf$TypeE);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.b
        public final /* bridge */ /* synthetic */ GeneratedMessageLite.b c(GeneratedMessageLite generatedMessageLite) {
            f((ProtoBuf$Type) generatedMessageLite);
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.b
        public final Object clone() throws CloneNotSupportedException {
            b bVar = new b();
            bVar.f(e());
            return bVar;
        }

        public final ProtoBuf$Type e() {
            ProtoBuf$Type protoBuf$Type = new ProtoBuf$Type(this);
            int i12 = this.f58877d;
            if ((i12 & 1) == 1) {
                this.f58878e = Collections.unmodifiableList(this.f58878e);
                this.f58877d &= -2;
            }
            protoBuf$Type.argument_ = this.f58878e;
            int i13 = (i12 & 2) != 2 ? 0 : 1;
            protoBuf$Type.nullable_ = this.f58879f;
            if ((i12 & 4) == 4) {
                i13 |= 2;
            }
            protoBuf$Type.flexibleTypeCapabilitiesId_ = this.f58880g;
            if ((i12 & 8) == 8) {
                i13 |= 4;
            }
            protoBuf$Type.flexibleUpperBound_ = this.f58881h;
            if ((i12 & 16) == 16) {
                i13 |= 8;
            }
            protoBuf$Type.flexibleUpperBoundId_ = this.f58882i;
            if ((i12 & 32) == 32) {
                i13 |= 16;
            }
            protoBuf$Type.className_ = this.f58883j;
            if ((i12 & 64) == 64) {
                i13 |= 32;
            }
            protoBuf$Type.typeParameter_ = this.f58884k;
            if ((i12 & 128) == 128) {
                i13 |= 64;
            }
            protoBuf$Type.typeParameterName_ = this.f58885l;
            if ((i12 & 256) == 256) {
                i13 |= 128;
            }
            protoBuf$Type.typeAliasName_ = this.f58886m;
            if ((i12 & 512) == 512) {
                i13 |= 256;
            }
            protoBuf$Type.outerType_ = this.f58887n;
            if ((i12 & 1024) == 1024) {
                i13 |= 512;
            }
            protoBuf$Type.outerTypeId_ = this.f58888o;
            if ((i12 & 2048) == 2048) {
                i13 |= 1024;
            }
            protoBuf$Type.abbreviatedType_ = this.f58889p;
            if ((i12 & 4096) == 4096) {
                i13 |= 2048;
            }
            protoBuf$Type.abbreviatedTypeId_ = this.f58890q;
            if ((i12 & 8192) == 8192) {
                i13 |= 4096;
            }
            protoBuf$Type.flags_ = this.f58891r;
            protoBuf$Type.bitField0_ = i13;
            return protoBuf$Type;
        }

        public final b f(ProtoBuf$Type protoBuf$Type) {
            if (protoBuf$Type == ProtoBuf$Type.getDefaultInstance()) {
                return this;
            }
            if (!protoBuf$Type.argument_.isEmpty()) {
                if (this.f58878e.isEmpty()) {
                    this.f58878e = protoBuf$Type.argument_;
                    this.f58877d &= -2;
                } else {
                    if ((this.f58877d & 1) != 1) {
                        this.f58878e = new ArrayList(this.f58878e);
                        this.f58877d |= 1;
                    }
                    this.f58878e.addAll(protoBuf$Type.argument_);
                }
            }
            if (protoBuf$Type.hasNullable()) {
                boolean nullable = protoBuf$Type.getNullable();
                this.f58877d |= 2;
                this.f58879f = nullable;
            }
            if (protoBuf$Type.hasFlexibleTypeCapabilitiesId()) {
                int flexibleTypeCapabilitiesId = protoBuf$Type.getFlexibleTypeCapabilitiesId();
                this.f58877d |= 4;
                this.f58880g = flexibleTypeCapabilitiesId;
            }
            if (protoBuf$Type.hasFlexibleUpperBound()) {
                ProtoBuf$Type flexibleUpperBound = protoBuf$Type.getFlexibleUpperBound();
                if ((this.f58877d & 8) != 8 || this.f58881h == ProtoBuf$Type.getDefaultInstance()) {
                    this.f58881h = flexibleUpperBound;
                } else {
                    b bVarNewBuilder = ProtoBuf$Type.newBuilder(this.f58881h);
                    bVarNewBuilder.f(flexibleUpperBound);
                    this.f58881h = bVarNewBuilder.e();
                }
                this.f58877d |= 8;
            }
            if (protoBuf$Type.hasFlexibleUpperBoundId()) {
                int flexibleUpperBoundId = protoBuf$Type.getFlexibleUpperBoundId();
                this.f58877d |= 16;
                this.f58882i = flexibleUpperBoundId;
            }
            if (protoBuf$Type.hasClassName()) {
                int className = protoBuf$Type.getClassName();
                this.f58877d |= 32;
                this.f58883j = className;
            }
            if (protoBuf$Type.hasTypeParameter()) {
                int typeParameter = protoBuf$Type.getTypeParameter();
                this.f58877d |= 64;
                this.f58884k = typeParameter;
            }
            if (protoBuf$Type.hasTypeParameterName()) {
                int typeParameterName = protoBuf$Type.getTypeParameterName();
                this.f58877d |= 128;
                this.f58885l = typeParameterName;
            }
            if (protoBuf$Type.hasTypeAliasName()) {
                int typeAliasName = protoBuf$Type.getTypeAliasName();
                this.f58877d |= 256;
                this.f58886m = typeAliasName;
            }
            if (protoBuf$Type.hasOuterType()) {
                ProtoBuf$Type outerType = protoBuf$Type.getOuterType();
                if ((this.f58877d & 512) != 512 || this.f58887n == ProtoBuf$Type.getDefaultInstance()) {
                    this.f58887n = outerType;
                } else {
                    b bVarNewBuilder2 = ProtoBuf$Type.newBuilder(this.f58887n);
                    bVarNewBuilder2.f(outerType);
                    this.f58887n = bVarNewBuilder2.e();
                }
                this.f58877d |= 512;
            }
            if (protoBuf$Type.hasOuterTypeId()) {
                int outerTypeId = protoBuf$Type.getOuterTypeId();
                this.f58877d |= 1024;
                this.f58888o = outerTypeId;
            }
            if (protoBuf$Type.hasAbbreviatedType()) {
                ProtoBuf$Type abbreviatedType = protoBuf$Type.getAbbreviatedType();
                if ((this.f58877d & 2048) != 2048 || this.f58889p == ProtoBuf$Type.getDefaultInstance()) {
                    this.f58889p = abbreviatedType;
                } else {
                    b bVarNewBuilder3 = ProtoBuf$Type.newBuilder(this.f58889p);
                    bVarNewBuilder3.f(abbreviatedType);
                    this.f58889p = bVarNewBuilder3.e();
                }
                this.f58877d |= 2048;
            }
            if (protoBuf$Type.hasAbbreviatedTypeId()) {
                int abbreviatedTypeId = protoBuf$Type.getAbbreviatedTypeId();
                this.f58877d |= 4096;
                this.f58890q = abbreviatedTypeId;
            }
            if (protoBuf$Type.hasFlags()) {
                int flags = protoBuf$Type.getFlags();
                this.f58877d |= 8192;
                this.f58891r = flags;
            }
            d(protoBuf$Type);
            this.f59020a = this.f59020a.b(protoBuf$Type.unknownFields);
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        public final void g(d dVar, e eVar) throws Throwable {
            ProtoBuf$Type protoBuf$Type = null;
            try {
                try {
                    f(ProtoBuf$Type.PARSER.a(dVar, eVar));
                } catch (InvalidProtocolBufferException e12) {
                    ProtoBuf$Type protoBuf$Type2 = (ProtoBuf$Type) e12.getUnfinishedMessage();
                    try {
                        throw e12;
                    } catch (Throwable th2) {
                        th = th2;
                        protoBuf$Type = protoBuf$Type2;
                        if (protoBuf$Type != null) {
                            f(protoBuf$Type);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (protoBuf$Type != null) {
                    f(protoBuf$Type);
                }
                throw th;
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0706a, kotlin.reflect.jvm.internal.impl.protobuf.m.a
        public final /* bridge */ /* synthetic */ m.a r(d dVar, e eVar) throws Throwable {
            g(dVar, eVar);
            return this;
        }
    }

    static {
        ProtoBuf$Type protoBuf$Type = new ProtoBuf$Type(true);
        defaultInstance = protoBuf$Type;
        protoBuf$Type.initFields();
    }

    public static ProtoBuf$Type getDefaultInstance() {
        return defaultInstance;
    }

    private void initFields() {
        this.argument_ = Collections.EMPTY_LIST;
        this.nullable_ = false;
        this.flexibleTypeCapabilitiesId_ = 0;
        this.flexibleUpperBound_ = getDefaultInstance();
        this.flexibleUpperBoundId_ = 0;
        this.className_ = 0;
        this.typeParameter_ = 0;
        this.typeParameterName_ = 0;
        this.typeAliasName_ = 0;
        this.outerType_ = getDefaultInstance();
        this.outerTypeId_ = 0;
        this.abbreviatedType_ = getDefaultInstance();
        this.abbreviatedTypeId_ = 0;
        this.flags_ = 0;
    }

    public static b newBuilder(ProtoBuf$Type protoBuf$Type) {
        b bVarNewBuilder = newBuilder();
        bVarNewBuilder.f(protoBuf$Type);
        return bVarNewBuilder;
    }

    public ProtoBuf$Type getAbbreviatedType() {
        return this.abbreviatedType_;
    }

    public int getAbbreviatedTypeId() {
        return this.abbreviatedTypeId_;
    }

    public Argument getArgument(int i12) {
        return this.argument_.get(i12);
    }

    public int getArgumentCount() {
        return this.argument_.size();
    }

    public List<Argument> getArgumentList() {
        return this.argument_;
    }

    public int getClassName() {
        return this.className_;
    }

    public int getFlags() {
        return this.flags_;
    }

    public int getFlexibleTypeCapabilitiesId() {
        return this.flexibleTypeCapabilitiesId_;
    }

    public ProtoBuf$Type getFlexibleUpperBound() {
        return this.flexibleUpperBound_;
    }

    public int getFlexibleUpperBoundId() {
        return this.flexibleUpperBoundId_;
    }

    public boolean getNullable() {
        return this.nullable_;
    }

    public ProtoBuf$Type getOuterType() {
        return this.outerType_;
    }

    public int getOuterTypeId() {
        return this.outerTypeId_;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public o<ProtoBuf$Type> getParserForType() {
        return PARSER;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.m
    public int getSerializedSize() {
        int i12 = this.memoizedSerializedSize;
        if (i12 != -1) {
            return i12;
        }
        int iB = (this.bitField0_ & 4096) == 4096 ? CodedOutputStream.b(1, this.flags_) : 0;
        for (int i13 = 0; i13 < this.argument_.size(); i13++) {
            iB += CodedOutputStream.d(2, this.argument_.get(i13));
        }
        if ((this.bitField0_ & 1) == 1) {
            iB += CodedOutputStream.g(3) + 1;
        }
        if ((this.bitField0_ & 2) == 2) {
            iB += CodedOutputStream.b(4, this.flexibleTypeCapabilitiesId_);
        }
        if ((this.bitField0_ & 4) == 4) {
            iB += CodedOutputStream.d(5, this.flexibleUpperBound_);
        }
        if ((this.bitField0_ & 16) == 16) {
            iB += CodedOutputStream.b(6, this.className_);
        }
        if ((this.bitField0_ & 32) == 32) {
            iB += CodedOutputStream.b(7, this.typeParameter_);
        }
        if ((this.bitField0_ & 8) == 8) {
            iB += CodedOutputStream.b(8, this.flexibleUpperBoundId_);
        }
        if ((this.bitField0_ & 64) == 64) {
            iB += CodedOutputStream.b(9, this.typeParameterName_);
        }
        if ((this.bitField0_ & 256) == 256) {
            iB += CodedOutputStream.d(10, this.outerType_);
        }
        if ((this.bitField0_ & 512) == 512) {
            iB += CodedOutputStream.b(11, this.outerTypeId_);
        }
        if ((this.bitField0_ & 128) == 128) {
            iB += CodedOutputStream.b(12, this.typeAliasName_);
        }
        if ((this.bitField0_ & 1024) == 1024) {
            iB += CodedOutputStream.d(13, this.abbreviatedType_);
        }
        if ((this.bitField0_ & 2048) == 2048) {
            iB += CodedOutputStream.b(14, this.abbreviatedTypeId_);
        }
        int size = this.unknownFields.size() + extensionsSerializedSize() + iB;
        this.memoizedSerializedSize = size;
        return size;
    }

    public int getTypeAliasName() {
        return this.typeAliasName_;
    }

    public int getTypeParameter() {
        return this.typeParameter_;
    }

    public int getTypeParameterName() {
        return this.typeParameterName_;
    }

    public boolean hasAbbreviatedType() {
        return (this.bitField0_ & 1024) == 1024;
    }

    public boolean hasAbbreviatedTypeId() {
        return (this.bitField0_ & 2048) == 2048;
    }

    public boolean hasClassName() {
        return (this.bitField0_ & 16) == 16;
    }

    public boolean hasFlags() {
        return (this.bitField0_ & 4096) == 4096;
    }

    public boolean hasFlexibleTypeCapabilitiesId() {
        return (this.bitField0_ & 2) == 2;
    }

    public boolean hasFlexibleUpperBound() {
        return (this.bitField0_ & 4) == 4;
    }

    public boolean hasFlexibleUpperBoundId() {
        return (this.bitField0_ & 8) == 8;
    }

    public boolean hasNullable() {
        return (this.bitField0_ & 1) == 1;
    }

    public boolean hasOuterType() {
        return (this.bitField0_ & 256) == 256;
    }

    public boolean hasOuterTypeId() {
        return (this.bitField0_ & 512) == 512;
    }

    public boolean hasTypeAliasName() {
        return (this.bitField0_ & 128) == 128;
    }

    public boolean hasTypeParameter() {
        return (this.bitField0_ & 32) == 32;
    }

    public boolean hasTypeParameterName() {
        return (this.bitField0_ & 64) == 64;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.n
    public final boolean isInitialized() {
        byte b12 = this.memoizedIsInitialized;
        if (b12 == 1) {
            return true;
        }
        if (b12 == 0) {
            return false;
        }
        for (int i12 = 0; i12 < getArgumentCount(); i12++) {
            if (!getArgument(i12).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        if (hasFlexibleUpperBound() && !getFlexibleUpperBound().isInitialized()) {
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }
        if (hasOuterType() && !getOuterType().isInitialized()) {
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }
        if (hasAbbreviatedType() && !getAbbreviatedType().isInitialized()) {
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }
        if (extensionsAreInitialized()) {
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }
        this.memoizedIsInitialized = (byte) 0;
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.m
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        getSerializedSize();
        GeneratedMessageLite.ExtendableMessage<MessageType>.a aVarNewExtensionWriter = newExtensionWriter();
        if ((this.bitField0_ & 4096) == 4096) {
            codedOutputStream.l(1, this.flags_);
        }
        for (int i12 = 0; i12 < this.argument_.size(); i12++) {
            codedOutputStream.n(2, this.argument_.get(i12));
        }
        if ((this.bitField0_ & 1) == 1) {
            boolean z12 = this.nullable_;
            codedOutputStream.v(3, 0);
            codedOutputStream.o(z12 ? 1 : 0);
        }
        if ((this.bitField0_ & 2) == 2) {
            codedOutputStream.l(4, this.flexibleTypeCapabilitiesId_);
        }
        if ((this.bitField0_ & 4) == 4) {
            codedOutputStream.n(5, this.flexibleUpperBound_);
        }
        if ((this.bitField0_ & 16) == 16) {
            codedOutputStream.l(6, this.className_);
        }
        if ((this.bitField0_ & 32) == 32) {
            codedOutputStream.l(7, this.typeParameter_);
        }
        if ((this.bitField0_ & 8) == 8) {
            codedOutputStream.l(8, this.flexibleUpperBoundId_);
        }
        if ((this.bitField0_ & 64) == 64) {
            codedOutputStream.l(9, this.typeParameterName_);
        }
        if ((this.bitField0_ & 256) == 256) {
            codedOutputStream.n(10, this.outerType_);
        }
        if ((this.bitField0_ & 512) == 512) {
            codedOutputStream.l(11, this.outerTypeId_);
        }
        if ((this.bitField0_ & 128) == 128) {
            codedOutputStream.l(12, this.typeAliasName_);
        }
        if ((this.bitField0_ & 1024) == 1024) {
            codedOutputStream.n(13, this.abbreviatedType_);
        }
        if ((this.bitField0_ & 2048) == 2048) {
            codedOutputStream.l(14, this.abbreviatedTypeId_);
        }
        aVarNewExtensionWriter.a(200, codedOutputStream);
        codedOutputStream.p(this.unknownFields);
    }

    public static b newBuilder() {
        return new b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public ProtoBuf$Type getDefaultInstanceForType() {
        return defaultInstance;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.m
    public b newBuilderForType() {
        return newBuilder();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.m
    public b toBuilder() {
        return newBuilder(this);
    }

    private ProtoBuf$Type(GeneratedMessageLite.c<ProtoBuf$Type, ?> cVar) {
        super(cVar);
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = cVar.f59020a;
    }

    private ProtoBuf$Type(boolean z12) {
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = c.f59034a;
    }

    private ProtoBuf$Type(d dVar, e eVar) throws InvalidProtocolBufferException {
        b builder;
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        initFields();
        l lVar = c.f59034a;
        c.b bVar = new c.b();
        CodedOutputStream codedOutputStreamI = CodedOutputStream.i(bVar, 1);
        boolean z12 = false;
        boolean z13 = false;
        while (!z12) {
            try {
                try {
                    int iN = dVar.n();
                    switch (iN) {
                        case 0:
                            break;
                        case 8:
                            this.bitField0_ |= 4096;
                            this.flags_ = dVar.k();
                            continue;
                        case 18:
                            if (!z13) {
                                this.argument_ = new ArrayList();
                                z13 = true;
                            }
                            this.argument_.add((Argument) dVar.g(Argument.PARSER, eVar));
                            continue;
                        case 24:
                            this.bitField0_ |= 1;
                            this.nullable_ = dVar.l() != 0;
                            continue;
                        case 32:
                            this.bitField0_ |= 2;
                            this.flexibleTypeCapabilitiesId_ = dVar.k();
                            continue;
                        case 42:
                            builder = (this.bitField0_ & 4) == 4 ? this.flexibleUpperBound_.toBuilder() : null;
                            ProtoBuf$Type protoBuf$Type = (ProtoBuf$Type) dVar.g(PARSER, eVar);
                            this.flexibleUpperBound_ = protoBuf$Type;
                            if (builder != null) {
                                builder.f(protoBuf$Type);
                                this.flexibleUpperBound_ = builder.e();
                            }
                            this.bitField0_ |= 4;
                            continue;
                        case 48:
                            this.bitField0_ |= 16;
                            this.className_ = dVar.k();
                            continue;
                        case CrashStatKey.UNEXP_USER_REQUESTED_TIMES /* 56 */:
                            this.bitField0_ |= 32;
                            this.typeParameter_ = dVar.k();
                            continue;
                        case 64:
                            this.bitField0_ |= 8;
                            this.flexibleUpperBoundId_ = dVar.k();
                            continue;
                        case r.FROM_UC_WEBVIEW_PAGECACHE /* 72 */:
                            this.bitField0_ |= 64;
                            this.typeParameterName_ = dVar.k();
                            continue;
                        case 82:
                            builder = (this.bitField0_ & 256) == 256 ? this.outerType_.toBuilder() : null;
                            ProtoBuf$Type protoBuf$Type2 = (ProtoBuf$Type) dVar.g(PARSER, eVar);
                            this.outerType_ = protoBuf$Type2;
                            if (builder != null) {
                                builder.f(protoBuf$Type2);
                                this.outerType_ = builder.e();
                            }
                            this.bitField0_ |= 256;
                            continue;
                        case 88:
                            this.bitField0_ |= 512;
                            this.outerTypeId_ = dVar.k();
                            continue;
                        case 96:
                            this.bitField0_ |= 128;
                            this.typeAliasName_ = dVar.k();
                            continue;
                        case 106:
                            builder = (this.bitField0_ & 1024) == 1024 ? this.abbreviatedType_.toBuilder() : null;
                            ProtoBuf$Type protoBuf$Type3 = (ProtoBuf$Type) dVar.g(PARSER, eVar);
                            this.abbreviatedType_ = protoBuf$Type3;
                            if (builder != null) {
                                builder.f(protoBuf$Type3);
                                this.abbreviatedType_ = builder.e();
                            }
                            this.bitField0_ |= 1024;
                            continue;
                        case 112:
                            this.bitField0_ |= 2048;
                            this.abbreviatedTypeId_ = dVar.k();
                            continue;
                        default:
                            if (!parseUnknownField(dVar, codedOutputStreamI, eVar, iN)) {
                                break;
                            }
                            break;
                    }
                    z12 = true;
                } catch (Throwable th2) {
                    if (z13) {
                        this.argument_ = Collections.unmodifiableList(this.argument_);
                    }
                    try {
                        codedOutputStreamI.h();
                    } catch (IOException unused) {
                    } finally {
                        this.unknownFields = bVar.i();
                    }
                    makeExtensionsImmutable();
                    throw th2;
                }
            } catch (InvalidProtocolBufferException e12) {
                throw e12.setUnfinishedMessage(this);
            } catch (IOException e13) {
                throw new InvalidProtocolBufferException(e13.getMessage()).setUnfinishedMessage(this);
            }
        }
        if (z13) {
            this.argument_ = Collections.unmodifiableList(this.argument_);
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
