package b71;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.pojo.CountryItem;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends ArrayAdapter<CountryItem> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LayoutInflater f5670a;

    public a(@NonNull Context context, int i12, @NonNull List<CountryItem> list) {
        super(context, i12, list);
        this.f5670a = LayoutInflater.from(context);
    }

    @Override // android.widget.ArrayAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public final View getDropDownView(int i12, @Nullable View view, @NonNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1603108912")) {
            return (View) iSurgeon.surgeon$dispatch("1603108912", new Object[]{this, Integer.valueOf(i12), view, viewGroup});
        }
        if (view == null) {
            view = this.f5670a.inflate(2131560804, (ViewGroup) null);
        }
        CountryItem item = getItem(i12);
        if (item != null) {
            ImageView imageView = (ImageView) view.findViewById(2131364183);
            TextView textView = (TextView) view.findViewById(2131367228);
            imageView.setImageResource(item.countryResId);
            textView.setText("\u202a+" + item.countryNumber + "\u202c");
        }
        return view;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    @NonNull
    public final View getView(int i12, @Nullable View view, @NonNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-5932319")) {
            return (View) iSurgeon.surgeon$dispatch("-5932319", new Object[]{this, Integer.valueOf(i12), view, viewGroup});
        }
        if (view == null) {
            view = this.f5670a.inflate(2131560806, (ViewGroup) null);
        }
        CountryItem item = getItem(i12);
        if (item != null) {
            TextView textView = (TextView) view.findViewById(2131367228);
            ImageView imageView = (ImageView) view.findViewById(2131364183);
            textView.setText("\u202a+" + item.countryNumber + "\u202c");
            imageView.setImageResource(item.countryResId);
        }
        return view;
    }
}
