package qo1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.translationpanel.dialog.LanguageBean;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d extends lm1.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public ListView b;
    public ArrayList c;
    public qo1.a d;
    public b e;
    public String f;

    public class a implements AdapterView.OnItemClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public final void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            ArrayList arrayList;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1101963072")) {
                iSurgeon.surgeon$dispatch("-1101963072", new Object[]{this, adapterView, view, Integer.valueOf(i), Long.valueOf(j)});
                return;
            }
            d dVar = d.this;
            b bVar = dVar.e;
            if (bVar == null || (arrayList = dVar.c) == null) {
                return;
            }
            bVar.a((LanguageBean) arrayList.get(i));
            dVar.dismiss();
        }
    }

    public interface b {
        void a(LanguageBean languageBean);
    }

    @Override // lm1.d
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2085482225")) {
            iSurgeon.surgeon$dispatch("2085482225", new Object[]{this});
            return;
        }
        setContentView(2131558945);
        this.b = (ListView) findViewById(2131364955);
        this.c = new ArrayList();
        ArrayList arrayList = this.c;
        qo1.a aVar = new qo1.a();
        aVar.a = arrayList;
        Context context = this.a;
        aVar.c = context;
        aVar.b = LayoutInflater.from(context);
        this.d = aVar;
        this.b.setAdapter((ListAdapter) aVar);
        this.d.a(this.f);
        this.b.setOnItemClickListener(new a());
    }

    public final void b(List<LanguageBean> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2107868350")) {
            iSurgeon.surgeon$dispatch("2107868350", new Object[]{this, list});
            return;
        }
        if (list != null) {
            this.c.clear();
            this.c.addAll(list);
        }
        this.d.notifyDataSetChanged();
    }

    public final void c(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1227284564")) {
            iSurgeon.surgeon$dispatch("1227284564", new Object[]{this, bVar});
        } else {
            this.e = bVar;
        }
    }

    public final void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1287147721")) {
            iSurgeon.surgeon$dispatch("1287147721", new Object[]{this, str});
        } else {
            this.f = str;
        }
    }
}
