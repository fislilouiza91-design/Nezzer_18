package v80;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.placeorder.types.FlipperItem;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import com.aliexpress.service.nav.Nav;
import dh0.f;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends BaseAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    @NotNull
    public final ArrayList b = new ArrayList();

    public b(@NotNull Context context) {
        this.a = context;
    }

    public static void a(b bVar, FlipperItem flipperItem, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "92383126")) {
            iSurgeon.surgeon$dispatch("92383126", new Object[]{bVar, flipperItem, view});
        } else {
            Nav.d(bVar.a).z(flipperItem.getAction());
        }
    }

    @Override // android.widget.Adapter
    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final FlipperItem getItem(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "305910801") ? (FlipperItem) iSurgeon.surgeon$dispatch("305910801", new Object[]{this, Integer.valueOf(i)}) : (FlipperItem) this.b.get(i);
    }

    public final void c(@NotNull List<FlipperItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-796909731")) {
            iSurgeon.surgeon$dispatch("-796909731", new Object[]{this, list});
            return;
        }
        i.f(list, PhotoPickerActivity.PHOTO_PICKER_LIST);
        ArrayList arrayList = this.b;
        arrayList.clear();
        arrayList.addAll(list);
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "890085420") ? ((Integer) iSurgeon.surgeon$dispatch("890085420", new Object[]{this})).intValue() : this.b.size();
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-836190685") ? ((Long) iSurgeon.surgeon$dispatch("-836190685", new Object[]{this, Integer.valueOf(i)})).longValue() : i;
    }

    @Override // android.widget.Adapter
    @NotNull
    public final View getView(int i, @Nullable View view, @Nullable ViewGroup viewGroup) {
        String icon;
        String contentColor;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-995833779")) {
            return (View) iSurgeon.surgeon$dispatch("-995833779", new Object[]{this, Integer.valueOf(i), view, viewGroup});
        }
        Context context = this.a;
        if (view == null) {
            view = LayoutInflater.from(context).inflate(2131559532, viewGroup, false);
        }
        final FlipperItem item = getItem(i);
        if (!f.d() || (icon = item.getDmIcon()) == null) {
            icon = item.getIcon();
        }
        if (!f.d() || (contentColor = item.getDmContentColor()) == null) {
            contentColor = item.getContentColor();
        }
        RemoteImageView remoteImageViewFindViewById = view.findViewById(2131364269);
        TextView textView = (TextView) view.findViewById(2131367478);
        AppCompatImageView appCompatImageViewFindViewById = view.findViewById(2131364370);
        if (icon == null || icon.length() == 0) {
            remoteImageViewFindViewById.setVisibility(8);
        } else {
            remoteImageViewFindViewById.setVisibility(0);
            remoteImageViewFindViewById.load(icon);
        }
        textView.setText(item.getContent());
        try {
            obj = Result.constructor-impl(Integer.valueOf(Color.parseColor(contentColor)));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        Integer num = (Integer) obj;
        if (num != null) {
            textView.setTextColor(num.intValue());
            appCompatImageViewFindViewById.setColorFilter(num.intValue());
        }
        String action = item.getAction();
        if (action == null || action.length() == 0) {
            appCompatImageViewFindViewById.setVisibility(8);
            view.setOnClickListener(null);
        } else {
            appCompatImageViewFindViewById.setVisibility(0);
            appCompatImageViewFindViewById.setRotation(com.aliexpress.service.utils.a.p(context) ? 180.0f : CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
            view.setOnClickListener(new View.OnClickListener() { // from class: v80.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    b.a(this.a, item, view2);
                }
            });
        }
        return view;
    }
}
