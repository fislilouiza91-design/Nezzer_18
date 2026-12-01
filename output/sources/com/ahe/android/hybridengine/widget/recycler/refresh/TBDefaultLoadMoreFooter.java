package com.ahe.android.hybridengine.widget.recycler.refresh;

import android.content.Context;
import android.graphics.Color;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class TBDefaultLoadMoreFooter extends TBLoadMoreFooter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f8066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CustomProgressBar f8067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TBLoadMoreFooter.LoadMoreState f8068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String[] f8069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String[] f8070e;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8071a;

        static {
            int[] iArr = new int[TBLoadMoreFooter.LoadMoreState.values().length];
            f8071a = iArr;
            try {
                iArr[TBLoadMoreFooter.LoadMoreState.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8071a[TBLoadMoreFooter.LoadMoreState.PUSH_TO_LOAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8071a[TBLoadMoreFooter.LoadMoreState.RELEASE_TO_LOAD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8071a[TBLoadMoreFooter.LoadMoreState.LOADING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public TBDefaultLoadMoreFooter(Context context) {
        super(context);
        TBLoadMoreFooter.LoadMoreState loadMoreState = TBLoadMoreFooter.LoadMoreState.NONE;
        this.f8068c = loadMoreState;
        this.f8069d = new String[]{getContext().getString(2131891519), getContext().getString(2131891526), getContext().getString(2131891521), getContext().getString(2131891520)};
        this.f8070e = new String[]{getContext().getString(2131891519), getContext().getString(2131891526), getContext().getString(2131891521), getContext().getString(2131891520)};
        float f12 = getResources().getDisplayMetrics().density;
        LinearLayout linearLayout = new LinearLayout(context);
        ViewGroup.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        linearLayout.setGravity(1);
        int i12 = (int) (12.0f * f12);
        linearLayout.setPadding(0, i12, 0, 0);
        addView(linearLayout, layoutParams);
        CustomProgressBar customProgressBar = new CustomProgressBar(context);
        this.f8067b = customProgressBar;
        customProgressBar.setId(2131368163);
        int i13 = (int) (f12 * 28.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i13, i13);
        layoutParams2.rightMargin = i12;
        customProgressBar.setVisibility(8);
        linearLayout.addView(customProgressBar, layoutParams2);
        TextView textView = new TextView(context);
        this.f8066a = textView;
        textView.setId(2131368164);
        textView.setText(2131891519);
        textView.setTextSize(1, 10.0f);
        textView.setGravity(16);
        textView.setTextColor(Color.parseColor("#444444"));
        linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, i13));
        setBackgroundResource(2131101109);
        changeToState(loadMoreState);
    }

    @Override // com.ahe.android.hybridengine.widget.recycler.refresh.TBLoadMoreFooter
    public void changeToState(TBLoadMoreFooter.LoadMoreState loadMoreState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1559566045")) {
            iSurgeon.surgeon$dispatch("-1559566045", new Object[]{this, loadMoreState});
            return;
        }
        TextView textView = this.f8066a;
        if (textView == null || this.f8068c == loadMoreState) {
            return;
        }
        this.f8068c = loadMoreState;
        int i12 = a.f8071a[loadMoreState.ordinal()];
        String[] strArr = this.f8069d;
        CustomProgressBar customProgressBar = this.f8067b;
        if (i12 == 1) {
            customProgressBar.stopLoadingAnimation();
            customProgressBar.setVisibility(8);
            String[] strArr2 = this.f8070e;
            textView.setText(strArr2 == null ? strArr[3] : strArr2[3]);
            return;
        }
        if (i12 == 2) {
            customProgressBar.stopLoadingAnimation();
            customProgressBar.setVisibility(8);
            String[] strArr3 = this.f8070e;
            textView.setText(strArr3 == null ? strArr[0] : strArr3[0]);
            setVisibility(0);
            return;
        }
        if (i12 == 3) {
            customProgressBar.stopLoadingAnimation();
            customProgressBar.setVisibility(8);
            String[] strArr4 = this.f8070e;
            textView.setText(strArr4 == null ? strArr[1] : strArr4[1]);
            setVisibility(0);
            return;
        }
        if (i12 != 4) {
            return;
        }
        customProgressBar.setVisibility(0);
        customProgressBar.startLoadingAnimaton();
        String[] strArr5 = this.f8070e;
        textView.setText(strArr5 == null ? strArr[2] : strArr5[2]);
        setVisibility(0);
    }

    @Override // com.ahe.android.hybridengine.widget.recycler.refresh.TBLoadMoreFooter
    public TBLoadMoreFooter.LoadMoreState getCurrentState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1078719323") ? (TBLoadMoreFooter.LoadMoreState) iSurgeon.surgeon$dispatch("-1078719323", new Object[]{this}) : this.f8068c;
    }

    @Override // com.ahe.android.hybridengine.widget.recycler.refresh.TBLoadMoreFooter
    public TextView getLoadMoreTipView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-761358676") ? (TextView) iSurgeon.surgeon$dispatch("-761358676", new Object[]{this}) : this.f8066a;
    }

    @Override // com.ahe.android.hybridengine.widget.recycler.refresh.TBLoadMoreFooter
    public void setLoadMoreTipColor(@ColorInt int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "557280421")) {
            iSurgeon.surgeon$dispatch("557280421", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        TextView textView = this.f8066a;
        if (textView != null) {
            textView.setTextColor(i12);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.recycler.refresh.TBLoadMoreFooter
    public void setLoadMoreTips(String[] strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "450335089")) {
            iSurgeon.surgeon$dispatch("450335089", new Object[]{this, strArr});
            return;
        }
        if (strArr == null || strArr.length != 4) {
            this.f8070e = null;
        }
        this.f8070e = strArr;
    }

    @Override // com.ahe.android.hybridengine.widget.recycler.refresh.TBLoadMoreFooter
    public void setProgress(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1700143244")) {
            iSurgeon.surgeon$dispatch("1700143244", new Object[]{this, Float.valueOf(f12)});
        }
    }
}
