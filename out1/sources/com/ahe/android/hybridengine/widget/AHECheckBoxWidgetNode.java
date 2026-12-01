package com.ahe.android.hybridengine.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.AsyncTask;
import android.view.View;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.ahe.android.annotation.WidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHECheckBoxWidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int ALREADY_INT_CHECK_IMG = 2131362209;
    public static final int ALREADY_INT_DIS_CHECK_IMG = 2131362210;
    public static final int ALREADY_INT_DIS_UNCHECK_IMG = 2131362211;
    public static final int ALREADY_INT_UNCHECK_IMG = 2131362212;
    public static final int NEED_INT_CHECK_IMG = 2131365190;
    public static final int NEED_INT_DIS_CHECK_IMG = 2131365191;
    public static final int NEED_INT_DIS_UNCHECK_IMG = 2131365192;
    public static final int NEED_INT_UNCHECK_IMG = 2131365193;
    private boolean asyncImageLoad;
    private String checkImg;
    private int checked;
    private String disCheckImg;
    private String disUnCheckImg;
    private String uncheckImg;
    private boolean isInitCheckState = false;
    boolean disableDefaultStyle = false;

    @WidgetNode(id = -7675176749284896753L)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "178074050") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("178074050", new Object[]{this, obj}) : new AHECheckBoxWidgetNode();
        }
    }

    public class a implements CompoundButton.OnCheckedChangeListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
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
        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-289264811")) {
                iSurgeon.surgeon$dispatch("-289264811", new Object[]{this, compoundButton, Boolean.valueOf(z10)});
                return;
            }
            AHECheckBoxWidgetNode aHECheckBoxWidgetNode = AHECheckBoxWidgetNode.this;
            if (aHECheckBoxWidgetNode.isInitCheckState) {
                return;
            }
            aHECheckBoxWidgetNode.setChecked(z10 ? 1 : 0);
            p4.a aVar = new p4.a(5288679823228297259L);
            aVar.k(z10);
            aHECheckBoxWidgetNode.postEvent(aVar);
        }
    }

    public static class b extends AsyncTask<Void, Void, Drawable[]> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f5516a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f5517b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f5518c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f5519d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Context f5520e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f5521f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f5522g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public WeakReference<AppCompatCheckBox> f5523h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f5524i;

        public final Drawable a(int i10, Context context) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-512745760") ? (Drawable) iSurgeon.surgeon$dispatch("-512745760", new Object[]{this, context, Integer.valueOf(i10)}) : context.getResources().getDrawable(i10);
        }

        public final Drawable b(Context context, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "71166614")) {
                return (Drawable) iSurgeon.surgeon$dispatch("71166614", new Object[]{this, context, str});
            }
            try {
                int identifier = context.getResources().getIdentifier(str, "drawable", context.getPackageName());
                com.ahe.android.hybridengine.monitor.j.a().d(Integer.valueOf(identifier), str);
                return context.getResources().getDrawable(identifier);
            } catch (Throwable unused) {
                return null;
            }
        }

        @NonNull
        public final Drawable[] c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "888222588")) {
                return (Drawable[]) iSurgeon.surgeon$dispatch("888222588", new Object[]{this});
            }
            String str = this.f5516a;
            Context context = this.f5520e;
            Drawable drawableB = b(context, str);
            boolean z10 = this.f5524i;
            if (drawableB == null) {
                drawableB = z10 ? a(2131231713, context) : a(2131231802, context);
            }
            int i10 = this.f5521f;
            int i11 = this.f5522g;
            Drawable drawableD = d(context, drawableB, i10, i11);
            Drawable drawableB2 = b(context, this.f5517b);
            if (drawableB2 == null) {
                drawableB2 = z10 ? a(2131231716, context) : a(2131231806, context);
            }
            Drawable drawableD2 = d(context, drawableB2, i10, i11);
            Drawable drawableB3 = b(context, this.f5518c);
            if (drawableB3 == null) {
                drawableB3 = z10 ? a(2131231714, context) : a(2131231803, context);
            }
            Drawable drawableD3 = d(context, drawableB3, i10, i11);
            Drawable drawableB4 = b(context, this.f5519d);
            if (drawableB4 == null) {
                drawableB4 = z10 ? a(2131231715, context) : a(2131231804, context);
            }
            return new Drawable[]{drawableD, drawableD2, drawableD3, d(context, drawableB4, i10, i11)};
        }

        public final Drawable d(Context context, Drawable drawable, int i10, int i11) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-855908842")) {
                return (Drawable) iSurgeon.surgeon$dispatch("-855908842", new Object[]{this, drawable, context, Integer.valueOf(i10), Integer.valueOf(i11)});
            }
            if (!(drawable instanceof BitmapDrawable)) {
                return null;
            }
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), Bitmap.createScaledBitmap(bitmap, i10, i11, true));
            bitmapDrawable.setTargetDensity(bitmap.getDensity());
            return bitmapDrawable;
        }

        @Override // android.os.AsyncTask
        public final Drawable[] doInBackground(Void[] voidArr) {
            Void[] voidArr2 = voidArr;
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1607173179") ? (Drawable[]) iSurgeon.surgeon$dispatch("1607173179", new Object[]{this, voidArr2}) : c();
        }

        public final void e(AppCompatCheckBox appCompatCheckBox, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1586023436")) {
                iSurgeon.surgeon$dispatch("-1586023436", new Object[]{this, appCompatCheckBox, drawable, drawable2, drawable3, drawable4});
            } else {
                ISurgeon iSurgeon2 = $surgeonFlag;
                appCompatCheckBox.setButtonDrawable(InstrumentAPI.support(iSurgeon2, "1358197742") ? (StateListDrawable) iSurgeon2.surgeon$dispatch("1358197742", new Object[]{this, drawable, drawable2, drawable3, drawable4}) : o6.b.a(drawable, drawable2, drawable3, drawable4));
            }
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Drawable[] drawableArr) {
            Drawable[] drawableArr2 = drawableArr;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1851501645")) {
                iSurgeon.surgeon$dispatch("1851501645", new Object[]{this, drawableArr2});
                return;
            }
            AppCompatCheckBox appCompatCheckBox = this.f5523h.get();
            if (appCompatCheckBox == null) {
                return;
            }
            String str = (String) appCompatCheckBox.getTag(AHECheckBoxWidgetNode.NEED_INT_CHECK_IMG);
            String str2 = (String) appCompatCheckBox.getTag(AHECheckBoxWidgetNode.NEED_INT_UNCHECK_IMG);
            String str3 = (String) appCompatCheckBox.getTag(AHECheckBoxWidgetNode.NEED_INT_DIS_CHECK_IMG);
            String str4 = (String) appCompatCheckBox.getTag(AHECheckBoxWidgetNode.NEED_INT_DIS_UNCHECK_IMG);
            if (str.equals(this.f5516a) && str2.equals(this.f5517b) && str3.equals(this.f5518c) && str4.equals(this.f5519d)) {
                e(appCompatCheckBox, drawableArr2[0], drawableArr2[1], drawableArr2[2], drawableArr2[3]);
                appCompatCheckBox.setTag(AHECheckBoxWidgetNode.ALREADY_INT_CHECK_IMG, str);
                appCompatCheckBox.setTag(AHECheckBoxWidgetNode.ALREADY_INT_UNCHECK_IMG, str2);
                appCompatCheckBox.setTag(AHECheckBoxWidgetNode.ALREADY_INT_DIS_CHECK_IMG, str3);
                appCompatCheckBox.setTag(AHECheckBoxWidgetNode.ALREADY_INT_DIS_UNCHECK_IMG, str4);
            }
        }
    }

    public AHECheckBoxWidgetNode() {
        this.accessibility = 1;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1988622379") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1988622379", new Object[]{this, obj}) : new AHECheckBoxWidgetNode();
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public boolean extraHandleDark() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-38694387")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-38694387", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public String getCheckImg() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1042106790") ? (String) iSurgeon.surgeon$dispatch("-1042106790", new Object[]{this}) : this.checkImg;
    }

    public int getChecked() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1422888405") ? ((Integer) iSurgeon.surgeon$dispatch("1422888405", new Object[]{this})).intValue() : this.checked;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public int getDefaultValueForIntAttr(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1442236189")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1442236189", new Object[]{this, Long.valueOf(j10)})).intValue();
        }
        if (-273786109416499313L == j10) {
            return 0;
        }
        return super.getDefaultValueForIntAttr(j10);
    }

    public String getDisCheckImg() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1611793568") ? (String) iSurgeon.surgeon$dispatch("1611793568", new Object[]{this}) : this.disCheckImg;
    }

    public String getDisUnchkImg() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "938068123") ? (String) iSurgeon.surgeon$dispatch("938068123", new Object[]{this}) : this.disUnCheckImg;
    }

    public String getUncheckImg() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-587560845") ? (String) iSurgeon.surgeon$dispatch("-587560845", new Object[]{this}) : this.uncheckImg;
    }

    public boolean isAsyncImageLoad() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1998489464") ? ((Boolean) iSurgeon.surgeon$dispatch("-1998489464", new Object[]{this})).booleanValue() : this.asyncImageLoad;
    }

    public boolean isInitCheckState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-473899980") ? ((Boolean) iSurgeon.surgeon$dispatch("-473899980", new Object[]{this})).booleanValue() : this.isInitCheckState;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onBindEvent(Context context, View view, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "669107937")) {
            iSurgeon.surgeon$dispatch("669107937", new Object[]{this, context, view, Long.valueOf(j10)});
        } else if (view != null && (view instanceof AppCompatCheckBox) && j10 == 5288679823228297259L) {
            ((AppCompatCheckBox) view).setOnCheckedChangeListener(new a());
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1345731831")) {
            iSurgeon.surgeon$dispatch("1345731831", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)});
            return;
        }
        super.onClone(aHEWidgetNode, z10);
        if (aHEWidgetNode instanceof AHECheckBoxWidgetNode) {
            AHECheckBoxWidgetNode aHECheckBoxWidgetNode = (AHECheckBoxWidgetNode) aHEWidgetNode;
            this.checked = aHECheckBoxWidgetNode.checked;
            setEnabled(aHECheckBoxWidgetNode.getEnabled());
            this.checkImg = aHECheckBoxWidgetNode.checkImg;
            this.uncheckImg = aHECheckBoxWidgetNode.uncheckImg;
            this.disCheckImg = aHECheckBoxWidgetNode.disCheckImg;
            this.disUnCheckImg = aHECheckBoxWidgetNode.disUnCheckImg;
            this.isInitCheckState = aHECheckBoxWidgetNode.isInitCheckState;
            this.asyncImageLoad = aHECheckBoxWidgetNode.asyncImageLoad;
            this.disableDefaultStyle = aHECheckBoxWidgetNode.disableDefaultStyle;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-394455625")) {
            return (View) iSurgeon.surgeon$dispatch("-394455625", new Object[]{this, context});
        }
        return this.disableDefaultStyle ? new AppCompatCheckBox(context, null, -1) : new AppCompatCheckBox(context);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2073686968")) {
            iSurgeon.surgeon$dispatch("2073686968", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        int iA = AHEWidgetNode.AHEMeasureSpec.a(i10);
        int iA2 = AHEWidgetNode.AHEMeasureSpec.a(i11);
        setMeasuredDimension(iA == 1073741824 ? AHEWidgetNode.AHEMeasureSpec.b(i10) : 0, iA2 == 1073741824 ? AHEWidgetNode.AHEMeasureSpec.b(i11) : 0);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1655494877")) {
            iSurgeon.surgeon$dispatch("-1655494877", new Object[]{this, context, view});
            return;
        }
        if (view == null || !(view instanceof AppCompatCheckBox)) {
            return;
        }
        AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) view;
        appCompatCheckBox.setClickable(true);
        if (getMeasuredWidth() <= 0 || getMeasuredHeight() <= 0) {
            appCompatCheckBox.setButtonDrawable((Drawable) null);
        } else {
            setCheckDrawable(appCompatCheckBox, getMeasuredWidth(), getMeasuredHeight());
        }
        setChecked(appCompatCheckBox, this.checked == 1);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetIntAttribute(long j10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "4952614")) {
            iSurgeon.surgeon$dispatch("4952614", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
            return;
        }
        if (4729585112602995918L == j10) {
            this.checked = i10;
        }
        if (-273786109416499313L == j10) {
            this.asyncImageLoad = i10 != 0;
        } else if (j10 == 841016511269201341L) {
            this.disableDefaultStyle = i10 != 0;
        } else {
            super.onSetIntAttribute(j10, i10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetStringAttribute(long j10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-725491133")) {
            iSurgeon.surgeon$dispatch("-725491133", new Object[]{this, Long.valueOf(j10), str});
            return;
        }
        if (1748192772052832291L == j10) {
            this.checkImg = str;
            return;
        }
        if (-2878833559981654264L == j10) {
            this.uncheckImg = str;
            return;
        }
        if (-6932240350857271226L == j10) {
            this.disCheckImg = str;
        } else if (1972862905129200737L == j10) {
            this.disUnCheckImg = str;
        } else {
            super.onSetStringAttribute(j10, str);
        }
    }

    public void setAsyncImageLoad(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1056900804")) {
            iSurgeon.surgeon$dispatch("1056900804", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.asyncImageLoad = z10;
        }
    }

    public void setCheckDrawable(AppCompatCheckBox appCompatCheckBox, int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1308976901")) {
            iSurgeon.surgeon$dispatch("1308976901", new Object[]{this, appCompatCheckBox, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        String str = this.checkImg;
        int i12 = ALREADY_INT_CHECK_IMG;
        String str2 = (String) appCompatCheckBox.getTag(i12);
        if (str == null) {
            str = "dinamicx_checked";
        }
        String str3 = str;
        String str4 = this.uncheckImg;
        int i13 = ALREADY_INT_UNCHECK_IMG;
        String str5 = (String) appCompatCheckBox.getTag(i13);
        if (str4 == null) {
            str4 = "dinamicx_uncheck";
        }
        String str6 = str4;
        String str7 = this.disCheckImg;
        int i14 = ALREADY_INT_DIS_CHECK_IMG;
        String str8 = (String) appCompatCheckBox.getTag(i14);
        if (str7 == null) {
            str7 = "dinamicx_discheck";
        }
        String str9 = str7;
        String str10 = this.disUnCheckImg;
        int i15 = ALREADY_INT_DIS_UNCHECK_IMG;
        String str11 = (String) appCompatCheckBox.getTag(i15);
        if (str10 == null) {
            str10 = "dinamicx_disunchk";
        }
        if (str2 == null && str5 == null && str8 == null && str11 == null) {
            appCompatCheckBox.setButtonDrawable((Drawable) null);
        }
        if (str3.equals(str2) && str6.equals(str5) && str9.equals(str8) && str10.equals(str11)) {
            return;
        }
        boolean zNeedHandleDark = needHandleDark();
        b bVar = new b();
        bVar.f5516a = null;
        bVar.f5517b = null;
        bVar.f5518c = null;
        bVar.f5519d = null;
        bVar.f5520e = appCompatCheckBox.getContext().getApplicationContext();
        bVar.f5516a = str3;
        bVar.f5517b = str6;
        bVar.f5518c = str9;
        bVar.f5519d = str10;
        bVar.f5521f = i10;
        bVar.f5522g = i11;
        bVar.f5523h = new WeakReference<>(appCompatCheckBox);
        bVar.f5524i = zNeedHandleDark;
        if (this.asyncImageLoad) {
            appCompatCheckBox.setTag(NEED_INT_CHECK_IMG, str3);
            appCompatCheckBox.setTag(NEED_INT_UNCHECK_IMG, str6);
            appCompatCheckBox.setTag(NEED_INT_DIS_CHECK_IMG, str9);
            appCompatCheckBox.setTag(NEED_INT_DIS_UNCHECK_IMG, str10);
            s5.c.p(bVar, new Void[0]);
            return;
        }
        Drawable[] drawableArrC = bVar.c();
        bVar.e(appCompatCheckBox, drawableArrC[0], drawableArrC[1], drawableArrC[2], drawableArrC[3]);
        appCompatCheckBox.setTag(i12, str3);
        appCompatCheckBox.setTag(i13, str6);
        appCompatCheckBox.setTag(i14, str9);
        appCompatCheckBox.setTag(i15, str10);
    }

    public void setCheckImg(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2122867260")) {
            iSurgeon.surgeon$dispatch("-2122867260", new Object[]{this, str});
        } else {
            this.checkImg = str;
        }
    }

    public void setChecked(AppCompatCheckBox appCompatCheckBox, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1452083250")) {
            iSurgeon.surgeon$dispatch("-1452083250", new Object[]{this, appCompatCheckBox, Boolean.valueOf(z10)});
        } else if (appCompatCheckBox != null) {
            this.isInitCheckState = true;
            appCompatCheckBox.setChecked(z10);
            this.isInitCheckState = false;
        }
    }

    public void setDisCheckImg(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "421009110")) {
            iSurgeon.surgeon$dispatch("421009110", new Object[]{this, str});
        } else {
            this.disCheckImg = str;
        }
    }

    public void setDisUnCheckImg(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1274949181")) {
            iSurgeon.surgeon$dispatch("1274949181", new Object[]{this, str});
        } else {
            this.disUnCheckImg = str;
        }
    }

    public void setInitCheckState(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1074534552")) {
            iSurgeon.surgeon$dispatch("1074534552", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.isInitCheckState = z10;
        }
    }

    public void setUncheckImg(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1150566859")) {
            iSurgeon.surgeon$dispatch("1150566859", new Object[]{this, str});
        } else {
            this.uncheckImg = str;
        }
    }

    public void setChecked(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-611838763")) {
            iSurgeon.surgeon$dispatch("-611838763", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.checked = i10;
        }
    }
}
