package bn0;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.AnimationDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aliexpress.module.cointask.service.bean.CoinTaskWrapper;
import com.aliexpress.module.cointask.service.pojo.CoinTaskBean;
import java.lang.ref.WeakReference;
import java.text.MessageFormat;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class o extends Dialog implements View.OnClickListener, DialogInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f6024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f6025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f6026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f6027d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f6028e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Button f6029f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Button f6030g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CoinTaskBean f6031h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Handler f6032i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public AnimationDrawable f6033j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final WeakReference<Activity> f6034k;

    public o(Activity activity, CoinTaskWrapper coinTaskWrapper) {
        super(activity, 2131952027);
        CoinTaskBean coinTaskBean = coinTaskWrapper.bean;
        this.f6031h = coinTaskBean;
        this.f6032i = new Handler(Looper.getMainLooper());
        this.f6034k = new WeakReference<>(activity);
        setContentView(2131558971);
        this.f6025b = (ImageView) findViewById(2131362825);
        this.f6024a = (LinearLayout) findViewById(2131366116);
        this.f6026c = (TextView) findViewById(2131366812);
        this.f6027d = (TextView) findViewById(2131366593);
        this.f6028e = (TextView) findViewById(2131362935);
        this.f6029f = (Button) findViewById(2131361916);
        this.f6030g = (Button) findViewById(2131362812);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        a(this.f6026c, coinTaskBean.title);
        a(this.f6027d, coinTaskBean.info);
        a(this.f6028e, coinTaskBean.contentCopy);
        this.f6028e.setOnClickListener(new k(this));
        Button button = this.f6029f;
        String str = coinTaskBean.actionButton;
        if (button != null) {
            if (TextUtils.isEmpty(str)) {
                button.setVisibility(8);
            } else {
                button.setText(str);
                button.setVisibility(0);
            }
        }
        Button button2 = this.f6030g;
        String str2 = coinTaskBean.closeButton;
        if (button2 != null) {
            if (TextUtils.isEmpty(str2)) {
                button2.setVisibility(8);
            } else {
                button2.setText(str2);
                button2.setVisibility(0);
            }
        }
        this.f6029f.setOnClickListener(new l(this));
        this.f6030g.setOnClickListener(new m(this));
        ArrayList<CoinTaskBean.FloorInfo> arrayList = coinTaskBean.items;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int i12 = 0; i12 < coinTaskBean.items.size(); i12++) {
                CoinTaskBean.FloorInfo floorInfo = coinTaskBean.items.get(i12);
                if (floorInfo != null && floorInfo.acquiredCoinNum >= 0) {
                    LinearLayout linearLayout = (LinearLayout) layoutInflaterFrom.inflate(2131558970, (ViewGroup) null);
                    ((TextView) linearLayout.findViewById(2131366578)).setText(floorInfo.taskDesc);
                    View viewFindViewById = linearLayout.findViewById(2131361905);
                    if (floorInfo.acquiredCoinNum > 0) {
                        ((TextView) linearLayout.findViewById(2131361904)).setText(MessageFormat.format(getContext().getString(2131887270), Long.valueOf(floorInfo.acquiredCoinNum)));
                        viewFindViewById.setVisibility(0);
                    } else {
                        viewFindViewById.setVisibility(8);
                    }
                    ArrayList<CoinTaskBean.CouponInfo> arrayList2 = floorInfo.couponInfos;
                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                        for (int i13 = 0; i13 < floorInfo.couponInfos.size(); i13++) {
                            CoinTaskBean.CouponInfo couponInfo = floorInfo.couponInfos.get(i13);
                            if (couponInfo != null) {
                                View viewInflate = layoutInflaterFrom.inflate(2131558969, (ViewGroup) null);
                                ((TextView) viewInflate.findViewById(2131368524)).setText(couponInfo.title);
                                ((TextView) viewInflate.findViewById(2131368262)).setText(couponInfo.info);
                                linearLayout.addView(viewInflate, i13 + 1);
                            }
                        }
                    }
                    this.f6024a.addView(linearLayout);
                }
            }
        }
        this.f6032i.postDelayed(new n(this), 10L);
    }

    public static void a(TextView textView, String str) {
        if (textView == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            textView.setVisibility(8);
        } else {
            textView.setText(str);
            textView.setVisibility(0);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        AnimationDrawable animationDrawable = this.f6033j;
        if (animationDrawable != null && animationDrawable.isRunning()) {
            this.f6033j.stop();
        }
        this.f6032i.removeCallbacksAndMessages(null);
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
        WeakReference<Activity> weakReference = this.f6034k;
        if (weakReference.get() == null || weakReference.get().isFinishing()) {
            return;
        }
        super.show();
    }
}
