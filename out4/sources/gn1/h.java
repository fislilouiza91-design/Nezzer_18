package gn1;

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.view.viewwraper.MessageUrlImageView;
import com.taobao.message.uicommon.model.MsgViewDelegate;
import zm1.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class h<ContentViewType> extends RecyclerView.ViewHolder implements k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final MsgViewDelegate a;
    public final MessageUrlImageView b;
    public final TextView c;
    public TextView d;
    public ViewStub e;
    public ProgressBar f;
    public View g;
    public View h;
    public final ViewGroup i;
    public TextView j;
    public final TextView k;
    public final View l;
    public final View m;
    public final View n;
    public final RelativeLayout o;
    public final ImageView p;
    public final ImageView q;
    public View r;
    public final ViewGroup s;
    public androidx.collection.i<View> t;

    public h(View view, @NonNull MsgViewDelegate msgViewDelegate) {
        super(view);
        this.a = msgViewDelegate;
        this.h = view.findViewById(2131367159);
        this.d = (TextView) view.findViewById(2131367895);
        this.b = (MessageUrlImageView) view.findViewById(2131364448);
        this.c = (TextView) view.findViewById(2131368113);
        this.e = (ViewStub) view.findViewById(2131366525);
        this.i = (ViewGroup) view.findViewById(2131366327);
        this.k = (TextView) view.findViewById(2131367164);
        this.l = view.findViewById(2131367086);
        this.m = view.findViewById(2131367087);
        this.n = view.findViewById(2131367088);
        this.o = (RelativeLayout) view.findViewById(2131365887);
        this.p = (ImageView) view.findViewById(2131363854);
        this.q = (ImageView) view.findViewById(2131363853);
        this.s = (ViewGroup) view;
    }

    public void J() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1043509518")) {
            iSurgeon.surgeon$dispatch("-1043509518", new Object[]{this});
        }
    }

    @NonNull
    public final MsgViewDelegate S() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "819978127") ? (MsgViewDelegate) iSurgeon.surgeon$dispatch("819978127", new Object[]{this}) : this.a;
    }

    public final <T extends View> T T(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1623847832")) {
            return (T) iSurgeon.surgeon$dispatch("1623847832", new Object[]{this, Integer.valueOf(i)});
        }
        if (this.t == null) {
            this.t = new androidx.collection.i<>();
        }
        T t = (T) this.t.e(i, (Integer) null);
        if (t != null) {
            return t;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        T t2 = (T) (InstrumentAPI.support(iSurgeon2, "74896898") ? (View) iSurgeon2.surgeon$dispatch("74896898", new Object[]{this}) : this.s).findViewById(i);
        this.t.g(i, t2);
        return t2;
    }

    public final h U(int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "268468077")) {
            return (h) iSurgeon.surgeon$dispatch("268468077", new Object[]{this, Integer.valueOf(i), str});
        }
        ((MessageUrlImageView) T(i)).setImageUrl(str);
        return this;
    }

    public final void V(int i, View.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1477858225")) {
        } else {
            T(i).setOnClickListener(onClickListener);
        }
    }

    public final h W(int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-786022650")) {
            return (h) iSurgeon.surgeon$dispatch("-786022650", new Object[]{this, Integer.valueOf(i), str});
        }
        TextView textView = (TextView) T(i);
        if (textView != null) {
            textView.setText(str);
        }
        return this;
    }

    public final void X(SpannableString spannableString) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-574847106")) {
            return;
        }
        TextView textView = (TextView) T(2131367186);
        if (textView != null) {
            textView.setText(spannableString);
        }
    }

    public final h Y(int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "975922660")) {
            return (h) iSurgeon.surgeon$dispatch("975922660", new Object[]{this, Integer.valueOf(i), str});
        }
        TextView textView = (TextView) T(i);
        if (textView != null) {
            if (TextUtils.isEmpty(str)) {
                textView.setVisibility(8);
                return this;
            }
            textView.setVisibility(0);
            textView.setText(str);
        }
        return this;
    }

    public final h Z(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "783541158")) {
            return (h) iSurgeon.surgeon$dispatch("783541158", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        }
        View viewT = T(i);
        if (viewT != null) {
            viewT.setVisibility(i2);
        }
        return this;
    }

    public void z() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2095947663")) {
            iSurgeon.surgeon$dispatch("2095947663", new Object[]{this});
        }
    }
}
