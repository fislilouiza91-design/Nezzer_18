package g7;

import android.app.Application;
import com.google.android.gms.cloudmessaging.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f13579a;

    public interface a {
        void onDeviceLevelChanged(int i10, float f10);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:152:0x029c  */
    /* JADX WARN: Code duplicated, block: B:159:0x02af  */
    /* JADX WARN: Code duplicated, block: B:161:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:165:0x02c2 A[Catch: Exception -> 0x030c, TryCatch #2 {Exception -> 0x030c, blocks: (B:163:0x02bc, B:165:0x02c2, B:167:0x02e3, B:169:0x02f6, B:171:0x0309, B:173:0x030e, B:175:0x0314, B:178:0x031b), top: B:265:0x02bc }] */
    /* JADX WARN: Code duplicated, block: B:167:0x02e3 A[Catch: Exception -> 0x030c, TryCatch #2 {Exception -> 0x030c, blocks: (B:163:0x02bc, B:165:0x02c2, B:167:0x02e3, B:169:0x02f6, B:171:0x0309, B:173:0x030e, B:175:0x0314, B:178:0x031b), top: B:265:0x02bc }] */
    /* JADX WARN: Code duplicated, block: B:169:0x02f6 A[Catch: Exception -> 0x030c, TryCatch #2 {Exception -> 0x030c, blocks: (B:163:0x02bc, B:165:0x02c2, B:167:0x02e3, B:169:0x02f6, B:171:0x0309, B:173:0x030e, B:175:0x0314, B:178:0x031b), top: B:265:0x02bc }] */
    /* JADX WARN: Code duplicated, block: B:171:0x0309 A[Catch: Exception -> 0x030c, TryCatch #2 {Exception -> 0x030c, blocks: (B:163:0x02bc, B:165:0x02c2, B:167:0x02e3, B:169:0x02f6, B:171:0x0309, B:173:0x030e, B:175:0x0314, B:178:0x031b), top: B:265:0x02bc }] */
    /* JADX WARN: Code duplicated, block: B:175:0x0314 A[Catch: Exception -> 0x030c, TryCatch #2 {Exception -> 0x030c, blocks: (B:163:0x02bc, B:165:0x02c2, B:167:0x02e3, B:169:0x02f6, B:171:0x0309, B:173:0x030e, B:175:0x0314, B:178:0x031b), top: B:265:0x02bc }] */
    /* JADX WARN: Code duplicated, block: B:176:0x0317  */
    /* JADX WARN: Code duplicated, block: B:178:0x031b A[Catch: Exception -> 0x030c, TRY_LEAVE, TryCatch #2 {Exception -> 0x030c, blocks: (B:163:0x02bc, B:165:0x02c2, B:167:0x02e3, B:169:0x02f6, B:171:0x0309, B:173:0x030e, B:175:0x0314, B:178:0x031b), top: B:265:0x02bc }] */
    /* JADX WARN: Code duplicated, block: B:182:0x0325  */
    /* JADX WARN: Code duplicated, block: B:185:0x032d  */
    /* JADX WARN: Code duplicated, block: B:192:0x0355  */
    /* JADX WARN: Code duplicated, block: B:195:0x035c  */
    /* JADX WARN: Code duplicated, block: B:197:0x0364  */
    /* JADX WARN: Code duplicated, block: B:198:0x0369  */
    /* JADX WARN: Code duplicated, block: B:200:0x036d  */
    /* JADX WARN: Code duplicated, block: B:201:0x0372  */
    /* JADX WARN: Code duplicated, block: B:205:0x0380  */
    /* JADX WARN: Code duplicated, block: B:208:0x038f  */
    /* JADX WARN: Code duplicated, block: B:210:0x039f  */
    /* JADX WARN: Code duplicated, block: B:211:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:216:0x045d  */
    /* JADX WARN: Code duplicated, block: B:217:0x0535  */
    /* JADX WARN: Code duplicated, block: B:222:0x0574 A[Catch: all -> 0x058c, TryCatch #8 {all -> 0x058c, blocks: (B:220:0x0552, B:222:0x0574, B:223:0x057a, B:225:0x057d, B:228:0x058f, B:229:0x061c, B:240:0x067e, B:244:0x0695, B:251:0x06ac, B:253:0x0715, B:254:0x071f, B:249:0x06a8, B:239:0x067b, B:232:0x0652, B:234:0x0657, B:236:0x0662), top: B:274:0x0552, inners: #10, #14, #15 }] */
    /* JADX WARN: Code duplicated, block: B:225:0x057d A[Catch: all -> 0x058c, LOOP:1: B:223:0x057a->B:225:0x057d, LOOP_END, TryCatch #8 {all -> 0x058c, blocks: (B:220:0x0552, B:222:0x0574, B:223:0x057a, B:225:0x057d, B:228:0x058f, B:229:0x061c, B:240:0x067e, B:244:0x0695, B:251:0x06ac, B:253:0x0715, B:254:0x071f, B:249:0x06a8, B:239:0x067b, B:232:0x0652, B:234:0x0657, B:236:0x0662), top: B:274:0x0552, inners: #10, #14, #15 }] */
    /* JADX WARN: Code duplicated, block: B:236:0x0662 A[Catch: all -> 0x067a, TRY_LEAVE, TryCatch #15 {all -> 0x067a, blocks: (B:234:0x0657, B:236:0x0662), top: B:286:0x0657, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:247:0x06a4 A[LOOP:2: B:242:0x0692->B:247:0x06a4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:253:0x0715 A[Catch: all -> 0x058c, TryCatch #8 {all -> 0x058c, blocks: (B:220:0x0552, B:222:0x0574, B:223:0x057a, B:225:0x057d, B:228:0x058f, B:229:0x061c, B:240:0x067e, B:244:0x0695, B:251:0x06ac, B:253:0x0715, B:254:0x071f, B:249:0x06a8, B:239:0x067b, B:232:0x0652, B:234:0x0657, B:236:0x0662), top: B:274:0x0552, inners: #10, #14, #15 }] */
    /* JADX WARN: Code duplicated, block: B:261:0x0185 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:0x015f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:280:0x0125 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:284:0x0695 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:291:0x06ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:292:0x06a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:295:0x031d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:296:0x031d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:298:0x031d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:299:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0157  */
    /* JADX WARN: Code duplicated, block: B:83:0x018e  */
    /* JADX WARN: Code duplicated, block: B:99:0x01bf  */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x03c0, code lost:
    
        if (java.lang.System.currentTimeMillis() >= ((r10 * com.alibaba.felin.core.countdown.FelinCountDownView.HOURS_MILL) + l7.c.f14583a.getLong("report_lasttimestamp", 0))) goto L214;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:165:0x02c2, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static k7.b a() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1896
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g7.e.a():k7.b");
    }

    public final void b() {
        if (l7.b.f14581a == null) {
            return;
        }
        b bVar = new b();
        bVar.f13541a = -1.0f;
        bVar.f13542b = -1.0f;
        bVar.f13543c = false;
        bVar.f13544d = this.f13579a;
        l7.c.b();
        if (l7.c.f14583a.contains("score")) {
            l7.c.b();
            bVar.f13541a = l7.c.f14583a.getFloat("score", 100.0f);
        }
        if (b.c()) {
            bVar.f13542b = bVar.f13541a;
            bVar.d(bVar.f13542b);
        } else {
            l7.b.f14582b.postDelayed(new i(bVar, 1), 5000L);
        }
        h hVar = new h();
        hVar.f13585a = bVar;
        d.f13578a = hVar;
        Application application = l7.b.f14581a;
        if (application != null && f.f13580c == null) {
            f fVar = new f();
            fVar.f13581a = 0;
            fVar.f13582b = bVar;
            f.f13580c = fVar;
            application.registerActivityLifecycleCallbacks(fVar);
        }
        g.f13584b = bVar;
    }
}
