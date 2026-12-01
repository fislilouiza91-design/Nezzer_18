package kotlinx.coroutines.selects;

import kotlinx.coroutines.internal.c0;
import kv1.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class SelectKt {

    @NotNull
    public static final q<Object, Object, Object, Object> a = new q() { // from class: kotlinx.coroutines.selects.SelectKt$DUMMY_PROCESS_RESULT_FUNCTION$1
        @Override // kv1.q
        @Nullable
        public final Void invoke(@NotNull Object obj, @Nullable Object obj2, @Nullable Object obj3) {
            return null;
        }
    };

    @NotNull
    public static final c0 b = new c0("STATE_REG");

    @NotNull
    public static final c0 c = new c0("STATE_COMPLETED");

    @NotNull
    public static final c0 d = new c0("STATE_CANCELLED");

    @NotNull
    public static final c0 e = new c0("NO_RESULT");

    @NotNull
    public static final c0 f = new c0("PARAM_CLAUSE_0");
}
