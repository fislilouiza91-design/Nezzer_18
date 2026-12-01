package com.aliexpress.sky.user.widgets;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.manager.c0;
import com.huawei.hms.support.feature.result.CommonConstant;
import java.text.MessageFormat;
import kotlin.Metadata;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001f\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB)\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0001\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/aliexpress/sky/user/widgets/SkyRegisterCountryCodeViewV2;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", CommonConstant.KEY_COUNTRY_CODE, "Lkotlin/l;", "setCountryCode", "(Ljava/lang/String;)V", "countryName", "setCountryInfo", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/view/View$OnClickListener;", "listener", "setOnCountryClicked", "(Landroid/view/View$OnClickListener;)V", "SkyUser_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SkyRegisterCountryCodeViewV2 extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public TextView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkyRegisterCountryCodeViewV2(@NonNull @NotNull Context context) {
        super(context);
        kotlin.jvm.internal.i.f(context, "context");
        a();
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1381216430")) {
            iSurgeon.surgeon$dispatch("1381216430", new Object[]{this});
            return;
        }
        LayoutInflater.from(getContext()).inflate(2131560793, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131367820);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.tv_register_country_name)");
        this.a = (TextView) viewFindViewById;
    }

    public final void setCountryCode(@NotNull String countryCode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1732526969")) {
            iSurgeon.surgeon$dispatch("-1732526969", new Object[]{this, countryCode});
            return;
        }
        kotlin.jvm.internal.i.f(countryCode, CommonConstant.KEY_COUNTRY_CODE);
        q61.f fVarE = c0.g().e();
        if (fVarE != null) {
            String strB = fVarE.b(countryCode);
            kotlin.jvm.internal.i.e(strB, "proxy.getCountryName(countryCode)");
            setCountryInfo(countryCode, strB);
        }
    }

    public final void setCountryInfo(@NotNull String countryCode, @NotNull String countryName) {
        int length;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-269314896")) {
            iSurgeon.surgeon$dispatch("-269314896", new Object[]{this, countryCode, countryName});
            return;
        }
        kotlin.jvm.internal.i.f(countryCode, CommonConstant.KEY_COUNTRY_CODE);
        kotlin.jvm.internal.i.f(countryName, "countryName");
        if (c0.g().e() != null) {
            try {
                String str = MessageFormat.format(getResources().getString(2131891040), countryName);
                kotlin.jvm.internal.i.e(str, "text");
                int iC = w.C(str, countryName, 0, false, 6);
                if (iC >= 0 && (length = countryName.length() + iC) < str.length()) {
                    SpannableString spannableString = new SpannableString(str);
                    spannableString.setSpan(new StyleSpan(1), iC, length, 17);
                    TextView textView = this.a;
                    if (textView != null) {
                        textView.setText(spannableString);
                        return;
                    } else {
                        kotlin.jvm.internal.i.o("tvCountryCode");
                        throw null;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                dm.j.a("SkyRegisterCountryCodeViewV2_setCountryInfo", e);
            }
            String str2 = getResources().getString(2131891039) + " " + countryName;
            kotlin.jvm.internal.i.e(str2, "StringBuilder().append(r…d(countryName).toString()");
            SpannableString spannableString2 = new SpannableString(str2);
            int length2 = str2.length() - countryName.length();
            if (length2 >= 0) {
                spannableString2.setSpan(new StyleSpan(1), length2, str2.length(), 17);
            }
            TextView textView2 = this.a;
            if (textView2 != null) {
                textView2.setText(spannableString2);
            } else {
                kotlin.jvm.internal.i.o("tvCountryCode");
                throw null;
            }
        }
    }

    public final void setOnCountryClicked(@NotNull View.OnClickListener listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1421357855")) {
            iSurgeon.surgeon$dispatch("1421357855", new Object[]{this, listener});
            return;
        }
        kotlin.jvm.internal.i.f(listener, "listener");
        TextView textView = this.a;
        if (textView != null) {
            textView.setOnClickListener(listener);
        } else {
            kotlin.jvm.internal.i.o("tvCountryCode");
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkyRegisterCountryCodeViewV2(@NonNull @NotNull Context context, @Nullable @org.jetbrains.annotations.Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkyRegisterCountryCodeViewV2(@NonNull @NotNull Context context, @Nullable @org.jetbrains.annotations.Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.i.f(context, "context");
        a();
    }
}
