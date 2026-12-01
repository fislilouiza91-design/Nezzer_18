package com.taobao.message.opensdk.component.panel.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.opensdk.component.panel.model.ExpressionBar;
import com.taobao.phenix.intf.Phenix;
import com.taobao.phenix.intf.event.FailPhenixEvent;
import com.taobao.phenix.intf.event.IPhenixListener;
import com.taobao.phenix.intf.event.SuccPhenixEvent;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ExpressionBarAdapter extends RecyclerView.Adapter<BarViewHolder> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private OnExpressionBarClick barClickListener;
    private List<ExpressionBar> expressionBars;
    private Context mContext;

    public class BarViewHolder extends RecyclerView.ViewHolder {
        View divider;
        ImageView iv_icon;
        LinearLayout ll_bar_item;

        public BarViewHolder(View view) {
            super(view);
            this.ll_bar_item = (LinearLayout) view.findViewById(2131364599);
            this.iv_icon = (ImageView) view.findViewById(2131364263);
            this.divider = view.findViewById(2131368255);
            this.iv_icon.setOnClickListener(new View.OnClickListener() { // from class: com.taobao.message.opensdk.component.panel.adapter.ExpressionBarAdapter.BarViewHolder.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-340927198")) {
                        iSurgeon.surgeon$dispatch("-340927198", new Object[]{this, view2});
                    }
                }
            });
        }
    }

    public interface OnExpressionBarClick {
        void onClicked(ExpressionBar expressionBar);
    }

    public ExpressionBarAdapter(Context context, List<ExpressionBar> list) {
        this.mContext = context;
        this.expressionBars = list;
    }

    public int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "399730603") ? ((Integer) iSurgeon.surgeon$dispatch("399730603", new Object[]{this})).intValue() : this.expressionBars.size();
    }

    public void setBarClickListener(OnExpressionBarClick onExpressionBarClick) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1275189077")) {
            iSurgeon.surgeon$dispatch("-1275189077", new Object[]{this, onExpressionBarClick});
        } else {
            this.barClickListener = onExpressionBarClick;
        }
    }

    public void setExpressionBars(List<ExpressionBar> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1205355587")) {
            iSurgeon.surgeon$dispatch("1205355587", new Object[]{this, list});
        } else {
            this.expressionBars = list;
        }
    }

    public void onBindViewHolder(final BarViewHolder barViewHolder, int i) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1995895650")) {
            iSurgeon.surgeon$dispatch("-1995895650", new Object[]{this, barViewHolder, Integer.valueOf(i)});
            return;
        }
        final ExpressionBar expressionBar = this.expressionBars.get(i);
        barViewHolder.ll_bar_item.setSelected(expressionBar.isSelect());
        if (TextUtils.isEmpty(expressionBar.getIcon())) {
            barViewHolder.iv_icon.setImageDrawable(AppCompatResources.getDrawable(this.mContext, expressionBar.getIconRes()));
        } else {
            Phenix.instance().load(expressionBar.getIcon()).releasableDrawable(true).error(2131231896).failListener(new IPhenixListener<FailPhenixEvent>() { // from class: com.taobao.message.opensdk.component.panel.adapter.ExpressionBarAdapter.2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.phenix.intf.event.IPhenixListener
                public boolean onHappen(FailPhenixEvent failPhenixEvent) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1771869655")) {
                        return ((Boolean) iSurgeon2.surgeon$dispatch("1771869655", new Object[]{this, failPhenixEvent})).booleanValue();
                    }
                    return false;
                }
            }).succListener(new IPhenixListener<SuccPhenixEvent>() { // from class: com.taobao.message.opensdk.component.panel.adapter.ExpressionBarAdapter.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.phenix.intf.event.IPhenixListener
                public boolean onHappen(SuccPhenixEvent succPhenixEvent) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "975482524")) {
                        return ((Boolean) iSurgeon2.surgeon$dispatch("975482524", new Object[]{this, succPhenixEvent})).booleanValue();
                    }
                    if (succPhenixEvent.getDrawable() != null && !succPhenixEvent.isIntermediate()) {
                        barViewHolder.iv_icon.setVisibility(0);
                        barViewHolder.iv_icon.setImageDrawable(succPhenixEvent.getDrawable());
                    }
                    return true;
                }
            }).fetch();
        }
        ImageView imageView = barViewHolder.iv_icon;
        if (expressionBar.getType() == 0) {
            str = "emoji: ";
        } else {
            str = "sticker: " + expressionBar.getName();
        }
        imageView.setContentDescription(str);
        barViewHolder.iv_icon.setOnClickListener(new View.OnClickListener() { // from class: com.taobao.message.opensdk.component.panel.adapter.ExpressionBarAdapter.3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-745651776")) {
                    iSurgeon2.surgeon$dispatch("-745651776", new Object[]{this, view});
                } else if (ExpressionBarAdapter.this.barClickListener != null) {
                    ExpressionBarAdapter.this.barClickListener.onClicked(expressionBar);
                }
            }
        });
    }

    public BarViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-562153896") ? (BarViewHolder) iSurgeon.surgeon$dispatch("-562153896", new Object[]{this, viewGroup, Integer.valueOf(i)}) : new BarViewHolder(((LayoutInflater) this.mContext.getSystemService("layout_inflater")).inflate(2131559145, viewGroup, false));
    }
}
