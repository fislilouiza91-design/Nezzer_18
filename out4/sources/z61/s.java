package z61;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.AlgBaseActivity;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.sky.user.manager.c0;
import com.aliexpress.sky.user.ui.passkey.SkyPasskeySettingActivity;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class s extends ClickableSpan {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyPasskeySettingActivity a;

    public s(SkyPasskeySettingActivity skyPasskeySettingActivity) {
        this.a = skyPasskeySettingActivity;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1454383449")) {
            iSurgeon.surgeon$dispatch("-1454383449", new Object[]{this, view});
            return;
        }
        kotlin.jvm.internal.i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
        q61.h hVarH = c0.g().h();
        AlgBaseActivity algBaseActivity = this.a;
        if (hVarH != null) {
            hVarH.k(algBaseActivity, "https://www.aliexpress.com/ssr/300001014/tBCZcice4x?disableNav=YES&pha_manifest=ssr&_immersiveMode=true&businessCode=guide");
        } else {
            Nav.d(algBaseActivity).z("https://www.aliexpress.com/ssr/300001014/tBCZcice4x?disableNav=YES&pha_manifest=ssr&_immersiveMode=true&businessCode=guide");
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(@NotNull TextPaint textPaint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-485256592")) {
            iSurgeon.surgeon$dispatch("-485256592", new Object[]{this, textPaint});
            return;
        }
        kotlin.jvm.internal.i.f(textPaint, "ds");
        textPaint.setColor(this.a.getResources().getColor(2131101000));
        textPaint.setUnderlineText(true);
    }
}
