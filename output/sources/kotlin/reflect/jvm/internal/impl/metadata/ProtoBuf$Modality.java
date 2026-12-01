package kotlin.reflect.jvm.internal.impl.metadata;

import kotlin.reflect.jvm.internal.impl.protobuf.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public enum ProtoBuf$Modality implements g.a {
    FINAL(0, 0),
    OPEN(1, 1),
    ABSTRACT(2, 2),
    SEALED(3, 3);

    private static g.b<ProtoBuf$Modality> internalValueMap = new a();
    private final int value;

    public static class a implements g.b<ProtoBuf$Modality> {
        @Override // kotlin.reflect.jvm.internal.impl.protobuf.g.b
        public final g.a a(int i12) {
            return ProtoBuf$Modality.valueOf(i12);
        }
    }

    ProtoBuf$Modality(int i12, int i13) {
        this.value = i13;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.g.a
    public final int getNumber() {
        return this.value;
    }

    public static ProtoBuf$Modality valueOf(int i12) {
        if (i12 == 0) {
            return FINAL;
        }
        if (i12 == 1) {
            return OPEN;
        }
        if (i12 == 2) {
            return ABSTRACT;
        }
        if (i12 != 3) {
            return null;
        }
        return SEALED;
    }
}
