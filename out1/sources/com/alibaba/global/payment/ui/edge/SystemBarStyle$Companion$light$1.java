package com.alibaba.global.payment.ui.edge;

import android.content.res.Resources;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", CodeInputView.EMPTY_TEXT, "it", "Landroid/content/res/Resources;", "invoke", "(Landroid/content/res/Resources;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 48)
public final class SystemBarStyle$Companion$light$1 extends Lambda implements l<Resources, Boolean> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final SystemBarStyle$Companion$light$1 INSTANCE = new SystemBarStyle$Companion$light$1();

    public SystemBarStyle$Companion$light$1() {
        super(1);
    }

    @NotNull
    public final Boolean invoke(@NotNull Resources resources) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "139669905")) {
            return (Boolean) iSurgeon.surgeon$dispatch("139669905", new Object[]{this, resources});
        }
        i.f(resources, "it");
        return Boolean.FALSE;
    }
}
