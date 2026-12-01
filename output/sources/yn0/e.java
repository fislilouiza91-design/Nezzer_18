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
public final class e extends RecyclerView.ViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public TextView A;
    public TextView B;
    public TextView C;
    public LinearLayout D;
    public ViewGroup E;
    public LinearLayout F;
    public TextView G;
    public g H;
    public View I;
    public ImageView J;
    public TextView K;
    public ProductEvaluationItem L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f74624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LinearLayout f74625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinearLayout f74626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ImageView f74627d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextView f74628e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f74629f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f74630g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ViewGroup f74631h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public RemoteImageView f74632i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public TextView f74633j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public TextView f74634k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public RatingBar f74635l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public LinearLayout f74636m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public TextView f74637n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public TextView f74638o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public TextView f74639p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public LinearLayout f74640q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public LinearLayout f74641r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public LinearLayout f74642s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public TextView f74643t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public CustomTextView f74644u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public CustomTextView f74645v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public RelativeLayout f74646w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public RelativeLayout f74647x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ReviewLabelView f74648y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ImageView f74649z;

    public final void S(ProductEvaluationItem productEvaluationItem) {
        ImageView imageView;
        TextView textView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-612425710")) {
            iSurgeon.surgeon$dispatch("-612425710", new Object[]{this, productEvaluationItem});
            return;
        }
        this.L = productEvaluationItem;
        if (this.H == null || (imageView = this.J) == null || (textView = this.K) == null) {
            return;
        }
        textView.setText(MessageFormat.format(this.itemView.getContext().getString(2131887431), Integer.valueOf(this.L.upVoteCount)));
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
