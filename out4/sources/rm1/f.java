package rm1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.bottomquickreply.QuickReplyListActivity;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f extends RecyclerView.Adapter<a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public ArrayList a;
    public QuickReplyListActivity b;
    public c c;

    public class a extends RecyclerView.ViewHolder {
        public TextView a;
    }

    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-528706163") ? ((Integer) iSurgeon.surgeon$dispatch("-528706163", new Object[]{this})).intValue() : this.a.size();
    }

    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a aVar = (a) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1146677722")) {
            iSurgeon.surgeon$dispatch("-1146677722", new Object[]{this, aVar, Integer.valueOf(i)});
        } else {
            aVar.a.setText((CharSequence) this.a.get(i));
            aVar.a.setOnClickListener(new e(this, i));
        }
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-346070832")) {
            return (a) iSurgeon.surgeon$dispatch("-346070832", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        View viewInflate = LayoutInflater.from(this.b).inflate(2131558880, viewGroup, false);
        a aVar = new a(viewInflate);
        aVar.a = (TextView) viewInflate.findViewById(2131367211);
        return aVar;
    }

    public final void p(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "984309854")) {
            iSurgeon.surgeon$dispatch("984309854", new Object[]{this, cVar});
        } else {
            this.c = cVar;
        }
    }
}
