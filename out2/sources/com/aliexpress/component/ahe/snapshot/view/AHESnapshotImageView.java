package com.aliexpress.component.ahe.snapshot.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.room.j;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.ahe.jscore.sdk.util.LogUtil;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import d61.e;
import d61.f;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y4.d;
import zb0.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\u0010\u0018\u00002\u00020\u0001:\u0002\u0017\u001fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u001d\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010%\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010-\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u00105\u001a\u0004\u0018\u00010.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u0010=\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010@\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010K\u001a\u00020D8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010O\u001a\u00020D8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010F\u001a\u0004\bM\u0010H\"\u0004\bN\u0010JR\"\u0010S\u001a\u00020D8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010F\u001a\u0004\bQ\u0010H\"\u0004\bR\u0010J¨\u0006T"}, d2 = {"Lcom/aliexpress/component/ahe/snapshot/view/AHESnapshotImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/graphics/Bitmap;", "bm", "Lkotlin/l;", "setImageBitmap", "(Landroid/graphics/Bitmap;)V", "Lcom/alibaba/fastjson/JSONObject;", "jsonObject", "setImageModel", "(Lcom/alibaba/fastjson/JSONObject;)V", "Landroid/view/MotionEvent;", "event", InitSecurityBridge.BLANK_STRING, "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "onAppear", "()V", "Lcom/ahe/android/hybridengine/feature/snapshot/model/AHESnapshotModel;", "a", "Lcom/ahe/android/hybridengine/feature/snapshot/model/AHESnapshotModel;", "getModel", "()Lcom/ahe/android/hybridengine/feature/snapshot/model/AHESnapshotModel;", "setModel", "(Lcom/ahe/android/hybridengine/feature/snapshot/model/AHESnapshotModel;)V", "model", "Lzb0/b;", "b", "Lzb0/b;", "getClickAction", "()Lzb0/b;", "setClickAction", "(Lzb0/b;)V", "clickAction", "Lzb0/a;", "c", "Lzb0/a;", "getAppearAction", "()Lzb0/a;", "setAppearAction", "(Lzb0/a;)V", "appearAction", "Ly4/d;", "d", "Ly4/d;", "getActionInterface", "()Ly4/d;", "setActionInterface", "(Ly4/d;)V", "actionInterface", "Lac0/a;", "e", "Lac0/a;", "getDisplayListener", "()Lac0/a;", "setDisplayListener", "(Lac0/a;)V", "displayListener", "f", "Z", "isScrolling", "()Z", "setScrolling", "(Z)V", InitSecurityBridge.BLANK_STRING, "g", "F", "getDownX", "()F", "setDownX", "(F)V", "downX", "h", "getDownY", "setDownY", "downY", "i", "getMaxSize", "setMaxSize", "maxSize", "component_ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AHESnapshotImageView extends AppCompatImageView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public AHESnapshotModel model;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public zb0.b clickAction;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public zb0.a appearAction;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public d actionInterface;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public ac0.a displayListener;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean isScrolling;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public float downX;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public float downY;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public float maxSize;

    public static final class a implements d61.b<Bitmap> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final WeakReference<ImageView> a;

        public a(@NotNull AHESnapshotImageView aHESnapshotImageView) {
            this.a = new WeakReference<>(aHESnapshotImageView);
        }

        public final void a(@Nullable d61.a<Bitmap> aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2014869341")) {
                iSurgeon.surgeon$dispatch("2014869341", new Object[]{this, aVar});
            } else {
                LogUtil.d("onFutureBegin");
            }
        }

        public final void b(@Nullable d61.a<Bitmap> aVar) {
            Bitmap bitmap;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-403388296")) {
                iSurgeon.surgeon$dispatch("-403388296", new Object[]{this, aVar});
                return;
            }
            ImageView imageView = this.a.get();
            if (imageView == null || (bitmap = (Bitmap) aVar.get()) == null) {
                return;
            }
            imageView.setImageBitmap(bitmap);
        }
    }

    public static final class b implements f.a<Bitmap> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        public b(@NotNull String str) {
            this.a = str;
        }

        public final Object run(f.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1187535710")) {
                return (Bitmap) iSurgeon.surgeon$dispatch("1187535710", new Object[]{this, bVar});
            }
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = false;
                options.inPreferredConfig = Bitmap.Config.RGB_565;
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(this.a, options);
                if (bitmapDecodeFile != null) {
                    return bitmapDecodeFile;
                }
                Result.constructor-impl(l.a);
                return null;
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
                return null;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AHESnapshotImageView(@NotNull Context context) {
        super(context);
        i.f(context, "context");
        setScaleType(ImageView.ScaleType.FIT_XY);
        this.maxSize = 60.0f;
    }

    public void _$_clearFindViewByIdCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-80031436")) {
            iSurgeon.surgeon$dispatch("-80031436", new Object[]{this});
        }
    }

    @Nullable
    public final d getActionInterface() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-471727926") ? (d) iSurgeon.surgeon$dispatch("-471727926", new Object[]{this}) : this.actionInterface;
    }

    @Nullable
    public final zb0.a getAppearAction() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "983356655") ? (zb0.a) iSurgeon.surgeon$dispatch("983356655", new Object[]{this}) : this.appearAction;
    }

    @Nullable
    public final zb0.b getClickAction() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1699583297") ? (zb0.b) iSurgeon.surgeon$dispatch("1699583297", new Object[]{this}) : this.clickAction;
    }

    @Nullable
    public final ac0.a getDisplayListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1624666114") ? (ac0.a) iSurgeon.surgeon$dispatch("1624666114", new Object[]{this}) : this.displayListener;
    }

    public final float getDownX() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1981878329") ? ((Float) iSurgeon.surgeon$dispatch("-1981878329", new Object[]{this})).floatValue() : this.downX;
    }

    public final float getDownY() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1981848538") ? ((Float) iSurgeon.surgeon$dispatch("-1981848538", new Object[]{this})).floatValue() : this.downY;
    }

    public final float getMaxSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-34425896") ? ((Float) iSurgeon.surgeon$dispatch("-34425896", new Object[]{this})).floatValue() : this.maxSize;
    }

    @Nullable
    public final AHESnapshotModel getModel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "53181268") ? (AHESnapshotModel) iSurgeon.surgeon$dispatch("53181268", new Object[]{this}) : this.model;
    }

    public final boolean isScrolling() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "114064844") ? ((Boolean) iSurgeon.surgeon$dispatch("114064844", new Object[]{this})).booleanValue() : this.isScrolling;
    }

    public final void onAppear() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "774814019")) {
            iSurgeon.surgeon$dispatch("774814019", new Object[]{this});
            return;
        }
        zb0.a aVar = this.appearAction;
        if (aVar == null) {
            return;
        }
        aVar.a();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0050  */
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
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        zb0.b bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1263099094")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1263099094", new Object[]{this, event})).booleanValue();
        }
        i.f(event, "event");
        int action = event.getAction();
        if (action == 0) {
            this.isScrolling = false;
            this.downX = event.getX();
            this.downY = event.getY();
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                float x = event.getX();
                float y = event.getY() - this.downY;
                float f = x - this.downX;
                float f2 = this.maxSize;
                if (y <= f2) {
                    float f3 = -f2;
                    if (y < f3 || f > f2 || f < f3) {
                        this.isScrolling = true;
                    }
                } else {
                    this.isScrolling = true;
                }
            }
        } else if (!this.isScrolling && (bVar = this.clickAction) != null) {
            bVar.a(this, new PointF(this.downX, this.downY));
        }
        if (this.isScrolling) {
            return true;
        }
        return super/*android.widget.ImageView*/.onTouchEvent(event);
    }

    public final void setActionInterface(@Nullable d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1006433708")) {
            iSurgeon.surgeon$dispatch("-1006433708", new Object[]{this, dVar});
        } else {
            this.actionInterface = dVar;
        }
    }

    public final void setAppearAction(@Nullable zb0.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "181979879")) {
            iSurgeon.surgeon$dispatch("181979879", new Object[]{this, aVar});
        } else {
            this.appearAction = aVar;
        }
    }

    public final void setClickAction(@Nullable zb0.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "6846773")) {
            iSurgeon.surgeon$dispatch("6846773", new Object[]{this, bVar});
        } else {
            this.clickAction = bVar;
        }
    }

    public final void setDisplayListener(@Nullable ac0.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-733570426")) {
            iSurgeon.surgeon$dispatch("-733570426", new Object[]{this, aVar});
        } else {
            this.displayListener = aVar;
        }
    }

    public final void setDownX(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "240333629")) {
            iSurgeon.surgeon$dispatch("240333629", new Object[]{this, Float.valueOf(f)});
        } else {
            this.downX = f;
        }
    }

    public final void setDownY(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "241257150")) {
            iSurgeon.surgeon$dispatch("241257150", new Object[]{this, Float.valueOf(f)});
        } else {
            this.downY = f;
        }
    }

    public void setImageBitmap(@Nullable Bitmap bm2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-540444129")) {
            iSurgeon.surgeon$dispatch("-540444129", new Object[]{this, bm2});
            return;
        }
        super.setImageBitmap(bm2);
        ac0.a aVar = this.displayListener;
        if (aVar == null) {
            return;
        }
        aVar.a(this.model);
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
    public final void setImageModel(@Nullable JSONObject jsonObject) {
        String filePath;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "390966221")) {
            iSurgeon.surgeon$dispatch("390966221", new Object[]{this, jsonObject});
            return;
        }
        if (jsonObject == null) {
            return;
        }
        setModel(AHESnapshotModel.Companion.fromJSON(jsonObject));
        if (getModel() == null) {
            return;
        }
        if (getActionInterface() != null) {
            if (getClickAction() == null) {
                setClickAction(new zb0.b(getModel(), getActionInterface()));
            }
            if (getAppearAction() == null) {
                setAppearAction(new zb0.a(getModel(), getActionInterface()));
            }
        }
        AHESnapshotModel model = getModel();
        if (model != null && (filePath = model.getFilePath()) != null) {
            SoftReference<Bitmap> softReferenceRemove = c.a.a().remove(filePath);
            Bitmap bitmap = softReferenceRemove == null ? null : softReferenceRemove.get();
            if (bitmap != null) {
                setImageBitmap(bitmap);
                if (u5.f.a.d()) {
                    System.out.println((Object) j.e(new StringBuilder("AHE_Snapshot_: "), "AHESnapshotImageView setImageBitmap ", filePath));
                }
            } else {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-545902182")) {
                    iSurgeon2.surgeon$dispatch("-545902182", new Object[]{this, filePath});
                } else {
                    e.b().a(new b(filePath), new a(this), true);
                }
                if (u5.f.a.d()) {
                    System.out.println((Object) j.e(new StringBuilder("AHE_Snapshot_: "), "AHESnapshotImageView loadImageAsync ", filePath));
                }
            }
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            AHESnapshotModel model2 = getModel();
            i.c(model2);
            int width = model2.getWidth();
            AHESnapshotModel model3 = getModel();
            i.c(model3);
            layoutParams = new ViewGroup.LayoutParams(width, model3.getHeight());
        } else {
            AHESnapshotModel model4 = getModel();
            i.c(model4);
            layoutParams.width = model4.getWidth();
            AHESnapshotModel model5 = getModel();
            i.c(model5);
            layoutParams.height = model5.getHeight();
        }
        setLayoutParams(layoutParams);
    }

    public final void setMaxSize(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1456055372")) {
            iSurgeon.surgeon$dispatch("1456055372", new Object[]{this, Float.valueOf(f)});
        } else {
            this.maxSize = f;
        }
    }

    public final void setModel(@Nullable AHESnapshotModel aHESnapshotModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-924000238")) {
            iSurgeon.surgeon$dispatch("-924000238", new Object[]{this, aHESnapshotModel});
        } else {
            this.model = aHESnapshotModel;
        }
    }

    public final void setScrolling(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "124586704")) {
            iSurgeon.surgeon$dispatch("124586704", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.isScrolling = z;
        }
    }
}
