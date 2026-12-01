package z61;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.sky.auth.user.pojo.PasskeyQueryResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.x;
import com.aliexpress.sky.user.ui.passkey.SkyPasskeySettingActivity;
import java.text.MessageFormat;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends RecyclerView.Adapter<a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public List<PasskeyQueryResult.SkyPasskeyListItem> a;
    public SkyPasskeySettingActivity b;

    public static class a extends RecyclerView.ViewHolder {
        public final TextView a;
        public final TextView b;
        public final FrameLayout c;
        public final RemoteImageView d;

        public a(View view) {
            super(view);
            this.a = (TextView) view.findViewById(2131365293);
            this.b = (TextView) view.findViewById(2131365291);
            this.c = (FrameLayout) view.findViewById(2131365292);
            this.d = view.findViewById(2131365313);
        }
    }

    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1887376126") ? ((Integer) iSurgeon.surgeon$dispatch("-1887376126", new Object[]{this})).intValue() : this.a.size();
    }

    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        a aVar = (a) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "704194866")) {
            iSurgeon.surgeon$dispatch("704194866", new Object[]{this, aVar, Integer.valueOf(i)});
            return;
        }
        try {
            int absoluteAdapterPosition = aVar.getAbsoluteAdapterPosition();
            if (absoluteAdapterPosition == -1) {
                return;
            }
            if (x.f(this.a.get(absoluteAdapterPosition).getTerminal())) {
                aVar.a.setText(this.a.get(absoluteAdapterPosition).getTerminal());
            }
            aVar.b.setText(MessageFormat.format(((RecyclerView.ViewHolder) aVar).itemView.getResources().getString(2131886336), this.a.get(absoluteAdapterPosition).getCreateTime()));
            boolean zC = x.c(this.a.get(absoluteAdapterPosition).getIconUrl());
            RemoteImageView remoteImageView = aVar.d;
            if (zC) {
                remoteImageView.setImageDrawable(com.aidc.immortal.a.a.getDrawable(2131234294));
            } else {
                remoteImageView.load(this.a.get(absoluteAdapterPosition).getIconUrl());
            }
            aVar.c.setOnClickListener(new z61.a(this, absoluteAdapterPosition));
        } catch (Exception e) {
            dm.j.a("SkyPasskeyAdapter.onBindViewHolder", e);
        }
    }

    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-724573500") ? (a) iSurgeon.surgeon$dispatch("-724573500", new Object[]{this, viewGroup, Integer.valueOf(i)}) : new a(LayoutInflater.from(this.b).inflate(2131560800, viewGroup, false));
    }

    public final void p(List<PasskeyQueryResult.SkyPasskeyListItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "443517397")) {
            iSurgeon.surgeon$dispatch("443517397", new Object[]{this, list});
        } else {
            this.a = list;
            notifyDataSetChanged();
        }
    }
}
