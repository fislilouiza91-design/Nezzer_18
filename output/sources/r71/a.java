package r71;

import com.aliexpress.turtle.base.pojo.ActivityManagerFixStrategy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    public static ActivityManagerFixStrategy a() {
        ActivityManagerFixStrategy activityManagerFixStrategy = new ActivityManagerFixStrategy();
        try {
            activityManagerFixStrategy.setEnabled(true);
            ActivityManagerFixStrategy.AmFixStrategy amFixStrategy = new ActivityManagerFixStrategy.AmFixStrategy();
            activityManagerFixStrategy.fixStrategy = amFixStrategy;
            amFixStrategy.setEnabled(true);
            activityManagerFixStrategy.fixStrategy.setFixAll(false);
            activityManagerFixStrategy.fixStrategy.addMethod(new ActivityManagerFixStrategy.AmFixMethod().setName("setRequestedOrientation").setReturnType("void"));
        } catch (Throwable unused) {
        }
        return activityManagerFixStrategy;
    }
}
