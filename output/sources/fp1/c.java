package fp1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.quickandautoreply.QuickReplySettingActivity;
import com.lazada.msg.ui.quickandautoreply.beans.SellerQuickReplyInfo;
import ep1.k;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c extends RecyclerView.Adapter<a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f52931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public QuickReplySettingActivity f52932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f52933c;

    public class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public TextView f52934a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "616880685") ? ((Integer) iSurgeon.surgeon$dispatch("616880685", new Object[]{this})).intValue() : this.f52931a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i12) {
        a aVar = (a) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-717946510")) {
            iSurgeon.surgeon$dispatch("-717946510", new Object[]{this, aVar, Integer.valueOf(i12)});
            return;
        }
        aVar.f52934a.setText(((SellerQuickReplyInfo) this.f52931a.get(i12)).value);
        fp1.a aVar2 = new fp1.a(this, i12);
        TextView textView = aVar.f52934a;
        textView.setOnClickListener(aVar2);
        textView.setOnLongClickListener(new b(this, i12));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1623960004")) {
            return (a) iSurgeon.surgeon$dispatch("1623960004", new Object[]{this, viewGroup, Integer.valueOf(i12)});
        }
        View viewInflate = LayoutInflater.from(this.f52932b).inflate(2131558882, viewGroup, false);
        a aVar = new a(viewInflate);
        aVar.f52934a = (TextView) viewInflate.findViewById(2131367211);
        return aVar;
    }

    public final void p(k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "671158238")) {
            iSurgeon.surgeon$dispatch("671158238", new Object[]{this, kVar});
        } else {
            this.f52933c = kVar;
        }
    }
}
