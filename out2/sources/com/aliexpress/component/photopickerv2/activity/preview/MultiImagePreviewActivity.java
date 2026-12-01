package com.aliexpress.component.photopickerv2.activity.preview;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.n0;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopickerv2.activity.multi.MultiImagePickerActivity;
import com.aliexpress.component.photopickerv2.bean.ImageItem;
import com.aliexpress.component.photopickerv2.bean.ImageSet;
import com.aliexpress.component.photopickerv2.bean.selectconfig.MultiSelectConfig;
import com.aliexpress.component.photopickerv2.data.ProgressSceneEnum;
import com.aliexpress.component.photopickerv2.presenter.IPickerPresenter;
import com.aliexpress.component.photopickerv2.views.base.PreviewControllerView;
import com.aliexpress.framework.base.AEBasicActivity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class MultiImagePreviewActivity extends AEBasicActivity implements od0.c.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String INTENT_KEY_SELECT_LIST = "selectList";
    static ImageSet currentImageSet;
    public ViewPager a;
    public ArrayList<ImageItem> b;
    public ArrayList<ImageItem> c;
    public int d = 0;
    public MultiSelectConfig e;
    public IPickerPresenter f;
    public ud0.b g;
    public WeakReference<Activity> h;
    public DialogInterface i;
    public PreviewControllerView j;

    public static final class a implements rd0.a.InterfaceC0194a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ c a;

        public a(c cVar) {
            this.a = cVar;
        }

        @Override // rd0.a.InterfaceC0194a
        public final void a(int i, Intent intent) {
            ArrayList<ImageItem> arrayList;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1606074166")) {
                iSurgeon.surgeon$dispatch("1606074166", new Object[]{this, Integer.valueOf(i), intent});
            } else {
                if (intent == null || !intent.hasExtra("pickerResult") || (arrayList = (ArrayList) intent.getSerializableExtra("pickerResult")) == null) {
                    return;
                }
                ((com.aliexpress.component.photopickerv2.activity.multi.a.b) this.a).a(arrayList, i == 0);
            }
        }
    }

    public class b implements ViewPager.h {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public final void onPageScrollStateChanged(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-665597010")) {
                iSurgeon.surgeon$dispatch("-665597010", new Object[]{this, Integer.valueOf(i)});
            }
        }

        public final void onPageScrolled(int i, float f, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1001383501")) {
                iSurgeon.surgeon$dispatch("1001383501", new Object[]{this, Integer.valueOf(i), Float.valueOf(f), Integer.valueOf(i2)});
            }
        }

        public final void onPageSelected(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "501206137")) {
                iSurgeon.surgeon$dispatch("501206137", new Object[]{this, Integer.valueOf(i)});
                return;
            }
            MultiImagePreviewActivity multiImagePreviewActivity = MultiImagePreviewActivity.this;
            multiImagePreviewActivity.d = i;
            multiImagePreviewActivity.j.onPageSelected(multiImagePreviewActivity.d, (ImageItem) multiImagePreviewActivity.c.get(multiImagePreviewActivity.d), multiImagePreviewActivity.c.size());
        }
    }

    public interface c {
    }

    public static class d extends Fragment {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public ImageItem a;

        public static d E2(ImageItem imageItem) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1358503010")) {
                return (d) iSurgeon.surgeon$dispatch("1358503010", new Object[]{imageItem});
            }
            d dVar = new d();
            Bundle bundle = new Bundle();
            bundle.putSerializable("key_url", imageItem);
            dVar.setArguments(bundle);
            return dVar;
        }

        public final void onCreate(@Nullable Bundle bundle) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "182805561")) {
                iSurgeon.surgeon$dispatch("182805561", new Object[]{this, bundle});
                return;
            }
            super.onCreate(bundle);
            Bundle arguments = getArguments();
            if (arguments == null) {
                return;
            }
            this.a = (ImageItem) arguments.getSerializable("key_url");
        }

        @Nullable
        public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1671076437")) {
                return (View) iSurgeon.surgeon$dispatch("-1671076437", new Object[]{this, layoutInflater, viewGroup, bundle});
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            PreviewControllerView controllerView = InstrumentAPI.support(iSurgeon2, "-35365010") ? (PreviewControllerView) iSurgeon2.surgeon$dispatch("-35365010", new Object[]{this}) : getActivity().getControllerView();
            ImageItem imageItem = this.a;
            ISurgeon iSurgeon3 = $surgeonFlag;
            return controllerView.getItemView(this, imageItem, InstrumentAPI.support(iSurgeon3, "-484165367") ? (IPickerPresenter) iSurgeon3.surgeon$dispatch("-484165367", new Object[]{this}) : getActivity().getPresenter());
        }
    }

    public static class e extends n0 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public ArrayList<ImageItem> g;

        @NonNull
        public final Fragment e(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-991143175") ? (Fragment) iSurgeon.surgeon$dispatch("-991143175", new Object[]{this, Integer.valueOf(i)}) : d.E2(this.g.get(i));
        }

        public final int getCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1590719661") ? ((Integer) iSurgeon.surgeon$dispatch("1590719661", new Object[]{this})).intValue() : this.g.size();
        }
    }

    public static void intent(Activity activity, ImageSet imageSet, ArrayList<ImageItem> arrayList, MultiSelectConfig multiSelectConfig, IPickerPresenter iPickerPresenter, int i, c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "190317757")) {
            iSurgeon.surgeon$dispatch("190317757", new Object[]{activity, imageSet, arrayList, multiSelectConfig, iPickerPresenter, Integer.valueOf(i), cVar});
            return;
        }
        if (activity == null || arrayList == null || multiSelectConfig == null || iPickerPresenter == null || cVar == null) {
            return;
        }
        if (imageSet != null) {
            currentImageSet = imageSet.copy();
        }
        Intent intent = new Intent(activity, (Class<?>) MultiImagePreviewActivity.class);
        intent.putExtra(INTENT_KEY_SELECT_LIST, arrayList);
        intent.putExtra("MultiSelectConfig", multiSelectConfig);
        intent.putExtra("IPickerPresenter", iPickerPresenter);
        intent.putExtra(MultiImagePickerActivity.INTENT_KEY_CURRENT_INDEX, i);
        rd0.a.a(activity).b(intent, new a(cVar));
    }

    public void finish() {
        ArrayList<ImageItem> arrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "609674799")) {
            iSurgeon.surgeon$dispatch("609674799", new Object[]{this});
            return;
        }
        super/*com.aliexpress.framework.AlgBaseActivity*/.finish();
        com.aliexpress.component.photopickerv2.activity.e.d(this);
        ImageSet imageSet = currentImageSet;
        if (imageSet == null || (arrayList = imageSet.imageItems) == null) {
            return;
        }
        arrayList.clear();
        currentImageSet = null;
    }

    public PreviewControllerView getControllerView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1622720798") ? (PreviewControllerView) iSurgeon.surgeon$dispatch("-1622720798", new Object[]{this}) : this.j;
    }

    public IPickerPresenter getPresenter() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1347582485") ? (IPickerPresenter) iSurgeon.surgeon$dispatch("1347582485", new Object[]{this}) : this.f;
    }

    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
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
    public final void n(ArrayList<ImageItem> arrayList) {
        ArrayList<ImageItem> arrayList2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "877756144")) {
            iSurgeon.surgeon$dispatch("877756144", new Object[]{this, arrayList});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2053240449")) {
            arrayList2 = (ArrayList) iSurgeon2.surgeon$dispatch("-2053240449", new Object[]{this, arrayList});
        } else if (this.e.isCanPreviewVideo()) {
            ArrayList<ImageItem> arrayList3 = new ArrayList<>(arrayList);
            this.c = arrayList3;
            arrayList2 = arrayList3;
        } else {
            this.c = new ArrayList<>();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            for (ImageItem imageItem : arrayList) {
                if (imageItem.isVideo() || imageItem.isGif()) {
                    i2++;
                } else {
                    this.c.add(imageItem);
                }
                if (i3 == this.d) {
                    i = i3 - i2;
                }
                i3++;
            }
            this.d = i;
            arrayList2 = this.c;
        }
        this.c = arrayList2;
        if (arrayList2 == null || arrayList2.size() == 0) {
            getPresenter().tip(this, getString(2131890192));
            finish();
            return;
        }
        int i4 = this.d;
        if (i4 < 0 || i4 >= this.c.size()) {
            this.d = 0;
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        ArrayList<ImageItem> arrayList4 = this.c;
        e eVar = new e(supportFragmentManager);
        eVar.g = arrayList4;
        if (arrayList4 == null) {
            eVar.g = new ArrayList<>();
        }
        this.a.setAdapter(eVar);
        this.a.setOffscreenPageLimit(1);
        this.a.setCurrentItem(this.d, false);
        this.j.onPageSelected(this.d, this.c.get(this.d), this.c.size());
        this.a.addOnPageChangeListener(new b());
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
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
    public final void o(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1360036928")) {
            iSurgeon.surgeon$dispatch("1360036928", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("pickerResult", this.b);
        setResult(z ? 1433 : 0, intent);
        finish();
    }

    public void onBackPressed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1829857460")) {
            iSurgeon.surgeon$dispatch("-1829857460", new Object[]{this});
        } else {
            o(false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00b7  */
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
    public void onCreate(Bundle bundle) {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "282842797")) {
            iSurgeon.surgeon$dispatch("282842797", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        this.h = new WeakReference<>(this);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "311261049")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("311261049", new Object[]{this})).booleanValue();
        } else if (getIntent() != null && getIntent().hasExtra("MultiSelectConfig") && getIntent().hasExtra("IPickerPresenter")) {
            this.e = (MultiSelectConfig) getIntent().getSerializableExtra("MultiSelectConfig");
            this.f = (IPickerPresenter) getIntent().getSerializableExtra("IPickerPresenter");
            this.d = getIntent().getIntExtra(MultiImagePickerActivity.INTENT_KEY_CURRENT_INDEX, 0);
            ArrayList arrayList = (ArrayList) getIntent().getSerializableExtra(INTENT_KEY_SELECT_LIST);
            if (arrayList == null || this.f == null) {
                zBooleanValue = true;
            } else {
                this.b = new ArrayList<>(arrayList);
                ud0.b uiConfig = this.f.getUiConfig(this.h.get());
                this.g = uiConfig;
                if (uiConfig.d() == null) {
                    Toast.makeText((Context) this, (CharSequence) "You must implete getPickerUiProvider", 0);
                    zBooleanValue = true;
                } else {
                    zBooleanValue = false;
                }
            }
        } else {
            zBooleanValue = true;
        }
        if (zBooleanValue) {
            finish();
            return;
        }
        com.aliexpress.component.photopickerv2.activity.e.a(this);
        setContentView(2131560466);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1365374094")) {
            iSurgeon3.surgeon$dispatch("-1365374094", new Object[]{this});
        } else {
            ViewPager viewPager = (ViewPager) findViewById(2131368501);
            this.a = viewPager;
            viewPager.setBackgroundColor(this.g.e());
            PreviewControllerView previewControllerViewC = this.g.d().c(this.h.get());
            this.j = previewControllerViewC;
            previewControllerViewC.setStatusBar();
            this.j.initData(this.e, this.f, this.g, this.b);
            if (this.j.getCompleteView() != null) {
                this.j.getCompleteView().setOnClickListener(new com.aliexpress.component.photopickerv2.activity.preview.a(this));
            }
            ((FrameLayout) findViewById(2131364956)).addView(this.j, new FrameLayout.LayoutParams(-1, -1));
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1672219866")) {
            iSurgeon4.surgeon$dispatch("1672219866", new Object[]{this});
            return;
        }
        ImageSet imageSet = currentImageSet;
        if (imageSet == null) {
            n(this.b);
            return;
        }
        ArrayList<ImageItem> arrayList2 = imageSet.imageItems;
        if (arrayList2 != null && arrayList2.size() > 0) {
            int size = currentImageSet.imageItems.size();
            ImageSet imageSet2 = currentImageSet;
            if (size >= imageSet2.count) {
                n(imageSet2.imageItems);
                return;
            }
        }
        this.i = getPresenter().showProgressDialog(this, ProgressSceneEnum.loadMediaItem);
        id0.a.d(this, currentImageSet, this.e.getMimeTypes(), this);
    }

    public void onPreviewItemClick(ImageItem imageItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1258126168")) {
            iSurgeon.surgeon$dispatch("-1258126168", new Object[]{this, imageItem});
        } else {
            this.a.setCurrentItem(this.c.indexOf(imageItem), false);
        }
    }

    @Override // od0.c.b
    public void providerMediaItems(ArrayList<ImageItem> arrayList, ImageSet imageSet) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2013908174")) {
            iSurgeon.surgeon$dispatch("-2013908174", new Object[]{this, arrayList, imageSet});
            return;
        }
        DialogInterface dialogInterface = this.i;
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        n(arrayList);
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
