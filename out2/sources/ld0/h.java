package ld0;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.widget.o;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopickerv2.activity.multi.config.CustomPickerItem;
import com.aliexpress.component.photopickerv2.bean.ImageItem;
import com.aliexpress.component.photopickerv2.bean.selectconfig.BaseSelectConfig;
import com.aliexpress.component.photopickerv2.presenter.IPickerPresenter;
import java.util.ArrayList;
import java.util.List;
import td0.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h extends RecyclerView.Adapter<a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public List<ImageItem> a;
    public final ArrayList<ImageItem> b;
    public final BaseSelectConfig c;
    public final IPickerPresenter d;
    public boolean e = false;
    public Fragment f;

    public static class a extends RecyclerView.ViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final CustomPickerItem a;
        public final Context b;

        public a(@NonNull View view, boolean z, BaseSelectConfig baseSelectConfig, IPickerPresenter iPickerPresenter) {
            int iIntValue;
            super(view);
            Context context = view.getContext();
            this.b = context;
            FrameLayout frameLayout = (FrameLayout) view.findViewById(2131364959);
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "650608456")) {
                iIntValue = ((Integer) iSurgeon.surgeon$dispatch("650608456", new Object[]{this})).intValue();
            } else {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                DisplayMetrics displayMetrics = new DisplayMetrics();
                windowManager.getDefaultDisplay().getMetrics(displayMetrics);
                iIntValue = displayMetrics.widthPixels;
            }
            l.c(frameLayout, (iIntValue - S(2)) / baseSelectConfig.getColumnCount());
            CustomPickerItem customPickerItem = new CustomPickerItem(context);
            this.a = customPickerItem;
            frameLayout.removeAllViews();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.bottomMargin = S(1);
            layoutParams.topMargin = S(1);
            layoutParams.rightMargin = S(1);
            layoutParams.leftMargin = S(1);
            if (z) {
                frameLayout.addView(customPickerItem.getCameraView(baseSelectConfig, iPickerPresenter), layoutParams);
            } else {
                frameLayout.addView(customPickerItem, layoutParams);
            }
        }

        public final int S(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-203290295") ? ((Integer) iSurgeon.surgeon$dispatch("-203290295", new Object[]{this, Integer.valueOf(i)})).intValue() : (int) o.b(this.b, 1, i);
        }
    }

    public interface b {
        void A(ImageItem imageItem, int i);

        void h2(int i, ImageItem imageItem, int i2);
    }

    public h(ArrayList arrayList, ArrayList arrayList2, BaseSelectConfig baseSelectConfig, IPickerPresenter iPickerPresenter) {
        this.a = arrayList2;
        this.b = arrayList;
        this.c = baseSelectConfig;
        this.d = iPickerPresenter;
    }

    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1588061524")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1588061524", new Object[]{this})).intValue();
        }
        return this.c.isShowCamera() ? this.a.size() + 1 : this.a.size();
    }

    public final long getItemId(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1492692520") ? ((Long) iSurgeon.surgeon$dispatch("-1492692520", new Object[]{this, Integer.valueOf(i)})).longValue() : i;
    }

    public final int getItemViewType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1796598277")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1796598277", new Object[]{this, Integer.valueOf(i)})).intValue();
        }
        return (this.c.isShowCamera() && i == 0) ? 0 : 1;
    }

    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        ImageItem imageItem;
        a aVar = (a) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1553001046")) {
            iSurgeon.surgeon$dispatch("-1553001046", new Object[]{this, aVar, Integer.valueOf(i)});
            return;
        }
        int itemViewType = getItemViewType(i);
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "667821783");
        BaseSelectConfig baseSelectConfig = this.c;
        if (zSupport) {
            imageItem = (ImageItem) iSurgeon2.surgeon$dispatch("667821783", new Object[]{this, Integer.valueOf(i)});
        } else if (baseSelectConfig.isShowCamera()) {
            imageItem = i == 0 ? null : this.a.get(i - 1);
        } else {
            imageItem = this.a.get(i);
        }
        if (itemViewType == 0 || imageItem == null) {
            ((RecyclerView.ViewHolder) aVar).itemView.setOnClickListener(new e(this));
            return;
        }
        CustomPickerItem customPickerItem = aVar.a;
        customPickerItem.setPosition(baseSelectConfig.isShowCamera() ? i - 1 : i);
        customPickerItem.setAdapter(this);
        customPickerItem.initItem(imageItem, this.d, baseSelectConfig);
        ArrayList<ImageItem> arrayList = this.b;
        int iIndexOf = arrayList.indexOf(imageItem);
        int iA = md0.a.a(imageItem, baseSelectConfig, arrayList, iIndexOf >= 0);
        if (customPickerItem.getCheckBoxView() != null) {
            customPickerItem.getCheckBoxView().setOnClickListener(new f(this, imageItem, iA));
        }
        customPickerItem.setOnClickListener(new g(this, imageItem, i, iA));
        customPickerItem.enableItem(imageItem, iIndexOf >= 0, iIndexOf);
        if (iA != 0) {
            customPickerItem.disableItem(imageItem, iA);
        }
    }

    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1876363188")) {
            return (a) iSurgeon.surgeon$dispatch("-1876363188", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        return new a(ag0.i.a(viewGroup, 2131560474, viewGroup, false), i == 0, this.c, this.d);
    }

    public final boolean p() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-87223392") ? ((Boolean) iSurgeon.surgeon$dispatch("-87223392", new Object[]{this})).booleanValue() : this.e;
    }

    public final void q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1579410152")) {
            iSurgeon.surgeon$dispatch("-1579410152", new Object[]{this, null, -1});
            return;
        }
        Fragment fragment = this.f;
        if (fragment != null) {
            this.e = true;
            fragment.h2(-1, null, 0);
        }
    }

    public final void s(List<ImageItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1243139025")) {
            iSurgeon.surgeon$dispatch("-1243139025", new Object[]{this, list});
            return;
        }
        if (list != null && list.size() > 0) {
            this.a = list;
        }
        notifyDataSetChanged();
    }

    public final void t(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "64405878")) {
            iSurgeon.surgeon$dispatch("64405878", new Object[]{this, bVar});
        } else {
            this.f = (Fragment) bVar;
        }
    }
}
