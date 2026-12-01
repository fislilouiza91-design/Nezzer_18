package androidx.collection;

import com.alibaba.fastjson.parser.JSONToken;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kv1.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u00032\u0006\u0010\u0005\u001a\u0002H\u00022\u0006\u0010\u0006\u001a\u0002H\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"<anonymous>", CodeInputView.EMPTY_TEXT, "K", CodeInputView.EMPTY_TEXT, "V", "<anonymous parameter 0>", "<anonymous parameter 1>", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)I"}, k = 3, mv = {1, 1, JSONToken.RBRACE})
public final class LruCacheKt$lruCache$1 extends Lambda implements p {
    public static final LruCacheKt$lruCache$1 INSTANCE = new LruCacheKt$lruCache$1();

    public LruCacheKt$lruCache$1() {
        super(2);
    }

    public final int invoke(@NotNull Object obj, @NotNull Object obj2) {
        kotlin.jvm.internal.i.g(obj, "<anonymous parameter 0>");
        kotlin.jvm.internal.i.g(obj2, "<anonymous parameter 1>");
        return 1;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m10invoke(Object obj, Object obj2) {
        return Integer.valueOf(invoke(obj, obj2));
    }
}
