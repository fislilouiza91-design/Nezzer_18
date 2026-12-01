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
    public final Context f1078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f1079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f1080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PopupWindow f1081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final FrameLayout f1082e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinearLayout f1083f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TranslateAnimation f1084g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1085h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f1086i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f1087j;

    public c(Context context, View view, String[] strArr, View.OnClickListener onClickListener) {
        this(context, view, null, strArr, onClickListener, null);
    }

    public final void a() {
        AtomicBoolean atomicBoolean = this.f1080c;
        if (atomicBoolean.get()) {
            this.f1085h = false;
            this.f1081d.dismiss();
            if (this.f1081d.isShowing()) {
                return;
            }
            atomicBoolean.compareAndSet(true, false);
        }
    }

    public final void b() {
        if (this.f1080c.compareAndSet(false, true)) {
            try {
                this.f1081d.showAtLocation(this.f1079b, 81, 0, 0);
                this.f1083f.startAnimation(this.f1084g);
                this.f1081d.update();
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
    }

    public c(Context context, View view, String str, String[] strArr, View.OnClickListener onClickListener, String str2) {
        this.f1080c = new AtomicBoolean(false);
        this.f1085h = true;
        this.f1086i = 4;
        this.f1078a = context;
        this.f1079b = view;
        this.f1087j = str2;
        FrameLayout frameLayout = new FrameLayout(context);
        this.f1082e = frameLayout;
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        this.f1083f = linearLayout;
        linearLayout.setOrientation(1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        this.f1083f.setLayoutParams(layoutParams);
        this.f1083f.setBackgroundColor(-7829368);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        if (!TextUtils.isEmpty(str)) {
            Button button = new Button(context);
            button.setText(str);
            button.setBackgroundColor(-657931);
            button.setTextColor(-7829368);
            button.setLayoutParams(layoutParams2);
            this.f1083f.addView(button);
            TextView textView = new TextView(context);
            textView.setHeight(4);
            this.f1083f.addView(textView);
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
                this.f1083f.addView(button2);
                TextView textView2 = new TextView(context);
                textView2.setHeight(2);
                this.f1083f.addView(textView2);
            }
        }
        Button button3 = new Button(context);
        String str4 = this.f1087j;
        button3.setText(TextUtils.isEmpty(str4) ? e.b() ? "取消" : "Cancel" : str4);
        button3.setBackgroundColor(-657931);
        button3.setTextColor(-7829368);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = 4;
        button3.setLayoutParams(layoutParams3);
        this.f1083f.addView(button3);
        this.f1082e.addView(this.f1083f);
        button3.setOnClickListener(onClickListener);
        this.f1082e.setOnTouchListener(new b(this, button3));
        PopupWindow popupWindow = new PopupWindow(this.f1078a);
        this.f1081d = popupWindow;
        popupWindow.setContentView(this.f1082e);
        this.f1081d.setWidth(-1);
        this.f1081d.setHeight(-1);
        this.f1081d.setFocusable(true);
        this.f1081d.setOutsideTouchable(true);
        this.f1081d.setBackgroundDrawable(new ColorDrawable(2130706432));
        this.f1081d.setOnDismissListener(new a(this));
        TranslateAnimation translateAnimation = new TranslateAnimation(2, 0.0f, 2, 0.0f, 1, 1.0f, 1, 0.0f);
        this.f1084g = translateAnimation;
        translateAnimation.setDuration(250L);
    }
}
