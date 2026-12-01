package android.taobao.windvane.view;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import c1.e;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PopupWindow f555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final FrameLayout f556e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinearLayout f557f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TranslateAnimation f558g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f559h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f560i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f561j;

    public c(Context context, View view, String[] strArr, View.OnClickListener onClickListener) {
        this(context, view, null, strArr, onClickListener, null);
    }

    public final void a() {
        AtomicBoolean atomicBoolean = this.f554c;
        if (atomicBoolean.get()) {
            this.f559h = false;
            this.f555d.dismiss();
            if (this.f555d.isShowing()) {
                return;
            }
            atomicBoolean.compareAndSet(true, false);
        }
    }

    public final void b() {
        if (this.f554c.compareAndSet(false, true)) {
            try {
                this.f555d.showAtLocation(this.f553b, 81, 0, 0);
                this.f557f.startAnimation(this.f558g);
                this.f555d.update();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public c(Context context, View view, String str, String[] strArr, View.OnClickListener onClickListener, String str2) {
        this.f554c = new AtomicBoolean(false);
        this.f559h = true;
        this.f560i = 4;
        this.f552a = context;
        this.f553b = view;
        this.f561j = str2;
        FrameLayout frameLayout = new FrameLayout(context);
        this.f556e = frameLayout;
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        this.f557f = linearLayout;
        linearLayout.setOrientation(1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        this.f557f.setLayoutParams(layoutParams);
        this.f557f.setBackgroundColor(-7829368);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        if (!TextUtils.isEmpty(str)) {
            Button button = new Button(context);
            button.setText(str);
            button.setBackgroundColor(-657931);
            button.setTextColor(-7829368);
            button.setLayoutParams(layoutParams2);
            this.f557f.addView(button);
            TextView textView = new TextView(context);
            textView.setHeight(4);
            this.f557f.addView(textView);
        }
        if (strArr != null) {
            for (String str3 : strArr) {
                Button button2 = new Button(context);
                button2.setText(str3);
                button2.setTag(str3);
                button2.setBackgroundColor(-657931);
                button2.setTextColor(-16777216);
                button2.setLayoutParams(layoutParams2);
                button2.setOnClickListener(onClickListener);
                this.f557f.addView(button2);
                TextView textView2 = new TextView(context);
                textView2.setHeight(2);
                this.f557f.addView(textView2);
            }
        }
        Button button3 = new Button(context);
        String str4 = this.f561j;
        button3.setText(TextUtils.isEmpty(str4) ? e.b() ? "取消" : "Cancel" : str4);
        button3.setBackgroundColor(-657931);
        button3.setTextColor(-7829368);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = 4;
        button3.setLayoutParams(layoutParams3);
        this.f557f.addView(button3);
        this.f556e.addView(this.f557f);
        button3.setOnClickListener(onClickListener);
        this.f556e.setOnTouchListener(new b(this, button3));
        PopupWindow popupWindow = new PopupWindow(this.f552a);
        this.f555d = popupWindow;
        popupWindow.setContentView(this.f556e);
        this.f555d.setWidth(-1);
        this.f555d.setHeight(-1);
        this.f555d.setFocusable(true);
        this.f555d.setOutsideTouchable(true);
        this.f555d.setBackgroundDrawable(new ColorDrawable(2130706432));
        this.f555d.setOnDismissListener(new a(this));
        TranslateAnimation translateAnimation = new TranslateAnimation(2, 0.0f, 2, 0.0f, 1, 1.0f, 1, 0.0f);
        this.f558g = translateAnimation;
        translateAnimation.setDuration(250L);
    }
}
