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
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.manager.c0;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001f\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB)\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0001\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/aliexpress/sky/user/widgets/SkyRegisterCountryCodeView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", CommonConstant.KEY_COUNTRY_CODE, "Lkotlin/l;", "setCountryCode", "(Ljava/lang/String;)V", "countryName", "setCountryInfo", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/view/View$OnClickListener;", "listener", "setOnCountryClicked", "(Landroid/view/View$OnClickListener;)V", "SkyUser_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SkyRegisterCountryCodeView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public ViewGroup a;
    public ImageView b;
    public TextView c;
    public TextView d;

    @NotNull
    public final a e;

    public static final class a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@Nullable View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-437488115")) {
                iSurgeon.surgeon$dispatch("-437488115", new Object[]{this, view});
            } else {
                SkyRegisterCountryCodeView.access$showHintDialog(SkyRegisterCountryCodeView.this);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkyRegisterCountryCodeView(@NonNull @NotNull Context context) {
        super(context);
        kotlin.jvm.internal.i.f(context, "context");
        this.e = new a();
        a();
    }

    public static final void access$showHintDialog(SkyRegisterCountryCodeView skyRegisterCountryCodeView) {
        skyRegisterCountryCodeView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1309940466")) {
            iSurgeon.surgeon$dispatch("-1309940466", new Object[]{skyRegisterCountryCodeView});
            return;
        }
        FragmentActivity context = skyRegisterCountryCodeView.getContext();
        FragmentActivity fragmentActivity = context instanceof FragmentActivity ? context : null;
        if (fragmentActivity != null) {
            new ChooseLocationDialogFragment().show(fragmentActivity.getSupportFragmentManager(), ChooseLocationDialogFragment.b.a());
        }
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-607018678")) {
            iSurgeon.surgeon$dispatch("-607018678", new Object[]{this});
            return;
        }
        LayoutInflater.from(getContext()).inflate(2131560792, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131366038);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.rl_register_country_code)");
        this.a = (ViewGroup) viewFindViewById;
        View viewFindViewById2 = findViewById(2131364358);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.iv_register_country_code)");
        this.b = (ImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(2131367820);
        kotlin.jvm.internal.i.e(viewFindViewById3, "findViewById(R.id.tv_register_country_name)");
        this.c = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(2131367460);
        kotlin.jvm.internal.i.e(viewFindViewById4, "findViewById(R.id.tv_hint)");
        TextView textView = (TextView) viewFindViewById4;
        this.d = textView;
        textView.setPaintFlags(textView.getPaintFlags() | 8);
        TextView textView2 = this.d;
        if (textView2 != null) {
            textView2.setOnClickListener(this.e);
        } else {
            kotlin.jvm.internal.i.o("tvHint");
            throw null;
        }
    }

    public final void setCountryCode(@NotNull String countryCode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1201728291")) {
            iSurgeon.surgeon$dispatch("1201728291", new Object[]{this, countryCode});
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
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2130979764")) {
            iSurgeon.surgeon$dispatch("-2130979764", new Object[]{this, countryCode, countryName});
            return;
        }
        kotlin.jvm.internal.i.f(countryCode, CommonConstant.KEY_COUNTRY_CODE);
        kotlin.jvm.internal.i.f(countryName, "countryName");
        q61.f fVarE = c0.g().e();
        if (fVarE != null) {
            ImageView imageView = this.b;
            if (imageView == null) {
                kotlin.jvm.internal.i.o("ivCountryCode");
                throw null;
            }
            imageView.setImageResource(fVarE.c(countryCode));
            TextView textView = this.c;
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
        if (InstrumentAPI.support(iSurgeon, "-1180678981")) {
            iSurgeon.surgeon$dispatch("-1180678981", new Object[]{this, listener});
            return;
        }
        kotlin.jvm.internal.i.f(listener, "listener");
        ViewGroup viewGroup = this.a;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(listener);
        } else {
            kotlin.jvm.internal.i.o(ProtocolConst.KEY_CONTAINER);
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkyRegisterCountryCodeView(@NonNull @NotNull Context context, @androidx.annotation.Nullable @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        this.e = new a();
        a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkyRegisterCountryCodeView(@NonNull @NotNull Context context, @androidx.annotation.Nullable @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.i.f(context, "context");
        this.e = new a();
        a();
    }
}
