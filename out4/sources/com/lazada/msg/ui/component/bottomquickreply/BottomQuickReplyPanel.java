package com.lazada.msg.ui.component.bottomquickreply;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.combinepanel.MessagePanel;
import com.lazada.msg.ui.util.e;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class BottomQuickReplyPanel extends RelativeLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final Context a;
    public final LinearLayout b;
    public TextView btnMore;
    public b c;
    public final ArrayList d;
    public TextView mQuickReplyEmptyView;

    public class a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ TextView a;

        public a(TextView textView) {
            this.a = textView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "509150971")) {
                iSurgeon.surgeon$dispatch("509150971", new Object[]{this, view});
                return;
            }
            BottomQuickReplyPanel bottomQuickReplyPanel = BottomQuickReplyPanel.this;
            if (bottomQuickReplyPanel.c != null) {
                ((MessagePanel.d) bottomQuickReplyPanel.c).a(this.a.getText().toString());
            }
        }
    }

    public interface b {
    }

    public BottomQuickReplyPanel(Context context) {
        this(context, null);
    }

    private View getContntView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1192223777") ? (View) iSurgeon.surgeon$dispatch("1192223777", new Object[]{this}) : LayoutInflater.from(this.a).inflate(2131560119, (ViewGroup) null);
    }

    private void setButtonTextValue(List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-217176615")) {
            iSurgeon.surgeon$dispatch("-217176615", new Object[]{this, list});
            return;
        }
        if (e.a("config_param_key_empty_style_lazada")) {
            Context context = this.a;
            if (list == null || list.isEmpty()) {
                this.btnMore.setText(context.getResources().getString(2131888110));
            } else {
                this.btnMore.setText(context.getResources().getString(2131888058));
            }
        }
    }

    public void setOnClickListener(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1971263124")) {
            iSurgeon.surgeon$dispatch("1971263124", new Object[]{this, bVar});
        } else {
            this.c = bVar;
        }
    }

    public void setQuickReplyList(List<String> list) {
        LinearLayout linearLayout = this.b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1397783354")) {
            iSurgeon.surgeon$dispatch("-1397783354", new Object[]{this, list});
            return;
        }
        setButtonTextValue(list);
        ArrayList arrayList = this.d;
        arrayList.clear();
        if (list == null || list.isEmpty()) {
            this.mQuickReplyEmptyView.setVisibility(0);
            return;
        }
        arrayList.addAll(list);
        this.mQuickReplyEmptyView.setVisibility(8);
        linearLayout.removeAllViews();
        int size = list.size();
        if (size < 3) {
            this.btnMore.setVisibility(4);
        } else {
            this.btnMore.setVisibility(0);
        }
        for (int i = 0; i < 3; i++) {
            View contntView = getContntView();
            contntView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2, 1.0f));
            if (i >= size) {
                contntView.setVisibility(4);
            } else {
                contntView.setVisibility(0);
                TextView textView = (TextView) contntView.findViewById(2131367211);
                textView.setText(list.get(i));
                textView.setOnClickListener(new a(textView));
            }
            linearLayout.addView(contntView);
        }
    }

    public BottomQuickReplyPanel(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BottomQuickReplyPanel(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = new ArrayList();
        this.a = context;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-228277469")) {
            iSurgeon.surgeon$dispatch("-228277469", new Object[]{this});
            return;
        }
        View viewInflate = LayoutInflater.from(context).inflate(2131560120, (ViewGroup) this, true);
        this.b = (LinearLayout) viewInflate.findViewById(2131365662);
        this.btnMore = (TextView) viewInflate.findViewById(2131365660);
        this.mQuickReplyEmptyView = (TextView) viewInflate.findViewById(2131365661);
        if (e.a("config_param_key_empty_style_lazada")) {
            this.mQuickReplyEmptyView.setText(context.getResources().getString(2131888111));
            this.btnMore.setText(context.getResources().getString(2131888110));
            this.btnMore.setTextColor(context.getResources().getColor(2131099649));
            this.btnMore.getPaint().setFakeBoldText(true);
        } else {
            this.btnMore.setText(context.getString(2131888058));
        }
        this.btnMore.setOnClickListener(new rm1.a(this));
    }
}
