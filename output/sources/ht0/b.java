package ht0;

import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.alibaba.aliexpresshd.home.manager.v;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.ui.half.f;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public PopupWindow f55286a;

    public static void a(b this$0) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2050689709")) {
            iSurgeon.surgeon$dispatch("2050689709", new Object[]{this$0});
        } else {
            i.f(this$0, "this$0");
            this$0.f55286a = null;
        }
    }

    public static void b(b this$0) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1357297004")) {
            iSurgeon.surgeon$dispatch("1357297004", new Object[]{this$0});
            return;
        }
        i.f(this$0, "this$0");
        PopupWindow popupWindow = this$0.f55286a;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
    }

    public static void c(b this$0, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1031756487")) {
            iSurgeon.surgeon$dispatch("1031756487", new Object[]{this$0, view});
            return;
        }
        i.f(this$0, "this$0");
        PopupWindow popupWindow = this$0.f55286a;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
    }

    public final void d(@NotNull View anchor, int i12, long j12, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-616873461")) {
            iSurgeon.surgeon$dispatch("-616873461", new Object[]{this, anchor, Integer.valueOf(i12), Long.valueOf(j12), str});
            return;
        }
        i.f(anchor, "anchor");
        View viewInflate = LayoutInflater.from(anchor.getContext()).inflate(2131560189, (ViewGroup) null);
        this.f55286a = new PopupWindow(viewInflate, -2, -2, true);
        View viewFindViewById = viewInflate.findViewById(2131366963);
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.rightMargin = i12;
            viewFindViewById.setLayoutParams(marginLayoutParams);
        }
        viewInflate.findViewById(2131365473).setOnClickListener(new f(this, 1));
        TextView textView = (TextView) viewInflate.findViewById(2131365041);
        if (str.length() > 20) {
            String strSubstring = str.substring(0, 20);
            i.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            textView.setText(strSubstring.concat("..."));
        } else {
            textView.setText(str);
        }
        PopupWindow popupWindow = this.f55286a;
        if (popupWindow != null) {
            popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        }
        PopupWindow popupWindow2 = this.f55286a;
        if (popupWindow2 != null) {
            popupWindow2.showAsDropDown(anchor, 0, com.aliexpress.service.utils.a.a(anchor.getContext(), 3.0f));
        }
        new Handler(Looper.getMainLooper()).postDelayed(new v(this, 2), j12);
        PopupWindow popupWindow3 = this.f55286a;
        if (popupWindow3 != null) {
            popupWindow3.setOnDismissListener(new a(this, 0));
        }
    }
}
