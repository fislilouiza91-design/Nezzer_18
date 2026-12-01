package rz0;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a extends BaseAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f67748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List<String> f67749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f67750c;

    @Override // android.widget.Adapter
    public final int getCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1263959136") ? ((Integer) iSurgeon.surgeon$dispatch("-1263959136", new Object[]{this})).intValue() : this.f67749b.size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-533214006") ? iSurgeon.surgeon$dispatch("-533214006", new Object[]{this, Integer.valueOf(i12)}) : this.f67749b.get(i12);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-698772329") ? ((Long) iSurgeon.surgeon$dispatch("-698772329", new Object[]{this, Integer.valueOf(i12)})).longValue() : i12;
    }

    @Override // android.widget.Adapter
    public final View getView(int i12, View view, ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1003595431")) {
            return (View) iSurgeon.surgeon$dispatch("-1003595431", new Object[]{this, Integer.valueOf(i12), view, viewGroup});
        }
        if (view == null) {
            view = View.inflate(this.f67748a, 2131560634, null);
        }
        ((TextView) view.findViewById(2131367907)).setText(this.f67749b.get(i12));
        ((TextView) view.findViewById(2131367908)).setText(String.valueOf(i12 + 1));
        ((RemoteImageView) view.findViewById(2131364268)).load(this.f67750c);
        return view;
    }
}
