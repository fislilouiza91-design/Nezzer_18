package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AERemoteImageView extends RemoteImageView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public WeakReference<Bitmap> C;

    public AERemoteImageView(Context context) {
        super(context);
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
    public final void c(z4.b bVar, Bitmap bitmap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1925899336")) {
            iSurgeon.surgeon$dispatch("1925899336", new Object[]{this, bVar, bitmap});
            return;
        }
        Matrix imageMatrix = getImageMatrix();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        Rect rect = new Rect();
        Gravity.apply(SecExceptionCode.SEC_ERROR_SET_GLOBAL_USER_DATA, getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight(), getDrawable().getBounds(), rect);
        if (imageMatrix == null && paddingTop == 0 && paddingBottom == 0) {
            bVar.drawBitmap(bitmap, null, rect, new Paint(2));
            return;
        }
        int saveCount = bVar.getSaveCount();
        bVar.save();
        if (getCropToPadding()) {
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            bVar.clipRect(scrollX + paddingBottom, scrollY + paddingTop, ((getRight() + scrollX) - getLeft()) - getPaddingRight(), ((getBottom() + scrollY) - getTop()) - getPaddingBottom());
        }
        bVar.translate(paddingBottom, paddingTop);
        if (imageMatrix != null) {
            bVar.concat(imageMatrix);
        }
        bVar.drawBitmap(bitmap, null, rect, new Paint(2));
        bVar.restoreToCount(saveCount);
    }

    public final void d(nf1.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1445692921")) {
            return;
        }
        Bitmap firstFrame = cVar.getFirstFrame();
        if (firstFrame == null) {
            firstFrame = cVar.getCurrentFrame();
        }
        if (firstFrame != null) {
            this.C = new WeakReference<>(firstFrame.copy(Bitmap.Config.ARGB_8888, true));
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
    public void onDraw(Canvas canvas) {
        WeakReference<Bitmap> weakReference;
        Bitmap bitmap;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "23151937")) {
            iSurgeon.surgeon$dispatch("23151937", new Object[]{this, canvas});
            return;
        }
        try {
            if (this.C == null && (getDrawable() instanceof nf1.c)) {
                d((nf1.c) getDrawable());
            }
            if ((canvas instanceof z4.b) && (getDrawable() instanceof nf1.c) && (weakReference = this.C) != null && (bitmap = weakReference.get()) != null) {
                c((z4.b) canvas, bitmap);
                return;
            }
        } catch (Exception e) {
            ph.e.i(ah1.d.a(e, new StringBuilder("AERemoteImageView setImageDrawable exception ")), new Object[0]);
        }
        super.onDraw(canvas);
    }

    public void setImageDrawable(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-617772364")) {
            iSurgeon.surgeon$dispatch("-617772364", new Object[]{this, drawable});
            return;
        }
        try {
            if (drawable instanceof nf1.c) {
                d((nf1.c) drawable);
            }
        } catch (Exception e) {
            ph.e.i(ah1.d.a(e, new StringBuilder("AERemoteImageView setImageDrawable exception ")), new Object[0]);
        }
        super.setImageDrawable(drawable);
    }

    public AERemoteImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
