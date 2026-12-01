package yd0;

import android.app.Dialog;
import android.os.Handler;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.util.o;
import com.aliexpress.module.feedback.service.R;
import com.aliexpress.module.product.service.pojo.AcquireCoinResult;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.l;
import java.text.MessageFormat;
import ke.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e extends Dialog {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FragmentActivity f74163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f74164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f74165c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f74166d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f74167e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f74168f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f74169g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextView f74170h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f74171i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Handler f74172j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f74173k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TextView f74174l;

    public class a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AcquireCoinResult f74175a;

        public a(AcquireCoinResult acquireCoinResult) {
            this.f74175a = acquireCoinResult;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2029166063")) {
                iSurgeon.surgeon$dispatch("2029166063", new Object[]{this, view});
                return;
            }
            e eVar = e.this;
            eVar.dismiss();
            try {
                Nav.d(eVar.f74163a).z(this.f74175a.coinUrl);
            } catch (Exception e12) {
                l.d("", e12, new Object[0]);
            }
        }
    }

    public e(FragmentActivity fragmentActivity) {
        super(fragmentActivity, 2131953185);
        this.f74164b = null;
        this.f74163a = fragmentActivity;
        this.f74173k = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "366701562")) {
            iSurgeon.surgeon$dispatch("366701562", new Object[]{this});
        } else {
            View viewInflate = LayoutInflater.from(getContext()).inflate(2131558543, (ViewGroup) null);
            this.f74165c = (ImageView) viewInflate.findViewById(2131367924);
            this.f74164b = (TextView) viewInflate.findViewById(2131366812);
            this.f74166d = (TextView) viewInflate.findViewById(2131366992);
            this.f74167e = (TextView) viewInflate.findViewById(2131367190);
            this.f74174l = (TextView) viewInflate.findViewById(2131367191);
            this.f74168f = (TextView) viewInflate.findViewById(2131367188);
            this.f74169g = (TextView) viewInflate.findViewById(2131367193);
            this.f74170h = (TextView) viewInflate.findViewById(2131362573);
            this.f74171i = (TextView) viewInflate.findViewById(2131362571);
            this.f74170h.setText(fragmentActivity.getString(2131887265).toUpperCase());
            this.f74166d.setText(fragmentActivity.getString(2131887266));
            this.f74164b.setText(fragmentActivity.getString(2131887267));
            this.f74168f.setText(fragmentActivity.getString(2131887263));
            this.f74171i.setText(fragmentActivity.getString(R.string.f30454ok).toUpperCase());
            this.f74172j = new Handler();
            setContentView(viewInflate);
            this.f74171i.setOnClickListener(new yd0.a(this));
            this.f74170h.setOnClickListener(new b(this));
        }
        i.u("AE_c_crossdomain_supporter_ShopcartCoinDialog", null);
    }

    public final void a(AcquireCoinResult acquireCoinResult) {
        TextView textView;
        Handler handler = this.f74172j;
        TextView textView2 = this.f74167e;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "812835319")) {
            iSurgeon.surgeon$dispatch("812835319", new Object[]{this, acquireCoinResult});
            return;
        }
        if (acquireCoinResult != null && acquireCoinResult.acquireCoinSuccess && acquireCoinResult.showCoinFlag) {
            this.f74169g.setText(String.valueOf(acquireCoinResult.acquiredCoinNum));
            int i12 = this.f74173k;
            FragmentActivity fragmentActivity = this.f74163a;
            if (i12 == 1) {
                String strReplace = acquireCoinResult.remainTips;
                if (strReplace != null) {
                    try {
                        strReplace = strReplace.replace("<remainChance>", String.format("<b>%d</b>", Integer.valueOf(acquireCoinResult.remainCoinChanceCount)));
                    } catch (Exception unused) {
                    }
                    textView2.setText(Html.fromHtml(strReplace));
                } else {
                    textView2.setText(Html.fromHtml(MessageFormat.format(fragmentActivity.getString(2131886456), Integer.valueOf(acquireCoinResult.remainCoinChanceCount))));
                }
                String str = acquireCoinResult.psTips;
                if (str != null && (textView = this.f74174l) != null) {
                    textView.setText(str);
                }
                String str2 = acquireCoinResult.successfulTips;
                if (str2 != null) {
                    this.f74166d.setText(str2);
                }
            } else {
                textView2.setText(Html.fromHtml(MessageFormat.format(fragmentActivity.getString(2131887264), Integer.valueOf(acquireCoinResult.remainCoinChanceCount))));
            }
            this.f74168f.setOnClickListener(new a(acquireCoinResult));
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1148046473")) {
                iSurgeon2.surgeon$dispatch("-1148046473", new Object[]{this});
            } else {
                handler.postDelayed(new c(this), 60L);
                handler.postDelayed(new d(), 200L);
            }
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "464487665")) {
            iSurgeon.surgeon$dispatch("464487665", new Object[]{this});
        } else {
            super.dismiss();
            o.a().d();
        }
    }
}
