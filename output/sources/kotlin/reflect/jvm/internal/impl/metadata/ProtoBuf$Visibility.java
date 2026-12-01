package kotlin.reflect.jvm.internal.impl.metadata;

import kotlin.reflect.jvm.internal.impl.protobuf.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public enum ProtoBuf$Visibility implements g.a {
    INTERNAL(0, 0),
    PRIVATE(1, 1),
    PROTECTED(2, 2),
    PUBLIC(3, 3),
    PRIVATE_TO_THIS(4, 4),
    LOCAL(5, 5);

    private static g.b<ProtoBuf$Visibility> internalValueMap = new a();
    private final int value;

    public static class a implements g.b<ProtoBuf$Visibility> {
        @Override // kotlin.reflect.jvm.internal.impl.protobuf.g.b
        public final g.a a(int i12) {
            return ProtoBuf$Visibility.valueOf(i12);
        }
    }

    ProtoBuf$Visibility(int i12, int i13) {
        this.value = i13;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.g.a
    public final int getNumber() {
        return this.value;
    }

    public static ProtoBuf$Visibility valueOf(int i12) {
        if (i12 == 0) {
            return INTERNAL;
        }
        if (i12 == 1) {
            return PRIVATE;
        }
        if (i12 == 2) {
            return PROTECTED;
        }
        if (i12 == 3) {
            return PUBLIC;
        }
        if (i12 == 4) {
            return PRIVATE_TO_THIS;
        }
        if (i12 != 5) {
            return null;
        }
        return LOCAL;
    }
}
