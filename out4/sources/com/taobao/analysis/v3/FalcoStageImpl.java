package com.taobao.analysis.v3;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class FalcoStageImpl implements FalcoStage {
    static final int TYPE_CUSTOM = 1;
    static final int TYPE_STANDARD = 0;
    long duration;
    String errorCode;
    long finishTime;
    String name;
    long startTime;
    private int type;

    public FalcoStageImpl(String str, int i) {
        this.name = str;
        this.type = i;
    }

    private long checkTimeMicros(Long l) {
        return (l == null || l.longValue() <= 0) ? nowMicros() : l.longValue();
    }

    private long nowMicros() {
        return System.currentTimeMillis();
    }

    @Override // com.taobao.analysis.v3.FalcoStage
    public String errorCode() {
        return this.errorCode;
    }

    @Override // com.taobao.analysis.v3.FalcoStage
    public void finish(Long l) {
        finish(l, null);
    }

    @Override // com.taobao.analysis.v3.FalcoStage
    public String name() {
        return this.name;
    }

    @Override // com.taobao.analysis.v3.FalcoStage
    public void start(Long l) {
        this.startTime = checkTimeMicros(l);
    }

    @Override // com.taobao.analysis.v3.FalcoStage
    public void finish(Long l, String str) {
        long jCheckTimeMicros = checkTimeMicros(l);
        this.finishTime = jCheckTimeMicros;
        long j = this.startTime;
        this.duration = jCheckTimeMicros - j > 0 ? jCheckTimeMicros - j : 0L;
        this.errorCode = str;
    }
}
