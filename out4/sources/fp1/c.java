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
    public ArrayList a;
    public QuickReplySettingActivity b;
    public k c;

    public class a extends RecyclerView.ViewHolder {
        public TextView a;
    }

    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "616880685") ? ((Integer) iSurgeon.surgeon$dispatch("616880685", new Object[]{this})).intValue() : this.a.size();
    }

    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a aVar = (a) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-717946510")) {
            iSurgeon.surgeon$dispatch("-717946510", new Object[]{this, aVar, Integer.valueOf(i)});
            return;
        }
        aVar.a.setText(((SellerQuickReplyInfo) this.a.get(i)).value);
        fp1.a aVar2 = new fp1.a(this, i);
        TextView textView = aVar.a;
        textView.setOnClickListener(aVar2);
        textView.setOnLongClickListener(new b(this, i));
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1623960004")) {
            return (a) iSurgeon.surgeon$dispatch("1623960004", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        View viewInflate = LayoutInflater.from(this.b).inflate(2131558882, viewGroup, false);
        a aVar = new a(viewInflate);
        aVar.a = (TextView) viewInflate.findViewById(2131367211);
        return aVar;
    }

    public final void p(k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "671158238")) {
            iSurgeon.surgeon$dispatch("671158238", new Object[]{this, kVar});
        } else {
            this.c = kVar;
        }
    }
}
