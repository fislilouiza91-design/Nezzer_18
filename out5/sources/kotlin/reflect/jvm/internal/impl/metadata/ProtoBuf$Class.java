package kotlin.reflect.jvm.internal.impl.metadata;

import com.taobao.metrickit.event.EventCenter;
import com.taobao.zcache.global.ZCacheGlobal;
import com.uc.crashsdk.export.CrashStatKey;
import com.uc.webview.base.cyclone.BSError;
import com.uc.webview.export.extension.SettingKeys;
import com.uc.webview.export.extension.UCCore;
import com.uc.webview.export.extension.UCExtension;
import java.io.IOException;
import java.io.InputStream;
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
import kotlin.reflect.jvm.internal.impl.protobuf.m;
import kotlin.reflect.jvm.internal.impl.protobuf.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class ProtoBuf$Class extends GeneratedMessageLite.ExtendableMessage<ProtoBuf$Class> {
    public static o<ProtoBuf$Class> PARSER = new a();
    private static final ProtoBuf$Class defaultInstance;
    private int bitField0_;
    private int companionObjectName_;
    private List<ProtoBuf$CompilerPluginData> compilerPluginData_;
    private List<ProtoBuf$Constructor> constructor_;
    private int contextReceiverTypeIdMemoizedSerializedSize;
    private List<Integer> contextReceiverTypeId_;
    private List<ProtoBuf$Type> contextReceiverType_;
    private List<ProtoBuf$EnumEntry> enumEntry_;
    private int flags_;
    private int fqName_;
    private List<ProtoBuf$Function> function_;
    private int inlineClassUnderlyingPropertyName_;
    private int inlineClassUnderlyingTypeId_;
    private ProtoBuf$Type inlineClassUnderlyingType_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private int multiFieldValueClassUnderlyingNameMemoizedSerializedSize;
    private List<Integer> multiFieldValueClassUnderlyingName_;
    private int multiFieldValueClassUnderlyingTypeIdMemoizedSerializedSize;
    private List<Integer> multiFieldValueClassUnderlyingTypeId_;
    private List<ProtoBuf$Type> multiFieldValueClassUnderlyingType_;
    private int nestedClassNameMemoizedSerializedSize;
    private List<Integer> nestedClassName_;
    private List<ProtoBuf$Property> property_;
    private int sealedSubclassFqNameMemoizedSerializedSize;
    private List<Integer> sealedSubclassFqName_;
    private int supertypeIdMemoizedSerializedSize;
    private List<Integer> supertypeId_;
    private List<ProtoBuf$Type> supertype_;
    private List<ProtoBuf$TypeAlias> typeAlias_;
    private List<ProtoBuf$TypeParameter> typeParameter_;
    private ProtoBuf$TypeTable typeTable_;
    private final c unknownFields;
    private ProtoBuf$VersionRequirementTable versionRequirementTable_;
    private List<Integer> versionRequirement_;

    public enum Kind implements g.a {
        CLASS(0, 0),
        INTERFACE(1, 1),
        ENUM_CLASS(2, 2),
        ENUM_ENTRY(3, 3),
        ANNOTATION_CLASS(4, 4),
        OBJECT(5, 5),
        COMPANION_OBJECT(6, 6);

        private static g.b<Kind> internalValueMap = new a();
        private final int value;

        public static class a implements g.b<Kind> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.g.b
            public final g.a a(int i) {
                return Kind.valueOf(i);
            }
        }

        Kind(int i, int i2) {
            this.value = i2;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.g.a
        public final int getNumber() {
            return this.value;
        }

        public static Kind valueOf(int i) {
            switch (i) {
                case 0:
                    return CLASS;
                case 1:
                    return INTERFACE;
                case 2:
                    return ENUM_CLASS;
                case 3:
                    return ENUM_ENTRY;
                case 4:
                    return ANNOTATION_CLASS;
                case 5:
                    return OBJECT;
                case 6:
                    return COMPANION_OBJECT;
                default:
                    return null;
            }
        }
    }

    public static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<ProtoBuf$Class> {
        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
        public final Object a(d dVar, e eVar) throws InvalidProtocolBufferException {
            return new ProtoBuf$Class(dVar, eVar);
        }
    }

    public static final class b extends GeneratedMessageLite.c<ProtoBuf$Class, b> {
        public List<Integer> A;
        public ProtoBuf$VersionRequirementTable B;
        public List<ProtoBuf$CompilerPluginData> C;
        public int d;
        public int e = 6;
        public int f;
        public int g;
        public List<ProtoBuf$TypeParameter> h;
        public List<ProtoBuf$Type> i;
        public List<Integer> j;
        public List<Integer> k;
        public List<ProtoBuf$Type> l;
        public List<Integer> m;
        public List<ProtoBuf$Constructor> n;
        public List<ProtoBuf$Function> o;
        public List<ProtoBuf$Property> p;
        public List<ProtoBuf$TypeAlias> q;
        public List<ProtoBuf$EnumEntry> r;
        public List<Integer> s;
        public int t;
        public ProtoBuf$Type u;
        public int v;
        public List<Integer> w;
        public List<ProtoBuf$Type> x;
        public List<Integer> y;
        public ProtoBuf$TypeTable z;

        public b() {
            List list = Collections.EMPTY_LIST;
            this.h = list;
            this.i = list;
            this.j = list;
            this.k = list;
            this.l = list;
            this.m = list;
            this.n = list;
            this.o = list;
            this.p = list;
            this.q = list;
            this.r = list;
            this.s = list;
            this.u = ProtoBuf$Type.getDefaultInstance();
            this.w = list;
            this.x = list;
            this.y = list;
            this.z = ProtoBuf$TypeTable.getDefaultInstance();
            this.A = list;
            this.B = ProtoBuf$VersionRequirementTable.getDefaultInstance();
            this.C = list;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0101a
        /* JADX INFO: renamed from: a */
        public final /* bridge */ /* synthetic */ kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0101a r(d dVar, e eVar) throws Throwable {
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
            ProtoBuf$Class protoBuf$ClassE = e();
            if (protoBuf$ClassE.isInitialized()) {
                return protoBuf$ClassE;
            }
            throw new UninitializedMessageException(protoBuf$ClassE);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.b
        public final /* bridge */ /* synthetic */ GeneratedMessageLite.b c(GeneratedMessageLite generatedMessageLite) {
            f((ProtoBuf$Class) generatedMessageLite);
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.b
        public final Object clone() throws CloneNotSupportedException {
            b bVar = new b();
            bVar.f(e());
            return bVar;
        }

        public final ProtoBuf$Class e() {
            ProtoBuf$Class protoBuf$Class = new ProtoBuf$Class(this);
            int i = this.d;
            int i2 = (i & 1) != 1 ? 0 : 1;
            protoBuf$Class.flags_ = this.e;
            if ((i & 2) == 2) {
                i2 |= 2;
            }
            protoBuf$Class.fqName_ = this.f;
            if ((i & 4) == 4) {
                i2 |= 4;
            }
            protoBuf$Class.companionObjectName_ = this.g;
            if ((this.d & 8) == 8) {
                this.h = Collections.unmodifiableList(this.h);
                this.d &= -9;
            }
            protoBuf$Class.typeParameter_ = this.h;
            if ((this.d & 16) == 16) {
                this.i = Collections.unmodifiableList(this.i);
                this.d &= -17;
            }
            protoBuf$Class.supertype_ = this.i;
            if ((this.d & 32) == 32) {
                this.j = Collections.unmodifiableList(this.j);
                this.d &= -33;
            }
            protoBuf$Class.supertypeId_ = this.j;
            if ((this.d & 64) == 64) {
                this.k = Collections.unmodifiableList(this.k);
                this.d &= -65;
            }
            protoBuf$Class.nestedClassName_ = this.k;
            if ((this.d & 128) == 128) {
                this.l = Collections.unmodifiableList(this.l);
                this.d &= BSError.BSDIFF_PATCH_FAILED;
            }
            protoBuf$Class.contextReceiverType_ = this.l;
            if ((this.d & 256) == 256) {
                this.m = Collections.unmodifiableList(this.m);
                this.d &= -257;
            }
            protoBuf$Class.contextReceiverTypeId_ = this.m;
            if ((this.d & 512) == 512) {
                this.n = Collections.unmodifiableList(this.n);
                this.d &= -513;
            }
            protoBuf$Class.constructor_ = this.n;
            if ((this.d & 1024) == 1024) {
                this.o = Collections.unmodifiableList(this.o);
                this.d &= -1025;
            }
            protoBuf$Class.function_ = this.o;
            if ((this.d & 2048) == 2048) {
                this.p = Collections.unmodifiableList(this.p);
                this.d &= -2049;
            }
            protoBuf$Class.property_ = this.p;
            if ((this.d & 4096) == 4096) {
                this.q = Collections.unmodifiableList(this.q);
                this.d &= -4097;
            }
            protoBuf$Class.typeAlias_ = this.q;
            if ((this.d & 8192) == 8192) {
                this.r = Collections.unmodifiableList(this.r);
                this.d &= -8193;
            }
            protoBuf$Class.enumEntry_ = this.r;
            if ((this.d & 16384) == 16384) {
                this.s = Collections.unmodifiableList(this.s);
                this.d &= -16385;
            }
            protoBuf$Class.sealedSubclassFqName_ = this.s;
            if ((i & 32768) == 32768) {
                i2 |= 8;
            }
            protoBuf$Class.inlineClassUnderlyingPropertyName_ = this.t;
            if ((i & ZCacheGlobal.ZCacheFeatureDisableIncrement) == 65536) {
                i2 |= 16;
            }
            protoBuf$Class.inlineClassUnderlyingType_ = this.u;
            if ((i & ZCacheGlobal.ZCacheFeatureUseOldAWPServerAPI) == 131072) {
                i2 |= 32;
            }
            protoBuf$Class.inlineClassUnderlyingTypeId_ = this.v;
            if ((this.d & 262144) == 262144) {
                this.w = Collections.unmodifiableList(this.w);
                this.d &= -262145;
            }
            protoBuf$Class.multiFieldValueClassUnderlyingName_ = this.w;
            if ((this.d & SettingKeys.CREATE_FLAG_RENDER_STRATEGY_ONLY_VALID_ONCE) == 524288) {
                this.x = Collections.unmodifiableList(this.x);
                this.d &= -524289;
            }
            protoBuf$Class.multiFieldValueClassUnderlyingType_ = this.x;
            if ((this.d & 1048576) == 1048576) {
                this.y = Collections.unmodifiableList(this.y);
                this.d &= -1048577;
            }
            protoBuf$Class.multiFieldValueClassUnderlyingTypeId_ = this.y;
            if ((i & UCCore.VERIFY_POLICY_WITH_SHA1) == 2097152) {
                i2 |= 64;
            }
            protoBuf$Class.typeTable_ = this.z;
            if ((this.d & 4194304) == 4194304) {
                this.A = Collections.unmodifiableList(this.A);
                this.d &= -4194305;
            }
            protoBuf$Class.versionRequirement_ = this.A;
            if ((i & 8388608) == 8388608) {
                i2 |= 128;
            }
            protoBuf$Class.versionRequirementTable_ = this.B;
            if ((this.d & UCExtension.EXTEND_INPUT_TYPE_DIGIT) == 16777216) {
                this.C = Collections.unmodifiableList(this.C);
                this.d &= -16777217;
            }
            protoBuf$Class.compilerPluginData_ = this.C;
            protoBuf$Class.bitField0_ = i2;
            return protoBuf$Class;
        }

        public final b f(ProtoBuf$Class protoBuf$Class) {
            if (protoBuf$Class == ProtoBuf$Class.getDefaultInstance()) {
                return this;
            }
            if (protoBuf$Class.hasFlags()) {
                int flags = protoBuf$Class.getFlags();
                this.d |= 1;
                this.e = flags;
            }
            if (protoBuf$Class.hasFqName()) {
                int fqName = protoBuf$Class.getFqName();
                this.d |= 2;
                this.f = fqName;
            }
            if (protoBuf$Class.hasCompanionObjectName()) {
                int companionObjectName = protoBuf$Class.getCompanionObjectName();
                this.d |= 4;
                this.g = companionObjectName;
            }
            if (!protoBuf$Class.typeParameter_.isEmpty()) {
                if (this.h.isEmpty()) {
                    this.h = protoBuf$Class.typeParameter_;
                    this.d &= -9;
                } else {
                    if ((this.d & 8) != 8) {
                        this.h = new ArrayList(this.h);
                        this.d |= 8;
                    }
                    this.h.addAll(protoBuf$Class.typeParameter_);
                }
            }
            if (!protoBuf$Class.supertype_.isEmpty()) {
                if (this.i.isEmpty()) {
                    this.i = protoBuf$Class.supertype_;
                    this.d &= -17;
                } else {
                    if ((this.d & 16) != 16) {
                        this.i = new ArrayList(this.i);
                        this.d |= 16;
                    }
                    this.i.addAll(protoBuf$Class.supertype_);
                }
            }
            if (!protoBuf$Class.supertypeId_.isEmpty()) {
                if (this.j.isEmpty()) {
                    this.j = protoBuf$Class.supertypeId_;
                    this.d &= -33;
                } else {
                    if ((this.d & 32) != 32) {
                        this.j = new ArrayList(this.j);
                        this.d |= 32;
                    }
                    this.j.addAll(protoBuf$Class.supertypeId_);
                }
            }
            if (!protoBuf$Class.nestedClassName_.isEmpty()) {
                if (this.k.isEmpty()) {
                    this.k = protoBuf$Class.nestedClassName_;
                    this.d &= -65;
                } else {
                    if ((this.d & 64) != 64) {
                        this.k = new ArrayList(this.k);
                        this.d |= 64;
                    }
                    this.k.addAll(protoBuf$Class.nestedClassName_);
                }
            }
            if (!protoBuf$Class.contextReceiverType_.isEmpty()) {
                if (this.l.isEmpty()) {
                    this.l = protoBuf$Class.contextReceiverType_;
                    this.d &= BSError.BSDIFF_PATCH_FAILED;
                } else {
                    if ((this.d & 128) != 128) {
                        this.l = new ArrayList(this.l);
                        this.d |= 128;
                    }
                    this.l.addAll(protoBuf$Class.contextReceiverType_);
                }
            }
            if (!protoBuf$Class.contextReceiverTypeId_.isEmpty()) {
                if (this.m.isEmpty()) {
                    this.m = protoBuf$Class.contextReceiverTypeId_;
                    this.d &= -257;
                } else {
                    if ((this.d & 256) != 256) {
                        this.m = new ArrayList(this.m);
                        this.d |= 256;
                    }
                    this.m.addAll(protoBuf$Class.contextReceiverTypeId_);
                }
            }
            if (!protoBuf$Class.constructor_.isEmpty()) {
                if (this.n.isEmpty()) {
                    this.n = protoBuf$Class.constructor_;
                    this.d &= -513;
                } else {
                    if ((this.d & 512) != 512) {
                        this.n = new ArrayList(this.n);
                        this.d |= 512;
                    }
                    this.n.addAll(protoBuf$Class.constructor_);
                }
            }
            if (!protoBuf$Class.function_.isEmpty()) {
                if (this.o.isEmpty()) {
                    this.o = protoBuf$Class.function_;
                    this.d &= -1025;
                } else {
                    if ((this.d & 1024) != 1024) {
                        this.o = new ArrayList(this.o);
                        this.d |= 1024;
                    }
                    this.o.addAll(protoBuf$Class.function_);
                }
            }
            if (!protoBuf$Class.property_.isEmpty()) {
                if (this.p.isEmpty()) {
                    this.p = protoBuf$Class.property_;
                    this.d &= -2049;
                } else {
                    if ((this.d & 2048) != 2048) {
                        this.p = new ArrayList(this.p);
                        this.d |= 2048;
                    }
                    this.p.addAll(protoBuf$Class.property_);
                }
            }
            if (!protoBuf$Class.typeAlias_.isEmpty()) {
                if (this.q.isEmpty()) {
                    this.q = protoBuf$Class.typeAlias_;
                    this.d &= -4097;
                } else {
                    if ((this.d & 4096) != 4096) {
                        this.q = new ArrayList(this.q);
                        this.d |= 4096;
                    }
                    this.q.addAll(protoBuf$Class.typeAlias_);
                }
            }
            if (!protoBuf$Class.enumEntry_.isEmpty()) {
                if (this.r.isEmpty()) {
                    this.r = protoBuf$Class.enumEntry_;
                    this.d &= -8193;
                } else {
                    if ((this.d & 8192) != 8192) {
                        this.r = new ArrayList(this.r);
                        this.d |= 8192;
                    }
                    this.r.addAll(protoBuf$Class.enumEntry_);
                }
            }
            if (!protoBuf$Class.sealedSubclassFqName_.isEmpty()) {
                if (this.s.isEmpty()) {
                    this.s = protoBuf$Class.sealedSubclassFqName_;
                    this.d &= -16385;
                } else {
                    if ((this.d & 16384) != 16384) {
                        this.s = new ArrayList(this.s);
                        this.d |= 16384;
                    }
                    this.s.addAll(protoBuf$Class.sealedSubclassFqName_);
                }
            }
            if (protoBuf$Class.hasInlineClassUnderlyingPropertyName()) {
                int inlineClassUnderlyingPropertyName = protoBuf$Class.getInlineClassUnderlyingPropertyName();
                this.d |= 32768;
                this.t = inlineClassUnderlyingPropertyName;
            }
            if (protoBuf$Class.hasInlineClassUnderlyingType()) {
                ProtoBuf$Type inlineClassUnderlyingType = protoBuf$Class.getInlineClassUnderlyingType();
                if ((this.d & ZCacheGlobal.ZCacheFeatureDisableIncrement) != 65536 || this.u == ProtoBuf$Type.getDefaultInstance()) {
                    this.u = inlineClassUnderlyingType;
                } else {
                    ProtoBuf$Type.b bVarNewBuilder = ProtoBuf$Type.newBuilder(this.u);
                    bVarNewBuilder.f(inlineClassUnderlyingType);
                    this.u = bVarNewBuilder.e();
                }
                this.d |= ZCacheGlobal.ZCacheFeatureDisableIncrement;
            }
            if (protoBuf$Class.hasInlineClassUnderlyingTypeId()) {
                int inlineClassUnderlyingTypeId = protoBuf$Class.getInlineClassUnderlyingTypeId();
                this.d |= ZCacheGlobal.ZCacheFeatureUseOldAWPServerAPI;
                this.v = inlineClassUnderlyingTypeId;
            }
            if (!protoBuf$Class.multiFieldValueClassUnderlyingName_.isEmpty()) {
                if (this.w.isEmpty()) {
                    this.w = protoBuf$Class.multiFieldValueClassUnderlyingName_;
                    this.d &= -262145;
                } else {
                    if ((this.d & 262144) != 262144) {
                        this.w = new ArrayList(this.w);
                        this.d |= 262144;
                    }
                    this.w.addAll(protoBuf$Class.multiFieldValueClassUnderlyingName_);
                }
            }
            if (!protoBuf$Class.multiFieldValueClassUnderlyingType_.isEmpty()) {
                if (this.x.isEmpty()) {
                    this.x = protoBuf$Class.multiFieldValueClassUnderlyingType_;
                    this.d &= -524289;
                } else {
                    if ((this.d & SettingKeys.CREATE_FLAG_RENDER_STRATEGY_ONLY_VALID_ONCE) != 524288) {
                        this.x = new ArrayList(this.x);
                        this.d |= SettingKeys.CREATE_FLAG_RENDER_STRATEGY_ONLY_VALID_ONCE;
                    }
                    this.x.addAll(protoBuf$Class.multiFieldValueClassUnderlyingType_);
                }
            }
            if (!protoBuf$Class.multiFieldValueClassUnderlyingTypeId_.isEmpty()) {
                if (this.y.isEmpty()) {
                    this.y = protoBuf$Class.multiFieldValueClassUnderlyingTypeId_;
                    this.d &= -1048577;
                } else {
                    if ((this.d & 1048576) != 1048576) {
                        this.y = new ArrayList(this.y);
                        this.d |= 1048576;
                    }
                    this.y.addAll(protoBuf$Class.multiFieldValueClassUnderlyingTypeId_);
                }
            }
            if (protoBuf$Class.hasTypeTable()) {
                ProtoBuf$TypeTable typeTable = protoBuf$Class.getTypeTable();
                if ((this.d & UCCore.VERIFY_POLICY_WITH_SHA1) != 2097152 || this.z == ProtoBuf$TypeTable.getDefaultInstance()) {
                    this.z = typeTable;
                } else {
                    ProtoBuf$TypeTable.b bVarNewBuilder2 = ProtoBuf$TypeTable.newBuilder(this.z);
                    bVarNewBuilder2.e(typeTable);
                    this.z = bVarNewBuilder2.d();
                }
                this.d |= UCCore.VERIFY_POLICY_WITH_SHA1;
            }
            if (!protoBuf$Class.versionRequirement_.isEmpty()) {
                if (this.A.isEmpty()) {
                    this.A = protoBuf$Class.versionRequirement_;
                    this.d &= -4194305;
                } else {
                    if ((this.d & 4194304) != 4194304) {
                        this.A = new ArrayList(this.A);
                        this.d |= 4194304;
                    }
                    this.A.addAll(protoBuf$Class.versionRequirement_);
                }
            }
            if (protoBuf$Class.hasVersionRequirementTable()) {
                ProtoBuf$VersionRequirementTable versionRequirementTable = protoBuf$Class.getVersionRequirementTable();
                if ((this.d & 8388608) != 8388608 || this.B == ProtoBuf$VersionRequirementTable.getDefaultInstance()) {
                    this.B = versionRequirementTable;
                } else {
                    ProtoBuf$VersionRequirementTable.b bVarNewBuilder3 = ProtoBuf$VersionRequirementTable.newBuilder(this.B);
                    bVarNewBuilder3.e(versionRequirementTable);
                    this.B = bVarNewBuilder3.d();
                }
                this.d |= 8388608;
            }
            if (!protoBuf$Class.compilerPluginData_.isEmpty()) {
                if (this.C.isEmpty()) {
                    this.C = protoBuf$Class.compilerPluginData_;
                    this.d &= -16777217;
                } else {
                    if ((this.d & UCExtension.EXTEND_INPUT_TYPE_DIGIT) != 16777216) {
                        this.C = new ArrayList(this.C);
                        this.d |= UCExtension.EXTEND_INPUT_TYPE_DIGIT;
                    }
                    this.C.addAll(protoBuf$Class.compilerPluginData_);
                }
            }
            d(protoBuf$Class);
            this.a = this.a.b(protoBuf$Class.unknownFields);
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        public final void g(d dVar, e eVar) throws Throwable {
            ProtoBuf$Class protoBuf$Class = null;
            try {
                try {
                    f(ProtoBuf$Class.PARSER.a(dVar, eVar));
                } catch (InvalidProtocolBufferException e) {
                    ProtoBuf$Class protoBuf$Class2 = (ProtoBuf$Class) e.getUnfinishedMessage();
                    try {
                        throw e;
                    } catch (Throwable th) {
                        th = th;
                        protoBuf$Class = protoBuf$Class2;
                        if (protoBuf$Class != null) {
                            f(protoBuf$Class);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (protoBuf$Class != null) {
                    f(protoBuf$Class);
                }
                throw th;
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0101a, kotlin.reflect.jvm.internal.impl.protobuf.m.a
        public final /* bridge */ /* synthetic */ m.a r(d dVar, e eVar) throws Throwable {
            g(dVar, eVar);
            return this;
        }
    }

    static {
        ProtoBuf$Class protoBuf$Class = new ProtoBuf$Class(true);
        defaultInstance = protoBuf$Class;
        protoBuf$Class.initFields();
    }

    public static ProtoBuf$Class getDefaultInstance() {
        return defaultInstance;
    }

    private void initFields() {
        this.flags_ = 6;
        this.fqName_ = 0;
        this.companionObjectName_ = 0;
        List list = Collections.EMPTY_LIST;
        this.typeParameter_ = list;
        this.supertype_ = list;
        this.supertypeId_ = list;
        this.nestedClassName_ = list;
        this.contextReceiverType_ = list;
        this.contextReceiverTypeId_ = list;
        this.constructor_ = list;
        this.function_ = list;
        this.property_ = list;
        this.typeAlias_ = list;
        this.enumEntry_ = list;
        this.sealedSubclassFqName_ = list;
        this.inlineClassUnderlyingPropertyName_ = 0;
        this.inlineClassUnderlyingType_ = ProtoBuf$Type.getDefaultInstance();
        this.inlineClassUnderlyingTypeId_ = 0;
        this.multiFieldValueClassUnderlyingName_ = list;
        this.multiFieldValueClassUnderlyingType_ = list;
        this.multiFieldValueClassUnderlyingTypeId_ = list;
        this.typeTable_ = ProtoBuf$TypeTable.getDefaultInstance();
        this.versionRequirement_ = list;
        this.versionRequirementTable_ = ProtoBuf$VersionRequirementTable.getDefaultInstance();
        this.compilerPluginData_ = list;
    }

    public static b newBuilder(ProtoBuf$Class protoBuf$Class) {
        b bVarNewBuilder = newBuilder();
        bVarNewBuilder.f(protoBuf$Class);
        return bVarNewBuilder;
    }

    public static ProtoBuf$Class parseFrom(InputStream inputStream, e eVar) throws IOException {
        kotlin.reflect.jvm.internal.impl.protobuf.b bVar = (kotlin.reflect.jvm.internal.impl.protobuf.b) PARSER;
        bVar.getClass();
        d dVar = new d(inputStream);
        m mVar = (m) bVar.a(dVar, eVar);
        try {
            dVar.a(0);
            kotlin.reflect.jvm.internal.impl.protobuf.b.b(mVar);
            return (ProtoBuf$Class) mVar;
        } catch (InvalidProtocolBufferException e) {
            throw e.setUnfinishedMessage(mVar);
        }
    }

    public int getCompanionObjectName() {
        return this.companionObjectName_;
    }

    public ProtoBuf$CompilerPluginData getCompilerPluginData(int i) {
        return this.compilerPluginData_.get(i);
    }

    public int getCompilerPluginDataCount() {
        return this.compilerPluginData_.size();
    }

    public ProtoBuf$Constructor getConstructor(int i) {
        return this.constructor_.get(i);
    }

    public int getConstructorCount() {
        return this.constructor_.size();
    }

    public List<ProtoBuf$Constructor> getConstructorList() {
        return this.constructor_;
    }

    public ProtoBuf$Type getContextReceiverType(int i) {
        return this.contextReceiverType_.get(i);
    }

    public int getContextReceiverTypeCount() {
        return this.contextReceiverType_.size();
    }

    public List<Integer> getContextReceiverTypeIdList() {
        return this.contextReceiverTypeId_;
    }

    public List<ProtoBuf$Type> getContextReceiverTypeList() {
        return this.contextReceiverType_;
    }

    public ProtoBuf$EnumEntry getEnumEntry(int i) {
        return this.enumEntry_.get(i);
    }

    public int getEnumEntryCount() {
        return this.enumEntry_.size();
    }

    public List<ProtoBuf$EnumEntry> getEnumEntryList() {
        return this.enumEntry_;
    }

    public int getFlags() {
        return this.flags_;
    }

    public int getFqName() {
        return this.fqName_;
    }

    public ProtoBuf$Function getFunction(int i) {
        return this.function_.get(i);
    }

    public int getFunctionCount() {
        return this.function_.size();
    }

    public List<ProtoBuf$Function> getFunctionList() {
        return this.function_;
    }

    public int getInlineClassUnderlyingPropertyName() {
        return this.inlineClassUnderlyingPropertyName_;
    }

    public ProtoBuf$Type getInlineClassUnderlyingType() {
        return this.inlineClassUnderlyingType_;
    }

    public int getInlineClassUnderlyingTypeId() {
        return this.inlineClassUnderlyingTypeId_;
    }

    public int getMultiFieldValueClassUnderlyingNameCount() {
        return this.multiFieldValueClassUnderlyingName_.size();
    }

    public List<Integer> getMultiFieldValueClassUnderlyingNameList() {
        return this.multiFieldValueClassUnderlyingName_;
    }

    public ProtoBuf$Type getMultiFieldValueClassUnderlyingType(int i) {
        return this.multiFieldValueClassUnderlyingType_.get(i);
    }

    public int getMultiFieldValueClassUnderlyingTypeCount() {
        return this.multiFieldValueClassUnderlyingType_.size();
    }

    public int getMultiFieldValueClassUnderlyingTypeIdCount() {
        return this.multiFieldValueClassUnderlyingTypeId_.size();
    }

    public List<Integer> getMultiFieldValueClassUnderlyingTypeIdList() {
        return this.multiFieldValueClassUnderlyingTypeId_;
    }

    public List<ProtoBuf$Type> getMultiFieldValueClassUnderlyingTypeList() {
        return this.multiFieldValueClassUnderlyingType_;
    }

    public List<Integer> getNestedClassNameList() {
        return this.nestedClassName_;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public o<ProtoBuf$Class> getParserForType() {
        return PARSER;
    }

    public ProtoBuf$Property getProperty(int i) {
        return this.property_.get(i);
    }

    public int getPropertyCount() {
        return this.property_.size();
    }

    public List<ProtoBuf$Property> getPropertyList() {
        return this.property_;
    }

    public List<Integer> getSealedSubclassFqNameList() {
        return this.sealedSubclassFqName_;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.m
    public int getSerializedSize() {
        int i = this.memoizedSerializedSize;
        if (i != -1) {
            return i;
        }
        int iB = (this.bitField0_ & 1) == 1 ? CodedOutputStream.b(1, this.flags_) : 0;
        int iC = 0;
        for (int i2 = 0; i2 < this.supertypeId_.size(); i2++) {
            iC += CodedOutputStream.c(this.supertypeId_.get(i2).intValue());
        }
        int iD = iB + iC;
        if (!getSupertypeIdList().isEmpty()) {
            iD = iD + 1 + CodedOutputStream.c(iC);
        }
        this.supertypeIdMemoizedSerializedSize = iC;
        if ((this.bitField0_ & 2) == 2) {
            iD += CodedOutputStream.b(3, this.fqName_);
        }
        if ((this.bitField0_ & 4) == 4) {
            iD += CodedOutputStream.b(4, this.companionObjectName_);
        }
        for (int i3 = 0; i3 < this.typeParameter_.size(); i3++) {
            iD += CodedOutputStream.d(5, this.typeParameter_.get(i3));
        }
        for (int i4 = 0; i4 < this.supertype_.size(); i4++) {
            iD += CodedOutputStream.d(6, this.supertype_.get(i4));
        }
        int iC2 = 0;
        for (int i5 = 0; i5 < this.nestedClassName_.size(); i5++) {
            iC2 += CodedOutputStream.c(this.nestedClassName_.get(i5).intValue());
        }
        int iD2 = iD + iC2;
        if (!getNestedClassNameList().isEmpty()) {
            iD2 = iD2 + 1 + CodedOutputStream.c(iC2);
        }
        this.nestedClassNameMemoizedSerializedSize = iC2;
        for (int i6 = 0; i6 < this.constructor_.size(); i6++) {
            iD2 += CodedOutputStream.d(8, this.constructor_.get(i6));
        }
        for (int i7 = 0; i7 < this.function_.size(); i7++) {
            iD2 += CodedOutputStream.d(9, this.function_.get(i7));
        }
        for (int i8 = 0; i8 < this.property_.size(); i8++) {
            iD2 += CodedOutputStream.d(10, this.property_.get(i8));
        }
        for (int i9 = 0; i9 < this.typeAlias_.size(); i9++) {
            iD2 += CodedOutputStream.d(11, this.typeAlias_.get(i9));
        }
        for (int i10 = 0; i10 < this.enumEntry_.size(); i10++) {
            iD2 += CodedOutputStream.d(13, this.enumEntry_.get(i10));
        }
        int iC3 = 0;
        for (int i11 = 0; i11 < this.sealedSubclassFqName_.size(); i11++) {
            iC3 += CodedOutputStream.c(this.sealedSubclassFqName_.get(i11).intValue());
        }
        int iD3 = iD2 + iC3;
        if (!getSealedSubclassFqNameList().isEmpty()) {
            iD3 = iD3 + 2 + CodedOutputStream.c(iC3);
        }
        this.sealedSubclassFqNameMemoizedSerializedSize = iC3;
        if ((this.bitField0_ & 8) == 8) {
            iD3 += CodedOutputStream.b(17, this.inlineClassUnderlyingPropertyName_);
        }
        if ((this.bitField0_ & 16) == 16) {
            iD3 += CodedOutputStream.d(18, this.inlineClassUnderlyingType_);
        }
        if ((this.bitField0_ & 32) == 32) {
            iD3 += CodedOutputStream.b(19, this.inlineClassUnderlyingTypeId_);
        }
        for (int i12 = 0; i12 < this.contextReceiverType_.size(); i12++) {
            iD3 += CodedOutputStream.d(20, this.contextReceiverType_.get(i12));
        }
        int iC4 = 0;
        for (int i13 = 0; i13 < this.contextReceiverTypeId_.size(); i13++) {
            iC4 += CodedOutputStream.c(this.contextReceiverTypeId_.get(i13).intValue());
        }
        int iC5 = iD3 + iC4;
        if (!getContextReceiverTypeIdList().isEmpty()) {
            iC5 = iC5 + 2 + CodedOutputStream.c(iC4);
        }
        this.contextReceiverTypeIdMemoizedSerializedSize = iC4;
        int iC6 = 0;
        for (int i14 = 0; i14 < this.multiFieldValueClassUnderlyingName_.size(); i14++) {
            iC6 += CodedOutputStream.c(this.multiFieldValueClassUnderlyingName_.get(i14).intValue());
        }
        int iD4 = iC5 + iC6;
        if (!getMultiFieldValueClassUnderlyingNameList().isEmpty()) {
            iD4 = iD4 + 2 + CodedOutputStream.c(iC6);
        }
        this.multiFieldValueClassUnderlyingNameMemoizedSerializedSize = iC6;
        for (int i15 = 0; i15 < this.multiFieldValueClassUnderlyingType_.size(); i15++) {
            iD4 += CodedOutputStream.d(23, this.multiFieldValueClassUnderlyingType_.get(i15));
        }
        int iC7 = 0;
        for (int i16 = 0; i16 < this.multiFieldValueClassUnderlyingTypeId_.size(); i16++) {
            iC7 += CodedOutputStream.c(this.multiFieldValueClassUnderlyingTypeId_.get(i16).intValue());
        }
        int iD5 = iD4 + iC7;
        if (!getMultiFieldValueClassUnderlyingTypeIdList().isEmpty()) {
            iD5 = iD5 + 2 + CodedOutputStream.c(iC7);
        }
        this.multiFieldValueClassUnderlyingTypeIdMemoizedSerializedSize = iC7;
        if ((this.bitField0_ & 64) == 64) {
            iD5 += CodedOutputStream.d(30, this.typeTable_);
        }
        int iC8 = 0;
        for (int i17 = 0; i17 < this.versionRequirement_.size(); i17++) {
            iC8 += CodedOutputStream.c(this.versionRequirement_.get(i17).intValue());
        }
        int size = (getVersionRequirementList().size() * 2) + iD5 + iC8;
        if ((this.bitField0_ & 128) == 128) {
            size += CodedOutputStream.d(32, this.versionRequirementTable_);
        }
        for (int i18 = 0; i18 < this.compilerPluginData_.size(); i18++) {
            size += CodedOutputStream.d(33, this.compilerPluginData_.get(i18));
        }
        int size2 = this.unknownFields.size() + extensionsSerializedSize() + size;
        this.memoizedSerializedSize = size2;
        return size2;
    }

    public ProtoBuf$Type getSupertype(int i) {
        return this.supertype_.get(i);
    }

    public int getSupertypeCount() {
        return this.supertype_.size();
    }

    public List<Integer> getSupertypeIdList() {
        return this.supertypeId_;
    }

    public List<ProtoBuf$Type> getSupertypeList() {
        return this.supertype_;
    }

    public ProtoBuf$TypeAlias getTypeAlias(int i) {
        return this.typeAlias_.get(i);
    }

    public int getTypeAliasCount() {
        return this.typeAlias_.size();
    }

    public List<ProtoBuf$TypeAlias> getTypeAliasList() {
        return this.typeAlias_;
    }

    public ProtoBuf$TypeParameter getTypeParameter(int i) {
        return this.typeParameter_.get(i);
    }

    public int getTypeParameterCount() {
        return this.typeParameter_.size();
    }

    public List<ProtoBuf$TypeParameter> getTypeParameterList() {
        return this.typeParameter_;
    }

    public ProtoBuf$TypeTable getTypeTable() {
        return this.typeTable_;
    }

    public List<Integer> getVersionRequirementList() {
        return this.versionRequirement_;
    }

    public ProtoBuf$VersionRequirementTable getVersionRequirementTable() {
        return this.versionRequirementTable_;
    }

    public boolean hasCompanionObjectName() {
        return (this.bitField0_ & 4) == 4;
    }

    public boolean hasFlags() {
        return (this.bitField0_ & 1) == 1;
    }

    public boolean hasFqName() {
        return (this.bitField0_ & 2) == 2;
    }

    public boolean hasInlineClassUnderlyingPropertyName() {
        return (this.bitField0_ & 8) == 8;
    }

    public boolean hasInlineClassUnderlyingType() {
        return (this.bitField0_ & 16) == 16;
    }

    public boolean hasInlineClassUnderlyingTypeId() {
        return (this.bitField0_ & 32) == 32;
    }

    public boolean hasTypeTable() {
        return (this.bitField0_ & 64) == 64;
    }

    public boolean hasVersionRequirementTable() {
        return (this.bitField0_ & 128) == 128;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.n
    public final boolean isInitialized() {
        byte b2 = this.memoizedIsInitialized;
        if (b2 == 1) {
            return true;
        }
        if (b2 == 0) {
            return false;
        }
        if (!hasFqName()) {
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }
        for (int i = 0; i < getTypeParameterCount(); i++) {
            if (!getTypeParameter(i).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        for (int i2 = 0; i2 < getSupertypeCount(); i2++) {
            if (!getSupertype(i2).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        for (int i3 = 0; i3 < getContextReceiverTypeCount(); i3++) {
            if (!getContextReceiverType(i3).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        for (int i4 = 0; i4 < getConstructorCount(); i4++) {
            if (!getConstructor(i4).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        for (int i5 = 0; i5 < getFunctionCount(); i5++) {
            if (!getFunction(i5).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        for (int i6 = 0; i6 < getPropertyCount(); i6++) {
            if (!getProperty(i6).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        for (int i7 = 0; i7 < getTypeAliasCount(); i7++) {
            if (!getTypeAlias(i7).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        for (int i8 = 0; i8 < getEnumEntryCount(); i8++) {
            if (!getEnumEntry(i8).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        if (hasInlineClassUnderlyingType() && !getInlineClassUnderlyingType().isInitialized()) {
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }
        for (int i9 = 0; i9 < getMultiFieldValueClassUnderlyingTypeCount(); i9++) {
            if (!getMultiFieldValueClassUnderlyingType(i9).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        if (hasTypeTable() && !getTypeTable().isInitialized()) {
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < getCompilerPluginDataCount(); i10++) {
            if (!getCompilerPluginData(i10).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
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
        if ((this.bitField0_ & 1) == 1) {
            codedOutputStream.l(1, this.flags_);
        }
        if (getSupertypeIdList().size() > 0) {
            codedOutputStream.t(18);
            codedOutputStream.t(this.supertypeIdMemoizedSerializedSize);
        }
        for (int i = 0; i < this.supertypeId_.size(); i++) {
            codedOutputStream.m(this.supertypeId_.get(i).intValue());
        }
        if ((this.bitField0_ & 2) == 2) {
            codedOutputStream.l(3, this.fqName_);
        }
        if ((this.bitField0_ & 4) == 4) {
            codedOutputStream.l(4, this.companionObjectName_);
        }
        for (int i2 = 0; i2 < this.typeParameter_.size(); i2++) {
            codedOutputStream.n(5, this.typeParameter_.get(i2));
        }
        for (int i3 = 0; i3 < this.supertype_.size(); i3++) {
            codedOutputStream.n(6, this.supertype_.get(i3));
        }
        if (getNestedClassNameList().size() > 0) {
            codedOutputStream.t(58);
            codedOutputStream.t(this.nestedClassNameMemoizedSerializedSize);
        }
        for (int i4 = 0; i4 < this.nestedClassName_.size(); i4++) {
            codedOutputStream.m(this.nestedClassName_.get(i4).intValue());
        }
        for (int i5 = 0; i5 < this.constructor_.size(); i5++) {
            codedOutputStream.n(8, this.constructor_.get(i5));
        }
        for (int i6 = 0; i6 < this.function_.size(); i6++) {
            codedOutputStream.n(9, this.function_.get(i6));
        }
        for (int i7 = 0; i7 < this.property_.size(); i7++) {
            codedOutputStream.n(10, this.property_.get(i7));
        }
        for (int i8 = 0; i8 < this.typeAlias_.size(); i8++) {
            codedOutputStream.n(11, this.typeAlias_.get(i8));
        }
        for (int i9 = 0; i9 < this.enumEntry_.size(); i9++) {
            codedOutputStream.n(13, this.enumEntry_.get(i9));
        }
        if (getSealedSubclassFqNameList().size() > 0) {
            codedOutputStream.t(130);
            codedOutputStream.t(this.sealedSubclassFqNameMemoizedSerializedSize);
        }
        for (int i10 = 0; i10 < this.sealedSubclassFqName_.size(); i10++) {
            codedOutputStream.m(this.sealedSubclassFqName_.get(i10).intValue());
        }
        if ((this.bitField0_ & 8) == 8) {
            codedOutputStream.l(17, this.inlineClassUnderlyingPropertyName_);
        }
        if ((this.bitField0_ & 16) == 16) {
            codedOutputStream.n(18, this.inlineClassUnderlyingType_);
        }
        if ((this.bitField0_ & 32) == 32) {
            codedOutputStream.l(19, this.inlineClassUnderlyingTypeId_);
        }
        for (int i11 = 0; i11 < this.contextReceiverType_.size(); i11++) {
            codedOutputStream.n(20, this.contextReceiverType_.get(i11));
        }
        if (getContextReceiverTypeIdList().size() > 0) {
            codedOutputStream.t(170);
            codedOutputStream.t(this.contextReceiverTypeIdMemoizedSerializedSize);
        }
        for (int i12 = 0; i12 < this.contextReceiverTypeId_.size(); i12++) {
            codedOutputStream.m(this.contextReceiverTypeId_.get(i12).intValue());
        }
        if (getMultiFieldValueClassUnderlyingNameList().size() > 0) {
            codedOutputStream.t(178);
            codedOutputStream.t(this.multiFieldValueClassUnderlyingNameMemoizedSerializedSize);
        }
        for (int i13 = 0; i13 < this.multiFieldValueClassUnderlyingName_.size(); i13++) {
            codedOutputStream.m(this.multiFieldValueClassUnderlyingName_.get(i13).intValue());
        }
        for (int i14 = 0; i14 < this.multiFieldValueClassUnderlyingType_.size(); i14++) {
            codedOutputStream.n(23, this.multiFieldValueClassUnderlyingType_.get(i14));
        }
        if (getMultiFieldValueClassUnderlyingTypeIdList().size() > 0) {
            codedOutputStream.t(194);
            codedOutputStream.t(this.multiFieldValueClassUnderlyingTypeIdMemoizedSerializedSize);
        }
        for (int i15 = 0; i15 < this.multiFieldValueClassUnderlyingTypeId_.size(); i15++) {
            codedOutputStream.m(this.multiFieldValueClassUnderlyingTypeId_.get(i15).intValue());
        }
        if ((this.bitField0_ & 64) == 64) {
            codedOutputStream.n(30, this.typeTable_);
        }
        for (int i16 = 0; i16 < this.versionRequirement_.size(); i16++) {
            codedOutputStream.l(31, this.versionRequirement_.get(i16).intValue());
        }
        if ((this.bitField0_ & 128) == 128) {
            codedOutputStream.n(32, this.versionRequirementTable_);
        }
        for (int i17 = 0; i17 < this.compilerPluginData_.size(); i17++) {
            codedOutputStream.n(33, this.compilerPluginData_.get(i17));
        }
        aVarNewExtensionWriter.a(19000, codedOutputStream);
        codedOutputStream.p(this.unknownFields);
    }

    public static b newBuilder() {
        return new b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public ProtoBuf$Class getDefaultInstanceForType() {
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

    private ProtoBuf$Class(GeneratedMessageLite.c<ProtoBuf$Class, ?> cVar) {
        super(cVar);
        this.supertypeIdMemoizedSerializedSize = -1;
        this.nestedClassNameMemoizedSerializedSize = -1;
        this.contextReceiverTypeIdMemoizedSerializedSize = -1;
        this.sealedSubclassFqNameMemoizedSerializedSize = -1;
        this.multiFieldValueClassUnderlyingNameMemoizedSerializedSize = -1;
        this.multiFieldValueClassUnderlyingTypeIdMemoizedSerializedSize = -1;
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = cVar.a;
    }

    private ProtoBuf$Class(boolean z) {
        this.supertypeIdMemoizedSerializedSize = -1;
        this.nestedClassNameMemoizedSerializedSize = -1;
        this.contextReceiverTypeIdMemoizedSerializedSize = -1;
        this.sealedSubclassFqNameMemoizedSerializedSize = -1;
        this.multiFieldValueClassUnderlyingNameMemoizedSerializedSize = -1;
        this.multiFieldValueClassUnderlyingTypeIdMemoizedSerializedSize = -1;
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = c.a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:10:0x0051  */
    /* JADX WARN: Multi-variable type inference failed */
    private ProtoBuf$Class(d dVar, e eVar) throws Throwable {
        int i;
        this.supertypeIdMemoizedSerializedSize = -1;
        this.nestedClassNameMemoizedSerializedSize = -1;
        this.contextReceiverTypeIdMemoizedSerializedSize = -1;
        this.sealedSubclassFqNameMemoizedSerializedSize = -1;
        this.multiFieldValueClassUnderlyingNameMemoizedSerializedSize = -1;
        this.multiFieldValueClassUnderlyingTypeIdMemoizedSerializedSize = -1;
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        initFields();
        c.b bVarL = c.l();
        CodedOutputStream codedOutputStreamI = CodedOutputStream.i(bVarL, 1);
        boolean z = false;
        int i2 = 0;
        while (!z) {
            try {
                int iN = dVar.n();
                switch (iN) {
                    case 0:
                        z = true;
                        break;
                    case 8:
                        this.bitField0_ |= 1;
                        this.flags_ = dVar.f();
                        break;
                    case 16:
                        if ((i2 & 32) != 32) {
                            this.supertypeId_ = new ArrayList();
                            i2 |= 32;
                        }
                        this.supertypeId_.add(Integer.valueOf(dVar.f()));
                        break;
                    case 18:
                        int iD = dVar.d(dVar.k());
                        if ((i2 & 32) != 32 && dVar.b() > 0) {
                            this.supertypeId_ = new ArrayList();
                            i2 |= 32;
                        }
                        while (dVar.b() > 0) {
                            this.supertypeId_.add(Integer.valueOf(dVar.f()));
                        }
                        dVar.c(iD);
                        break;
                    case 24:
                        this.bitField0_ |= 2;
                        this.fqName_ = dVar.f();
                        break;
                    case 32:
                        this.bitField0_ |= 4;
                        this.companionObjectName_ = dVar.f();
                        break;
                    case 42:
                        if ((i2 & 8) != 8) {
                            this.typeParameter_ = new ArrayList();
                            i2 |= 8;
                        }
                        this.typeParameter_.add((ProtoBuf$TypeParameter) dVar.g(ProtoBuf$TypeParameter.PARSER, eVar));
                        break;
                    case 50:
                        if ((i2 & 16) != 16) {
                            this.supertype_ = new ArrayList();
                            i2 |= 16;
                        }
                        this.supertype_.add((ProtoBuf$Type) dVar.g(ProtoBuf$Type.PARSER, eVar));
                        break;
                    case CrashStatKey.UNEXP_USER_REQUESTED_TIMES /* 56 */:
                        if ((i2 & 64) != 64) {
                            this.nestedClassName_ = new ArrayList();
                            i2 |= 64;
                        }
                        this.nestedClassName_.add(Integer.valueOf(dVar.f()));
                        break;
                    case 58:
                        int iD2 = dVar.d(dVar.k());
                        if ((i2 & 64) != 64 && dVar.b() > 0) {
                            this.nestedClassName_ = new ArrayList();
                            i2 |= 64;
                        }
                        while (dVar.b() > 0) {
                            this.nestedClassName_.add(Integer.valueOf(dVar.f()));
                        }
                        dVar.c(iD2);
                        break;
                    case 66:
                        if ((i2 & 512) != 512) {
                            this.constructor_ = new ArrayList();
                            i2 |= 512;
                        }
                        this.constructor_.add((ProtoBuf$Constructor) dVar.g(ProtoBuf$Constructor.PARSER, eVar));
                        break;
                    case 74:
                        if ((i2 & 1024) != 1024) {
                            this.function_ = new ArrayList();
                            i2 |= 1024;
                        }
                        this.function_.add((ProtoBuf$Function) dVar.g(ProtoBuf$Function.PARSER, eVar));
                        break;
                    case 82:
                        if ((i2 & 2048) != 2048) {
                            this.property_ = new ArrayList();
                            i2 |= 2048;
                        }
                        this.property_.add((ProtoBuf$Property) dVar.g(ProtoBuf$Property.PARSER, eVar));
                        break;
                    case EventCenter.EVENT_POWER_CONNECTED /* 90 */:
                        if ((i2 & 4096) != 4096) {
                            this.typeAlias_ = new ArrayList();
                            i2 |= 4096;
                        }
                        this.typeAlias_.add((ProtoBuf$TypeAlias) dVar.g(ProtoBuf$TypeAlias.PARSER, eVar));
                        break;
                    case 106:
                        if ((i2 & 8192) != 8192) {
                            this.enumEntry_ = new ArrayList();
                            i2 |= 8192;
                        }
                        this.enumEntry_.add((ProtoBuf$EnumEntry) dVar.g(ProtoBuf$EnumEntry.PARSER, eVar));
                        break;
                    case 128:
                        if ((i2 & 16384) != 16384) {
                            this.sealedSubclassFqName_ = new ArrayList();
                            i2 |= 16384;
                        }
                        this.sealedSubclassFqName_.add(Integer.valueOf(dVar.f()));
                        break;
                    case 130:
                        int iD3 = dVar.d(dVar.k());
                        if ((i2 & 16384) != 16384 && dVar.b() > 0) {
                            this.sealedSubclassFqName_ = new ArrayList();
                            i2 |= 16384;
                        }
                        while (dVar.b() > 0) {
                            this.sealedSubclassFqName_.add(Integer.valueOf(dVar.f()));
                        }
                        dVar.c(iD3);
                        break;
                    case 136:
                        this.bitField0_ |= 8;
                        this.inlineClassUnderlyingPropertyName_ = dVar.f();
                        break;
                    case 146:
                        ProtoBuf$Type.b builder = (this.bitField0_ & 16) == 16 ? this.inlineClassUnderlyingType_.toBuilder() : null;
                        ProtoBuf$Type protoBuf$Type = (ProtoBuf$Type) dVar.g(ProtoBuf$Type.PARSER, eVar);
                        this.inlineClassUnderlyingType_ = protoBuf$Type;
                        if (builder != 0) {
                            builder.f(protoBuf$Type);
                            this.inlineClassUnderlyingType_ = builder.e();
                        }
                        this.bitField0_ |= 16;
                        break;
                    case 152:
                        this.bitField0_ |= 32;
                        this.inlineClassUnderlyingTypeId_ = dVar.f();
                        break;
                    case 162:
                        if ((i2 & 128) != 128) {
                            this.contextReceiverType_ = new ArrayList();
                            i2 |= 128;
                        }
                        this.contextReceiverType_.add((ProtoBuf$Type) dVar.g(ProtoBuf$Type.PARSER, eVar));
                        break;
                    case 168:
                        if ((i2 & 256) != 256) {
                            this.contextReceiverTypeId_ = new ArrayList();
                            i2 |= 256;
                        }
                        this.contextReceiverTypeId_.add(Integer.valueOf(dVar.f()));
                        break;
                    case 170:
                        int iD4 = dVar.d(dVar.k());
                        if ((i2 & 256) != 256 && dVar.b() > 0) {
                            this.contextReceiverTypeId_ = new ArrayList();
                            i2 |= 256;
                        }
                        while (dVar.b() > 0) {
                            this.contextReceiverTypeId_.add(Integer.valueOf(dVar.f()));
                        }
                        dVar.c(iD4);
                        break;
                    case 176:
                        if ((i2 & 262144) != 262144) {
                            this.multiFieldValueClassUnderlyingName_ = new ArrayList();
                            i2 |= 262144;
                        }
                        this.multiFieldValueClassUnderlyingName_.add(Integer.valueOf(dVar.f()));
                        break;
                    case 178:
                        int iD5 = dVar.d(dVar.k());
                        if ((i2 & 262144) != 262144 && dVar.b() > 0) {
                            this.multiFieldValueClassUnderlyingName_ = new ArrayList();
                            i2 |= 262144;
                        }
                        while (dVar.b() > 0) {
                            this.multiFieldValueClassUnderlyingName_.add(Integer.valueOf(dVar.f()));
                        }
                        dVar.c(iD5);
                        break;
                    case 186:
                        if ((i2 & SettingKeys.CREATE_FLAG_RENDER_STRATEGY_ONLY_VALID_ONCE) != 524288) {
                            this.multiFieldValueClassUnderlyingType_ = new ArrayList();
                            i2 |= SettingKeys.CREATE_FLAG_RENDER_STRATEGY_ONLY_VALID_ONCE;
                        }
                        this.multiFieldValueClassUnderlyingType_.add((ProtoBuf$Type) dVar.g(ProtoBuf$Type.PARSER, eVar));
                        break;
                    case 192:
                        if ((i2 & 1048576) != 1048576) {
                            this.multiFieldValueClassUnderlyingTypeId_ = new ArrayList();
                            i2 |= 1048576;
                        }
                        this.multiFieldValueClassUnderlyingTypeId_.add(Integer.valueOf(dVar.f()));
                        break;
                    case 194:
                        int iD6 = dVar.d(dVar.k());
                        if ((i2 & 1048576) != 1048576 && dVar.b() > 0) {
                            this.multiFieldValueClassUnderlyingTypeId_ = new ArrayList();
                            i2 |= 1048576;
                        }
                        while (dVar.b() > 0) {
                            this.multiFieldValueClassUnderlyingTypeId_.add(Integer.valueOf(dVar.f()));
                        }
                        dVar.c(iD6);
                        break;
                    case 242:
                        ProtoBuf$TypeTable.b builder2 = (this.bitField0_ & 64) == 64 ? this.typeTable_.toBuilder() : null;
                        ProtoBuf$TypeTable protoBuf$TypeTable = (ProtoBuf$TypeTable) dVar.g(ProtoBuf$TypeTable.PARSER, eVar);
                        this.typeTable_ = protoBuf$TypeTable;
                        if (builder2 != 0) {
                            builder2.e(protoBuf$TypeTable);
                            this.typeTable_ = builder2.d();
                        }
                        this.bitField0_ |= 64;
                        break;
                    case 248:
                        if ((i2 & 4194304) != 4194304) {
                            this.versionRequirement_ = new ArrayList();
                            i2 |= 4194304;
                        }
                        this.versionRequirement_.add(Integer.valueOf(dVar.f()));
                        break;
                    case 250:
                        int iD7 = dVar.d(dVar.k());
                        if ((i2 & 4194304) != 4194304 && dVar.b() > 0) {
                            this.versionRequirement_ = new ArrayList();
                            i2 |= 4194304;
                        }
                        while (dVar.b() > 0) {
                            this.versionRequirement_.add(Integer.valueOf(dVar.f()));
                        }
                        dVar.c(iD7);
                        break;
                    case 258:
                        ProtoBuf$VersionRequirementTable.b builder3 = (this.bitField0_ & 128) == 128 ? this.versionRequirementTable_.toBuilder() : null;
                        ProtoBuf$VersionRequirementTable protoBuf$VersionRequirementTable = (ProtoBuf$VersionRequirementTable) dVar.g(ProtoBuf$VersionRequirementTable.PARSER, eVar);
                        this.versionRequirementTable_ = protoBuf$VersionRequirementTable;
                        if (builder3 != 0) {
                            builder3.e(protoBuf$VersionRequirementTable);
                            this.versionRequirementTable_ = builder3.d();
                        }
                        this.bitField0_ |= 128;
                        break;
                    case 266:
                        if ((i2 & UCExtension.EXTEND_INPUT_TYPE_DIGIT) != 16777216) {
                            this.compilerPluginData_ = new ArrayList();
                            i2 |= UCExtension.EXTEND_INPUT_TYPE_DIGIT;
                        }
                        List<ProtoBuf$CompilerPluginData> list = this.compilerPluginData_;
                        i = UCExtension.EXTEND_INPUT_TYPE_DIGIT;
                        try {
                            try {
                                list.add((ProtoBuf$CompilerPluginData) dVar.g(ProtoBuf$CompilerPluginData.PARSER, eVar));
                            } catch (Throwable th) {
                                th = th;
                                if ((i2 & 32) == 32) {
                                    this.supertypeId_ = Collections.unmodifiableList(this.supertypeId_);
                                }
                                if ((i2 & 8) == 8) {
                                    this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
                                }
                                if ((i2 & 16) == 16) {
                                    this.supertype_ = Collections.unmodifiableList(this.supertype_);
                                }
                                if ((i2 & 64) == 64) {
                                    this.nestedClassName_ = Collections.unmodifiableList(this.nestedClassName_);
                                }
                                if ((i2 & 512) == 512) {
                                    this.constructor_ = Collections.unmodifiableList(this.constructor_);
                                }
                                if ((i2 & 1024) == 1024) {
                                    this.function_ = Collections.unmodifiableList(this.function_);
                                }
                                if ((i2 & 2048) == 2048) {
                                    this.property_ = Collections.unmodifiableList(this.property_);
                                }
                                if ((i2 & 4096) == 4096) {
                                    this.typeAlias_ = Collections.unmodifiableList(this.typeAlias_);
                                }
                                if ((i2 & 8192) == 8192) {
                                    this.enumEntry_ = Collections.unmodifiableList(this.enumEntry_);
                                }
                                if ((i2 & 16384) == 16384) {
                                    this.sealedSubclassFqName_ = Collections.unmodifiableList(this.sealedSubclassFqName_);
                                }
                                if ((i2 & 128) == 128) {
                                    this.contextReceiverType_ = Collections.unmodifiableList(this.contextReceiverType_);
                                }
                                if ((i2 & 256) == 256) {
                                    this.contextReceiverTypeId_ = Collections.unmodifiableList(this.contextReceiverTypeId_);
                                }
                                if ((i2 & 262144) == 262144) {
                                    this.multiFieldValueClassUnderlyingName_ = Collections.unmodifiableList(this.multiFieldValueClassUnderlyingName_);
                                }
                                if ((i2 & SettingKeys.CREATE_FLAG_RENDER_STRATEGY_ONLY_VALID_ONCE) == 524288) {
                                    this.multiFieldValueClassUnderlyingType_ = Collections.unmodifiableList(this.multiFieldValueClassUnderlyingType_);
                                }
                                if ((i2 & 1048576) == 1048576) {
                                    this.multiFieldValueClassUnderlyingTypeId_ = Collections.unmodifiableList(this.multiFieldValueClassUnderlyingTypeId_);
                                }
                                if ((i2 & 4194304) == 4194304) {
                                    this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
                                }
                                if ((i2 & i) == 16777216) {
                                    this.compilerPluginData_ = Collections.unmodifiableList(this.compilerPluginData_);
                                }
                                try {
                                    codedOutputStreamI.h();
                                    break;
                                } catch (IOException unused) {
                                } finally {
                                    this.unknownFields = bVarL.i();
                                }
                                makeExtensionsImmutable();
                                throw th;
                            }
                        } catch (InvalidProtocolBufferException e) {
                            e = e;
                            throw e.setUnfinishedMessage(this);
                        } catch (IOException e2) {
                            e = e2;
                            throw new InvalidProtocolBufferException(e.getMessage()).setUnfinishedMessage(this);
                        }
                        break;
                    default:
                        if (!parseUnknownField(dVar, codedOutputStreamI, eVar, iN)) {
                            z = true;
                        }
                        break;
                }
            } catch (InvalidProtocolBufferException e3) {
                e = e3;
            } catch (IOException e4) {
                e = e4;
            } catch (Throwable th2) {
                th = th2;
                i = UCExtension.EXTEND_INPUT_TYPE_DIGIT;
            }
        }
        if ((i2 & 32) == 32) {
            this.supertypeId_ = Collections.unmodifiableList(this.supertypeId_);
        }
        if ((i2 & 8) == 8) {
            this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
        }
        if ((i2 & 16) == 16) {
            this.supertype_ = Collections.unmodifiableList(this.supertype_);
        }
        if ((i2 & 64) == 64) {
            this.nestedClassName_ = Collections.unmodifiableList(this.nestedClassName_);
        }
        if ((i2 & 512) == 512) {
            this.constructor_ = Collections.unmodifiableList(this.constructor_);
        }
        if ((i2 & 1024) == 1024) {
            this.function_ = Collections.unmodifiableList(this.function_);
        }
        if ((i2 & 2048) == 2048) {
            this.property_ = Collections.unmodifiableList(this.property_);
        }
        if ((i2 & 4096) == 4096) {
            this.typeAlias_ = Collections.unmodifiableList(this.typeAlias_);
        }
        if ((i2 & 8192) == 8192) {
            this.enumEntry_ = Collections.unmodifiableList(this.enumEntry_);
        }
        if ((i2 & 16384) == 16384) {
            this.sealedSubclassFqName_ = Collections.unmodifiableList(this.sealedSubclassFqName_);
        }
        if ((i2 & 128) == 128) {
            this.contextReceiverType_ = Collections.unmodifiableList(this.contextReceiverType_);
        }
        if ((i2 & 256) == 256) {
            this.contextReceiverTypeId_ = Collections.unmodifiableList(this.contextReceiverTypeId_);
        }
        if ((i2 & 262144) == 262144) {
            this.multiFieldValueClassUnderlyingName_ = Collections.unmodifiableList(this.multiFieldValueClassUnderlyingName_);
        }
        if ((i2 & SettingKeys.CREATE_FLAG_RENDER_STRATEGY_ONLY_VALID_ONCE) == 524288) {
            this.multiFieldValueClassUnderlyingType_ = Collections.unmodifiableList(this.multiFieldValueClassUnderlyingType_);
        }
        if ((i2 & 1048576) == 1048576) {
            this.multiFieldValueClassUnderlyingTypeId_ = Collections.unmodifiableList(this.multiFieldValueClassUnderlyingTypeId_);
        }
        if ((i2 & 4194304) == 4194304) {
            this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
        }
        if ((i2 & UCExtension.EXTEND_INPUT_TYPE_DIGIT) == 16777216) {
            this.compilerPluginData_ = Collections.unmodifiableList(this.compilerPluginData_);
        }
        try {
            codedOutputStreamI.h();
        } catch (IOException unused2) {
        } finally {
            this.unknownFields = bVarL.i();
        }
        makeExtensionsImmutable();
    }
}
