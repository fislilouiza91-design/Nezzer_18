package com.alibaba.aliexpress.painter.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.CallSuper;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.util.Pair;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.image.scale.PainterScaleType;
import com.alibaba.aliexpress.painter.image.shape.PainterShapeType;
import com.alibaba.aliexpress.painter.util.c;
import com.alibaba.aliexpress.painter.util.d;
import com.alibaba.aliexpress.painter.util.f;
import com.alibaba.aliexpress.painter.util.g;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import ue.b;
import we.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class RemoteImageView extends AppCompatImageView implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static int f8002y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static int f8003z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @ViewDebug.ExportedProperty(category = "ae")
    public RequestParams.Priority f8005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f8006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @ViewDebug.ExportedProperty(category = "ae")
    public boolean f8007d;

    @ViewDebug.ExportedProperty(category = "ae", resolveId = true)
    protected int defaultDrawableId;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @ViewDebug.ExportedProperty(category = "ae")
    public boolean f8008e;

    @ViewDebug.ExportedProperty(category = "ae", resolveId = true)
    protected int errorDrawableId;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @ViewDebug.ExportedProperty(category = "ae")
    public boolean f8009f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @ViewDebug.ExportedProperty(category = "ae")
    public boolean f8010g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @ViewDebug.ExportedProperty(category = "ae")
    public boolean f8011h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g.a f8012i;

    @ViewDebug.ExportedProperty(category = "ae")
    protected String imageUrl;

    @ViewDebug.ExportedProperty(category = "ae")
    protected boolean isUsing9Png;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @ViewDebug.ExportedProperty(category = "ae")
    public boolean f8013j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f8014k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public f f8015l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Bitmap.Config f8016m;
    protected Drawable mDefaultDrawable;
    protected Drawable mErrorDrawable;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @ViewDebug.ExportedProperty(category = "ae")
    public int f8017n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @ViewDebug.ExportedProperty(category = "ae")
    public int f8018o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @ViewDebug.ExportedProperty(category = "ae")
    public PainterScaleType f8019p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @ViewDebug.ExportedProperty(category = "ae")
    public PainterShapeType f8020q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public h f8021r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @ViewDebug.ExportedProperty(category = "ae")
    public int f8022s;

    @ViewDebug.ExportedProperty(category = "ae")
    protected ImageView.ScaleType scaleType;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @ViewDebug.ExportedProperty(category = "ae")
    public boolean f8023t;
    protected int thumbnailHeight;
    protected int thumbnailWidth;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ArrayList<b> f8024u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f8025v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f8026w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @ViewDebug.ExportedProperty(category = "ae")
    public String f8027x;

    @Deprecated
    public static final int DEFAULT_DRAWABLE_RES_ID = te.g.m();

    @Deprecated
    public static final int DEFAULT_ERROR_DRAWABLE_RES_ID = te.g.l();
    public static final PainterScaleType[] A = {PainterScaleType.FIT_XY, PainterScaleType.FIT_START, PainterScaleType.FIT_CENTER, PainterScaleType.FIT_END, PainterScaleType.CENTER, PainterScaleType.CENTER_INSIDE, PainterScaleType.CENTER_CROP, PainterScaleType.TOP_CROP};
    public static final PainterShapeType[] B = {PainterShapeType.CIRCLE, PainterShapeType.ROUND_CORNER};

    public RemoteImageView(Context context) {
        super(context);
        this.f8004a = Integer.MIN_VALUE;
        this.f8005b = RequestParams.Priority.NORMAL;
        this.f8007d = false;
        this.f8011h = false;
        this.scaleType = ImageView.ScaleType.CENTER_CROP;
        this.f8012i = g.a.f7988h;
        this.f8013j = true;
        this.f8014k = true;
        this.f8016m = Bitmap.Config.RGB_565;
        this.f8019p = PainterScaleType.NONE;
        this.f8020q = PainterShapeType.NONE;
        this.f8026w = false;
        if (isInEditMode()) {
            return;
        }
        b(context, null);
    }

    public final void a(String str, Boolean bool, boolean z10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1759078319")) {
            iSurgeon.surgeon$dispatch("1759078319", new Object[]{this, str, bool, Boolean.valueOf(z10), Integer.valueOf(i10)});
            return;
        }
        System.currentTimeMillis();
        this.imageUrl = str;
        RequestParams requestParamsBuildRequestParams = buildRequestParams(str, bool, i10);
        requestParamsBuildRequestParams.g0(z10);
        te.g.n().q(this, requestParamsBuildRequestParams);
        if (c.d()) {
            System.currentTimeMillis();
        }
    }

    public RemoteImageView addPainterTransformation(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-513783201")) {
            return (RemoteImageView) iSurgeon.surgeon$dispatch("-513783201", new Object[]{this, bVar});
        }
        if (bVar != null) {
            if (this.f8024u == null) {
                this.f8024u = new ArrayList<>();
            }
            this.f8024u.add(bVar);
        }
        return this;
    }

    public RemoteImageView addtrackInfo(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "496262002")) {
            return (RemoteImageView) iSurgeon.surgeon$dispatch("496262002", new Object[]{this, str, str2});
        }
        if (this.f8006c == null) {
            this.f8006c = new ArrayList();
        }
        ArrayList arrayList = this.f8006c;
        if (arrayList != null && arrayList.size() < 5) {
            this.f8006c.add(new Pair(str, str2));
        }
        return this;
    }

    public RemoteImageView asBitmap(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-136770077")) {
            return (RemoteImageView) iSurgeon.surgeon$dispatch("-136770077", new Object[]{this, Boolean.valueOf(z10)});
        }
        this.f8023t = z10;
        return this;
    }

    public final void b(Context context, AttributeSet attributeSet) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1237243894")) {
            iSurgeon.surgeon$dispatch("-1237243894", new Object[]{this, context, attributeSet});
            return;
        }
        this.scaleType = getScaleType();
        if (this.f8011h) {
            overide(300, 300);
        }
        if (this.f8007d) {
            this.mDefaultDrawable = d.a();
        }
        this.isUsing9Png = true;
        this.f8008e = false;
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.h4, 0, 0);
        this.errorDrawableId = typedArrayObtainStyledAttributes.getResourceId(3, te.g.l());
        this.defaultDrawableId = typedArrayObtainStyledAttributes.getResourceId(2, te.g.m());
        this.f8013j = typedArrayObtainStyledAttributes.getBoolean(14, true);
        this.f8017n = c.a(context, typedArrayObtainStyledAttributes.getInt(10, 0));
        this.f8018o = c.a(context, typedArrayObtainStyledAttributes.getInt(9, 0));
        this.f8008e = typedArrayObtainStyledAttributes.getBoolean(4, false);
        this.f8011h = typedArrayObtainStyledAttributes.getBoolean(16, false);
        this.isUsing9Png = typedArrayObtainStyledAttributes.getBoolean(15, true);
        this.f8007d = typedArrayObtainStyledAttributes.getBoolean(1, false);
        this.f8019p = getPainterScaleTypeFromXml(typedArrayObtainStyledAttributes.getInt(5, -1));
        this.f8020q = getPainterShapeTypeFromXml(typedArrayObtainStyledAttributes.getInt(6, -1));
        typedArrayObtainStyledAttributes.recycle();
    }

    public RequestParams buildRequestParams(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1622423533") ? (RequestParams) iSurgeon.surgeon$dispatch("1622423533", new Object[]{this, str}) : buildRequestParams(str, null, 0);
    }

    public RemoteImageView cornerRadius(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2125134824")) {
            return (RemoteImageView) iSurgeon.surgeon$dispatch("-2125134824", new Object[]{this, Integer.valueOf(i10)});
        }
        if (i10 > 0) {
            this.f8022s = i10;
        }
        return this;
    }

    public g.a getArea() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1210363879") ? (g.a) iSurgeon.surgeon$dispatch("1210363879", new Object[]{this}) : this.f8012i;
    }

    public int getDefaultDrawableId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-520722365") ? ((Integer) iSurgeon.surgeon$dispatch("-520722365", new Object[]{this})).intValue() : this.defaultDrawableId;
    }

    public int getErrorDrawableId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1917867748") ? ((Integer) iSurgeon.surgeon$dispatch("-1917867748", new Object[]{this})).intValue() : this.errorDrawableId;
    }

    public int getErrorResource() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "689385095") ? ((Integer) iSurgeon.surgeon$dispatch("689385095", new Object[]{this})).intValue() : this.errorDrawableId;
    }

    public String getImageUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1776655500") ? (String) iSurgeon.surgeon$dispatch("-1776655500", new Object[]{this}) : this.imageUrl;
    }

    public PainterScaleType getPainterScaleTypeFromXml(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-900504340")) {
            return (PainterScaleType) iSurgeon.surgeon$dispatch("-900504340", new Object[]{this, Integer.valueOf(i10)});
        }
        if (i10 >= 0) {
            PainterScaleType[] painterScaleTypeArr = A;
            if (i10 < painterScaleTypeArr.length) {
                return painterScaleTypeArr[i10];
            }
        }
        return PainterScaleType.NONE;
    }

    public PainterShapeType getPainterShapeTypeFromXml(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-378740523")) {
            return (PainterShapeType) iSurgeon.surgeon$dispatch("-378740523", new Object[]{this, Integer.valueOf(i10)});
        }
        if (i10 >= 0) {
            PainterShapeType[] painterShapeTypeArr = B;
            if (i10 < painterShapeTypeArr.length) {
                return painterShapeTypeArr[i10];
            }
        }
        return PainterShapeType.NONE;
    }

    public String getSubDiskScene() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1347854831") ? (String) iSurgeon.surgeon$dispatch("1347854831", new Object[]{this}) : this.f8025v;
    }

    public boolean isAlreadyDecideUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1240018433") ? ((Boolean) iSurgeon.surgeon$dispatch("-1240018433", new Object[]{this})).booleanValue() : this.f8026w;
    }

    public boolean isAsBitmap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "26240301") ? ((Boolean) iSurgeon.surgeon$dispatch("26240301", new Object[]{this})).booleanValue() : this.f8023t;
    }

    public void load(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-21596360")) {
            iSurgeon.surgeon$dispatch("-21596360", new Object[]{this, str});
        } else {
            load(str, (Drawable) null);
        }
    }

    public void loadWithMarker(String str, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2010841444")) {
            iSurgeon.surgeon$dispatch("-2010841444", new Object[]{this, str, Boolean.valueOf(z10)});
        } else {
            a(str, Boolean.valueOf(z10), false, 0);
        }
    }

    public void loadWithThunmbnail(String str, String str2) {
        int i10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1159464828")) {
            iSurgeon.surgeon$dispatch("-1159464828", new Object[]{this, str, str2});
            return;
        }
        RequestParams requestParamsF0 = buildRequestParams(str2).F0(str);
        if (this.thumbnailWidth > 0 && (i10 = this.thumbnailHeight) > 0) {
            requestParamsF0.H0(i10).J0(this.thumbnailWidth);
        }
        te.g.n().q(this, requestParamsF0);
    }

    @CallSuper
    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-792636485")) {
            iSurgeon.surgeon$dispatch("-792636485", new Object[]{this});
        } else {
            if (TextUtils.isEmpty(this.imageUrl)) {
                return;
            }
            release();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1598819668")) {
            iSurgeon.surgeon$dispatch("1598819668", new Object[]{this, canvas});
        } else {
            try {
                super.onDraw(canvas);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.alibaba.aliexpress.painter.widget.a
    public void onLog(ef.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2065598293")) {
            iSurgeon.surgeon$dispatch("-2065598293", new Object[]{this, bVar});
            return;
        }
        if (bVar == null || !c.d() || Objects.equals(this.f8027x, bVar.f13188n)) {
            return;
        }
        this.f8027x = bVar.f13188n;
        long j10 = bVar.f13180f - bVar.f13175a;
        if (j10 == 0) {
            j10 = 1;
        }
        if (j10 > 0) {
            String.valueOf(j10);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - bVar.f13175a;
        if (j10 > 0) {
            String.valueOf(jCurrentTimeMillis);
        }
        long j11 = bVar.f13179e - bVar.f13178d;
        if (j11 >= 0) {
            String.valueOf(j11);
        }
    }

    @CallSuper
    public void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-431498177")) {
            iSurgeon.surgeon$dispatch("-431498177", new Object[]{this});
        } else {
            if (TextUtils.isEmpty(this.imageUrl)) {
                return;
            }
            release();
        }
    }

    @CallSuper
    public void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1156244904")) {
            iSurgeon.surgeon$dispatch("1156244904", new Object[]{this});
        } else {
            if (TextUtils.isEmpty(this.imageUrl)) {
                return;
            }
            load(this.imageUrl, this.mDefaultDrawable);
        }
    }

    public RemoteImageView overide(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1428709854")) {
            return (RemoteImageView) iSurgeon.surgeon$dispatch("-1428709854", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
        }
        this.f8017n = i10;
        this.f8018o = i11;
        return this;
    }

    public RemoteImageView overideThumbnail(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "310477664")) {
            return (RemoteImageView) iSurgeon.surgeon$dispatch("310477664", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
        }
        this.thumbnailWidth = i10;
        this.thumbnailHeight = i11;
        return this;
    }

    public RemoteImageView priority(RequestParams.Priority priority) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1894147660")) {
            return (RemoteImageView) iSurgeon.surgeon$dispatch("1894147660", new Object[]{this, priority});
        }
        if (priority != null) {
            this.f8005b = priority;
        }
        return this;
    }

    public void release() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1697304177")) {
            iSurgeon.surgeon$dispatch("-1697304177", new Object[]{this});
            return;
        }
        setImageBitmap(null);
        Drawable drawable = this.mDefaultDrawable;
        if (drawable != null) {
            drawable.setCallback(null);
            this.mDefaultDrawable = null;
        }
        te.g.n().c(this);
    }

    public RemoteImageView setAlreadyDecideUrl(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-687967695")) {
            return (RemoteImageView) iSurgeon.surgeon$dispatch("-687967695", new Object[]{this, Boolean.valueOf(z10)});
        }
        this.f8026w = z10;
        return this;
    }

    public RemoteImageView setArea(g.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1837280545")) {
            return (RemoteImageView) iSurgeon.surgeon$dispatch("-1837280545", new Object[]{this, aVar});
        }
        this.f8012i = aVar;
        return this;
    }

    public void setBitmapConfig(Bitmap.Config config) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "957660319")) {
            iSurgeon.surgeon$dispatch("957660319", new Object[]{this, config});
        } else {
            this.f8016m = config;
        }
    }

    public void setBox(Drawable drawable) {
        int iMax;
        int iMax2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1943913167")) {
            iSurgeon.surgeon$dispatch("1943913167", new Object[]{this, drawable});
            return;
        }
        if (!this.f8011h || drawable == null || (drawable instanceof NinePatchDrawable)) {
            return;
        }
        if (f8002y <= 0) {
            f8002y = getResources().getDimensionPixelSize(2131166025);
        }
        if (f8003z <= 0) {
            f8003z = getResources().getDimensionPixelSize(2131166026);
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (intrinsicHeight > intrinsicWidth) {
            iMax = f8002y;
            iMax2 = (int) (Math.max(Math.min((intrinsicWidth * 1.0f) / intrinsicHeight, 0.75f), 0.4f) * iMax);
        } else {
            int i10 = f8003z;
            iMax = (int) (Math.max(Math.min((intrinsicHeight * 1.0f) / intrinsicWidth, 0.75f), 0.4f) * i10);
            iMax2 = i10;
        }
        layoutParams.width = iMax2;
        layoutParams.height = iMax;
        super.setScaleType(ImageView.ScaleType.CENTER_CROP);
    }

    public void setColorBackground(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-420783953")) {
            iSurgeon.surgeon$dispatch("-420783953", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f8007d = z10;
        }
    }

    public void setDefaultDrawable(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1917155995")) {
            iSurgeon.surgeon$dispatch("1917155995", new Object[]{this, drawable});
        } else {
            this.mDefaultDrawable = drawable;
        }
    }

    public void setErrorDrawable(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "996988980")) {
            iSurgeon.surgeon$dispatch("996988980", new Object[]{this, drawable});
        } else {
            this.mErrorDrawable = drawable;
        }
    }

    public RemoteImageView setFadeIn(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1955291715")) {
            return (RemoteImageView) iSurgeon.surgeon$dispatch("1955291715", new Object[]{this, Boolean.valueOf(z10)});
        }
        this.f8008e = z10;
        return this;
    }

    public RemoteImageView setImageBizType(f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1676882900")) {
            return (RemoteImageView) iSurgeon.surgeon$dispatch("1676882900", new Object[]{this, fVar});
        }
        this.f8015l = fVar;
        return this;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1455645567")) {
            iSurgeon.surgeon$dispatch("-1455645567", new Object[]{this, drawable});
            return;
        }
        if (drawable != null) {
            if (drawable instanceof NinePatchDrawable) {
                super.setScaleType(ImageView.ScaleType.FIT_XY);
            } else {
                ImageView.ScaleType scaleType = this.scaleType;
                if (scaleType != null) {
                    super.setScaleType(scaleType);
                }
            }
        }
        try {
            super.setImageDrawable(drawable);
            setBox(drawable);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public RemoteImageView setImageLoadListener(h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "108042902")) {
            return (RemoteImageView) iSurgeon.surgeon$dispatch("108042902", new Object[]{this, hVar});
        }
        this.f8021r = hVar;
        return this;
    }

    public RemoteImageView setLoadOriginal(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1723521561")) {
            return (RemoteImageView) iSurgeon.surgeon$dispatch("1723521561", new Object[]{this, Boolean.valueOf(z10)});
        }
        this.f8010g = z10;
        return this;
    }

    public void setPainterImageScaleType(PainterScaleType painterScaleType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1401076051")) {
            iSurgeon.surgeon$dispatch("-1401076051", new Object[]{this, painterScaleType});
        } else {
            this.f8019p = painterScaleType;
            setScaleType(PainterScaleType.covertScaleType(painterScaleType));
        }
    }

    public void setPainterImageShapeType(PainterShapeType painterShapeType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1528578084")) {
            iSurgeon.surgeon$dispatch("1528578084", new Object[]{this, painterShapeType});
        } else {
            this.f8020q = painterShapeType;
        }
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "566231116")) {
            iSurgeon.surgeon$dispatch("566231116", new Object[]{this, scaleType});
        } else {
            super.setScaleType(scaleType);
            this.scaleType = scaleType;
        }
    }

    public RemoteImageView setSubDiskLoadScene(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1166914679")) {
            return (RemoteImageView) iSurgeon.surgeon$dispatch("1166914679", new Object[]{this, str});
        }
        this.f8025v = str;
        return this;
    }

    public RemoteImageView setVideoCover(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1913228606")) {
            return (RemoteImageView) iSurgeon.surgeon$dispatch("1913228606", new Object[]{this, Boolean.valueOf(z10)});
        }
        this.f8009f = z10;
        return this;
    }

    public RemoteImageView setautoDeciderUrl(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1469026486")) {
            return (RemoteImageView) iSurgeon.surgeon$dispatch("1469026486", new Object[]{this, Boolean.valueOf(z10)});
        }
        this.f8014k = z10;
        return this;
    }

    public void uisizePixel(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2068426306")) {
            iSurgeon.surgeon$dispatch("-2068426306", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f8004a = i10;
        }
    }

    public RequestParams buildRequestParams(String str, Boolean bool, int i10) {
        int i11;
        int i12;
        Drawable drawable;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-738271657")) {
            return (RequestParams) iSurgeon.surgeon$dispatch("-738271657", new Object[]{this, str, bool, Integer.valueOf(i10)});
        }
        RequestParams requestParamsD0 = RequestParams.p().O0(str).y0(i10).d(this.f8012i).d0(this.f8010g);
        requestParamsD0.Q0(this.f8009f);
        if (this.f8013j) {
            if (!this.f8007d || (drawable = this.mDefaultDrawable) == null) {
                Drawable drawable2 = this.mErrorDrawable;
                if (drawable2 != null) {
                    requestParamsD0.o(drawable2);
                } else {
                    int i13 = this.errorDrawableId;
                    if (i13 > 0) {
                        requestParamsD0.n(i13);
                    }
                }
            } else {
                requestParamsD0.o(drawable);
            }
        }
        if (this.f8013j) {
            Drawable drawable3 = this.mDefaultDrawable;
            if (drawable3 != null) {
                requestParamsD0.l0(drawable3);
            } else {
                int i14 = this.defaultDrawableId;
                if (i14 > 0) {
                    requestParamsD0.k0(i14);
                }
            }
        } else {
            requestParamsD0.h0();
        }
        int i15 = this.f8017n;
        if (i15 > 0 && this.f8018o > 0) {
            requestParamsD0.S0(i15).P(this.f8018o);
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        f fVar = this.f8015l;
        if ((fVar == null || fVar.c() <= 0) && layoutParams != null) {
            if (this.f8017n <= 0 && (i12 = layoutParams.width) > 0) {
                requestParamsD0.S0(i12);
            }
            if (this.f8018o <= 0 && (i11 = layoutParams.height) > 0) {
                requestParamsD0.P(i11);
            }
        }
        requestParamsD0.j(this.f8016m);
        if (!this.f8008e) {
            requestParamsD0.l();
        }
        ArrayList arrayList = this.f8006c;
        if (arrayList != null) {
            requestParamsD0.K0(arrayList);
            this.f8006c = null;
        }
        requestParamsD0.x0(this.f8020q);
        requestParamsD0.w0(this.f8019p);
        requestParamsD0.n0(this.f8005b);
        requestParamsD0.q0(this.f8008e);
        requestParamsD0.N0(this.f8004a);
        h hVar = this.f8021r;
        if (hVar != null) {
            requestParamsD0.t0(hVar);
        }
        int i16 = this.f8022s;
        if (i16 > 0) {
            requestParamsD0.k(i16);
        }
        requestParamsD0.e(this.f8023t);
        ArrayList<b> arrayList2 = this.f8024u;
        if (arrayList2 != null) {
            Iterator<b> it = arrayList2.iterator();
            while (it.hasNext()) {
                requestParamsD0.c(it.next());
            }
        }
        requestParamsD0.g(this.f8014k);
        f fVar2 = this.f8015l;
        if (fVar2 != null) {
            requestParamsD0.s0(fVar2);
        }
        if (!TextUtils.isEmpty(this.f8025v)) {
            requestParamsD0.A0(this.f8025v);
        }
        requestParamsD0.p0(this.f8026w);
        requestParamsD0.G = bool;
        return requestParamsD0;
    }

    public void load(String str, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-669441380")) {
            iSurgeon.surgeon$dispatch("-669441380", new Object[]{this, str, Boolean.valueOf(z10)});
        } else {
            a(str, null, z10, 0);
        }
    }

    public void load(String str, Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1286564")) {
            iSurgeon.surgeon$dispatch("-1286564", new Object[]{this, str, drawable});
        } else {
            this.mDefaultDrawable = drawable;
            a(str, null, false, 0);
        }
    }

    public void load(String str, Boolean bool, boolean z10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-863369596")) {
            iSurgeon.surgeon$dispatch("-863369596", new Object[]{this, str, bool, Boolean.valueOf(z10), Integer.valueOf(i10)});
        } else {
            a(str, bool, z10, i10);
        }
    }

    public RemoteImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8004a = Integer.MIN_VALUE;
        this.f8005b = RequestParams.Priority.NORMAL;
        this.f8007d = false;
        this.f8011h = false;
        this.scaleType = ImageView.ScaleType.CENTER_CROP;
        this.f8012i = g.a.f7988h;
        this.f8013j = true;
        this.f8014k = true;
        this.f8016m = Bitmap.Config.RGB_565;
        this.f8019p = PainterScaleType.NONE;
        this.f8020q = PainterShapeType.NONE;
        this.f8026w = false;
        if (isInEditMode()) {
            return;
        }
        b(context, attributeSet);
    }
}
