package xa;

import android.os.Bundle;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i extends ClickableSpan {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f16890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final z8.a f16892c;

    public i(@Nullable String str, int i10, @Nullable z8.a aVar) {
        this.f16890a = str;
        this.f16891b = i10;
        this.f16892c = aVar;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2053444161")) {
            iSurgeon.surgeon$dispatch("2053444161", new Object[]{this, view});
            return;
        }
        kotlin.jvm.internal.i.f(view, "widget");
        Bundle bundle = new Bundle();
        bundle.putBoolean("bypayss_url_whitelist_interception_4_aepay", true);
        Nav.d(view.getContext()).C(bundle).z(this.f16890a);
        z8.a aVar = this.f16892c;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(@NotNull TextPaint textPaint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1253345558")) {
            iSurgeon.surgeon$dispatch("1253345558", new Object[]{this, textPaint});
            return;
        }
        kotlin.jvm.internal.i.f(textPaint, "ds");
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
        textPaint.setColor(this.f16891b);
    }
}
