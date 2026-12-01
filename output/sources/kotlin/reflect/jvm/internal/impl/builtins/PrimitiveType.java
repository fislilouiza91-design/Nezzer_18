package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.Set;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.o;
import kotlin.e;
import kotlin.enums.b;
import kotlin.jvm.JvmField;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.f;
import kotlin.reflect.jvm.internal.u;
import kotlin.reflect.jvm.internal.v;
import org.jetbrains.annotations.NotNull;
import qv1.n;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType, still in use, count: 1, list:
  (r0v1 kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType) from 0x0075: FILLED_NEW_ARRAY 
  (r0v1 kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType)
  (r3v2 kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType)
  (r5v1 kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType)
  (r7v1 kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType)
  (r9v1 kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType)
  (r11v1 kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType)
  (r13v1 kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType)
 A[WRAPPED] (LINE:118) elemType: kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class PrimitiveType {
    BOOLEAN("Boolean"),
    CHAR("Char"),
    BYTE("Byte"),
    SHORT("Short"),
    INT("Int"),
    FLOAT("Float"),
    LONG("Long"),
    DOUBLE("Double");


    @NotNull
    private final e arrayTypeFqName$delegate;

    @NotNull
    private final f arrayTypeName;

    @NotNull
    private final e typeFqName$delegate;

    @NotNull
    private final f typeName;
    private static final /* synthetic */ kotlin.enums.a $ENTRIES = b.a(values());

    @NotNull
    public static final a Companion = new a();

    @JvmField
    @NotNull
    public static final Set<PrimitiveType> NUMBER_TYPES = o.A(new PrimitiveType[]{new PrimitiveType("Char"), new PrimitiveType("Byte"), new PrimitiveType("Short"), new PrimitiveType("Int"), new PrimitiveType("Float"), new PrimitiveType("Long"), new PrimitiveType("Double")});

    public static final class a {
    }

    static {
    }

    private PrimitiveType(String str) {
        super(str, i);
        this.typeName = f.i(str);
        this.arrayTypeName = f.i(str.concat("Array"));
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        int i12 = 3;
        this.typeFqName$delegate = kotlin.f.a(lazyThreadSafetyMode, new u(this, i12));
        this.arrayTypeFqName$delegate = kotlin.f.a(lazyThreadSafetyMode, new v(this, i12));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c arrayTypeFqName_delegate$lambda$1(PrimitiveType primitiveType) {
        return n.f66837l.a(primitiveType.arrayTypeName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c typeFqName_delegate$lambda$0(PrimitiveType primitiveType) {
        return n.f66837l.a(primitiveType.typeName);
    }

    public static PrimitiveType valueOf(String str) {
        return (PrimitiveType) Enum.valueOf(PrimitiveType.class, str);
    }

    public static PrimitiveType[] values() {
        return (PrimitiveType[]) $VALUES.clone();
    }

    @NotNull
    public final c getArrayTypeFqName() {
        return (c) this.arrayTypeFqName$delegate.getValue();
    }

    @NotNull
    public final f getArrayTypeName() {
        return this.arrayTypeName;
    }

    @NotNull
    public final c getTypeFqName() {
        return (c) this.typeFqName$delegate.getValue();
    }

    @NotNull
    public final f getTypeName() {
        return this.typeName;
    }
}
