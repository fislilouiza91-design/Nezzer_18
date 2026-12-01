package r7;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.Map;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f15611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f15612c;

    @JvmOverloads
    public a() {
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public a(String str, String str2, int i10) {
        super(null);
        str2 = (i10 & 2) != 0 ? CodeInputView.EMPTY_TEXT : str2;
        i.g(str, "code");
        i.g(str2, "msg");
        this.f15611b = str;
        this.f15612c = str2;
    }

    @Override // r7.b
    @Nullable
    public final Map<String, Object> a() {
        return null;
    }
}
