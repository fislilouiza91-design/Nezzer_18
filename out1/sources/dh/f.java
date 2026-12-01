package dh;

import android.R;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.alibaba.aliexpresshd.home.splash.y;
import com.alibaba.aliexpresshd.home.ui.MainActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final f f12924a = new f();

    public static void a(MainActivity mainActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "168928077")) {
            iSurgeon.surgeon$dispatch("168928077", new Object[]{mainActivity});
            return;
        }
        try {
            f12924a.c(mainActivity);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    public static void b(ViewGroup viewGroup, FrameLayout frameLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1457578470")) {
            iSurgeon.surgeon$dispatch("1457578470", new Object[]{viewGroup, frameLayout});
        } else {
            viewGroup.removeView(frameLayout);
        }
    }

    public final void c(MainActivity mainActivity) {
        int i10 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1691018197")) {
            iSurgeon.surgeon$dispatch("1691018197", new Object[]{this, mainActivity});
            return;
        }
        TextView textView = new TextView(mainActivity);
        textView.setText(mainActivity.getResources().getString(2131889775));
        textView.setTextSize(16.0f);
        textView.setTextColor(ContextCompat.b(mainActivity, R.color.white));
        textView.setPadding(mainActivity.getResources().getDimensionPixelSize(2131166590) * 4, mainActivity.getResources().getDimensionPixelSize(2131166590) * 2, mainActivity.getResources().getDimensionPixelSize(2131166590) * 4, mainActivity.getResources().getDimensionPixelSize(2131166590) * 2);
        textView.setGravity(17);
        textView.setBackground(ContextCompat.c.b(mainActivity, 2131231121));
        FrameLayout frameLayout = new FrameLayout(mainActivity);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        layoutParams.setMargins(mainActivity.getResources().getDimensionPixelSize(2131166590) * 4, mainActivity.getResources().getDimensionPixelSize(2131166590) * 20, mainActivity.getResources().getDimensionPixelSize(2131166590) * 4, 0);
        kotlin.l lVar = kotlin.l.a;
        frameLayout.setLayoutParams(layoutParams);
        frameLayout.addView(textView);
        ViewGroup viewGroup = (ViewGroup) mainActivity.findViewById(R.id.content);
        viewGroup.addView(frameLayout);
        frameLayout.postDelayed(new y(viewGroup, frameLayout, i10), 5000L);
    }

    public final void d(@Nullable MainActivity mainActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-137243768")) {
            iSurgeon.surgeon$dispatch("-137243768", new Object[]{this, mainActivity});
            return;
        }
        if (dh0.f.h() && dh0.f.i() && !dh0.f.d() && !ib0.a.c().a("dark_mode_guide_showed", false)) {
            ib0.a.c().u("dark_mode_guide_showed", true);
            com.aliexpress.android.aeflash.utils.b.b().postDelayed(new com.aliexpress.module.global.payment.result.a(mainActivity, 1), 1000L);
        }
    }
}
