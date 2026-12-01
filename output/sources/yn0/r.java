package yn0;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.felin.core.text.CustomTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.feedback.pojo.ProductEvaluationItem;
import com.aliexpress.module.feedback.region.us.widget.ReviewLabelView;
import java.text.MessageFormat;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class r extends RecyclerView.ViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public RelativeLayout A;
    public ReviewLabelView B;
    public ImageView C;
    public TextView D;
    public TextView E;
    public TextView F;
    public LinearLayout G;
    public ViewGroup H;
    public LinearLayout I;
    public TextView J;
    public CustomTextView K;
    public s L;
    public View M;
    public ImageView N;
    public TextView O;
    public ProductEvaluationItem P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f74703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LinearLayout f74704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinearLayout f74705c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public LinearLayout f74706d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RemoteImageView f74707e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ImageView f74708f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f74709g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextView f74710h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TextView f74711i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public TextView f74712j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ViewGroup f74713k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public RemoteImageView f74714l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public TextView f74715m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public TextView f74716n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public RatingBar f74717o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public LinearLayout f74718p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public TextView f74719q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public TextView f74720r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public TextView f74721s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public LinearLayout f74722t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public LinearLayout f74723u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public LinearLayout f74724v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public TextView f74725w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public CustomTextView f74726x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public CustomTextView f74727y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public RelativeLayout f74728z;

    public final void S(ProductEvaluationItem productEvaluationItem) {
        ImageView imageView;
        TextView textView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1608091910")) {
            iSurgeon.surgeon$dispatch("-1608091910", new Object[]{this, productEvaluationItem});
            return;
        }
        this.P = productEvaluationItem;
        if (this.L == null || (imageView = this.N) == null || (textView = this.O) == null) {
            return;
        }
        textView.setText(MessageFormat.format(this.itemView.getContext().getString(2131887431), Integer.valueOf(this.P.upVoteCount)));
        int voteStatus = productEvaluationItem.getVoteStatus();
        if (voteStatus != 0) {
            if (voteStatus == 1) {
                imageView.setImageResource(2131232296);
                return;
            } else if (voteStatus != 2) {
                return;
            }
        }
        imageView.setImageResource(2131232295);
    }
}
