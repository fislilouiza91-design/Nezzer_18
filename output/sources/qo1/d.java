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

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ListView f66670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f66671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public qo1.a f66672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f66673e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f66674f;

    public class a implements AdapterView.OnItemClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public final void onItemClick(AdapterView<?> adapterView, View view, int i12, long j12) {
            ArrayList arrayList;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1101963072")) {
                iSurgeon.surgeon$dispatch("-1101963072", new Object[]{this, adapterView, view, Integer.valueOf(i12), Long.valueOf(j12)});
                return;
            }
            d dVar = d.this;
            b bVar = dVar.f66673e;
            if (bVar == null || (arrayList = dVar.f66671c) == null) {
                return;
            }
            bVar.a((LanguageBean) arrayList.get(i12));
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
        this.f66670b = (ListView) findViewById(2131364955);
        this.f66671c = new ArrayList();
        ArrayList arrayList = this.f66671c;
        qo1.a aVar = new qo1.a();
        aVar.f66649a = arrayList;
        Context context = this.f61225a;
        aVar.f66651c = context;
        aVar.f66650b = LayoutInflater.from(context);
        this.f66672d = aVar;
        this.f66670b.setAdapter((ListAdapter) aVar);
        this.f66672d.a(this.f66674f);
        this.f66670b.setOnItemClickListener(new a());
    }

    public final void b(List<LanguageBean> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2107868350")) {
            iSurgeon.surgeon$dispatch("2107868350", new Object[]{this, list});
            return;
        }
        if (list != null) {
            this.f66671c.clear();
            this.f66671c.addAll(list);
        }
        this.f66672d.notifyDataSetChanged();
    }

    public final void c(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1227284564")) {
            iSurgeon.surgeon$dispatch("1227284564", new Object[]{this, bVar});
        } else {
            this.f66673e = bVar;
        }
    }

    public final void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1287147721")) {
            iSurgeon.surgeon$dispatch("1287147721", new Object[]{this, str});
        } else {
            this.f66674f = str;
        }
    }
}
