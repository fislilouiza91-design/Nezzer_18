package com.aliexpress.component.photopicker;

import android.R;
import android.app.Activity;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.g0;
import com.alibaba.aliexpress.painter.widget.ThumbnailImageView;
import com.alibaba.felin.optional.dialog.MaterialDialog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.module.onboard.ui.shipto.NewUserShipToFragment;
import com.aliexpress.module.shippingmethod.v2.impl.shippingIntf.ShippingViewEngine;
import com.aliexpress.service.utils.permission.AfterPermissionGranted;
import com.aliexpress.w.library.page.open.OpenWalletActivity;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AlbumFragment extends AEBasicFragment implements f61.b.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public LinearLayout A;
    public RelativeLayout H;
    public View I;
    public hd0.a N;
    public LinearLayout P;
    public TextView Q;
    public View R;
    public LinearLayout S;
    public TextView T;
    public int e;
    public e f;
    public GridView g;
    public g i;
    public j j;
    public ThumbnailImageView k;
    public ThumbnailImageView l;
    public ThumbnailImageView m;
    public ThumbnailImageView n;
    public ThumbnailImageView o;
    public Button p;
    public Button q;
    public Button r;
    public Button s;
    public Button t;
    public ImageView u;
    public ImageView v;
    public ImageView w;
    public ImageView x;
    public ImageView y;
    public LinearLayout z;
    public final int a = 3;
    public final int b = 4;
    public int c = 3;
    public final int d = 6;
    public final ArrayList<String> h = new ArrayList<>();
    public int B = -1;
    public int C = 0;
    public boolean D = false;
    public boolean E = false;
    public boolean F = false;
    public boolean G = false;
    public boolean J = false;
    public final ArrayList<a61.b> K = new ArrayList<>();
    public int L = -1;
    public final ArrayList M = new ArrayList();
    public boolean O = false;
    public final a V = new a();

    public class a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1638479159")) {
                iSurgeon.surgeon$dispatch("1638479159", new Object[]{this, view});
                return;
            }
            int id = view.getId();
            AlbumFragment albumFragment = AlbumFragment.this;
            if (id == 2131364815) {
                j jVar = albumFragment.j;
                if (jVar != null) {
                    jVar.onSavePhoto(albumFragment.B, albumFragment.h);
                    albumFragment.N2("done");
                    return;
                }
                return;
            }
            if (id == 2131364880) {
                j jVar2 = albumFragment.j;
                if (jVar2 != null) {
                    jVar2.onSwitchTakePhoto(albumFragment.B, albumFragment.h, albumFragment.C);
                    albumFragment.N2("switchtotakephoto");
                    return;
                }
                return;
            }
            if (id == 2131362407) {
                AlbumFragment.G2(albumFragment, 0);
                return;
            }
            if (id == 2131362408) {
                AlbumFragment.G2(albumFragment, 1);
                return;
            }
            if (id == 2131362409) {
                AlbumFragment.G2(albumFragment, 2);
            } else if (id == 2131362410) {
                AlbumFragment.G2(albumFragment, 3);
            } else if (id == 2131362411) {
                AlbumFragment.G2(albumFragment, 4);
            }
        }
    }

    public class b implements DialogInterface.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "148053145")) {
                iSurgeon.surgeon$dispatch("148053145", new Object[]{this, dialogInterface, Integer.valueOf(i)});
            }
        }
    }

    public class c implements DialogInterface.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2118992602")) {
                iSurgeon.surgeon$dispatch("2118992602", new Object[]{this, dialogInterface, Integer.valueOf(i)});
                return;
            }
            j jVar = AlbumFragment.this.j;
            if (jVar != null) {
                jVar.onBack();
            }
        }
    }

    public class d implements DialogInterface.OnDismissListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public d() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1053001448")) {
                iSurgeon.surgeon$dispatch("1053001448", new Object[]{this, dialogInterface});
            } else {
                AlbumFragment.this.L2();
            }
        }
    }

    public final class e extends com.alibaba.felin.core.adapter.a<a61.b> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public boolean a;

        public class a {
            public ThumbnailImageView a;
            public ImageView b;
        }

        public e(FragmentActivity fragmentActivity) {
            super(fragmentActivity);
            this.a = false;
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
        public final void c(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1693711623")) {
                iSurgeon.surgeon$dispatch("-1693711623", new Object[]{this, Boolean.valueOf(z)});
            } else {
                this.a = z;
                notifyDataSetChanged();
            }
        }

        public final int getCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "303760355")) {
                return ((Integer) iSurgeon.surgeon$dispatch("303760355", new Object[]{this})).intValue();
            }
            return this.a ? super.getCount() + 1 : super.getCount();
        }

        public final int getItemViewType(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1281123651")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1281123651", new Object[]{this, Integer.valueOf(i)})).intValue();
            }
            return (this.a && i == 0) ? 0 : 1;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final View getView(int i, View view, ViewGroup viewGroup) {
            a aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-796651530")) {
                return (View) iSurgeon.surgeon$dispatch("-796651530", new Object[]{this, Integer.valueOf(i), view, viewGroup});
            }
            boolean z = this.a;
            AlbumFragment albumFragment = AlbumFragment.this;
            if (z && i == 0) {
                if (view != null && (view instanceof AddMoreView)) {
                    return view;
                }
                AddMoreView addMoreView = new AddMoreView(((com.alibaba.felin.core.adapter.a) this).mContext);
                View viewFindViewById = addMoreView.findViewById(2131364571);
                ((TextView) addMoreView.findViewById(2131367002)).setText(albumFragment.getString(2131890172));
                int i2 = albumFragment.e;
                viewFindViewById.setLayoutParams(new FrameLayout.LayoutParams(i2, i2));
                return addMoreView;
            }
            if (z) {
                i--;
            }
            if (view == null || (view instanceof AddMoreView)) {
                aVar = new a();
                view = (ViewGroup) ((com.alibaba.felin.core.adapter.a) this).mInflater.inflate(2131559004, (ViewGroup) null);
                aVar.a = view.findViewById(2131366862);
                aVar.b = (ImageView) view.findViewById(2131364158);
                ViewGroup.LayoutParams layoutParams = aVar.a.getLayoutParams();
                int i3 = albumFragment.e;
                layoutParams.width = i3 == 0 ? layoutParams.width : i3;
                if (i3 == 0) {
                    i3 = layoutParams.height;
                }
                layoutParams.height = i3;
                view.setTag(aVar);
            } else {
                aVar = (a) view.getTag();
            }
            String str = ((a61.c) ((a61.b) ((com.alibaba.felin.core.adapter.a) this).mData.get(i))).a;
            aVar.a.load(str);
            ArrayList<String> arrayList = albumFragment.h;
            if (arrayList == null || !arrayList.contains(str)) {
                aVar.b.setSelected(false);
                return view;
            }
            aVar.b.setSelected(true);
            return view;
        }

        public final int getViewTypeCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "3363458")) {
                return ((Integer) iSurgeon.surgeon$dispatch("3363458", new Object[]{this})).intValue();
            }
            return 2;
        }
    }

    public static void E2(AlbumFragment albumFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1395210904")) {
            iSurgeon.surgeon$dispatch("1395210904", new Object[]{albumFragment});
            return;
        }
        ArrayList arrayList = albumFragment.M;
        if (arrayList.isEmpty()) {
            return;
        }
        if (albumFragment.N == null) {
            hd0.a aVar = new hd0.a(albumFragment.getActivity());
            albumFragment.N = aVar;
            aVar.setOnDismissListener(new com.aliexpress.component.photopicker.c(albumFragment));
            albumFragment.N.b(new androidx.credentials.playservices.i(albumFragment));
        }
        albumFragment.N.a(albumFragment.L, arrayList);
        albumFragment.N.c(albumFragment.S);
    }

    public static void F2(AlbumFragment albumFragment, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1580890693")) {
            iSurgeon.surgeon$dispatch("-1580890693", new Object[]{albumFragment, str});
            return;
        }
        Activity activityA = mi.b.c.a();
        if (activityA != null) {
            View viewFindViewById = activityA.findViewById(R.id.content);
            if (viewFindViewById == null) {
                viewFindViewById = activityA.getWindow().getDecorView();
            }
            ej.a.a(0, viewFindViewById, str);
        }
    }

    public static void G2(AlbumFragment albumFragment, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "12603770")) {
            iSurgeon.surgeon$dispatch("12603770", new Object[]{albumFragment, Integer.valueOf(i)});
            return;
        }
        albumFragment.J = true;
        ArrayList<String> arrayList = albumFragment.h;
        if (arrayList.size() > i && i >= albumFragment.C) {
            arrayList.remove(i);
            albumFragment.H2();
            albumFragment.N2("RemovePhoto");
        }
    }

    public static void R2(FragmentActivity fragmentActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1983103942")) {
            iSurgeon.surgeon$dispatch("-1983103942", new Object[]{fragmentActivity, Boolean.TRUE});
            return;
        }
        try {
            new AlertDialog.Builder(fragmentActivity).setTitle(2131890564).setMessage(2131890159).setCancelable(false).setNegativeButton(2131889876, new com.aliexpress.component.photopicker.e(fragmentActivity)).setPositiveButton(2131889825, new com.aliexpress.component.photopicker.d(fragmentActivity)).show();
        } catch (Exception e2) {
            com.aliexpress.service.utils.l.d(InitSecurityBridge.BLANK_STRING, e2, new Object[0]);
        }
    }

    public final void H2() {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1514221197")) {
            iSurgeon.surgeon$dispatch("1514221197", new Object[]{this});
            return;
        }
        ArrayList<String> arrayList = this.h;
        int size = arrayList.size();
        while (i < 5) {
            String str = i < size ? arrayList.get(i) : null;
            if (i == 0) {
                M2(this.k, str, i);
                V2(this.p, this.u, ug0.m.f(str), i);
            } else if (i == 1) {
                M2(this.l, str, i);
                V2(this.q, this.v, ug0.m.f(str), i);
            } else if (i == 2) {
                M2(this.m, str, i);
                V2(this.r, this.w, ug0.m.f(str), i);
            } else if (i == 3) {
                M2(this.n, str, i);
                V2(this.s, this.x, ug0.m.f(str), i);
            } else if (i == 4) {
                M2(this.o, str, i);
                V2(this.t, this.y, ug0.m.f(str), i);
            }
            i++;
        }
    }

    public final void I2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-333105556")) {
            iSurgeon.surgeon$dispatch("-333105556", new Object[]{this});
        }
    }

    public final void J2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-88551141")) {
            iSurgeon.surgeon$dispatch("-88551141", new Object[]{this});
            return;
        }
        cameraTask();
        H2();
        com.alibaba.felin.core.adapter.a aVar = this.f;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    public final int K2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1828979549")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1828979549", new Object[]{this, str})).intValue();
        }
        ArrayList<String> arrayList = this.h;
        if (arrayList == null || arrayList.size() == 0 || ug0.m.f(str)) {
            return 5;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            if (str.equals(arrayList.get(i))) {
                return i;
            }
        }
        return 5;
    }

    public final void L2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "46705936")) {
            iSurgeon.surgeon$dispatch("46705936", new Object[]{this});
            return;
        }
        System.out.println("AlbumFragment initLoader called, albumImagesLoader=".concat(this.i == null ? "null" : "exists"));
        try {
            if (this.i == null) {
                g gVar = new g(getActivity());
                this.i = gVar;
                gVar.d(this);
                System.out.println("AlbumFragment initLoader -> first time, calling getLoaderManager().initLoader(0)");
                getLoaderManager().d(0, this.i);
                return;
            }
            if (getLoaderManager().c() == null) {
                System.out.println("AlbumFragment initLoader -> loader is null after first init, skipping");
            } else {
                System.out.println("AlbumFragment initLoader -> loader exists, calling restartLoader(0)");
                getLoaderManager().e(0, this.i);
            }
        } catch (Exception e2) {
            System.out.println("AlbumFragment initLoader exception: " + e2.getMessage());
            com.aliexpress.service.utils.l.d(InitSecurityBridge.BLANK_STRING, e2, new Object[0]);
        }
    }

    public final void M2(ThumbnailImageView thumbnailImageView, String str, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "747047024")) {
            iSurgeon.surgeon$dispatch("747047024", new Object[]{this, thumbnailImageView, str, Integer.valueOf(i)});
            return;
        }
        if (thumbnailImageView == null) {
            return;
        }
        if (str == null) {
            thumbnailImageView.setImageResource(2131231569);
        } else {
            thumbnailImageView.setMask(i < this.C);
            thumbnailImageView.load(str);
        }
    }

    public final void N2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-956050205")) {
            iSurgeon.surgeon$dispatch("-956050205", new Object[]{this, str});
            return;
        }
        try {
            ke.i.F(getPage(), str, new HashMap());
        } catch (Exception e2) {
            com.aliexpress.service.utils.l.d(InitSecurityBridge.BLANK_STRING, e2, new Object[0]);
        }
    }

    public final void O2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-542511272")) {
            iSurgeon.surgeon$dispatch("-542511272", new Object[]{this});
            return;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            f61.b.e(this, getString(2131890170), SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE, new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"});
        } else if (i == 33) {
            f61.b.e(this, getString(2131890170), SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE, new String[]{"android.permission.READ_MEDIA_IMAGES"});
        } else {
            f61.b.e(this, getString(2131890170), SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"});
        }
    }

    public final void P2(int i, int i2, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-221964893")) {
            iSurgeon.surgeon$dispatch("-221964893", new Object[]{this, Integer.valueOf(i), list, Integer.valueOf(i2)});
            return;
        }
        this.B = i;
        if (list != null) {
            ArrayList<String> arrayList = this.h;
            arrayList.clear();
            arrayList.addAll(list);
            this.C = i2;
        }
    }

    public final void Q2(ArrayList<a61.b> arrayList) {
        List list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1889966989")) {
            iSurgeon.surgeon$dispatch("1889966989", new Object[]{this, arrayList});
            return;
        }
        PrintStream printStream = System.out;
        StringBuilder sb = new StringBuilder("AlbumFragment setImages called, images=");
        sb.append("size=" + arrayList.size());
        printStream.println(sb.toString());
        ArrayList arrayList2 = this.M;
        ArrayList<a61.b> arrayList3 = this.K;
        if (arrayList.isEmpty()) {
            if (!f61.b.c(getActivity(), new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}) && !f61.b.c(getActivity(), new String[]{"android.permission.READ_MEDIA_IMAGES"}) && !f61.b.c(getActivity(), new String[]{"android.permission.READ_MEDIA_VISUAL_USER_SELECTED"})) {
                System.out.println("AlbumFragment setImages -> no permission at all, requesting permission");
                O2();
                return;
            }
            System.out.println("AlbumFragment setImages -> has permission but empty images, clearing UI");
            arrayList3.clear();
            arrayList2.clear();
            this.f.clearItems(false);
            this.f.notifyDataSetChanged();
            return;
        }
        System.out.println("AlbumFragment setImages -> has images, count=" + arrayList.size() + ", switching to group bucketId=" + this.L);
        arrayList3.clear();
        arrayList3.addAll(arrayList);
        String string = getString(2131890171);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-642652306")) {
            list = (List) iSurgeon2.surgeon$dispatch("-642652306", new Object[]{this, arrayList3, string});
        } else {
            ArrayList arrayList4 = new ArrayList();
            if (!arrayList3.isEmpty()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (a61.b bVar : arrayList3) {
                    List arrayList5 = (List) linkedHashMap.get(Integer.valueOf(((a61.c) bVar).b));
                    if (arrayList5 == null) {
                        arrayList5 = new ArrayList();
                        linkedHashMap.put(Integer.valueOf(((a61.c) bVar).b), arrayList5);
                        String strValueOf = bVar.d;
                        Integer numValueOf = Integer.valueOf(((a61.c) bVar).b);
                        if (strValueOf == null || strValueOf.isEmpty()) {
                            strValueOf = String.valueOf(((a61.c) bVar).b);
                        }
                        linkedHashMap2.put(numValueOf, strValueOf);
                    }
                    arrayList5.add(bVar);
                }
                arrayList4.add(new f(-1, string, arrayList3.size(), ((a61.c) arrayList3.get(0)).a));
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    Integer num = (Integer) entry.getKey();
                    int iIntValue = num.intValue();
                    List list2 = (List) entry.getValue();
                    arrayList4.add(new f(iIntValue, (String) linkedHashMap2.get(num), list2.size(), ((a61.c) ((a61.b) list2.get(0))).a));
                }
            }
            list = arrayList4;
        }
        arrayList2.clear();
        arrayList2.addAll(list);
        S2(this.L);
    }

    public final void S2(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-255108132")) {
            iSurgeon.surgeon$dispatch("-255108132", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        this.L = i;
        String string = getString(2131890171);
        for (f fVar : this.M) {
            if (fVar.a == i) {
                string = fVar.b;
                break;
            }
        }
        TextView textView = this.T;
        if (textView != null) {
            textView.setText(string);
        }
        ArrayList<a61.b> arrayList = new ArrayList();
        ArrayList<a61.b> arrayList2 = this.K;
        if (i == -1) {
            arrayList.addAll(arrayList2);
        } else {
            for (a61.b bVar : arrayList2) {
                if (((a61.c) bVar).b == i) {
                    arrayList.add(bVar);
                }
            }
        }
        this.f.clearItems(false);
        for (a61.b bVar2 : arrayList) {
            ArrayList<String> arrayList3 = this.h;
            if (arrayList3 != null && arrayList3.contains(((a61.c) bVar2).a)) {
                bVar2.c = true;
            }
            this.f.addItem(bVar2);
        }
        this.f.notifyDataSetChanged();
    }

    public final void T2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-657404551")) {
            iSurgeon.surgeon$dispatch("-657404551", new Object[]{this});
            return;
        }
        if (!this.E) {
            L2();
            return;
        }
        if (!this.G) {
            try {
                MaterialDialog.b bVar = new MaterialDialog.b(getContext());
                bVar.a(2131890338);
                bVar.d(2131889876);
                bVar.B = true;
                bVar.H = new d();
                bVar.g();
            } catch (Exception e2) {
                com.aliexpress.service.utils.l.d(((AEBasicFragment) this).TAG, e2, new Object[0]);
            }
        }
        this.G = true;
    }

    public final void U2() {
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "578374742")) {
            iSurgeon.surgeon$dispatch("578374742", new Object[]{this});
            return;
        }
        if (this.P == null) {
            return;
        }
        if (this.O) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-620439785")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-620439785", new Object[]{this})).booleanValue();
            } else if (getActivity() == null || System.currentTimeMillis() - getActivity().getSharedPreferences("photo_picker_prefs", 0).getLong("photo_picker_access_banner_dismiss_time", 0L) <= 259200000) {
                zBooleanValue = false;
            }
            if (zBooleanValue) {
                this.P.setVisibility(0);
                return;
            }
        }
        this.P.setVisibility(8);
    }

    public final void V2(Button button, ImageView imageView, boolean z, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "550711047")) {
            iSurgeon.surgeon$dispatch("550711047", new Object[]{this, button, imageView, Boolean.valueOf(z), Integer.valueOf(i)});
            return;
        }
        if (button == null || imageView == null) {
            return;
        }
        if (i >= this.C) {
            button.setBackgroundResource(2131233642);
            button.setVisibility(z ? 8 : 0);
            imageView.setVisibility(8);
        } else {
            button.setBackgroundResource(2131233643);
            imageView.setVisibility(z ? 8 : 0);
            button.setVisibility(8);
        }
        this.f.notifyDataSetChanged();
    }

    @AfterPermissionGranted(SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE)
    public void cameraTask() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1430200663")) {
            iSurgeon.surgeon$dispatch("-1430200663", new Object[]{this});
            return;
        }
        boolean zC = f61.b.c(getActivity(), new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"});
        boolean zC2 = f61.b.c(getActivity(), new String[]{"android.permission.READ_MEDIA_IMAGES"});
        boolean zC3 = f61.b.c(getActivity(), new String[]{"android.permission.READ_MEDIA_VISUAL_USER_SELECTED"});
        System.out.println("AlbumFragment cameraTask called, hasWrite=" + zC + ", hasReadImages=" + zC2 + ", hasVisualSelected=" + zC3);
        if (zC || zC2) {
            System.out.println("AlbumFragment cameraTask -> full permission, calling try2InitLoader");
            this.O = false;
            this.f.c(false);
            U2();
            T2();
            return;
        }
        if (!zC3) {
            System.out.println("AlbumFragment cameraTask -> no permission, calling requestImagePermission");
            O2();
            return;
        }
        System.out.println("AlbumFragment cameraTask -> partial permission, calling try2InitLoader");
        this.O = true;
        this.f.c(true);
        U2();
        T2();
    }

    public final void doBack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1817658081")) {
            iSurgeon.surgeon$dispatch("1817658081", new Object[]{this});
            return;
        }
        if (this.J) {
            new android.app.AlertDialog.Builder(getActivity()).setMessage(2131887601).setPositiveButton(2131887602, new c()).setNegativeButton(2131887599, new b()).create().show();
            return;
        }
        j jVar = this.j;
        if (jVar != null) {
            jVar.onBack();
        }
    }

    public final String getFragmentName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1727453690") ? (String) iSurgeon.surgeon$dispatch("1727453690", new Object[]{this}) : "AlbumProductFragment";
    }

    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1728809586") ? (String) iSurgeon.surgeon$dispatch("-1728809586", new Object[]{this}) : "AlbumPage";
    }

    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1393552266") ? (String) iSurgeon.surgeon$dispatch("1393552266", new Object[]{this}) : "10821149";
    }

    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "505591686")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("505591686", new Object[]{this})).booleanValue();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v6, types: [android.widget.ListAdapter, com.aliexpress.component.photopicker.AlbumFragment$e] */
    public final void onActivityCreated(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1664376585")) {
            iSurgeon.surgeon$dispatch("-1664376585", new Object[]{this, bundle});
            return;
        }
        super.onActivityCreated(bundle);
        TextView textView = this.T;
        if (textView != null) {
            textView.setText(2131890171);
        }
        LinearLayout linearLayout = this.S;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new av0.r(this, 1));
        }
        this.j = getActivity();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1416960910")) {
            iSurgeon2.surgeon$dispatch("1416960910", new Object[]{this});
        } else {
            ?? eVar = new e(getActivity());
            this.f = eVar;
            this.g.setAdapter((ListAdapter) eVar);
            this.g.setOnItemClickListener(new com.aliexpress.component.photopicker.b(this));
            Button button = this.p;
            a aVar = this.V;
            button.setOnClickListener(aVar);
            this.q.setOnClickListener(aVar);
            this.r.setOnClickListener(aVar);
            this.s.setOnClickListener(aVar);
            this.t.setOnClickListener(aVar);
            this.z.setOnClickListener(aVar);
            this.A.setOnClickListener(aVar);
            H2();
        }
        J2();
    }

    public final void onCreate(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "702336700")) {
            iSurgeon.surgeon$dispatch("702336700", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setHasOptionsMenu(true);
        int iB = wa0.c.b();
        int i = this.a;
        if (iB == 0) {
            this.c = i;
        } else {
            this.c = this.b;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getActivity().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        this.e = g0.a(this.c + 1, this.d, displayMetrics.widthPixels, i);
        if (getArguments() != null) {
            this.D = getArguments().getBoolean(PhotoPickerActivity.IS_CHOOSE_ONE, false);
            this.E = getArguments().getBoolean(PhotoPickerActivity.IS_FROM_PROFILE, false);
            this.F = getArguments().getBoolean(PhotoPickerActivity.ONLY_SELECT_PHOTO, false);
        }
    }

    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "372501194")) {
            iSurgeon.surgeon$dispatch("372501194", new Object[]{this, menu, menuInflater});
            return;
        }
        MenuItem menuItemFindItem = menu.findItem(2131365034);
        if (menuItemFindItem != null) {
            menuItemFindItem.setVisible(false);
        }
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-273419448")) {
            return (View) iSurgeon.surgeon$dispatch("-273419448", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        super/*androidx.fragment.app.Fragment*/.onCreateView(layoutInflater, viewGroup, bundle);
        View viewInflate = layoutInflater.inflate(2131559007, (ViewGroup) null);
        viewInflate.setPadding(0, oi.d.b(getActivity()), 0, 0);
        this.g = (GridView) viewInflate.findViewById(2131363740);
        this.k = viewInflate.findViewById(2131364076);
        this.l = viewInflate.findViewById(2131364077);
        this.m = viewInflate.findViewById(2131364078);
        this.n = viewInflate.findViewById(2131364079);
        this.o = viewInflate.findViewById(2131364080);
        this.p = (Button) viewInflate.findViewById(2131362407);
        this.q = (Button) viewInflate.findViewById(2131362408);
        this.r = (Button) viewInflate.findViewById(2131362409);
        this.s = (Button) viewInflate.findViewById(2131362410);
        this.t = (Button) viewInflate.findViewById(2131362411);
        this.u = (ImageView) viewInflate.findViewById(2131364287);
        this.v = (ImageView) viewInflate.findViewById(2131364288);
        this.w = (ImageView) viewInflate.findViewById(2131364289);
        this.x = (ImageView) viewInflate.findViewById(2131364290);
        this.y = (ImageView) viewInflate.findViewById(2131364291);
        this.z = (LinearLayout) viewInflate.findViewById(2131364815);
        this.A = (LinearLayout) viewInflate.findViewById(2131364880);
        this.H = (RelativeLayout) viewInflate.findViewById(2131365403);
        this.I = viewInflate.findViewById(2131364367);
        if (this.D) {
            this.H.setVisibility(8);
        }
        if (this.F) {
            this.A.setVisibility(8);
        }
        this.p.setVisibility(8);
        this.q.setVisibility(8);
        this.r.setVisibility(8);
        this.s.setVisibility(8);
        this.t.setVisibility(8);
        this.u.setVisibility(8);
        this.v.setVisibility(8);
        this.w.setVisibility(8);
        this.x.setVisibility(8);
        this.y.setVisibility(8);
        this.k.setRoundCorner(true);
        this.l.setRoundCorner(true);
        this.m.setRoundCorner(true);
        this.n.setRoundCorner(true);
        this.o.setRoundCorner(true);
        this.S = (LinearLayout) viewInflate.findViewById(2131364589);
        this.T = (TextView) viewInflate.findViewById(2131367043);
        this.P = (LinearLayout) viewInflate.findViewById(2131364562);
        this.Q = (TextView) viewInflate.findViewById(2131366981);
        this.R = viewInflate.findViewById(2131367180);
        this.Q.setOnClickListener(new av0.d(this, 2));
        this.R.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.component.photopicker.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        AlbumFragment albumFragment = (AlbumFragment) this;
                        if (albumFragment.getActivity() != null) {
                            albumFragment.P.setVisibility(8);
                            albumFragment.getActivity().getSharedPreferences("photo_picker_prefs", 0).edit().putLong("photo_picker_access_banner_dismiss_time", System.currentTimeMillis()).apply();
                            break;
                        }
                        break;
                    case 1:
                        ShippingViewEngine.g((ShippingViewEngine) this, view);
                        break;
                    case 2:
                        OpenWalletActivity.r((OpenWalletActivity) this, view);
                        break;
                    default:
                        NewUserShipToFragment newUserShipToFragment = (NewUserShipToFragment) this;
                        aj1.j.c(newUserShipToFragment.getPage(), "continue_click", newUserShipToFragment.getKvMap());
                        if (newUserShipToFragment.K2()) {
                            newUserShipToFragment.I2();
                        } else if (!newUserShipToFragment.R2()) {
                            newUserShipToFragment.M2();
                        } else {
                            newUserShipToFragment.J2();
                        }
                        break;
                }
            }
        });
        this.I.setOnClickListener(new av0.k(this, 3));
        if (Build.VERSION.SDK_INT >= 35) {
            View viewFindViewById = viewInflate.findViewById(2131362363);
            com.aliexpress.android.aeflash.health.tools.d dVar = new com.aliexpress.android.aeflash.health.tools.d(1);
            WeakHashMap weakHashMap = ViewCompat.a;
            ViewCompat.i.u(viewFindViewById, dVar);
        }
        return viewInflate;
    }

    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "564645087")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("564645087", new Object[]{this, menuItem})).booleanValue();
        }
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        doBack();
        return true;
    }

    public final void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-687299648")) {
            iSurgeon.surgeon$dispatch("-687299648", new Object[]{this});
        } else {
            super.onPause();
            I2();
        }
    }

    public final void onPermissionsDenied(int i, List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "259587197")) {
            iSurgeon.surgeon$dispatch("259587197", new Object[]{this, Integer.valueOf(i), list});
            return;
        }
        System.out.println("AlbumFragment onPermissionsDenied requestCode=" + i + ", perms=" + list);
        if (i != 123) {
            return;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 33) {
            if (f61.b.f(this, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                return;
            }
            R2(getActivity());
        } else if (i2 >= 34 && f61.b.c(getActivity(), new String[]{"android.permission.READ_MEDIA_VISUAL_USER_SELECTED"})) {
            this.O = true;
            this.f.a = true;
            L2();
        } else if (i2 >= 34 && !f61.b.f(this, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED")) {
            R2(getActivity());
        } else if (f61.b.f(this, "android.permission.READ_MEDIA_IMAGES")) {
            finishActivity();
        } else {
            R2(getActivity());
        }
    }

    public final void onPermissionsGranted(int i, List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "157615479")) {
            iSurgeon.surgeon$dispatch("157615479", new Object[]{this, Integer.valueOf(i), list});
            return;
        }
        System.out.println("AlbumFragment onPermissionsGranted requestCode=" + i + ", perms=" + list);
    }

    public final void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "958121836")) {
            iSurgeon.surgeon$dispatch("958121836", new Object[]{this, Integer.valueOf(i), strArr, iArr});
            return;
        }
        PrintStream printStream = System.out;
        StringBuilder sbA = androidx.core.app.q.a(i, "AlbumFragment onRequestPermissionsResult requestCode=", ", permissions=");
        sbA.append(Arrays.toString(strArr));
        sbA.append(", grantResults=");
        sbA.append(Arrays.toString(iArr));
        printStream.println(sbA.toString());
        super/*androidx.fragment.app.Fragment*/.onRequestPermissionsResult(i, strArr, iArr);
        f61.b.d(i, strArr, iArr, this);
    }

    public final void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1816333895")) {
            iSurgeon.surgeon$dispatch("1816333895", new Object[]{this});
        } else {
            super.onResume();
        }
    }
}
