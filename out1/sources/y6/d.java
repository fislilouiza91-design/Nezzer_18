package y6;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.KeyPathElement;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.content.ContentModel;
import com.airbnb.lottie.model.content.ShapeGroup;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements e, m, z6.a.InterfaceC0239a, KeyPathElement {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x6.a f17121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RectF f17122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f17123c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Path f17124d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f17125e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f17126f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f17127g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f17128h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LottieDrawable f17129i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public ArrayList f17130j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final z6.o f17131k;

    public d(LottieDrawable lottieDrawable, BaseLayer baseLayer, ShapeGroup shapeGroup) {
        AnimatableTransform animatableTransform;
        String name = shapeGroup.getName();
        boolean zIsHidden = shapeGroup.isHidden();
        List<ContentModel> items = shapeGroup.getItems();
        ArrayList arrayList = new ArrayList(items.size());
        int i10 = 0;
        for (int i11 = 0; i11 < items.size(); i11++) {
            c content = items.get(i11).toContent(lottieDrawable, baseLayer);
            if (content != null) {
                arrayList.add(content);
            }
        }
        List<ContentModel> items2 = shapeGroup.getItems();
        while (true) {
            if (i10 >= items2.size()) {
                animatableTransform = null;
                break;
            }
            ContentModel contentModel = items2.get(i10);
            if (contentModel instanceof AnimatableTransform) {
                animatableTransform = (AnimatableTransform) contentModel;
                break;
            }
            i10++;
        }
        this(lottieDrawable, baseLayer, name, zIsHidden, arrayList, animatableTransform);
    }

    public final List<m> a() {
        if (this.f17130j == null) {
            this.f17130j = new ArrayList();
            int i10 = 0;
            while (true) {
                ArrayList arrayList = this.f17128h;
                if (i10 >= arrayList.size()) {
                    break;
                }
                c cVar = (c) arrayList.get(i10);
                if (cVar instanceof m) {
                    this.f17130j.add((m) cVar);
                }
                i10++;
            }
        }
        return this.f17130j;
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public final <T> void addValueCallback(T t7, @Nullable e7.c<T> cVar) {
        z6.o oVar = this.f17131k;
        if (oVar != null) {
            oVar.c(t7, cVar);
        }
    }

    @Override // y6.e
    public final void draw(Canvas canvas, Matrix matrix, int i10) {
        if (this.f17127g) {
            return;
        }
        Matrix matrix2 = this.f17123c;
        matrix2.set(matrix);
        z6.o oVar = this.f17131k;
        if (oVar != null) {
            matrix2.preConcat(oVar.e());
            z6.a<Integer, Integer> aVar = oVar.f17423j;
            i10 = (int) (((((aVar == null ? 100 : aVar.f().intValue()) / 100.0f) * i10) / 255.0f) * 255.0f);
        }
        boolean z10 = this.f17129i.f6419t;
        ArrayList arrayList = this.f17128h;
        boolean z11 = false;
        if (z10) {
            int i11 = 0;
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                if ((arrayList.get(i12) instanceof e) && (i11 = i11 + 1) >= 2) {
                    if (i10 == 255) {
                        break;
                    }
                    z11 = true;
                    break;
                }
            }
        }
        if (z11) {
            RectF rectF = this.f17122b;
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
            getBounds(rectF, matrix2, true);
            x6.a aVar2 = this.f17121a;
            aVar2.setAlpha(i10);
            d7.i.e(canvas, rectF, aVar2);
        }
        if (z11) {
            i10 = 255;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Object obj = arrayList.get(size);
            if (obj instanceof e) {
                ((e) obj).draw(canvas, matrix2, i10);
            }
        }
        if (z11) {
            canvas.restore();
        }
    }

    @Override // y6.e
    public final void getBounds(RectF rectF, Matrix matrix, boolean z10) {
        Matrix matrix2 = this.f17123c;
        matrix2.set(matrix);
        z6.o oVar = this.f17131k;
        if (oVar != null) {
            matrix2.preConcat(oVar.e());
        }
        RectF rectF2 = this.f17125e;
        rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
        ArrayList arrayList = this.f17128h;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            c cVar = (c) arrayList.get(size);
            if (cVar instanceof e) {
                ((e) cVar).getBounds(rectF2, matrix2, z10);
                rectF.union(rectF2);
            }
        }
    }

    @Override // y6.c
    public final String getName() {
        throw null;
    }

    @Override // y6.m
    public final Path getPath() {
        Matrix matrix = this.f17123c;
        matrix.reset();
        z6.o oVar = this.f17131k;
        if (oVar != null) {
            matrix.set(oVar.e());
        }
        Path path = this.f17124d;
        path.reset();
        if (!this.f17127g) {
            ArrayList arrayList = this.f17128h;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                c cVar = (c) arrayList.get(size);
                if (cVar instanceof m) {
                    path.addPath(((m) cVar).getPath(), matrix);
                }
            }
        }
        return path;
    }

    @Override // z6.a.InterfaceC0239a
    public final void onValueChanged() {
        this.f17129i.invalidateSelf();
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public final void resolveKeyPath(KeyPath keyPath, int i10, List<KeyPath> list, KeyPath keyPath2) {
        String str = this.f17126f;
        if (!keyPath.matches(str, i10)) {
            return;
        }
        if (!"__container".equals(str)) {
            keyPath2 = keyPath2.addKey(str);
            if (keyPath.fullyResolvesTo(str, i10)) {
                list.add(keyPath2.resolve(this));
            }
        }
        if (!keyPath.propagateToChildren(str, i10)) {
            return;
        }
        int iIncrementDepthBy = keyPath.incrementDepthBy(str, i10) + i10;
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.f17128h;
            if (i11 >= arrayList.size()) {
                return;
            }
            c cVar = (c) arrayList.get(i11);
            if (cVar instanceof KeyPathElement) {
                ((KeyPathElement) cVar).resolveKeyPath(keyPath, iIncrementDepthBy, list, keyPath2);
            }
            i11++;
        }
    }

    @Override // y6.c
    public final void setContents(List<c> list, List<c> list2) {
        int size = list.size();
        ArrayList arrayList = this.f17128h;
        ArrayList arrayList2 = new ArrayList(arrayList.size() + size);
        arrayList2.addAll(list);
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            c cVar = (c) arrayList.get(size2);
            cVar.setContents(arrayList2, arrayList.subList(0, size2));
            arrayList2.add(cVar);
        }
    }

    public d(LottieDrawable lottieDrawable, BaseLayer baseLayer, String str, boolean z10, ArrayList arrayList, @Nullable AnimatableTransform animatableTransform) {
        this.f17121a = new x6.a();
        this.f17122b = new RectF();
        this.f17123c = new Matrix();
        this.f17124d = new Path();
        this.f17125e = new RectF();
        this.f17126f = str;
        this.f17129i = lottieDrawable;
        this.f17127g = z10;
        this.f17128h = arrayList;
        if (animatableTransform != null) {
            z6.o oVarCreateAnimation = animatableTransform.createAnimation();
            this.f17131k = oVarCreateAnimation;
            oVarCreateAnimation.a(baseLayer);
            oVarCreateAnimation.b(this);
        }
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            c cVar = (c) arrayList.get(size);
            if (cVar instanceof j) {
                arrayList2.add((j) cVar);
            }
        }
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ((j) arrayList2.get(size2)).a(arrayList.listIterator(arrayList.size()));
        }
    }
}
