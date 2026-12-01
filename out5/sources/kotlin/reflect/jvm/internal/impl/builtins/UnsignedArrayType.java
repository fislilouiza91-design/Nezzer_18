package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.enums.a;
import kotlin.reflect.jvm.internal.impl.name.b;
import kotlin.reflect.jvm.internal.impl.name.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public enum UnsignedArrayType {
    UBYTEARRAY(b.a.a("kotlin/UByteArray", false)),
    USHORTARRAY(b.a.a("kotlin/UShortArray", false)),
    UINTARRAY(b.a.a("kotlin/UIntArray", false)),
    ULONGARRAY(b.a.a("kotlin/ULongArray", false));

    private static final /* synthetic */ a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    private final b classId;

    @NotNull
    private final f typeName;

    UnsignedArrayType(b bVar) {
        this.classId = bVar;
        this.typeName = bVar.f();
    }

    @NotNull
    public final f getTypeName() {
        return this.typeName;
    }
}
