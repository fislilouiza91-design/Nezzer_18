package zf;

import android.database.Cursor;
import com.alibaba.aliexpress.android.search.core.net.datasource.bean.TabBeanV2;
import com.alibaba.aliexpresshd.data.db.AgooMessageDatabase_Impl;
import com.alibaba.aliexpresshd.data.model.AgooPushMessage;
import com.alibaba.aliexpresshd.data.model.AgooPushMessageBody;
import com.alibaba.aliexpresshd.data.model.AgooPushMessageRecallInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AgooMessageDatabase_Impl f17455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f17456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f17457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f17458d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f17459e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f17460f;

    public h(AgooMessageDatabase_Impl agooMessageDatabase_Impl) {
        this.f17455a = agooMessageDatabase_Impl;
        this.f17456b = new b(agooMessageDatabase_Impl);
        new c(agooMessageDatabase_Impl);
        this.f17457c = new d(agooMessageDatabase_Impl);
        this.f17458d = new e(agooMessageDatabase_Impl);
        this.f17459e = new f(agooMessageDatabase_Impl);
        this.f17460f = new g(agooMessageDatabase_Impl);
    }

    @Override // zf.a
    public final void a(int i10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-190219268")) {
            iSurgeon.surgeon$dispatch("-190219268", new Object[]{this, str, Integer.valueOf(i10)});
            return;
        }
        g gVar = this.f17460f;
        o2.f fVarAcquire = gVar.acquire();
        AgooMessageDatabase_Impl agooMessageDatabase_Impl = this.f17455a;
        agooMessageDatabase_Impl.beginTransaction();
        try {
            fVarAcquire.T(1, i10);
            if (str == null) {
                fVarAcquire.b0(2);
            } else {
                fVarAcquire.M(2, str);
            }
            fVarAcquire.o();
            agooMessageDatabase_Impl.setTransactionSuccessful();
        } finally {
            agooMessageDatabase_Impl.endTransaction();
            gVar.release(fVarAcquire);
        }
    }

    @Override // zf.a
    public final void b(AgooPushMessage agooPushMessage) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1824304559")) {
            iSurgeon.surgeon$dispatch("-1824304559", new Object[]{this, agooPushMessage});
            return;
        }
        AgooMessageDatabase_Impl agooMessageDatabase_Impl = this.f17455a;
        agooMessageDatabase_Impl.beginTransaction();
        try {
            this.f17457c.handle(agooPushMessage);
            agooMessageDatabase_Impl.setTransactionSuccessful();
        } finally {
            agooMessageDatabase_Impl.endTransaction();
        }
    }

    @Override // zf.a
    public final AgooPushMessage c(long j10) throws Throwable {
        androidx.room.l lVar;
        AgooPushMessageBody agooPushMessageBody;
        int i10;
        AgooPushMessageRecallInfo agooPushMessageRecallInfo;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1798205403")) {
            return (AgooPushMessage) iSurgeon.surgeon$dispatch("-1798205403", new Object[]{this, Long.valueOf(j10)});
        }
        androidx.room.l lVarI = androidx.room.l.i(1, "SELECT * FROM AGOO_PUSH_MESSAGE_TABLE WHERE recall_status IN (0, -1) AND recall_receive_time>=? ORDER BY recall_priority DESC,recall_receive_time DESC LIMIT 1");
        lVarI.T(1, j10);
        Cursor cursorQuery = this.f17455a.query(lVarI);
        try {
            int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("message_id");
            int columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow("notify_content_target_url");
            int columnIndexOrThrow3 = cursorQuery.getColumnIndexOrThrow("command");
            int columnIndexOrThrow4 = cursorQuery.getColumnIndexOrThrow("message_type");
            int columnIndexOrThrow5 = cursorQuery.getColumnIndexOrThrow("message_source");
            int columnIndexOrThrow6 = cursorQuery.getColumnIndexOrThrow("view_type");
            int columnIndexOrThrow7 = cursorQuery.getColumnIndexOrThrow("template_type");
            int columnIndexOrThrow8 = cursorQuery.getColumnIndexOrThrow("title");
            int columnIndexOrThrow9 = cursorQuery.getColumnIndexOrThrow("text");
            int columnIndexOrThrow10 = cursorQuery.getColumnIndexOrThrow("sound");
            int columnIndexOrThrow11 = cursorQuery.getColumnIndexOrThrow("url");
            int columnIndexOrThrow12 = cursorQuery.getColumnIndexOrThrow(TabBeanV2.TYPE_IMAGE);
            int columnIndexOrThrow13 = cursorQuery.getColumnIndexOrThrow("exts");
            int columnIndexOrThrow14 = cursorQuery.getColumnIndexOrThrow("content");
            lVar = lVarI;
            try {
                int columnIndexOrThrow15 = cursorQuery.getColumnIndexOrThrow("recall_status");
                int columnIndexOrThrow16 = cursorQuery.getColumnIndexOrThrow("recall_display_count");
                int columnIndexOrThrow17 = cursorQuery.getColumnIndexOrThrow("recall_display_time");
                int columnIndexOrThrow18 = cursorQuery.getColumnIndexOrThrow("recall_receive_time");
                int columnIndexOrThrow19 = cursorQuery.getColumnIndexOrThrow("recall_priority");
                int columnIndexOrThrow20 = cursorQuery.getColumnIndexOrThrow("recall_notify_id");
                AgooPushMessage agooPushMessage = null;
                if (cursorQuery.moveToFirst()) {
                    if (cursorQuery.isNull(columnIndexOrThrow6) && cursorQuery.isNull(columnIndexOrThrow7) && cursorQuery.isNull(columnIndexOrThrow8) && cursorQuery.isNull(columnIndexOrThrow9) && cursorQuery.isNull(columnIndexOrThrow10) && cursorQuery.isNull(columnIndexOrThrow11) && cursorQuery.isNull(columnIndexOrThrow12) && cursorQuery.isNull(columnIndexOrThrow13) && cursorQuery.isNull(columnIndexOrThrow14)) {
                        agooPushMessageBody = null;
                    } else {
                        agooPushMessageBody = new AgooPushMessageBody();
                        agooPushMessageBody.setViewType(cursorQuery.getInt(columnIndexOrThrow6));
                        agooPushMessageBody.setTemplateType(cursorQuery.getString(columnIndexOrThrow7));
                        agooPushMessageBody.setTitle(cursorQuery.getString(columnIndexOrThrow8));
                        agooPushMessageBody.setText(cursorQuery.getString(columnIndexOrThrow9));
                        agooPushMessageBody.setSound(cursorQuery.getString(columnIndexOrThrow10));
                        agooPushMessageBody.setUrl(cursorQuery.getString(columnIndexOrThrow11));
                        agooPushMessageBody.setImg(cursorQuery.getString(columnIndexOrThrow12));
                        agooPushMessageBody.setExts(l.b(cursorQuery.getString(columnIndexOrThrow13)));
                        agooPushMessageBody.setContent(l.a(cursorQuery.getString(columnIndexOrThrow14)));
                    }
                    if (cursorQuery.isNull(columnIndexOrThrow15) && cursorQuery.isNull(columnIndexOrThrow16) && cursorQuery.isNull(columnIndexOrThrow17) && cursorQuery.isNull(columnIndexOrThrow18) && cursorQuery.isNull(columnIndexOrThrow19)) {
                        i10 = columnIndexOrThrow20;
                        if (cursorQuery.isNull(i10)) {
                            agooPushMessageRecallInfo = null;
                        }
                        AgooPushMessage agooPushMessage2 = new AgooPushMessage();
                        agooPushMessage2.setMessageId(cursorQuery.getString(columnIndexOrThrow));
                        agooPushMessage2.setNotifyContentTargetUrl(cursorQuery.getString(columnIndexOrThrow2));
                        agooPushMessage2.setCommand(cursorQuery.getString(columnIndexOrThrow3));
                        agooPushMessage2.setMessageType(cursorQuery.getString(columnIndexOrThrow4));
                        agooPushMessage2.setMessageSource(cursorQuery.getString(columnIndexOrThrow5));
                        agooPushMessage2.setBody(agooPushMessageBody);
                        agooPushMessage2.setRecallInfo(agooPushMessageRecallInfo);
                        agooPushMessage = agooPushMessage2;
                    } else {
                        i10 = columnIndexOrThrow20;
                    }
                    agooPushMessageRecallInfo = new AgooPushMessageRecallInfo();
                    agooPushMessageRecallInfo.setStatus(cursorQuery.getInt(columnIndexOrThrow15));
                    agooPushMessageRecallInfo.setDisplayCount(cursorQuery.getInt(columnIndexOrThrow16));
                    agooPushMessageRecallInfo.setDisplayTime(cursorQuery.getLong(columnIndexOrThrow17));
                    agooPushMessageRecallInfo.setReceiveTime(cursorQuery.getLong(columnIndexOrThrow18));
                    agooPushMessageRecallInfo.setPriority(cursorQuery.getInt(columnIndexOrThrow19));
                    agooPushMessageRecallInfo.setNotifyId(cursorQuery.getInt(i10));
                    AgooPushMessage agooPushMessage3 = new AgooPushMessage();
                    agooPushMessage3.setMessageId(cursorQuery.getString(columnIndexOrThrow));
                    agooPushMessage3.setNotifyContentTargetUrl(cursorQuery.getString(columnIndexOrThrow2));
                    agooPushMessage3.setCommand(cursorQuery.getString(columnIndexOrThrow3));
                    agooPushMessage3.setMessageType(cursorQuery.getString(columnIndexOrThrow4));
                    agooPushMessage3.setMessageSource(cursorQuery.getString(columnIndexOrThrow5));
                    agooPushMessage3.setBody(agooPushMessageBody);
                    agooPushMessage3.setRecallInfo(agooPushMessageRecallInfo);
                    agooPushMessage = agooPushMessage3;
                }
                cursorQuery.close();
                lVar.k();
                return agooPushMessage;
            } catch (Throwable th2) {
                th = th2;
                cursorQuery.close();
                lVar.k();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            lVar = lVarI;
        }
    }

    @Override // zf.a
    public final void d(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "84229085")) {
            iSurgeon.surgeon$dispatch("84229085", new Object[]{this, Long.valueOf(j10)});
            return;
        }
        f fVar = this.f17459e;
        o2.f fVarAcquire = fVar.acquire();
        AgooMessageDatabase_Impl agooMessageDatabase_Impl = this.f17455a;
        agooMessageDatabase_Impl.beginTransaction();
        try {
            fVarAcquire.T(1, j10);
            fVarAcquire.o();
            agooMessageDatabase_Impl.setTransactionSuccessful();
        } finally {
            agooMessageDatabase_Impl.endTransaction();
            fVar.release(fVarAcquire);
        }
    }

    @Override // zf.a
    public final void e(AgooPushMessage agooPushMessage) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-498250687")) {
            iSurgeon.surgeon$dispatch("-498250687", new Object[]{this, agooPushMessage});
            return;
        }
        AgooMessageDatabase_Impl agooMessageDatabase_Impl = this.f17455a;
        agooMessageDatabase_Impl.beginTransaction();
        try {
            this.f17456b.insert(agooPushMessage);
            agooMessageDatabase_Impl.setTransactionSuccessful();
        } finally {
            agooMessageDatabase_Impl.endTransaction();
        }
    }

    @Override // zf.a
    public final void f(int i10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "897420233")) {
            iSurgeon.surgeon$dispatch("897420233", new Object[]{this, str, Integer.valueOf(i10)});
            return;
        }
        e eVar = this.f17458d;
        o2.f fVarAcquire = eVar.acquire();
        AgooMessageDatabase_Impl agooMessageDatabase_Impl = this.f17455a;
        agooMessageDatabase_Impl.beginTransaction();
        try {
            fVarAcquire.T(1, i10);
            if (str == null) {
                fVarAcquire.b0(2);
            } else {
                fVarAcquire.M(2, str);
            }
            fVarAcquire.o();
            agooMessageDatabase_Impl.setTransactionSuccessful();
        } finally {
            agooMessageDatabase_Impl.endTransaction();
            eVar.release(fVarAcquire);
        }
    }
}
