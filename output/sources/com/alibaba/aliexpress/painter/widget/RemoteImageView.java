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
    public static int f10109y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static int f10110z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @ViewDebug.ExportedProperty(category = "ae")
    public RequestParams.Priority f10112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f10113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @ViewDebug.ExportedProperty(category = "ae")
    public boolean f10114d;

    @ViewDebug.ExportedProperty(category = "ae", resolveId = true)
    protected int defaultDrawableId;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @ViewDebug.ExportedProperty(category = "ae")
    public boolean f10115e;

    @ViewDebug.ExportedProperty(category = "ae", resolveId = true)
    protected int errorDrawableId;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @ViewDebug.ExportedProperty(category = "ae")
    public boolean f10116f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @ViewDebug.ExportedProperty(category = "ae")
    public boolean f10117g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @ViewDebug.ExportedProperty(category = "ae")
    public boolean f10118h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g.a f10119i;

    @ViewDebug.ExportedProperty(category = "ae")
    protected String imageUrl;

    @ViewDebug.ExportedProperty(category = "ae")
    protected boolean isUsing9Png;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @ViewDebug.ExportedProperty(category = "ae")
    public boolean f10120j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f10121k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public f f10122l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Bitmap.Config f10123m;
    protected Drawable mDefaultDrawable;
    protected Drawable mErrorDrawable;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @ViewDebug.ExportedProperty(category = "ae")
    public int f10124n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @ViewDebug.ExportedProperty(category = "ae")
    public int f10125o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @ViewDebug.ExportedProperty(category = "ae")
    public PainterScaleType f10126p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @ViewDebug.ExportedProperty(category = "ae")
    public PainterShapeType f10127q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public h f10128r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @ViewDebug.ExportedProperty(category = "ae")
    public int f10129s;

    @ViewDebug.ExportedProperty(category = "ae")
    protected ImageView.ScaleType scaleType;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @ViewDebug.ExportedProperty(category = "ae")
    public boolean f10130t;
    protected int thumbnailHeight;
    protected int thumbnailWidth;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ArrayList<b> f10131u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f10132v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f10133w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @ViewDebug.ExportedProperty(category = "ae")
    public String f10134x;

    @Deprecated
    public static final int DEFAULT_DRAWABLE_RES_ID = te.g.m();

    @Deprecated
    public static final int DEFAULT_ERROR_DRAWABLE_RES_ID = te.g.l();
    public static final PainterScaleType[] A = {PainterScaleType.FIT_XY, PainterScaleType.FIT_START, PainterScaleType.FIT_CENTER, PainterScaleType.FIT_END, PainterScaleType.CENTER, PainterScaleType.CENTER_INSIDE, PainterScaleType.CENTER_CROP, PainterScaleType.TOP_CROP};
    public static final PainterShapeType[] B = {PainterShapeType.CIRCLE, PainterShapeType.ROUND_CORNER};

    public RemoteImageView(Context context) {
        super(context);
        this.f10111a = Integer.MIN_VALUE;
        this.f10112b = RequestParams.Priority.NORMAL;
        this.f10114d = false;
        this.f10118h = false;
        this.scaleType = ImageView.ScaleType.CENTER_CROP;
        this.f10119i = g.a.f10095h;
        this.f10120j = true;
        this.f10121k = true;
        this.f10123m = Bitmap.Config.RGB_565;
        this.f10126p = PainterScaleType.NONE;
        this.f10127q = PainterShapeType.NONE;
        this.f10133w = false;
        if (isInEditMode()) {
            return;
        }
        b(context, null);
    }

    public final void a(String str, Boolean bool, boolean z12, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1759078319")) {
            iSurgeon.surgeon$dispatch("1759078319", new Object[]{this, str, bool, Boolean.valueOf(z12), Integer.valueOf(i12)});
            return;
        }
        System.currentTimeMillis();
        this.imageUrl = str;
        RequestParams requestParamsBuildRequestParams = buildRequestParams(str, bool, i12);
        requestParamsBuildRequestParams.g0(z12);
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
            if (this.f10131u == null) {
                this.f10131u = new ArrayList<>();
            }
            this.f10131u.add(bVar);
        }
        return this;
    }

    public RemoteImageView addtrackInfo(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "496262002")) {
            return (RemoteImageView) iSurgeon.surgeon$dispatch("496262002", new Object[]{this, str, str2});
        }
        if (this.f10113c == null) {
            this.f10113c = new ArrayList();
        }
        ArrayList arrayList = this.f10113c;
        if (arrayList != null && arrayList.size() < 5) {
            this.f10113c.add(new Pair(str, str2));
        }
        return this;
    }

    public RemoteImageView asBitmap(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-136770077")) {
            return (RemoteImageView) iSurgeon.surgeon$dispatch("-136770077", new Object[]{this, Boolean.valueOf(z12)});
        }
        this.f10130t = z12;
        return this;
    }

    public final void b(Context context, AttributeSet attributeSet) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1237243894")) {
            iSurgeon.surgeon$dispatch("-1237243894", new Object[]{this, context, attributeSet});
            return;
        }
        this.scaleType = getScaleType();
        if (this.f10118h) {
            overide(300, 300);
        }
        if (this.f10114d) {
            this.mDefaultDrawable = d.a();
        }
        this.isUsing9Png = true;
        this.f10115e = false;
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.f25030h4, 0, 0);
        this.errorDrawableId = typedArrayObtainStyledAttributes.getResourceId(3, te.g.l());
        this.defaultDrawableId = typedArrayObtainStyledAttributes.getResourceId(2, te.g.m());
        this.f10120j = typedArrayObtainStyledAttributes.getBoolean(14, true);
        this.f10124n = c.a(context, typedArrayObtainStyledAttributes.getInt(10, 0));
        this.f10125o = c.a(context, typedArrayObtainStyledAttributes.getInt(9, 0));
        this.f10115e = typedArrayObtainStyledAttributes.getBoolean(4, false);
        this.f10118h = typedArrayObtainStyledAttributes.getBoolean(16, false);
        this.isUsing9Png = typedArrayObtainStyledAttributes.getBoolean(15, true);
        this.f10114d = typedArrayObtainStyledAttributes.getBoolean(1, false);
        this.f10126p = getPainterScaleTypeFromXml(typedArrayObtainStyledAttributes.getInt(5, -1));
        this.f10127q = getPainterShapeTypeFromXml(typedArrayObtainStyledAttributes.getInt(6, -1));
        typedArrayObtainStyledAttributes.recycle();
    }

    public RequestParams buildRequestParams(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1622423533") ? (RequestParams) iSurgeon.surgeon$dispatch("1622423533", new Object[]{this, str}) : buildRequestParams(str, null, 0);
    }

    public RemoteImageView cornerRadius(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2125134824")) {
            return (RemoteImageView) iSurgeon.surgeon$dispatch("-2125134824", new Object[]{this, Integer.valueOf(i12)});
        }
        if (i12 > 0) {
            this.f10129s = i12;
        }
        return this;
    }

    public g.a getArea() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1210363879") ? (g.a) iSurgeon.surgeon$dispatch("1210363879", new Object[]{this}) : this.f10119i;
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

    public PainterScaleType getPainterScaleTypeFromXml(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-900504340")) {
            return (PainterScaleType) iSurgeon.surgeon$dispatch("-900504340", new Object[]{this, Integer.valueOf(i12)});
        }
        if (i12 >= 0) {
            PainterScaleType[] painterScaleTypeArr = A;
            if (i12 < painterScaleTypeArr.length) {
                return painterScaleTypeArr[i12];
            }
        }
        return PainterScaleType.NONE;
    }

    public PainterShapeType getPainterShapeTypeFromXml(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-378740523")) {
            return (PainterShapeType) iSurgeon.surgeon$dispatch("-378740523", new Object[]{this, Integer.valueOf(i12)});
        }
        if (i12 >= 0) {
            PainterShapeType[] painterShapeTypeArr = B;
            if (i12 < painterShapeTypeArr.length) {
                return painterShapeTypeArr[i12];
            }
        }
        return PainterShapeType.NONE;
    }

    public String getSubDiskScene() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1347854831") ? (String) iSurgeon.surgeon$dispatch("1347854831", new Object[]{this}) : this.f10132v;
    }

    public boolean isAlreadyDecideUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1240018433") ? ((Boolean) iSurgeon.surgeon$dispatch("-1240018433", new Object[]{this})).booleanValue() : this.f10133w;
    }

    public boolean isAsBitmap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "26240301") ? ((Boolean) iSurgeon.surgeon$dispatch("26240301", new Object[]{this})).booleanValue() : this.f10130t;
    }

    public void load(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-21596360")) {
            iSurgeon.surgeon$dispatch("-21596360", new Object[]{this, str});
        } else {
            load(str, (Drawable) null);
        }
    }

    public void loadWithMarker(String str, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2010841444")) {
            iSurgeon.surgeon$dispatch("-2010841444", new Object[]{this, str, Boolean.valueOf(z12)});
        } else {
            a(str, Boolean.valueOf(z12), false, 0);
        }
    }

    public void loadWithThunmbnail(String str, String str2) {
        int i12;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1159464828")) {
            iSurgeon.surgeon$dispatch("-1159464828", new Object[]{this, str, str2});
            return;
        }
        RequestParams requestParamsF0 = buildRequestParams(str2).F0(str);
        if (this.thumbnailWidth > 0 && (i12 = this.thumbnailHeight) > 0) {
            requestParamsF0.H0(i12).J0(this.thumbnailWidth);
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
        if (bVar == null || !c.d() || Objects.equals(this.f10134x, bVar.f52158n)) {
            return;
        }
        this.f10134x = bVar.f52158n;
        long j12 = bVar.f52150f - bVar.f52145a;
        if (j12 == 0) {
            j12 = 1;
        }
        if (j12 > 0) {
            String.valueOf(j12);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - bVar.f52145a;
        if (j12 > 0) {
            String.valueOf(jCurrentTimeMillis);
        }
        long j13 = bVar.f52149e - bVar.f52148d;
        if (j13 >= 0) {
            String.valueOf(j13);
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

    public RemoteImageView overide(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1428709854")) {
            return (RemoteImageView) iSurgeon.surgeon$dispatch("-1428709854", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
        }
        this.f10124n = i12;
        this.f10125o = i13;
        return this;
    }

    public RemoteImageView overideThumbnail(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "310477664")) {
            return (RemoteImageView) iSurgeon.surgeon$dispatch("310477664", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
        }
        this.thumbnailWidth = i12;
        this.thumbnailHeight = i13;
        return this;
    }

    public RemoteImageView priority(RequestParams.Priority priority) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1894147660")) {
            return (RemoteImageView) iSurgeon.surgeon$dispatch("1894147660", new Object[]{this, priority});
        }
        if (priority != null) {
            this.f10112b = priority;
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

    public RemoteImageView setAlreadyDecideUrl(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-687967695")) {
            return (RemoteImageView) iSurgeon.surgeon$dispatch("-687967695", new Object[]{this, Boolean.valueOf(z12)});
        }
        this.f10133w = z12;
        return this;
    }

    public RemoteImageView setArea(g.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1837280545")) {
            return (RemoteImageView) iSurgeon.surgeon$dispatch("-1837280545", new Object[]{this, aVar});
        }
        this.f10119i = aVar;
        return this;
    }

    public void setBitmapConfig(Bitmap.Config config) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "957660319")) {
            iSurgeon.surgeon$dispatch("957660319", new Object[]{this, config});
        } else {
            this.f10123m = config;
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
        if (!this.f10118h || drawable == null || (drawable instanceof NinePatchDrawable)) {
            return;
        }
        if (f10109y <= 0) {
            f10109y = getResources().getDimensionPixelSize(2131166025);
        }
        if (f10110z <= 0) {
            f10110z = getResources().getDimensionPixelSize(2131166026);
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (intrinsicHeight > intrinsicWidth) {
            iMax = f10109y;
            iMax2 = (int) (Math.max(Math.min((intrinsicWidth * 1.0f) / intrinsicHeight, 0.75f), 0.4f) * iMax);
        } else {
            int i12 = f10110z;
            iMax = (int) (Math.max(Math.min((intrinsicHeight * 1.0f) / intrinsicWidth, 0.75f), 0.4f) * i12);
            iMax2 = i12;
        }
        layoutParams.width = iMax2;
        layoutParams.height = iMax;
        super.setScaleType(ImageView.ScaleType.CENTER_CROP);
    }

    public void setColorBackground(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-420783953")) {
            iSurgeon.surgeon$dispatch("-420783953", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f10114d = z12;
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

    public RemoteImageView setFadeIn(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1955291715")) {
            return (RemoteImageView) iSurgeon.surgeon$dispatch("1955291715", new Object[]{this, Boolean.valueOf(z12)});
        }
        this.f10115e = z12;
        return this;
    }

    public RemoteImageView setImageBizType(f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1676882900")) {
            return (RemoteImageView) iSurgeon.surgeon$dispatch("1676882900", new Object[]{this, fVar});
        }
        this.f10122l = fVar;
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
        this.f10128r = hVar;
        return this;
    }

    public RemoteImageView setLoadOriginal(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1723521561")) {
            return (RemoteImageView) iSurgeon.surgeon$dispatch("1723521561", new Object[]{this, Boolean.valueOf(z12)});
        }
        this.f10117g = z12;
        return this;
    }

    public void setPainterImageScaleType(PainterScaleType painterScaleType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1401076051")) {
            iSurgeon.surgeon$dispatch("-1401076051", new Object[]{this, painterScaleType});
        } else {
            this.f10126p = painterScaleType;
            setScaleType(PainterScaleType.covertScaleType(painterScaleType));
        }
    }

    public void setPainterImageShapeType(PainterShapeType painterShapeType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1528578084")) {
            iSurgeon.surgeon$dispatch("1528578084", new Object[]{this, painterShapeType});
        } else {
            this.f10127q = painterShapeType;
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
        this.f10132v = str;
        return this;
    }

    public RemoteImageView setVideoCover(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1913228606")) {
            return (RemoteImageView) iSurgeon.surgeon$dispatch("1913228606", new Object[]{this, Boolean.valueOf(z12)});
        }
        this.f10116f = z12;
        return this;
    }

    public RemoteImageView setautoDeciderUrl(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1469026486")) {
            return (RemoteImageView) iSurgeon.surgeon$dispatch("1469026486", new Object[]{this, Boolean.valueOf(z12)});
        }
        this.f10121k = z12;
        return this;
    }

    public void uisizePixel(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2068426306")) {
            iSurgeon.surgeon$dispatch("-2068426306", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f10111a = i12;
        }
    }

    public RequestParams buildRequestParams(String str, Boolean bool, int i12) {
        int i13;
        int i14;
        Drawable drawable;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-738271657")) {
            return (RequestParams) iSurgeon.surgeon$dispatch("-738271657", new Object[]{this, str, bool, Integer.valueOf(i12)});
        }
        RequestParams requestParamsD0 = RequestParams.p().O0(str).y0(i12).d(this.f10119i).d0(this.f10117g);
        requestParamsD0.Q0(this.f10116f);
        if (this.f10120j) {
            if (!this.f10114d || (drawable = this.mDefaultDrawable) == null) {
                Drawable drawable2 = this.mErrorDrawable;
                if (drawable2 != null) {
                    requestParamsD0.o(drawable2);
                } else {
                    int i15 = this.errorDrawableId;
                    if (i15 > 0) {
                        requestParamsD0.n(i15);
                    }
                }
            } else {
                requestParamsD0.o(drawable);
            }
        }
        if (this.f10120j) {
            Drawable drawable3 = this.mDefaultDrawable;
            if (drawable3 != null) {
                requestParamsD0.l0(drawable3);
            } else {
                int i16 = this.defaultDrawableId;
                if (i16 > 0) {
                    requestParamsD0.k0(i16);
                }
            }
        } else {
            requestParamsD0.h0();
        }
        int i17 = this.f10124n;
        if (i17 > 0 && this.f10125o > 0) {
            requestParamsD0.S0(i17).P(this.f10125o);
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        f fVar = this.f10122l;
        if ((fVar == null || fVar.c() <= 0) && layoutParams != null) {
            if (this.f10124n <= 0 && (i14 = layoutParams.width) > 0) {
                requestParamsD0.S0(i14);
            }
            if (this.f10125o <= 0 && (i13 = layoutParams.height) > 0) {
                requestParamsD0.P(i13);
            }
        }
        requestParamsD0.j(this.f10123m);
        if (!this.f10115e) {
            requestParamsD0.l();
        }
        ArrayList arrayList = this.f10113c;
        if (arrayList != null) {
            requestParamsD0.K0(arrayList);
            this.f10113c = null;
        }
        requestParamsD0.x0(this.f10127q);
        requestParamsD0.w0(this.f10126p);
        requestParamsD0.n0(this.f10112b);
        requestParamsD0.q0(this.f10115e);
        requestParamsD0.N0(this.f10111a);
        h hVar = this.f10128r;
        if (hVar != null) {
            requestParamsD0.t0(hVar);
        }
        int i18 = this.f10129s;
        if (i18 > 0) {
            requestParamsD0.k(i18);
        }
        requestParamsD0.e(this.f10130t);
        ArrayList<b> arrayList2 = this.f10131u;
        if (arrayList2 != null) {
            Iterator<b> it = arrayList2.iterator();
            while (it.hasNext()) {
                requestParamsD0.c(it.next());
            }
        }
        requestParamsD0.g(this.f10121k);
        f fVar2 = this.f10122l;
        if (fVar2 != null) {
            requestParamsD0.s0(fVar2);
        }
        if (!TextUtils.isEmpty(this.f10132v)) {
            requestParamsD0.A0(this.f10132v);
        }
        requestParamsD0.p0(this.f10133w);
        requestParamsD0.G = bool;
        return requestParamsD0;
    }

    public void load(String str, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-669441380")) {
            iSurgeon.surgeon$dispatch("-669441380", new Object[]{this, str, Boolean.valueOf(z12)});
        } else {
            a(str, null, z12, 0);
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

    public void load(String str, Boolean bool, boolean z12, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-863369596")) {
            iSurgeon.surgeon$dispatch("-863369596", new Object[]{this, str, bool, Boolean.valueOf(z12), Integer.valueOf(i12)});
        } else {
            a(str, bool, z12, i12);
        }
    }

    public RemoteImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10111a = Integer.MIN_VALUE;
        this.f10112b = RequestParams.Priority.NORMAL;
        this.f10114d = false;
        this.f10118h = false;
        this.scaleType = ImageView.ScaleType.CENTER_CROP;
        this.f10119i = g.a.f10095h;
        this.f10120j = true;
        this.f10121k = true;
        this.f10123m = Bitmap.Config.RGB_565;
        this.f10126p = PainterScaleType.NONE;
        this.f10127q = PainterShapeType.NONE;
        this.f10133w = false;
        if (isInEditMode()) {
            return;
        }
        b(context, attributeSet);
    }
}
