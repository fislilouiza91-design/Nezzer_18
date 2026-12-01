package androidx.emoji2.text;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.AnyThread;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@AnyThread
public final class EmojiCompat {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Object f2297i = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    @GuardedBy("INSTANCE_LOCK")
    public static volatile EmojiCompat f2298j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ReentrantReadWriteLock f2299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    @GuardedBy("mInitLock")
    public final androidx.collection.c f2300b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("mInitLock")
    public volatile int f2301c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final Handler f2302d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final a f2303e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final f f2304f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2305g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.emoji2.text.e f2306h;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface CodepointSequenceMatchResult {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface LoadStrategy {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface ReplaceStrategy {
    }

    @RequiresApi(19)
    public static final class a extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile i f2307b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile n f2308c;
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final EmojiCompat f2309a;

        public b(EmojiCompat emojiCompat) {
            this.f2309a = emojiCompat;
        }
    }

    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final f f2310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2311b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NonNull
        public final androidx.emoji2.text.e f2312c = new androidx.emoji2.text.e();

        public c(@NonNull f fVar) {
            this.f2310a = fVar;
        }
    }

    public static abstract class d {
        public void onFailed(@Nullable Throwable th2) {
        }

        public void onInitialized() {
        }
    }

    public static class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f2313a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Throwable f2314b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f2315c;

        public e(@NonNull List list, int i10, @Nullable Throwable th2) {
            androidx.core.util.g.d(list, "initCallbacks cannot be null");
            this.f2313a = new ArrayList(list);
            this.f2315c = i10;
            this.f2314b = th2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList arrayList = this.f2313a;
            int size = arrayList.size();
            int i10 = 0;
            if (this.f2315c != 1) {
                while (i10 < size) {
                    ((d) arrayList.get(i10)).onFailed(this.f2314b);
                    i10++;
                }
            } else {
                while (i10 < size) {
                    ((d) arrayList.get(i10)).onInitialized();
                    i10++;
                }
            }
        }
    }

    public interface f {
        void a(@NonNull g gVar);
    }

    public static abstract class g {
        public abstract void a(@Nullable Throwable th2);

        public abstract void b(@NonNull n nVar);
    }

    @RequiresApi(19)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static class h {
    }

    public EmojiCompat(@NonNull EmojiCompatInitializer.a aVar) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f2299a = reentrantReadWriteLock;
        this.f2301c = 3;
        f fVar = aVar.f2310a;
        this.f2304f = fVar;
        int i10 = aVar.f2311b;
        this.f2305g = i10;
        this.f2306h = aVar.f2312c;
        this.f2302d = new Handler(Looper.getMainLooper());
        this.f2300b = new androidx.collection.c();
        a aVar2 = new a(this);
        this.f2303e = aVar2;
        reentrantReadWriteLock.writeLock().lock();
        if (i10 == 0) {
            try {
                this.f2301c = 0;
            } catch (Throwable th2) {
                this.f2299a.writeLock().unlock();
                throw th2;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (b() == 0) {
            try {
                fVar.a(new androidx.emoji2.text.f(aVar2));
            } catch (Throwable th3) {
                d(th3);
            }
        }
    }

    @NonNull
    public static EmojiCompat a() {
        EmojiCompat emojiCompat;
        synchronized (f2297i) {
            try {
                emojiCompat = f2298j;
                if (!(emojiCompat != null)) {
                    throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return emojiCompat;
    }

    public final int b() {
        this.f2299a.readLock().lock();
        try {
            return this.f2301c;
        } finally {
            this.f2299a.readLock().unlock();
        }
    }

    public final void c() {
        if (!(this.f2305g == 1)) {
            throw new IllegalStateException("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        }
        if (b() == 1) {
            return;
        }
        this.f2299a.writeLock().lock();
        try {
            if (this.f2301c == 0) {
                this.f2299a.writeLock().unlock();
                return;
            }
            this.f2301c = 0;
            this.f2299a.writeLock().unlock();
            a aVar = this.f2303e;
            EmojiCompat emojiCompat = aVar.f2309a;
            try {
                emojiCompat.f2304f.a(new androidx.emoji2.text.f(aVar));
            } catch (Throwable th2) {
                emojiCompat.d(th2);
            }
        } catch (Throwable th3) {
            this.f2299a.writeLock().unlock();
            throw th3;
        }
    }

    public final void d(@Nullable Throwable th2) {
        ArrayList arrayList = new ArrayList();
        this.f2299a.writeLock().lock();
        try {
            this.f2301c = 2;
            arrayList.addAll(this.f2300b);
            this.f2300b.clear();
            this.f2299a.writeLock().unlock();
            this.f2302d.post(new e(arrayList, this.f2301c, th2));
        } catch (Throwable th3) {
            this.f2299a.writeLock().unlock();
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:119:0x00a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0096 A[Catch: all -> 0x0078, TryCatch #0 {all -> 0x0078, blocks: (B:32:0x005c, B:35:0x0061, B:37:0x0065, B:39:0x0072, B:44:0x0085, B:46:0x008f, B:48:0x0092, B:50:0x0096, B:52:0x00a6, B:53:0x00a9, B:55:0x00b6, B:58:0x00be, B:63:0x00d9, B:69:0x00e5, B:72:0x00f1, B:73:0x00fb, B:74:0x010a, B:76:0x0111, B:77:0x0116, B:79:0x0121, B:81:0x0128, B:83:0x012c, B:85:0x0132, B:87:0x0136, B:90:0x013e, B:93:0x014a, B:94:0x014f, B:96:0x015d, B:42:0x007b), top: B:115:0x005c }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a6 A[Catch: all -> 0x0078, TryCatch #0 {all -> 0x0078, blocks: (B:32:0x005c, B:35:0x0061, B:37:0x0065, B:39:0x0072, B:44:0x0085, B:46:0x008f, B:48:0x0092, B:50:0x0096, B:52:0x00a6, B:53:0x00a9, B:55:0x00b6, B:58:0x00be, B:63:0x00d9, B:69:0x00e5, B:72:0x00f1, B:73:0x00fb, B:74:0x010a, B:76:0x0111, B:77:0x0116, B:79:0x0121, B:81:0x0128, B:83:0x012c, B:85:0x0132, B:87:0x0136, B:90:0x013e, B:93:0x014a, B:94:0x014f, B:96:0x015d, B:42:0x007b), top: B:115:0x005c }] */
    /* JADX WARN: Undo finally extract visitor
    java.lang.NullPointerException: Cannot invoke "Object.hashCode()" because "this.second" is null
    	at jadx.core.utils.Pair.hashCode(Pair.java:35)
    	at java.base/java.util.HashMap.hash(HashMap.java:338)
    	at java.base/java.util.HashMap.getNode(HashMap.java:576)
    	at java.base/java.util.HashMap.containsKey(HashMap.java:602)
    	at jadx.core.dex.visitors.finaly.traverser.state.TraverserGlobalCommonState.hasBlocksBeenCached(TraverserGlobalCommonState.java:35)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.MergePathActivePathTraverserHandler.handle(MergePathActivePathTraverserHandler.java:174)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.AbstractActivePathTraverserHandler.process(AbstractActivePathTraverserHandler.java:19)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.processHandlerImplementations(TraverserController.java:43)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.advance(TraverserController.java:156)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.process(TraverserController.java:79)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.findCommonInsns(MarkFinallyVisitor.java:404)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.extractFinally(MarkFinallyVisitor.java:284)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.processTryBlock(MarkFinallyVisitor.java:202)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.visit(MarkFinallyVisitor.java:135)
     */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:61:0x00d5
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @androidx.annotation.Nullable
    @androidx.annotation.CheckResult
    public final java.lang.CharSequence e(@androidx.annotation.Nullable java.lang.CharSequence r12, @androidx.annotation.IntRange(from = 0) int r13, @androidx.annotation.IntRange(from = 0) int r14) {
        /*
            Method dump skipped, instruction units count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiCompat.e(java.lang.CharSequence, int, int):java.lang.CharSequence");
    }

    public final void f(@NonNull d dVar) {
        androidx.core.util.g.d(dVar, "initCallback cannot be null");
        this.f2299a.writeLock().lock();
        try {
            if (this.f2301c == 1 || this.f2301c == 2) {
                this.f2302d.post(new e(Arrays.asList(dVar), this.f2301c, null));
            } else {
                this.f2300b.add(dVar);
            }
        } finally {
            this.f2299a.writeLock().unlock();
        }
    }
}
