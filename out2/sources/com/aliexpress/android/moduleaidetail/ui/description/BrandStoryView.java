package com.aliexpress.android.moduleaidetail.ui.description;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eRÄ\u0001\u0010 \u001aO\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\f\u0018\u00010\u000f2S\u0010\u0019\u001aO\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\f\u0018\u00010\u000f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0092\u0001\u0010*\u001a6\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u0015¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\f\u0018\u00010!2:\u0010\u0019\u001a6\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u0015¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\f\u0018\u00010!8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R.\u00102\u001a\u0004\u0018\u00010+2\b\u0010\u0019\u001a\u0004\u0018\u00010+8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/description/BrandStoryView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/alibaba/fastjson/JSONObject;", "materials", "Lcom/aliexpress/android/moduleaidetail/ui/description/MainPicBlurTool;", "blurTool", "Lkotlin/l;", "bind", "(Lcom/alibaba/fastjson/JSONObject;Lcom/aliexpress/android/moduleaidetail/ui/description/MainPicBlurTool;)V", "Lkotlin/Function3;", "Landroid/widget/ImageView;", "Lkotlin/ParameterName;", "name", "imageView", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "imageUrls", InitSecurityBridge.BLANK_STRING, "position", "value", "w", "Lkv1/q;", "getOnImageClick", "()Lkv1/q;", "setOnImageClick", "(Lkv1/q;)V", "onImageClick", "Lkotlin/Function2;", "coverUrl", "videoUrl", "x", "Lkv1/p;", "getOnVideoClick", "()Lkv1/p;", "setOnVideoClick", "(Lkv1/p;)V", "onVideoClick", "Lj50/a;", "y", "Lj50/a;", "getDetailTracker", "()Lj50/a;", "setDetailTracker", "(Lj50/a;)V", "detailTracker", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class BrandStoryView extends ConstraintLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final RemoteImageView m;

    @NotNull
    public final RemoteImageView n;

    @NotNull
    public final RemoteImageView o;

    @NotNull
    public final RemoteImageView p;

    @Nullable
    public Pair<String, Bitmap> q;

    @NotNull
    public final AppCompatTextView r;

    @NotNull
    public final RecyclerView s;

    @NotNull
    public final LinearLayout t;

    @NotNull
    public final FrameLayout u;

    @NotNull
    public final g v;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @Nullable
    public kv1.q<? super ImageView, ? super List<String>, ? super Integer, kotlin.l> onImageClick;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    @Nullable
    public kv1.p<? super String, ? super String, kotlin.l> onVideoClick;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    @Nullable
    public j50.a detailTracker;

    public static final class a extends RecyclerView.ItemDecoration {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        public final void getItemOffsets(@NotNull Rect rect, @NotNull View view, @NotNull RecyclerView recyclerView, @NotNull RecyclerView.State state) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "177459623")) {
                iSurgeon.surgeon$dispatch("177459623", new Object[]{this, rect, view, recyclerView, state});
                return;
            }
            kotlin.jvm.internal.i.f(rect, "outRect");
            kotlin.jvm.internal.i.f(view, "view");
            kotlin.jvm.internal.i.f(recyclerView, "parent");
            kotlin.jvm.internal.i.f(state, "state");
            StaggeredGridLayoutManager.LayoutParams layoutParams = view.getLayoutParams();
            StaggeredGridLayoutManager.LayoutParams layoutParams2 = layoutParams instanceof StaggeredGridLayoutManager.LayoutParams ? layoutParams : null;
            if (layoutParams2 == null) {
                return;
            }
            Context context = this.a;
            int iA = com.aliexpress.service.utils.a.a(context, 6.0f);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            if (!layoutParams2.isFullSpan() && layoutParams2.getSpanIndex() == 1) {
                rect.top = iA;
            }
            if (childAdapterPosition != 0) {
                if (childAdapterPosition == 1 && !layoutParams2.isFullSpan() && layoutParams2.getSpanIndex() == 1) {
                    return;
                }
                if (com.aliexpress.service.utils.a.p(context)) {
                    rect.right = iA;
                } else {
                    rect.left = iA;
                }
            }
        }
    }

    public static final class b implements View.OnLayoutChangeListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ int a;
        public final /* synthetic */ BrandStoryView b;

        public b(int i, BrandStoryView brandStoryView) {
            this.a = i;
            this.b = brandStoryView;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(@NotNull View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2145222242")) {
                iSurgeon.surgeon$dispatch("-2145222242", new Object[]{this, view, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8)});
                return;
            }
            kotlin.jvm.internal.i.f(view, "view");
            view.removeOnLayoutChangeListener(this);
            int iCeil = (int) Math.ceil(((double) this.a) / 2.0d);
            int i9 = iCeil >= 1 ? iCeil : 1;
            BrandStoryView brandStoryView = this.b;
            int width = brandStoryView.s.getWidth() / i9;
            if (width > 0) {
                brandStoryView.v.q(Integer.valueOf(width));
                brandStoryView.v.notifyDataSetChanged();
            }
        }
    }

    public static final class c implements we.h<Drawable> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View, com.aliexpress.android.moduleaidetail.ui.description.BrandStoryView] */
        public final boolean a(ImageView imageView, Object obj) {
            ViewGroup.LayoutParams layoutParams;
            Drawable drawable = (Drawable) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1506842564")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1506842564", new Object[]{this, imageView, drawable})).booleanValue();
            }
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            ?? r2 = BrandStoryView.this;
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                ViewGroup.LayoutParams layoutParams2 = r2.p.getLayoutParams();
                int iA = (int) ((intrinsicWidth / intrinsicHeight) * (layoutParams2 != null ? layoutParams2.height : com.aliexpress.service.utils.a.a(r2.getContext(), 16.0f)));
                if (iA > 0 && (layoutParams = r2.p.getLayoutParams()) != null) {
                    layoutParams.width = iA;
                    r2.p.requestLayout();
                }
            }
            r2.p.setImageDrawable(drawable);
            return true;
        }

        public final boolean b(@Nullable ImageView imageView) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-844646770")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-844646770", new Object[]{this, imageView})).booleanValue();
            }
            return false;
        }
    }

    public static final class d implements we.h<Drawable> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ MainPicBlurTool a;
        public final /* synthetic */ BrandStoryView b;
        public final /* synthetic */ String c;

        public d(MainPicBlurTool mainPicBlurTool, BrandStoryView brandStoryView, String str) {
            this.a = mainPicBlurTool;
            this.b = brandStoryView;
            this.c = str;
        }

        public final boolean a(ImageView imageView, Object obj) {
            Drawable drawable = (Drawable) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-584237313")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-584237313", new Object[]{this, imageView, drawable})).booleanValue();
            }
            boolean zE = z.a.e();
            final BrandStoryView brandStoryView = this.b;
            if (zE) {
                WeakReference weakReference = new WeakReference(brandStoryView.n);
                final String str = this.c;
                this.a.b(weakReference, drawable, new kv1.l<Bitmap, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.description.BrandStoryView$loadBgWithBlur$1$onHandleResourceReady$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((Bitmap) obj2);
                        return kotlin.l.a;
                    }

                    public final void invoke(@Nullable Bitmap bitmap) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "776017278")) {
                            iSurgeon2.surgeon$dispatch("776017278", new Object[]{this, bitmap});
                        } else {
                            if (bitmap == null || bitmap.isRecycled()) {
                                return;
                            }
                            brandStoryView.q = new Pair(str, bitmap);
                        }
                    }
                });
            } else {
                brandStoryView.n.setImageDrawable(drawable);
            }
            return false;
        }

        public final boolean b(@Nullable ImageView imageView) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1137262669")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1137262669", new Object[]{this, imageView})).booleanValue();
            }
            return false;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public BrandStoryView(@NotNull Context context) {
        kotlin.jvm.internal.i.f(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static /* synthetic */ void bind$default(BrandStoryView brandStoryView, JSONObject jSONObject, MainPicBlurTool mainPicBlurTool, int i, Object obj) {
        if ((i & 2) != 0) {
            mainPicBlurTool = null;
        }
        brandStoryView.bind(jSONObject, mainPicBlurTool);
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
    public final void bind(@Nullable JSONObject materials, @Nullable MainPicBlurTool blurTool) {
        boolean z;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-543241153")) {
            iSurgeon.surgeon$dispatch("-543241153", new Object[]{this, materials, blurTool});
            return;
        }
        if (materials == null) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        String string = materials.getString("backgroundImage");
        RemoteImageView remoteImageView = this.n;
        RemoteImageView remoteImageView2 = this.m;
        if (string == null || string.length() == 0) {
            remoteImageView2.setImageDrawable((Drawable) null);
            remoteImageView.setImageDrawable((Drawable) null);
            setBackgroundColor(-1);
        } else {
            setBackgroundColor(0);
            remoteImageView2.setTag(string);
            Pair<String, Bitmap> pair = this.q;
            if (pair == null || !kotlin.jvm.internal.i.a(pair.getFirst(), string)) {
                c(string, blurTool);
            } else if (((Bitmap) pair.getSecond()).isRecycled()) {
                this.q = null;
                c(string, blurTool);
            } else {
                remoteImageView2.load(string);
                remoteImageView.setImageBitmap((Bitmap) pair.getSecond());
            }
        }
        String string2 = materials.getString("logoUrl");
        String str = InitSecurityBridge.BLANK_STRING;
        if (string2 == null) {
            string2 = InitSecurityBridge.BLANK_STRING;
        }
        String string3 = materials.getString("logoText");
        if (string3 != null) {
            str = string3;
        }
        int length = string2.length();
        LinearLayout linearLayout = this.t;
        if (length == 0 && str.length() == 0) {
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setVisibility(0);
            this.o.load(string2);
            RemoteImageView remoteImageView3 = this.p;
            ViewGroup.LayoutParams layoutParams = remoteImageView3.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.LayoutParams layoutParams2 = remoteImageView3.getLayoutParams();
                layoutParams.width = layoutParams2 != null ? layoutParams2.height : com.aliexpress.service.utils.a.a(getContext(), 16.0f);
            }
            remoteImageView3.requestLayout();
            if (str.length() > 0) {
                remoteImageView3.setImageLoadListener(new c());
                remoteImageView3.load(str);
            } else {
                remoteImageView3.setImageDrawable((Drawable) null);
            }
        }
        String string4 = materials.getString("description");
        AppCompatTextView appCompatTextView = this.r;
        if (string4 == null || string4.length() == 0) {
            appCompatTextView.setVisibility(8);
        } else {
            appCompatTextView.setVisibility(0);
            appCompatTextView.setText(string4);
        }
        ArrayList arrayList = new ArrayList();
        String string5 = materials.getString("videoCoverUrl");
        String string6 = materials.getString("videoUrl");
        if (string5 != null && string5.length() != 0 && string6 != null && string6.length() != 0) {
            arrayList.add(new i(0, string5, string6));
        }
        String string7 = materials.getString("displayImages");
        if (string7 != null) {
            List listM = w.M(string7, new String[]{","}, 0, 6);
            ArrayList arrayList2 = new ArrayList(kotlin.collections.s.m(listM));
            Iterator it = listM.iterator();
            while (it.hasNext()) {
                arrayList2.add(w.X((String) it.next()).toString());
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : arrayList2) {
                if (!w.E((String) obj)) {
                    arrayList3.add(obj);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                arrayList.add(new i(1, (String) it2.next(), null));
            }
        }
        boolean zIsEmpty = arrayList.isEmpty();
        FrameLayout frameLayout = this.u;
        if (zIsEmpty) {
            frameLayout.setVisibility(8);
            return;
        }
        frameLayout.setVisibility(0);
        g gVar = this.v;
        gVar.u(arrayList);
        if (arrayList.isEmpty()) {
            z = false;
            break;
        }
        Iterator it3 = arrayList.iterator();
        while (true) {
            if (it3.hasNext()) {
                if (((i) it3.next()).b() == 0) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                if (((i) it4.next()).b() == 1 && (i = i + 1) < 0) {
                    kotlin.collections.r.k();
                    throw null;
                }
            }
        }
        if (z || 1 > i || i >= 5) {
            gVar.q(null);
            return;
        }
        gVar.q(null);
        WeakHashMap weakHashMap = ViewCompat.a;
        RecyclerView recyclerView = this.s;
        if (!ViewCompat.g.c(recyclerView) || recyclerView.isLayoutRequested()) {
            recyclerView.addOnLayoutChangeListener(new b(i, this));
            return;
        }
        int iCeil = (int) Math.ceil(((double) i) / 2.0d);
        int width = this.s.getWidth() / (iCeil >= 1 ? iCeil : 1);
        if (width > 0) {
            this.v.q(Integer.valueOf(width));
            this.v.notifyDataSetChanged();
        }
    }

    public final void c(String str, MainPicBlurTool mainPicBlurTool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "736092068")) {
            iSurgeon.surgeon$dispatch("736092068", new Object[]{this, str, mainPicBlurTool});
            return;
        }
        RemoteImageView remoteImageView = this.m;
        if (mainPicBlurTool == null) {
            this.n.setImageDrawable((Drawable) null);
            remoteImageView.load(str);
        } else {
            remoteImageView.setImageLoadListener(new d(mainPicBlurTool, this, str));
            remoteImageView.load(str);
        }
    }

    @Nullable
    public final j50.a getDetailTracker() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1554481509") ? (j50.a) iSurgeon.surgeon$dispatch("-1554481509", new Object[]{this}) : this.detailTracker;
    }

    @Nullable
    public final kv1.q<ImageView, List<String>, Integer, kotlin.l> getOnImageClick() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "584763250") ? (kv1.q) iSurgeon.surgeon$dispatch("584763250", new Object[]{this}) : this.onImageClick;
    }

    @Nullable
    public final kv1.p<String, String, kotlin.l> getOnVideoClick() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-672065485") ? (kv1.p) iSurgeon.surgeon$dispatch("-672065485", new Object[]{this}) : this.onVideoClick;
    }

    public final void setDetailTracker(@Nullable j50.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "117541857")) {
            iSurgeon.surgeon$dispatch("117541857", new Object[]{this, aVar});
        } else {
            this.detailTracker = aVar;
            this.v.p(aVar);
        }
    }

    public final void setOnImageClick(@Nullable kv1.q<? super ImageView, ? super List<String>, ? super Integer, kotlin.l> qVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1104966176")) {
            iSurgeon.surgeon$dispatch("1104966176", new Object[]{this, qVar});
        } else {
            this.onImageClick = qVar;
            this.v.s(qVar);
        }
    }

    public final void setOnVideoClick(@Nullable kv1.p<? super String, ? super String, kotlin.l> pVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "797952225")) {
            iSurgeon.surgeon$dispatch("797952225", new Object[]{this, pVar});
        } else {
            this.onVideoClick = pVar;
            this.v.t(pVar);
        }
    }

    public /* synthetic */ BrandStoryView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public BrandStoryView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        g gVar = new g();
        this.v = gVar;
        LayoutInflater.from(context).inflate(2131558671, (ViewGroup) this, true);
        RemoteImageView remoteImageViewFindViewById = findViewById(2131364129);
        kotlin.jvm.internal.i.e(remoteImageViewFindViewById, "findViewById(R.id.iv_brand_story_bg)");
        this.m = remoteImageViewFindViewById;
        RemoteImageView remoteImageViewFindViewById2 = findViewById(2131364130);
        kotlin.jvm.internal.i.e(remoteImageViewFindViewById2, "findViewById(R.id.iv_brand_story_blur)");
        this.n = remoteImageViewFindViewById2;
        RemoteImageView remoteImageViewFindViewById3 = findViewById(2131364131);
        kotlin.jvm.internal.i.e(remoteImageViewFindViewById3, "findViewById(R.id.iv_brand_story_logo)");
        this.o = remoteImageViewFindViewById3;
        RemoteImageView remoteImageViewFindViewById4 = findViewById(2131364132);
        kotlin.jvm.internal.i.e(remoteImageViewFindViewById4, "findViewById(R.id.iv_brand_story_title)");
        this.p = remoteImageViewFindViewById4;
        AppCompatTextView appCompatTextViewFindViewById = findViewById(2131367110);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById, "findViewById(R.id.tv_brand_story_desc)");
        this.r = appCompatTextViewFindViewById;
        RecyclerView recyclerViewFindViewById = findViewById(2131366145);
        kotlin.jvm.internal.i.e(recyclerViewFindViewById, "findViewById(R.id.rv_brand_story_media)");
        RecyclerView recyclerView = recyclerViewFindViewById;
        this.s = recyclerView;
        View viewFindViewById = findViewById(2131364611);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.ll_brand_story_title_row)");
        this.t = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(2131364610);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.ll_brand_story_media_container)");
        this.u = (FrameLayout) viewFindViewById2;
        StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(2, 0);
        staggeredGridLayoutManager.setReverseLayout(com.aliexpress.service.utils.a.p(context));
        recyclerView.setLayoutManager(staggeredGridLayoutManager);
        recyclerView.setOverScrollMode(2);
        recyclerView.addItemDecoration(new a(context));
        recyclerView.setAdapter(gVar);
    }
}
