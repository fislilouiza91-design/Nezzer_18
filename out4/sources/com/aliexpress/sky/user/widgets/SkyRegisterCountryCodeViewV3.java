package com.aliexpress.sky.user.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.manager.c0;
import com.huawei.hms.support.feature.result.CommonConstant;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001f\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB)\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0001\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\t¢\u0006\u0004\b\u001c\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/aliexpress/sky/user/widgets/SkyRegisterCountryCodeViewV3;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", CommonConstant.KEY_COUNTRY_CODE, "Lkotlin/l;", "setCountryCode", "(Ljava/lang/String;)V", "countryName", "setCountryInfo", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/view/View$OnClickListener;", "listener", "setOnCountryClicked", "(Landroid/view/View$OnClickListener;)V", "size", "setTextSize", "(I)V", "color", "setTextColor", "SkyUser_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SkyRegisterCountryCodeViewV3 extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public TextView a;
    public ImageView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkyRegisterCountryCodeViewV3(@NonNull @NotNull Context context) {
        super(context);
        kotlin.jvm.internal.i.f(context, "context");
        a();
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1184702925")) {
            iSurgeon.surgeon$dispatch("1184702925", new Object[]{this});
            return;
        }
        LayoutInflater.from(getContext()).inflate(2131560794, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131365764);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.register_and_login_country_name)");
        this.a = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(2131364263);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.iv_icon)");
        this.b = (ImageView) viewFindViewById2;
    }

    public final void setCountryCode(@NotNull String countryCode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-99722970")) {
            iSurgeon.surgeon$dispatch("-99722970", new Object[]{this, countryCode});
            return;
        }
        kotlin.jvm.internal.i.f(countryCode, CommonConstant.KEY_COUNTRY_CODE);
        q61.f fVarE = c0.g().e();
        if (fVarE != null) {
            setCountryInfo(countryCode, fVarE.b(countryCode));
        }
    }

    public final void setCountryInfo(@NotNull String countryCode, @Nullable String countryName) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-248977521")) {
            iSurgeon.surgeon$dispatch("-248977521", new Object[]{this, countryCode, countryName});
            return;
        }
        kotlin.jvm.internal.i.f(countryCode, CommonConstant.KEY_COUNTRY_CODE);
        if (c0.g().e() != null) {
            TextView textView = this.a;
            if (textView != null) {
                textView.setText(countryName);
            } else {
                kotlin.jvm.internal.i.o("tvCountryCode");
                throw null;
            }
        }
    }

    public final void setOnCountryClicked(@NotNull View.OnClickListener listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1522269822")) {
            iSurgeon.surgeon$dispatch("1522269822", new Object[]{this, listener});
            return;
        }
        kotlin.jvm.internal.i.f(listener, "listener");
        TextView textView = this.a;
        if (textView == null) {
            kotlin.jvm.internal.i.o("tvCountryCode");
            throw null;
        }
        textView.setOnClickListener(listener);
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setOnClickListener(listener);
        } else {
            kotlin.jvm.internal.i.o("ivIcon");
            throw null;
        }
    }

    public final void setTextColor(int color) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-780313670")) {
            iSurgeon.surgeon$dispatch("-780313670", new Object[]{this, Integer.valueOf(color)});
        }
    }

    public final void setTextSize(int size) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "895145190")) {
            iSurgeon.surgeon$dispatch("895145190", new Object[]{this, Integer.valueOf(size)});
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkyRegisterCountryCodeViewV3(@NonNull @NotNull Context context, @androidx.annotation.Nullable @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkyRegisterCountryCodeViewV3(@NonNull @NotNull Context context, @androidx.annotation.Nullable @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.i.f(context, "context");
        a();
    }
}
