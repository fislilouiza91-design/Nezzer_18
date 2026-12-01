package vp1;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.mtop.pojo.Placeholder;
import com.lazada.msg.ui.view.text.ActionTextView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends ClickableSpan {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final Placeholder a;

    @ColorInt
    public int b;
    public boolean c;

    public a(@NonNull Placeholder placeholder) {
        this.a = placeholder;
    }

    public final void a(@ColorInt int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "757843034")) {
            iSurgeon.surgeon$dispatch("757843034", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.b = i;
            this.c = true;
        }
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(@NonNull View view) {
        ActionTextView actionTextView;
        ActionTextView.a onActionClickListener;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1311485998")) {
            iSurgeon.surgeon$dispatch("1311485998", new Object[]{this, view});
        } else {
            if (!(view instanceof ActionTextView) || (onActionClickListener = (actionTextView = (ActionTextView) view).getOnActionClickListener()) == null) {
                return;
            }
            onActionClickListener.a(actionTextView, this.a);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(@NonNull TextPaint textPaint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1739109449")) {
            iSurgeon.surgeon$dispatch("1739109449", new Object[]{this, textPaint});
        } else if (this.c) {
            textPaint.setColor(this.b);
        } else {
            textPaint.setColor(textPaint.linkColor);
        }
    }
}
