package no1;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.quickreplypanel.beans.QuickReplyInfo;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends RecyclerView.Adapter<C0104a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public Context a;
    public ArrayList b;
    public e c;
    public String d;
    public String e;

    /* JADX INFO: renamed from: no1.a$a, reason: collision with other inner class name */
    public class C0104a extends RecyclerView.ViewHolder {
        public QuickReplyInfo a;
        public final TextView b;
        public final ImageView c;

        /* JADX INFO: renamed from: no1.a$a$a, reason: collision with other inner class name */
        public class ViewOnClickListenerC0105a implements View.OnClickListener {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public ViewOnClickListenerC0105a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                QuickReplyInfo quickReplyInfo;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-671524696")) {
                    iSurgeon.surgeon$dispatch("-671524696", new Object[]{this, view});
                    return;
                }
                C0104a c0104a = C0104a.this;
                if (c0104a.getAdapterPosition() == -1 || (quickReplyInfo = c0104a.a) == null) {
                    return;
                }
                a aVar = a.this;
                kp1.a.e(aVar.d, aVar.e, quickReplyInfo);
                e eVar = aVar.c;
                if (eVar != null) {
                    eVar.a(c0104a.a);
                }
            }
        }

        public C0104a(View view) {
            super(view);
            this.c = (ImageView) view.findViewById(2131363873);
            this.b = (TextView) view.findViewById(2131368162);
            view.setOnClickListener(new ViewOnClickListenerC0105a());
        }
    }

    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "656615196") ? ((Integer) iSurgeon.surgeon$dispatch("656615196", new Object[]{this})).intValue() : this.b.size();
    }

    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C0104a c0104a = (C0104a) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1440694668")) {
            iSurgeon.surgeon$dispatch("-1440694668", new Object[]{this, c0104a, Integer.valueOf(i)});
            return;
        }
        QuickReplyInfo quickReplyInfo = (QuickReplyInfo) this.b.get(i);
        kp1.a.q(this.d, this.e, quickReplyInfo);
        c0104a.a = quickReplyInfo;
        String iconUrl = quickReplyInfo.getIconUrl();
        boolean zIsEmpty = TextUtils.isEmpty(iconUrl);
        ImageView imageView = c0104a.c;
        if (zIsEmpty) {
            imageView.setVisibility(8);
            com.lazada.msg.ui.view.d.b(imageView);
        } else {
            imageView.setVisibility(0);
            com.lazada.msg.ui.view.d.c(imageView, iconUrl);
        }
        c0104a.b.setText(quickReplyInfo.getTxt());
    }

    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-82161790") ? (C0104a) iSurgeon.surgeon$dispatch("-82161790", new Object[]{this, viewGroup, Integer.valueOf(i)}) : new C0104a(LayoutInflater.from(this.a).inflate(2131560116, viewGroup, false));
    }

    public final void p(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1703337517")) {
            iSurgeon.surgeon$dispatch("-1703337517", new Object[]{this, str});
        } else {
            this.d = str;
        }
    }

    public final void q(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "692301080")) {
            iSurgeon.surgeon$dispatch("692301080", new Object[]{this, str});
        } else {
            this.e = str;
        }
    }

    public final void s(e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "433635969")) {
            iSurgeon.surgeon$dispatch("433635969", new Object[]{this, eVar});
        } else {
            this.c = eVar;
        }
    }
}
