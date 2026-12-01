package com.aliexpress.component.photopicker;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FragmentManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.base.AEBasicActivity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PhotoPickerActivity extends AEBasicActivity implements j, TakePhotoFragment.e, TakePhotoPreviewFragment.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String ALBUM_TAG = "albumFragment";
    public static final String BIZ_CODE = "bizCode";
    public static final String BROADCAST_CANCEL_ACTION = "pick.action.cancel";
    public static final String BROADCAST_COMPLETE_ACTION = "pick.action.complete";
    public static final String IS_CHOOSE_ONE = "isChooseOne";
    public static final String IS_CHOOSE_VIDEO = "isChooseVideo";
    public static final String IS_FROM_PROFILE = "isFromProfile";
    public static final String IS_OPEN_TAKE_PHOTO_PREVIEW = "isOpenTakePhotoPreview";
    public static final String IS_SHOW_QUESTION = "isImageSearch";
    public static final String IS_TAKE_ONE_PHOTO_SAVE = "isTakeOnePhotoSave";
    public static final String IS_TAKE_PHOTO = "isTakePhoto";
    public static final int MIN_SEC = 60;
    public static final String NEED_CROP = "needCrop";
    public static final String ONLY_SELECT_PHOTO = "ONLY_SELECT_PHOTO";
    public static final String ONLY_TAKE_PHOTO = "ONLY_TAKE_PHOTO";
    public static final int PHOTO_PICKER_CODE = 2001;
    public static final String PHOTO_PICKER_ID = "pickerId";
    public static final String PHOTO_PICKER_LIST = "list";
    public static final String TAG = "PhotoPickerActivity";
    public static final String TAKE_PHOTO_PREVIEW_TAG = "takePhotoPreviewFragment";
    public static final String TAKE_PHOTO_TAG = "takePhotoFragment";
    public static final String VIDEO_TAG = "videoFragment";
    public static final String VIDEO_TIME_LENGTH = "videoTimeLength";
    public AlbumFragment a;
    public TakePhotoFragment b;
    public VideoFragment c;
    public int f;
    public ArrayList<String> h;
    public FragmentManager i;
    public String d = InitSecurityBridge.BLANK_STRING;
    boolean isChooseOnePhoto = false;
    boolean needCrop = false;
    public String e = InitSecurityBridge.BLANK_STRING;
    boolean isTakePhoto = false;
    boolean isOnlySelectPhoto = false;
    boolean isOnlyTakePhoto = false;
    boolean isImageSearch = false;
    protected boolean isTakePhotoMode = false;
    boolean isTakeOnePhotoSave = false;
    boolean isChooseVideo = false;
    long expectedVideoDurationInSec = 0;
    public boolean g = false;

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final Intent a(Context context, int i, ArrayList arrayList, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1133889912")) {
                return (Intent) iSurgeon.surgeon$dispatch("-1133889912", new Object[]{this, context, Integer.valueOf(i), arrayList, Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3), Boolean.valueOf(z4), Boolean.valueOf(z5), Boolean.valueOf(z6)});
            }
            if (context == null || !(context instanceof Activity)) {
                return null;
            }
            new ArrayList();
            ArrayList<String> arrayList2 = (arrayList == null || arrayList.size() <= 0) ? new ArrayList<>() : new ArrayList<>(arrayList);
            Intent intent = new Intent(context, (Class<?>) PhotoPickerActivity.class);
            intent.putExtra(PhotoPickerActivity.IS_CHOOSE_ONE, z);
            intent.putExtra(PhotoPickerActivity.IS_TAKE_PHOTO, z2);
            intent.putExtra(PhotoPickerActivity.NEED_CROP, z3);
            intent.putExtra(PhotoPickerActivity.PHOTO_PICKER_ID, i);
            intent.putStringArrayListExtra(PhotoPickerActivity.PHOTO_PICKER_LIST, arrayList2);
            intent.putExtra(PhotoPickerActivity.IS_OPEN_TAKE_PHOTO_PREVIEW, z4);
            intent.putExtra(PhotoPickerActivity.ONLY_TAKE_PHOTO, z5);
            intent.putExtra(PhotoPickerActivity.ONLY_SELECT_PHOTO, z6);
            return intent;
        }
    }

    public static void startPhotoPickerActivity(Activity activity, List<String> list, boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-374647399")) {
            iSurgeon.surgeon$dispatch("-374647399", new Object[]{activity, list, Boolean.valueOf(z), Boolean.valueOf(z2)});
        } else {
            startPhotoPickerActivity(activity, 0, list, false, z, false, z2);
        }
    }

    public static void startPhotoPickerActivityForResultUsedByProfile(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1146301177")) {
            iSurgeon.surgeon$dispatch("1146301177", new Object[]{activity});
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) PhotoPickerActivity.class);
        intent.putExtra(IS_CHOOSE_ONE, true);
        intent.putExtra(IS_FROM_PROFILE, true);
        activity.startActivityForResult(intent, 2001);
    }

    public static void startVideoPickerActivity(Activity activity, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1278176421")) {
            iSurgeon.surgeon$dispatch("1278176421", new Object[]{activity, Long.valueOf(j)});
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) PhotoPickerActivity.class);
        intent.putExtra(IS_CHOOSE_ONE, true);
        intent.putExtra(IS_CHOOSE_VIDEO, true);
        intent.putExtra(VIDEO_TIME_LENGTH, j);
        activity.startActivityForResult(intent, 2001);
    }

    public void attachBaseContext(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "190603034")) {
            iSurgeon.surgeon$dispatch("190603034", new Object[]{this, context});
        } else {
            try {
                super.attachBaseContext(context);
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.aliexpress.component.photopicker.TakePhotoFragment.e
    public void doTakePhotoPreview(String str) {
        FragmentManager fragmentManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1424671237")) {
            iSurgeon.surgeon$dispatch("1424671237", new Object[]{this, str});
            return;
        }
        if (isAlive() && (fragmentManager = this.i) != null) {
            androidx.fragment.app.b bVar = new androidx.fragment.app.b(fragmentManager);
            n(bVar);
            TakePhotoFragment takePhotoFragmentB = getSupportFragmentManager().B(TAKE_PHOTO_TAG);
            if (takePhotoFragmentB != null) {
                takePhotoFragmentB.J2();
            }
            TakePhotoPreviewFragment takePhotoPreviewFragmentB = getSupportFragmentManager().B(TAKE_PHOTO_PREVIEW_TAG);
            if (takePhotoPreviewFragmentB == null) {
                bVar.g(2131362937, TakePhotoPreviewFragment.L2(str), TAKE_PHOTO_PREVIEW_TAG, 1);
            } else {
                takePhotoPreviewFragmentB.M2(str);
                takePhotoPreviewFragmentB.K2();
                bVar.m(takePhotoPreviewFragmentB);
            }
            bVar.o(true);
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
    public void finish() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-960095344")) {
            iSurgeon.surgeon$dispatch("-960095344", new Object[]{this});
        } else {
            super/*com.aliexpress.framework.AlgBaseActivity*/.finish();
            overridePendingTransition(0, 0);
        }
    }

    public int getContentViewResId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1864118649")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1864118649", new Object[]{this})).intValue();
        }
        return 2131559003;
    }

    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    public final void n(androidx.fragment.app.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1455391188")) {
            iSurgeon.surgeon$dispatch("1455391188", new Object[]{this, bVar});
            return;
        }
        TakePhotoPreviewFragment takePhotoPreviewFragmentB = getSupportFragmentManager().B(TAKE_PHOTO_PREVIEW_TAG);
        if (takePhotoPreviewFragmentB != null) {
            bVar.h(takePhotoPreviewFragmentB);
        }
        TakePhotoFragment takePhotoFragmentB = getSupportFragmentManager().B(TAKE_PHOTO_TAG);
        if (takePhotoFragmentB != null) {
            bVar.h(takePhotoFragmentB);
        }
        AlbumFragment albumFragmentB = getSupportFragmentManager().B(ALBUM_TAG);
        if (albumFragmentB != null) {
            bVar.h(albumFragmentB);
        }
        VideoFragment videoFragmentB = getSupportFragmentManager().B(VIDEO_TAG);
        if (videoFragmentB != null) {
            bVar.h(videoFragmentB);
        }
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
    @Override // com.aliexpress.component.photopicker.j
    public void onBack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-562375715")) {
            iSurgeon.surgeon$dispatch("-562375715", new Object[]{this});
        } else {
            l2.a.b(getApplicationContext()).d(android.taobao.windvane.jsbridge.api.c.b(BROADCAST_CANCEL_ACTION));
            finish();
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
    public void onCreate(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1109096428")) {
            iSurgeon.surgeon$dispatch("1109096428", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setContentView(getContentViewResId());
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1072721142")) {
            iSurgeon2.surgeon$dispatch("1072721142", new Object[]{this});
        } else {
            oi.d.g(this);
        }
        this.i = getSupportFragmentManager();
        if (getIntent() != null) {
            this.d = getIntent().getStringExtra("_tag");
            this.isChooseOnePhoto = getIntent().getBooleanExtra(IS_CHOOSE_ONE, false);
            this.needCrop = getIntent().getBooleanExtra(NEED_CROP, false);
            this.e = getIntent().getStringExtra(BIZ_CODE);
            this.isTakePhoto = getIntent().getBooleanExtra(IS_TAKE_PHOTO, false);
            this.isOnlySelectPhoto = getIntent().getBooleanExtra(ONLY_SELECT_PHOTO, false);
            this.isOnlyTakePhoto = getIntent().getBooleanExtra(ONLY_TAKE_PHOTO, false);
            this.isImageSearch = getIntent().getBooleanExtra(IS_SHOW_QUESTION, false);
            this.isTakeOnePhotoSave = getIntent().getBooleanExtra(IS_TAKE_ONE_PHOTO_SAVE, false);
            this.f = getIntent().getIntExtra(PHOTO_PICKER_ID, 0);
            this.h = getIntent().getStringArrayListExtra(PHOTO_PICKER_LIST);
            this.g = getIntent().getBooleanExtra(IS_OPEN_TAKE_PHOTO_PREVIEW, false);
            this.isChooseVideo = getIntent().getBooleanExtra(IS_CHOOSE_VIDEO, false);
            this.expectedVideoDurationInSec = getIntent().getLongExtra(VIDEO_TIME_LENGTH, 120L);
            if (this.h == null) {
                this.h = new ArrayList<>();
            }
        }
        if (bundle == null) {
            Bundle bundle2 = new Bundle();
            boolean z = this.isChooseOnePhoto;
            if (z) {
                bundle2.putBoolean(IS_CHOOSE_ONE, z);
                boolean z2 = this.isTakeOnePhotoSave;
                if (z2) {
                    bundle2.putBoolean(IS_TAKE_ONE_PHOTO_SAVE, z2);
                }
            }
            if (this.isChooseVideo) {
                bundle2.putLong(VIDEO_TIME_LENGTH, this.expectedVideoDurationInSec);
            }
            bundle2.putBoolean(IS_FROM_PROFILE, getIntent().getBooleanExtra(IS_FROM_PROFILE, false));
            boolean z3 = this.isImageSearch;
            if (z3) {
                bundle2.putBoolean(IS_SHOW_QUESTION, z3);
            }
            bundle2.putBoolean(IS_OPEN_TAKE_PHOTO_PREVIEW, this.g);
            bundle2.putBoolean(ONLY_SELECT_PHOTO, this.isOnlySelectPhoto);
            bundle2.putBoolean(ONLY_TAKE_PHOTO, this.isOnlyTakePhoto);
            if (this.isTakePhoto) {
                this.isTakePhotoMode = true;
                FragmentManager fragmentManager = this.i;
                androidx.fragment.app.b bVarA = androidx.appcompat.app.t.a(fragmentManager, fragmentManager);
                TakePhotoFragment takePhotoFragment = new TakePhotoFragment();
                this.b = takePhotoFragment;
                takePhotoFragment.setArguments(bundle2);
                this.b.Q2(this.f, 0, this.h);
                bVarA.g(2131362937, this.b, TAKE_PHOTO_TAG, 1);
                bVarA.o(true);
                return;
            }
            if (this.isChooseVideo) {
                this.c = new VideoFragment();
                FragmentManager fragmentManager2 = this.i;
                androidx.fragment.app.b bVarA2 = androidx.appcompat.app.t.a(fragmentManager2, fragmentManager2);
                this.c.setArguments(bundle2);
                this.c.N2(this.f, 0, this.h);
                bVarA2.g(2131362937, this.c, VIDEO_TAG, 1);
                bVarA2.o(true);
                return;
            }
            this.isTakePhotoMode = false;
            this.a = new AlbumFragment();
            FragmentManager fragmentManager3 = this.i;
            androidx.fragment.app.b bVarA3 = androidx.appcompat.app.t.a(fragmentManager3, fragmentManager3);
            this.a.setArguments(bundle2);
            this.a.P2(this.f, 0, this.h);
            bVarA3.g(2131362937, this.a, ALBUM_TAG, 1);
            bVarA3.o(true);
        }
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "323141250")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("323141250", new Object[]{this, Integer.valueOf(i), keyEvent})).booleanValue();
        }
        if (i == 4) {
            TakePhotoPreviewFragment takePhotoPreviewFragmentB = this.i.B(TAKE_PHOTO_PREVIEW_TAG);
            if (takePhotoPreviewFragmentB != null && takePhotoPreviewFragmentB.isVisible()) {
                takePhotoPreviewFragmentB.doBack();
                return true;
            }
            TakePhotoFragment takePhotoFragmentB = this.i.B(TAKE_PHOTO_TAG);
            this.b = takePhotoFragmentB;
            if (takePhotoFragmentB != null && takePhotoFragmentB.isVisible()) {
                this.b.doBack();
                return true;
            }
            AlbumFragment albumFragmentB = this.i.B(ALBUM_TAG);
            this.a = albumFragmentB;
            if (albumFragmentB != null && albumFragmentB.isVisible()) {
                this.a.doBack();
                return true;
            }
            VideoFragment videoFragmentB = this.i.B(VIDEO_TAG);
            this.c = videoFragmentB;
            if (videoFragmentB != null && videoFragmentB.isVisible()) {
                this.c.doBack();
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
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
    @Override // com.aliexpress.component.photopicker.j
    public void onSavePhoto(int i, ArrayList<String> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-545931496")) {
            iSurgeon.surgeon$dispatch("-545931496", new Object[]{this, Integer.valueOf(i), arrayList});
            return;
        }
        if (isAlive()) {
            com.aliexpress.service.utils.l.a(TAG, "list:" + arrayList, new Object[0]);
            Intent intent = new Intent();
            intent.putStringArrayListExtra(PHOTO_PICKER_LIST, arrayList);
            intent.putExtra("_tag", this.d);
            intent.putExtra(NEED_CROP, this.needCrop);
            intent.putExtra(PHOTO_PICKER_ID, i);
            intent.putExtra(BIZ_CODE, this.e);
            intent.setAction(BROADCAST_COMPLETE_ACTION);
            setResult(2001, intent);
            l2.a.b(getApplicationContext()).d(intent);
            finish();
        }
    }

    @Override // com.aliexpress.component.photopicker.j
    public void onSwitchChoosePhoto(int i, ArrayList<String> arrayList, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1575667395")) {
            iSurgeon.surgeon$dispatch("-1575667395", new Object[]{this, Integer.valueOf(i), arrayList, Integer.valueOf(i2)});
            return;
        }
        this.isTakePhotoMode = false;
        FragmentManager fragmentManager = this.i;
        if (fragmentManager == null) {
            return;
        }
        androidx.fragment.app.b bVar = new androidx.fragment.app.b(fragmentManager);
        n(bVar);
        TakePhotoFragment takePhotoFragmentB = this.i.B(TAKE_PHOTO_TAG);
        this.b = takePhotoFragmentB;
        if (takePhotoFragmentB != null) {
            takePhotoFragmentB.J2();
        }
        AlbumFragment albumFragmentB = this.i.B(ALBUM_TAG);
        this.a = albumFragmentB;
        if (albumFragmentB == null) {
            AlbumFragment albumFragment = new AlbumFragment();
            this.a = albumFragment;
            albumFragment.P2(i, i2, arrayList);
            Bundle bundle = new Bundle();
            bundle.putBoolean(IS_CHOOSE_ONE, this.isChooseOnePhoto);
            this.a.setArguments(bundle);
            bVar.g(2131362937, this.a, ALBUM_TAG, 1);
        } else {
            albumFragmentB.P2(i, i2, arrayList);
            this.a.J2();
            bVar.m(this.a);
        }
        bVar.o(true);
    }

    @Override // com.aliexpress.component.photopicker.j
    public void onSwitchTakePhoto(int i, ArrayList<String> arrayList, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "102827917")) {
            iSurgeon.surgeon$dispatch("102827917", new Object[]{this, Integer.valueOf(i), arrayList, Integer.valueOf(i2)});
            return;
        }
        this.isTakePhotoMode = true;
        FragmentManager fragmentManager = this.i;
        if (fragmentManager == null) {
            return;
        }
        androidx.fragment.app.b bVar = new androidx.fragment.app.b(fragmentManager);
        n(bVar);
        AlbumFragment albumFragmentB = this.i.B(ALBUM_TAG);
        this.a = albumFragmentB;
        if (albumFragmentB != null) {
            albumFragmentB.I2();
        }
        TakePhotoFragment takePhotoFragmentB = this.i.B(TAKE_PHOTO_TAG);
        this.b = takePhotoFragmentB;
        if (takePhotoFragmentB == null) {
            this.b = new TakePhotoFragment();
            Bundle bundle = new Bundle();
            bundle.putBoolean(IS_OPEN_TAKE_PHOTO_PREVIEW, this.g);
            bundle.putBoolean(IS_CHOOSE_ONE, this.isChooseOnePhoto);
            boolean z = this.isImageSearch;
            if (z) {
                bundle.putBoolean(IS_SHOW_QUESTION, z);
            }
            this.b.setArguments(bundle);
            this.b.Q2(i, i2, arrayList);
            bVar.g(2131362937, this.b, TAKE_PHOTO_TAG, 1);
        } else {
            takePhotoFragmentB.Q2(i, i2, arrayList);
            this.b.K2();
            bVar.m(this.b);
        }
        bVar.o(true);
    }

    public void resetTakePhotoViews() {
        TakePhotoFragment takePhotoFragment;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1562355957")) {
            iSurgeon.surgeon$dispatch("1562355957", new Object[]{this});
        } else if (this.isImageSearch && this.isTakePhotoMode && (takePhotoFragment = this.b) != null) {
            takePhotoFragment.P2();
        }
    }

    @Override // com.aliexpress.component.photopicker.TakePhotoPreviewFragment.a
    public void retakePhoto() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "48751247")) {
            iSurgeon.surgeon$dispatch("48751247", new Object[]{this});
            return;
        }
        FragmentManager fragmentManager = this.i;
        if (fragmentManager == null) {
            return;
        }
        androidx.fragment.app.b bVar = new androidx.fragment.app.b(fragmentManager);
        n(bVar);
        TakePhotoPreviewFragment takePhotoPreviewFragmentB = getSupportFragmentManager().B(TAKE_PHOTO_PREVIEW_TAG);
        if (takePhotoPreviewFragmentB != null) {
            takePhotoPreviewFragmentB.J2();
        }
        TakePhotoFragment takePhotoFragmentB = this.i.B(TAKE_PHOTO_TAG);
        if (takePhotoFragmentB != null) {
            takePhotoFragmentB.K2();
            bVar.m(takePhotoFragmentB);
        }
        bVar.o(true);
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }

    @Override // com.aliexpress.component.photopicker.TakePhotoPreviewFragment.a
    public void takePhotoPreviewDone(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1171877998")) {
            iSurgeon.surgeon$dispatch("1171877998", new Object[]{this, str});
            return;
        }
        FragmentManager fragmentManager = this.i;
        if (fragmentManager == null) {
            return;
        }
        androidx.fragment.app.b bVar = new androidx.fragment.app.b(fragmentManager);
        n(bVar);
        TakePhotoPreviewFragment takePhotoPreviewFragmentB = getSupportFragmentManager().B(TAKE_PHOTO_PREVIEW_TAG);
        if (takePhotoPreviewFragmentB != null) {
            takePhotoPreviewFragmentB.J2();
        }
        TakePhotoFragment takePhotoFragmentB = this.i.B(TAKE_PHOTO_TAG);
        if (takePhotoFragmentB != null) {
            takePhotoFragmentB.K2();
            if (com.aliexpress.service.utils.x.f(str)) {
                takePhotoFragmentB.H2(str);
            }
            bVar.m(takePhotoFragmentB);
        }
        bVar.o(true);
    }

    public static void startPhotoPickerActivity(Activity activity, int i, List<String> list, boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1596272140")) {
            iSurgeon.surgeon$dispatch("1596272140", new Object[]{activity, Integer.valueOf(i), list, Boolean.valueOf(z), Boolean.valueOf(z2)});
        } else {
            startPhotoPickerActivity(activity, i, list, false, z, false, z2);
        }
    }

    public static void startPhotoPickerActivity(Activity activity, int i, List<String> list, boolean z, boolean z2, boolean z3, boolean z4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "715666828")) {
            iSurgeon.surgeon$dispatch("715666828", new Object[]{activity, Integer.valueOf(i), list, Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3), Boolean.valueOf(z4)});
        } else {
            startPhotoPickerActivity(activity, i, list, z, z2, z3, z4, false, false);
        }
    }

    public static void startPhotoPickerActivity(Activity activity, int i, List<String> list, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        ArrayList<String> arrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "562519308")) {
            iSurgeon.surgeon$dispatch("562519308", new Object[]{activity, Integer.valueOf(i), list, Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3), Boolean.valueOf(z4), Boolean.valueOf(z5), Boolean.valueOf(z6)});
            return;
        }
        new ArrayList();
        if (list != null && list.size() > 0) {
            arrayList = new ArrayList<>(list);
        } else {
            arrayList = new ArrayList<>();
        }
        Intent intent = new Intent(activity, (Class<?>) PhotoPickerActivity.class);
        intent.putExtra(IS_CHOOSE_ONE, z);
        intent.putExtra(IS_TAKE_PHOTO, z2);
        intent.putExtra(NEED_CROP, z3);
        intent.putExtra(PHOTO_PICKER_ID, i);
        intent.putStringArrayListExtra(PHOTO_PICKER_LIST, arrayList);
        intent.putExtra(IS_OPEN_TAKE_PHOTO_PREVIEW, z4);
        intent.putExtra(ONLY_TAKE_PHOTO, z5);
        intent.putExtra(ONLY_SELECT_PHOTO, z6);
        if (activity != null) {
            activity.startActivityForResult(intent, 2001);
        }
    }
}
