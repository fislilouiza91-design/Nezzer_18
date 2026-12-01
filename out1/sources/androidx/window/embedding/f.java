package androidx.window.embedding;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import androidx.window.core.ExperimentalWindowApi;
import androidx.window.core.PredicateAdapter;
import androidx.window.extensions.embedding.ActivityRule;
import androidx.window.extensions.embedding.ActivityStack;
import androidx.window.extensions.embedding.EmbeddingRule;
import androidx.window.extensions.embedding.SplitInfo;
import androidx.window.extensions.embedding.SplitPairRule;
import androidx.window.extensions.embedding.SplitPlaceholderRule;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.EmptySet;
import kotlin.collections.y;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@ExperimentalWindowApi
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final PredicateAdapter f3693a;

    public f(@NotNull PredicateAdapter predicateAdapter) {
        this.f3693a = predicateAdapter;
    }

    public static p a(SplitInfo splitInfo) {
        boolean zIsEmpty;
        ActivityStack primaryActivityStack = splitInfo.getPrimaryActivityStack();
        kotlin.jvm.internal.i.e(primaryActivityStack, "splitInfo.primaryActivityStack");
        boolean zIsEmpty2 = false;
        try {
            zIsEmpty = primaryActivityStack.isEmpty();
        } catch (NoSuchMethodError unused) {
            zIsEmpty = false;
        }
        List activities = primaryActivityStack.getActivities();
        kotlin.jvm.internal.i.e(activities, "primaryActivityStack.activities");
        c cVar = new c(activities, zIsEmpty);
        ActivityStack secondaryActivityStack = splitInfo.getSecondaryActivityStack();
        kotlin.jvm.internal.i.e(secondaryActivityStack, "splitInfo.secondaryActivityStack");
        try {
            zIsEmpty2 = secondaryActivityStack.isEmpty();
        } catch (NoSuchMethodError unused2) {
        }
        List activities2 = secondaryActivityStack.getActivities();
        kotlin.jvm.internal.i.e(activities2, "secondaryActivityStack.activities");
        return new p(cVar, new c(activities2, zIsEmpty2), splitInfo.getSplitRatio());
    }

    @NotNull
    public static ArrayList b(@NotNull ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(kotlin.collections.s.m(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(a((SplitInfo) it.next()));
        }
        return arrayList2;
    }

    @NotNull
    public final Set c(@NotNull CopyOnWriteArraySet copyOnWriteArraySet) throws NoSuchMethodException, ClassNotFoundException {
        Class<?> clsLoadClass;
        SplitPairRule splitPairRuleD;
        kotlin.jvm.internal.i.f(copyOnWriteArraySet, "rules");
        try {
            clsLoadClass = this.f3693a.f3679a.loadClass("java.util.function.Predicate");
            kotlin.jvm.internal.i.e(clsLoadClass, "loader.loadClass(\"java.util.function.Predicate\")");
        } catch (ClassNotFoundException unused) {
            clsLoadClass = null;
        }
        if (clsLoadClass == null) {
            return EmptySet.INSTANCE;
        }
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(copyOnWriteArraySet));
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            l lVar = (l) it.next();
            if (lVar instanceof r) {
                splitPairRuleD = e((r) lVar, clsLoadClass);
            } else if (lVar instanceof s) {
                splitPairRuleD = f((s) lVar, clsLoadClass);
            } else {
                if (!(lVar instanceof b)) {
                    throw new IllegalArgumentException("Unsupported rule type");
                }
                splitPairRuleD = d((b) lVar, clsLoadClass);
            }
            arrayList.add((EmbeddingRule) splitPairRuleD);
        }
        return y.m0(arrayList);
    }

    public final ActivityRule d(b bVar, Class<?> cls) throws NoSuchMethodException {
        Constructor constructor = ActivityRule.Builder.class.getConstructor(cls, cls);
        bVar.getClass();
        kotlin.jvm.internal.m mVar = kotlin.jvm.internal.l.a;
        kotlin.reflect.d orCreateKotlinClass = mVar.getOrCreateKotlinClass(Activity.class);
        EmbeddingAdapter$translateActivityPredicates$1 embeddingAdapter$translateActivityPredicates$1 = new EmbeddingAdapter$translateActivityPredicates$1(null);
        PredicateAdapter predicateAdapter = this.f3693a;
        ActivityRule activityRuleBuild = ((ActivityRule.Builder) constructor.newInstance(predicateAdapter.b(orCreateKotlinClass, embeddingAdapter$translateActivityPredicates$1), predicateAdapter.b(mVar.getOrCreateKotlinClass(Intent.class), new EmbeddingAdapter$translateIntentPredicates$1(null)))).setShouldAlwaysExpand(false).build();
        kotlin.jvm.internal.i.e(activityRuleBuild, "ActivityRuleBuilder::cla…and)\n            .build()");
        return activityRuleBuild;
    }

    @SuppressLint({"WrongConstant"})
    public final SplitPairRule e(r rVar, Class<?> cls) throws NoSuchMethodException, ClassNotFoundException {
        Constructor constructor = SplitPairRule.Builder.class.getConstructor(cls, cls, cls);
        final Set<q> set = rVar.f3714g;
        kotlin.jvm.internal.m mVar = kotlin.jvm.internal.l.a;
        kotlin.reflect.d orCreateKotlinClass = mVar.getOrCreateKotlinClass(Activity.class);
        kotlin.reflect.d orCreateKotlinClass2 = mVar.getOrCreateKotlinClass(Activity.class);
        kv1.p<Activity, Activity, Boolean> pVar = new kv1.p<Activity, Activity, Boolean>() { // from class: androidx.window.embedding.EmbeddingAdapter$translateActivityPairPredicates$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Code duplicated, block: B:25:0x0065  */
            @NotNull
            public final Boolean invoke(@NotNull Activity activity, @NotNull Activity activity2) {
                kotlin.jvm.internal.i.f(activity, "first");
                kotlin.jvm.internal.i.f(activity2, "second");
                Set<q> set2 = set;
                boolean z10 = false;
                if (!(set2 != null) || !set2.isEmpty()) {
                    for (q qVar : set2) {
                        qVar.getClass();
                        boolean z11 = n.a(activity.getComponentName(), qVar.f3710a) && n.a(activity2.getComponentName(), qVar.f3711b);
                        if (activity2.getIntent() != null) {
                            if (z11) {
                                Intent intent = activity2.getIntent();
                                kotlin.jvm.internal.i.e(intent, "secondaryActivity.intent");
                                if (qVar.a(activity, intent)) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                            } else {
                                z11 = false;
                            }
                        }
                        if (z11) {
                            z10 = true;
                            break;
                        }
                    }
                }
                return Boolean.valueOf(z10);
            }
        };
        PredicateAdapter predicateAdapter = this.f3693a;
        Object objA = predicateAdapter.a(orCreateKotlinClass, orCreateKotlinClass2, pVar);
        kotlin.reflect.d orCreateKotlinClass3 = mVar.getOrCreateKotlinClass(Activity.class);
        kotlin.reflect.d orCreateKotlinClass4 = mVar.getOrCreateKotlinClass(Intent.class);
        final Set<q> set2 = rVar.f3714g;
        SplitPairRule.Builder finishSecondaryWithPrimary = ((SplitPairRule.Builder) constructor.newInstance(objA, predicateAdapter.a(orCreateKotlinClass3, orCreateKotlinClass4, new kv1.p<Activity, Intent, Boolean>() { // from class: androidx.window.embedding.EmbeddingAdapter$translateActivityIntentPredicates$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @NotNull
            public final Boolean invoke(@NotNull Activity activity, @NotNull Intent intent) {
                kotlin.jvm.internal.i.f(activity, "first");
                kotlin.jvm.internal.i.f(intent, "second");
                Set<q> set3 = set2;
                boolean z10 = false;
                if (!(set3 != null) || !set3.isEmpty()) {
                    Iterator<T> it = set3.iterator();
                    while (it.hasNext()) {
                        if (((q) it.next()).a(activity, intent)) {
                            z10 = true;
                            break;
                        }
                    }
                }
                return Boolean.valueOf(z10);
            }
        }), predicateAdapter.b(mVar.getOrCreateKotlinClass(d.b()), new EmbeddingAdapter$translateParentMetricsPredicate$1(rVar)))).setSplitRatio(rVar.f3687c).setLayoutDirection(rVar.f3688d).setShouldClearTop(rVar.f3713f).setFinishPrimaryWithSecondary(0).setFinishSecondaryWithPrimary(rVar.f3712e);
        kotlin.jvm.internal.i.e(finishSecondaryWithPrimary, "SplitPairRuleBuilder::cl…nishSecondaryWithPrimary)");
        SplitPairRule splitPairRuleBuild = finishSecondaryWithPrimary.build();
        kotlin.jvm.internal.i.e(splitPairRuleBuild, "builder.build()");
        return splitPairRuleBuild;
    }

    @SuppressLint({"WrongConstant"})
    public final SplitPlaceholderRule f(s sVar, Class<?> cls) throws NoSuchMethodException {
        Constructor constructor = SplitPlaceholderRule.Builder.class.getConstructor(Intent.class, cls, cls, cls);
        Intent intent = sVar.f3715e;
        kotlin.jvm.internal.m mVar = kotlin.jvm.internal.l.a;
        kotlin.reflect.d orCreateKotlinClass = mVar.getOrCreateKotlinClass(Activity.class);
        Set<a> set = sVar.f3717g;
        EmbeddingAdapter$translateActivityPredicates$1 embeddingAdapter$translateActivityPredicates$1 = new EmbeddingAdapter$translateActivityPredicates$1(set);
        PredicateAdapter predicateAdapter = this.f3693a;
        SplitPlaceholderRule.Builder finishPrimaryWithSecondary = ((SplitPlaceholderRule.Builder) constructor.newInstance(intent, predicateAdapter.b(orCreateKotlinClass, embeddingAdapter$translateActivityPredicates$1), predicateAdapter.b(mVar.getOrCreateKotlinClass(Intent.class), new EmbeddingAdapter$translateIntentPredicates$1(set)), predicateAdapter.b(mVar.getOrCreateKotlinClass(d.b()), new EmbeddingAdapter$translateParentMetricsPredicate$1(sVar)))).setSplitRatio(sVar.f3687c).setLayoutDirection(sVar.f3688d).setSticky(false).setFinishPrimaryWithSecondary(sVar.f3716f);
        kotlin.jvm.internal.i.e(finishPrimaryWithSecondary, "SplitPlaceholderRuleBuil…nishPrimaryWithSecondary)");
        SplitPlaceholderRule splitPlaceholderRuleBuild = finishPrimaryWithSecondary.build();
        kotlin.jvm.internal.i.e(splitPlaceholderRuleBuild, "builder.build()");
        return splitPlaceholderRuleBuild;
    }
}
