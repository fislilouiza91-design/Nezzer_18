package com.aliexpress.component.photopickerv2.activity.multi;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopickerv2.activity.IOnUpdateStatusForEachSource$CHOOSE_SOURCE;
import com.aliexpress.component.photopickerv2.activity.PhotoPickerHomeFragment;
import com.aliexpress.component.photopickerv2.activity.preview.MultiImagePreviewActivity;
import com.aliexpress.component.photopickerv2.bean.ImageItem;
import com.aliexpress.component.photopickerv2.bean.ImageSet;
import com.aliexpress.component.photopickerv2.bean.PickerError;
import com.aliexpress.component.photopickerv2.bean.selectconfig.BaseSelectConfig;
import com.aliexpress.component.photopickerv2.bean.selectconfig.MultiSelectConfig;
import com.aliexpress.component.photopickerv2.data.OnImagePickCompleteListener2;
import com.aliexpress.component.photopickerv2.presenter.IPickerPresenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import ke.i;
import ld0.d;
import ld0.h;
import qd0.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class a extends com.aliexpress.component.photopickerv2.activity.multi.c implements View.OnClickListener, h.b, od0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public View A;
    public boolean B;
    public RecyclerView i;
    public View j;
    public TextView k;
    public d l;
    public RecyclerView m;
    public h n;
    public ImageSet o;
    public FrameLayout p;
    public FrameLayout q;
    public MultiSelectConfig r;
    public IPickerPresenter s;
    public ud0.b t;
    public FragmentActivity u;
    public GridLayoutManager v;
    public View w;
    public PhotoPickerHomeFragment x;
    public OnImagePickCompleteListener2 y;
    public ArrayList g = new ArrayList();
    public ArrayList<ImageItem> h = new ArrayList<>();
    public final C0093a z = new C0093a();

    /* JADX INFO: renamed from: com.aliexpress.component.photopickerv2.activity.multi.a$a, reason: collision with other inner class name */
    public class C0093a extends RecyclerView.OnScrollListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public C0093a() {
        }

        public final void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1011208562")) {
                iSurgeon.surgeon$dispatch("1011208562", new Object[]{this, recyclerView, Integer.valueOf(i)});
                return;
            }
            super.onScrollStateChanged(recyclerView, i);
            a aVar = a.this;
            if (i == 0) {
                if (aVar.k.getVisibility() == 0) {
                    aVar.k.setVisibility(8);
                    aVar.k.startAnimation(AnimationUtils.loadAnimation(aVar.u, 2130772124));
                    return;
                }
                return;
            }
            if (aVar.k.getVisibility() == 8) {
                aVar.k.setVisibility(0);
                aVar.k.startAnimation(AnimationUtils.loadAnimation(aVar.u, 2130772123));
            }
        }

        public final void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-805937555")) {
                iSurgeon.surgeon$dispatch("-805937555", new Object[]{this, recyclerView, Integer.valueOf(i), Integer.valueOf(i2)});
                return;
            }
            super.onScrolled(recyclerView, i, i2);
            a aVar = a.this;
            ArrayList<ImageItem> arrayList = aVar.h;
            if (arrayList != null) {
                try {
                    aVar.k.setText(arrayList.get(aVar.v.findFirstVisibleItemPosition()).getTimeFormat());
                } catch (Exception unused) {
                }
            }
        }
    }

    public class b implements MultiImagePreviewActivity.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public final void a(ArrayList<ImageItem> arrayList, boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1759625727")) {
                iSurgeon.surgeon$dispatch("-1759625727", new Object[]{this, arrayList, Boolean.valueOf(z)});
            } else {
                a.this.f3(arrayList);
            }
        }
    }

    public class c implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1497322883")) {
                iSurgeon.surgeon$dispatch("1497322883", new Object[]{this, view});
            } else {
                i.D("select_photo_page_blank", "Authorize");
                td0.i.a(a.this.getContext()).c();
            }
        }
    }

    @Override // ld0.h.b
    public final void A(ImageItem imageItem, int i) {
        a aVar;
        ImageItem imageItem2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "791344721")) {
            iSurgeon.surgeon$dispatch("791344721", new Object[]{this, imageItem, Integer.valueOf(i)});
            return;
        }
        int selectMode = this.r.getSelectMode();
        ArrayList<ImageItem> arrayList = this.a;
        if (selectMode == 0 && this.r.getMaxCount() == 1 && arrayList != null && arrayList.size() > 0) {
            if (arrayList.contains(imageItem)) {
                arrayList.clear();
            } else {
                arrayList.clear();
                arrayList.add(imageItem);
            }
            aVar = this;
            imageItem2 = imageItem;
        } else {
            if (N2(i, true)) {
                return;
            }
            if (this.n.p()) {
                aVar = this;
                imageItem2 = imageItem;
            } else {
                aVar = this;
                imageItem2 = imageItem;
                if (this.s.interceptItemClick(L2(), imageItem2, this.a, this.h, this.r, this.n, true, aVar)) {
                    return;
                }
            }
            if (arrayList.contains(imageItem2)) {
                arrayList.remove(imageItem2);
            } else {
                arrayList.add(imageItem2);
            }
            if (arrayList.size() == 1) {
                i.D("select_photo_page", "MediaChoose");
            }
        }
        aVar.n.notifyDataSetChanged();
        aVar.x.J2(IOnUpdateStatusForEachSource$CHOOSE_SOURCE.LOCAL_ROLL, imageItem2.isVideo());
        W2();
    }

    @Override // com.aliexpress.component.photopickerv2.activity.multi.c
    public final IPickerPresenter I2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1483324267") ? (IPickerPresenter) iSurgeon.surgeon$dispatch("-1483324267", new Object[]{this}) : this.s;
    }

    @Override // com.aliexpress.component.photopickerv2.activity.multi.c
    public final BaseSelectConfig J2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1938229712") ? (BaseSelectConfig) iSurgeon.surgeon$dispatch("1938229712", new Object[]{this}) : this.r;
    }

    @Override // com.aliexpress.component.photopickerv2.activity.multi.c
    public final ud0.b K2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-901278028") ? (ud0.b) iSurgeon.surgeon$dispatch("-901278028", new Object[]{this}) : this.t;
    }

    @Override // com.aliexpress.component.photopickerv2.activity.multi.c
    public final void P2(ImageSet imageSet) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1542042108")) {
            iSurgeon.surgeon$dispatch("-1542042108", new Object[]{this, imageSet});
            return;
        }
        this.h = imageSet.imageItems;
        G2(imageSet);
        this.n.s(this.h);
    }

    @Override // com.aliexpress.component.photopickerv2.activity.multi.c
    public final void S2(@Nullable ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1190386353")) {
            iSurgeon.surgeon$dispatch("1190386353", new Object[]{this, arrayList});
            return;
        }
        if (arrayList.size() == 0 || (arrayList.size() == 1 && ((ImageSet) arrayList.get(0)).count == 0)) {
            b3(getString(2131890200));
            return;
        }
        this.g = arrayList;
        this.l.q(arrayList);
        g3(0, false);
    }

    @Override // com.aliexpress.component.photopickerv2.activity.multi.c
    public final void U2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-882561582")) {
            iSurgeon.surgeon$dispatch("-882561582", new Object[]{this});
            return;
        }
        IPickerPresenter iPickerPresenter = this.s;
        if (iPickerPresenter != null) {
            Activity activityL2 = L2();
            MultiSelectConfig multiSelectConfig = this.r;
            ArrayList<ImageItem> arrayList = this.a;
            if (iPickerPresenter.interceptPickerCompleteClick(activityL2, arrayList, multiSelectConfig) || this.y == null) {
                return;
            }
            Iterator<ImageItem> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().isOriginalImage = id0.a.a;
            }
            this.y.onImagePickComplete(arrayList);
        }
    }

    @Override // com.aliexpress.component.photopickerv2.activity.multi.c
    public final void Z2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1502629332")) {
            iSurgeon.surgeon$dispatch("-1502629332", new Object[]{this});
            return;
        }
        View view = this.w;
        if (view == null || getContext() == null || !(view instanceof RelativeLayout)) {
            return;
        }
        if (this.A == null) {
            this.A = LayoutInflater.from(getContext()).inflate(2131559667, (ViewGroup) null);
        }
        ((Button) this.A.findViewById(2131362423)).setOnClickListener(new c());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        this.A.setLayoutParams(layoutParams);
        ((RelativeLayout) view).addView(this.A);
        this.B = true;
        i.f("select_photo_page_blank", "EmptySelectPage", (Map) null);
    }

    public final void c3(int i, boolean z) {
        ArrayList<ImageItem> arrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "300796619")) {
            iSurgeon.surgeon$dispatch("300796619", new Object[]{this, Boolean.valueOf(z), Integer.valueOf(i)});
        } else if (z || !((arrayList = this.a) == null || arrayList.size() == 0)) {
            MultiImagePreviewActivity.intent(getActivity(), z ? this.o : null, this.a, this.r, this.s, i, new b());
        }
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1330414384")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1330414384", new Object[]{this})).booleanValue();
        }
        RecyclerView recyclerView = this.m;
        if (recyclerView != null && recyclerView.getVisibility() == 0) {
            j3();
            return true;
        }
        IPickerPresenter iPickerPresenter = this.s;
        if (iPickerPresenter != null && iPickerPresenter.interceptPickerCancel(L2(), this.a)) {
            return true;
        }
        e.b(this.y, PickerError.CANCEL.getCode());
        return false;
    }

    public final void d3(@NonNull ImageItem imageItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "111952863")) {
            iSurgeon.surgeon$dispatch("111952863", new Object[]{this, imageItem});
            return;
        }
        if (this.r.getSelectMode() == 0) {
            T2(imageItem);
            return;
        }
        E2(this.g, this.h, imageItem);
        this.n.s(this.h);
        this.l.q(this.g);
        A(imageItem, 0);
    }

    public final void e3(ImageSet imageSet) {
        ArrayList<ImageItem> arrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-501076206")) {
            iSurgeon.surgeon$dispatch("-501076206", new Object[]{this, imageSet});
            return;
        }
        if (imageSet == null || (arrayList = imageSet.imageItems) == null || arrayList.size() <= 0 || this.g.contains(imageSet)) {
            return;
        }
        this.g.add(1, imageSet);
        this.l.q(this.g);
    }

    public final void f3(ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "120247112")) {
            iSurgeon.surgeon$dispatch("120247112", new Object[]{this, arrayList});
            return;
        }
        ArrayList<ImageItem> arrayList2 = this.a;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        this.n.s(this.h);
        this.x.J2(IOnUpdateStatusForEachSource$CHOOSE_SOURCE.LOCAL_ROLL, arrayList.size() > 0 ? ((ImageItem) arrayList.get(0)).isVideo() : false);
        W2();
    }

    public final void g3(int i, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1300946854")) {
            iSurgeon.surgeon$dispatch("-1300946854", new Object[]{this, Integer.valueOf(i), Boolean.valueOf(z)});
            return;
        }
        this.o = (ImageSet) this.g.get(i);
        if (z) {
            j3();
        }
        Iterator it = this.g.iterator();
        while (it.hasNext()) {
            ((ImageSet) it.next()).isSelected = false;
        }
        this.o.isSelected = true;
        this.l.notifyDataSetChanged();
        if (this.o.isAllMedia()) {
            if (this.r.isShowCameraInAllMedia()) {
                this.r.setShowCamera(true);
            }
        } else if (this.r.isShowCameraInAllMedia()) {
            this.r.setShowCamera(false);
        }
        Q2(this.o);
    }

    @Override // ld0.h.b
    public final void h2(int i, @NonNull ImageItem imageItem, int i2) {
        a aVar;
        ImageItem imageItem2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1762515118")) {
            iSurgeon.surgeon$dispatch("-1762515118", new Object[]{this, imageItem, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        if (this.r.isShowCamera()) {
            i--;
        }
        if (i >= 0 || !this.r.isShowCamera()) {
            if (!N2(i2, false)) {
                this.i.setTag(imageItem);
                if (this.n.p()) {
                    aVar = this;
                    imageItem2 = imageItem;
                } else {
                    aVar = this;
                    imageItem2 = imageItem;
                    if (this.s.interceptItemClick(L2(), imageItem2, this.a, this.h, this.r, this.n, false, aVar)) {
                        return;
                    }
                }
                if (imageItem2.isVideo() && aVar.r.isVideoSinglePickAndAutoComplete()) {
                    T2(imageItem2);
                    return;
                }
                if (aVar.r.getMaxCount() <= 1 && aVar.r.isSinglePickAutoComplete()) {
                    T2(imageItem2);
                    return;
                }
                if (imageItem2.isVideo() && !aVar.r.isCanPreviewVideo()) {
                    b3(getActivity().getString(2131890199));
                } else if (aVar.r.isPreview()) {
                    c3(i, true);
                }
            }
        } else if (!this.s.interceptCameraClick(L2(), this)) {
            F2();
        }
    }

    public final void h3(@NonNull OnImagePickCompleteListener2 onImagePickCompleteListener2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1774850706")) {
            iSurgeon.surgeon$dispatch("-1774850706", new Object[]{this, onImagePickCompleteListener2});
        } else {
            this.y = onImagePickCompleteListener2;
        }
    }

    public final void i3(PhotoPickerHomeFragment photoPickerHomeFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2077943527")) {
            iSurgeon.surgeon$dispatch("-2077943527", new Object[]{this, photoPickerHomeFragment});
        } else {
            this.x = photoPickerHomeFragment;
        }
    }

    public final void j3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2123261630")) {
            iSurgeon.surgeon$dispatch("-2123261630", new Object[]{this});
            return;
        }
        if (this.m.getVisibility() == 8) {
            H2(true);
            this.j.setVisibility(0);
            this.m.setVisibility(0);
            this.m.setAnimation(AnimationUtils.loadAnimation(this.u, this.t.g() ? 2130772126 : 2130772121));
            return;
        }
        H2(false);
        this.j.setVisibility(8);
        this.m.setVisibility(8);
        this.m.setAnimation(AnimationUtils.loadAnimation(this.u, this.t.g() ? 2130772125 : 2130772122));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-309361773")) {
            iSurgeon.surgeon$dispatch("-309361773", new Object[]{this, view});
        } else if (!V2() && view == this.j) {
            j3();
        }
    }

    @Nullable
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "143691063")) {
            return (View) iSurgeon.surgeon$dispatch("143691063", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        View viewInflate = layoutInflater.inflate(2131560469, viewGroup, false);
        this.w = viewInflate;
        return viewInflate;
    }

    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1697953453")) {
            iSurgeon.surgeon$dispatch("1697953453", new Object[]{this});
            return;
        }
        this.t.l(null);
        this.t = null;
        this.s = null;
        super.onDestroy();
    }

    public final void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "266755190")) {
            iSurgeon.surgeon$dispatch("266755190", new Object[]{this});
            return;
        }
        super.onResume();
        if (this.B && getActivity() != null && ContextCompat.a(getActivity(), "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1738913841")) {
                iSurgeon2.surgeon$dispatch("1738913841", new Object[]{this});
            } else {
                View view = this.w;
                View view2 = this.A;
                if (view2 != null) {
                    try {
                        ((RelativeLayout) view).removeView(view2);
                        this.B = false;
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
            R2();
        }
    }

    public final void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1087836230")) {
            iSurgeon.surgeon$dispatch("1087836230", new Object[]{this, view, bundle});
            return;
        }
        super.onViewCreated(view, bundle);
        this.u = getActivity();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-79459712")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-79459712", new Object[]{this})).booleanValue();
        } else {
            Bundle arguments = getArguments();
            if (arguments != null) {
                this.r = (MultiSelectConfig) arguments.getSerializable("MultiSelectConfig");
                IPickerPresenter iPickerPresenter = (IPickerPresenter) arguments.getSerializable("IPickerPresenter");
                this.s = iPickerPresenter;
                if (iPickerPresenter == null) {
                    e.b(this.y, PickerError.PRESENTER_NOT_FOUND.getCode());
                } else if (this.r == null) {
                    e.b(this.y, PickerError.SELECT_CONFIG_NOT_FOUND.getCode());
                } else {
                    zBooleanValue = true;
                }
                zBooleanValue = false;
            } else {
                zBooleanValue = false;
            }
        }
        if (zBooleanValue) {
            id0.a.a = this.r.isDefaultOriginal();
            this.t = this.s.getUiConfig(L2());
            Y2();
            ISurgeon iSurgeon3 = $surgeonFlag;
            boolean zSupport = InstrumentAPI.support(iSurgeon3, "-888116700");
            ArrayList<ImageItem> arrayList = this.a;
            if (zSupport) {
                iSurgeon3.surgeon$dispatch("-888116700", new Object[]{this});
            } else {
                this.j = this.w.findViewById(2131368235);
                this.i = this.w.findViewById(2131364958);
                this.m = this.w.findViewById(2131364960);
                TextView textView = (TextView) this.w.findViewById(2131368054);
                this.k = textView;
                textView.setVisibility(8);
                this.p = (FrameLayout) this.w.findViewById(2131366814);
                this.q = (FrameLayout) this.w.findViewById(2131362361);
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-599189586")) {
                    iSurgeon4.surgeon$dispatch("-599189586", new Object[]{this});
                } else {
                    this.m.setLayoutManager(new LinearLayoutManager(getActivity()));
                    IPickerPresenter iPickerPresenter2 = this.s;
                    ud0.b bVar = this.t;
                    d dVar = new d();
                    dVar.a = new ArrayList();
                    dVar.b = iPickerPresenter2;
                    dVar.c = bVar;
                    this.l = dVar;
                    this.m.setAdapter(dVar);
                    this.l.q(this.g);
                    h hVar = new h(arrayList, new ArrayList(), this.r, this.s);
                    this.n = hVar;
                    hVar.setHasStableIds(true);
                    this.n.t(this);
                    this.v = new GridLayoutManager(this.u, this.r.getColumnCount());
                    if (this.i.getItemAnimator() instanceof SimpleItemAnimator) {
                        this.i.getItemAnimator().setSupportsChangeAnimations(false);
                        this.i.getItemAnimator().setChangeDuration(0L);
                    }
                    this.i.setLayoutManager(this.v);
                    this.i.setAdapter(this.n);
                }
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "-878334978")) {
                    iSurgeon5.surgeon$dispatch("-878334978", new Object[]{this});
                } else {
                    this.i.setBackgroundColor(this.t.c());
                    this.c = M2(this.p, true, this.t);
                    this.d = M2(this.q, false, this.t);
                    X2(this.m, this.j);
                }
                ISurgeon iSurgeon6 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon6, "-2029045262")) {
                    iSurgeon6.surgeon$dispatch("-2029045262", new Object[]{this});
                } else {
                    this.j.setOnClickListener(this);
                    this.i.addOnScrollListener(this.z);
                    this.l.s(new com.aliexpress.component.photopickerv2.activity.multi.b(this));
                }
                W2();
            }
            if (this.r.getLastImageList() != null) {
                arrayList.addAll(this.r.getLastImageList());
            }
            R2();
            W2();
        }
    }

    public final void refreshData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1129836125")) {
            iSurgeon.surgeon$dispatch("-1129836125", new Object[]{this});
        } else {
            this.n.notifyDataSetChanged();
        }
    }
}
