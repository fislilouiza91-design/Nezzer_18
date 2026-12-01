package com.aliexpress.sky.user.widgets;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.util.y;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0016B\u0013\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001f\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB)\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0001\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0010J\u0015\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/aliexpress/sky/user/widgets/SkySnsGuideView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "snsName", "Lkotlin/l;", "setSnsName", "(Ljava/lang/String;)V", "setSnsNameColorful", "Lcom/aliexpress/sky/user/widgets/SkySnsGuideView$a;", "listener", "setSnsClickListener", "(Lcom/aliexpress/sky/user/widgets/SkySnsGuideView$a;)V", "a", "SkyUser_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SkySnsGuideView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public String a;

    @Nullable
    public a b;

    @Nullable
    public ImageView c;

    @Nullable
    public TextView d;

    @Nullable
    public RelativeLayout e;

    @NotNull
    public final View.OnClickListener f;

    public interface a {
        void a(@NotNull String str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkySnsGuideView(@NonNull @NotNull Context context) {
        super(context);
        kotlin.jvm.internal.i.f(context, "context");
        this.f = new com.aliexpress.android.placeorder.ui.floors.semitotal.b(this, 2);
        b();
    }

    public static void a(SkySnsGuideView skySnsGuideView, View view) {
        a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1979385755")) {
            iSurgeon.surgeon$dispatch("1979385755", new Object[]{skySnsGuideView, view});
        } else {
            if (TextUtils.isEmpty(skySnsGuideView.a) || (aVar = skySnsGuideView.b) == null) {
                return;
            }
            String str = skySnsGuideView.a;
            kotlin.jvm.internal.i.c(str);
            aVar.a(str);
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1439651984")) {
            iSurgeon.surgeon$dispatch("1439651984", new Object[]{this});
            return;
        }
        LayoutInflater.from(getContext()).inflate(2131560796, (ViewGroup) this, true);
        this.c = (ImageView) findViewById(2131364415);
        this.d = (TextView) findViewById(2131367957);
        this.e = (RelativeLayout) findViewById(2131366462);
        setOnClickListener(this.f);
    }

    public final void setSnsClickListener(@NotNull a listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-762441362")) {
            iSurgeon.surgeon$dispatch("-762441362", new Object[]{this, listener});
        } else {
            kotlin.jvm.internal.i.f(listener, "listener");
            this.b = listener;
        }
    }

    public final void setSnsName(@NotNull String snsName) {
        ImageView imageView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-105170327")) {
            iSurgeon.surgeon$dispatch("-105170327", new Object[]{this, snsName});
            return;
        }
        kotlin.jvm.internal.i.f(snsName, "snsName");
        this.a = snsName;
        TextView textView = this.d;
        if (textView != null) {
            textView.setText(y.d(snsName));
        }
        try {
            int iB = y.b(snsName);
            if (iB == -1 || (imageView = this.c) == null) {
                return;
            }
            imageView.setImageResource(iB);
        } catch (Exception e) {
            e.printStackTrace();
            dm.j.a("SkySnsGuideView_setSnsName", e);
        }
    }

    public final void setSnsNameColorful(@NotNull String snsName) {
        ImageView imageView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "121194831")) {
            iSurgeon.surgeon$dispatch("121194831", new Object[]{this, snsName});
            return;
        }
        kotlin.jvm.internal.i.f(snsName, "snsName");
        this.a = snsName;
        TextView textView = this.d;
        if (textView != null) {
            textView.setText(y.d(snsName));
        }
        TextView textView2 = this.d;
        if (textView2 != null) {
            textView2.setTextColor(y.e(snsName));
        }
        RelativeLayout relativeLayout = this.e;
        if (relativeLayout != null) {
            relativeLayout.setBackground(y.c(snsName));
        }
        try {
            int iA = y.a(snsName);
            if (iA == -1 || (imageView = this.c) == null) {
                return;
            }
            imageView.setImageResource(iA);
        } catch (Exception e) {
            e.printStackTrace();
            dm.j.a("SkySnsGuideView_setSnsNameColorful", e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkySnsGuideView(@NonNull @NotNull Context context, @androidx.annotation.Nullable @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        this.f = new com.aliexpress.android.placeorder.ui.floors.semitotal.b(this, 2);
        b();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkySnsGuideView(@NonNull @NotNull Context context, @androidx.annotation.Nullable @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.i.f(context, "context");
        this.f = new com.aliexpress.android.placeorder.ui.floors.semitotal.b(this, 2);
        b();
    }
}
