package com.aliexpress.component.photopicker;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.MediaScannerConnection;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicFragment;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class TakePhotoPreviewFragment extends AEBasicFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f26494a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f26495b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f26496c = 90.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ImageView f26497d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RelativeLayout f26498e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RelativeLayout f26499f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RelativeLayout f26500g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Bitmap f26501h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Matrix f26502i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a f26503j;

    public interface a {
        void retakePhoto();

        void takePhotoPreviewDone(String str);
    }

    public static void E2(TakePhotoPreviewFragment takePhotoPreviewFragment, String str) {
        takePhotoPreviewFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "743878061")) {
            iSurgeon.surgeon$dispatch("743878061", new Object[]{takePhotoPreviewFragment, str});
            return;
        }
        try {
            ke.i.F(takePhotoPreviewFragment.getPage(), str, new HashMap());
        } catch (Exception e12) {
            com.aliexpress.service.utils.l.d("", e12, new Object[0]);
        }
    }

    public static float F2(TakePhotoPreviewFragment takePhotoPreviewFragment, int i12) {
        takePhotoPreviewFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2091111850") ? ((Float) iSurgeon.surgeon$dispatch("-2091111850", new Object[]{takePhotoPreviewFragment, Integer.valueOf(i12)})).floatValue() : ((0.0f - (takePhotoPreviewFragment.f26496c * i12)) + (i12 * 360)) % 360.0f;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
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
    public static String G2(TakePhotoPreviewFragment takePhotoPreviewFragment, Bitmap bitmap) {
        BufferedOutputStream bufferedOutputStream;
        String absolutePath;
        takePhotoPreviewFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1759132822")) {
            return (String) iSurgeon.surgeon$dispatch("-1759132822", new Object[]{takePhotoPreviewFragment, bitmap});
        }
        BufferedOutputStream bufferedOutputStream2 = null;
        if (bitmap == null || bitmap.isRecycled() || takePhotoPreviewFragment.getHostActivity() == null || takePhotoPreviewFragment.getHostActivity().getExternalCacheDir() == null) {
            com.aliexpress.service.utils.l.c("TakePhotoPreviewFragment", "data can not be null", new Object[0]);
            return null;
        }
        String str = "ae_" + System.currentTimeMillis() + ".jpg";
        File file = new File(takePhotoPreviewFragment.getHostActivity().getExternalCacheDir().getAbsolutePath() + File.separator + Environment.DIRECTORY_PICTURES);
        File file2 = new File(file, str);
        try {
            file.mkdirs();
            bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2));
            try {
                try {
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 100, bufferedOutputStream);
                    bufferedOutputStream.flush();
                    bufferedOutputStream.close();
                    absolutePath = file2.getAbsolutePath();
                    try {
                        bufferedOutputStream.close();
                    } catch (Throwable unused) {
                    }
                } catch (IOException unused2) {
                    file2.toString();
                    if (bufferedOutputStream != null) {
                        try {
                            bufferedOutputStream.close();
                        } catch (Throwable unused3) {
                        }
                    }
                    absolutePath = null;
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedOutputStream2 = bufferedOutputStream;
                if (bufferedOutputStream2 != null) {
                    try {
                        bufferedOutputStream2.close();
                    } catch (Throwable unused4) {
                    }
                }
                throw th;
            }
        } catch (IOException unused5) {
            bufferedOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            if (bufferedOutputStream2 != null) {
                bufferedOutputStream2.close();
            }
            throw th;
        }
        MediaScannerConnection.scanFile(takePhotoPreviewFragment.getContext(), new String[]{file2.toString()}, null, new y());
        return absolutePath;
    }

    public static Bitmap H2(TakePhotoPreviewFragment takePhotoPreviewFragment, Bitmap bitmap) {
        takePhotoPreviewFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2124338433")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("2124338433", new Object[]{takePhotoPreviewFragment, bitmap});
        }
        try {
            return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), takePhotoPreviewFragment.f26502i, false);
        } catch (OutOfMemoryError unused) {
            return null;
        }
    }

    public static TakePhotoPreviewFragment L2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "466095786")) {
            return (TakePhotoPreviewFragment) iSurgeon.surgeon$dispatch("466095786", new Object[]{str});
        }
        TakePhotoPreviewFragment takePhotoPreviewFragment = new TakePhotoPreviewFragment();
        Bundle bundle = new Bundle();
        bundle.putString("ARG_PHOTO_PATH", str);
        takePhotoPreviewFragment.setArguments(bundle);
        return takePhotoPreviewFragment;
    }

    public final void I2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1246098166")) {
            iSurgeon.surgeon$dispatch("1246098166", new Object[]{this});
            return;
        }
        Bitmap bitmap = this.f26501h;
        if (bitmap != null) {
            bitmap.recycle();
            this.f26501h = null;
        }
    }

    public final void J2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1595065014")) {
            iSurgeon.surgeon$dispatch("1595065014", new Object[]{this});
        }
    }

    public final void K2() {
        Bitmap bitmapDecodeFile;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-444805615")) {
            iSurgeon.surgeon$dispatch("-444805615", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1104114392")) {
            iSurgeon2.surgeon$dispatch("1104114392", new Object[]{this});
        } else {
            this.f26501h = null;
            if (!com.aliexpress.service.utils.x.c(this.f26494a)) {
                try {
                    try {
                        bitmapDecodeFile = BitmapFactory.decodeFile(this.f26494a);
                    } catch (OutOfMemoryError unused) {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inSampleSize = 4;
                        bitmapDecodeFile = BitmapFactory.decodeFile(this.f26494a, options);
                    }
                } catch (OutOfMemoryError unused2) {
                    BitmapFactory.Options options2 = new BitmapFactory.Options();
                    options2.inSampleSize = 2;
                    bitmapDecodeFile = BitmapFactory.decodeFile(this.f26494a, options2);
                }
                if (bitmapDecodeFile == null) {
                    com.aliexpress.service.utils.l.c("TakePhotoPreviewFragment", "bitmap decode failed", new Object[0]);
                } else {
                    this.f26501h = bitmapDecodeFile;
                    this.f26497d.setImageBitmap(bitmapDecodeFile);
                    this.f26497d.setScaleType(ImageView.ScaleType.FIT_CENTER);
                }
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1595207493")) {
            iSurgeon3.surgeon$dispatch("1595207493", new Object[]{this});
            return;
        }
        this.f26498e.setOnClickListener(new v(this));
        this.f26500g.setOnClickListener(new w(this));
        this.f26499f.setOnClickListener(new x(this));
    }

    public final void M2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1460607526")) {
            iSurgeon.surgeon$dispatch("-1460607526", new Object[]{this, str});
        } else {
            this.f26494a = str;
        }
    }

    public final void doBack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1187120471")) {
            iSurgeon.surgeon$dispatch("1187120471", new Object[]{this});
            return;
        }
        I2();
        a aVar = this.f26503j;
        if (aVar != null) {
            aVar.retakePhoto();
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment
    public final String getFragmentName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1963928336") ? (String) iSurgeon.surgeon$dispatch("-1963928336", new Object[]{this}) : "TakePhotoPreviewFragment";
    }

    @Override // tf0.b, ke.e
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1467729540") ? (String) iSurgeon.surgeon$dispatch("1467729540", new Object[]{this}) : "TakePhotoPreview";
    }

    @Override // tf0.b, ke.f
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1702017364") ? (String) iSurgeon.surgeon$dispatch("1702017364", new Object[]{this}) : "10821169";
    }

    @Override // tf0.b, ke.e
    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1948362416")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1948362416", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-322752275")) {
            iSurgeon.surgeon$dispatch("-322752275", new Object[]{this, bundle});
            return;
        }
        super.onActivityCreated(bundle);
        if (getActivity() == null || !(getActivity() instanceof a)) {
            return;
        }
        this.f26503j = (a) getActivity();
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment, tf0.b, u51.c, u51.b, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "784552454")) {
            iSurgeon.surgeon$dispatch("784552454", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f26494a = arguments.getString("ARG_PHOTO_PATH", "");
        }
        Matrix matrix = new Matrix();
        this.f26502i = matrix;
        matrix.setRotate(270.0f);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "637054398")) {
            return (View) iSurgeon.surgeon$dispatch("637054398", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        super.onCreateView(layoutInflater, viewGroup, bundle);
        View viewInflate = layoutInflater.inflate(2131559009, (ViewGroup) null);
        this.f26497d = (ImageView) viewInflate.findViewById(2131365863);
        this.f26498e = (RelativeLayout) viewInflate.findViewById(2131366042);
        this.f26499f = (RelativeLayout) viewInflate.findViewById(2131366046);
        this.f26500g = (RelativeLayout) viewInflate.findViewById(2131365942);
        if (Build.VERSION.SDK_INT >= 35) {
            View viewFindViewById = viewInflate.findViewById(2131365907);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "671236733")) {
                iSurgeon2.surgeon$dispatch("671236733", new Object[]{this, viewFindViewById});
            } else if (viewFindViewById != null) {
                try {
                    ah1.c cVar = new ah1.c();
                    WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
                    ViewCompat.i.u(viewFindViewById, cVar);
                } catch (Throwable th2) {
                    com.aliexpress.service.utils.l.d("TakePhotoPreviewFragment", th2, new Object[0]);
                }
            }
        }
        return viewInflate;
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment, tf0.b, u51.c, u51.b, androidx.fragment.app.Fragment
    public final void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1240870922")) {
            iSurgeon.surgeon$dispatch("1240870922", new Object[]{this});
        } else {
            super.onPause();
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment, tf0.b, u51.c, u51.b, androidx.fragment.app.Fragment
    public final void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1460079421")) {
            iSurgeon.surgeon$dispatch("1460079421", new Object[]{this});
        } else {
            super.onResume();
            K2();
        }
    }
}
