package com.taobao.message.opensdk.component.panel.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.opensdk.expression.beans.ExpressionInfo;
import com.taobao.message.opensdk.util.DisplayUtil;
import com.taobao.phenix.intf.Phenix;
import com.taobao.phenix.intf.event.FailPhenixEvent;
import com.taobao.phenix.intf.event.IPhenixListener;
import com.taobao.phenix.intf.event.SuccPhenixEvent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ExpressionSimpleAdapter extends RecyclerView.Adapter<ViewHolder> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private ImageItemClickListener listener;
    private Context mContext;
    List<ExpressionInfo> mPageData;

    public interface ImageItemClickListener {
        void onClicked(int i);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        ProgressBar progressBar;
        TextView textView;

        public ViewHolder(View view) {
            super(view);
            this.textView = (TextView) view.findViewById(2131363330);
            this.imageView = (ImageView) view.findViewById(2131363326);
            this.progressBar = (ProgressBar) view.findViewById(2131363328);
        }
    }

    public ExpressionSimpleAdapter(Context context, @NonNull List<ExpressionInfo> list) {
        new ArrayList();
        this.mContext = context;
        this.mPageData = list;
    }

    public static int calCellSize(int i, int i2, int i3, int i4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1838486309")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1838486309", new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)})).intValue();
        }
        int i5 = (i3 - ((i + 1) * i4)) / i;
        int screenWidth = (DisplayUtil.getScreenWidth() - ((1 + i2) * i4)) / i2;
        return i5 <= screenWidth ? i5 : screenWidth;
    }

    public int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "694243934") ? ((Integer) iSurgeon.surgeon$dispatch("694243934", new Object[]{this})).intValue() : this.mPageData.size();
    }

    public long getItemId(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1234405022") ? ((Long) iSurgeon.surgeon$dispatch("-1234405022", new Object[]{this, Integer.valueOf(i)})).longValue() : i;
    }

    public void setClickedListener(ImageItemClickListener imageItemClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1043888059")) {
            iSurgeon.surgeon$dispatch("-1043888059", new Object[]{this, imageItemClickListener});
        } else {
            this.listener = imageItemClickListener;
        }
    }

    public void onBindViewHolder(final ViewHolder viewHolder, final int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1409372339")) {
            iSurgeon.surgeon$dispatch("-1409372339", new Object[]{this, viewHolder, Integer.valueOf(i)});
            return;
        }
        ExpressionInfo expressionInfo = this.mPageData.get(i);
        if (expressionInfo.getLocalDrawableId() > 0) {
            Drawable drawable = this.mContext.getResources().getDrawable(expressionInfo.getLocalDrawableId());
            viewHolder.imageView.setVisibility(0);
            viewHolder.imageView.setImageDrawable(drawable);
        } else if (!TextUtils.isEmpty(expressionInfo.getSmallImgUrl())) {
            viewHolder.progressBar.setVisibility(0);
            Phenix.instance().load(expressionInfo.getSmallImgUrl()).releasableDrawable(true).error(2131231896).failListener(new IPhenixListener<FailPhenixEvent>() { // from class: com.taobao.message.opensdk.component.panel.adapter.ExpressionSimpleAdapter.2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.phenix.intf.event.IPhenixListener
                public boolean onHappen(FailPhenixEvent failPhenixEvent) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "735805450")) {
                        return ((Boolean) iSurgeon2.surgeon$dispatch("735805450", new Object[]{this, failPhenixEvent})).booleanValue();
                    }
                    return false;
                }
            }).succListener(new IPhenixListener<SuccPhenixEvent>() { // from class: com.taobao.message.opensdk.component.panel.adapter.ExpressionSimpleAdapter.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.phenix.intf.event.IPhenixListener
                public boolean onHappen(SuccPhenixEvent succPhenixEvent) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-60581681")) {
                        return ((Boolean) iSurgeon2.surgeon$dispatch("-60581681", new Object[]{this, succPhenixEvent})).booleanValue();
                    }
                    if (succPhenixEvent.getDrawable() != null && !succPhenixEvent.isIntermediate()) {
                        viewHolder.progressBar.setVisibility(8);
                        viewHolder.imageView.setVisibility(0);
                        viewHolder.imageView.setImageDrawable(succPhenixEvent.getDrawable());
                    }
                    return false;
                }
            }).fetch();
        }
        viewHolder.imageView.setContentDescription(expressionInfo.getName());
        viewHolder.textView.setText(expressionInfo.getName());
        viewHolder.imageView.setOnClickListener(new View.OnClickListener() { // from class: com.taobao.message.opensdk.component.panel.adapter.ExpressionSimpleAdapter.3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-691116429")) {
                    iSurgeon2.surgeon$dispatch("-691116429", new Object[]{this, view});
                } else if (ExpressionSimpleAdapter.this.listener != null) {
                    ExpressionSimpleAdapter.this.listener.onClicked(i);
                }
            }
        });
    }

    @Override // 
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2019322743") ? (ViewHolder) iSurgeon.surgeon$dispatch("-2019322743", new Object[]{this, viewGroup, Integer.valueOf(i)}) : new ViewHolder(LayoutInflater.from(this.mContext).inflate(2131560111, viewGroup, false));
    }
}
