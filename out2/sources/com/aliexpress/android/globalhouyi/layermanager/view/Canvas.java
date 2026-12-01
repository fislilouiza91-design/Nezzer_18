package com.aliexpress.android.globalhouyi.layermanager.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import java.util.ArrayList;
import t30.f;
import t30.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class Canvas extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public Canvas(@NonNull Context context) {
        super(context);
    }

    public final View a(ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1101328351")) {
            return (View) iSurgeon.surgeon$dispatch("1101328351", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            if (((Integer) viewGroup.getChildAt(i2).getTag(2131363690)).intValue() == i) {
                return viewGroup.getChildAt(i2);
            }
        }
        return null;
    }

    public void addViewByLevel(View view, int i, boolean z, ViewGroup viewGroup, BaseConfigItem baseConfigItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-701598196")) {
            iSurgeon.surgeon$dispatch("-701598196", new Object[]{this, view, Integer.valueOf(i), Boolean.valueOf(z), viewGroup, baseConfigItem});
            return;
        }
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            int iIntValue = ((Integer) getChildAt(i2).getTag(2131363690)).intValue();
            if (iIntValue == i) {
                return;
            }
            if (iIntValue > i) {
                b(view, i, z, viewGroup, i2, baseConfigItem);
                return;
            }
        }
        b(view, i, z, viewGroup, getChildCount(), baseConfigItem);
    }

    public ArrayList<View> all() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1985991983")) {
            return (ArrayList) iSurgeon.surgeon$dispatch("1985991983", new Object[]{this});
        }
        ArrayList<View> arrayList = new ArrayList<>();
        for (int i = 0; i < getChildCount(); i++) {
            arrayList.add(getChildAt(i));
        }
        return arrayList;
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
    public final void b(View view, int i, boolean z, ViewGroup viewGroup, int i2, BaseConfigItem baseConfigItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-419238473")) {
            iSurgeon.surgeon$dispatch("-419238473", new Object[]{this, view, Integer.valueOf(i), Boolean.valueOf(z), viewGroup, Integer.valueOf(i2), baseConfigItem});
            return;
        }
        view.setTag(2131363690, Integer.valueOf(i));
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1684588575")) {
            iSurgeon2.surgeon$dispatch("1684588575", new Object[]{this, baseConfigItem, view});
        } else if (baseConfigItem != null) {
            view.setTag(2131363689, baseConfigItem.activityUuid);
            BaseConfigItem.GlobalExtension globalExtension = baseConfigItem.globalExtension;
            if (globalExtension != null) {
                view.setTag(2131363688, globalExtension.interactionType);
            }
        }
        if (viewGroup != null) {
            viewGroup.addView(view, viewGroup.getChildCount());
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "392214067")) {
            iSurgeon3.surgeon$dispatch("392214067", new Object[]{this, view, Integer.valueOf(i), Boolean.valueOf(z)});
        } else if (z) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(-1, -1);
            }
            layoutParams.topMargin = k.e();
            view.setLayoutParams(layoutParams);
        }
        addView(view, i2);
    }

    public boolean contains(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1909630145")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1909630145", new Object[]{this, view})).booleanValue();
        }
        for (int i = 0; i < getChildCount(); i++) {
            if (getChildAt(i) == view) {
                return true;
            }
        }
        return false;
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
    public View tryRemoveView(int i, ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1320358702")) {
            return (View) iSurgeon.surgeon$dispatch("-1320358702", new Object[]{this, Integer.valueOf(i), viewGroup});
        }
        if (viewGroup == null) {
            viewGroup = this;
        }
        View viewA = a(viewGroup, i);
        if (viewA != null) {
            viewGroup.removeView(viewA);
            if (viewA instanceof PopLayerBaseView) {
                ((PopLayerBaseView) viewA).onViewUIRemoved();
            }
        }
        return viewA;
    }

    public View tryRemoveViewIfMatch(int i, ViewGroup viewGroup, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-679378334")) {
            return (View) iSurgeon.surgeon$dispatch("-679378334", new Object[]{this, Integer.valueOf(i), viewGroup, view});
        }
        View viewA = a(viewGroup != null ? viewGroup : this, i);
        if (viewA != null && viewA == view) {
            return tryRemoveView(i, viewGroup);
        }
        if (viewA == null) {
            return null;
        }
        f.f("Canvas.tryRemoveViewIfMatch.skip, level %s is not expected view, preView=%s, expectedView=%s", Integer.valueOf(i), viewA, view);
        return null;
    }

    public Canvas(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Canvas(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
