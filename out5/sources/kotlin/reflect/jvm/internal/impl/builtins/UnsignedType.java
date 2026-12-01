package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.enums.a;
import kotlin.reflect.jvm.internal.impl.name.b;
import kotlin.reflect.jvm.internal.impl.name.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public enum UnsignedType {
    UBYTE(b.a.a("kotlin/UByte", false)),
    USHORT(b.a.a("kotlin/UShort", false)),
    UINT(b.a.a("kotlin/UInt", false)),
    ULONG(b.a.a("kotlin/ULong", false));

    private static final /* synthetic */ a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    private final b arrayClassId;

    @NotNull
    private final b classId;

    @NotNull
    private final f typeName;

    UnsignedType(b bVar) {
        this.classId = bVar;
        f fVarF = bVar.f();
        this.typeName = fVarF;
        this.arrayClassId = new b(bVar.a, f.i(fVarF.b() + "Array"));
    }

    @NotNull
    public final b getArrayClassId() {
        return this.arrayClassId;
    }

    @NotNull
    public final b getClassId() {
        return this.classId;
    }

    @NotNull
    public final f getTypeName() {
        return this.typeName;
    }
}
