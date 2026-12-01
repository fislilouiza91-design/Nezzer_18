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
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.util.o;
import com.aliexpress.module.product.service.pojo.AcquireCoinResult;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.l;
import java.text.MessageFormat;
import java.util.Map;
import ke.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e extends Dialog {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final FragmentActivity a;
    public final TextView b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final TextView h;
    public final TextView i;
    public final Handler j;
    public final int k;
    public final TextView l;

    public class a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ AcquireCoinResult a;

        public a(AcquireCoinResult acquireCoinResult) {
            this.a = acquireCoinResult;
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
                Nav.d(eVar.a).z(this.a.coinUrl);
            } catch (Exception e) {
                l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
            }
        }
    }

    public e(FragmentActivity fragmentActivity) {
        super(fragmentActivity, 2131953185);
        this.b = null;
        this.a = fragmentActivity;
        this.k = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "366701562")) {
            iSurgeon.surgeon$dispatch("366701562", new Object[]{this});
        } else {
            View viewInflate = LayoutInflater.from(getContext()).inflate(2131558543, (ViewGroup) null);
            this.c = (ImageView) viewInflate.findViewById(2131367924);
            this.b = (TextView) viewInflate.findViewById(2131366812);
            this.d = (TextView) viewInflate.findViewById(2131366992);
            this.e = (TextView) viewInflate.findViewById(2131367190);
            this.l = (TextView) viewInflate.findViewById(2131367191);
            this.f = (TextView) viewInflate.findViewById(2131367188);
            this.g = (TextView) viewInflate.findViewById(2131367193);
            this.h = (TextView) viewInflate.findViewById(2131362573);
            this.i = (TextView) viewInflate.findViewById(2131362571);
            this.h.setText(fragmentActivity.getString(2131887265).toUpperCase());
            this.d.setText(fragmentActivity.getString(2131887266));
            this.b.setText(fragmentActivity.getString(2131887267));
            this.f.setText(fragmentActivity.getString(2131887263));
            this.i.setText(fragmentActivity.getString(2131889876).toUpperCase());
            this.j = new Handler();
            setContentView(viewInflate);
            this.i.setOnClickListener(new yd0.a(this));
            this.h.setOnClickListener(new b(this));
        }
        i.u("AE_c_crossdomain_supporter_ShopcartCoinDialog", (Map) null);
    }

    public final void a(AcquireCoinResult acquireCoinResult) {
        TextView textView;
        Handler handler = this.j;
        TextView textView2 = this.e;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "812835319")) {
            iSurgeon.surgeon$dispatch("812835319", new Object[]{this, acquireCoinResult});
            return;
        }
        if (acquireCoinResult != null && acquireCoinResult.acquireCoinSuccess && acquireCoinResult.showCoinFlag) {
            this.g.setText(String.valueOf(acquireCoinResult.acquiredCoinNum));
            int i = this.k;
            FragmentActivity fragmentActivity = this.a;
            if (i == 1) {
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
                if (str != null && (textView = this.l) != null) {
                    textView.setText(str);
                }
                String str2 = acquireCoinResult.successfulTips;
                if (str2 != null) {
                    this.d.setText(str2);
                }
            } else {
                textView2.setText(Html.fromHtml(MessageFormat.format(fragmentActivity.getString(2131887264), Integer.valueOf(acquireCoinResult.remainCoinChanceCount))));
            }
            this.f.setOnClickListener(new a(acquireCoinResult));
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
