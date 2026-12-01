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
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import java.util.ArrayList;
import java.util.List;
import td0.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h extends RecyclerView.Adapter<a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List<ImageItem> f60682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<ImageItem> f60683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BaseSelectConfig f60684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IPickerPresenter f60685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f60686e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Fragment f60687f;

    public static class a extends RecyclerView.ViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CustomPickerItem f60688a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Context f60689b;

        public a(@NonNull View view, boolean z12, BaseSelectConfig baseSelectConfig, IPickerPresenter iPickerPresenter) {
            int iIntValue;
            super(view);
            Context context = view.getContext();
            this.f60689b = context;
            FrameLayout frameLayout = (FrameLayout) view.findViewById(2131364959);
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "650608456")) {
                iIntValue = ((Integer) iSurgeon.surgeon$dispatch("650608456", new Object[]{this})).intValue();
            } else {
                WindowManager windowManager = (WindowManager) context.getSystemService(AKPopConfig.ATTACH_MODE_WINDOW);
                DisplayMetrics displayMetrics = new DisplayMetrics();
                windowManager.getDefaultDisplay().getMetrics(displayMetrics);
                iIntValue = displayMetrics.widthPixels;
            }
            l.c(frameLayout, (iIntValue - S(2)) / baseSelectConfig.getColumnCount());
            CustomPickerItem customPickerItem = new CustomPickerItem(context);
            this.f60688a = customPickerItem;
            frameLayout.removeAllViews();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.bottomMargin = S(1);
            layoutParams.topMargin = S(1);
            layoutParams.rightMargin = S(1);
            layoutParams.leftMargin = S(1);
            if (z12) {
                frameLayout.addView(customPickerItem.getCameraView(baseSelectConfig, iPickerPresenter), layoutParams);
            } else {
                frameLayout.addView(customPickerItem, layoutParams);
            }
        }

        public final int S(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-203290295") ? ((Integer) iSurgeon.surgeon$dispatch("-203290295", new Object[]{this, Integer.valueOf(i12)})).intValue() : (int) o.b(this.f60689b, 1, i12);
        }
    }

    public interface b {
        void A(ImageItem imageItem, int i12);

        void h2(int i12, ImageItem imageItem, int i13);
    }

    public h(ArrayList arrayList, ArrayList arrayList2, BaseSelectConfig baseSelectConfig, IPickerPresenter iPickerPresenter) {
        this.f60682a = arrayList2;
        this.f60683b = arrayList;
        this.f60684c = baseSelectConfig;
        this.f60685d = iPickerPresenter;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1588061524")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1588061524", new Object[]{this})).intValue();
        }
        return this.f60684c.isShowCamera() ? this.f60682a.size() + 1 : this.f60682a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1492692520") ? ((Long) iSurgeon.surgeon$dispatch("-1492692520", new Object[]{this, Integer.valueOf(i12)})).longValue() : i12;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1796598277")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1796598277", new Object[]{this, Integer.valueOf(i12)})).intValue();
        }
        return (this.f60684c.isShowCamera() && i12 == 0) ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i12) {
        ImageItem imageItem;
        a aVar = (a) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1553001046")) {
            iSurgeon.surgeon$dispatch("-1553001046", new Object[]{this, aVar, Integer.valueOf(i12)});
            return;
        }
        int itemViewType = getItemViewType(i12);
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "667821783");
        BaseSelectConfig baseSelectConfig = this.f60684c;
        if (zSupport) {
            imageItem = (ImageItem) iSurgeon2.surgeon$dispatch("667821783", new Object[]{this, Integer.valueOf(i12)});
        } else if (baseSelectConfig.isShowCamera()) {
            imageItem = i12 == 0 ? null : this.f60682a.get(i12 - 1);
        } else {
            imageItem = this.f60682a.get(i12);
        }
        if (itemViewType == 0 || imageItem == null) {
            aVar.itemView.setOnClickListener(new e(this));
            return;
        }
        CustomPickerItem customPickerItem = aVar.f60688a;
        customPickerItem.setPosition(baseSelectConfig.isShowCamera() ? i12 - 1 : i12);
        customPickerItem.setAdapter(this);
        customPickerItem.initItem(imageItem, this.f60685d, baseSelectConfig);
        ArrayList<ImageItem> arrayList = this.f60683b;
        int iIndexOf = arrayList.indexOf(imageItem);
        int iA = md0.a.a(imageItem, baseSelectConfig, arrayList, iIndexOf >= 0);
        if (customPickerItem.getCheckBoxView() != null) {
            customPickerItem.getCheckBoxView().setOnClickListener(new f(this, imageItem, iA));
        }
        customPickerItem.setOnClickListener(new g(this, imageItem, i12, iA));
        customPickerItem.enableItem(imageItem, iIndexOf >= 0, iIndexOf);
        if (iA != 0) {
            customPickerItem.disableItem(imageItem, iA);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1876363188")) {
            return (a) iSurgeon.surgeon$dispatch("-1876363188", new Object[]{this, viewGroup, Integer.valueOf(i12)});
        }
        return new a(ag0.i.a(viewGroup, 2131560474, viewGroup, false), i12 == 0, this.f60684c, this.f60685d);
    }

    public final boolean p() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-87223392") ? ((Boolean) iSurgeon.surgeon$dispatch("-87223392", new Object[]{this})).booleanValue() : this.f60686e;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.fragment.app.Fragment, ld0.h$b] */
    public final void q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1579410152")) {
            iSurgeon.surgeon$dispatch("-1579410152", new Object[]{this, null, -1});
            return;
        }
        ?? r6 = this.f60687f;
        if (r6 != 0) {
            this.f60686e = true;
            r6.h2(-1, null, 0);
        }
    }

    public final void s(List<ImageItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1243139025")) {
            iSurgeon.surgeon$dispatch("-1243139025", new Object[]{this, list});
            return;
        }
        if (list != null && list.size() > 0) {
            this.f60682a = list;
        }
        notifyDataSetChanged();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void t(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "64405878")) {
            iSurgeon.surgeon$dispatch("64405878", new Object[]{this, bVar});
        } else {
            this.f60687f = (Fragment) bVar;
        }
    }
}
