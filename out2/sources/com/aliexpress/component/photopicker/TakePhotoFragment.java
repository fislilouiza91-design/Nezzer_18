package com.aliexpress.component.photopicker;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.aliexpress.painter.widget.ThumbnailImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.framework.widget.CameraView;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.permission.AfterPermissionGranted;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class TakePhotoFragment extends AEBasicFragment implements f61.b.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public CameraView C;
    public boolean D;
    public RelativeLayout E;
    public RelativeLayout F;
    public View G;
    public ImageView H;
    public ProgressBar I;
    public ImageView J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public final b R;
    public j c;
    public e d;
    public ThumbnailImageView e;
    public ThumbnailImageView f;
    public ThumbnailImageView g;
    public ThumbnailImageView h;
    public ThumbnailImageView i;
    public Button j;
    public Button k;
    public Button l;
    public Button m;
    public Button n;
    public ImageView o;
    public ImageView p;
    public ImageView q;
    public ImageView r;
    public ImageView s;
    public LinearLayout t;
    public LinearLayout u;
    public LinearLayout v;
    public ImageView w;
    public ImageView x;
    public ImageView y;
    public ImageView z;
    public boolean a = false;
    public final ArrayList<String> b = new ArrayList<>();
    public int A = -1;
    public int B = 0;

    public class a implements DialogInterface.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1607789456")) {
                iSurgeon.surgeon$dispatch("1607789456", new Object[]{this, dialogInterface, Integer.valueOf(i)});
                return;
            }
            j jVar = TakePhotoFragment.this.c;
            if (jVar != null) {
                jVar.onBack();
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
            if (InstrumentAPI.support(iSurgeon, "-1124679109")) {
                iSurgeon.surgeon$dispatch("-1124679109", new Object[]{this, view});
                return;
            }
            int id = view.getId();
            TakePhotoFragment takePhotoFragment = TakePhotoFragment.this;
            if (id == 2131364815) {
                j jVar = takePhotoFragment.c;
                if (jVar != null) {
                    jVar.onSavePhoto(takePhotoFragment.A, takePhotoFragment.b);
                    takePhotoFragment.O2("done");
                    return;
                }
                return;
            }
            if (id == 2131364626) {
                if (takePhotoFragment.K) {
                    takePhotoFragment.b.clear();
                }
                j jVar2 = takePhotoFragment.c;
                if (jVar2 != null) {
                    jVar2.onSwitchChoosePhoto(takePhotoFragment.A, takePhotoFragment.b, takePhotoFragment.B);
                    takePhotoFragment.O2("switchtoalbum");
                    return;
                }
                return;
            }
            int i = 8;
            if (id == 2131364880) {
                if (takePhotoFragment.H.getVisibility() == 0) {
                    takePhotoFragment.H.setVisibility(8);
                }
                if (takePhotoFragment.K) {
                    takePhotoFragment.x.setEnabled(false);
                    takePhotoFragment.y.setEnabled(false);
                    takePhotoFragment.u.setEnabled(false);
                    takePhotoFragment.J.setVisibility(8);
                }
                if (takePhotoFragment.M) {
                    takePhotoFragment.I.setVisibility(0);
                }
                TakePhotoFragment.E2(takePhotoFragment);
                takePhotoFragment.O2("TakePhoto");
                return;
            }
            if (id == 2131362407) {
                TakePhotoFragment.F2(takePhotoFragment, 0);
                return;
            }
            if (id == 2131362408) {
                TakePhotoFragment.F2(takePhotoFragment, 1);
                return;
            }
            if (id == 2131362409) {
                TakePhotoFragment.F2(takePhotoFragment, 2);
                return;
            }
            if (id == 2131362410) {
                TakePhotoFragment.F2(takePhotoFragment, 3);
                return;
            }
            if (id == 2131362411) {
                TakePhotoFragment.F2(takePhotoFragment, 4);
                return;
            }
            if (id == 2131364139) {
                takePhotoFragment.doBack();
                return;
            }
            if (id == 2131364142) {
                takePhotoFragment.C.nextMode();
                takePhotoFragment.x.setImageResource(takePhotoFragment.C.getFlashRes());
                takePhotoFragment.S2();
                takePhotoFragment.O2("lightclick");
                return;
            }
            if (id != 2131364145) {
                if (id == 2131364143) {
                    Nav.d(takePhotoFragment.getActivity()).z("http://sale.aliexpress.com/imageSearchTips.htm");
                    takePhotoFragment.T2();
                    return;
                }
                return;
            }
            try {
                takePhotoFragment.C.switchCamera();
                ImageView imageView = takePhotoFragment.x;
                if (!takePhotoFragment.M2()) {
                    i = 0;
                }
                imageView.setVisibility(i);
                takePhotoFragment.R2();
                takePhotoFragment.O2(takePhotoFragment.M2() ? "switchfrontcamera" : "switchdefaultcamera");
            } catch (Exception e) {
                com.aliexpress.service.utils.l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
            }
        }
    }

    public class c implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-783716132")) {
                iSurgeon.surgeon$dispatch("-783716132", new Object[]{this});
            } else {
                TakePhotoFragment.this.C.setVisibility(8);
            }
        }
    }

    public class d implements DialogInterface.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "498627292")) {
                iSurgeon.surgeon$dispatch("498627292", new Object[]{this, dialogInterface, Integer.valueOf(i)});
            }
        }
    }

    public interface e {
        void doTakePhotoPreview(String str);
    }

    public TakePhotoFragment() {
        new Handler();
        this.D = false;
        this.K = false;
        this.L = false;
        this.M = false;
        this.N = false;
        this.O = false;
        this.P = false;
        this.Q = false;
        this.R = new b();
    }

    public static void E2(TakePhotoFragment takePhotoFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-725302872")) {
            iSurgeon.surgeon$dispatch("-725302872", new Object[]{takePhotoFragment});
            return;
        }
        takePhotoFragment.Q = true;
        if (takePhotoFragment.b.size() < 5) {
            takePhotoFragment.C.takeOnePhoto();
        }
    }

    public static void F2(TakePhotoFragment takePhotoFragment, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "170944126")) {
            iSurgeon.surgeon$dispatch("170944126", new Object[]{takePhotoFragment, Integer.valueOf(i)});
            return;
        }
        takePhotoFragment.Q = true;
        ArrayList<String> arrayList = takePhotoFragment.b;
        if (arrayList.size() > i && i >= takePhotoFragment.B) {
            arrayList.remove(i);
            takePhotoFragment.I2();
            takePhotoFragment.O2("RemovePhoto");
        }
    }

    public static void G2(TakePhotoFragment takePhotoFragment, float f, float f2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "351701962")) {
            iSurgeon.surgeon$dispatch("351701962", new Object[]{takePhotoFragment, Float.valueOf(f), Float.valueOf(f2)});
            return;
        }
        if (takePhotoFragment.b.size() >= 5 || takePhotoFragment.D) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) takePhotoFragment.H.getLayoutParams();
        layoutParams.leftMargin = (int) (f - (takePhotoFragment.H.getWidth() / 2));
        layoutParams.topMargin = (int) (f2 - (takePhotoFragment.H.getHeight() / 2));
        takePhotoFragment.H.setLayoutParams(layoutParams);
        takePhotoFragment.H.setVisibility(0);
        takePhotoFragment.H.setImageResource(2131231051);
        takePhotoFragment.D = true;
        takePhotoFragment.C.autofocus(f, f2);
    }

    public final void H2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1266130349")) {
            iSurgeon.surgeon$dispatch("1266130349", new Object[]{this, str});
            return;
        }
        this.b.add(str);
        if (getView() != null) {
            I2();
        }
    }

    public final void I2() {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-939519343")) {
            iSurgeon.surgeon$dispatch("-939519343", new Object[]{this});
            return;
        }
        if (this.K) {
            return;
        }
        ArrayList<String> arrayList = this.b;
        int size = arrayList.size();
        if (size < 5) {
            this.u.setEnabled(true);
            this.I.setVisibility(8);
        } else {
            this.u.setEnabled(false);
        }
        while (i < 5) {
            String str = i < size ? arrayList.get(i) : null;
            if (i == 0) {
                N2(this.e, str, i);
                U2(this.j, this.o, ug0.m.f(str), i);
            } else if (i == 1) {
                N2(this.f, str, i);
                U2(this.k, this.p, ug0.m.f(str), i);
            } else if (i == 2) {
                N2(this.g, str, i);
                U2(this.l, this.q, ug0.m.f(str), i);
            } else if (i == 3) {
                N2(this.h, str, i);
                U2(this.m, this.r, ug0.m.f(str), i);
            } else if (i == 4) {
                N2(this.i, str, i);
                U2(this.n, this.s, ug0.m.f(str), i);
            }
            i++;
        }
    }

    public final void J2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1718947560")) {
            iSurgeon.surgeon$dispatch("1718947560", new Object[]{this});
        } else {
            this.C.releaseCamera();
            post(new c());
        }
    }

    public final void K2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-899413985")) {
            iSurgeon.surgeon$dispatch("-899413985", new Object[]{this});
            return;
        }
        if (!this.a) {
            cameraTask();
        }
        P2();
    }

    public final boolean L2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1343456592")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1343456592", new Object[]{this})).booleanValue();
        }
        boolean zC = f61.b.c(getActivity(), new String[]{"android.permission.CAMERA"});
        if (Build.VERSION.SDK_INT < 33) {
            return zC && f61.b.c(getActivity(), new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"});
        }
        return zC;
    }

    public final boolean M2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2003633294")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2003633294", new Object[]{this})).booleanValue();
        }
        CameraView cameraView = this.C;
        return cameraView != null && cameraView.getFacing() == 1;
    }

    public final void N2(ThumbnailImageView thumbnailImageView, String str, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "123973356")) {
            iSurgeon.surgeon$dispatch("123973356", new Object[]{this, thumbnailImageView, str, Integer.valueOf(i)});
            return;
        }
        if (thumbnailImageView == null) {
            return;
        }
        if (str == null) {
            thumbnailImageView.setImageResource(2131231569);
        } else {
            thumbnailImageView.setMask(i < this.B);
            thumbnailImageView.load(str);
        }
    }

    public final void O2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-714610593")) {
            iSurgeon.surgeon$dispatch("-714610593", new Object[]{this, str});
            return;
        }
        try {
            ke.i.F(getPage(), str, new HashMap());
        } catch (Exception e2) {
            com.aliexpress.service.utils.l.d(InitSecurityBridge.BLANK_STRING, e2, new Object[0]);
        }
    }

    public final void P2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-992090099")) {
            iSurgeon.surgeon$dispatch("-992090099", new Object[]{this});
            return;
        }
        this.C.setVisibility(0);
        this.J.setVisibility(8);
        this.x.setEnabled(true);
        this.x.setVisibility(M2() ? 8 : 0);
        this.y.setEnabled(true);
        this.u.setEnabled(L2());
        this.I.setVisibility(8);
        if (!this.K) {
            I2();
        }
        this.L = false;
        if (this.K) {
            this.b.clear();
        }
    }

    public final void Q2(int i, int i2, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1309844135")) {
            iSurgeon.surgeon$dispatch("1309844135", new Object[]{this, Integer.valueOf(i), list, Integer.valueOf(i2)});
            return;
        }
        this.A = i;
        if (list != null) {
            ArrayList<String> arrayList = this.b;
            arrayList.clear();
            arrayList.addAll(list);
            this.B = i2;
        }
    }

    public final void R2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1884728553")) {
            iSurgeon.surgeon$dispatch("1884728553", new Object[]{this});
        } else if ((getActivity() instanceof PhotoPickerActivity) && getActivity().isImageSearch) {
            HashMap map = new HashMap();
            map.put("mode", M2() ? "front" : "rear");
            ke.i.F(getPage(), "PhotoMode", map);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004f A[PHI: r1
      0x004f: PHI (r1v4 java.lang.String) = (r1v1 java.lang.String), (r1v2 java.lang.String), (r1v3 java.lang.String) binds: [B:14:0x004d, B:17:0x005e, B:20:0x006e] A[DONT_GENERATE, DONT_INLINE]] */
    public final void S2() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1105720657")) {
            iSurgeon.surgeon$dispatch("1105720657", new Object[]{this});
            return;
        }
        if ((getActivity() instanceof PhotoPickerActivity) && getActivity().isImageSearch) {
            HashMap map = new HashMap();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1552452394")) {
                str = (String) iSurgeon2.surgeon$dispatch("-1552452394", new Object[]{this});
            } else {
                String str2 = "on";
                if ("on".equalsIgnoreCase(this.C.getFlashMode())) {
                    str = str2;
                } else {
                    str2 = "off";
                    if ("off".equalsIgnoreCase(this.C.getFlashMode())) {
                        str = str2;
                    } else {
                        str2 = "auto";
                        if ("auto".equalsIgnoreCase(this.C.getFlashMode())) {
                            str = str2;
                        } else {
                            str = "none";
                        }
                    }
                }
            }
            map.put("mode", str);
            ke.i.F(getPage(), "FlashLampMode", map);
        }
    }

    public final void T2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1476985257")) {
            iSurgeon.surgeon$dispatch("1476985257", new Object[]{this});
        } else if ((getActivity() instanceof PhotoPickerActivity) && getActivity().isImageSearch) {
            ke.i.D(getPage(), "Help");
        }
    }

    public final void U2(Button button, ImageView imageView, boolean z, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1291270781")) {
            iSurgeon.surgeon$dispatch("-1291270781", new Object[]{this, button, imageView, Boolean.valueOf(z), Integer.valueOf(i)});
            return;
        }
        if (button == null || imageView == null) {
            return;
        }
        if (i >= this.B) {
            button.setBackgroundResource(2131233642);
            button.setVisibility(z ? 8 : 0);
            imageView.setVisibility(8);
        } else {
            button.setBackgroundResource(2131233643);
            imageView.setVisibility(z ? 8 : 0);
            button.setVisibility(8);
        }
    }

    @AfterPermissionGranted(SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE)
    public void cameraTask() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1014654125")) {
            iSurgeon.surgeon$dispatch("1014654125", new Object[]{this});
            return;
        }
        boolean zC = f61.b.c(getActivity(), new String[]{"android.permission.CAMERA"});
        boolean zC2 = Build.VERSION.SDK_INT < 33 ? f61.b.c(getActivity(), new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}) : true;
        if (zC && zC2) {
            CameraView cameraView = this.C;
            if (cameraView != null) {
                cameraView.openCamera();
                return;
            }
            return;
        }
        if (!zC && !zC2) {
            f61.b.e(this, getString(2131890169), SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE, new String[]{"android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE"});
        } else if (!zC) {
            f61.b.e(this, getString(2131890174), SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE, new String[]{"android.permission.CAMERA"});
        } else {
            if (zC2) {
                return;
            }
            f61.b.e(this, getString(2131890170), SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"});
        }
    }

    public final void doBack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-55809307")) {
            iSurgeon.surgeon$dispatch("-55809307", new Object[]{this});
            return;
        }
        if (this.Q) {
            new AlertDialog.Builder(getActivity()).setMessage(2131887601).setPositiveButton(2131887602, new a()).setNegativeButton(2131887599, new d()).create().show();
            return;
        }
        j jVar = this.c;
        if (jVar != null) {
            jVar.onBack();
        }
    }

    public final String getFragmentName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "384713982") ? (String) iSurgeon.surgeon$dispatch("384713982", new Object[]{this}) : "TakePhotoFragment";
    }

    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1945707666")) {
            return (String) iSurgeon.surgeon$dispatch("1945707666", new Object[]{this});
        }
        return this.M ? "PhotoSearch" : "TakePhotoPage";
    }

    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-660529914")) {
            return (String) iSurgeon.surgeon$dispatch("-660529914", new Object[]{this});
        }
        return this.M ? "photosearch" : "10821168";
    }

    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1138647298")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1138647298", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void onActivityCreated(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1565387259")) {
            iSurgeon.surgeon$dispatch("1565387259", new Object[]{this, bundle});
            return;
        }
        super.onActivityCreated(bundle);
        this.c = getActivity();
        if (getActivity() instanceof e) {
            this.d = getActivity();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-101951990")) {
            iSurgeon2.surgeon$dispatch("-101951990", new Object[]{this});
        } else {
            Button button = this.j;
            b bVar = this.R;
            button.setOnClickListener(bVar);
            this.k.setOnClickListener(bVar);
            this.l.setOnClickListener(bVar);
            this.m.setOnClickListener(bVar);
            this.n.setOnClickListener(bVar);
            this.t.setOnClickListener(bVar);
            this.u.setOnClickListener(bVar);
            this.v.setOnClickListener(bVar);
            this.y.setOnClickListener(bVar);
            this.z.setOnClickListener(bVar);
            this.x.setOnClickListener(bVar);
            this.w.setOnClickListener(bVar);
            this.C.setOnTakePhotoListener(new p(this));
            this.C.setOnAutoFocusListener(new q(this));
            this.C.setOnTouchListener(new r(this));
            I2();
            this.E.setOnClickListener(new s());
            this.G.setOnClickListener(new t());
            this.F.setOnClickListener(new u());
        }
        K2();
    }

    public final void onConfigurationChanged(Configuration configuration) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2091977206")) {
            iSurgeon.surgeon$dispatch("2091977206", new Object[]{this, configuration});
            return;
        }
        super.onConfigurationChanged(configuration);
        if (this.C == null || getActivity() == null) {
            return;
        }
        this.C.setOrientation(getActivity());
    }

    public final void onCreate(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1880649416")) {
            iSurgeon.surgeon$dispatch("-1880649416", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setHasOptionsMenu(true);
        if (getArguments() != null) {
            this.K = getArguments().getBoolean(PhotoPickerActivity.IS_CHOOSE_ONE, false);
            this.M = getArguments().getBoolean(PhotoPickerActivity.IS_SHOW_QUESTION, false);
            if (this.K) {
                this.N = getArguments().getBoolean(PhotoPickerActivity.IS_TAKE_ONE_PHOTO_SAVE, false);
            }
            this.O = getArguments().getBoolean(PhotoPickerActivity.IS_OPEN_TAKE_PHOTO_PREVIEW, false);
            this.P = getArguments().getBoolean(PhotoPickerActivity.ONLY_TAKE_PHOTO, false);
        }
    }

    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1131089850")) {
            iSurgeon.surgeon$dispatch("-1131089850", new Object[]{this, menu, menuInflater});
        }
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "587590476")) {
            return (View) iSurgeon.surgeon$dispatch("587590476", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        super/*androidx.fragment.app.Fragment*/.onCreateView(layoutInflater, viewGroup, bundle);
        View viewInflate = layoutInflater.inflate(2131559008, (ViewGroup) null);
        this.e = viewInflate.findViewById(2131364076);
        this.f = viewInflate.findViewById(2131364077);
        this.g = viewInflate.findViewById(2131364078);
        this.h = viewInflate.findViewById(2131364079);
        this.i = viewInflate.findViewById(2131364080);
        this.j = (Button) viewInflate.findViewById(2131362407);
        this.k = (Button) viewInflate.findViewById(2131362408);
        this.l = (Button) viewInflate.findViewById(2131362409);
        this.m = (Button) viewInflate.findViewById(2131362410);
        this.n = (Button) viewInflate.findViewById(2131362411);
        this.t = (LinearLayout) viewInflate.findViewById(2131364626);
        this.o = (ImageView) viewInflate.findViewById(2131364287);
        this.p = (ImageView) viewInflate.findViewById(2131364288);
        this.q = (ImageView) viewInflate.findViewById(2131364289);
        this.r = (ImageView) viewInflate.findViewById(2131364290);
        this.s = (ImageView) viewInflate.findViewById(2131364291);
        this.u = (LinearLayout) viewInflate.findViewById(2131364880);
        this.v = (LinearLayout) viewInflate.findViewById(2131364815);
        this.w = (ImageView) viewInflate.findViewById(2131364139);
        this.x = (ImageView) viewInflate.findViewById(2131364142);
        this.y = (ImageView) viewInflate.findViewById(2131364145);
        this.z = (ImageView) viewInflate.findViewById(2131364143);
        this.C = viewInflate.findViewById(2131366601);
        this.E = (RelativeLayout) viewInflate.findViewById(2131365403);
        this.F = (RelativeLayout) viewInflate.findViewById(2131362363);
        this.G = viewInflate.findViewById(2131366891);
        this.G.setPadding(0, oi.d.b(getActivity()), 0, 0);
        this.H = (ImageView) viewInflate.findViewById(2131364104);
        this.J = (ImageView) viewInflate.findViewById(2131364322);
        ProgressBar progressBar = (ProgressBar) viewInflate.findViewById(2131365338);
        this.I = progressBar;
        progressBar.setVisibility(8);
        this.H.setVisibility(4);
        this.j.setVisibility(8);
        this.k.setVisibility(8);
        this.l.setVisibility(8);
        this.m.setVisibility(8);
        this.n.setVisibility(8);
        this.o.setVisibility(8);
        this.p.setVisibility(8);
        this.q.setVisibility(8);
        this.r.setVisibility(8);
        this.s.setVisibility(8);
        this.e.setRoundCorner(true);
        this.f.setRoundCorner(true);
        this.g.setRoundCorner(true);
        this.h.setRoundCorner(true);
        this.i.setRoundCorner(true);
        if (this.K) {
            this.E.setVisibility(8);
        }
        if (this.M) {
            this.v.setVisibility(8);
        }
        if (this.P) {
            this.t.setVisibility(8);
        }
        this.z.setVisibility(this.M ? 0 : 8);
        if (Build.VERSION.SDK_INT >= 35) {
            RelativeLayout relativeLayout = this.F;
            m mVar = new m();
            WeakHashMap weakHashMap = ViewCompat.a;
            ViewCompat.i.u(relativeLayout, mVar);
        }
        return viewInflate;
    }

    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "350409187")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("350409187", new Object[]{this, menuItem})).booleanValue();
        }
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        doBack();
        return true;
    }

    public final void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1364753468")) {
            iSurgeon.surgeon$dispatch("1364753468", new Object[]{this});
        } else {
            super.onPause();
            J2();
        }
    }

    public final void onPermissionsDenied(int i, List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-805616255")) {
            iSurgeon.surgeon$dispatch("-805616255", new Object[]{this, Integer.valueOf(i), list});
            return;
        }
        this.a = true;
        if (i != 123 || getContext() == null || f61.b.c(requireContext(), (String[]) list.toArray(new String[0]))) {
            return;
        }
        FragmentActivity activity = getActivity();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1783114302")) {
            iSurgeon2.surgeon$dispatch("1783114302", new Object[]{this, activity, Boolean.TRUE});
            return;
        }
        try {
            new androidx.appcompat.app.AlertDialog.Builder(activity).setTitle(2131890564).setMessage(2131890158).setCancelable(false).setNegativeButton(2131889876, new o(activity)).setPositiveButton(2131889825, new n(activity)).show();
        } catch (Exception e2) {
            com.aliexpress.service.utils.l.d(((AEBasicFragment) this).TAG, e2, new Object[0]);
        }
    }

    public final void onPermissionsGranted(int i, List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1496046835")) {
            iSurgeon.surgeon$dispatch("1496046835", new Object[]{this, Integer.valueOf(i), list});
        }
    }

    public final void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1568975472")) {
            iSurgeon.surgeon$dispatch("1568975472", new Object[]{this, Integer.valueOf(i), strArr, iArr});
        } else {
            super/*androidx.fragment.app.Fragment*/.onRequestPermissionsResult(i, strArr, iArr);
            f61.b.d(i, strArr, iArr, this);
        }
    }

    public final void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1005471051")) {
            iSurgeon.surgeon$dispatch("1005471051", new Object[]{this});
            return;
        }
        super.onResume();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-146617049")) {
            iSurgeon2.surgeon$dispatch("-146617049", new Object[]{this});
            return;
        }
        if (this.C != null && L2()) {
            this.C.openCamera();
        }
        P2();
    }
}
