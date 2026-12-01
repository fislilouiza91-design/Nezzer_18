package kotlin.reflect.jvm.internal.impl.metadata;

import kotlin.reflect.jvm.internal.impl.protobuf.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public enum ProtoBuf$MemberKind implements g.a {
    DECLARATION(0, 0),
    FAKE_OVERRIDE(1, 1),
    DELEGATION(2, 2),
    SYNTHESIZED(3, 3);

    private static g.b<ProtoBuf$MemberKind> internalValueMap = new a();
    private final int value;

    public static class a implements g.b<ProtoBuf$MemberKind> {
        @Override // kotlin.reflect.jvm.internal.impl.protobuf.g.b
        public final g.a a(int i12) {
            return ProtoBuf$MemberKind.valueOf(i12);
        }
    }

    ProtoBuf$MemberKind(int i12, int i13) {
        this.value = i13;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.g.a
    public final int getNumber() {
        return this.value;
    }

    public static ProtoBuf$MemberKind valueOf(int i12) {
        if (i12 == 0) {
            return DECLARATION;
        }
        if (i12 == 1) {
            return FAKE_OVERRIDE;
        }
        if (i12 == 2) {
            return DELEGATION;
        }
        if (i12 != 3) {
            return null;
        }
        return SYNTHESIZED;
    }
}
