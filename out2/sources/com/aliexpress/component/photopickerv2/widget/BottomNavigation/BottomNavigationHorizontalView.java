package com.aliexpress.component.photopickerv2.widget.BottomNavigation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.transition.TransitionSet;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.google.android.material.bottomnavigation.BottomNavigationItemView;
import com.google.android.material.bottomnavigation.BottomNavigationMenuView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class BottomNavigationHorizontalView extends BottomNavigationView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public float a;
    public float b;
    public float c;
    public boolean d;
    public float e;
    public float f;
    public boolean g;
    public boolean h;
    public int i;
    public boolean j;
    public ViewPager k;
    public c l;
    public b m;
    public BottomNavigationMenuView n;
    public BottomNavigationItemView[] o;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ ImageView a;

        public a(ImageView imageView) {
            this.a = imageView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1656666968")) {
                iSurgeon.surgeon$dispatch("-1656666968", new Object[]{this});
            } else {
                BottomNavigationHorizontalView bottomNavigationHorizontalView = BottomNavigationHorizontalView.this;
                bottomNavigationHorizontalView.setItemHeight(bottomNavigationHorizontalView.i - this.a.getMeasuredHeight());
            }
        }
    }

    public static class b implements ViewPager.h {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final WeakReference<BottomNavigationHorizontalView> a;

        public b(BottomNavigationHorizontalView bottomNavigationHorizontalView) {
            this.a = new WeakReference<>(bottomNavigationHorizontalView);
        }

        public final void onPageScrollStateChanged(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1867062421")) {
                iSurgeon.surgeon$dispatch("-1867062421", new Object[]{this, Integer.valueOf(i)});
            }
        }

        public final void onPageScrolled(int i, float f, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1359934710")) {
                iSurgeon.surgeon$dispatch("-1359934710", new Object[]{this, Integer.valueOf(i), Float.valueOf(f), Integer.valueOf(i2)});
            }
        }

        public final void onPageSelected(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-810746762")) {
                iSurgeon.surgeon$dispatch("-810746762", new Object[]{this, Integer.valueOf(i)});
                return;
            }
            BottomNavigationHorizontalView bottomNavigationHorizontalView = this.a.get();
            if (bottomNavigationHorizontalView != null) {
                bottomNavigationHorizontalView.setCurrentItem(i);
            }
        }
    }

    public static class c implements BottomNavigationView.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public BottomNavigationView.b a;
        public final WeakReference<ViewPager> b;
        public final boolean c;
        public final SparseIntArray d;
        public int e = -1;

        public c(ViewPager viewPager, BottomNavigationHorizontalView bottomNavigationHorizontalView, boolean z, BottomNavigationView.b bVar) {
            this.b = new WeakReference<>(viewPager);
            this.a = bVar;
            this.c = z;
            Menu menu = bottomNavigationHorizontalView.getMenu();
            int size = menu.size();
            this.d = new SparseIntArray(size);
            for (int i = 0; i < size; i++) {
                this.d.put(menu.getItem(i).getItemId(), i);
            }
        }

        public final boolean a(@NonNull MenuItem menuItem) {
            ViewPager viewPager;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2115547916")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("2115547916", new Object[]{this, menuItem})).booleanValue();
            }
            SparseIntArray sparseIntArray = this.d;
            int i = sparseIntArray.get(menuItem.getItemId());
            if (this.e == i) {
                return true;
            }
            BottomNavigationView.b bVar = this.a;
            if ((bVar != null && !bVar.a(menuItem)) || (viewPager = this.b.get()) == null) {
                return false;
            }
            viewPager.setCurrentItem(sparseIntArray.get(menuItem.getItemId()), this.c);
            this.e = i;
            return true;
        }

        public final void b(BottomNavigationView.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1607743839")) {
                iSurgeon.surgeon$dispatch("1607743839", new Object[]{this, bVar});
            } else {
                this.a = bVar;
            }
        }
    }

    public BottomNavigationHorizontalView(Context context) {
        super(context);
        this.j = true;
        init();
    }

    public static void access$000(BottomNavigationHorizontalView bottomNavigationHorizontalView) {
        bottomNavigationHorizontalView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-488862842")) {
            iSurgeon.surgeon$dispatch("-488862842", new Object[]{bottomNavigationHorizontalView});
            return;
        }
        if (bottomNavigationHorizontalView.j) {
            bottomNavigationHorizontalView.getBottomNavigationMenuView();
            ViewGroup[] bottomNavigationItemViews = bottomNavigationHorizontalView.getBottomNavigationItemViews();
            int currentItem = bottomNavigationHorizontalView.getCurrentItem();
            for (ViewGroup viewGroup : bottomNavigationItemViews) {
                TextView textView = (TextView) bottomNavigationHorizontalView.a(viewGroup.getClass(), viewGroup, "largeLabel");
                TextView textView2 = (TextView) bottomNavigationHorizontalView.a(viewGroup.getClass(), viewGroup, "smallLabel");
                textView.clearAnimation();
                textView2.clearAnimation();
                boolean zBooleanValue = ((Boolean) bottomNavigationHorizontalView.a(viewGroup.getClass(), viewGroup, "isShifting")).booleanValue();
                boolean z = viewGroup.getItemPosition() == currentItem;
                if (zBooleanValue) {
                    if (z) {
                        textView.setVisibility(0);
                    } else {
                        textView.setVisibility(4);
                    }
                    textView2.setVisibility(4);
                } else if (z) {
                    textView.setVisibility(0);
                    textView2.setVisibility(4);
                } else {
                    textView.setVisibility(4);
                    textView2.setVisibility(0);
                }
            }
        }
    }

    public static int dp2px(Context context, float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-951763454") ? ((Integer) iSurgeon.surgeon$dispatch("-951763454", new Object[]{context, Float.valueOf(f)})).intValue() : (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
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
    private BottomNavigationMenuView getBottomNavigationMenuView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "646126986")) {
            return (BottomNavigationMenuView) iSurgeon.surgeon$dispatch("646126986", new Object[]{this});
        }
        if (this.n == null) {
            this.n = (BottomNavigationMenuView) a(BottomNavigationView.class, this, "menuView");
        }
        return this.n;
    }

    public static int getFontHeight(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1185072218")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1185072218", new Object[]{Float.valueOf(f)})).intValue();
        }
        Paint paint = new Paint();
        paint.setTextSize(f);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        return ((int) Math.ceil(fontMetrics.descent - fontMetrics.top)) + 2;
    }

    public final Object a(Class cls, ViewGroup viewGroup, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-63871920")) {
            return iSurgeon.surgeon$dispatch("-63871920", new Object[]{this, cls, viewGroup, str});
        }
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField.get(viewGroup);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return null;
        } catch (NoSuchFieldException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public final void b(Class cls, ViewGroup viewGroup, String str, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1998864370")) {
            iSurgeon.surgeon$dispatch("1998864370", new Object[]{this, cls, viewGroup, str, obj});
            return;
        }
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            declaredField.set(viewGroup, obj);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (NoSuchFieldException e2) {
            e2.printStackTrace();
        }
    }

    public void enableAnimation(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2026827792")) {
            iSurgeon.surgeon$dispatch("-2026827792", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        BottomNavigationMenuView bottomNavigationMenuView = getBottomNavigationMenuView();
        for (ViewGroup viewGroup : getBottomNavigationItemViews()) {
            TextView textView = (TextView) a(viewGroup.getClass(), viewGroup, "largeLabel");
            TextView textView2 = (TextView) a(viewGroup.getClass(), viewGroup, "smallLabel");
            if (!z) {
                if (!this.d) {
                    this.d = true;
                    this.a = ((Float) a(viewGroup.getClass(), viewGroup, "shiftAmount")).floatValue();
                    this.b = ((Float) a(viewGroup.getClass(), viewGroup, "scaleUpFactor")).floatValue();
                    this.c = ((Float) a(viewGroup.getClass(), viewGroup, "scaleDownFactor")).floatValue();
                    this.e = textView.getTextSize();
                    this.f = textView2.getTextSize();
                }
                b(viewGroup.getClass(), viewGroup, "shiftAmount", 0);
                b(viewGroup.getClass(), viewGroup, "scaleUpFactor", 1);
                b(viewGroup.getClass(), viewGroup, "scaleDownFactor", 1);
                textView.setTextSize(0, this.f);
            } else {
                if (!this.d) {
                    return;
                }
                b(viewGroup.getClass(), viewGroup, "shiftAmount", Float.valueOf(this.a));
                b(viewGroup.getClass(), viewGroup, "scaleUpFactor", Float.valueOf(this.b));
                b(viewGroup.getClass(), viewGroup, "scaleDownFactor", Float.valueOf(this.c));
                textView.setTextSize(0, this.e);
            }
        }
        bottomNavigationMenuView.updateMenuView();
    }

    public void enableItemShiftingMode(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-972242296")) {
            iSurgeon.surgeon$dispatch("-972242296", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        BottomNavigationMenuView bottomNavigationMenuView = getBottomNavigationMenuView();
        for (ViewGroup viewGroup : getBottomNavigationItemViews()) {
            b(viewGroup.getClass(), viewGroup, "isShifting", Boolean.valueOf(z));
        }
        bottomNavigationMenuView.updateMenuView();
    }

    public void enableShiftingMode(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1304099541")) {
            iSurgeon.surgeon$dispatch("1304099541", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        BottomNavigationMenuView bottomNavigationMenuView = getBottomNavigationMenuView();
        b(bottomNavigationMenuView.getClass(), bottomNavigationMenuView, "isShifting", Boolean.valueOf(z));
        bottomNavigationMenuView.updateMenuView();
    }

    public BottomNavigationItemView getBottomNavigationItemView(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1421960267") ? (BottomNavigationItemView) iSurgeon.surgeon$dispatch("-1421960267", new Object[]{this, Integer.valueOf(i)}) : getBottomNavigationItemViews()[i];
    }

    public BottomNavigationItemView[] getBottomNavigationItemViews() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "339916412")) {
            return (BottomNavigationItemView[]) iSurgeon.surgeon$dispatch("339916412", new Object[]{this});
        }
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.o;
        if (bottomNavigationItemViewArr != null) {
            return bottomNavigationItemViewArr;
        }
        BottomNavigationMenuView bottomNavigationMenuView = getBottomNavigationMenuView();
        BottomNavigationItemView[] bottomNavigationItemViewArr2 = (BottomNavigationItemView[]) a(bottomNavigationMenuView.getClass(), bottomNavigationMenuView, "buttons");
        this.o = bottomNavigationItemViewArr2;
        return bottomNavigationItemViewArr2;
    }

    public int getCurrentItem() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1732912610")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1732912610", new Object[]{this})).intValue();
        }
        BottomNavigationItemView[] bottomNavigationItemViews = getBottomNavigationItemViews();
        Menu menu = getMenu();
        for (int i = 0; i < bottomNavigationItemViews.length; i++) {
            if (menu.getItem(i).isChecked()) {
                return i;
            }
        }
        return 0;
    }

    public ImageView getIconAt(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1536025680") ? (ImageView) iSurgeon.surgeon$dispatch("-1536025680", new Object[]{this, Integer.valueOf(i)}) : (ImageView) a(BottomNavigationItemView.class, getBottomNavigationItemView(i), AEDetailRichTextBannerItem.TYPE_ICON);
    }

    public int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-131220526")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-131220526", new Object[]{this})).intValue();
        }
        BottomNavigationItemView[] bottomNavigationItemViews = getBottomNavigationItemViews();
        if (bottomNavigationItemViews == null) {
            return 0;
        }
        return bottomNavigationItemViews.length;
    }

    public int getItemHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1557192744")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1557192744", new Object[]{this})).intValue();
        }
        BottomNavigationMenuView bottomNavigationMenuView = getBottomNavigationMenuView();
        return ((Integer) a(bottomNavigationMenuView.getClass(), bottomNavigationMenuView, "itemHeight")).intValue();
    }

    public TextView getLargeLabelAt(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "625670100") ? (TextView) iSurgeon.surgeon$dispatch("625670100", new Object[]{this, Integer.valueOf(i)}) : (TextView) a(BottomNavigationItemView.class, getBottomNavigationItemView(i), "largeLabel");
    }

    public int getMenuItemPosition(MenuItem menuItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "229969508")) {
            return ((Integer) iSurgeon.surgeon$dispatch("229969508", new Object[]{this, menuItem})).intValue();
        }
        int itemId = menuItem.getItemId();
        Menu menu = getMenu();
        int size = menu.size();
        for (int i = 0; i < size; i++) {
            if (menu.getItem(i).getItemId() == itemId) {
                return i;
            }
        }
        return -1;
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
    public BottomNavigationView.b getOnNavigationItemSelectedListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1840687110") ? (BottomNavigationView.b) iSurgeon.surgeon$dispatch("1840687110", new Object[]{this}) : (BottomNavigationView.b) a(BottomNavigationView.class, this, "selectedListener");
    }

    public TextView getSmallLabelAt(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "212691592") ? (TextView) iSurgeon.surgeon$dispatch("212691592", new Object[]{this, Integer.valueOf(i)}) : (TextView) a(BottomNavigationItemView.class, getBottomNavigationItemView(i), "smallLabel");
    }

    public final void init() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1989156245")) {
            iSurgeon.surgeon$dispatch("1989156245", new Object[]{this});
            return;
        }
        try {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1892454286")) {
                iSurgeon2.surgeon$dispatch("1892454286", new Object[]{this});
            } else {
                BottomNavigationMenuView bottomNavigationMenuView = getBottomNavigationMenuView();
                ((TransitionSet) a(bottomNavigationMenuView.getClass(), bottomNavigationMenuView, "set")).N(new vd0.a(this));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setCurrentItem(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1194220440")) {
            iSurgeon.surgeon$dispatch("-1194220440", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        if (i >= 0 && i < getMaxItemCount()) {
            BottomNavigationMenuView bottomNavigationMenuView = getBottomNavigationMenuView();
            ((View.OnClickListener) a(bottomNavigationMenuView.getClass(), bottomNavigationMenuView, "onClickListener")).onClick(getBottomNavigationItemViews()[i]);
        } else {
            throw new ArrayIndexOutOfBoundsException("item is out of bounds, we expected 0 - " + (getMaxItemCount() - 1) + ". Actually " + i);
        }
    }

    public void setIconMarginTop(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "305146937")) {
            iSurgeon.surgeon$dispatch("305146937", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            b(BottomNavigationItemView.class, getBottomNavigationItemView(i), "defaultMargin", Integer.valueOf(i2));
            this.n.updateMenuView();
        }
    }

    public void setIconSize(float f, float f2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1395714583")) {
            iSurgeon.surgeon$dispatch("-1395714583", new Object[]{this, Float.valueOf(f), Float.valueOf(f2)});
            return;
        }
        int itemCount = getItemCount();
        for (int i = 0; i < itemCount; i++) {
            setIconSizeAt(i, f, f2);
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
    public void setIconSizeAt(int i, float f, float f2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1806569613")) {
            iSurgeon.surgeon$dispatch("1806569613", new Object[]{this, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2)});
            return;
        }
        ImageView iconAt = getIconAt(i);
        ViewGroup.LayoutParams layoutParams = iconAt.getLayoutParams();
        layoutParams.width = dp2px(getContext(), f);
        layoutParams.height = dp2px(getContext(), f2);
        iconAt.setLayoutParams(layoutParams);
        this.n.updateMenuView();
    }

    public void setIconTintList(int i, ColorStateList colorStateList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1835686448")) {
            iSurgeon.surgeon$dispatch("1835686448", new Object[]{this, Integer.valueOf(i), colorStateList});
        } else {
            getBottomNavigationItemView(i).setIconTintList(colorStateList);
        }
    }

    public void setIconVisibility(boolean z) {
        ImageView imageView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1607982564")) {
            iSurgeon.surgeon$dispatch("-1607982564", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        BottomNavigationMenuView bottomNavigationMenuView = getBottomNavigationMenuView();
        ViewGroup[] bottomNavigationItemViews = getBottomNavigationItemViews();
        for (ViewGroup viewGroup : bottomNavigationItemViews) {
            ((ImageView) a(viewGroup.getClass(), viewGroup, AEDetailRichTextBannerItem.TYPE_ICON)).setVisibility(z ? 0 : 4);
        }
        if (!z) {
            if (!this.h) {
                this.h = true;
                this.i = getItemHeight();
            }
            ViewGroup viewGroup2 = bottomNavigationItemViews[0];
            if (viewGroup2 != null && (imageView = (ImageView) a(viewGroup2.getClass(), viewGroup2, AEDetailRichTextBannerItem.TYPE_ICON)) != null) {
                imageView.post(new a(imageView));
            }
        } else if (!this.h) {
            return;
        } else {
            setItemHeight(this.i);
        }
        bottomNavigationMenuView.updateMenuView();
    }

    public void setIconsMarginTop(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "113725357")) {
            iSurgeon.surgeon$dispatch("113725357", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        for (int i2 = 0; i2 < getItemCount(); i2++) {
            setIconMarginTop(i2, i);
        }
    }

    public void setImageAndIconHorizontal(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1461216810")) {
            iSurgeon.surgeon$dispatch("1461216810", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        BottomNavigationMenuView bottomNavigationMenuView = getBottomNavigationMenuView();
        for (ViewGroup viewGroup : getBottomNavigationItemViews()) {
            TextView textView = (TextView) a(viewGroup.getClass(), viewGroup, "largeLabel");
            TextView textView2 = (TextView) a(viewGroup.getClass(), viewGroup, "smallLabel");
            Drawable drawable = ((ImageView) a(viewGroup.getClass(), viewGroup, AEDetailRichTextBannerItem.TYPE_ICON)).getDrawable();
            if (drawable != null) {
                drawable.setBounds(0, 0, drawable.getMinimumWidth() + i, drawable.getMinimumHeight() + i);
                textView2.setCompoundDrawables(drawable, null, null, null);
                textView2.setCompoundDrawablePadding(i2);
                textView.setCompoundDrawables(drawable, null, null, null);
                textView.setCompoundDrawablePadding(i2);
            }
        }
        setItemHeight(getFontHeight(15.0f) + getItemHeight());
        bottomNavigationMenuView.updateMenuView();
        setIconVisibility(false);
    }

    public void setItemBackground(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "916280226")) {
            iSurgeon.surgeon$dispatch("916280226", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            getBottomNavigationItemView(i).setItemBackground(i2);
        }
    }

    public void setItemHeight(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "88211834")) {
            iSurgeon.surgeon$dispatch("88211834", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        BottomNavigationMenuView bottomNavigationMenuView = getBottomNavigationMenuView();
        b(bottomNavigationMenuView.getClass(), bottomNavigationMenuView, "itemHeight", Integer.valueOf(i));
        bottomNavigationMenuView.updateMenuView();
    }

    public void setLargeTextSize(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "286895650")) {
            iSurgeon.surgeon$dispatch("286895650", new Object[]{this, Float.valueOf(f)});
            return;
        }
        int itemCount = getItemCount();
        for (int i = 0; i < itemCount; i++) {
            getLargeLabelAt(i).setTextSize(f);
        }
        this.n.updateMenuView();
    }

    public void setOnNavigationItemSelectedListener(@Nullable BottomNavigationView.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-892133032")) {
            iSurgeon.surgeon$dispatch("-892133032", new Object[]{this, bVar});
            return;
        }
        c cVar = this.l;
        if (cVar == null) {
            super.setOnNavigationItemSelectedListener(bVar);
        } else {
            cVar.b(bVar);
        }
    }

    public void setSmallTextSize(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-806537746")) {
            iSurgeon.surgeon$dispatch("-806537746", new Object[]{this, Float.valueOf(f)});
            return;
        }
        int itemCount = getItemCount();
        for (int i = 0; i < itemCount; i++) {
            getSmallLabelAt(i).setTextSize(f);
        }
        this.n.updateMenuView();
    }

    public void setTextSize(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1100578155")) {
            iSurgeon.surgeon$dispatch("1100578155", new Object[]{this, Float.valueOf(f)});
        } else {
            setLargeTextSize(f);
            setSmallTextSize(f);
        }
    }

    public void setTextTintList(int i, ColorStateList colorStateList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1761585892")) {
            iSurgeon.surgeon$dispatch("1761585892", new Object[]{this, Integer.valueOf(i), colorStateList});
        } else {
            getBottomNavigationItemView(i).setTextColor(colorStateList);
        }
    }

    public void setTextVisibility(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1123688496")) {
            iSurgeon.surgeon$dispatch("-1123688496", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        this.j = z;
        BottomNavigationMenuView bottomNavigationMenuView = getBottomNavigationMenuView();
        for (ViewGroup viewGroup : getBottomNavigationItemViews()) {
            TextView textView = (TextView) a(viewGroup.getClass(), viewGroup, "largeLabel");
            TextView textView2 = (TextView) a(viewGroup.getClass(), viewGroup, "smallLabel");
            if (!z) {
                if (!this.g && !this.d) {
                    this.g = true;
                    this.e = textView.getTextSize();
                    this.f = textView2.getTextSize();
                }
                textView.setTextSize(0, CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                textView2.setTextSize(0, CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
            } else {
                if (!this.g) {
                    break;
                }
                textView.setTextSize(0, this.e);
                textView2.setTextSize(0, this.f);
            }
        }
        if (!z) {
            if (!this.h) {
                this.h = true;
                this.i = getItemHeight();
            }
            setItemHeight(this.i - getFontHeight(this.f));
        } else if (!this.h) {
            return;
        } else {
            setItemHeight(this.i);
        }
        bottomNavigationMenuView.updateMenuView();
    }

    public void setTypeface(Typeface typeface, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-595987511")) {
            iSurgeon.surgeon$dispatch("-595987511", new Object[]{this, typeface, Integer.valueOf(i)});
            return;
        }
        int itemCount = getItemCount();
        for (int i2 = 0; i2 < itemCount; i2++) {
            getLargeLabelAt(i2).setTypeface(typeface, i);
            getSmallLabelAt(i2).setTypeface(typeface, i);
        }
        this.n.updateMenuView();
    }

    public void setupWithViewPager(@Nullable ViewPager viewPager) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "796416877")) {
            iSurgeon.surgeon$dispatch("796416877", new Object[]{this, viewPager});
        } else {
            setupWithViewPager(viewPager, false);
        }
    }

    public void setupWithViewPager(@Nullable ViewPager viewPager, boolean z) {
        b bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1080834809")) {
            iSurgeon.surgeon$dispatch("-1080834809", new Object[]{this, viewPager, Boolean.valueOf(z)});
            return;
        }
        ViewPager viewPager2 = this.k;
        if (viewPager2 != null && (bVar = this.m) != null) {
            viewPager2.removeOnPageChangeListener(bVar);
        }
        if (viewPager == null) {
            this.k = null;
            super.setOnNavigationItemSelectedListener((BottomNavigationView.b) null);
            return;
        }
        this.k = viewPager;
        if (this.m == null) {
            this.m = new b(this);
        }
        viewPager.addOnPageChangeListener(this.m);
        c cVar = new c(viewPager, this, z, getOnNavigationItemSelectedListener());
        this.l = cVar;
        super.setOnNavigationItemSelectedListener(cVar);
    }

    public BottomNavigationHorizontalView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.j = true;
        init();
    }

    public void enableShiftingMode(int i, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1771919440")) {
            iSurgeon.surgeon$dispatch("1771919440", new Object[]{this, Integer.valueOf(i), Boolean.valueOf(z)});
        } else {
            getBottomNavigationItemView(i).setShifting(z);
        }
    }

    public void setTypeface(Typeface typeface) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-711963014")) {
            iSurgeon.surgeon$dispatch("-711963014", new Object[]{this, typeface});
            return;
        }
        int itemCount = getItemCount();
        for (int i = 0; i < itemCount; i++) {
            getLargeLabelAt(i).setTypeface(typeface);
            getSmallLabelAt(i).setTypeface(typeface);
        }
        this.n.updateMenuView();
    }

    public BottomNavigationHorizontalView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.j = true;
        init();
    }
}
