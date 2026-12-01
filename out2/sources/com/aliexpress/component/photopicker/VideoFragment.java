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
import com.alibaba.aliexpresshd.home.manager.q0;
import com.alibaba.aliexpresshd.home.manager.r0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.service.utils.permission.AfterPermissionGranted;
import java.io.PrintStream;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class VideoFragment extends AEBasicFragment implements f61.b.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public RelativeLayout C;
    public long E;
    public View G;
    public hd0.a K;
    public LinearLayout L;
    public TextView M;
    public LinearLayout N;
    public TextView O;
    public View P;
    public int e;
    public d f;
    public GridView g;
    public h i;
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
    public int A = -1;
    public boolean B = false;
    public i D = null;
    public boolean F = false;
    public int H = -1;
    public final ArrayList<i> I = new ArrayList<>();
    public final ArrayList J = new ArrayList();
    public boolean Q = false;
    public final a R = new a();

    public class a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            i iVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "153214123")) {
                iSurgeon.surgeon$dispatch("153214123", new Object[]{this, view});
                return;
            }
            int id = view.getId();
            VideoFragment videoFragment = VideoFragment.this;
            if (id == 2131364815) {
                ArrayList<String> arrayList = videoFragment.h;
                if (arrayList != null && arrayList.size() > 0 && (iVar = videoFragment.D) != null) {
                    long jB = ug0.j.b(iVar.d);
                    long j = videoFragment.E;
                    if (jB > j) {
                        VideoFragment.F2(videoFragment, MessageFormat.format(videoFragment.getString(2131890686), Long.valueOf(ug0.j.a(j))));
                        return;
                    }
                }
                j jVar = videoFragment.j;
                if (jVar != null) {
                    jVar.onSavePhoto(videoFragment.A, videoFragment.h);
                    videoFragment.L2("done");
                    return;
                }
                return;
            }
            if (id == 2131362407) {
                VideoFragment.G2(videoFragment, 0);
                return;
            }
            if (id == 2131362408) {
                VideoFragment.G2(videoFragment, 1);
                return;
            }
            if (id == 2131362409) {
                VideoFragment.G2(videoFragment, 2);
            } else if (id == 2131362410) {
                VideoFragment.G2(videoFragment, 3);
            } else if (id == 2131362411) {
                VideoFragment.G2(videoFragment, 4);
            }
        }
    }

    public class b implements DialogInterface.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-533717339")) {
                iSurgeon.surgeon$dispatch("-533717339", new Object[]{this, dialogInterface, Integer.valueOf(i)});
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
            if (InstrumentAPI.support(iSurgeon, "1437222118")) {
                iSurgeon.surgeon$dispatch("1437222118", new Object[]{this, dialogInterface, Integer.valueOf(i)});
                return;
            }
            j jVar = VideoFragment.this.j;
            if (jVar != null) {
                jVar.onBack();
            }
        }
    }

    public final class d extends com.alibaba.felin.core.adapter.a<i> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public boolean a;

        public class a {
            public ThumbnailImageView a;
            public ImageView b;
            public TextView c;
        }

        public d(FragmentActivity fragmentActivity) {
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
            if (InstrumentAPI.support(iSurgeon, "1528896621")) {
                iSurgeon.surgeon$dispatch("1528896621", new Object[]{this, Boolean.valueOf(z)});
            } else {
                this.a = z;
                notifyDataSetChanged();
            }
        }

        public final int getCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-436888081")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-436888081", new Object[]{this})).intValue();
            }
            return this.a ? super.getCount() + 1 : super.getCount();
        }

        public final int getItemViewType(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "729376969")) {
                return ((Integer) iSurgeon.surgeon$dispatch("729376969", new Object[]{this, Integer.valueOf(i)})).intValue();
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
            if (InstrumentAPI.support(iSurgeon, "1828516202")) {
                return (View) iSurgeon.surgeon$dispatch("1828516202", new Object[]{this, Integer.valueOf(i), view, viewGroup});
            }
            boolean z = this.a;
            VideoFragment videoFragment = VideoFragment.this;
            if (z && i == 0) {
                if (view != null && (view instanceof AddMoreView)) {
                    return view;
                }
                AddMoreView addMoreView = new AddMoreView(((com.alibaba.felin.core.adapter.a) this).mContext);
                View viewFindViewById = addMoreView.findViewById(2131364571);
                int i2 = videoFragment.e;
                viewFindViewById.setLayoutParams(new FrameLayout.LayoutParams(i2, i2));
                return addMoreView;
            }
            if (z) {
                i--;
            }
            if (view == null || (view instanceof AddMoreView)) {
                aVar = new a();
                view = (ViewGroup) ((com.alibaba.felin.core.adapter.a) this).mInflater.inflate(2131559005, (ViewGroup) null);
                aVar.a = view.findViewById(2131366862);
                aVar.b = (ImageView) view.findViewById(2131364158);
                aVar.c = (TextView) view.findViewById(2131368127);
                ViewGroup.LayoutParams layoutParams = aVar.a.getLayoutParams();
                int i3 = videoFragment.e;
                layoutParams.width = i3 == 0 ? layoutParams.width : i3;
                if (i3 == 0) {
                    i3 = layoutParams.height;
                }
                layoutParams.height = i3;
                view.setTag(aVar);
            } else {
                aVar = (a) view.getTag();
            }
            i iVar = (i) ((com.alibaba.felin.core.adapter.a) this).mData.get(i);
            String str = ((a61.c) iVar).a;
            aVar.a.setVideoCover(true);
            aVar.a.load(str);
            ArrayList<String> arrayList = videoFragment.h;
            if (arrayList == null || !arrayList.contains(str)) {
                aVar.b.setSelected(false);
                iVar.c = false;
            } else {
                aVar.b.setSelected(true);
                iVar.c = true;
            }
            aVar.c.setText(ug0.j.g(iVar.d));
            return view;
        }

        public final int getViewTypeCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2013864078")) {
                return ((Integer) iSurgeon.surgeon$dispatch("2013864078", new Object[]{this})).intValue();
            }
            return 2;
        }
    }

    public static void E2(VideoFragment videoFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1969971036")) {
            iSurgeon.surgeon$dispatch("-1969971036", new Object[]{videoFragment});
            return;
        }
        ArrayList arrayList = videoFragment.J;
        if (arrayList.isEmpty()) {
            return;
        }
        if (videoFragment.K == null) {
            hd0.a aVar = new hd0.a(videoFragment.getActivity());
            videoFragment.K = aVar;
            aVar.setOnDismissListener(new a0(videoFragment));
            videoFragment.K.b(new com.alibaba.global.verifysdk.sms.n(videoFragment, 2));
        }
        videoFragment.K.a(videoFragment.H, arrayList);
        videoFragment.K.c(videoFragment.L);
    }

    public static void F2(VideoFragment videoFragment, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "429609927")) {
            iSurgeon.surgeon$dispatch("429609927", new Object[]{videoFragment, str});
            return;
        }
        Activity activityA = mi.b.c.a();
        if (activityA != null) {
            View viewFindViewById = activityA.findViewById(R.id.content);
            if (viewFindViewById == null) {
                viewFindViewById = activityA.getWindow().getDecorView();
            }
            ej.a.a(-1, viewFindViewById, str);
        }
    }

    public static void G2(VideoFragment videoFragment, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-482451218")) {
            iSurgeon.surgeon$dispatch("-482451218", new Object[]{videoFragment, Integer.valueOf(i)});
            return;
        }
        videoFragment.F = true;
        ArrayList<String> arrayList = videoFragment.h;
        if (arrayList.size() > i && i >= 0) {
            arrayList.remove(i);
            videoFragment.H2();
            videoFragment.L2("RemovePhoto");
        }
    }

    public final void H2() {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1787219711")) {
            iSurgeon.surgeon$dispatch("-1787219711", new Object[]{this});
            return;
        }
        ArrayList<String> arrayList = this.h;
        int size = arrayList.size();
        while (i < 5) {
            String str = i < size ? arrayList.get(i) : null;
            if (i == 0) {
                K2(this.k, str, i);
                S2(this.p, this.u, ug0.m.f(str), i);
            } else if (i == 1) {
                K2(this.l, str, i);
                S2(this.q, this.v, ug0.m.f(str), i);
            } else if (i == 2) {
                K2(this.m, str, i);
                S2(this.r, this.w, ug0.m.f(str), i);
            } else if (i == 3) {
                K2(this.n, str, i);
                S2(this.s, this.x, ug0.m.f(str), i);
            } else if (i == 4) {
                K2(this.o, str, i);
                S2(this.t, this.y, ug0.m.f(str), i);
            }
            i++;
        }
    }

    public final int I2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-270010671")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-270010671", new Object[]{this, str})).intValue();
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

    public final void J2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-794031740")) {
            iSurgeon.surgeon$dispatch("-794031740", new Object[]{this});
            return;
        }
        System.out.println("VideoFragment initLoader called, albumVideosLoader=".concat(this.i == null ? "null" : "exists"));
        try {
            if (this.i != null) {
                if (getLoaderManager().c() == null) {
                    System.out.println("VideoFragment initLoader -> loader is null after first init, skipping");
                    return;
                } else {
                    System.out.println("VideoFragment initLoader -> loader exists, calling restartLoader(0)");
                    getLoaderManager().e(0, this.i);
                    return;
                }
            }
            FragmentActivity activity = getActivity();
            h hVar = new h();
            hVar.a = activity;
            this.i = hVar;
            hVar.d(this);
            System.out.println("VideoFragment initLoader -> first time, calling getLoaderManager().initLoader(0)");
            getLoaderManager().d(0, this.i);
        } catch (Exception e) {
            System.out.println("VideoFragment initLoader exception: " + e.getMessage());
            com.aliexpress.service.utils.l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
        }
    }

    public final void K2(ThumbnailImageView thumbnailImageView, String str, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "870741628")) {
            iSurgeon.surgeon$dispatch("870741628", new Object[]{this, thumbnailImageView, str, Integer.valueOf(i)});
            return;
        }
        if (thumbnailImageView == null) {
            return;
        }
        if (str == null) {
            thumbnailImageView.setImageResource(2131231569);
            return;
        }
        thumbnailImageView.setMask(i < 0);
        thumbnailImageView.setVideoCover(true);
        thumbnailImageView.load(str);
    }

    public final void L2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "245373935")) {
            iSurgeon.surgeon$dispatch("245373935", new Object[]{this, str});
            return;
        }
        try {
            ke.i.F(getPage(), str, new HashMap());
        } catch (Exception e) {
            com.aliexpress.service.utils.l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
        }
    }

    public final void M2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1758730580")) {
            iSurgeon.surgeon$dispatch("-1758730580", new Object[]{this});
            return;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 34 && f61.b.c(getActivity(), new String[]{"android.permission.READ_MEDIA_VISUAL_USER_SELECTED"})) {
            f61.b.b(this, new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"}, SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE);
            return;
        }
        if (i >= 34) {
            f61.b.e(this, "This app need access to your storage so you can pick a video.", SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE, new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"});
        } else if (i == 33) {
            f61.b.e(this, "This app need access to your storage so you can pick a video.", SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE, new String[]{"android.permission.READ_MEDIA_VIDEO"});
        } else {
            f61.b.e(this, "This app need access to your storage so you can pick a video.", SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"});
        }
    }

    public final void N2(int i, int i2, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1707229929")) {
            iSurgeon.surgeon$dispatch("-1707229929", new Object[]{this, Integer.valueOf(i), list, 0});
            return;
        }
        this.A = i;
        if (list != null) {
            ArrayList<String> arrayList = this.h;
            arrayList.clear();
            arrayList.addAll(list);
        }
    }

    public final void O2(ArrayList<i> arrayList) {
        List list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-228159775")) {
            iSurgeon.surgeon$dispatch("-228159775", new Object[]{this, arrayList});
            return;
        }
        PrintStream printStream = System.out;
        StringBuilder sb = new StringBuilder("VideoFragment setVideos called, videos=");
        sb.append("size=" + arrayList.size());
        printStream.println(sb.toString());
        ArrayList arrayList2 = this.J;
        ArrayList<i> arrayList3 = this.I;
        if (arrayList.size() <= 0) {
            if (!f61.b.c(getActivity(), new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}) && !f61.b.c(getActivity(), new String[]{"android.permission.READ_MEDIA_VIDEO"}) && !f61.b.c(getActivity(), new String[]{"android.permission.READ_MEDIA_VISUAL_USER_SELECTED"})) {
                System.out.println("VideoFragment setVideos -> no permission at all, requesting permission");
                M2();
                return;
            }
            System.out.println("VideoFragment setVideos -> has permission but empty videos, clearing UI");
            arrayList3.clear();
            arrayList2.clear();
            this.f.clearItems(false);
            this.f.notifyDataSetChanged();
            return;
        }
        arrayList3.clear();
        for (i iVar : arrayList) {
            if (!com.aliexpress.service.utils.x.c(((a61.c) iVar).a) && iVar.d > 0) {
                arrayList3.add(iVar);
            }
        }
        String string = getString(2131890171);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1861830534")) {
            list = (List) iSurgeon2.surgeon$dispatch("1861830534", new Object[]{this, arrayList3, string});
        } else {
            ArrayList arrayList4 = new ArrayList();
            if (!arrayList3.isEmpty()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (i iVar2 : arrayList3) {
                    List arrayList5 = (List) linkedHashMap.get(Integer.valueOf(((a61.c) iVar2).b));
                    if (arrayList5 == null) {
                        arrayList5 = new ArrayList();
                        linkedHashMap.put(Integer.valueOf(((a61.c) iVar2).b), arrayList5);
                        String strValueOf = iVar2.e;
                        Integer numValueOf = Integer.valueOf(((a61.c) iVar2).b);
                        if (strValueOf == null || strValueOf.isEmpty()) {
                            strValueOf = String.valueOf(((a61.c) iVar2).b);
                        }
                        linkedHashMap2.put(numValueOf, strValueOf);
                    }
                    arrayList5.add(iVar2);
                }
                arrayList4.add(new f(-1, string, arrayList3.size(), ((a61.c) arrayList3.get(0)).a));
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    Integer num = (Integer) entry.getKey();
                    int iIntValue = num.intValue();
                    List list2 = (List) entry.getValue();
                    arrayList4.add(new f(iIntValue, (String) linkedHashMap2.get(num), list2.size(), ((a61.c) ((i) list2.get(0))).a));
                }
            }
            list = arrayList4;
        }
        arrayList2.clear();
        arrayList2.addAll(list);
        Q2(this.H);
    }

    public final void P2(FragmentActivity fragmentActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "593584302")) {
            iSurgeon.surgeon$dispatch("593584302", new Object[]{this, fragmentActivity, Boolean.TRUE});
            return;
        }
        try {
            new AlertDialog.Builder(fragmentActivity).setTitle(2131890564).setMessage(2131890159).setCancelable(false).setNegativeButton(2131889876, new c0(fragmentActivity)).setPositiveButton(2131889825, new b0(fragmentActivity)).show();
        } catch (Exception e) {
            com.aliexpress.service.utils.l.d(((AEBasicFragment) this).TAG, e, new Object[0]);
        }
    }

    public final void Q2(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "738418256")) {
            iSurgeon.surgeon$dispatch("738418256", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        this.H = i;
        String string = getString(2131890171);
        for (f fVar : this.J) {
            if (fVar.a == i) {
                string = fVar.b;
                break;
            }
        }
        TextView textView = this.M;
        if (textView != null) {
            textView.setText(string);
        }
        ArrayList<i> arrayList = new ArrayList();
        ArrayList<i> arrayList2 = this.I;
        if (i == -1) {
            arrayList.addAll(arrayList2);
        } else {
            for (i iVar : arrayList2) {
                if (((a61.c) iVar).b == i) {
                    arrayList.add(iVar);
                }
            }
        }
        this.f.clearItems(false);
        for (i iVar2 : arrayList) {
            ArrayList<String> arrayList3 = this.h;
            if (arrayList3 != null && arrayList3.contains(((a61.c) iVar2).a)) {
                iVar2.c = true;
            }
            this.f.addItem(iVar2);
        }
        this.f.notifyDataSetChanged();
    }

    public final void R2() {
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1706091934")) {
            iSurgeon.surgeon$dispatch("-1706091934", new Object[]{this});
            return;
        }
        if (this.N == null) {
            return;
        }
        if (this.Q) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "371008907")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("371008907", new Object[]{this})).booleanValue();
            } else if (getActivity() == null || System.currentTimeMillis() - getActivity().getSharedPreferences("photo_picker_prefs", 0).getLong("photo_picker_access_banner_dismiss_time", 0L) <= 259200000) {
                zBooleanValue = false;
            }
            if (zBooleanValue) {
                this.N.setVisibility(0);
                return;
            }
        }
        this.N.setVisibility(8);
    }

    public final void S2(Button button, ImageView imageView, boolean z, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2079470317")) {
            iSurgeon.surgeon$dispatch("-2079470317", new Object[]{this, button, imageView, Boolean.valueOf(z), Integer.valueOf(i)});
            return;
        }
        if (button == null || imageView == null) {
            return;
        }
        if (i >= 0) {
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
        if (InstrumentAPI.support(iSurgeon, "2024028957")) {
            iSurgeon.surgeon$dispatch("2024028957", new Object[]{this});
            return;
        }
        boolean zC = f61.b.c(getActivity(), new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"});
        boolean zC2 = f61.b.c(getActivity(), new String[]{"android.permission.READ_MEDIA_VIDEO"});
        boolean zC3 = f61.b.c(getActivity(), new String[]{"android.permission.READ_MEDIA_VISUAL_USER_SELECTED"});
        System.out.println("VideoFragment cameraTask called, hasWrite=" + zC + ", hasReadVideo=" + zC2 + ", hasVisualSelected=" + zC3);
        if (zC || zC2) {
            System.out.println("VideoFragment cameraTask -> full permission, calling initLoader");
            this.Q = false;
            this.f.c(false);
            R2();
            J2();
            return;
        }
        if (!zC3) {
            System.out.println("VideoFragment cameraTask -> no permission, calling requestVideoPermission");
            M2();
            return;
        }
        System.out.println("VideoFragment cameraTask -> partial permission, calling initLoader");
        this.Q = true;
        this.f.c(true);
        R2();
        J2();
    }

    public final void doBack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1285749077")) {
            iSurgeon.surgeon$dispatch("1285749077", new Object[]{this});
            return;
        }
        if (this.F) {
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
        return InstrumentAPI.support(iSurgeon, "-903436434") ? (String) iSurgeon.surgeon$dispatch("-903436434", new Object[]{this}) : "AlbumVideoFragment";
    }

    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1865611010") ? (String) iSurgeon.surgeon$dispatch("1865611010", new Object[]{this}) : "select_video";
    }

    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1151441046") ? (String) iSurgeon.surgeon$dispatch("1151441046", new Object[]{this}) : "10821240";
    }

    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1461191534")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1461191534", new Object[]{this})).booleanValue();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v6, types: [android.widget.ListAdapter, com.aliexpress.component.photopicker.VideoFragment$d] */
    public final void onActivityCreated(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "531600491")) {
            iSurgeon.surgeon$dispatch("531600491", new Object[]{this, bundle});
            return;
        }
        super.onActivityCreated(bundle);
        TextView textView = this.M;
        if (textView != null) {
            textView.setText(2131890171);
        }
        LinearLayout linearLayout = this.L;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new com.aliexpress.android.placeorder.ui.popup.d(this, 1));
        }
        this.j = getActivity();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1123896730")) {
            iSurgeon2.surgeon$dispatch("1123896730", new Object[]{this});
        } else {
            ?? dVar = new d(getActivity());
            this.f = dVar;
            this.g.setAdapter((ListAdapter) dVar);
            this.g.setOnItemClickListener(new z(this));
            Button button = this.p;
            a aVar = this.R;
            button.setOnClickListener(aVar);
            this.q.setOnClickListener(aVar);
            this.r.setOnClickListener(aVar);
            this.s.setOnClickListener(aVar);
            this.t.setOnClickListener(aVar);
            this.z.setOnClickListener(aVar);
            H2();
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-151995761")) {
            iSurgeon3.surgeon$dispatch("-151995761", new Object[]{this});
            return;
        }
        cameraTask();
        H2();
        com.alibaba.felin.core.adapter.a aVar2 = this.f;
        if (aVar2 != null) {
            aVar2.notifyDataSetChanged();
        }
    }

    public final void onCreate(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-38311736")) {
            iSurgeon.surgeon$dispatch("-38311736", new Object[]{this, bundle});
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
            this.B = getArguments().getBoolean(PhotoPickerActivity.IS_CHOOSE_ONE, false);
            this.E = getArguments().getLong(PhotoPickerActivity.VIDEO_TIME_LENGTH, 0L);
        }
    }

    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "928422870")) {
            iSurgeon.surgeon$dispatch("928422870", new Object[]{this, menu, menuInflater});
            return;
        }
        MenuItem menuItemFindItem = menu.findItem(2131365034);
        if (menuItemFindItem != null) {
            menuItemFindItem.setVisible(false);
        }
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-369411652")) {
            return (View) iSurgeon.surgeon$dispatch("-369411652", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        super/*androidx.fragment.app.Fragment*/.onCreateView(layoutInflater, viewGroup, bundle);
        View viewInflate = layoutInflater.inflate(2131559010, (ViewGroup) null);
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
        this.C = (RelativeLayout) viewInflate.findViewById(2131365403);
        this.G = viewInflate.findViewById(2131364367);
        if (this.B) {
            this.C.setVisibility(8);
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
        this.L = (LinearLayout) viewInflate.findViewById(2131364589);
        this.M = (TextView) viewInflate.findViewById(2131367043);
        this.N = (LinearLayout) viewInflate.findViewById(2131364562);
        this.O = (TextView) viewInflate.findViewById(2131366981);
        this.P = viewInflate.findViewById(2131367180);
        this.O.setOnClickListener(new q0(this, 1));
        this.P.setOnClickListener(new r0(this, 2));
        this.G.setOnClickListener(new aw0.e(this, 2));
        if (Build.VERSION.SDK_INT >= 35) {
            View viewFindViewById = viewInflate.findViewById(2131362363);
            g0 g0Var = new g0();
            WeakHashMap weakHashMap = ViewCompat.a;
            ViewCompat.i.u(viewFindViewById, g0Var);
        }
        return viewInflate;
    }

    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "904596563")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("904596563", new Object[]{this, menuItem})).booleanValue();
        }
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        doBack();
        return true;
    }

    public final void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "3390412")) {
            iSurgeon.surgeon$dispatch("3390412", new Object[]{this});
            return;
        }
        super.onPause();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "357584504")) {
            iSurgeon2.surgeon$dispatch("357584504", new Object[]{this});
        }
    }

    public final void onPermissionsDenied(int i, List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1839403023")) {
            iSurgeon.surgeon$dispatch("-1839403023", new Object[]{this, Integer.valueOf(i), list});
            return;
        }
        System.out.println("VideoFragment onPermissionsDenied requestCode=" + i + ", perms=" + list);
        if (i != 123) {
            return;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 33) {
            if (f61.b.f(this, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                return;
            }
            P2(getActivity());
        } else if (i2 >= 34 && f61.b.c(getActivity(), new String[]{"android.permission.READ_MEDIA_VISUAL_USER_SELECTED"})) {
            this.Q = true;
            this.f.c(true);
            J2();
        } else if (i2 >= 34 && !f61.b.f(this, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED")) {
            P2(getActivity());
        } else if (f61.b.f(this, "android.permission.READ_MEDIA_VIDEO")) {
            finishActivity();
        } else {
            P2(getActivity());
        }
    }

    public final void onPermissionsGranted(int i, List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-486571901")) {
            iSurgeon.surgeon$dispatch("-486571901", new Object[]{this, Integer.valueOf(i), list});
            return;
        }
        System.out.println("VideoFragment onPermissionsGranted requestCode=" + i + ", perms=" + list);
    }

    public final void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-234214176")) {
            iSurgeon.surgeon$dispatch("-234214176", new Object[]{this, Integer.valueOf(i), strArr, iArr});
            return;
        }
        PrintStream printStream = System.out;
        StringBuilder sbA = androidx.core.app.q.a(i, "VideoFragment onRequestPermissionsResult requestCode=", ", permissions=");
        sbA.append(Arrays.toString(strArr));
        sbA.append(", grantResults=");
        sbA.append(Arrays.toString(iArr));
        printStream.println(sbA.toString());
        super/*androidx.fragment.app.Fragment*/.onRequestPermissionsResult(i, strArr, iArr);
        f61.b.d(i, strArr, iArr, this);
    }

    public final void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1752889275")) {
            iSurgeon.surgeon$dispatch("1752889275", new Object[]{this});
        } else {
            super.onResume();
        }
    }
}
