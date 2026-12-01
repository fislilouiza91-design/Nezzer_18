package com.aliexpress.sky.user.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001f\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB)\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0001\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u000eJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eJ\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/aliexpress/sky/user/widgets/SkyPasswordCheckTipText;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/l;", "updateDefault", "()V", "onCheckedFailed", "onCheckedSuccess", "", "string", "setCheckTip", "(Ljava/lang/String;)V", "SkyUser_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SkyPasswordCheckTipText extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ImageView a;

    @NotNull
    public final TextView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkyPasswordCheckTipText(@NonNull @NotNull Context context) {
        super(context);
        kotlin.jvm.internal.i.f(context, "context");
        LayoutInflater.from(getContext()).inflate(2131560801, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131365302);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.password_check_icon)");
        this.a = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(2131365303);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.password_check_text)");
        this.b = (TextView) viewFindViewById2;
        a();
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1155928923")) {
            iSurgeon.surgeon$dispatch("1155928923", new Object[]{this});
        } else {
            this.a.setImageDrawable(getContext().getResources().getDrawable(2131232258));
            this.b.setTextColor(getContext().getResources().getColor(2131101017));
        }
    }

    public final void onCheckedFailed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-352359305")) {
            iSurgeon.surgeon$dispatch("-352359305", new Object[]{this});
        } else {
            this.a.setImageDrawable(getContext().getResources().getDrawable(2131232509));
            this.b.setTextColor(getContext().getResources().getColor(2131101037));
        }
    }

    public final void onCheckedSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "664263187")) {
            iSurgeon.surgeon$dispatch("664263187", new Object[]{this});
        } else {
            this.a.setImageDrawable(getContext().getResources().getDrawable(2131232220));
            this.b.setTextColor(getContext().getResources().getColor(2131101027));
        }
    }

    public final void setCheckTip(@NotNull String string) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1449936335")) {
            iSurgeon.surgeon$dispatch("-1449936335", new Object[]{this, string});
        } else {
            kotlin.jvm.internal.i.f(string, "string");
            this.b.setText(string);
        }
    }

    public final void updateDefault() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1465819324")) {
            iSurgeon.surgeon$dispatch("-1465819324", new Object[]{this});
        } else {
            this.a.setImageDrawable(getContext().getResources().getDrawable(2131232258));
            this.b.setTextColor(getContext().getResources().getColor(2131101000));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkyPasswordCheckTipText(@NonNull @NotNull Context context, @Nullable @org.jetbrains.annotations.Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        LayoutInflater.from(getContext()).inflate(2131560801, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131365302);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.password_check_icon)");
        this.a = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(2131365303);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.password_check_text)");
        this.b = (TextView) viewFindViewById2;
        a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkyPasswordCheckTipText(@NonNull @NotNull Context context, @Nullable @org.jetbrains.annotations.Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.i.f(context, "context");
        LayoutInflater.from(getContext()).inflate(2131560801, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131365302);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.password_check_icon)");
        this.a = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(2131365303);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.password_check_text)");
        this.b = (TextView) viewFindViewById2;
        a();
    }
}
