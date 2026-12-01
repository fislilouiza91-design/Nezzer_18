package bn0;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.AnimationDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.aliexpress.module.cointask.service.bean.CoinTaskWrapper;
import com.aliexpress.module.cointask.service.pojo.CoinTaskBean;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class i extends Dialog implements View.OnClickListener, DialogInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f6007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f6008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f6009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f6010d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageView f6011e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f6012f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f6013g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextView f6014h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Handler f6015i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public AnimationDrawable f6016j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final WeakReference<Activity> f6017k;

    public i(Activity activity, CoinTaskWrapper coinTaskWrapper) {
        String str;
        super(activity, 2131952027);
        CoinTaskBean coinTaskBean = coinTaskWrapper.bean;
        String str2 = coinTaskWrapper.dialogMessage;
        Handler handler = new Handler(Looper.getMainLooper());
        this.f6015i = handler;
        this.f6017k = new WeakReference<>(activity);
        setContentView(2131558968);
        this.f6007a = (ImageView) findViewById(2131362825);
        this.f6008b = (TextView) findViewById(2131366812);
        this.f6009c = (TextView) findViewById(2131362186);
        this.f6010d = findViewById(2131363136);
        this.f6011e = (ImageView) findViewById(2131362826);
        this.f6012f = (TextView) findViewById(2131361903);
        this.f6013g = (TextView) findViewById(2131363452);
        TextView textView = (TextView) findViewById(2131362571);
        this.f6014h = textView;
        textView.setOnClickListener(this);
        a(this.f6008b, coinTaskBean.title);
        if (!a(this.f6009c, str2)) {
            this.f6010d.setVisibility(8);
        }
        a(this.f6013g, coinTaskBean.info);
        if (getContext().getResources() != null) {
            str = "+" + coinTaskBean.acquiredCoinNum + " " + getContext().getResources().getString(2131887603);
        } else {
            str = "";
        }
        if (!a(this.f6012f, str)) {
            this.f6011e.setVisibility(8);
        }
        a(this.f6014h, coinTaskBean.closeButton);
        handler.postDelayed(new h(this), 10L);
    }

    public static boolean a(TextView textView, String str) {
        if (textView == null) {
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            textView.setVisibility(8);
            return false;
        }
        textView.setText(str);
        return true;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        AnimationDrawable animationDrawable = this.f6016j;
        if (animationDrawable != null && animationDrawable.isRunning()) {
            this.f6016j.stop();
        }
        this.f6015i.removeCallbacksAndMessages(null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (isShowing() && view.getId() == 2131362571) {
            dismiss();
        }
    }

    @Override // android.app.Dialog
    public final void show() {
        if (isShowing()) {
            return;
        }
        WeakReference<Activity> weakReference = this.f6017k;
        if (weakReference.get() == null || weakReference.get().isFinishing()) {
            return;
        }
        super.show();
    }
}
