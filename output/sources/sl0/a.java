package sl0;

import android.content.Context;
import android.os.Handler;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@SourceDebugExtension({"SMAP\nCODPopupBubbleManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CODPopupBubbleManager.kt\ncom/aliexpress/module/cart/cod/CODPopupBubbleManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,149:1\n1#2:150\n*E\n"})
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f68346a = new a();

    static {
        new Handler();
    }

    public final void a(@Nullable Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2099831264")) {
            iSurgeon.surgeon$dispatch("-2099831264", new Object[]{this, context});
        } else {
            if (context == null) {
                return;
            }
            context.getSharedPreferences("cart_cod", 0).edit().putBoolean("has_chosen", true).apply();
        }
    }
}
