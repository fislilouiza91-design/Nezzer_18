package qo1;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.translationpanel.dialog.LanguageBean;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends BaseAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public ArrayList a;
    public LayoutInflater b;
    public Context c;
    public String d;

    /* JADX INFO: renamed from: qo1.a$a, reason: collision with other inner class name */
    public class C0114a {
        public TextView a;
    }

    public final void a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "190082818")) {
            iSurgeon.surgeon$dispatch("190082818", new Object[]{this, str});
        } else {
            this.d = str;
        }
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "677806563") ? ((Integer) iSurgeon.surgeon$dispatch("677806563", new Object[]{this})).intValue() : this.a.size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "210025703") ? iSurgeon.surgeon$dispatch("210025703", new Object[]{this, Integer.valueOf(i)}) : this.a.get(i);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1322257946") ? ((Long) iSurgeon.surgeon$dispatch("1322257946", new Object[]{this, Integer.valueOf(i)})).longValue() : i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        C0114a c0114a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-385265162")) {
            return (View) iSurgeon.surgeon$dispatch("-385265162", new Object[]{this, Integer.valueOf(i), view, viewGroup});
        }
        if (view == null) {
            view = this.b.inflate(2131558946, (ViewGroup) null);
            c0114a = new C0114a();
            c0114a.a = (TextView) view.findViewById(2131368098);
            view.setTag(c0114a);
        } else {
            c0114a = (C0114a) view.getTag();
        }
        TextView textView = c0114a.a;
        ArrayList arrayList = this.a;
        textView.setText(((LanguageBean) arrayList.get(i)).getLangName());
        boolean zIsEmpty = TextUtils.isEmpty(this.d);
        Context context = this.c;
        TextView textView2 = c0114a.a;
        if (zIsEmpty) {
            textView2.setTextColor(context.getResources().getColor(2131101089));
            return view;
        }
        if (((LanguageBean) arrayList.get(i)).getLangName().equals(this.d)) {
            textView2.setTextColor(context.getResources().getColor(2131101088));
            return view;
        }
        textView2.setTextColor(context.getResources().getColor(2131101089));
        return view;
    }
}
