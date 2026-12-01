package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.y;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv1.h0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nJvmBuiltIns.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmBuiltIns.kt\norg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 coreLib.kt\norg/jetbrains/kotlin/utils/CoreLibKt\n*L\n1#1,103:1\n1#2:104\n19#3:105\n*S KotlinDebug\n*F\n+ 1 JvmBuiltIns.kt\norg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns\n*L\n80#1:105\n*E\n"})
public final class JvmBuiltIns extends qv1.l {
    public static final /* synthetic */ kotlin.reflect.l<Object>[] h = {kotlin.jvm.internal.l.a.property1(new PropertyReference1Impl(JvmBuiltIns.class, "customizer", "getCustomizer()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer;", 0))};

    @Nullable
    public i f;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.i g;

    public enum Kind {
        FROM_DEPENDENCIES,
        FROM_CLASS_LOADER,
        FALLBACK;

        private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());
    }

    public static final class a {

        @NotNull
        public final h0 a;

        public a(@NotNull h0 h0Var) {
            this.a = h0Var;
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Kind.values().length];
            try {
                iArr[Kind.FROM_DEPENDENCIES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Kind.FROM_CLASS_LOADER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Kind.FALLBACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JvmBuiltIns(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull Kind kind) {
        super(lockBasedStorageManager);
        kotlin.jvm.internal.i.f(kind, "kind");
        this.g = new LockBasedStorageManager.h(lockBasedStorageManager, new h(this, lockBasedStorageManager));
        int i = b.a[kind.ordinal()];
        if (i != 1) {
            if (i == 2) {
                c(false);
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                c(true);
            }
        }
    }

    @NotNull
    public final JvmBuiltInsCustomizer K() {
        return (JvmBuiltInsCustomizer) kotlin.reflect.jvm.internal.impl.storage.m.a(this.g, h[0]);
    }

    @Override // qv1.l
    @NotNull
    public final sv1.a d() {
        return K();
    }

    @Override // qv1.l
    public final Iterable m() {
        Iterable<sv1.b> iterableM = super.m();
        LockBasedStorageManager lockBasedStorageManager = this.d;
        h0 h0VarL = l();
        kotlin.jvm.internal.i.e(h0VarL, "getBuiltInsModule(...)");
        return y.U(iterableM, new g(lockBasedStorageManager, h0VarL));
    }

    @Override // qv1.l
    @NotNull
    public final sv1.c p() {
        return K();
    }
}
