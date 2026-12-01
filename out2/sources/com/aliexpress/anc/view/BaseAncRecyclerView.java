package com.aliexpress.anc.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.recyclerview.BaseRecyclerView;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.e;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0016\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u001b\u001a\u00020\t8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/aliexpress/anc/view/BaseAncRecyclerView;", "Lcom/aliexpress/anc/recyclerview/BaseRecyclerView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getVelocityY", "()I", "Lkotlin/l;", "stopFling", "()V", "Landroid/view/MotionEvent;", "event", InitSecurityBridge.BLANK_STRING, "dispatchGenericPointerEvent", "(Landroid/view/MotionEvent;)Z", "j", "I", "getMTouchSlop", "setMTouchSlop", "(I)V", "mTouchSlop", "Companion", "a", "anc-recyclerview_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class BaseAncRecyclerView extends BaseRecyclerView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    public static final e<Field> k = f.b(new a<Field>() { // from class: com.aliexpress.anc.view.BaseAncRecyclerView$Companion$viewFlingField$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final Field invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-152930717")) {
                return (Field) iSurgeon.surgeon$dispatch("-152930717", new Object[]{this});
            }
            Field declaredField = null;
            try {
                declaredField = RecyclerView.class.getDeclaredField("mViewFlinger");
                if (declaredField != null) {
                    declaredField.setAccessible(true);
                }
                Result.constructor-impl(l.a);
                return declaredField;
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
                return declaredField;
            }
        }
    });

    @NotNull
    public static final e<Field> l = f.b(new a<Field>() { // from class: com.aliexpress.anc.view.BaseAncRecyclerView$Companion$scrollerYFiled$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final Field invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "410388829")) {
                return (Field) iSurgeon.surgeon$dispatch("410388829", new Object[]{this});
            }
            Field declaredField = null;
            try {
                declaredField = OverScroller.class.getDeclaredField("mScrollerY");
                if (declaredField != null) {
                    declaredField.setAccessible(true);
                }
                Result.constructor-impl(l.a);
                return declaredField;
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
                return declaredField;
            }
        }
    });

    @Nullable
    public final OverScroller g;

    @Nullable
    public final Object h;

    @Nullable
    public final Field i;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int mTouchSlop;

    /* JADX INFO: renamed from: com.aliexpress.anc.view.BaseAncRecyclerView$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final Field a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1017839661") ? (Field) iSurgeon.surgeon$dispatch("-1017839661", new Object[]{this}) : (Field) BaseAncRecyclerView.l.getValue();
        }

        @Nullable
        public final Field b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "61791321") ? (Field) iSurgeon.surgeon$dispatch("61791321", new Object[]{this}) : (Field) BaseAncRecyclerView.k.getValue();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BaseAncRecyclerView(@NotNull Context context) {
        super(context);
        i.f(context, "context");
        try {
            Companion companion = INSTANCE;
            Field fieldB = companion.b();
            Field declaredField = null;
            Object obj = fieldB == null ? null : fieldB.get(this);
            Field declaredField2 = obj == null ? null : obj.getClass().getDeclaredField("mOverScroller");
            if (declaredField2 != null) {
                declaredField2.setAccessible(true);
            }
            Object obj2 = declaredField2 == null ? null : declaredField2.get(obj);
            if (obj2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.OverScroller");
            }
            OverScroller overScroller = (OverScroller) obj2;
            this.g = overScroller;
            Field fieldA = companion.a();
            Object obj3 = fieldA == null ? null : fieldA.get(overScroller);
            this.h = obj3;
            if (obj3 != null) {
                declaredField = obj3.getClass().getDeclaredField("mCurrVelocity");
            }
            this.i = declaredField;
            if (declaredField != null) {
                declaredField.setAccessible(true);
            }
            setMTouchSlop(ViewConfiguration.get(getContext()).getScaledTouchSlop());
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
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
    public boolean dispatchGenericPointerEvent(@Nullable MotionEvent event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "569720588")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("569720588", new Object[]{this, event})).booleanValue();
        }
        try {
            return super/*android.view.ViewGroup*/.dispatchGenericPointerEvent(event);
        } catch (Throwable th) {
            System.out.println((Object) i.l(th, "AncStability, ignore dispatchGenericPointerEvent: "));
            return false;
        }
    }

    public final int getMTouchSlop() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-299183426") ? ((Integer) iSurgeon.surgeon$dispatch("-299183426", new Object[]{this})).intValue() : this.mTouchSlop;
    }

    public final int getVelocityY() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "645961674")) {
            return ((Integer) iSurgeon.surgeon$dispatch("645961674", new Object[]{this})).intValue();
        }
        Field field = this.i;
        Object obj = field == null ? null : field.get(this.h);
        Number number = obj instanceof Float ? (Float) obj : null;
        if (number == null) {
            number = 0;
        }
        return number.intValue();
    }

    public final void setMTouchSlop(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1624874588")) {
            iSurgeon.surgeon$dispatch("-1624874588", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.mTouchSlop = i;
        }
    }

    public final void stopFling() throws IllegalAccessException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1922832077")) {
            iSurgeon.surgeon$dispatch("-1922832077", new Object[]{this});
            return;
        }
        OverScroller overScroller = this.g;
        if (overScroller != null) {
            overScroller.forceFinished(true);
        }
        Field field = this.i;
        if (field == null) {
            return;
        }
        field.set(this.h, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BaseAncRecyclerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
        try {
            Companion companion = INSTANCE;
            Field fieldB = companion.b();
            Field declaredField = null;
            Object obj = fieldB == null ? null : fieldB.get(this);
            Field declaredField2 = obj == null ? null : obj.getClass().getDeclaredField("mOverScroller");
            if (declaredField2 != null) {
                declaredField2.setAccessible(true);
            }
            Object obj2 = declaredField2 == null ? null : declaredField2.get(obj);
            if (obj2 != null) {
                OverScroller overScroller = (OverScroller) obj2;
                this.g = overScroller;
                Field fieldA = companion.a();
                Object obj3 = fieldA == null ? null : fieldA.get(overScroller);
                this.h = obj3;
                if (obj3 != null) {
                    declaredField = obj3.getClass().getDeclaredField("mCurrVelocity");
                }
                this.i = declaredField;
                if (declaredField != null) {
                    declaredField.setAccessible(true);
                }
                setMTouchSlop(ViewConfiguration.get(getContext()).getScaledTouchSlop());
                Result.constructor-impl(l.a);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.widget.OverScroller");
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BaseAncRecyclerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.f(context, "context");
        try {
            Companion companion = INSTANCE;
            Field fieldB = companion.b();
            Field declaredField = null;
            Object obj = fieldB == null ? null : fieldB.get(this);
            Field declaredField2 = obj == null ? null : obj.getClass().getDeclaredField("mOverScroller");
            if (declaredField2 != null) {
                declaredField2.setAccessible(true);
            }
            Object obj2 = declaredField2 == null ? null : declaredField2.get(obj);
            if (obj2 != null) {
                OverScroller overScroller = (OverScroller) obj2;
                this.g = overScroller;
                Field fieldA = companion.a();
                Object obj3 = fieldA == null ? null : fieldA.get(overScroller);
                this.h = obj3;
                if (obj3 != null) {
                    declaredField = obj3.getClass().getDeclaredField("mCurrVelocity");
                }
                this.i = declaredField;
                if (declaredField != null) {
                    declaredField.setAccessible(true);
                }
                setMTouchSlop(ViewConfiguration.get(getContext()).getScaledTouchSlop());
                Result.constructor-impl(l.a);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.widget.OverScroller");
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }
}
