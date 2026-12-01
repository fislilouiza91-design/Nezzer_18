package androidx.p001activity;

import androidx.annotation.GuardedBy;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kv1.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nFullyDrawnReporter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FullyDrawnReporter.kt\nandroidx/activity/FullyDrawnReporter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,190:1\n1#2:191\n1855#3,2:192\n*S KotlinDebug\n*F\n+ 1 FullyDrawnReporter.kt\nandroidx/activity/FullyDrawnReporter\n*L\n154#1:192,2\n*E\n"})
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ComponentActivity.e f662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final b f663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Object f664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @GuardedBy("lock")
    public int f665d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @GuardedBy("lock")
    public boolean f666e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @GuardedBy("lock")
    public boolean f667f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @GuardedBy("lock")
    @NotNull
    public final ArrayList f668g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final k f669h;

    public l(@NotNull ComponentActivity.e eVar, @NotNull b bVar) {
        i.f(eVar, "executor");
        this.f662a = eVar;
        this.f663b = bVar;
        this.f664c = new Object();
        this.f668g = new ArrayList();
        this.f669h = new k(this, 0);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final void a() {
        synchronized (this.f664c) {
            try {
                this.f667f = true;
                Iterator it = this.f668g.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).invoke();
                }
                this.f668g.clear();
                kotlin.l lVar = kotlin.l.a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b() {
        int i10;
        synchronized (this.f664c) {
            try {
                if (!this.f667f && (i10 = this.f665d) > 0) {
                    int i11 = i10 - 1;
                    this.f665d = i11;
                    if (!this.f666e && i11 == 0) {
                        this.f666e = true;
                        ((ComponentActivity.f) this.f662a).execute(this.f669h);
                    }
                }
                kotlin.l lVar = kotlin.l.a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
