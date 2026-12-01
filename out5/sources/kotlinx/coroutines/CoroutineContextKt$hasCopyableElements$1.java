package kotlinx.coroutines;

import com.taobao.tao.messagekit.base.network.MtopConnection;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", MtopConnection.KEY_RESULT, "Lkotlin/coroutines/h$a;", "it", "invoke", "(ZLkotlin/coroutines/h$a;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class CoroutineContextKt$hasCopyableElements$1 extends Lambda implements kv1.p<Boolean, kotlin.coroutines.h.a, Boolean> {
    public static final CoroutineContextKt$hasCopyableElements$1 INSTANCE = new CoroutineContextKt$hasCopyableElements$1();

    public CoroutineContextKt$hasCopyableElements$1() {
        super(2);
    }

    @NotNull
    public final Boolean invoke(boolean z, @NotNull kotlin.coroutines.h.a aVar) {
        return Boolean.valueOf(z || (aVar instanceof x));
    }

    @Override // kv1.p
    public /* bridge */ /* synthetic */ Boolean invoke(Boolean bool, kotlin.coroutines.h.a aVar) {
        return invoke(bool.booleanValue(), aVar);
    }
}
