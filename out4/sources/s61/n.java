package s61;

import android.annotation.SuppressLint;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.fragments.SkySnsEmailExistLoginFragmentV2;
import com.aliexpress.sky.user.util.e0;
import java.text.MessageFormat;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n extends e0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkySnsEmailExistLoginFragmentV2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(SkySnsEmailExistLoginFragmentV2 skySnsEmailExistLoginFragmentV2) {
        super(60000L, 1000L);
        this.c = skySnsEmailExistLoginFragmentV2;
    }

    @Override // com.aliexpress.sky.user.util.e0, android.os.CountDownTimer
    public final void onFinish() {
        TextView textView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-956409009")) {
            iSurgeon.surgeon$dispatch("-956409009", new Object[]{this});
            return;
        }
        super.onFinish();
        SkySnsEmailExistLoginFragmentV2 skySnsEmailExistLoginFragmentV2 = this.c;
        if (skySnsEmailExistLoginFragmentV2.getActivity() == null || (textView = skySnsEmailExistLoginFragmentV2.o) == null) {
            return;
        }
        textView.setClickable(true);
        skySnsEmailExistLoginFragmentV2.o.setTextColor(skySnsEmailExistLoginFragmentV2.getResources().getColor(2131101009));
        skySnsEmailExistLoginFragmentV2.o.setText(skySnsEmailExistLoginFragmentV2.getString(2131891050));
    }

    @Override // com.aliexpress.sky.user.util.e0, android.os.CountDownTimer
    @SuppressLint({"SetTextI18n"})
    public final void onTick(long j) {
        TextView textView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-331174369")) {
            iSurgeon.surgeon$dispatch("-331174369", new Object[]{this, Long.valueOf(j)});
            return;
        }
        super.onTick(j);
        if (60000 == j) {
            j -= 1000;
        }
        if (j > 0) {
            SkySnsEmailExistLoginFragmentV2 skySnsEmailExistLoginFragmentV2 = this.c;
            if (skySnsEmailExistLoginFragmentV2.getActivity() == null || (textView = skySnsEmailExistLoginFragmentV2.o) == null) {
                return;
            }
            textView.setClickable(false);
            skySnsEmailExistLoginFragmentV2.o.setTextColor(skySnsEmailExistLoginFragmentV2.getResources().getColor(2131101016));
            skySnsEmailExistLoginFragmentV2.o.setText(MessageFormat.format(skySnsEmailExistLoginFragmentV2.getString(2131889368), Long.valueOf(j / 1000)));
        }
    }
}
