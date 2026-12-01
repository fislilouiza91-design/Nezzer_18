package anet.channel.entity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public enum ENV {
    ONLINE(0),
    PREPARE(1),
    TEST(2);

    private int envMode;

    ENV(int i12) {
        this.envMode = i12;
    }

    public int getEnvMode() {
        return this.envMode;
    }

    public void setEnvMode(int i12) {
        this.envMode = i12;
    }

    public static ENV valueOf(int i12) {
        if (i12 != 1) {
            return i12 != 2 ? ONLINE : TEST;
        }
        return PREPARE;
    }
}
