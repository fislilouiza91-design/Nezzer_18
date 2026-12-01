package com.taobao.message.sync.sdk.worker;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.sessionid.SessionIdDiagnostics;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class SessionIdCatchup {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private boolean closed;
    private final Dispatcher dispatcher;
    private Attempt inFlight;
    private boolean pending;

    public final class Attempt implements Completion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        private Attempt() {
        }

        @Override // com.taobao.message.sync.sdk.worker.SessionIdCatchup.Completion
        public void finish(boolean z) {
            boolean z2 = true;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1643019660")) {
                iSurgeon.surgeon$dispatch("-1643019660", new Object[]{this, Boolean.valueOf(z)});
                return;
            }
            synchronized (SessionIdCatchup.this) {
                try {
                    if (!SessionIdCatchup.this.closed && SessionIdCatchup.this.inFlight == this) {
                        SessionIdCatchup.this.inFlight = null;
                        if (!z) {
                            SessionIdCatchup.this.pending = true;
                        }
                        if (!z || !SessionIdCatchup.this.pending) {
                            z2 = false;
                        }
                        SessionIdDiagnostics.record("catchup_result", z ? "SUCCESS" : "DEFERRED");
                        if (z2) {
                            SessionIdCatchup.this.tryDispatch();
                            return;
                        }
                        return;
                    }
                    SessionIdDiagnostics.skipped("catchup_result", "STALE_CALLBACK", "IGNORE_CALLBACK");
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.taobao.message.sync.sdk.worker.SessionIdCatchup.Completion
        public boolean isActive() {
            boolean z = false;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "692581255")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("692581255", new Object[]{this})).booleanValue();
            }
            synchronized (SessionIdCatchup.this) {
                try {
                    if (!SessionIdCatchup.this.closed && SessionIdCatchup.this.inFlight == this) {
                        z = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z;
        }
    }

    public interface Completion {
        void finish(boolean z);

        boolean isActive();
    }

    public interface Dispatcher {
        boolean dispatch(Completion completion);
    }

    public SessionIdCatchup(Dispatcher dispatcher) {
        this.dispatcher = dispatcher;
    }

    public synchronized void close() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-300047978")) {
            iSurgeon.surgeon$dispatch("-300047978", new Object[]{this});
            return;
        }
        this.closed = true;
        this.pending = false;
        this.inFlight = null;
    }

    public void onSyncHint() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2085653915")) {
            iSurgeon.surgeon$dispatch("2085653915", new Object[]{this});
            return;
        }
        synchronized (this) {
            try {
                boolean z = this.closed;
                if (!z && (this.pending || this.inFlight != null)) {
                    this.pending = true;
                    tryDispatch();
                    return;
                }
                SessionIdDiagnostics.skipped("catchup_sync_hint", z ? "CLOSED" : "IDLE", "ORIGINAL_SYNC");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void request() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1568362335")) {
            iSurgeon.surgeon$dispatch("1568362335", new Object[]{this});
            return;
        }
        synchronized (this) {
            try {
                if (this.closed) {
                    SessionIdDiagnostics.skipped("catchup_hint", "CLOSED", "NONE");
                    return;
                }
                this.pending = true;
                SessionIdDiagnostics.record("catchup_hint", "PENDING");
                tryDispatch();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void tryDispatch() {
        String str;
        boolean zDispatch;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1637404583")) {
            iSurgeon.surgeon$dispatch("-1637404583", new Object[]{this});
            return;
        }
        synchronized (this) {
            boolean z = this.closed;
            if (!z && this.pending && this.inFlight == null) {
                this.pending = false;
                Attempt attempt = new Attempt();
                this.inFlight = attempt;
                try {
                    zDispatch = this.dispatcher.dispatch(attempt);
                } catch (Exception e) {
                    SessionIdDiagnostics.exception("catchup_enqueue", e, false);
                    zDispatch = false;
                }
                if (!zDispatch) {
                    attempt.finish(false);
                }
                SessionIdDiagnostics.record("catchup_enqueue", zDispatch ? "ACCEPTED" : "DEFERRED");
                return;
            }
            if (z) {
                str = "CLOSED";
            } else {
                str = this.inFlight != null ? "IN_FLIGHT" : "NO_PENDING_HINT";
            }
            SessionIdDiagnostics.skipped("catchup_dispatch", str, (z || !this.pending || this.inFlight == null) ? "NONE" : "WAIT_CURRENT_RESULT");
        }
    }
}
