package zf;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.alibaba.aliexpresshd.data.model.AgooPushMessage;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Dao
public interface a {
    @Query("UPDATE AGOO_PUSH_MESSAGE_TABLE SET recall_status=:status WHERE message_id = :messageId")
    void a(int i12, String str);

    @Update(onConflict = 1)
    void b(AgooPushMessage agooPushMessage);

    @Query("SELECT * FROM AGOO_PUSH_MESSAGE_TABLE WHERE recall_status IN (0, -1) AND recall_receive_time>=:minReceiveTime ORDER BY recall_priority DESC,recall_receive_time DESC LIMIT 1")
    AgooPushMessage c(long j12);

    @Query("DELETE FROM AGOO_PUSH_MESSAGE_TABLE WHERE recall_receive_time < :time")
    void d(long j12);

    @Insert(onConflict = 5)
    void e(AgooPushMessage agooPushMessage);

    @Query("UPDATE AGOO_PUSH_MESSAGE_TABLE set recall_notify_id=:notifyId WHERE message_id=:messageId")
    void f(int i12, String str);
}
