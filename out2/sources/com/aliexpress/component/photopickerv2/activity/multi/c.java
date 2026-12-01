package com.aliexpress.component.photopickerv2.activity.multi;

import android.app.Activity;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopickerv2.bean.ImageItem;
import com.aliexpress.component.photopickerv2.bean.ImageSet;
import com.aliexpress.component.photopickerv2.bean.selectconfig.BaseSelectConfig;
import com.aliexpress.component.photopickerv2.data.OnImagePickCompleteListener;
import com.aliexpress.component.photopickerv2.data.ProgressSceneEnum;
import com.aliexpress.component.photopickerv2.presenter.IPickerPresenter;
import com.aliexpress.component.photopickerv2.views.base.PickerControllerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import ke.i;
import od0.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class c extends Fragment implements od0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public ud0.a b;
    public PickerControllerView c;
    public PickerControllerView d;
    public WeakReference<Activity> e;
    public final ArrayList<ImageItem> a = k.b.a();
    public long f = 0;

    public class a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1013707932")) {
                iSurgeon.surgeon$dispatch("-1013707932", new Object[]{this, view});
                return;
            }
            i.D("select_photo_page", "FakeAuthorizePass");
            c cVar = c.this;
            ud0.a aVar = cVar.b;
            if (aVar != null) {
                aVar.dismiss();
            }
            i.f("select_photo_page", "AuthorizePopup", (Map) null);
            if (cVar.isAdded()) {
                cVar.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 1432);
            }
        }
    }

    public class b implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1271155523")) {
                iSurgeon.surgeon$dispatch("1271155523", new Object[]{this, view});
                return;
            }
            i.D("select_photo_page", "FakeAuthorizeReject");
            c cVar = c.this;
            ud0.a aVar = cVar.b;
            if (aVar != null) {
                aVar.dismiss();
            }
            if (cVar.isAdded()) {
                cVar.Z2();
            }
        }
    }

    /* JADX INFO: renamed from: com.aliexpress.component.photopickerv2.activity.multi.c$c, reason: collision with other inner class name */
    public class DialogInterfaceOnCancelListenerC0094c implements DialogInterface.OnCancelListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public DialogInterfaceOnCancelListenerC0094c() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public final void onCancel(DialogInterface dialogInterface) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1316393714")) {
                iSurgeon.surgeon$dispatch("-1316393714", new Object[]{this, dialogInterface});
            } else {
                dialogInterface.dismiss();
                c.this.Z2();
            }
        }
    }

    public class d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public d() {
        }

        public final void a(ArrayList<ImageSet> arrayList) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "495322580")) {
                iSurgeon.surgeon$dispatch("495322580", new Object[]{this, arrayList});
            } else {
                c.this.S2(arrayList);
            }
        }
    }

    public class e {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ DialogInterface a;
        public final /* synthetic */ ImageSet b;
        public final /* synthetic */ com.aliexpress.component.photopickerv2.activity.multi.a c;

        public e(com.aliexpress.component.photopickerv2.activity.multi.a aVar, DialogInterface dialogInterface, ImageSet imageSet) {
            this.c = aVar;
            this.a = dialogInterface;
            this.b = imageSet;
        }

        public final void a(ArrayList<ImageItem> arrayList) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "168020520")) {
                iSurgeon.surgeon$dispatch("168020520", new Object[]{this, arrayList});
                return;
            }
            DialogInterface dialogInterface = this.a;
            if (dialogInterface != null) {
                dialogInterface.dismiss();
            }
            ImageSet imageSet = this.b;
            imageSet.imageItems = arrayList;
            this.c.P2(imageSet);
        }
    }

    public class f implements od0.c.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ DialogInterface a;
        public final /* synthetic */ ImageSet b;
        public final /* synthetic */ BaseSelectConfig c;
        public final /* synthetic */ com.aliexpress.component.photopickerv2.activity.multi.a d;

        public f(com.aliexpress.component.photopickerv2.activity.multi.a aVar, DialogInterface dialogInterface, ImageSet imageSet, BaseSelectConfig baseSelectConfig) {
            this.d = aVar;
            this.a = dialogInterface;
            this.b = imageSet;
            this.c = baseSelectConfig;
        }

        @Override // od0.c.b
        public final void providerMediaItems(ArrayList<ImageItem> arrayList, ImageSet imageSet) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-279686650")) {
                iSurgeon.surgeon$dispatch("-279686650", new Object[]{this, arrayList, imageSet});
                return;
            }
            DialogInterface dialogInterface = this.a;
            if (dialogInterface != null) {
                dialogInterface.dismiss();
            }
            ImageSet imageSet2 = this.b;
            imageSet2.imageItems = arrayList;
            com.aliexpress.component.photopickerv2.activity.multi.a aVar = this.d;
            aVar.P2(imageSet2);
            BaseSelectConfig baseSelectConfig = this.c;
            if (baseSelectConfig.isShowImage() && baseSelectConfig.isShowVideo()) {
                aVar.e3(imageSet);
            }
        }
    }

    public class g implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ PickerControllerView a;
        public final /* synthetic */ com.aliexpress.component.photopickerv2.activity.multi.a b;

        public g(com.aliexpress.component.photopickerv2.activity.multi.a aVar, PickerControllerView pickerControllerView) {
            this.b = aVar;
            this.a = pickerControllerView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-189429090")) {
                iSurgeon.surgeon$dispatch("-189429090", new Object[]{this, view});
                return;
            }
            PickerControllerView pickerControllerView = this.a;
            View canClickToCompleteView = pickerControllerView.getCanClickToCompleteView();
            com.aliexpress.component.photopickerv2.activity.multi.a aVar = this.b;
            if (view == canClickToCompleteView) {
                aVar.U2();
            } else if (view == pickerControllerView.getCanClickToToggleFolderListView()) {
                aVar.j3();
            } else {
                aVar.c3(0, false);
            }
        }
    }

    public final void E2(@NonNull ArrayList arrayList, @NonNull List list, @NonNull ImageItem imageItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "603819245")) {
            iSurgeon.surgeon$dispatch("603819245", new Object[]{this, arrayList, list, imageItem});
            return;
        }
        list.add(0, imageItem);
        if (arrayList.size() != 0) {
            ((ImageSet) arrayList.get(0)).imageItems = (ArrayList) list;
            ((ImageSet) arrayList.get(0)).cover = imageItem;
            ((ImageSet) arrayList.get(0)).coverPath = imageItem.path;
            ((ImageSet) arrayList.get(0)).count = list.size();
            return;
        }
        ImageSet imageSetAllImageSet = ImageSet.allImageSet(imageItem.isVideo() ? getActivity().getString(2131890184) : getActivity().getString(2131890183));
        imageSetAllImageSet.cover = imageItem;
        imageSetAllImageSet.coverPath = imageItem.path;
        ArrayList<ImageItem> arrayList2 = (ArrayList) list;
        imageSetAllImageSet.imageItems = arrayList2;
        imageSetAllImageSet.count = arrayList2.size();
        arrayList.add(imageSetAllImageSet);
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [com.aliexpress.component.photopickerv2.activity.multi.PBaseLoaderFragment$2] */
    public final void F2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-416992717")) {
            iSurgeon.surgeon$dispatch("-416992717", new Object[]{this});
            return;
        }
        if (!J2().isShowVideo() || J2().isShowImage()) {
            a3();
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1262122188")) {
            iSurgeon2.surgeon$dispatch("-1262122188", new Object[]{this});
            return;
        }
        if (getActivity() == null || O2()) {
            return;
        }
        if (ContextCompat.a(getActivity(), "android.permission.CAMERA") != 0) {
            requestPermissions(new String[]{"android.permission.CAMERA"}, 1431);
        } else {
            id0.a.h(getActivity(), J2().getMaxVideoDuration(), new OnImagePickCompleteListener() { // from class: com.aliexpress.component.photopickerv2.activity.multi.PBaseLoaderFragment$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.aliexpress.component.photopickerv2.data.OnImagePickCompleteListener
                public void onImagePickComplete(ArrayList<ImageItem> arrayList) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-46571382")) {
                        iSurgeon3.surgeon$dispatch("-46571382", new Object[]{this, arrayList});
                    } else {
                        if (arrayList == null || arrayList.size() <= 0 || arrayList.get(0) == null) {
                            return;
                        }
                        ((a) this.this$0).d3(arrayList.get(0));
                    }
                }
            });
        }
    }

    public final void G2(ImageSet imageSet) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-892208771")) {
            iSurgeon.surgeon$dispatch("-892208771", new Object[]{this, imageSet});
            return;
        }
        PickerControllerView pickerControllerView = this.c;
        if (pickerControllerView != null) {
            pickerControllerView.onImageSetSelected(imageSet);
        }
        PickerControllerView pickerControllerView2 = this.d;
        if (pickerControllerView2 != null) {
            pickerControllerView2.onImageSetSelected(imageSet);
        }
    }

    public final void H2(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1691952922")) {
            iSurgeon.surgeon$dispatch("-1691952922", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        PickerControllerView pickerControllerView = this.c;
        if (pickerControllerView != null) {
            pickerControllerView.onTransitImageSet(z);
        }
        PickerControllerView pickerControllerView2 = this.d;
        if (pickerControllerView2 != null) {
            pickerControllerView2.onTransitImageSet(z);
        }
    }

    @NonNull
    public abstract IPickerPresenter I2();

    @NonNull
    public abstract BaseSelectConfig J2();

    @NonNull
    public abstract ud0.b K2();

    public final Activity L2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "376474653")) {
            return (Activity) iSurgeon.surgeon$dispatch("376474653", new Object[]{this});
        }
        if (getActivity() == null) {
            return null;
        }
        if (this.e == null) {
            this.e = new WeakReference<>(getActivity());
        }
        return this.e.get();
    }

    public final PickerControllerView M2(ViewGroup viewGroup, boolean z, ud0.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "759289114")) {
            return (PickerControllerView) iSurgeon.surgeon$dispatch("759289114", new Object[]{this, viewGroup, Boolean.valueOf(z), bVar});
        }
        BaseSelectConfig baseSelectConfigJ2 = J2();
        ud0.c cVarD = bVar.d();
        PickerControllerView pickerControllerViewD = z ? cVarD.d(L2()) : cVarD.a(L2());
        if (pickerControllerViewD != null && pickerControllerViewD.isAddInParent()) {
            viewGroup.addView(pickerControllerViewD, new ViewGroup.LayoutParams(-1, -2));
            if (baseSelectConfigJ2.isShowVideo() && baseSelectConfigJ2.isShowImage()) {
                pickerControllerViewD.setTitle(getString(2131890207));
            } else if (baseSelectConfigJ2.isShowVideo()) {
                pickerControllerViewD.setTitle(getString(2131890209));
            } else {
                pickerControllerViewD.setTitle(getString(2131890208));
            }
            g gVar = new g((com.aliexpress.component.photopickerv2.activity.multi.a) this, pickerControllerViewD);
            if (pickerControllerViewD.getCanClickToCompleteView() != null) {
                pickerControllerViewD.getCanClickToCompleteView().setOnClickListener(gVar);
            }
            if (pickerControllerViewD.getCanClickToToggleFolderListView() != null) {
                pickerControllerViewD.getCanClickToToggleFolderListView().setOnClickListener(gVar);
            }
            if (pickerControllerViewD.getCanClickToIntentPreviewView() != null) {
                pickerControllerViewD.getCanClickToIntentPreviewView().setOnClickListener(gVar);
            }
        }
        return pickerControllerViewD;
    }

    public final boolean N2(int i, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1314088168")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1314088168", new Object[]{this, Integer.valueOf(i), Boolean.valueOf(z)})).booleanValue();
        }
        if (i == 0 || (!z && i == 2)) {
            return false;
        }
        String strB = md0.a.b(getActivity(), i, I2(), J2());
        if (strB.length() > 0) {
            I2().tip(L2(), strB);
        }
        return true;
    }

    public final boolean O2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2082141955")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2082141955", new Object[]{this})).booleanValue();
        }
        if (this.a.size() < J2().getMaxCount()) {
            return false;
        }
        I2().overMaxCountTip(getContext(), J2().getMaxCount());
        return true;
    }

    public abstract void P2(@Nullable ImageSet imageSet);

    public final void Q2(@NonNull ImageSet imageSet) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-993345009")) {
            iSurgeon.surgeon$dispatch("-993345009", new Object[]{this, imageSet});
            return;
        }
        ArrayList<ImageItem> arrayList = imageSet.imageItems;
        if (arrayList != null && arrayList.size() != 0) {
            P2(imageSet);
            return;
        }
        DialogInterface dialogInterfaceShowProgressDialog = (imageSet.isAllMedia() || imageSet.count <= 1000) ? null : I2().showProgressDialog(L2(), ProgressSceneEnum.loadMediaItem);
        BaseSelectConfig baseSelectConfigJ2 = J2();
        com.aliexpress.component.photopickerv2.activity.multi.a aVar = (com.aliexpress.component.photopickerv2.activity.multi.a) this;
        id0.a.e(getActivity(), imageSet, baseSelectConfigJ2.getMimeTypes(), new e(aVar, dialogInterfaceShowProgressDialog, imageSet), new f(aVar, dialogInterfaceShowProgressDialog, imageSet, baseSelectConfigJ2));
    }

    public final void R2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-452799495")) {
            iSurgeon.surgeon$dispatch("-452799495", new Object[]{this});
            return;
        }
        if (getActivity() == null) {
            return;
        }
        if (ContextCompat.a(getActivity(), "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            id0.a.f(getActivity(), J2().getMimeTypes(), new d());
            return;
        }
        if (!ib0.a.c().a("is_first_ugc_storage_permission", true)) {
            Z2();
            return;
        }
        Activity activityL2 = L2();
        a aVar = new a();
        b bVar = new b();
        ud0.a aVar2 = new ud0.a(activityL2, 2131952262);
        aVar2.c = aVar;
        aVar2.d = bVar;
        this.b = aVar2;
        aVar2.setCancelable(true);
        this.b.setOnCancelListener(new DialogInterfaceOnCancelListenerC0094c());
        this.b.show();
        i.f("select_photo_page", "FakeAuthorizePopup", (Map) null);
    }

    public abstract void S2(@Nullable ArrayList arrayList);

    public final void T2(ImageItem imageItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-636600389")) {
            iSurgeon.surgeon$dispatch("-636600389", new Object[]{this, imageItem});
            return;
        }
        ArrayList<ImageItem> arrayList = this.a;
        arrayList.clear();
        arrayList.add(imageItem);
        U2();
    }

    public abstract void U2();

    public final boolean V2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1549486444")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1549486444", new Object[]{this})).booleanValue();
        }
        boolean z = System.currentTimeMillis() - this.f > 300;
        this.f = System.currentTimeMillis();
        return !z;
    }

    public final void W2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "372252741")) {
            iSurgeon.surgeon$dispatch("372252741", new Object[]{this});
            return;
        }
        PickerControllerView pickerControllerView = this.c;
        ArrayList<ImageItem> arrayList = this.a;
        if (pickerControllerView != null) {
            pickerControllerView.refreshCompleteViewState(arrayList, J2());
        }
        PickerControllerView pickerControllerView2 = this.d;
        if (pickerControllerView2 != null) {
            pickerControllerView2.refreshCompleteViewState(arrayList, J2());
        }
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
    public final void X2(RecyclerView recyclerView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-830757946")) {
            iSurgeon.surgeon$dispatch("-830757946", new Object[]{this, recyclerView, view, Boolean.FALSE});
            return;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) recyclerView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) view.getLayoutParams();
        ud0.b bVarK2 = K2();
        int iB = bVarK2.b();
        if (bVarK2.a() == 2) {
            layoutParams.addRule(12, -1);
            layoutParams.bottomMargin = 0;
            layoutParams.topMargin = iB;
        } else {
            layoutParams.addRule(10, -1);
            layoutParams.bottomMargin = iB;
            layoutParams.topMargin = 0;
        }
        recyclerView.setLayoutParams(layoutParams);
        view.setLayoutParams(layoutParams2);
    }

    public final void Y2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "873471299")) {
            iSurgeon.surgeon$dispatch("873471299", new Object[]{this});
            return;
        }
        if (getActivity() != null) {
            if (K2().h() || td0.k.c(getActivity())) {
                td0.k.e(getActivity(), K2().f(), td0.k.d(K2().f()));
            } else {
                td0.k.a(getActivity());
            }
        }
    }

    public void Z2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-124451732")) {
            iSurgeon.surgeon$dispatch("-124451732", new Object[]{this});
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.aliexpress.component.photopickerv2.activity.multi.PBaseLoaderFragment$1] */
    public final void a3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "607187485")) {
            iSurgeon.surgeon$dispatch("607187485", new Object[]{this});
            return;
        }
        if (getActivity() == null || O2()) {
            return;
        }
        if (ContextCompat.a(getActivity(), "android.permission.CAMERA") != 0) {
            requestPermissions(new String[]{"android.permission.CAMERA"}, 1431);
        } else {
            id0.a.g(getActivity(), new OnImagePickCompleteListener() { // from class: com.aliexpress.component.photopickerv2.activity.multi.PBaseLoaderFragment$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.aliexpress.component.photopickerv2.data.OnImagePickCompleteListener
                public void onImagePickComplete(ArrayList<ImageItem> arrayList) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1136775915")) {
                        iSurgeon2.surgeon$dispatch("1136775915", new Object[]{this, arrayList});
                    } else {
                        if (arrayList == null || arrayList.size() <= 0 || arrayList.get(0) == null) {
                            return;
                        }
                        ((a) this.this$0).d3(arrayList.get(0));
                    }
                }
            });
        }
    }

    public final void b3(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "79451191")) {
            iSurgeon.surgeon$dispatch("79451191", new Object[]{this, str});
        } else {
            I2().tip(L2(), str);
        }
    }

    public final void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "980521051")) {
            iSurgeon.surgeon$dispatch("980521051", new Object[]{this, Integer.valueOf(i), strArr, iArr});
            return;
        }
        if (i == 1431) {
            if (iArr.length <= 0 || iArr[0] != 0) {
                td0.i.a(getContext()).f(getString(2131890180));
            } else {
                a3();
            }
        } else if (i == 1432) {
            if (iArr.length <= 0 || iArr[0] != 0) {
                ib0.a.c().u("is_first_ugc_storage_permission", false);
                i.D("select_photo_page", "AuthorizeReject");
                Z2();
            } else {
                i.D("select_photo_page", "AuthorizePass");
                R2();
            }
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }
}
