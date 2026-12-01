package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.fragment.app.strictmode.FragmentTagUsageViolation;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class z implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FragmentManager f2726a;

    public class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ m0 f2727a;

        public a(m0 m0Var) {
            this.f2727a = m0Var;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            m0 m0Var = this.f2727a;
            m0Var.i();
            SpecialEffectsController.f((ViewGroup) m0Var.f2631c.mView.getParent(), z.this.f2726a).e();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }

    public z(FragmentManager fragmentManager) {
        this.f2726a = fragmentManager;
    }

    @Override // android.view.LayoutInflater.Factory
    @Nullable
    public final View onCreateView(@NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    @Nullable
    public final View onCreateView(@Nullable View view, @NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        m0 m0VarF;
        boolean zEquals = FragmentContainerView.class.getName().equals(str);
        FragmentManager fragmentManager = this.f2726a;
        if (zEquals) {
            return new FragmentContainerView(context, attributeSet, fragmentManager);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.n1);
            if (attributeValue == null) {
                attributeValue = typedArrayObtainStyledAttributes.getString(0);
            }
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
            String string = typedArrayObtainStyledAttributes.getString(2);
            typedArrayObtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    zIsAssignableFrom = Fragment.class.isAssignableFrom(x.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    zIsAssignableFrom = false;
                }
                if (zIsAssignableFrom) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    Fragment fragmentA = resourceId != -1 ? fragmentManager.A(resourceId) : null;
                    if (fragmentA == null && string != null) {
                        fragmentA = fragmentManager.B(string);
                    }
                    if (fragmentA == null && id != -1) {
                        fragmentA = fragmentManager.A(id);
                    }
                    if (fragmentA == null) {
                        x xVarG = fragmentManager.G();
                        context.getClassLoader();
                        fragmentA = xVarG.a(attributeValue);
                        fragmentA.mFromLayout = true;
                        fragmentA.mFragmentId = resourceId != 0 ? resourceId : id;
                        fragmentA.mContainerId = id;
                        fragmentA.mTag = string;
                        fragmentA.mInLayout = true;
                        fragmentA.mFragmentManager = fragmentManager;
                        y<?> yVar = fragmentManager.f2493v;
                        fragmentA.mHost = yVar;
                        fragmentA.onInflate((Context) yVar.f2721b, attributeSet, fragmentA.mSavedFragmentState);
                        m0VarF = fragmentManager.a(fragmentA);
                        if (FragmentManager.I(2)) {
                            fragmentA.toString();
                            Integer.toHexString(resourceId);
                        }
                    } else {
                        if (fragmentA.mInLayout) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        fragmentA.mInLayout = true;
                        fragmentA.mFragmentManager = fragmentManager;
                        y<?> yVar2 = fragmentManager.f2493v;
                        fragmentA.mHost = yVar2;
                        fragmentA.onInflate((Context) yVar2.f2721b, attributeSet, fragmentA.mSavedFragmentState);
                        m0VarF = fragmentManager.f(fragmentA);
                        if (FragmentManager.I(2)) {
                            fragmentA.toString();
                            Integer.toHexString(resourceId);
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    FragmentStrictMode.a aVar = FragmentStrictMode.f2693a;
                    FragmentTagUsageViolation fragmentTagUsageViolation = new FragmentTagUsageViolation(fragmentA, viewGroup);
                    FragmentStrictMode.c(fragmentTagUsageViolation);
                    FragmentStrictMode.a aVarA = FragmentStrictMode.a(fragmentA);
                    if (aVarA.f2695a.contains(FragmentStrictMode.Flag.DETECT_FRAGMENT_TAG_USAGE) && FragmentStrictMode.e(aVarA, fragmentA.getClass(), FragmentTagUsageViolation.class)) {
                        FragmentStrictMode.b(aVarA, fragmentTagUsageViolation);
                    }
                    fragmentA.mContainer = viewGroup;
                    m0VarF.i();
                    m0VarF.h();
                    View view2 = fragmentA.mView;
                    if (view2 == null) {
                        throw new IllegalStateException(android.taobao.windvane.extra.uc.i.b("Fragment ", attributeValue, " did not create a view."));
                    }
                    if (resourceId != 0) {
                        view2.setId(resourceId);
                    }
                    if (fragmentA.mView.getTag() == null) {
                        fragmentA.mView.setTag(string);
                    }
                    fragmentA.mView.addOnAttachStateChangeListener(new a(m0VarF));
                    return fragmentA.mView;
                }
            }
        }
        return null;
    }
}
