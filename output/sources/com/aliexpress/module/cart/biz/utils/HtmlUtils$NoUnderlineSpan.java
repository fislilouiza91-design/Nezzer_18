package com.aliexpress.module.cart.biz.utils;

import android.text.TextPaint;
import android.text.style.UnderlineSpan;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/aliexpress/module/cart/biz/utils/HtmlUtils$NoUnderlineSpan", "Landroid/text/style/UnderlineSpan;", "<init>", "()V", "Landroid/text/TextPaint;", "ds", "Lkotlin/l;", "updateDrawState", "(Landroid/text/TextPaint;)V", "module-cart_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class HtmlUtils$NoUnderlineSpan extends UnderlineSpan {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // android.text.style.UnderlineSpan, android.text.style.CharacterStyle
    public void updateDrawState(@NotNull TextPaint ds2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "806117286")) {
            iSurgeon.surgeon$dispatch("806117286", new Object[]{this, ds2});
        } else {
            i.f(ds2, "ds");
            ds2.setUnderlineText(false);
        }
    }
}
