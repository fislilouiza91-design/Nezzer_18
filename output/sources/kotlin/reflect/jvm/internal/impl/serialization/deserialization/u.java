package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f59407a = new a();

    public static class a implements u {
        public static /* synthetic */ void c(int i12) {
            Object[] objArr = new Object[3];
            if (i12 != 1) {
                objArr[0] = "descriptor";
            } else {
                objArr[0] = "unresolvedSuperClasses";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter$1";
            if (i12 != 2) {
                objArr[2] = "reportIncompleteHierarchy";
            } else {
                objArr[2] = "reportCannotInferVisibility";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.u
        public final void a(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d dVar, @NotNull ArrayList arrayList) {
            if (dVar != null) {
                return;
            }
            c(0);
            throw null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.u
        public final void b(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
            if (callableMemberDescriptor != null) {
                return;
            }
            c(2);
            throw null;
        }
    }

    void a(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d dVar, @NotNull ArrayList arrayList);

    void b(@NotNull CallableMemberDescriptor callableMemberDescriptor);
}
