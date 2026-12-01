package tu;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.TextView;
import androidx.fragment.app.h0;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.choicebar.PointBean;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i extends Dialog {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final PointBean.PointAnimation a;

    @NotNull
    public final Handler b;

    @NotNull
    public final TextView c;

    @NotNull
    public final TextView d;

    @NotNull
    public final TextView e;

    @NotNull
    public final RemoteImageView f;

    public i(@NotNull Context context, @NotNull PointBean.PointAnimation pointAnimation) {
        super(context);
        this.a = pointAnimation;
        this.b = new Handler(Looper.getMainLooper());
        setContentView(2131560852);
        setCanceledOnTouchOutside(true);
        Window window = getWindow();
        if (window != null) {
            window.setGravity(17);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setLayout(-1, com.aliexpress.service.utils.a.i(context));
        }
        Window window3 = getWindow();
        if (window3 != null) {
            h0.c(0, window3);
        }
        Window window4 = getWindow();
        if (window4 != null) {
            window4.setWindowAnimations(2131952024);
        }
        View viewFindViewById = findViewById(2131366980);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.tv_above)");
        this.c = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(2131367986);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.tv_start)");
        this.d = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(2131367345);
        kotlin.jvm.internal.i.e(viewFindViewById3, "findViewById(R.id.tv_end)");
        this.e = (TextView) viewFindViewById3;
        RemoteImageView remoteImageViewFindViewById = findViewById(2131365834);
        kotlin.jvm.internal.i.e(remoteImageViewFindViewById, "findViewById(R.id.riv_animation_gif)");
        this.f = remoteImageViewFindViewById;
    }

    public static void a(i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-272605692")) {
            iSurgeon.surgeon$dispatch("-272605692", new Object[]{iVar});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "722655538")) {
            iSurgeon2.surgeon$dispatch("722655538", new Object[]{iVar});
            return;
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, -200.0f, 1.0f);
        translateAnimation.setDuration(300L);
        TextView textView = iVar.e;
        textView.setAnimation(translateAnimation);
        textView.getAnimation().start();
        iVar.d.animate().translationY(200.0f).setDuration(300L).setListener(new h(iVar)).start();
    }

    public static void b(i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1634305386")) {
            iSurgeon.surgeon$dispatch("1634305386", new Object[]{iVar});
            return;
        }
        try {
            iVar.dismiss();
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-93260018")) {
            iSurgeon.surgeon$dispatch("-93260018", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        PointBean.PointAnimation pointAnimation = this.a;
        String str = pointAnimation.startPrice;
        long j = (str == null || str.length() == 0) ? 2000L : OrderTotalData.PriceReminder.DEFAULT_DURATION_MS;
        Handler handler = this.b;
        handler.postDelayed(new at0.b(this, 7), j);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1185876513")) {
            iSurgeon2.surgeon$dispatch("-1185876513", new Object[]{this});
            return;
        }
        this.c.setText(pointAnimation.text);
        TextView textView = this.d;
        textView.setVisibility(8);
        TextView textView2 = this.e;
        textView2.setVisibility(8);
        String str2 = pointAnimation.animationGif;
        RemoteImageView remoteImageView = this.f;
        remoteImageView.load(str2);
        RotateAnimation rotateAnimation = new RotateAnimation(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, 360.0f, 2, 0.5f, 2, 0.5f);
        rotateAnimation.setFillAfter(true);
        rotateAnimation.setRepeatCount(-1);
        rotateAnimation.setDuration(4200L);
        rotateAnimation.setInterpolator(new LinearInterpolator());
        remoteImageView.setAnimation(rotateAnimation);
        remoteImageView.getAnimation().start();
        String str3 = pointAnimation.startPrice;
        if (str3 == null || str3.length() == 0) {
            textView2.setVisibility(0);
            textView2.setText(pointAnimation.endPrice);
        } else {
            textView.setVisibility(0);
            textView.setText(pointAnimation.startPrice);
            textView2.setText(pointAnimation.endPrice);
            handler.postDelayed(new com.aliexpress.android.abtest.v2.d(this, 7), 840L);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1138651594")) {
            iSurgeon.surgeon$dispatch("-1138651594", new Object[]{this});
            return;
        }
        super.onDetachedFromWindow();
        this.b.removeCallbacksAndMessages(null);
        try {
            Animation animation = this.f.getAnimation();
            if (animation != null) {
                animation.cancel();
            }
            this.d.clearAnimation();
            this.e.clearAnimation();
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
